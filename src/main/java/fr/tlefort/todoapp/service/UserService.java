package fr.tlefort.todoapp.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import fr.tlefort.todoapp.repository.UserRepository;
import fr.tlefort.todoapp.model.User;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createdUser(String name){
        User user = new User();
        user.setName(name);
        return userRepository.save(user);
    }
}
