// PostRepository.java
package com.blogapi.repository;
import com.blogapi.model.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PostRepository extends JpaRepository<Post, Long> {}