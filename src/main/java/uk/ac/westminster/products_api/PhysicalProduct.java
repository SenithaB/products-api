package uk.ac.westminster.products_api;

public class PhysicalProduct extends Product{
    //A physical product IS a Product because it is a subclass of Product class
    //example for has a relationship: "HAS a relationship" type of class
    double weightKg;
    String dimensions;

    public PhysicalProduct(){}

    public PhysicalProduct(Long id,String name,double price,double weightKg,String dimensions){
        super(id,name,price);
        this.weightKg=weightKg;
        this.dimensions=dimensions;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }
}
