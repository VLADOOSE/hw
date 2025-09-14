package org.openjfx.step9_Test.topic2_Mockito.task1_OrderService.forTest;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.internal.matchers.Or;

public class OrderServiceTest {
    @Test
    void testOrderProcessedSuccessfully(){
        InventoryService inventoryService = Mockito.mock(InventoryService.class);
        OrderRepository orderRepository = Mockito.mock(OrderRepository.class);
        OrderService orderService = new OrderService(inventoryService, orderRepository);
        Order order = new Order("p1", 2, 10.0);
        Mockito.when(inventoryService.isProductAvailable("p1", 2)).thenReturn(true);
        boolean result = orderService.processOrder(order);
        Assertions.assertTrue(result);
        Mockito.verify(orderRepository).saveOrder(order);
    }
    @Test
    void  testOrderRejectedIfNotAvailable(){
        InventoryService inventoryService = Mockito.mock(InventoryService.class);
        OrderRepository orderRepository = Mockito.mock(OrderRepository.class);
        OrderService orderService = new OrderService(inventoryService, orderRepository);
        Order order = new Order("p1", 5, 20.0);
        Mockito.when(inventoryService.isProductAvailable("p1", 5)).thenReturn(false);
        boolean result = orderService.processOrder(order);
        Assertions.assertFalse(result);
        Mockito.verify(orderRepository, Mockito.never()).saveOrder(Mockito.any());
    }
}
