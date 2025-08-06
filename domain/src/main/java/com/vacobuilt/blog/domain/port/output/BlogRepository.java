package com.vacobuilt.blog.domain.port.output;

import com.vacobuilt.blog.domain.entity.BlogPost;
import com.vacobuilt.blog.domain.valueobject.BlogPostId;

import java.util.List;
import java.util.Optional;

public interface BlogRepository {

    BlogPost save(BlogPost blogPost);

    Optional<BlogPost> findById(BlogPostId id);

    List<BlogPost> findAll();

    Optional<BlogPost> update(BlogPostId id, BlogPost blogPost);

    void deleteById(BlogPostId id);

}
