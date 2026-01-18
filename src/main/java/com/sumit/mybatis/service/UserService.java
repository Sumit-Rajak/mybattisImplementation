package com.sumit.mybatis.service;



import com.sumit.mybatis.entity.User;
import com.sumit.mybatis.entityMapper.UserMapper;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class UserService {


private final UserMapper userMapper;


public UserService(UserMapper userMapper) {
this.userMapper = userMapper;
}


public User create(User user) {
userMapper.save(user);
return user;
}


public User getById(Long id) {
return userMapper.findById(id);
}


public List<User> getAll() {
return userMapper.findAll();
}


public User update(User user) {
userMapper.update(user);
return user;
}


public void delete(Long id) {
userMapper.deleteById(id);
}
}