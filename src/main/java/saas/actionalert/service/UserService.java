package saas.actionalert.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import saas.actionalert.domain.User;
import saas.actionalert.repository.UserRepository;

import java.util.Optional;


@Service
@RequiredArgsConstructor
public class UserService {

    private  final UserRepository userRepository;

    public User getOrCreateUser(String email){
        Optional<User> existingUser = userRepository.findByEmail(email);

        if (existingUser.isPresent()){
            return existingUser.get();
        }

        User newUser = new User();
        newUser.setEmail(email);
        return userRepository.save(newUser);
    }
}
