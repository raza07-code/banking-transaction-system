package com.example.entity.customer;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;

@Entity
public class Customer extends PanacheEntity {



    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true, length = 15)
    @Pattern(
            regexp = "^[0-9]{5}-[0-9]{7}-[0-9]{1}$",
            message = "CNIC must be in format #####-#######-#"
    )
    private String cnic;
    private String mobile;



    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getCnic() {
        return cnic;
    }

    public void setCnic(String cnic) {
        this.cnic = cnic;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
}
