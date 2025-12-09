package se.magnus.microservices.core.product;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.net.UnknownHostException;

@RestController
public class ProductController {

    private final String serviceAddress;

    public ProductController() throws UnknownHostException {
        String host = InetAddress.getLocalHost().getHostName();
        String ip = InetAddress.getLocalHost().getHostAddress();
        this.serviceAddress = host + "/" + ip + ":7001";
    }

    @GetMapping("/product/{productId}")
    public Product getProduct(@PathVariable int productId) {
        return new Product(
                productId,
                "name-" + productId,
                123,
                serviceAddress
        );
    }
}

