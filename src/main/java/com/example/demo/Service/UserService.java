package com.example.demo.Service;


import com.example.demo.Model.Role;
import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public String register(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        if(user.getRole() == null){
            user.setRole(Role.USER);
        }
        userRepository.save(user);
        return "User Registration Successfully";
    }

    public String login(String email , String password){
        User user = userRepository.findByEmail(email).orElseThrow();

        if (passwordEncoder.matches(password, user.getPassword())){
            return jwtUtil.generateToken(email);
        }
        throw new RuntimeException("Invalid user");
    }


//    public String register(User user){
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        user.setRole(Role.ADMIN);
////        user.setRole(Role.valueOf("ROLE_USER"));
//        userRepository.save(user);
//        return  "User Registration Successfully";
//    }






}
