package vn.codegym.PassModule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.codegym.PassModule.model.Promotion;

import java.time.LocalDateTime;
import java.util.List;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    @Query("SELECT p FROM Promotion p WHERE " +
            "(:keyword IS NULL OR p.title LIKE %:keyword%) AND " +
            "(:discount IS NULL OR p.discount >= :discount) AND " +
            "(:startDate IS NULL OR p.startTime >= :startDate) AND " +
            "(:endDate IS NULL OR p.endTime <= :endDate)")
    List<Promotion> search(
            @Param("keyword") String keyword,
            @Param("discount") Double discount,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );
}
