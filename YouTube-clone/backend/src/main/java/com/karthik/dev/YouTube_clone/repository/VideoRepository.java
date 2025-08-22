package com.karthik.dev.YouTube_clone.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.karthik.dev.YouTube_clone.model.Video;

public interface VideoRepository extends MongoRepository<Video, String> {

}
