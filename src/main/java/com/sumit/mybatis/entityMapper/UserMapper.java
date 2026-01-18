package com.sumit.mybatis.entityMapper;


import com.sumit.mybatis.entity.User;
import org.apache.ibatis.annotations.*;


import java.util.List;


@Mapper
public interface UserMapper {


@Insert("INSERT INTO users(name, email) VALUES(#{name}, #{email})")
@Options(useGeneratedKeys = true, keyProperty = "id")
int save(User user);


@Select("SELECT id, name, email FROM users WHERE id = #{id}")
User findById(Long id);


@Select("SELECT id, name, email FROM users")
List<User> findAll();


@Update("UPDATE users SET name = #{name}, email = #{email} WHERE id = #{id}")
int update(User user);


@Delete("DELETE FROM users WHERE id = #{id}")
int deleteById(Long id);
}