package com.blog.BlogWritingApplication.controller;


import com.blog.BlogWritingApplication.entity.Blog;
import com.blog.BlogWritingApplication.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/blogs")
public class BlogController {
    private BlogService blogService;
    @Autowired
    public BlogController(BlogService blogService){
        this.blogService=blogService;
    }
    @GetMapping("/")
    public String findAll(Model theModel){
        List<Blog> blogs = blogService.findAll();
        theModel.addAttribute("blogs", blogs);
        return "homepage";
    }
    @GetMapping("/showBlogForm")
    public String showBlogForm(Model theModel){
        theModel.addAttribute("blog", new Blog());
        return "blog-form";
    }
    @PostMapping("/submitBlog")
    public String submitBlog(@ModelAttribute("blog") Blog blog, Model theModel){
        System.out.println("=== METHOD CALLED ===");
        System.out.println(blog);
        blogService.save(blog);
        return "redirect:/blogs/";
    }
    @GetMapping("/showUpdateForm")
    public String showUpdateForm(@RequestParam int id, Model theModel){
        Blog theBlog = blogService.findById(id);
        theModel.addAttribute("blog", theBlog);
        return "blog-form";
    }
    @GetMapping("/deleteBlog")
    public String deleteBlog(@RequestParam int id){
        blogService.deleteById(id);
        return "redirect:/blogs/";
    }
}
