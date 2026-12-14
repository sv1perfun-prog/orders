package com.bigtech.order.infrastructure.client;

import com.bigtech.order.domain.port.ProductCatalog;
import com.bigtech.order.domain.port.ProductCatalog.ProductCatalogUnavailableException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class ProductServiceClient implements ProductCatalog {

    private final RestClient restClient;

    public ProductServiceClient(@Value("${app.product-service.url}") String productServiceUrl) {
        this.restClient = RestClient.builder().baseUrl(productServiceUrl).build();
    }

    @Override
    public boolean exists(Long productId) {
        try {
            restClient.get()
                    .uri("/api/products/{id}", productId)
                    .retrieve()
                    .toBodilessEntity();
            return true;
        } catch (HttpClientErrorException.NotFound e) {
            return false;
        } catch (RestClientException e) {
            throw new ProductCatalogUnavailableException(e);
        }
    }
}
