package com.example.demo.service;



import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.model.dto.UserDTO;
import com.example.demo.model.entity.User;
import com.example.demo.model.entity.UserInfo;
import com.example.demo.model.vo.UserDetailVO;
import com.example.demo.util.Result;
import org.springframework.transaction.annotation.Transactional;

//public interface UserService extends IService<User> {
//    com.example.demo.common.Result<String> register(UserDTO userDTO);
//    com.example.demo.common.Result<String> login(UserDTO userDTO);
//    com.example.demo.common.Result<String> getUserById(Long id);
//    // 获取用户分页数据
//    Result<Object> getUserPage(Integer pageNum, Integer pageSize);
//}

import com.example.demo.model.dto.UserDTO;
import com.example.demo.model.entity.UserInfo;
import com.example.demo.model.vo.UserDetailVO;
import com.example.demo.util.Result;
import org.springframework.transaction.annotation.Transactional;

public interface UserService  {
    Result<String> register(UserDTO userDTO);
    Result<String> login(UserDTO userDTO);
    Result<String> getUserById(Long id);
    // 获取用户分页数据
    Result<Object> getUserPage(Integer pageNum, Integer pageSize);
    // 修正：参数名统一为 userId（小写d），返回值泛型和实现类一致
    Result<UserDetailVO> getUserDetail(Long userId);
    // 修正：返回值泛型为 Object（和实现类一致），@Transactional 移到实现类（接口中可省略）
    Result<Object> updateUserInfo(UserInfo userInfo);
    Result<Object> deleteUser(Long userId);
}