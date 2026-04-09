package com.blogapi.model.dto;

import jakarta.validation.constraints.NotBlank;

public class PostRequest {

    @NotBlank
    public String title;

    @NotBlank
    public String content;

    public String author;
    public Long categoryId;
}