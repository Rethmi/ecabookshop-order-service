package lk.ijse.eca.orderservice.client;

import lk.ijse.eca.orderservice.dto.BookDto;
import lk.ijse.eca.orderservice.exception.BookServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class BookServiceClient {

    private static final Logger log = LoggerFactory.getLogger(BookServiceClient.class);

    private final RestClient restClient;

    public BookServiceClient(@LoadBalanced RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder
                .baseUrl("http://BOOK-SERVICE")
                .build();
    }

    public BookDto getBook(String bookId) {
        log.debug("Fetching book from Book-Service for ID: {}", bookId);
        try {
            return restClient.get()
                    .uri("/api/v1/books/{id}", bookId)
                    .retrieve()
                    .body(BookDto.class);
        } catch (RestClientException e) {
            log.error("Failed to fetch book details for ID: {}", bookId, e);
            throw new BookServiceException("Unable to retrieve book details for: " + bookId, e);
        }
    }
}
