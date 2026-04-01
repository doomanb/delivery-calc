package kz.coube.delivery.controller;

import kz.coube.delivery.model.DeliveryRequest;
import kz.coube.delivery.model.DeliveryResponse;
import kz.coube.delivery.service.DeliveryService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/delivery")
public class DeliveryController {

    private final DeliveryService service;

    @PostMapping("/calculate")
    public DeliveryResponse calculate(@RequestBody DeliveryRequest request) {
        return service.calculate(request);
    }
}