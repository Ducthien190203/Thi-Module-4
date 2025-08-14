package vn.codegym.PassModule.service;

import org.springframework.stereotype.Service;
import vn.codegym.PassModule.model.Promotion;
import vn.codegym.PassModule.repository.PromotionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PromotionServiceImpl implements PromotionService {

    private final PromotionRepository promotionRepository;

    public PromotionServiceImpl(PromotionRepository promotionRepository) {
        this.promotionRepository = promotionRepository;
    }

    @Override
    public List<Promotion> findAll() {
        return promotionRepository.findAll();
    }

    @Override
    public Optional<Promotion> findById(Long id) {
        return promotionRepository.findById(id);
    }

    @Override
    public void save(Promotion promotion) {
        promotionRepository.save(promotion);
    }

    @Override
    public void deleteById(Long id) {
        promotionRepository.deleteById(id);
    }

    @Override
    public List<Promotion> search(String keyword, Double discount, LocalDateTime startDate, LocalDateTime endDate) {
        return promotionRepository.search(keyword, discount, startDate, endDate);
    }
}
