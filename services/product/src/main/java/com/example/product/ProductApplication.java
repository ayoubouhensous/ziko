package com.example.product;

import com.example.product.entity.Product;
import com.example.product.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(ProductRepository productRepository) {
        return args -> {
            productRepository.save(new Product(null,
                    "MacBook Pro 16\"",
                    "Processeur M3 Max, 32GB RAM, 1TB SSD",
                    2499.0,
                    8));

            productRepository.save(new Product(null,
                    "iPhone 15 Pro",
                    "Smartphone premium avec puce A17 Pro",
                    1199.0,
                    25));

            productRepository.save(new Product(null,
                    "Samsung Galaxy S24 Ultra",
                    "Écran AMOLED 6.8\", 200MP, S Pen inclus",
                    1299.0,
                    18));

            productRepository.save(new Product(null,
                    "iPad Air 11\"",
                    "Puce M2, 256GB, WiFi + Cellular",
                    849.0,
                    15));

            productRepository.save(new Product(null,
                    "Clavier Mécanique Corsair K95",
                    "RGB, switches Cherry MX, repose-poignet",
                    179.0,
                    30));

            productRepository.save(new Product(null,
                    "Souris Logitech MX Master 3S",
                    "Sans fil, ergonomique, 8000 DPI",
                    99.0,
                    45));

            productRepository.save(new Product(null,
                    "Écran Dell UltraSharp 27\"",
                    "4K IPS, USB-C, calibré en usine",
                    549.0,
                    12));

            productRepository.save(new Product(null,
                    "AirPods Pro 2",
                    "Réduction de bruit active, USB-C",
                    249.0,
                    40));

            productRepository.save(new Product(null,
                    "Sony WH-1000XM5",
                    "Casque Bluetooth, ANC, autonomie 30h",
                    379.0,
                    22));

            productRepository.save(new Product(null,
                    "SSD Samsung 990 Pro 2TB",
                    "NVMe PCIe 4.0, 7450 MB/s en lecture",
                    189.0,
                    35));

            productRepository.save(new Product(null,
                    "Webcam Logitech Brio 4K",
                    "Ultra HD, autofocus, HDR",
                    199.0,
                    28));

            productRepository.save(new Product(null,
                    "Hub USB-C Anker 7-en-1",
                    "HDMI 4K, USB 3.0, charge 100W",
                    79.0,
                    50));
            System.out.println("Base de données Product initialisée !");
        };
    }

}
