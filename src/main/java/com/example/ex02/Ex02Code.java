package com.example.ex02;

import com.example.ex02.entity.Order;
import com.example.ex02.entity.Product;
import jakarta.persistence.EntityManager;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Ex02Code {

    @Autowired
    private EntityManager entityManager;

    public void cancelOrder(Long orderId) {
        // Dùng EntityManager để lấy Session gốc của Hibernate
        Session session = entityManager.unwrap(Session.class);
        Transaction transaction = null;

        try {
            // TODO: Khởi tạo Transaction ở đây?
            // ĐÁP ÁN: Mở giao dịch
            transaction = session.beginTransaction();
            Order order = session.find(Order.class, orderId);
            if (order == null) {
                throw new Exception("Đơn hàng không tồn tại!");
            }

            // Bước 1: Hủy đơn hàng
            order.setStatus("CANCELLED");
            session.merge(order); // Dùng merge thay cho update

            // Bước 2: Hoàn kho
            if (order.getProductId() == null) {
                throw new Exception("Dữ liệu lỗi: Đơn hàng không có mã sản phẩm!");
            }

            Product product = session.find(Product.class, order.getProductId());
            if (product != null) {
                product.setStock(product.getStock() + order.getQuantity());
                session.merge(product); // Dùng merge thay cho update
            }
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("Lỗi: " + e.getMessage() + " - Đã rollback toàn bộ dữ liệu.");
        }

    }
}