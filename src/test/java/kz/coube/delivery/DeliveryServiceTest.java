package kz.coube.delivery;

import kz.coube.delivery.model.CargoType;
import kz.coube.delivery.model.DeliveryRequest;
import kz.coube.delivery.service.impl.DeliveryServiceImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeliveryServiceTest {

    private final DeliveryServiceImpl service = new DeliveryServiceImpl();

    @Test
    void calculate() {

        var response = service.calculate(DeliveryRequest.builder()
                .distanceKm(450)
                .weightTon(12.5)
                .cargoType(CargoType.FRAGILE)
                .isUrgent(true)
                .build());

        assertEquals(45000, response.getBasePrice());
        assertEquals(9000, response.getUrgentSurcharge());
        assertEquals(4500, response.getCargoTypeSurcharge());
        assertEquals(58500, response.getTotalPrice());
    }

    @Test
    void failedCase() {
        DeliveryRequest req = new DeliveryRequest();
        req.setDistanceKm(0);

        assertThrows(RuntimeException.class, () -> service.calculate(req));
    }
}