package com.example.jwt.Controller;

import com.example.jwt.Document.UserDocument;
import com.example.jwt.Enity.User;
import com.example.jwt.Repository.UserRepository;
import com.example.jwt.Services.UserServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserServices userServices;
    private final UserRepository userRepository;

    @GetMapping("/sync")
    public String sync() {
        userServices.syncFromDatabase();
        return  "Sync Success!";
    }

    // search by Elastic search
    @GetMapping
    public ResponseEntity<List<UserDocument>> getUserES(@RequestParam String username) {
        List<UserDocument> userDocumentList = userServices.searchByUserName(username);
        userServices.syncFromDatabase();
        return ResponseEntity.ok(userDocumentList);
    }


    @GetMapping("/Db")
    public ResponseEntity<List<User>> getUserDB(@RequestParam String username) {
        List<User> userList = userRepository.findByUsernameContaining(username);
        return ResponseEntity.ok(userList);
    }
}
