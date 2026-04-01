package kz.coube.delivery.service;


import kz.coube.delivery.model.DeliveryRequest;
import kz.coube.delivery.model.DeliveryResponse;

public interface DeliveryService {

    DeliveryResponse calculate(DeliveryRequest request);
}