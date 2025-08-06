package com.vacobuilt.blog.application.port.input;

import com.vacobuilt.blog.domain.entity.BlogPost;
import com.vacobuilt.blog.domain.valueobject.BlogPostId;

import java.util.List;

public interface BlogService {
    BlogPost createPost(BlogPost blogPost);

    BlogPost findPostById(BlogPostId id);

    List<BlogPost> findAllPosts();

    BlogPost updatePost(BlogPostId id, BlogPost blogPost);

    void deletePostById(BlogPostId id);
}
