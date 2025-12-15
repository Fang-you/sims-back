package com.example.demo.service.impl;

import com.example.demo.mapper.UserMapper;
import com.example.demo.pojo.LoginInfo;
import com.example.demo.pojo.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.example.demo.utils.JwtUtils;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    //登录
    @Override
    public LoginInfo login(User user) {
        // TODO: 验证用户名和密码
        //1.调用mapper接口，查询用户
        User u = userMapper.selectByUsernameAndPassword(user);

        //2.判断用户是否存在，如何过存在组装登录信息
        if (u != null) {
            //生成jwt令牌
            Map<String,Object> claims = new HashMap<>();
            claims.put("id", u.getId());
            claims.put("username", u.getUsername());

            String jwt = JwtUtils.generateJwt(claims);
            return new LoginInfo(u.getId(), u.getUsername(), u.getRole(), jwt);

        }

        //3.返回登录信息
        return null;
    }

    @Override
    public List<User> getAllUsers() {
        return userMapper.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userMapper.findById(id);
    }

    @Override
    public User getUserByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public boolean addUser(User user) {
        // 验证必填字段
        if (!StringUtils.hasText(user.getUsername()) ||
                !StringUtils.hasText(user.getPassword()) ||
                !StringUtils.hasText(user.getRole())) {
            throw new IllegalArgumentException("用户名、密码和角色为必填项");
        }

        // 检查用户名是否已存在
        if (isUsernameExists(user.getUsername())) {
            throw new RuntimeException("用户名已存在: " + user.getUsername());
        }

        // 设置默认值
        if (user.getStatus() == null) {
            user.setStatus(0); // 默认状态为正常
        }

        return userMapper.insert(user) > 0;
    }

    @Override
    public boolean updateUser(User user) {
        if (user.getId() == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }

        // 检查邮箱是否已被其他用户使用
        if (StringUtils.hasText(user.getEmail())) {
            if (isEmailExists(user.getEmail(), user.getId())) {
                throw new RuntimeException("邮箱已被其他用户使用: " + user.getEmail());
            }
        }

        return userMapper.update(user) > 0;
    }

    @Override
    public boolean deleteUser(Long id) {
        User user = getUserById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在: " + id);
        }

        // 这里可以添加额外的删除逻辑，比如检查是否有借阅记录等

        return userMapper.delete(id) > 0;
    }

    @Override
    public boolean updatePassword(Long id, String newPassword) {
        if (!StringUtils.hasText(newPassword)) {
            throw new IllegalArgumentException("新密码不能为空");
        }

        User user = getUserById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在: " + id);
        }

        return userMapper.updatePassword(id, newPassword) > 0;
    }

    @Override
    public void updateLoginTime(Long id) {
        userMapper.updateLoginTime(id);
    }

    @Override
    public boolean isUsernameExists(String username) {
        return userMapper.countByUsername(username) > 0;
    }

    @Override
    public boolean isEmailExists(String email, Long excludeUserId) {
        return userMapper.countByEmail(email, excludeUserId != null ? excludeUserId : -1L) > 0;
    }

    @Override
    public List<User> getUsersByRole(String role) {
        if (!"ADMIN".equals(role) && !"READER".equals(role)) {
            throw new IllegalArgumentException("角色参数错误: " + role);
        }
        return userMapper.findByRole(role);
    }

    @Override
    public List<User> getUsersByStatus(Integer status) {
        if (status != 0 && status != 1) {
            throw new IllegalArgumentException("状态参数错误: " + status);
        }
        return userMapper.findByStatus(status);
    }

    //修改用户状态，如果是0则改为1，如果是1则改为0，调用mapper层的接口进行修改，如果修改成功返回true
    @Override
    public boolean updateUserStatus(Long id, int i) {
        return userMapper.updateStatus(id, i) > 0;
    }


}




    //修改用户状态

