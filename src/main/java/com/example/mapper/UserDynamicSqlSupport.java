package com.example.mapper;
import org.mybatis.dynamic.sql.SqlTable;
import org.mybatis.dynamic.sql.SqlColumn;
import java.sql.JDBCType;

public final class UserDynamicSqlSupport {
  public static final User user = new User();
  public static final SqlColumn<Long> id = user.id;
  public static final SqlColumn<String> name = user.name;
  public static final SqlColumn<String> email = user.email;
  public static final SqlColumn<String> password = user.password;
  public static final SqlColumn<String> department = user.department;
  public static final SqlColumn<String> role = user.role;

  public static final class User extends SqlTable {
    public User() { super("users"); }
    public final SqlColumn<Long> id = column("id", JDBCType.BIGINT);
    public final SqlColumn<String> name = column("name", JDBCType.VARCHAR);
    public final SqlColumn<String> email = column("email", JDBCType.VARCHAR);
    public final SqlColumn<String> password = column("password", JDBCType.VARCHAR);
    public final SqlColumn<String> department = column("department", JDBCType.VARCHAR);
    public final SqlColumn<String> role = column("role", JDBCType.VARCHAR);
  }
}