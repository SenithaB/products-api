package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private List<Product> products = new ArrayList<>();
    private Long nextId = 1L;
    //When running GET/products these two products will also include id,name,price that came from the parent class Product.
    public ProductService(){
        products.add(new DigitalProduct(nextId++,"Email",1.49,"/download/email-details.pdf",5.5));
        products.add(new PhysicalProduct(nextId++,"Camera",199.99,2.4,"30cm x 8cm x  7cm"));
    }



    public List<Product> getAllProducts() {
        return products;
    }

    public Product addProduct(Product product){
        product.setId(nextId++); //use the value then add one
        products.add(product);
        return product;
    }

    public Optional<Product> getProductById(Long id){
        return products.stream().filter(p ->p.getId().equals(id)).findFirst();
    }

    public void deleteProduct(Long id){
        products.removeIf(p -> p.getId().equals(id));
    }

    public List<Product> findByName(String name){
        return products.stream().filter(p->p.getName().contains(name)).toList();
    }

    public List<String> getAllSummaries(){
        List<String> summaries = new ArrayList<>();
        for (Product p: products){
            summaries.add(p.getSummary());
        }
        return summaries;
    }


}
