
package com.laksh.ims.repository;

import com.laksh.ims.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository
        extends JpaRepository<Sale, Long> {
}

