package com.mendes15.api.api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mendes15.api.api.model.User;

@Service
public class UserService {
    private List<User> userList = List.of(
            new User("Jack Bauer", "jack.bauer@mail.com", 1),
            new User("Jack Brian", "jack.brian@mail.com", 2),
            new User("Jack Sparrow", "jack.sparrow@mail.com", 3),
            new User("John Doe", "john.doe@mail.com", 4),
            new User("Rose Mary", "rose.mary@mail.com", 5)
            );

    public List<User> createUserList() {
        return userList;
    }

    public User getUserById(Integer id) {
        return userList.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

}
