package ma.ensaf.demo.repository;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
@Entity
@Table(name = "categorie") 
@Data
@NoArgsConstructor
@AllArgsConstructor


@Getter
@Setter
public class Categorie {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 

    private String nom; 
    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<Produit> getProduits() {
		return produits;
	}

	public void setProduits(List<Produit> produits) {
		this.produits = produits;
	}

	private String description;

    @OneToMany(mappedBy = "categorie", fetch = FetchType.LAZY)
    @JsonManagedReference // Empêche la boucle JSON (Côté "Un")
    private List<Produit> produits;
}