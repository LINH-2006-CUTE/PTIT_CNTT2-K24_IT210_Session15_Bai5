package spring_boot.session15_it210_bai5.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring_boot.session15_it210_bai5.model.Voucher;
import spring_boot.session15_it210_bai5.repository.VoucherRepository;

import java.time.LocalDateTime;

@Service
public class VoucherService {
    @Autowired
    private VoucherRepository voucherRepository;

    @Transactional
    public void applyVoucher(String code) {
        Voucher voucher = voucherRepository.findByCodeWithLock(code)
                .orElseThrow(() -> new RuntimeException("Mã giảm giá không tồn tại!"));
        if ("INACTIVE".equals(voucher.getStatus()) || voucher.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Mã giảm giá đã bị vô hiệu hóa hoặc hết hạn!");
        }
        if (voucher.getQuantity() <= 0) {
            throw new RuntimeException("Mã giảm giá đã hết lượt sử dụng!");
        }

        voucher.setQuantity(voucher.getQuantity() - 1);
        voucher.save(voucher);
    }
}