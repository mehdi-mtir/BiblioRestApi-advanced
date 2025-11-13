package com.m2i.BiblioRestApi.controller;

import com.m2i.BiblioRestApi.dto.ExemplaireUpdateDTO;
import com.m2i.BiblioRestApi.dto.LivreDTO;
import com.m2i.BiblioRestApi.service.LivreService;
//import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

/**
 * Contrôleur REST pour la gestion des livres
 */
@RestController
@RequestMapping("/api/livres")
//Avec gestion des version : @RequestMapping("/api/v1/livres")
//Gestion des versions méthode 2 basée sur les headers des requêtes : à ajouter au dessus des méthodes -> @GetMapping(headers = "X-API-VERSION=1")
//Documantation :
//@Tag(name = "Livres", description = "API de gestion des livres")
//@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:3000"})
public class LivreController {

    @Autowired
    private LivreService livreService;

    /**
     * GET /api/livres - Liste tous les livres
     *
     * @return Liste de tous les livres

    @GetMapping
    public ResponseEntity<List<LivreDTO>> getAllLivres() {
        List<LivreDTO> livres = livreService.getAllLivres();
        return ResponseEntity.ok(livres);
    }
 */

    /**
     * GET /api/livres avec pagination
     */
    @GetMapping
    public ResponseEntity<Page<LivreDTO>> getAllLivres(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "titre") String sortBy) {
        Page<LivreDTO> livres = livreService.getAllLivresWithPagination(page, size, sortBy);
        return ResponseEntity.ok(livres);
    }

    /**
     * GET /api/livres/{id} - Récupère un livre par ID
     *
     * @param id L'identifiant du livre
     * @return Le livre trouvé
     */
    @GetMapping("/{id}")
    public ResponseEntity<LivreDTO> getLivreById(@PathVariable Long id) {
        LivreDTO livre = livreService.getLivreById(id);
        return ResponseEntity.ok(livre);
    }

    /**
     * GET /api/livres/isbn/{isbn} - Recherche par ISBN
     *
     * @param isbn L'ISBN du livre
     * @return Le livre trouvé
     */
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<LivreDTO> getLivreByIsbn(@PathVariable String isbn) {
        LivreDTO livre = livreService.getLivreByIsbn(isbn);
        return ResponseEntity.ok(livre);
    }

    /**
     * GET /api/livres/search - Recherche des livres par critères
     *
     * @param titre Titre du livre (recherche partielle, optionnel)
     * @param anneeMin Année minimum de publication (optionnel)
     * @param anneeMax Année maximum de publication (optionnel)
     * @return Liste des livres correspondant aux critères
     */
    @GetMapping("/search")
    public ResponseEntity<List<LivreDTO>> searchLivres(
            @RequestParam(required = false) String titre,
            @RequestParam(required = false) Integer anneeMin,
            @RequestParam(required = false) Integer anneeMax) {

        List<LivreDTO> livres;

        if (titre != null && !titre.isEmpty()) {
            livres = livreService.searchLivresByTitre(titre);
        } else if (anneeMin != null && anneeMax != null) {
            livres = livreService.searchLivresByAnnee(anneeMin, anneeMax);
        } else {
            livres = livreService.getAllLivres();
        }

        return ResponseEntity.ok(livres);
    }

    /**
     * POST /api/livres - Crée un nouveau livre
     *
     * @param livreDTO Les données du livre à créer
     * @return Le livre créé avec le statut 201 Created
     */
    @PostMapping
    public ResponseEntity<LivreDTO> createLivre(@Valid @RequestBody LivreDTO livreDTO) {
        LivreDTO createdLivre = livreService.createLivre(livreDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdLivre.getId())
                .toUri();

        return ResponseEntity.created(location).body(createdLivre);
    }

    /**
     * PUT /api/livres/{id} - Met à jour un livre
     *
     * @param id L'identifiant du livre à modifier
     * @param livreDTO Les nouvelles données du livre
     * @return Le livre mis à jour
     */
    @PutMapping("/{id}")
    public ResponseEntity<LivreDTO> updateLivre(
            @PathVariable Long id,
            @Valid @RequestBody LivreDTO livreDTO) {
        LivreDTO updatedLivre = livreService.updateLivre(id, livreDTO);
        return ResponseEntity.ok(updatedLivre);
    }

    /**
     * PATCH /api/livres/{id}/exemplaires - Met à jour le nombre d'exemplaires
     *
     * @param id L'identifiant du livre
     * @param updateDTO L'objet contenant le nouveau nombre d'exemplaires
     * @return Le livre mis à jour
     */
    @PatchMapping("/{id}/exemplaires")
    public ResponseEntity<LivreDTO> updateNombreExemplaires(
            @PathVariable Long id,
            @Valid @RequestBody ExemplaireUpdateDTO updateDTO) {
        LivreDTO updatedLivre = livreService.updateNombreExemplaires(
                id, updateDTO.getNombreExemplaires());
        return ResponseEntity.ok(updatedLivre);
    }

    /**
     * DELETE /api/livres/{id} - Supprime un livre
     *
     * @param id L'identifiant du livre à supprimer
     * @return Statut 204 No Content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivre(@PathVariable Long id) {
        livreService.deleteLivre(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * GET /api/livres/search/advanced - Recherche avancée
     */
    @GetMapping("/search/advanced")
    public ResponseEntity<List<LivreDTO>> searchLivresAdvanced(
            @RequestParam(required = false) String titre,
            @RequestParam(required = false) Integer anneeMin,
            @RequestParam(required = false) Integer anneeMax,
            @RequestParam(required = false) Long auteurId,
            @RequestParam(required = false) Boolean disponible) {

        List<LivreDTO> livres = livreService.searchLivresAdvanced(
                titre, anneeMin, anneeMax, auteurId, disponible);
        return ResponseEntity.ok(livres);
    }

    /**
     * GET /api/livres/{id} avec liens HATEOAS
     */
    @GetMapping("/hateoas/{id}")

    public ResponseEntity<EntityModel<LivreDTO>> getLivreByIdWithLinks(@PathVariable Long id) {
        LivreDTO livre = livreService.getLivreById(id);

        // Créer les liens
        Link selfLink = linkTo(methodOn(LivreController.class)
                .getLivreByIdWithLinks(id)).withSelfRel();

        Link allLivresLink = linkTo(methodOn(LivreController.class)
                .getAllLivres(0, 10, "titre")).withRel("all-livres");

        Link auteurLink = linkTo(methodOn(AuteurController.class)
                .getAuteurById(livre.getAuteurId())).withRel("auteur");

        Link updateLink = linkTo(methodOn(LivreController.class)
                .updateLivre(id, null)).withRel("update");

        Link deleteLink = linkTo(methodOn(LivreController.class)
                .deleteLivre(id)).withRel("delete");

        // Créer l'entité avec les liens
        EntityModel<LivreDTO> resource = EntityModel.of(livre,
                selfLink, allLivresLink, auteurLink, updateLink, deleteLink);

        return ResponseEntity.ok(resource);
    }

    /**
     * GET /api/livres avec liens HATEOAS
     */
    @GetMapping("/hateoas")
    public ResponseEntity<CollectionModel<EntityModel<LivreDTO>>> getAllLivresWithLinks() {
        List<LivreDTO> livres = livreService.getAllLivres();

        List<EntityModel<LivreDTO>> livreResources = livres.stream()
                .map(livre -> {
                    Link selfLink = linkTo(methodOn(LivreController.class)
                            .getLivreByIdWithLinks(livre.getId())).withSelfRel();
                    return EntityModel.of(livre, selfLink);
                })
                .collect(Collectors.toList());

        Link selfLink = linkTo(methodOn(LivreController.class)
                .getAllLivresWithLinks()).withSelfRel();

        CollectionModel<EntityModel<LivreDTO>> collectionModel =
                CollectionModel.of(livreResources, selfLink);

        return ResponseEntity.ok(collectionModel);
    }


}
