package org.kk.user;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kk.notification.model.UserCreatedEvent;
import org.kk.user.model.Role;
import org.kk.user.model.User;
import org.kk.user.model.UserDto;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final KafkaTemplate<String, UserCreatedEvent> kafkaTemplate;
    private final UserRepository userRepo;
    private static final String TOPIC = "user-created-events";
    private final Util util;

    public UserDto createUser(UserDto user) {
        if (user.getRoles() == null) {
            Set<Role> defaultRole = new HashSet<>();
            defaultRole.add(Role.ROLE_USER);
            user.setRoles(defaultRole);
        }

        UserDto dto = util.userMapper(userRepo.save(util.userMapper(user)));

        kafkaTemplate.send(TOPIC, String.valueOf(dto.getId()), util.userCreatedEventMapper(dto));
        log.info("Published UserCreatedEvent for email={}", dto.getEmail());

        return dto;
    }

    public Optional<User> getUser(String userName) {
        return userRepo.findByUserName(userName);
    }

    public Set<Role> getRoleByUserName(String userName) {
        return getUser(userName)
                .map(User::getRoles)
                .orElseThrow();
    }
}
