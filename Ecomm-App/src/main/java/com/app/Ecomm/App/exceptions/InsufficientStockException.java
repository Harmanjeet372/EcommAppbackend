package com.app.Ecomm.App.exceptions;

public class InsufficientStockException extends RuntimeException{
    public InsufficientStockException(String ProductName){
        super("Insufficient stock for product"+ProductName);
    }

}
