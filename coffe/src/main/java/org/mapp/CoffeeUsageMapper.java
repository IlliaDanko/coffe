package org.mapp;

import org.dto.CoffeeUsageAdminDTO;
import org.dto.CoffeeUsageClientDTO;
import org.entity.CoffeeUsage;

public class CoffeeUsageMapper {
    public static CoffeeUsageAdminDTO toAdminDTO(CoffeeUsage usage) {
        return new CoffeeUsageAdminDTO(
                usage.getId(),
                usage.getMachine(),
                usage.getDescription(),
                usage.getProduces(),
                usage.getCost(),
                usage.getQuantity()
        );
    }

    public static CoffeeUsageClientDTO toClientDTO(CoffeeUsage usage) {
        return new CoffeeUsageClientDTO(
                usage.getId(),
                usage.getMachine(),
                usage.getDescription(),
                usage.getProduces(),
                usage.getCost()
        );
    }
}
