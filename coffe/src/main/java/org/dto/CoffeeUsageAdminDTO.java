package org.dto;

public record CoffeeUsageAdminDTO(Long id, String machine, String description, String produces, double cost,
                                  int quantity) {
}
