# Auto install Java 17 using Chocolatey
param(
    [switch]$Force
)

Write-Host "========================================" -ForegroundColor Green
Write-Host "Auto Java Installation Script" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green

# Check if running as administrator
$isAdmin = ([Security.Principal.WindowsPrincipal] [Security.Principal.WindowsIdentity]::GetCurrent()).IsInRole([Security.Principal.WindowsBuiltInRole] "Administrator")

if (-not $isAdmin -and -not $Force) {
    Write-Host "This script requires administrator privileges." -ForegroundColor Red
    Write-Host "Please run PowerShell as Administrator and try again." -ForegroundColor Yellow
    Write-Host "Or use: powershell -ExecutionPolicy Bypass -File auto_install_java.ps1 -Force" -ForegroundColor Cyan
    Read-Host "Press Enter to exit"
    exit 1
}

# Check if Java is already installed
Write-Host "`nChecking Java installation..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "Java is already installed!" -ForegroundColor Green
        Write-Host $javaVersion
        Read-Host "Press Enter to continue"
        exit 0
    }
} catch {
    Write-Host "Java not found, proceeding with installation..." -ForegroundColor Yellow
}

# Check if Chocolatey is installed
Write-Host "`nChecking Chocolatey..." -ForegroundColor Yellow
try {
    $chocoVersion = choco --version 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "Chocolatey found: $chocoVersion" -ForegroundColor Green
    } else {
        throw "Chocolatey not found"
    }
} catch {
    Write-Host "Chocolatey not found. Installing Chocolatey..." -ForegroundColor Yellow
    
    # Install Chocolatey
    Set-ExecutionPolicy Bypass -Scope Process -Force
    [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072
    iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))
    
    # Refresh environment
    $env:PATH = [System.Environment]::GetEnvironmentVariable("PATH", "Machine") + ";" + [System.Environment]::GetEnvironmentVariable("PATH", "User")
    
    Write-Host "Chocolatey installed successfully!" -ForegroundColor Green
}

# Install Java 17
Write-Host "`nInstalling Java 17..." -ForegroundColor Yellow
try {
    choco install openjdk17 -y
    if ($LASTEXITCODE -eq 0) {
        Write-Host "Java 17 installed successfully!" -ForegroundColor Green
        
        # Refresh environment variables
        $env:PATH = [System.Environment]::GetEnvironmentVariable("PATH", "Machine") + ";" + [System.Environment]::GetEnvironmentVariable("PATH", "User")
        
        # Test Java
        Write-Host "`nTesting Java installation..." -ForegroundColor Yellow
        java -version
        
        Write-Host "`nJava installation completed successfully!" -ForegroundColor Green
        Write-Host "You can now run the Spring Boot application." -ForegroundColor Green
        
    } else {
        throw "Java installation failed"
    }
} catch {
    Write-Host "Failed to install Java automatically." -ForegroundColor Red
    Write-Host "Please install Java 17 manually:" -ForegroundColor Yellow
    Write-Host "1. Go to: https://adoptium.net/" -ForegroundColor Cyan
    Write-Host "2. Download Java 17 LTS for Windows" -ForegroundColor Cyan
    Write-Host "3. Install with default settings" -ForegroundColor Cyan
}

Read-Host "`nPress Enter to exit"
