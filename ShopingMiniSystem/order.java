import java.util.List;

public class order {
    private customer customers;
    private List<product> products;
    private double totalPrice;
   

    public order(customer customers, List<product> products) {
        this.customers = customers;
        this.products = products;
        this.totalPrice = calculateTotalPrice();
    }

    public double calculateTotalPrice() {
        double total = 0.0;

        for (product p : products) {
            total += p.getPrice() * p.getQuantity();
        }

        this.totalPrice = total;
        return total;
    }

    
    public customer getCustomer() {
        return customers;
    }

    public List<product> getProducts() {
        return products;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

  

    public void setCustomer(customer customers) {
        this.customers = customers;
    }

    public void setProducts(List<product> products) {
        this.products = products;
        calculateTotalPrice(); 
    }

  
}
