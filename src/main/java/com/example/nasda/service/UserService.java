package com.example.nasda.service;

import com.example.nasda.domain.UserEntity;
import com.example.nasda.domain.UserRepository; // 깔끔하게 수정된 경로
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder; // build.gradle 설정 후 임포트 가능
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * 회원가입 로직
     */
    @Transactional
    public Integer join(UserEntity user) {
        // 1. 중복 검증
        validateDuplicateUser(user);

        // 2. 비밀번호 암호화 후 새로운 엔티티 생성
        String encodedPassword = passwordEncoder.encode(user.getPassword());

        UserEntity signupUser = UserEntity.builder()
                .loginId(user.getLoginId())
                .password(encodedPassword)
                .email(user.getEmail())
                .nickname(user.getNickname())
                .role(user.getRole())
                .status(user.getStatus())
                .build();

        // 3. 저장
        userRepository.save(signupUser);
        return signupUser.getUserId();
    }

    private void validateDuplicateUser(UserEntity user) {
        if (userRepository.existsByLoginId(user.getLoginId())) {
            throw new IllegalStateException("이미 존재하는 아이디입니다.");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalStateException("이미 등록된 이메일입니다.");
        }
        if (userRepository.existsByNickname(user.getNickname())) {
            throw new IllegalStateException("이미 사용 중인 닉네임입니다.");
        }
    }
}