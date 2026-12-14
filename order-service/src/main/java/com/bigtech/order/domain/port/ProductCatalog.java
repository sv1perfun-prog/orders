package com.bigtech.order.domain.port;

/**
 * Port to the product catalog. The order service never reads product data directly;
 * it asks product-service through this interface.
 */
public interface ProductCatalog {

    /**
     * @return true if the product exists
     * @throws ProductCatalogUnavailableException if product-service cannot be reached
     */
    boolean exists(Long productId);

    class ProductCatalogUnavailableException extends RuntimeException {
        public ProductCatalogUnavailableException(Throwable cause) {
            super("Product catalog is unavailable", cause);
        }
    }
}
