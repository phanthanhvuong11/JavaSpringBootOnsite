# MyBatis Dynamic SQL Implementation

## Tổng quan
Dự án này đã được cập nhật để sử dụng MyBatis Dynamic SQL thay vì XML mapping truyền thống. Điều này mang lại nhiều lợi ích:

- **Type Safety**: Compile-time checking cho SQL queries
- **Code Generation**: Tự động tạo code từ database schema
- **Dynamic Queries**: Xây dựng queries động một cách dễ dàng
- **IDE Support**: Autocomplete và refactoring tốt hơn

## Cấu trúc MyBatis Dynamic SQL

### 1. UserDynamicSqlSupport.java
File này định nghĩa các column mappings cho bảng users:

```java
public final class UserDynamicSqlSupport {
  public static final User user = new User();
  public static final SqlColumn<Long> id = user.id;
  public static final SqlColumn<String> name = user.name;
  public static final SqlColumn<String> email = user.email;
  public static final SqlColumn<String> password = user.password;
  public static final SqlColumn<String> department = user.department;
  public static final SqlColumn<String> role = user.role;
}
```

### 2. UserMapper.java
Interface mapper sử dụng Dynamic SQL annotations:

```java
@Mapper
public interface UserMapper {
  // Core methods với Dynamic SQL
  @SelectProvider(type = SqlProviderAdapter.class, method = "select")
  List<User> selectMany(SelectStatementProvider selectStatement);
  
  // Default methods sử dụng MyBatis3Utils
  default List<User> selectAll() {
    return MyBatis3Utils.selectList(this::selectMany, user, SelectDSLCompleter.allRows());
  }
}
```

## Các tính năng chính

### 1. Type-Safe Queries
```java
// Thay vì viết SQL string
Optional<User> findByEmail(String email) {
  return MyBatis3Utils.selectOne(this::selectOne, user, 
    c -> c.where(UserDynamicSqlSupport.email, SqlProviderAdapter.isEqualTo(email)));
}
```

### 2. Dynamic WHERE Clauses
```java
// Có thể xây dựng WHERE clause động
public List<User> findUsersByDepartmentAndRole(String department, String role) {
  return MyBatis3Utils.selectList(this::selectMany, user, c -> c
    .where(UserDynamicSqlSupport.department, SqlProviderAdapter.isEqualTo(department))
    .and(UserDynamicSqlSupport.role, SqlProviderAdapter.isEqualTo(role)));
}
```

### 3. Complex Queries
```java
// JOIN queries với Dynamic SQL
public List<User> findUsersWithComplexCriteria(String name, String department) {
  return MyBatis3Utils.selectList(this::selectMany, user, c -> c
    .where(UserDynamicSqlSupport.name, SqlProviderAdapter.isLike("%" + name + "%"))
    .and(UserDynamicSqlSupport.department, SqlProviderAdapter.isEqualTo(department))
    .orderBy(UserDynamicSqlSupport.name));
}
```

## So sánh với XML Mapping

### Trước (XML Mapping):
```xml
<select id="findByEmail" parameterType="string" resultType="com.example.model.User">
  SELECT id,name,email,password,department,role FROM users WHERE email=#{email}
</select>
```

### Sau (Dynamic SQL):
```java
default Optional<User> findByEmail(String email) {
  return MyBatis3Utils.selectOne(this::selectOne, user, 
    c -> c.where(UserDynamicSqlSupport.email, SqlProviderAdapter.isEqualTo(email)));
}
```

## Lợi ích của Dynamic SQL

### 1. Type Safety
- Compile-time checking
- IDE autocomplete
- Refactoring support

### 2. Performance
- Không cần parse XML
- Optimized query building
- Better caching

### 3. Maintainability
- Code trong Java
- Easier debugging
- Better testing

## Cấu hình Database

### 1. Cập nhật Schema
Chạy script `database_update.sql` để thêm các trường mới:

```sql
-- Thêm password và role columns
ALTER TABLE users ADD password NVARCHAR(255);
ALTER TABLE users ADD role NVARCHAR(50) DEFAULT 'USER';
```

### 2. Test Data
```sql
-- Tạo test users
INSERT INTO users (name, email, password, department, role) 
VALUES ('Admin User', 'admin@example.com', '$2a$10$...', 'IT', 'ADMIN');
```

## Testing Dynamic SQL

### 1. Unit Tests
```java
@Test
public void testFindByEmail() {
    User user = userService.findByEmail("test@example.com");
    assertThat(user).isNotNull();
    assertThat(user.getEmail()).isEqualTo("test@example.com");
}
```

### 2. Integration Tests
```java
@Test
public void testUserCRUD() {
    User newUser = new User();
    newUser.setName("Test User");
    newUser.setEmail("test@example.com");
    newUser.setPassword("password123");
    newUser.setDepartment("IT");
    newUser.setRole("USER");
    
    userService.create(newUser);
    
    User found = userService.findByEmail("test@example.com");
    assertThat(found).isNotNull();
}
```

## Migration từ XML

### Bước 1: Xóa XML files
- Xóa `UserMapper.xml`
- Giữ lại `UserDynamicSqlSupport.java`

### Bước 2: Cập nhật Mapper Interface
- Thêm Dynamic SQL annotations
- Sử dụng default methods với MyBatis3Utils

### Bước 3: Test
- Chạy unit tests
- Kiểm tra integration tests
- Verify database operations

## Best Practices

### 1. Column Naming
```java
// Sử dụng consistent naming
public static final SqlColumn<String> email = user.email;
public static final SqlColumn<String> fullName = user.fullName;
```

### 2. Query Building
```java
// Sử dụng builder pattern
public List<User> findUsers(SearchCriteria criteria) {
  return MyBatis3Utils.selectList(this::selectMany, user, c -> {
    if (criteria.getName() != null) {
      c.where(UserDynamicSqlSupport.name, SqlProviderAdapter.isLike("%" + criteria.getName() + "%"));
    }
    if (criteria.getDepartment() != null) {
      c.and(UserDynamicSqlSupport.department, SqlProviderAdapter.isEqualTo(criteria.getDepartment()));
    }
    return c;
  });
}
```

### 3. Error Handling
```java
// Proper exception handling
public User findByEmail(String email) {
  return mapper.findByEmail(email)
    .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));
}
```

## Troubleshooting

### 1. Common Issues
- **Column not found**: Kiểm tra UserDynamicSqlSupport
- **Type mismatch**: Verify JDBCType trong column definitions
- **Query not working**: Check MyBatis3Utils usage

### 2. Debug Tips
- Enable SQL logging trong application.yml
- Use breakpoints trong mapper methods
- Check generated SQL statements

## Kết luận

MyBatis Dynamic SQL cung cấp một cách tiếp cận hiện đại và type-safe để làm việc với database trong Spring Boot. Nó đặc biệt hữu ích cho:

- Complex queries
- Dynamic WHERE clauses
- Type-safe operations
- Better IDE support
- Easier testing và debugging

Việc migration từ XML sang Dynamic SQL giúp code trở nên maintainable và robust hơn.
