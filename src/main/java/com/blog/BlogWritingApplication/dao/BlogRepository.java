package com.blog.BlogWritingApplication.dao;

import com.blog.BlogWritingApplication.entity.Blog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Blog, Integer> {
}
