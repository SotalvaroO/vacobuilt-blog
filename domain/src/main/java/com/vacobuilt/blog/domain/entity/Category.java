package com.vacobuilt.blog.domain.entity;

import com.vacobuilt.blog.domain.valueobject.CategoryId;

import java.util.UUID;

public class Category extends BaseEntity<CategoryId> {

    private final String name;

    private Category(Builder builder) {
        super.setId(builder.id);
        name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }


    public static final class Builder {
        private CategoryId id;
        private String name;

        private Builder() {
        }

        public Builder id(CategoryId val) {
            id = val;
            return this;
        }

        public Builder name(String val) {
            name = val;
            return this;
        }

        public Category build() {
            return new Category(this);
        }
    }
}
