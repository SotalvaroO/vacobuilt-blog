package com.vacobuilt.blog.infrastructure.datasource;

import com.vacobuilt.blog.infrastructure.entity.BlogPostEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BlogDatasource extends JpaRepository<BlogPostEntity, UUID> {
}
