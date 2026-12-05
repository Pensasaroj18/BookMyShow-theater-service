
package com.alpha.theaterservice.dto;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

public class MovieDto {

    private int id;
    @Length(min = 3,max = 20,message = "Title should be between 3 and 20 characters")
    private String title;
    @NotBlank(message = "Description cannot be empty")
    private String description;
    @NotBlank(message = "Cast cannot be empty")
    private String cast;
    @NotBlank(message = "Language cannot be empty")
    private String language;
    @DecimalMin(value = "0.5", message = "Duration must be at least 0.5 hours")
    @DecimalMax(value = "5.0", message = "Duration cannot exceed 5 hours")
    private double duration;

    public MovieDto() {
        super();
    }

    public MovieDto( String title, String description,
            String cast, String language, double duration) {
        super();
        this.title = title;
        this.description = description;
        this.cast = cast;
        this.language = language;
        this.duration = duration;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCast() {
        return cast;
    }

    public void setCast(String cast) {
        this.cast = cast;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }
}
