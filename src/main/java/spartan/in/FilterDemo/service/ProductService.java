package spartan.in.FilterDemo.service;


import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spartan.in.FilterDemo.dto.Product;

@Service
public class ProductService {




    public void addProduct(Product product) {
        System.out.println("product added");
        System.out.println(product.getName());
        System.out.println(product.getId());
        System.out.println(product.getPrice());
        System.out.println(product.getType());



    }
}
