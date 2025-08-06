package com.vacobuilt.blog.presentation.mapper;

import com.vacobuilt.blog.domain.entity.BlogPost;
import com.vacobuilt.blog.presentation.dto.BlogPostResponseV1;
import com.vacobuilt.blog.presentation.dto.CreateBlogPostV1;
import com.vacobuilt.blog.presentation.dto.UpdateBlogPostV1;

public interface BlogMapper {
    BlogPost createBlogPostV1ToBlogPost(CreateBlogPostV1 createBlogPostV1);
    BlogPostResponseV1 blogPostToBlogPostResponseV1(BlogPost blogPost);

    BlogPost updateBlogPostV1ToBlogPost(UpdateBlogPostV1 blogPost);
}
