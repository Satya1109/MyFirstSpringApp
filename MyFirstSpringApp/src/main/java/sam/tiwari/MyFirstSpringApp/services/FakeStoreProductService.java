package sam.tiwari.MyFirstSpringApp.services;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import sam.tiwari.MyFirstSpringApp.DTO.CreateProductRequestDTO;
import sam.tiwari.MyFirstSpringApp.DTO.FakeStoreProductDTO;
import sam.tiwari.MyFirstSpringApp.models.Product;

import java.util.ArrayList;

@Service   //Marks this class as a Spring bean. Eligible for dependency injection.
public class FakeStoreProductService implements ProductService{

    private RestTemplate restTemplate; //Dependency Field. using this you will be able to call 3rd party api

    //Why not ---> RestTemplate restTemplate = new RestTemplate();   Reason:hard to test,not reusable, no central config.

    public FakeStoreProductService(RestTemplate restTemplate){
        this.restTemplate=restTemplate;  //Spring injects RestTemplate bean from config
    }



    @Override
    public ArrayList<Product> getAllProducts() {

        FakeStoreProductDTO[] fakeStoreProductDTOS = restTemplate.getForObject("https://fakestoreapi.com/products",FakeStoreProductDTO[].class);

        ArrayList<Product> products = new ArrayList<>();

        for(FakeStoreProductDTO fakeStoreProductDTO : fakeStoreProductDTOS){
            Product p = fakeStoreProductDTO.toProduct();
            products.add(p);
        }

        return products;
    }

    @Override
    public Product getSingleProduct(long id) {

    // call external fakestore API
    //https://fakestoreapi.com/products/{id}

        //Use of getForObject()
        //FakeStoreProductDTO fakeStoreProductDTO = restTemplate.getForObject("https://fakestoreapi.com/products/" + id , FakeStoreProductDTO.class);
        //return fakeStoreProductDTO.toProduct();

        //getForObject() :Makes HTTP GET request.Converts JSON → FakeStoreProductDTO
        //Call this URL, get JSON back, convert it into a FakeStoreProductDTO object, and store it in fakeStoreProductDTO

        //Use of Response Entity[ Return Type is response entity].
        // Its still is a DTO wrapped inside ResponseEntity
        ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity = restTemplate.getForEntity("https://fakestoreapi.com/products/" + id , FakeStoreProductDTO.class);
        //fakeStoreProductDTOResponseEntity.getStatusCode()
        //fakeStoreProductDTOResponseEntity.getHeaders()
        FakeStoreProductDTO fakeStoreProductDTO = fakeStoreProductDTOResponseEntity.getBody();
        if(fakeStoreProductDTO==null){
            return null;
        }
        return fakeStoreProductDTO.toProduct();    //Taking external data and Converting it into your internal format using toProduct() method.

    }

    @Override
    public Product createProduct(String title, String description, double price, String imageUrl,String category){

        FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();

        fakeStoreProductDTO.setCategory(category);
        fakeStoreProductDTO.setImage(imageUrl);
        fakeStoreProductDTO.setDescription(description);
        fakeStoreProductDTO.setPrice(price);
        fakeStoreProductDTO.setTitle(title);

        FakeStoreProductDTO fakeStoreProductDTO1 = restTemplate.postForObject("https://fakestoreapi.com/products",fakeStoreProductDTO,FakeStoreProductDTO.class);
        return fakeStoreProductDTO1.toProduct();
    }
}
