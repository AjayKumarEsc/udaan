package org.wings.udaan.services;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.wings.udaan.dto.ProductRequest;
import org.wings.udaan.dto.UdaanResponse;
import org.wings.udaan.entity.Product;
import org.wings.udaan.repository.ProductRepo;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FeatureService {
    private final ProductRepo productRepo ;

    public FeatureService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public UdaanResponse getProduct(ProductRequest req) {
        UdaanResponse udaanResponse = new UdaanResponse();
        String reqProdName = req.getProductName();
        String prodUniCode = req.getUniqueCode();
        BigDecimal prodDaam = req.getDaam();
        Map<Long , Map<String,String>>  responseMap= new HashMap<>();
        Long i = 0L;
        if(null == reqProdName && null == prodUniCode && null == prodDaam){
            List<Product> products = productRepo.findAll();
            Map<String,String> productValue = null;
            if(null != products) {
                for (Product product : products) {
                    productValue = new HashMap<>();
                    productValue.put("Id", product.getNaam());
                    productValue.put("Name", product.getNaam());
                    productValue.put("Daam", String.valueOf(product.getDaam()));
                    productValue.put("Unique Code", product.getUniqueCode());
                    responseMap.put(i++, productValue);
                }
            }
            udaanResponse.setResponse(responseMap);

        }else{
            if(null != reqProdName && null != prodUniCode && null == prodDaam){
                List<Product> products  =   productRepo.findByUniqueCodeAndNaam(prodUniCode, reqProdName);
                Map<String,String> productValue = null;
                if(null != products) {
                    for (Product product : products) {
                        productValue = new HashMap<>();
                        productValue.put("Id", product.getNaam());
                        productValue.put("Name" , product.getNaam());
                        productValue.put("Daam" , String.valueOf(product.getDaam()));
                        productValue.put("Unique Code" , product.getUniqueCode());
                        responseMap.put(i++ , productValue);
                    }
                }
                udaanResponse.setResponse(responseMap);
            }

        }

        return udaanResponse;
    }

    public UdaanResponse createProduct(ProductRequest req) {
        {
            UdaanResponse udaanResponse = new UdaanResponse();
            String naam = req.getProductName();
            String code = createUniqueCode(naam, System.currentTimeMillis());
            BigDecimal daam = req.getDaam();
            Product newProduct = null;
            if (null != naam && null != code && null != daam) {
                newProduct = new Product();
                newProduct.setNaam(naam);
                newProduct.setDaam(daam);
                newProduct.setUniqueCode(code);
               Product p = productRepo.save(newProduct);
               udaanResponse.setResponse(p);
               udaanResponse.setCreatedAt(Instant.now());
               udaanResponse.setMessage("New Product Created!!");
            }


            return udaanResponse;
        }

    }

    private String createUniqueCode(String reqProdName, long l) {
        String time = String.valueOf(l);
        return reqProdName.substring(0,4)+ time.substring(time.length()-5);
    }

    public UdaanResponse modifyProduct(ProductRequest req) {


                UdaanResponse udaanResponse = new UdaanResponse();
                String naam = req.getProductName();
                String code = req.getUniqueCode();
                BigDecimal daam = req.getDaam();


                Product newProduct = productRepo.findByUniqueCode(code);
                if (null != naam || null != daam) {
                   if (null != naam)
                    newProduct.setNaam(naam);
                   if (null != daam)
                    newProduct.setDaam(daam);
                    Product p = productRepo.save(newProduct);
                    udaanResponse.setResponse(p);
                    udaanResponse.setCreatedAt(Instant.now());
                    udaanResponse.setMessage("Product Updated!!");
                }


                return udaanResponse;



    }
    public UdaanResponse deleteProduct(ProductRequest req) {
        UdaanResponse udaanResponse = new UdaanResponse();

        String code = req.getUniqueCode();

        Product newProduct = productRepo.findByUniqueCode(code);
        if(null != newProduct);
        productRepo.delete(newProduct);

        udaanResponse.setMessage("Product Deleted!!");
        return udaanResponse;
    }
}
