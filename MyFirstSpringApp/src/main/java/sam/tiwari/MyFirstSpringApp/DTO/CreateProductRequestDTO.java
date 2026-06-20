package sam.tiwari.MyFirstSpringApp.DTO;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateProductRequestDTO {
    private String title;
    private String description;
    private String image;
    private String category;
    private double price;
}
