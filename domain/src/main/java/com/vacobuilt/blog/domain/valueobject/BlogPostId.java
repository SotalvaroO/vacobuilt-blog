package com.vacobuilt.blog.domain.valueobject;

import java.util.UUID;

public class BlogPostId extends BaseId<UUID> {
    public BlogPostId(UUID value) {
        super(value);
    }
}
