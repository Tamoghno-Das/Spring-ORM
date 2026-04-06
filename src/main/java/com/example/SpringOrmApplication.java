package com.example;

import com.example.entity.User;
import com.example.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
@AllArgsConstructor
public class SpringOrmApplication implements CommandLineRunner {

    @Autowired
    private final UserRepository userRepository;

     static void main(String[] args) {
        SpringApplication.run(SpringOrmApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        User u1 = new User("Tamo","t@gmail.com");
        User u2 = User.builder().userName("Amit").email("a@gamil.com").build();

        List<User>users  = new ArrayList<>();
        users.add(u1);
        users.add(u2);

        userRepository.saveAll(users);
        IO.println("All Users Saved");
    }
}
