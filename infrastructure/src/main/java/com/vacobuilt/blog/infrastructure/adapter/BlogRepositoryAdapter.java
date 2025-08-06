package com.vacobuilt.blog.infrastructure.adapter;

import com.vacobuilt.blog.domain.entity.BlogPost;
import com.vacobuilt.blog.domain.port.output.BlogRepository;
import com.vacobuilt.blog.domain.valueobject.BlogPostId;
import com.vacobuilt.blog.infrastructure.datasource.BlogDatasource;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class BlogRepositoryAdapter implements BlogRepository {

    private final BlogDatasource blogDatasource;

    @Override
    public BlogPost save(BlogPost blogPost) {
        return null;
    }

    @Override
    public Optional<BlogPost> findById(BlogPostId id) {
        return Optional.empty();
    }

    @Override
    public List<BlogPost> findAll() {
        return null;
    }

    @Override
    public Optional<BlogPost> update(BlogPostId id, BlogPost blogPost) {
        return Optional.empty();
    }

    @Override
    public void deleteById(BlogPostId id) {

    }
}
