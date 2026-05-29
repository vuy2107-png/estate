package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "giao_dich")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Không được để trống")
    @Pattern(
            regexp = "^MGD-\\d{4}$",
            message = "Mã giao dịch phải đúng định dạng MGD-XXXX"
    )
    @Column(name = "transaction_code")
    private String transactionCode;

    @NotNull(message = "Không được để trống")
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @NotNull(message = "Không được để trống")
    @Enumerated(EnumType.STRING)
    @Column(name = "service_type")
    private ServiceType serviceType;

    @NotNull(message = "Không được để trống")
    @Future(message = "Ngày giao dịch phải lớn hơn hiện tại")
    @Column(name = "transaction_date")
    private LocalDate transactionDate;

    @NotNull(message = "Không được để trống")
    @Min(value = 500000, message = "Đơn giá phải lớn hơn 500000")
    private Double price;

    @NotNull(message = "Không được để trống")
    @Min(value = 20, message = "Diện tích phải lớn hơn 20")
    private Double area;
}