package org.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.entity.CoffeeUsage;

@ApplicationScoped
public class CoffeeUsageRepository implements PanacheRepository<CoffeeUsage> {

}
