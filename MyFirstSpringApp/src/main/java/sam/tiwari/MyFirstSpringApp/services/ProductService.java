package sam.tiwari.MyFirstSpringApp.services;

import sam.tiwari.MyFirstSpringApp.DTO.CreateProductRequestDTO;
import sam.tiwari.MyFirstSpringApp.models.Product;

import java.util.ArrayList;
import java.util.StringTokenizer;

public interface ProductService {  //Defines contract.No implementation


    ArrayList<Product> getAllProducts();

    Product getSingleProduct(long id);

    //We should not directly pass DTO in services.For ex Product createProduct(CreateProductRequestDTO createProductRequestDTO);
    Product createProduct(String title, String description, double price, String imageUrl,String category);
}
