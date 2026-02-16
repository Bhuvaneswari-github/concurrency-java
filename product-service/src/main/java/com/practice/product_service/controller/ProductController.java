package com.practice.product_service.controller;

import org.springframework.web.bind.annotation.*;

import com.practice.product_service.service.ProductService;
import com.practice.product_service.service.ProductServiceV2;

import org.springframework.http.ResponseEntity;
import java.util.List;


@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService prod_servc;
    private final ProductServiceV2 prod_servc_2;

    public ProductController(ProductService ps, ProductServiceV2 ps2){
        this.prod_servc = ps;
        this.prod_servc_2 = ps2;

    }

    //this is to fetch all the product id
    @GetMapping("/ids")
    public ResponseEntity<List<Long>> getProdIds(){
        return ResponseEntity.ok(prod_servc.getProductIds());
    }


      //this endpoint for data reset
    @PostMapping("/reset")
    public ResponseEntity<String> resetProductRecords() {
        String response = prod_servc.resetRecords();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/process")
    public ResponseEntity<String> processProductIds(@RequestBody List<Long> productIds) {
        prod_servc.processProductIds(productIds);
        return ResponseEntity.ok("Products processed and events published.");
    }

    @PostMapping("/process/v2")
    public ResponseEntity<String> processProductIdsV2(@RequestBody List<Long> productIds) {
        prod_servc_2.executeProductIds(productIds);
        return ResponseEntity.ok("Products processed and events published.");
    }


}
