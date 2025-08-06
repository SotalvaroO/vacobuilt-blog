package com.vacobuilt.blog.presentation.config;

import com.vacobuilt.blog.application.adapter.BlogServiceAdapter;
import com.vacobuilt.blog.application.port.input.BlogService;
import com.vacobuilt.blog.domain.port.output.BlogRepository;
import com.vacobuilt.blog.infrastructure.adapter.BlogRepositoryAdapter;
import com.vacobuilt.blog.infrastructure.datasource.BlogDatasource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public BlogRepository blogRepository(BlogDatasource blogDatasource){
        return new BlogRepositoryAdapter(blogDatasource);
    }

    @Bean
    public BlogService blogService(BlogRepository blogRepository){
        return new BlogServiceAdapter(blogRepository);
    }

}
