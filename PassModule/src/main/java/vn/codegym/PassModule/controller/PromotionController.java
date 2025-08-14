package vn.codegym.PassModule.controller;

import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.codegym.PassModule.model.Promotion;
import vn.codegym.PassModule.service.PromotionService;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/promotions")
public class PromotionController {

    private final PromotionService promotionService;

    public PromotionController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    @GetMapping
    public String listPromotions(@RequestParam(name = "keyword", required = false) String keyword,
                                 @RequestParam(name = "discount", required = false) Double discount,
                                 @RequestParam(name = "startDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
                                 @RequestParam(name = "endDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
                                 Model model) {
        model.addAttribute("promotions", promotionService.search(keyword, discount, startDate, endDate));
        model.addAttribute("keyword", keyword);
        model.addAttribute("discount", discount);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        return "list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("promotion", new Promotion());
        return "form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return promotionService.findById(id)
                .map(promotion -> {
                    model.addAttribute("promotion", promotion);
                    return "form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy khuyến mãi với ID: " + id);
                    return "redirect:/promotions";
                });
    }

    @GetMapping("/add-frag")
    public String getAddFormFragment(Model model) {
        model.addAttribute("promotion", new Promotion());
        return "form :: promotionFormContainer";
    }

    @GetMapping("/edit-frag/{id}")
    public String getEditFormFragment(@PathVariable("id") Long id, Model model) {
        return promotionService.findById(id)
                .map(promotion -> {
                    model.addAttribute("promotion", promotion);
                    return "form :: promotionFormContainer";
                })
                .orElse("redirect:/promotions"); // Or return an error fragment
    }

    @PostMapping("/save")
    public String savePromotion(@Valid @ModelAttribute("promotion") Promotion promotion, BindingResult bindingResult, RedirectAttributes redirectAttributes, Model model) {
        // Custom validation: End time must be after start time.
        if (promotion.getStartTime() != null && promotion.getEndTime() != null && !promotion.getEndTime().isAfter(promotion.getStartTime())) {
            bindingResult.rejectValue("endTime", "endTime.invalid", "Thời gian kết thúc phải sau thời gian bắt đầu.");
        }

        if (bindingResult.hasErrors()) {
            // If there are errors, return the form fragment to be re-rendered in the modal
            model.addAttribute("promotion", promotion);
            return "form :: promotionFormContainer";
        }

        promotionService.save(promotion);
        redirectAttributes.addFlashAttribute("successMessage", "Lưu khuyến mãi thành công!");
        return "redirect:/promotions";
    }

    @GetMapping("/delete/{id}")
    public String deletePromotion(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            promotionService.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "Xóa khuyến mãi thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi: Không thể xóa khuyến mãi.");
        }
        return "redirect:/promotions";
    }
}
