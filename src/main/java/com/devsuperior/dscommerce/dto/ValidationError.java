package com.devsuperior.dscommerce.dto;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class ValidationError extends CustomError { //criamos esse dto para aproveitar as informacoes contidas em CustomError e tambem a lista de FieldMessage

    private List<FieldMessage> errors = new ArrayList<>(); //cria uma lista de FieldMessage

    public ValidationError(Instant timestamp, Integer status, String error, String path) {
        super(timestamp, status, error, path); //chama o construtor da superclasse CustomError
    }

    public List<FieldMessage> getErrors() { //cria um metodo para retornar a lista de FieldMessage
        return errors;
    }

    public void addError(String fieldName, String message) { //cria um metodo para adicionar um erro
        errors.add(new FieldMessage(fieldName, message));
    }

}
