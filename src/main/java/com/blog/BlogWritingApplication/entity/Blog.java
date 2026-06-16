package com.blog.BlogWritingApplication.entity;

import jakarta.persistence.*;

@Entity
@Table(name="blog")
public class Blog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int id;

    @Column(name="writer")
    private String writer;

    @Column(name="content")
    private String content;

    @Column(name="date")
    private String date;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getWriter() {
        return writer;
    }

    public void setWriter(String writer) {
        this.writer = writer;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Blog() {

    }

    public Blog(int id, String writer, String content, String date) {
        this.id = id;
        this.writer = writer;
        this.content = content;
        this.date = date;
    }

    @Override
    public String toString() {
        return "Blog{" +
                "id=" + id +
                ", writer='" + writer + '\'' +
                ", blog='" + content + '\'' +
                ", date='" + date + '\'' +
                '}';
    }
}
