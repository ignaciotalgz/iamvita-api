package com.algz.iamvita.excepciones;

public class UsuarioDuplicadoException extends RuntimeException{
    public UsuarioDuplicadoException(String message){
        super(message);
    }
}
