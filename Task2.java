package com.example.demo2;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class Task2_OrdersSum {
    public static void main(String[] args) {
        // Пример данных (замените на реальные объекты)
        Product p1 = new Product(); p1.setPrice(100.0);
        Product p2 = new Product(); p2.setPrice(250.5);

        Order o1 = new Order();
        o1.setOrderDate(LocalDate.of(2020, 2, 10));
        o1.setProducts(Set.of(p1, p2));

        Order o2 = new Order();
        o2.setOrderDate(LocalDate.of(2020, 3, 1));
        o2.setProducts(Set.of(p1));

        List<Order> orders = List.of(o1, o2);

        double total = orders.stream()
                .filter(o -> o.getOrderDate().getYear() == 2020
                          && o.getOrderDate().getMonthValue() == 2)
                .flatMap(o -> o.getProducts().stream())
                .mapToDouble(Product::getPrice)
                .sum();

        System.out.printf("Сумма заказов за февраль 2020: %.2f%n", total);
    }
}
