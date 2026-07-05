package com.elevatemartcartservice.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class CartProductNotFoundException extends RuntimeException{
    public CartProductNotFoundException(String message){
        super(message);
    }
}
