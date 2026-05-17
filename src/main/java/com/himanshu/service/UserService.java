package com.himanshu.service;

import com.himanshu.model.User;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String DUMMY_API =
            "https://jsonplaceholder.typicode.com/users";

    public List<User> fetchUsers() {

        User[] users = restTemplate.getForObject(DUMMY_API, User[].class);

        // Return at least 5 users
        return Arrays.stream(users)

                .collect(Collectors.toList());
    }
}