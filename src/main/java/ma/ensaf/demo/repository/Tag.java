package ma.ensaf.demo.repository;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
import lombok.Getter;
import lombok.Setter;
@Entity
@Table(name = "tag")
@Data
@NoArgsConstructor
@AllArgsConstructor


@Getter
@Setter
public class Tag {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 

    private String libelle; 

    @ManyToMany(mappedBy = "tags", fetch = FetchType.LAZY)
    @JsonIgnore // Solution simple pour ManyToMany pour éviter la boucle
    private Set<Produit> produits;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getLibelle() {
		return libelle;
	}

	public void setLibelle(String libelle) {
		this.libelle = libelle;
	}

	public Set<Produit> getProduits() {
		return produits;
	}

	public void setProduits(Set<Produit> produits) {
		this.produits = produits;
	}
    
    
}