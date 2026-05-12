package com.ecommerce.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.entity.ShippingAddressEntity;

public interface ShippingAddressRepository extends JpaRepository<ShippingAddressEntity, Integer> {

}
