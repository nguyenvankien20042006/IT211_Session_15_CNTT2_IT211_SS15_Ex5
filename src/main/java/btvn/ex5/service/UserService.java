package btvn.ex5.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    private final Map<String, String> users = new HashMap<>();

    public boolean exists(String username) {
        return users.containsKey(username);
    }

    public void save(String username,
                     String encodedPassword) {

        users.put(username, encodedPassword);
    }

    public String getPassword(String username) {
        return users.get(username);
    }
}