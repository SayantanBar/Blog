package com.project.bolg.services;

import com.project.bolg.domain.UpdatePostRequest;
import com.project.bolg.domain.entity.CreatePostRequest;
import com.project.bolg.domain.entity.Post;
import com.project.bolg.domain.entity.User;

import java.util.List;
import java.util.UUID;


public interface PostService {
    Post getPost(UUID id);

    List<Post> getAllPosts(UUID categoryId, UUID tagId);

    List<Post> getDraftPosts(User user);

    Post createPost(User user, CreatePostRequest createPostRequest);

    Post updatePost(UUID id, UpdatePostRequest updatePostRequest);

    void deletePost(UUID id);
}
