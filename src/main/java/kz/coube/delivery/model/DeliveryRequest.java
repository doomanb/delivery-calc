package kz.coube.delivery.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DeliveryRequest {
    private double distanceKm;
    private double weightTon;
    private CargoType cargoType;
    private boolean isUrgent;
}