package vn.codegym.PassModule.service;

import vn.codegym.PassModule.model.Promotion;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PromotionService {
    List<Promotion> findAll();

    Optional<Promotion> findById(Long id);

    void save(Promotion promotion);

    void deleteById(Long id);

    List<Promotion> search(String keyword, Double discount, LocalDateTime startDate, LocalDateTime endDate);
}
