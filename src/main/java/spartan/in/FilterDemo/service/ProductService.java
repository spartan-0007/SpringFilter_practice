package spartan.in.FilterDemo.service;


import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spartan.in.FilterDemo.dto.Product;
import spartan.in.FilterDemo.dto.ProductResponseDto;

@Service
public class ProductService {




    public ProductResponseDto addProduct(Product product) {


        ProductResponseDto responseDto=new ProductResponseDto();
        responseDto.setName(product.getName());
        responseDto.setMessage("Product added Successfully");


return responseDto;

    }
}
