package com.example.demo.mapper;

import com.example.demo.pojo.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    // 根据用户名和密码查询用户
    @Select("SELECT id ,username,role  FROM user WHERE username = #{username} AND password = #{password}")
    User selectByUsernameAndPassword(User user) ;

    // 查询所有用户
    @Select("SELECT * FROM user ORDER BY id DESC")
    List<User> findAll();

    // 根据ID查询用户
    @Select("SELECT * FROM user WHERE id = #{id}")
    User findById(Long id);

    // 根据用户名查询用户
    @Select("SELECT * FROM user WHERE username = #{username}")
    User findByUsername(String username);

    // 根据角色查询用户
    @Select("SELECT * FROM user WHERE role = #{role}")
    List<User> findByRole(String role);

    // 根据状态查询用户
    @Select("SELECT * FROM user WHERE status = #{status}")
    List<User> findByStatus(Integer status);

    // 新增用户
    @Insert("INSERT INTO user (username, password, role, nickname, avatar_url, email, phone, status) " +
            "VALUES (#{username}, #{password}, #{role}, #{nickname}, #{avatarUrl}, #{email}, #{phone}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    // 更新用户信息
    @Update("UPDATE user SET nickname = #{nickname}, avatar_url = #{avatarUrl}, email = #{email}, " +
            "phone = #{phone}, status = #{status} WHERE id = #{id}")
    int update(User user);

    // 更新用户密码
    @Update("UPDATE user SET password = #{password} WHERE id = #{id}")
    int updatePassword(@Param("id") Long id, @Param("password") String password);

    // 更新最后登录时间
    @Update("UPDATE user SET last_login_time = NOW() WHERE id = #{id}")
    int updateLoginTime(Long id);

    // 删除用户
    @Delete("DELETE FROM user WHERE id = #{id}")
    int delete(Long id);

    //修改用户状态


    // 检查用户名是否存在
    @Select("SELECT COUNT(*) FROM user WHERE username = #{username}")
    int countByUsername(String username);

    // 检查邮箱是否存在
    @Select("SELECT COUNT(*) FROM user WHERE email = #{email} AND id != #{id}")
    int countByEmail(@Param("email") String email, @Param("id") Long id);

    //修改用户状态，如果是0，则改为1，如果是1，则改为0
    @Update("UPDATE user SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}