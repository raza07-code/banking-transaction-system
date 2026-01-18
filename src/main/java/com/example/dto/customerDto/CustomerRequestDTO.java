package com.example.dto.customerDto;

import jakarta.validation.constraints.NotBlank;

public class CustomerRequestDTO {

    @NotBlank
    private String fullName;

    @NotBlank
    private String cnic;

    @NotBlank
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
