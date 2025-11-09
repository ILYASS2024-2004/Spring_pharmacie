package ma.ensaf.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import ma.ensaf.demo.repository.ProduitRepository;

@Controller // [cite: 144]
public class ProduitWebController {

    @Autowired
    private ProduitRepository produitRepository;

    // Route pour l'affichage Thymeleaf 
    @GetMapping("/produits")
    public String listerProduits(Model model) {
        model.addAttribute("produits", produitRepository.findAll());
        return "liste-produits";
    }
}