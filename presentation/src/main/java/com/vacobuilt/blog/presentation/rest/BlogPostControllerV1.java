package com.vacobuilt.blog.presentation.rest;


import com.vacobuilt.blog.presentation.dto.BlogPostResponseV1;
import com.vacobuilt.blog.presentation.dto.CreateBlogPostV1;
import com.vacobuilt.blog.presentation.dto.UpdateBlogPostV1;
import com.vacobuilt.blog.presentation.service.BlogApplicationServiceV1;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/api/v1/blog-posts")
public class BlogPostControllerV1 {

    private final BlogApplicationServiceV1 blogApplicationServiceV1;

    @GetMapping
    public ResponseEntity<List<BlogPostResponseV1>> listAll() {
        return ResponseEntity.ok(blogApplicationServiceV1.findAllPosts());
    }

    @GetMapping("{id}")
    public ResponseEntity<BlogPostResponseV1> findById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(blogApplicationServiceV1.findPostById(id));
    }

    @PostMapping
    public ResponseEntity<BlogPostResponseV1> create(@RequestBody CreateBlogPostV1 createBlogPostV1) {
        return ResponseEntity.status(HttpStatus.CREATED).body(blogApplicationServiceV1.createPost(createBlogPostV1));
    }

    @PutMapping("{id}")
    public ResponseEntity<BlogPostResponseV1> update(@PathVariable("id") UUID id, @RequestBody UpdateBlogPostV1 body) {
        return ResponseEntity.ok(blogApplicationServiceV1.updatePost(id, body));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> delete(@PathVariable("id") UUID id) {
        blogApplicationServiceV1.deletePostById(id);
        return ResponseEntity.noContent().build();
    }
}
