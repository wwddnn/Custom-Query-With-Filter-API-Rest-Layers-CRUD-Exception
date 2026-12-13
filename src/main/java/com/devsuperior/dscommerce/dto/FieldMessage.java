package com.devsuperior.dscommerce.dto;

public class FieldMessage { //classe DTO usada para representar os erros de validacao dos campos, apos uso do Bean Validation

    private String fieldName;
    private String message;

    public FieldMessage(String fieldName, String message) {
        this.fieldName = fieldName;
        this.message = message;
    }
    public String getFieldName() {
        return fieldName;
    }
    public String getMessage() {
        return message;
    }
}
