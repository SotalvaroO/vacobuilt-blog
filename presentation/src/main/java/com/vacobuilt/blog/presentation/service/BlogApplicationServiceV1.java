package com.vacobuilt.blog.presentation.service;

import com.vacobuilt.blog.application.port.input.BlogService;
import com.vacobuilt.blog.domain.entity.BlogPost;
import com.vacobuilt.blog.domain.exception.NotFoundException;
import com.vacobuilt.blog.domain.valueobject.BlogPostId;
import com.vacobuilt.blog.presentation.dto.BlogPostResponseV1;
import com.vacobuilt.blog.presentation.dto.CreateBlogPostV1;
import com.vacobuilt.blog.presentation.dto.UpdateBlogPostV1;
import com.vacobuilt.blog.presentation.mapper.BlogMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Service
public class BlogApplicationServiceV1 {

    private final BlogService blogService;
    private final BlogMapper blogMapper;

    public BlogPostResponseV1 createPost(CreateBlogPostV1 blogPost) {

        return blogMapper.blogPostToBlogPostResponseV1(blogService.createPost(blogMapper.createBlogPostV1ToBlogPost(blogPost)));
    }

    public BlogPostResponseV1 findPostById(UUID id) {
        return Optional.of(blogService.findPostById(new BlogPostId(id))).map(blogMapper::blogPostToBlogPostResponseV1).get();
    }

    public List<BlogPostResponseV1> findAllPosts() {
        return blogService.findAllPosts().stream().map(blogMapper::blogPostToBlogPostResponseV1).toList();
    }

    public BlogPostResponseV1 updatePost(UUID id, UpdateBlogPostV1 blogPost) {
        return blogMapper.blogPostToBlogPostResponseV1(blogService.updatePost(new BlogPostId(id), blogMapper.updateBlogPostV1ToBlogPost(blogPost)));
    }

    public void deletePostById(UUID id) {
        blogService.deletePostById(new BlogPostId(id));
    }

}
