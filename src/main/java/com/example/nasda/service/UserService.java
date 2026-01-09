package com.example.nasda.service;

import com.example.nasda.domain.UserEntity;
import com.example.nasda.domain.UserRepository;
import com.example.nasda.dto.UserJoinDto;
import com.example.nasda.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    /**
     * 회원가입 로직
     */
    @Transactional
    public Integer join(UserJoinDto dto) {
        // 1. 통합 중복 검증 로직 호출
        validateDuplicateMember(dto);

        // 2. Mapper를 통해 DTO를 엔티티로 변환
        UserEntity userEntity = userMapper.toEntity(dto);

        // 3. 비밀번호 암호화 후 엔티티에 세팅
        userEntity.setPassword(passwordEncoder.encode(dto.getPassword()));

        // 4. DB 저장
        userRepository.save(userEntity);

        return userEntity.getUserId();
    }

    /**
     * 아이디, 이메일, 닉네임 중복 검증
     */
    private void validateDuplicateMember(UserJoinDto dto) {
        if (userRepository.existsByLoginId(dto.getLoginId())) {
            throw new IllegalStateException("이미 존재하는 아이디입니다.");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalStateException("이미 등록된 이메일입니다.");
        }
        if (userRepository.existsByNickname(dto.getNickname())) {
            throw new IllegalStateException("이미 사용 중인 닉네임입니다.");
        }
    }
}
//    // 이 메서드를 UserService에 추가해야 UserController의 빨간 줄이 사라집니다.
//    public boolean isNicknameAvailable(String nickname) {
//        // Repository를 통해 닉네임 중복 여부를 확인하는 로직
//        return !userRepository.existsByNickname(nickname);
//    }
