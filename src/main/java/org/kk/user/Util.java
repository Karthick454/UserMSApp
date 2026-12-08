package org.kk.user;

import lombok.RequiredArgsConstructor;
import org.kk.notification.model.UserCreatedEvent;
import org.kk.user.model.User;
import org.kk.user.model.UserDto;
import org.springframework.stereotype.Service;

import static org.kk.user.PasswordUtil.hashPassword;

@Service
@RequiredArgsConstructor
public class Util {

    public User userMapper(UserDto dto) {
        return User.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .userName(dto.getUserName())
                .passwordHash(hashPassword(dto.getRawPassword()))
                .createdAt(dto.getCreatedAt())
                .roles(dto.getRoles())
                .build();
    }

    public UserDto userMapper(User user) {
        return UserDto.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .userName(user.getUserName())
                .email(user.getEmail())
                .roles(user.getRoles())
                .createdAt(user.getCreatedAt())
                .build();
    }

    public UserCreatedEvent userCreatedEventMapper(UserDto dto) {
        return UserCreatedEvent.builder()
                .id(dto.getId())
                .userName(dto.getUserName())
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .createdAt(dto.getCreatedAt())
                .build();
    }
}
