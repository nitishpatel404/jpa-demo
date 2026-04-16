package com.example.jpa_demo;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;

@Entity
public class Card {
    @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)

    int cardNo;

    @Column(name="date_of_birth",nullable = false,unique = true)
    String dob;

    @Enumerated(EnumType.STRING) // enum store in db as string
    Status status;

    @OneToOne    // relation child to parent
    @JoinColumn    //generate foreign key , join based on primay key
    User user;    // use parent class

    public Card()
    {

    }

    public Card(int cardNo, String dob,Status status) {
        this.cardNo = cardNo;
        this.dob = dob;
        this.status = status;
    }

    public int getCardNo() {
        return cardNo;
    }

    public void setCardNo(int cardNo) {
        this.cardNo = cardNo;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
