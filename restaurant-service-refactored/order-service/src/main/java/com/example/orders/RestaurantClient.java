package com.example.orders;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Optional;

@Component
public class RestaurantClient {

    private final RestClient restClient;

    public RestaurantClient(
            RestClient.Builder builder,
            @Value("${restaurant.service.url}") String restaurantServiceUrl) {
        this.restClient = builder.baseUrl(restaurantServiceUrl).build();
    }

    /**
     * Returns an empty Optional when the item is not on the menu.
     * Integration failures are translated to RestaurantServiceException.
     */
    public Optional<Double> getPrice(String item) {
        try {
            Double price = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/menu/price")
                            .queryParam("item", item)
                            .build())
                    .retrieve()
                    .onStatus(status -> status.value() == 404,
                            (request, response) -> {
                                // A 404 is a normal "item not found" result.
                            })
                    .body(Double.class);

            return Optional.ofNullable(price);
        } catch (RestClientException exception) {
            throw new RestaurantServiceException(
                    "Could not get a price from the Restaurant service.", exception);
        }
    }
}
