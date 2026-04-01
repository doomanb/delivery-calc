package kz.coube.delivery.service.impl;

import kz.coube.delivery.model.DeliveryRequest;
import kz.coube.delivery.model.DeliveryResponse;
import kz.coube.delivery.service.DeliveryService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    private static final double BASE_RATE = 8.0;
    private static final double URGENT_RATE = 0.20;

    @Override
    public DeliveryResponse calculate(DeliveryRequest request) {
        validate(request);

        final var basePrice = request.getDistanceKm() * request.getWeightTon() * BASE_RATE;

        final var urgentSurcharge = request.isUrgent()
                ? basePrice * URGENT_RATE
                : 0;

        final var cargoSurcharge = basePrice * request.getCargoType().getSurcharge();

        final var total = basePrice + urgentSurcharge + cargoSurcharge;

        return DeliveryResponse.builder()
                .basePrice(basePrice)
                .urgentSurcharge(urgentSurcharge)
                .cargoTypeSurcharge(cargoSurcharge)
                .totalPrice(total)
                .build();
    }

    private static void validate(DeliveryRequest request) {
        if (request.getDistanceKm() < 1 || request.getDistanceKm() > 5000) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "distanceKm must be between 1 and 5000");
        }

        if (request.getWeightTon() < 0.1 || request.getWeightTon() > 120) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "weightTon must be between 0.1 and 120");
        }

        if (request.getCargoType() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "cargoType is required");
        }
    }
}