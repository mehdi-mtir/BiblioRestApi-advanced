package com.m2i.BiblioRestApi.specification;

import com.m2i.BiblioRestApi.model.Livre;
import org.springframework.data.jpa.domain.Specification;

public class LivreSpecification {

    public static Specification<Livre> hasTitre(String titre) {
        return (root, query, criteriaBuilder) -> {
            if (titre == null || titre.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("titre")),
                    "%" + titre.toLowerCase() + "%"
            );
        };
    }

    public static Specification<Livre> hasAnneeGreaterThanOrEqual(Integer anneeMin) {
        return (root, query, criteriaBuilder) -> {
            if (anneeMin == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.greaterThanOrEqualTo(
                    root.get("anneePublication"), anneeMin
            );
        };
    }

    public static Specification<Livre> hasAnneeLessThanOrEqual(Integer anneeMax) {
        return (root, query, criteriaBuilder) -> {
            if (anneeMax == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.lessThanOrEqualTo(
                    root.get("anneePublication"), anneeMax
            );
        };
    }

    public static Specification<Livre> hasAuteur(Long auteurId) {
        return (root, query, criteriaBuilder) -> {
            if (auteurId == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("auteur").get("id"), auteurId);
        };
    }

    public static Specification<Livre> hasExemplairesDisponibles() {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.greaterThan(root.get("nombreExemplaires"), 0);
    }
}
