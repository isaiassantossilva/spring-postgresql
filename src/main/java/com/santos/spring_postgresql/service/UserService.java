package com.santos.spring_postgresql.service;

import com.santos.spring_postgresql.dto.UserDTO;
import com.santos.spring_postgresql.entity.UserEntity;
import com.santos.spring_postgresql.mapper.UserMapper;
import com.santos.spring_postgresql.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;

    public void create(UserDTO userDTO) {
        log.info("Salving user: {}", userDTO);
        UserEntity userEntity = this.userMapper.toUserEntity(userDTO);
        this.userRepository.save(userEntity);
    }
}
