package com.m2i.BiblioRestApi.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
//import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
//@Schema(description = "Objet de transfert de données pour un livre")

public class LivreDTO {

    //@Schema(description = "Identifiant unique du livre", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    //@Schema(description = "Titre du livre", example = "Les Misérables", required = true)
    @NotBlank(message = "Le titre est obligatoire")
    @Size(min = 1, max = 200, message = "Le titre doit contenir entre 1 et 200 caractères")
    private String titre;

    //@Schema(description = "Code ISBN-13 du livre", example = "9782070409228", required = true)
    @NotBlank(message = "L'ISBN est obligatoire")
    @Pattern(regexp = "^(978|979)[0-9]{10}$", message = "Format ISBN-13 invalide")
    private String isbn;

    //@Schema(description = "Année de publication", example = "1862", required = true, minimum = "1000", maximum = "2100")
    @NotNull(message = "L'année de publication est obligatoire")
    @Min(value = 1000, message = "L'année doit être supérieure à 1000")
    @Max(value = 2100, message = "L'année doit être inférieure à 2100")
    private Integer anneePublication;

    //@Schema(description = "Nombre d'exemplaires disponibles", example = "5", minimum = "0")
    @Min(value = 0, message = "Le nombre d'exemplaires ne peut pas être négatif")
    private Integer nombreExemplaires;

    //@Schema(description = "Identifiant de l'auteur", example = "1", required = true)
    @NotNull(message = "L'ID de l'auteur est obligatoire")
    private Long auteurId;

    // Pour la lecture seulement (ignoré lors de la création/mise à jour)
    //@Schema(description = "Nom complet de l'auteur", example = "Victor Hugo", accessMode = Schema.AccessMode.READ_ONLY)
    private String nomCompletAuteur;
}