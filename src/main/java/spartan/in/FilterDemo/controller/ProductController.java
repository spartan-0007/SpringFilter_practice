package spartan.in.FilterDemo.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spartan.in.FilterDemo.dto.Product;
import spartan.in.FilterDemo.dto.ProductResponseDto;
import spartan.in.FilterDemo.service.ProductService;

@RestController
@RequestMapping("api/product")
public class ProductController {

    ProductService productService;


    public ProductController(ProductService  productService){

        this.productService=productService;
    }




    @PostMapping
    public ResponseEntity<ProductResponseDto> addProduct(@RequestBody Product product){
        ProductResponseDto responseDto=productService.addProduct(product);



        productService.addProduct(product);
        System.out.println("Controller called");
        return ResponseEntity.ok(responseDto);




    }




}
