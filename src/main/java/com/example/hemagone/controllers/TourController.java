package com.example.hemagone.controllers;

import com.example.hemagone.models.Product;
import com.example.hemagone.services.TourService;

import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import java.util.List;

@RestController
public class TourController {

    private final TourService tourService;
    @Autowired
    public TourController(TourService tourService){
        this.tourService= tourService;
    }



    @GetMapping("/")
    public String tournaments(@RequestParam(name = "title", required = false) String title, Model model){
        model.addAttribute("products", tourService.findByTitle(title));
       return "tournaments";

    }

    @GetMapping("/product/{id}")
    public String productInfo(@PathVariable Long id, Model model){
       Product product= tourService.getProductWithImages(id);
       model.addAttribute("product",product);
       model.addAttribute("images", product.getImages());
       return "product-info";
    }


    @PostMapping("/product/create")
    public String addProduct(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("price") Integer price,
            @RequestParam("city") String city,
            @RequestParam("author") String author,
            @RequestParam("imageFiles") List<MultipartFile> imageFiles,
            RedirectAttributes redirectAttributes) {

        Product product = new Product();
        product.setTitle(title);
        product.setDescription(description);
        product.setPrice(price);
        product.setCity(city);
        product.setAuthor(author);

        try {
            tourService.addProduct(product, imageFiles);
            redirectAttributes.addFlashAttribute("success", "Товар создан!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка: " + e.getMessage());
        }
        return "redirect:/";
    }
    @PostMapping("/product/delete/{id}")
    public void deleteProduct(@PathVariable Long id){
        tourService.destroy(id);
    }

    }
    


