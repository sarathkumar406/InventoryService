package com.javatechie.inventory_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class InventoryServiceApplication {

//	@Autowired
//	private ProductRepository productRepository;
//
//	@PostConstruct
//	public void initDB(){
//		List<Product> products = Stream.of(
//				new Product("Laptop","Electronics",749999.9f,50),
//				new Product("SmartPhone","Electronics",399999.9f,100),
//				new Product("Office Chair","Furniture",7999.9f,200),
//				new Product("Notebook","Stationary",99.99f,500),
//				new Product("Desk Lamp","Furniture",19999.9f,150),
//				new Product("Water Bottle","Accessories",4999.9f,300)
//		).collect(Collectors.toList());
//
//		productRepository.saveAll(products);
//	}

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
		System.out.println("Inventory Service Application is Started!!!");
	}

}
