package uk.ac.westminster.products_api;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use=JsonTypeInfo.Id.NAME,property="type")
@JsonSubTypes({
        @JsonSubTypes.Type(value=DigitalProduct.class, name="digital"),
        @JsonSubTypes.Type(value=PhysicalProduct.class, name="physical")
})
public abstract class Product {

    private Long id;
    private String name;
    private double price;

    public Product(Long id,String name,double price){
        this.id=id;
        this.name=name;
        this.price=price;
    }

    public Product(){}

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }



    public Long getId() {

        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public abstract String getSummary();
}
