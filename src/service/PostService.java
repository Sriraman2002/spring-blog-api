package com.blogapi.service;

import com.blogapi.model.entity.*;
import com.blogapi.repository.*;
import com.blogapi.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepo;
    private final CategoryRepository categoryRepo;

    public PostService(PostRepository p, CategoryRepository c) {
        this.postRepo = p;
        this.categoryRepo = c;
    }

    public List<Post> getAll() {
        return postRepo.findAll();
    }

    public Post getById(Long id) {
        return postRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));
    }

    public Post create(Post post) {
        return postRepo.save(post);
    }

    public void delete(Long id) {
        postRepo.deleteById(id);
    }
}