package ma.ensaf.demo.Controller;

//Emplacement: src/main/java/com/exemple/pharmacie/controller/AutresRestController.java

import org.springframework.beans.factory.annotation.Autowired;
//... autres imports ...
import org.springframework.web.bind.annotation.*;

import ma.ensaf.demo.repository.Categorie;
import ma.ensaf.demo.repository.CategorieRepository;
import ma.ensaf.demo.repository.Fournisseur;
import ma.ensaf.demo.repository.FournisseurRepository;
//--- CORRECTIONS ICI ---
import ma.ensaf.demo.repository.Tag; // <-- AJOUTEZ CELLE-CI
import ma.ensaf.demo.repository.TagRepository;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ma.ensaf.demo.repository.Categorie;
import ma.ensaf.demo.repository.CategorieRepository;
import ma.ensaf.demo.repository.Fournisseur;
import ma.ensaf.demo.repository.FournisseurRepository;
import ma.ensaf.demo.repository.TagRepository;

import java.util.List;



@RestController
@RequestMapping("/api")
public class AutresRestController {

 @Autowired private CategorieRepository categorieRepository;
 @Autowired private FournisseurRepository fournisseurRepository;
 @Autowired private TagRepository tagRepository;

 // --- CATEGORIES --- 
 @GetMapping("/categories")
 public List<Categorie> getCategories() { return categorieRepository.findAll(); }
 
 @PostMapping("/categories") 
 public Categorie createCategorie(@RequestBody Categorie c) { return categorieRepository.save(c); }
 
 @PutMapping("/categories/{id}") 
 public Categorie updateCategorie(@PathVariable Long id, @RequestBody Categorie c) {
     c.setId(id);
     return categorieRepository.save(c);
 }

 // --- FOURNISSEURS --- 
 @GetMapping("/fournisseurs")
 public List<Fournisseur> getFournisseurs() { return fournisseurRepository.findAll(); }
 
 @PostMapping("/fournisseurs") 
 public Fournisseur createFournisseur(@RequestBody Fournisseur f) { return fournisseurRepository.save(f); }

 @PutMapping("/fournisseurs/{id}") 
 public Fournisseur updateFournisseur(@PathVariable Long id, @RequestBody Fournisseur f) {
     f.setId(id);
     return fournisseurRepository.save(f);
 }
 
 // --- TAGS --- 
 @GetMapping("/tags")
 public List<Tag> getTags() { return tagRepository.findAll(); }
 
 @PostMapping("/tags")
 public Tag createTag(@RequestBody Tag t) { return tagRepository.save(t); }
}