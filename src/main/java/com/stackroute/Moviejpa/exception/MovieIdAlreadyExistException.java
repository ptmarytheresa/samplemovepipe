package com.stackroute.Moviejpa.exception;

public class MovieIdAlreadyExistException extends  Exception{
    public MovieIdAlreadyExistException(String s)
    {
        super(s);
    }
}
