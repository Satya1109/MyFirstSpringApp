package sam.tiwari.MyFirstSpringApp.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sam.tiwari.MyFirstSpringApp.DTO.CreateProductRequestDTO;
import sam.tiwari.MyFirstSpringApp.exception.ProductNotFoundException;
import sam.tiwari.MyFirstSpringApp.models.Product;
import sam.tiwari.MyFirstSpringApp.services.ProductService;

import java.util.List;

@RestController
public class ProductController {

    public ProductService productService;    //Why we have created this: This controller needs a ProductService to do its job.
//    Declares a variable of type ProductService
//    This is dependency injection target. Using interface → loose coupling

    public ProductController(ProductService productService){
        this.productService=productService;
//        Constructor-->Spring sees this and says: “I need to pass a ProductService object here.
//        Assigns injected service to the class variable.Now controller can use the service
    }

    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

//    @GetMapping("/products/{id}")
//    public Product getSingleProduct(@PathVariable("id") Long id){
//        return productService.getSingleProduct(id);
//
//        //Client calls /products/{id} → Controller receives id → calls ProductService → FakeStoreProductService uses RestTemplate →
//        // calls FakeStore API → JSON response → mapped to FakeStoreProductDTO → converted to Product → returned to Controller →
//        // Spring converts it to JSON → sent back to client.
//
//    }

    //Get call using responseEntity. Above is example without responseEntity. Here we are sending responseEntity not Object.
    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getSingleProduct(@PathVariable("id") Long id) throws ProductNotFoundException {
        Product p = productService.getSingleProduct(id);
        ResponseEntity<Product> responseEntity;
        if(p==null){
            responseEntity = new ResponseEntity<>(p, HttpStatus.NOT_FOUND);
        }
        else{
            responseEntity = new ResponseEntity<>(p,HttpStatus.OK);
        }
        return  responseEntity;
    }

    @PostMapping("/products")
    public Product createProduct(@RequestBody CreateProductRequestDTO createProductRequestDTO){

        //Why we use DTOs in request body?Why not directly use products?
        //Because HTTP talks in JSON, not Java objects. Client controls your internal model,Future DB, fields leak to APISecurity risk (id, timestamps, status),Tight coupling

        return productService.createProduct(createProductRequestDTO.getTitle(),
                createProductRequestDTO.getDescription(),
                createProductRequestDTO.getPrice(),
                createProductRequestDTO.getImage(),
                createProductRequestDTO.getCategory());
        //Reads JSON request body and Converts it into CreateProductRequestDTO

        //Post call on /products will not update the DB for FakeStore
    }
}
