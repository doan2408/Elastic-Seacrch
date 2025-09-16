package com.example.jwt.Document;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.elasticsearch.annotations.Document;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(indexName = "users")
public class UserDocument {
    @Id
    private Integer id;
    private String username;
    private String password;
    private Boolean enabled;
    private String provider;
}
