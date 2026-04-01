package kz.coube.delivery.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum CargoType {
    STANDARD(0.0),
    FRAGILE(0.10),
    OVERSIZED(0.25);

    @Getter
    private final double surcharge;
}