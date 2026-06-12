package com.training.spring_sample.service;

import com.training.spring_sample.controller.vo.UserEntity;
import com.training.spring_sample.repository.dto.UserRepository;
import com.training.spring_sample.controller.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    List<UserVO> userVOList = new ArrayList<>();

    @Autowired
    UserRepository userRepository;

    public UserVO addUser(UserVO userVO){
        //userVOList.add(userVO);

        UserEntity user = convertUserVOtoEntity(userVO);
        userRepository.save(user);
        return userVO;
    }

    private static UserEntity convertUserVOtoEntity(UserVO userVO) {
        UserEntity user = new UserEntity();
        user.setId(userVO.getId());
        user.setName(userVO.getName());
        return user;
    }

    public List<UserEntity> getAllUsers(){
        return userRepository.findAll();
    }

    public UserEntity getUserById(int id) {
//        List<UserVO> userVOS = userVOList.stream().filter(ele -> ele.getId() == id).collect(Collectors.toList());
//        if (CollectionUtils.isEmpty(userVOS)) {
//            return new UserVO();
//        }
        Optional<UserEntity> userEntityOptional = userRepository.findById(id);
        return userEntityOptional.orElseGet(UserEntity::new);
    }
}
