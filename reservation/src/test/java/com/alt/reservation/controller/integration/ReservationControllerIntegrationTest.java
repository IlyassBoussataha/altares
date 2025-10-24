package com.alt.reservation.controller.integration;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.matching;
import static com.github.tomakehurst.wiremock.client.WireMock.put;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathMatching;
import static org.assertj.core.api.Assertions.assertThat;

import com.alt.reservation.api.model.CreateReservationDto;
import com.github.tomakehurst.wiremock.junit5.WireMockTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@SpringBootTest(webEnvironment= SpringBootTest.WebEnvironment.RANDOM_PORT)
@WireMockTest(httpPort = 8090)
class ReservationControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void shouldCreateReservationSuccessfully() {
        // Mock de la réponse du restaurant-service
        stubFor(get(urlEqualTo("/api/v1/restaurant/1001"))
            .willReturn(aResponse()
                .withStatus(200)
                .withHeader("Content-Type", "application/json")
                .withBody("{\"id\":\"1001\",\"name\":\"Le Gourmet\",\"available\":true,\"tables\":[{\"code\":\"T1\",\"seats\":4,\"available\":false},{\"code\":\"T2\",\"seats\":2,\"available\":true}]}")));


        stubFor(put(urlPathMatching("/api/v1/restaurant/tables/[^/]+/availability"))
            .withQueryParam("available", matching("true|false"))
            .willReturn(aResponse()
                .withStatus(200)
                .withHeader("Content-Type", "application/json")
                .withBody("{\"code\":\"T2\",\"seats\":2,\"available\":false}")));

        CreateReservationDto dto = new CreateReservationDto("1001", "Jean Dupont", "2024-06-11 14:30:00 +0200");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<CreateReservationDto> request = new HttpEntity<>(dto, headers);

        ResponseEntity<String> response = restTemplate.postForEntity("/api/v1/reservation/create", request, String.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void shouldReturnBadRequestForCreateReservation() {
        // Mock de la réponse du restaurant-service
        stubFor(get(urlEqualTo("/api/v1/restaurant/1001"))
            .willReturn(aResponse()
                .withStatus(200)
                .withHeader("Content-Type", "application/json")
                .withBody("{\"id\":\"1001\",\"name\":\"Le Gourmet\",\"available\":true,\"tables\":[{\"code\":\"T1\",\"seats\":4,\"available\":false}]}")));

        CreateReservationDto dto = new CreateReservationDto("1001", "Jean Dupont", "2024-06-11 14:30:00 +0200");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<CreateReservationDto> request = new HttpEntity<>(dto, headers);

        ResponseEntity<String> response = restTemplate.postForEntity("/api/v1/reservation/create", request, String.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }
}
