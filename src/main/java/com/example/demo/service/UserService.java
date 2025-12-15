package com.example.demo.service;

import com.example.demo.pojo.LoginInfo;
import com.example.demo.pojo.User;
import java.util.List;

public interface UserService {

    // 登录
   LoginInfo login(User user);

    // 获取所有用户
    List<User> getAllUsers();

    // 根据ID获取用户
    User getUserById(Long id);

    // 根据用户名获取用户
    User getUserByUsername(String username);

    // 添加用户
    boolean addUser(User user);

    // 更新用户信息
    boolean updateUser(User user);

    // 删除用户
    boolean deleteUser(Long id);

    // 更新密码
    boolean updatePassword(Long id, String newPassword);

    // 更新最后登录时间
    void updateLoginTime(Long id);

    // 检查用户名是否已存在
    boolean isUsernameExists(String username);

    // 检查邮箱是否已存在
    boolean isEmailExists(String email, Long excludeUserId);

    // 根据角色获取用户
    List<User> getUsersByRole(String role);

    // 根据状态获取用户
    List<User> getUsersByStatus(Integer status);

    // 修改用户状态
    boolean updateUserStatus(Long id, int i);

}