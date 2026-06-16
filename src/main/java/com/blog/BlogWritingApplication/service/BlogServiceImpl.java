package com.blog.BlogWritingApplication.service;

import com.blog.BlogWritingApplication.dao.BlogRepository;
import com.blog.BlogWritingApplication.entity.Blog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlogServiceImpl implements BlogService{
    private BlogRepository blogRepository;
    @Autowired
    public BlogServiceImpl(BlogRepository blogRepository){
        this.blogRepository=blogRepository;
    }

    @Override
    public List<Blog> findAll() {
        return blogRepository.findAll();
    }

    @Override
    public Blog findById(int id) {
        Optional<Blog> result = blogRepository.findById(id);
        Blog theBlog;
        if(result.isPresent()){
            theBlog=result.get();
        }else{
            throw new RuntimeException("Blog not found for id- "+ id);
        }
        return theBlog;
    }

    @Override
    public Blog save(Blog blog) {
        return blogRepository.save(blog);
    }

    @Override
    public void deleteById(int id) {
        blogRepository.deleteById(id);
    }
}
