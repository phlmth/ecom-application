package xyz.thaumazein.ecomapplication.service;

import org.springframework.stereotype.Service;
import xyz.thaumazein.ecomapplication.entities.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    List<User> userList = new ArrayList<>();
    private Long userId = 1L;

    public List<User> fetchAllUsers() {
        return userList;
    }

    public void addUser(User userRequest) {
        userRequest.setId(userId++);
        userList.add(userRequest);
    }


    public Optional<User> getUser(Long id) {
        return userList.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public boolean updateUser(Long id, User userRequest) {
        return userList.stream()
                .filter(user -> user.getId().equals(id)).findFirst()
                .map(existingUser -> {
                    existingUser.setFirstName(userRequest.getFirstName());
                    existingUser.setLastName(userRequest.getLastName());
                    return true;
                }).orElse(false);
    }

}
