package com.esr.algafood.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.util.Objects;

@Entity
public class Restaurant {

    @Id
    private Long id;

    private String name;

    @Column(name = "freight_rate")
    private BigDecimal freightRate;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getFreightRate() {
        return freightRate;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Restaurant that = (Restaurant) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
