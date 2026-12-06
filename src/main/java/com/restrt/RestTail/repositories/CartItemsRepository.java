package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.CartItems;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemsRepository extends JpaRepository<CartItems, Long> {

    List<CartItems> findByCartId(Long cartId);
}
