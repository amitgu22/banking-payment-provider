package com.bank.consumer.entity;

@SuppressWarnings("unused")
@Entity
@Table(name = "payments")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentEntity {
    private String id;
    private double amount;
    private String currency;
    private long timestamp;
    private String status;

    // TODO: add getters/setters and JPA annotations if using a database
    
}
