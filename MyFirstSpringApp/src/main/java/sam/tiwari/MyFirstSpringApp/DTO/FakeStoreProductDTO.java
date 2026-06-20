package sam.tiwari.MyFirstSpringApp.DTO;

import lombok.Getter;
import lombok.Setter;
import sam.tiwari.MyFirstSpringApp.controllers.ProductController;
import sam.tiwari.MyFirstSpringApp.models.Category;
import sam.tiwari.MyFirstSpringApp.models.Product;

@Setter
@Getter
public class FakeStoreProductDTO {

    //FakeStoreProductDTO is a temporary object that holds raw data from the external API before converting it into your internal Product mode

    private String category;
    private String title;
    private String description;
    private double price;
    private String image;

    //we do not need id attribute in DTO class as it is an entity. And we are not storing any fakeStoreDTO into DB.

    public Product toProduct(){
        Product product = new Product();  //Creates empty Product object

        product.setPrice(price);
        product.setDescription(description);
        product.setTitle(title);
        product.setImage_url(image);
        //Copies values from DTO → Product

        Category category1 = new Category();  //Creates Category object
        category1.setTitle(category);
        //product.setCategory(category);

        return product;  //return converted object
    }
}
