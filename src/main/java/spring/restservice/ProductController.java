package spring.restservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {

    List<Product> products = new ArrayList<>();

    public ProductController() {

        Product p1 = new Product();
        p1.setName("bread");
        p1.setPrice(45);
        products.add(p1);

        Product p2 = new Product();
        p2.setName("milk");
        p2.setPrice(90);
        products.add(p2);

        Product p3 = new Product();
        p3.setName("cheese");
        p3.setPrice(420);
        products.add(p3);

        Product p4 = new Product();
        p4.setName("sausage");
        p4.setPrice(380);
        products.add(p4);

        Product p5 = new Product();
        p5.setName("eggs");
        p5.setPrice(110);
        products.add(p5);

        Product p6 = new Product();
        p6.setName("butter");
        p6.setPrice(160);
        products.add(p6);

        Product p7 = new Product();
        p7.setName("pasta");
        p7.setPrice(75);
        products.add(p7);

        Product p8 = new Product();
        p8.setName("rice");
        p8.setPrice(120);
        products.add(p8);

        Product p9 = new Product();
        p9.setName("buckwheat");
        p9.setPrice(140);
        products.add(p9);

        Product p10 = new Product();
        p10.setName("sugar");
        p10.setPrice(85);
        products.add(p10);

        Product p11 = new Product();
        p11.setName("salt");
        p11.setPrice(25);
        products.add(p11);

        Product p12 = new Product();
        p12.setName("tea");
        p12.setPrice(210);
        products.add(p12);

        Product p13 = new Product();
        p13.setName("coffee");
        p13.setPrice(390);
        products.add(p13);

        Product p14 = new Product();
        p14.setName("cookies");
        p14.setPrice(130);
        products.add(p14);

        Product p15 = new Product();
        p15.setName("chocolate");
        p15.setPrice(150);
        products.add(p15);
    }


    @GetMapping("/product")
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(products);
    }

    @GetMapping("/product/{name}")
    public ResponseEntity<Product> getProduct(@PathVariable String name) {
        for (Product p : products) {
            if (p.getName().equals(name)) {
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }


    @GetMapping("/product/average")
    public ResponseEntity<List<Product>> getAveragePriceProduct() {
        int average = (int) Math.round(
                products.stream()
                        .mapToInt(Product::getPrice)
                        .average()
                        .orElse(0)
        );

        List<Product> newProductList = products.stream()
                .filter(p -> p.getPrice() < average)
                .toList();

        System.out.println(average);

        return ResponseEntity.ok(newProductList);
    }

    @GetMapping("/product/sum")
    public ResponseEntity<Integer> getSumPrice() {

        int sum = products.stream()
                .mapToInt(Product::getPrice)
                .sum();

        return ResponseEntity.ok(sum);
    }


    @DeleteMapping("/product")
    public ResponseEntity<String> delProduct(@RequestBody Product product) {

        if (products.removeIf(p ->
                p.getName().equals(product.getName()) && p.getPrice() == product.getPrice()
        )) {
            return ResponseEntity.ok("Product delete");
        }
        return ResponseEntity.status(404).build();
    }


    @PatchMapping("/product/{name}")
    public ResponseEntity<Product> pathProductPrice(@PathVariable String name,
                                                    @RequestBody Product product) {
        for (Product p : products) {
            if (p.getName().equals(name)) {
                p.setPrice(product.getPrice());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/product/{name}")
    public ResponseEntity<Product> putProduct(@PathVariable String name,
                                              @RequestBody Product product) {
        for (int i = 0; i < products.size(); i++) {
            Product current = products.get(i);

            if (current.getName().equals(name)) {
                products.set(i, product);
                return ResponseEntity.ok(product);
            }
        }
        return ResponseEntity.notFound().build();
    }


}
