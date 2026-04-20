package org.example.hackathon.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class GameDisk {
    private Long id;

    @NotBlank(message = "Tên đĩa game không được để trống")
    @Size(min = 3, max = 100, message = "Tên đĩa game phải từ 3-100 ký tự")
    private String title;

    @NotBlank(message = "Thể loại game không được để trống")
    private String genre;

    @Min(value = 0, message = "Số lượng đĩa phải lớn hơn hoặc bằng 0")
    private Integer quantity;
    private String coverImage;

    public GameDisk() {
    }

    public GameDisk(Long id, String title, String genre, Integer quantity, String coverImage) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.quantity = quantity;
        this.coverImage = coverImage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }
}
