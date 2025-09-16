package com.example.jwt.Services;

import com.example.jwt.Document.UserDocument;
import com.example.jwt.ElasticRepository.UserElasticsearchRepository;
import com.example.jwt.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServices {
    private final UserRepository userRepository;
    private final UserElasticsearchRepository elasticRepository;

    public void syncFromDatabase() {
        List<UserDocument> list = userRepository.findAll().stream()
                .map(u -> {
                    UserDocument uDoc = new UserDocument();
                    uDoc.setId(u.getId());
                    uDoc.setUsername(u.getUsername());
                    uDoc.setPassword(u.getPassword());
                    uDoc.setEnabled(u.getEnabled());
                    uDoc.setProvider(u.getProvider());
                    return uDoc;
                }).toList();
        elasticRepository.saveAll(list);
    }

    // ES
    public List<UserDocument> searchByUserName(String username) {
        return elasticRepository.findByUsername(username);
    }

    // DB
    public List<UserDocument> searchByUserNameDb(String userNameDb) {
        return elasticRepository.findByUsername(userNameDb);
    }
}
