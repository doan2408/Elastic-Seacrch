package com.example.jwt.ElasticRepository;

import com.example.jwt.Document.UserDocument;
import org.springframework.data.elasticsearch.core.document.Document;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

public interface UserElasticsearchRepository extends ElasticsearchRepository<UserDocument, Integer> {
    List<UserDocument> findByUsername(String username);
    List<UserDocument> findByProvider(String provider);
}
