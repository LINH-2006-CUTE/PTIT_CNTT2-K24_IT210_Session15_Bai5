package spring_boot.session15_it210_bai5.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import spring_boot.session15_it210_bai5.service.VoucherService;

@Controller
public class VoucherController {
    @Autowired
    private VoucherService voucherService;

    @PostMapping("/apply-voucher")
    public String apply(@RequestParam String code, RedirectAttributes redirectAttributes) {
        try {
            voucherService.applyVoucher(code);
            redirectAttributes.addFlashAttribute("success", "Áp dụng mã thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/cart";
    }
}