package com.primedrive.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.primedrive.bean.Variant;

public interface VariantRepository extends JpaRepository<Variant, Long> {
}
