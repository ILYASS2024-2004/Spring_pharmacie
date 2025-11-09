package ma.ensaf.demo.repository;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "fournisseur")
@Data 
@NoArgsConstructor // Ajoute le constructeur public Fournisseur() {}
@AllArgsConstructor // Ajoute le constructeur avec tous les champs
public class Fournisseur {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 
    
    private String nom; 
    private String contact; 
    private String adresse; 

    @OneToMany(mappedBy = "fournisseur", fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Produit> produits;


   
}