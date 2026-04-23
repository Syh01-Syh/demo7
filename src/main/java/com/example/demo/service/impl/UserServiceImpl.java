package com.example.demo.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.common.ResultCode;
import com.example.demo.mapper.UserMapper;
import com.example.demo.model.dto.UserDTO;
import com.example.demo.model.entity.User;
import com.example.demo.security.JwtUtil;
import com.example.demo.service.UserService;
import com.example.demo.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;



//@Service
//public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
//    @Autowired
//    private UserMapper userMapper;
//
//    @Override
//    public com.example.demo.common.Result<String> register(UserDTO userDTO) {
//        // 1. 查询用户名是否存在
//        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
//        queryWrapper.eq(User::getUsername, userDTO.getUsername());
//        User dbUser = userMapper.selectOne(queryWrapper);
//
//        if (dbUser != null) {
//            return com.example.demo.common.Result.error(ResultCode.USER_HAS_EXISTED);
//        }
//
//        // 2. 组装用户对象
//        User user = new User();
//        user.setUsername(userDTO.getUsername());
//        user.setPassword(userDTO.getPassword());
//
//        // 3. 插入数据库
//        userMapper.insert(user);
//
//        return com.example.demo.common.Result.success("注册成功！");
//    }
//
//    @Override
//    public com.example.demo.common.Result<String> login(UserDTO userDTO) {
//        // 1. 根据用户名查询
//        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
//        queryWrapper.eq(User::getUsername, userDTO.getUsername());
//        User dbUser = userMapper.selectOne(queryWrapper);
//
//        // 2. 用户不存在
//        if (dbUser == null) {
//            return com.example.demo.common.Result.error(ResultCode.USER_NOT_EXIST);
//        }
//
//        // 3. 密码校验
//        if (!dbUser.getPassword().equals(userDTO.getPassword())) {
//            return com.example.demo.common.Result.error(ResultCode.PASSWORD_ERROR);
//        }
//
//        // 4. 生成模拟 Token
//        String token = "Bearer " + UUID.randomUUID().toString().replace("-", "");
//        return com.example.demo.common.Result.success(token);
//    }
//
//    @Override
//    public com.example.demo.common.Result<String> getUserById(Long id) {
//        User user = userMapper.selectById(id);
//        if (user == null) {
//            return com.example.demo.common.Result.error(ResultCode.USER_NOT_EXIST);
//        }
//        return com.example.demo.common.Result.success("查询成功，用户名: " + user.getUsername());
//    }
//
//
//    @Override
//    public Result<Object> getUserPage(Integer pageNum, Integer pageSize) {
//        // 1. 创建分页对象（参数1：当前页码，参数2：每页显示条数）
//        Page<User> pageParam = new Page<>(pageNum, pageSize);
//
//        // 2. 执行分页查询（参数1：分页对象，参数2：查询条件 Wrapper，这里传 null 代表查全部
//        // 框架会自动执行一条 COUNT 语句查总数，再拼接 LIMIT 执行分页
//        Page<User> resultPage = baseMapper.selectPage(pageParam, null);
//
//        // 3. 返回结果（resultPage 中包含了 records 数据列表、total 总条数、pages 总页数等）
//        return Result.success(resultPage);
//    }
//}






//import cn.hutool.json.JSONUtil;
//import com.example.demo.model.entity.UserInfo;
//import com.example.demo.model.vo.UserDetailVO;
//import com.example.demo.mapper.UserInfoMapper;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import org.springframework.data.redis.core.StringRedisTemplate;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.concurrent.TimeUnit;
//
//@Service
//public class UserServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo> implements UserService {
//
//    @Autowired
//    private UserMapper userMapper;
//
//    @Autowired
//    private UserInfoMapper userInfoMapper;
//
//    @Autowired
//    private StringRedisTemplate redisTemplate;
//
//    private static final String CACHE_KEY_PREFIX = "user:detail:";
//
//    @Override
//    public Result<String> register(UserDTO userDTO) {
//        // 1. 查询该用户名是否已存在
//        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
//        queryWrapper.eq(User::getUsername, userDTO.getUsername());
//        User dbUser = userMapper.selectOne(queryWrapper);
//
//        if (dbUser != null) {
//            return Result.error(ResultCode.USER_HAS_EXISTED);
//        }
//
//        // 2. 保存用户
//        User user = new User();
//        user.setUsername(userDTO.getUsername());
//        user.setPassword(userDTO.getPassword());
//        userMapper.insert(user);
//
//        return Result.success("注册成功");
//    }
//
//    @Override
//    public Result login(UserDTO userDTO) {
//        // 1. 查询用户
//        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
//        queryWrapper.eq(User::getUsername, userDTO.getUsername());
//        User dbUser = userMapper.selectOne(queryWrapper);
//
//        if (dbUser == null) {
//            return Result.error(String.valueOf(ResultCode.USER_NOT_EXIST));
//        }
//
//        // 2. 校验密码
//        if (!dbUser.getPassword().equals(userDTO.getPassword())) {
//            return Result.error(ResultCode.PASSWORD_ERROR);
//        }
//
//        // 3. 生成Token
//        String token = "Bearer:" + UUID.randomUUID().toString().replace("-", "");
//        return Result.success(token);
//    }
//
//    @Override
//    public Result getUserById(Long id) {
//        User user = userMapper.selectById(id);
//        if (user == null) {
//            return Result.error(String.valueOf(ResultCode.USER_NOT_EXIST));
//        }
//        return Result.success("查询成功，用户名：" + user.getUsername());
//    }
//
//    @Override
//    public Result<Object> getUserPage(Integer pageNum, Integer pageSize) {
//        Page<User> pageParam = new Page<>(pageNum, pageSize);
//        IPage<User> resultPage = userMapper.selectPage(pageParam, null);
//        return Result.success(resultPage);
//    }
//
//    @Override
//    public Result getUserDetail(Long userId) {
//        String key = CACHE_KEY_PREFIX + userId;
//
//        // 1. 先查缓存
//        String json = redisTemplate.opsForValue().get(key);
//        if (json != null && !json.isBlank()) {
//            try {
//                UserDetailVO cacheVO = JSONUtil.toBean(json, UserDetailVO.class);
//                return Result.success(cacheVO);
//            } catch (Exception e) {
//                // 缓存数据异常，删除脏缓存
//                redisTemplate.delete(key);
//            }
//        }
//
//        // 2. 查数据库
//        UserDetailVO detail = userInfoMapper.getUserDetail(userId);
//        if (detail == null) {
//            return Result.error(String.valueOf(ResultCode.USER_NOT_EXIST));
//        }
//
//        // 3. 写缓存，10分钟过期
//        redisTemplate.opsForValue().set(
//                key,
//                JSONUtil.toJsonStr(detail),
//                10,
//                TimeUnit.MINUTES
//        );
//
//        return Result.success(detail);
//    }
//
//    @Override
//    @Transactional
//    public Result updateUserInfo(UserInfo userInfo) {
//        // 参数校验
//        if (userInfo == null || userInfo.getUserId() == null) {
//            return Result.error(String.valueOf(ResultCode.PARAM_ERROR));
//        }
//
//        // 更新数据库
//        int rows = userInfoMapper.updateById(userInfo);
//        if (rows <= 0) {
//            return Result.error(ResultCode.ERROR);
//        }
//
//        // 删除缓存
//        redisTemplate.delete(CACHE_KEY_PREFIX + userInfo.getUserId());
//
//        return Result.success("更新成功，缓存已同步");
//    }
//
//    @Override
//    @Transactional
//    public Result deleteUser(Long userId) {
//        // 参数校验
//        if (userId == null) {
//            return Result.error(String.valueOf(ResultCode.PARAM_ERROR)); // 修正错误码，原PASSWORD_ERROR不符合场景
//        }
//
//        // 删除 sys_user 基础信息 + user_info 扩展信息
//        int userRows = userMapper.deleteById(userId);
//        int infoRows = userInfoMapper.delete(
//                new LambdaQueryWrapper<UserInfo>().eq(UserInfo::getUserId, userId)
//        );
//
//        // 判断删除结果
//        if (userRows <= 0 && infoRows <= 0) {
//            return Result.error(String.valueOf(ResultCode.USER_NOT_EXIST));
//        }
//
//        // 删除 Redis 缓存（修正语法，移除key:）
//        redisTemplate.delete(CACHE_KEY_PREFIX + userId);
//
//        return Result.success("用户已注销，缓存已清除");
//    }
//}





import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.example.demo.mapper.UserInfoMapper;
import com.example.demo.model.entity.UserInfo;
import com.example.demo.model.vo.UserDetailVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.transaction.annotation.Transactional;
import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo> implements UserService {

    // 新增日志对象（核心：打印异常和关键信息）
    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserInfoMapper userInfoMapper;

    @Autowired
    private StringRedisTemplate redisTemplate;

    private static final String CACHE_KEY_PREFIX = "user:detail:";
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Result<String> register(UserDTO userDTO) {
        // 1. 查询该用户名是否已存在
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, userDTO.getUsername());
        User dbUser = userMapper.selectOne(queryWrapper);

        if (dbUser != null) {
            return Result.error(ResultCode.USER_HAS_EXISTED);
        }

        // 2. 保存用户
        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        userMapper.insert(user);

        return Result.success("注册成功");
    }

    @Override
    public Result login(UserDTO userDTO) {
        // 1. 查询用户
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, userDTO.getUsername());
        User dbUser = userMapper.selectOne(queryWrapper);

        if (dbUser == null) {
            return Result.error(String.valueOf(ResultCode.USER_NOT_EXIST));
        }

        // 2. 校验密码
        if (!dbUser.getPassword().equals(userDTO.getPassword())) {
            return Result.error(ResultCode.PASSWORD_ERROR);
        }

        // 3. 生成Token
//        String token = "Bearer:" + UUID.randomUUID().toString().replace("-", "");
//        return Result.success(token);
        String jwt = jwtUtil.generateToken(userDTO.getUsername());
        return  Result.success(jwt);
    }

    @Override
    public Result getUserById(Long id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            return Result.error(String.valueOf(ResultCode.USER_NOT_EXIST));
        }
        return Result.success("查询成功，用户名：" + user.getUsername());
    }

    @Override
    public Result<Object> getUserPage(Integer pageNum, Integer pageSize) {
        Page<User> pageParam = new Page<>(pageNum, pageSize);
        IPage<User> resultPage = userMapper.selectPage(pageParam, null);
        // 新增：打印分页total日志（解决之前total日志问题）
        logger.info("用户分页查询 - 总条数(total): {}, 当前页: {}, 每页条数: {}",
                resultPage.getTotal(), pageNum, pageSize);
        return Result.success(resultPage);
    }

    @Override
    public Result getUserDetail(Long userId) {
        String key = CACHE_KEY_PREFIX + userId;

        // 1. 先查缓存
        String json = redisTemplate.opsForValue().get(key);
        if (StringUtils.isNotBlank(json)) {
            try {
                UserDetailVO cacheVO = JSONUtil.toBean(json, UserDetailVO.class);
                return Result.success(cacheVO);
            } catch (Exception e) {
                // 缓存数据异常，删除脏缓存
                logger.warn("缓存数据异常，删除脏缓存 - key: {}", key, e);
                redisTemplate.delete(key);
            }
        }

        // 2. 查数据库
        UserDetailVO detail = userInfoMapper.getUserDetail(userId);
        if (detail == null) {
            return Result.error(String.valueOf(ResultCode.USER_NOT_EXIST));
        }

        // 3. 写缓存，10分钟过期
        redisTemplate.opsForValue().set(
                key,
                JSONUtil.toJsonStr(detail),
                10,
                TimeUnit.MINUTES
        );

        return Result.success(detail);
    }

    @Override
    @Transactional
    public Result<Object> updateUserInfo(UserInfo userInfo) {
        // 1. 参数校验
        if (userInfo == null || userInfo.getUserId() == null) {
            logger.warn("更新用户信息失败 - 参数为空：userInfo={}", userInfo);
            return Result.error(String.valueOf(ResultCode.PARAM_ERROR));
        }

        try {
            // 2. 先查询：根据userId找到user_info表的主键id
            LambdaQueryWrapper<UserInfo> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(UserInfo::getUserId, userInfo.getUserId());
            UserInfo existUserInfo = userInfoMapper.selectOne(queryWrapper);

            // 3. 校验用户是否存在
            if (existUserInfo == null) {
                logger.warn("更新用户信息失败 - userId={} 不存在", userInfo.getUserId());
                return Result.error(String.valueOf(ResultCode.USER_NOT_EXIST));
            }

            // 4. 关键：赋值主键id，让updateById能正确更新
            userInfo.setId(existUserInfo.getId());

            // 5. 执行更新
            int rows = userInfoMapper.updateById(userInfo);
            if (rows <= 0) {
                logger.info("用户信息无变更 - userId={}", userInfo.getUserId());
                return Result.error("用户信息无变更，更新失败");
            }

            // 6. 删除缓存
            redisTemplate.delete(CACHE_KEY_PREFIX + userInfo.getUserId());
            logger.info("用户信息更新成功 - userId={}，缓存已删除", userInfo.getUserId());

            return Result.success("更新成功，缓存已同步");
        } catch (Exception e) {
            // 7. 捕获异常并打印完整堆栈
            logger.error("更新用户信息异常 - userId={}", userInfo.getUserId(), e);
            return Result.error("更新失败：" + e.getMessage());
        }
    }

    @Override
    @Transactional
    public Result deleteUser(Long userId) {
        // 参数校验
        if (userId == null) {
            logger.warn("删除用户失败 - 参数为空：userId=null");
            return Result.error(String.valueOf(ResultCode.PARAM_ERROR));
        }

        try {
            // 删除 sys_user 基础信息 + user_info 扩展信息
            int userRows = userMapper.deleteById(userId);
            int infoRows = userInfoMapper.delete(
                    new LambdaQueryWrapper<UserInfo>().eq(UserInfo::getUserId, userId)
            );

            // 判断删除结果
            if (userRows <= 0 && infoRows <= 0) {
                logger.warn("删除用户失败 - userId={} 不存在", userId);
                return Result.error(String.valueOf(ResultCode.USER_NOT_EXIST));
            }

            // 删除 Redis 缓存
            redisTemplate.delete(CACHE_KEY_PREFIX + userId);
            logger.info("用户删除成功 - userId={}，缓存已清除", userId);

            return Result.success("用户已注销，缓存已清除");
        } catch (Exception e) {
            logger.error("删除用户异常 - userId={}", userId, e);
            return Result.error("删除失败：" + e.getMessage());
        }
    }
}