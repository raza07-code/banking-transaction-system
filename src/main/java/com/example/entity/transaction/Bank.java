package com.example.entity.transaction;

public enum Bank {

    BAHL("Bank Al Habib"),
    HBL("Habib Bank Limited"),
    UBL("United Bank Limited"),
    MCB("Muslim Commercial Bank"),
    MEEZAN("Meezan Bank"),
    STANDARD_CHARTERED("Standard Chartered");

    private final String fullName;

    Bank(String fullName){
        this.fullName = fullName;
    }

    public String getFullName() {
        return fullName;
    }

}
