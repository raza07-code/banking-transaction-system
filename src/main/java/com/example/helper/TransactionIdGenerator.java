package com.example.helper;

import java.time.LocalDateTime;
import java.util.UUID;

public class TransactionIdGenerator {

    public static String generate(){
        return "TXN-"+
                LocalDateTime.now() + "-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();
    }
}
