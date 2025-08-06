package com.vacobuilt.blog.domain.entity;

import com.vacobuilt.blog.domain.valueobject.BlogPostId;

import java.time.ZonedDateTime;
import java.util.UUID;

public class BlogPost extends BaseEntity<BlogPostId> {
    private final String title;
    private final String contents;
    private final Category category;
    private final ZonedDateTime createdAt;

    public void initialize() {
        super.setId(new BlogPostId(UUID.randomUUID()));
    }

    public String getTitle() {
        return title;
    }

    public String getContents() {
        return contents;
    }

    public Category getCategory() {
        return category;
    }

    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }

    private BlogPost(Builder builder) {
        super.setId(builder.id);
        title = builder.title;
        contents = builder.contents;
        category = builder.category;
        createdAt = builder.createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }




    public static final class Builder {
        private BlogPostId id;
        private String title;
        private String contents;
        private Category category;
        private ZonedDateTime createdAt;

        private Builder() {
        }

        public Builder id(BlogPostId val) {
            id = val;
            return this;
        }

        public Builder title(String val) {
            title = val;
            return this;
        }

        public Builder contents(String val) {
            contents = val;
            return this;
        }

        public Builder category(Category val) {
            category = val;
            return this;
        }

        public Builder createdAt(ZonedDateTime val) {
            createdAt = val;
            return this;
        }

        public BlogPost build() {
            return new BlogPost(this);
        }
    }
}
