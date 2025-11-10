package com.example.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Map;

@FeignClient(name = "user-service", url = "${user.service.url}")
public interface UserClient {

    @GetMapping("/users/{id}")
    Map<String, Object> getUserById(@PathVariable Long id);
}

//package com.example.order_service.client;
//
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.Map;
//
//@Service
//public class UserClient {
//    private final RestTemplate restTemplate = new RestTemplate();
//
//    public Map getUserById(Long userId){
//        String url = "http://localhost:8081/users/" + userId;
//        return restTemplate.getForObject(url, Map.class);
//    }
//}
