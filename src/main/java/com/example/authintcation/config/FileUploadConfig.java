package com.example.authintcation.config;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class FileUploadConfig{

    public String getSliderUploadPath() {
        return "upload/slider/";
    }
}