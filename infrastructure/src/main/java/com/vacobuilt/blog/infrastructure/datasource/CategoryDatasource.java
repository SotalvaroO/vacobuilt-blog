package com.vacobuilt.blog.infrastructure.datasource;

import com.vacobuilt.blog.infrastructure.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoryDatasource extends JpaRepository<CategoryEntity, UUID> {
}
