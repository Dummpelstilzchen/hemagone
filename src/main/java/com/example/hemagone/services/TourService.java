package com.example.hemagone.services;

import com.example.hemagone.models.Image;
import com.example.hemagone.models.Product;
import com.example.hemagone.repositories.ImageRepository;
import com.example.hemagone.repositories.ProductRepository;
import jakarta.transaction.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;


@Service

@Slf4j

public class TourService {

    private final ProductRepository repository;
    private final FileStorageService fileStorageService;


    @Autowired
    private ImageRepository imageRepository;
    public TourService(ImageRepository imageRepository, ProductRepository repository, FileStorageService fileStorageService){
        this.imageRepository= imageRepository;
        this.repository=repository;
        this.fileStorageService= fileStorageService;
    }


    public Product getProductById(Long id){
        return repository.findById(id).orElse(null);
    }

    public List<Product> findByTitle(String title){
        if (title != null) return repository.findByTitle(title);
        return repository.findAll();
    }



    @Transactional
    public Product addProduct(Product product, List<MultipartFile> imageFiles) throws IOException {

        Product savedProduct = repository.save(product);


        List<Image> images = new ArrayList<>();
        for (MultipartFile imageFile : imageFiles) {
            if (imageFile != null && !imageFile.isEmpty()) {
                Image image = new Image();


                String filePath = fileStorageService.saveImage(imageFile);
                image.setFilePath(filePath);
                image.setOriginalFileName(imageFile.getOriginalFilename());
                image.setSize(imageFile.getSize());
                image.setContentType(imageFile.getContentType());
                image.setName(imageFile.getName());

                image.setProduct(savedProduct);
                images.add(image);
            }
        }


        imageRepository.saveAll(images);


        if (!images.isEmpty()) {
            savedProduct.setPreviewImageId(images.get(0).getId());
            repository.save(savedProduct);
        }

        return savedProduct;
    }

    @Transactional
    public Product getProductWithImages(Long id){
        Product product= repository.findById(id).orElse(null);
        if (product!= null){
            Hibernate.initialize(product.getImages());
        }
        return product;
    }




    /* private Image toImageEtity(MultipartFile file) throws IOException  {
        Image image= new Image();
        image.setName(file.getName());
        image.setOriginalFileName(file.getOriginalFilename());
        image.setContentType(file.getContentType());
        image.setSize(file.getSize());
        image.setBytes(file.getBytes());
        return image;
    }*/

    public void destroy(long id){
       repository.deleteById(id);
    }
}
