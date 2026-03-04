package xyz.thaumazein.ecomapplication.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import xyz.thaumazein.ecomapplication.entities.User;
import xyz.thaumazein.ecomapplication.repositories.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> fetchAllUsers() {
        return userRepository.findAll();
    }

    public void addUser(User userRequest) {
        userRepository.save(userRequest);
    }


    public Optional<User> getUser(Long id) {
        return userRepository.findById(id);
    }

    public boolean updateUser(Long id, User userRequest) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setFirstName(userRequest.getFirstName());
                    user.setLastName(userRequest.getLastName());
                    userRepository.save(user);
                    return true;
                }).orElse(false);

    }

}
