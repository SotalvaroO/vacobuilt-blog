package com.vacobuilt.blog.application.adapter;

import com.vacobuilt.blog.application.port.input.BlogService;
import com.vacobuilt.blog.domain.entity.BlogPost;
import com.vacobuilt.blog.domain.exception.NotFoundException;
import com.vacobuilt.blog.domain.port.output.BlogRepository;
import com.vacobuilt.blog.domain.valueobject.BlogPostId;

import java.util.List;

public class BlogServiceAdapter implements BlogService {

    private final BlogRepository blogRepository;

    public BlogServiceAdapter(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    @Override
    public BlogPost createPost(BlogPost blogPost) {
        blogPost.initialize();
        return blogRepository.save(blogPost);
    }

    @Override
    public BlogPost findPostById(BlogPostId id) {
        return blogRepository.findById(id).orElseThrow(() ->
                new NotFoundException(String.format("Blog with id %s not found", id)));
    }

    @Override
    public List<BlogPost> findAllPosts() {
        return blogRepository.findAll();
    }

    @Override
    public BlogPost updatePost(BlogPostId id, BlogPost blogPost) {
        BlogPost savedBlog = blogRepository.findById(id).orElseThrow(() ->
                new NotFoundException(String.format("Blog with id %s not found", id)));
        return blogRepository.save(
                BlogPost.builder()
                        .id(savedBlog.getId())
                        .title(savedBlog.getTitle())
                        .contents(savedBlog.getContents())
                        .createdAt(savedBlog.getCreatedAt())
                        .build()
        );
    }

    @Override
    public void deletePostById(BlogPostId id) {
        blogRepository.findById(id).orElseThrow(() ->
                new NotFoundException(String.format("Blog with id %s not found", id)));
        blogRepository.deleteById(id);
    }
}
