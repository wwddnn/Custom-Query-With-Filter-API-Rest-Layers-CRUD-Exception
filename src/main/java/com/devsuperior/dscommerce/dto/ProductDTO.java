package com.devsuperior.dscommerce.dto;

import com.devsuperior.dscommerce.entities.Product;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Schema(description = "DTO para representar um produto do catálogo") //Documentação OpenAPI
public class ProductDTO {

    @Schema(description = "Identificador único do produto", example = "1", accessMode = Schema.AccessMode.READ_ONLY) //Documentação OpenAPI
    private Long id;

    @Schema(description = "Nome comercial do produto", example = "Notebook") //openAPI documentation
    @Size(min = 3, max = 80, message = "O nome precisa ter entre 3 e 80 caracteres") //bean validation no atributo antes de qualquer processamento ou persistencia
    @NotBlank(message = "Campo requerido") //bean validation no atributo antes de qualquer processamento ou persistencia
    private String name;

    @Schema(description = "Descrição detalhada das especificações do produto", example = "Processador Intel Core i5") //Documentação OpenAPI
    @Size(min = 10, message = "Descricao precisa ter no minimo 10 caracteres") //bean validation no atributo antes de qualquer processamento ou persistencia
    @NotBlank(message = "Campo requerido") //bean validation no atributo antes de qualquer processamento ou persistencia
    private String description;

    @Schema(description = "Preço unitário do produto", example = "1200.00") //Documentação OpenAPI
    @NotNull(message = "Campo requerido") //bean validation no atributo antes de qualquer processamento ou persistencia
    @Positive(message = "O preco deve ser positivo") //bean validation no atributo antes de qualquer processamento ou persistencia
    private Double price;

    @Schema(description = "URL da imagem de exibição do produto", example = "https://www.google.com.br/img.jpg") //Documentação OpenAPI
    private String imgUrl;

    public ProductDTO() {
    }

    public ProductDTO(Long id, String name, String description, Double price, String imgUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.imgUrl = imgUrl;
    }

    public ProductDTO(Product entity) {
        id = entity.getId();
        name = entity.getName();
        description = entity.getDescription();
        price = entity.getPrice();
        imgUrl = entity.getImgUrl();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Double getPrice() {
        return price;
    }

    public String getImgUrl() {
        return imgUrl;
    }
}
