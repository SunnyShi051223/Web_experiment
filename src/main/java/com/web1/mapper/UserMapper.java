package com.web1.mapper;

import com.web1.entity.User;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface UserMapper {

    @Select("SELECT * FROM t_user WHERE username = #{username}")
    User findByUsername(@Param("username") String username);

    @Select("SELECT * FROM t_user WHERE id = #{id}")
    User findById(@Param("id") Long id);

    @Select("SELECT * FROM t_user ORDER BY create_time DESC LIMIT #{offset}, #{pageSize}")
    List<User> findByPage(@Param("offset") int offset, @Param("pageSize") int pageSize);

    @Select("SELECT COUNT(*) FROM t_user")
    int count();

    @Select("SELECT COUNT(*) FROM t_user WHERE username LIKE CONCAT('%', #{keyword}, '%')")
    int countByKeyword(@Param("keyword") String keyword);

    @Select("SELECT * FROM t_user WHERE username LIKE CONCAT('%', #{keyword}, '%') ORDER BY create_time DESC LIMIT #{offset}, #{pageSize}")
    List<User> findByKeyword(@Param("keyword") String keyword, @Param("offset") int offset, @Param("pageSize") int pageSize);

    @Insert("INSERT INTO t_user(username, password, email, birthday, avatar, role, create_time) " +
            "VALUES(#{username}, #{password}, #{email}, #{birthday}, #{avatar}, #{role}, CURRENT_TIMESTAMP)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Update("UPDATE t_user SET password = #{password} WHERE id = #{id}")
    int updatePassword(@Param("id") Long id, @Param("password") String password);

    @Update("UPDATE t_user SET email = #{email}, birthday = #{birthday}, avatar = #{avatar} WHERE id = #{id}")
    int updateProfile(@Param("id") Long id, @Param("email") String email, @Param("birthday") String birthday, @Param("avatar") String avatar);

    @Delete("DELETE FROM t_user WHERE id = #{id}")
    int deleteById(@Param("id") Long id);
}
