package com.attraction.session08_bai05.repository;

import com.attraction.session08_bai05.entity.StockOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockOrderRepository
        extends JpaRepository<StockOrder, Long> {
}