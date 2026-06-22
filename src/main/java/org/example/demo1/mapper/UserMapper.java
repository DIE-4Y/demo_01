package org.example.demo1.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.example.demo1.annotation.AutoTime;
import org.example.demo1.enumeration.OperationType;
import org.example.demo1.po.User;

/**
 * 用户接口
 * @author DIE-4Y
 * @date 2026/6/12
 **/
@Mapper
public interface UserMapper extends BaseMapper<User> {
    @AutoTime(value = OperationType.Create)
    @Insert("insert into user(nick_name, phone, create_time, update_time) values (#{nickName}, #{phone}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int create(User user);
}
