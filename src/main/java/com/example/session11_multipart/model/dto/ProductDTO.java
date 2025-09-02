package com.example.session11_multipart.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ProductDTO {
    @NotBlank(message = "product can not blank")
    private String productName;
    @NotNull(message = "price can not blank")
    @Min(1)
    private Double price;
    @NotNull(message = "stock cant not blank")
    @Min(1)
    private int stock;
    private MultipartFile image;
    private boolean status;



}
