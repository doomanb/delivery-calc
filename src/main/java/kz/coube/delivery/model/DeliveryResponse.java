package kz.coube.delivery.model;

import lombok.*;

@NoArgsConstructor
@Builder
@AllArgsConstructor
@Data
public class DeliveryResponse {

    private double basePrice;
    private double urgentSurcharge;
    private double cargoTypeSurcharge;
    private double totalPrice;
    private String currency = "KZT";
}