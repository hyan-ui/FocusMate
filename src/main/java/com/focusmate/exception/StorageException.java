package com.focusmate.exception;

public class StorageException extends RuntimeException {
    public StorageException(String message) {
        super(message);
    }

    public StorageException(String message,Throwable cause){
        //Throwable 类型
        //所有Error类和Exception类的父类
        //这里传入一个Throwable是为了向上层传递具体异常
        //即异常链（Exception Chaining）
        super(message, cause);
    }
}
