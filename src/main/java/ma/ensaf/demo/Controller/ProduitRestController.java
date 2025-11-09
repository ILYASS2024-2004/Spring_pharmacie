package ma.ensaf.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ma.ensaf.demo.repository.DetailProduit;
import ma.ensaf.demo.repository.Produit;

import java.util.List;

@RestController
@RequestMapping("/api") 
public class ProduitRestController {

    @Autowired
    private ma.ensaf.demo.repository.ProduitRepository produitRepository;

    // GET /api/produits → lister les produits
    @GetMapping("/produits")
    public List<Produit> listerProduits() {
        return produitRepository.findAll();
    }

    // GET /api/produits/{id} → afficher un produit 
    @GetMapping("/produits/{id}")
    public ResponseEntity<Produit> getProduitParId(@PathVariable Long id) {
        return produitRepository.findById(id)
                .map(ResponseEntity::ok) // Status 200 OK 
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/produits → ajouter un produit [cite: 133, 150]
    @PostMapping("/produits")
    public ResponseEntity<Produit> ajouterProduit(@RequestBody Produit produit) {
        // Le CascadeType.ALL sur detailProduit s'occupe de le sauvegarder
        Produit nouveauProduit = produitRepository.save(produit);
        return ResponseEntity.status(HttpStatus.CREATED).body(nouveauProduit); 
    }

    // PUT /api/produits/{id} → modifier un produit 
    @PutMapping("/produits/{id}")
    public ResponseEntity<Produit> modifierProduit(@PathVariable Long id, @RequestBody Produit produitDetails) {
        return produitRepository.findById(id)
                .map(produitExistant -> {
                    // Mise à jour de tous les champs
                    produitExistant.setNom(produitDetails.getNom()); 
                    produitExistant.setDescription(produitDetails.getDescription()); 
                    produitExistant.setPrix(produitDetails.getPrix()); 
                    produitExistant.setCodeBarre(produitDetails.getCodeBarre()); 
                    produitExistant.setDateExpiration(produitDetails.getDateExpiration()); 
                    
                    // Mise à jour des relations
                    produitExistant.setCategorie(produitDetails.getCategorie()); 
                    produitExistant.setFournisseur(produitDetails.getFournisseur()); 
                    produitExistant.setTags(produitDetails.getTags()); 
                    
                    // Mise à jour du détail
                    if (produitDetails.getDetailProduit() != null) {
                    	 DetailProduit detailExistant = produitExistant.getDetailProduit();
                        DetailProduit detailNouveau = produitDetails.getDetailProduit();
                        detailExistant.setFabricant(detailNouveau.getFabricant());
                        detailExistant.setPaysOrigine(detailNouveau.getPaysOrigine()); 
                        detailExistant.setComposition(detailNouveau.getComposition()); 
                        detailExistant.setDosage(detailNouveau.getDosage()); 
                        detailExistant.setIndications(detailNouveau.getIndications()); 
                    }

                    Produit misAJour = produitRepository.save(produitExistant);
                    return ResponseEntity.ok(misAJour); 
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/produits/{id} → supprimer un produit 
    @DeleteMapping("/produits/{id}")
    public ResponseEntity<Object> supprimerProduit(@PathVariable Long id) {
        return produitRepository.findById(id)
                .map(produit -> {
                    produitRepository.delete(produit);
                    return ResponseEntity.noContent().build(); // Status 204 No Content 
                })
                .orElse(ResponseEntity.notFound().build());
    }
}