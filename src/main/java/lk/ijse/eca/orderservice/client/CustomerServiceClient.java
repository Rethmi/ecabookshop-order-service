package lk.ijse.eca.orderservice.client;

import lk.ijse.eca.orderservice.dto.CustomerDto;
import lk.ijse.eca.orderservice.exception.CustomerServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class CustomerServiceClient {

    private static final Logger log = LoggerFactory.getLogger(CustomerServiceClient.class);

    private final RestClient restClient;

    public CustomerServiceClient(@LoadBalanced RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder
                .baseUrl("http://CUSTOMER-SERVICE")
                .build();
    }

    public CustomerDto getCustomer(String customerId) {
        log.debug("Fetching customer from Customer-Service for ID: {}", customerId);
        try {
            return restClient.get()
                    .uri("/api/v1/customers/{id}", customerId)
                    .retrieve()
                    .body(CustomerDto.class);
        } catch (RestClientException e) {
            log.error("Failed to fetch customer details for ID: {}", customerId, e);
            throw new CustomerServiceException("Unable to retrieve customer details for: " + customerId, e);
        }
    }
}
