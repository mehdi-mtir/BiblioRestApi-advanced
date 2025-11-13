package com.m2i.BiblioRestApi.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LivreDetailDTO {

    private Long id;

    private String titre;

    @JsonProperty("code_isbn")
    private String isbn;

    @JsonFormat(pattern = "yyyy")
    private Integer anneePublication;

    @JsonProperty("stock")
    private Integer nombreExemplaires;

    @JsonProperty("disponible")
    public boolean isDisponible() {
        return nombreExemplaires != null && nombreExemplaires > 0;
    }

    private AuteurSimpleDTO auteur;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateCreation;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateModification;

    private String description;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String editeur;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Integer nombrePages;
}

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class AuteurSimpleDTO {
    private Long id;

    @JsonProperty("nom_complet")
    private String nomComplet;

    private String email;
}
