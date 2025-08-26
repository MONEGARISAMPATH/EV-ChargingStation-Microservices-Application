package com.example.demo.configuration;



import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Configuration

public class RestTemplateConfig {
	/*
	@Bean
    public RestTemplate restTemplate() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(7000);
        factory.setReadTimeout(10000);

        RestTemplate restTemplate = new RestTemplate(factory);

        // Interceptor to add User-Agent and Accept headers (required by Nominatim/Overpass)
        ClientHttpRequestInterceptor headerInterceptor = (request, body, execution) -> {
            request.getHeaders().set("User-Agent", "ev-charging-app/1.0 (your.email@example.com)");
            request.getHeaders().set("Accept", "application/json");
            request.getHeaders().set("Accept-Language", "en");
            return execution.execute(request, body);
        };
        List<ClientHttpRequestInterceptor> interceptors = new ArrayList<>();
        interceptors.add(headerInterceptor);
        restTemplate.setInterceptors(interceptors);

        return restTemplate;
    }*/




    @Configuration
    public class HttpConfig {
        @Bean
        public RestTemplate restTemplate(RestTemplateBuilder builder) {
            return builder
                    .setConnectTimeout(Duration.ofSeconds(5))
                    .setReadTimeout(Duration.ofSeconds(10))
                    .additionalInterceptors((request, body, execution) -> {
                        request.getHeaders().set("User-Agent", "ev-charging-app/1.0 (contact: youremail@domain.com)");
                        request.getHeaders().set("Accept", "application/json");
                        return execution.execute(request, body);
                    })
                    .build();
        }
    }

}
