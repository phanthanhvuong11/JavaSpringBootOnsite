# PowerShell script to check and install Java
Write-Host "========================================" -ForegroundColor Green
Write-Host "Java Installation Checker" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green

# Check if Java is already installed
Write-Host "`nChecking Java installation..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "Java is already installed!" -ForegroundColor Green
        Write-Host $javaVersion
        exit 0
    }
} catch {
    Write-Host "Java not found in PATH" -ForegroundColor Red
}

# Check if Chocolatey is installed
Write-Host "`nChecking Chocolatey..." -ForegroundColor Yellow
try {
    $chocoVersion = choco --version 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "Chocolatey found: $chocoVersion" -ForegroundColor Green
        
        Write-Host "`nInstalling Java 17 using Chocolatey..." -ForegroundColor Yellow
        choco install openjdk17 -y
        
        # Refresh environment variables
        $env:PATH = [System.Environment]::GetEnvironmentVariable("PATH", "Machine") + ";" + [System.Environment]::GetEnvironmentVariable("PATH", "User")
        
        Write-Host "`nJava installation completed!" -ForegroundColor Green
        java -version
        exit 0
    }
} catch {
    Write-Host "Chocolatey not found" -ForegroundColor Red
}

# Manual installation instructions
Write-Host "`n========================================" -ForegroundColor Red
Write-Host "MANUAL INSTALLATION REQUIRED" -ForegroundColor Red
Write-Host "========================================" -ForegroundColor Red

Write-Host "`nPlease install Java 17 manually:" -ForegroundColor Yellow
Write-Host "1. Go to: https://adoptium.net/" -ForegroundColor Cyan
Write-Host "2. Download Java 17 LTS for Windows" -ForegroundColor Cyan
Write-Host "3. Install with default settings" -ForegroundColor Cyan
Write-Host "4. Add to PATH: C:\Program Files\Eclipse Adoptium\jdk-17.x.x.x-hotspot\bin" -ForegroundColor Cyan

Write-Host "`nOr install Chocolatey first:" -ForegroundColor Yellow
Write-Host "Run this command in PowerShell as Administrator:" -ForegroundColor Cyan
Write-Host "Set-ExecutionPolicy Bypass -Scope Process -Force; [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))" -ForegroundColor White

Write-Host "`nThen run this script again to install Java automatically." -ForegroundColor Green

Read-Host "`nPress Enter to exit"
