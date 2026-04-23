package com.example.ex02.service;

import com.example.ex01.entity.Order;
import com.example.ex01.entity.Wallet;
import com.example.ex01.repository.OrderRepository;
import com.example.ex01.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private WalletRepository walletRepository;

    // Annotation này thay thế hoàn toàn cho session.beginTransaction(), commit() và rollback()
    @Transactional(rollbackFor = Exception.class)
    public void processPayment(Long orderId, Long walletId, double totalAmount) {

        // 1. Lấy đơn hàng lên và cập nhật trạng thái
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng"));
        order.setStatus("PAID");
        orderRepository.save(order);

        // Giả lập lỗi hệ thống bất ngờ (Mất kết nối)
        if (true) {
            throw new RuntimeException("Kết nối đến cổng thanh toán thất bại!");
        }

        // 2. Lấy ví khách hàng và trừ tiền
        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví"));
        wallet.setBalance(wallet.getBalance() - totalAmount);
        walletRepository.save(wallet);
    }
}