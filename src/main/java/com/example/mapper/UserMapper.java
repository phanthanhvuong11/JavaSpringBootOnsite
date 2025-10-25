package com.example.mapper;
import com.example.model.User;
import org.apache.ibatis.annotations.Mapper;
import org.mybatis.dynamic.sql.select.render.SelectStatementProvider;
import org.mybatis.dynamic.sql.insert.render.InsertStatementProvider;
import org.mybatis.dynamic.sql.update.render.UpdateStatementProvider;
import org.mybatis.dynamic.sql.delete.render.DeleteStatementProvider;
import org.mybatis.dynamic.sql.util.SqlProviderAdapter;
import org.mybatis.dynamic.sql.util.mybatis3.MyBatis3Utils;
import org.mybatis.dynamic.sql.select.SelectDSLCompleter;
import java.util.List;
import java.util.Optional;

import static com.example.mapper.UserDynamicSqlSupport.*;

@Mapper
public interface UserMapper {
  
  @org.apache.ibatis.annotations.SelectProvider(type = SqlProviderAdapter.class, method = "select")
  List<User> selectMany(SelectStatementProvider selectStatement);
  
  @org.apache.ibatis.annotations.SelectProvider(type = SqlProviderAdapter.class, method = "select")
  Optional<User> selectOne(SelectStatementProvider selectStatement);
  
  @org.apache.ibatis.annotations.InsertProvider(type = SqlProviderAdapter.class, method = "insert")
  int insert(InsertStatementProvider<User> insertStatement);
  
  @org.apache.ibatis.annotations.UpdateProvider(type = SqlProviderAdapter.class, method = "update")
  int update(UpdateStatementProvider updateStatement);
  
  @org.apache.ibatis.annotations.DeleteProvider(type = SqlProviderAdapter.class, method = "delete")
  int delete(DeleteStatementProvider deleteStatement);
  
  default List<User> selectAll() {
    return MyBatis3Utils.selectList(this::selectMany, user, SelectDSLCompleter.allRows());
  }
  
  default Optional<User> findByEmail(String email) {
    return MyBatis3Utils.selectOne(this::selectOne, user, c -> c.where(UserDynamicSqlSupport.email, SqlProviderAdapter.isEqualTo(email)));
  }
  
  default Optional<User> findById(Long id) {
    return MyBatis3Utils.selectOne(this::selectOne, user, c -> c.where(UserDynamicSqlSupport.id, SqlProviderAdapter.isEqualTo(id)));
  }
  
  default int insert(User record) {
    return MyBatis3Utils.insert(this::insert, record, user, c -> c.map(id).toProperty("id")
        .map(name).toProperty("name")
        .map(email).toProperty("email")
        .map(password).toProperty("password")
        .map(department).toProperty("department")
        .map(role).toProperty("role"));
  }
  
  default int update(User record) {
    return MyBatis3Utils.update(this::update, record, user, c -> c.map(name).toProperty("name")
        .map(email).toProperty("email")
        .map(password).toProperty("password")
        .map(department).toProperty("department")
        .map(role).toProperty("role")
        .where(id, SqlProviderAdapter.isEqualTo(record::getId)));
  }
  
  default int delete(Long id) {
    return MyBatis3Utils.deleteFrom(this::delete, user, c -> c.where(UserDynamicSqlSupport.id, SqlProviderAdapter.isEqualTo(id)));
  }
}