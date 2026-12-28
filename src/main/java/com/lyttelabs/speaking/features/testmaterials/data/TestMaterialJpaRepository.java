package com.lyttelabs.speaking.features.testmaterials.data;

import java.time.LocalDateTime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TestMaterialJpaRepository extends JpaRepository<TestMaterialEntity, Long> {

    /** Null when the table is empty. */
    @Query("select max(m.updatedAt) from TestMaterialEntity m")
    LocalDateTime findMaxUpdatedAt();
}
