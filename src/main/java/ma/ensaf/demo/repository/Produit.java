package ma.ensaf.demo.repository;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "produit") // [cite: 12]
@Data
@NoArgsConstructor
@AllArgsConstructor

@Getter
@Setter
public class Produit {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // [cite: 12, 36]

    private String nom; // [cite: 12, 37]
    private String description; // [cite: 12, 38]
    private BigDecimal prix; // [cite: 12, 39]
    @Column(name = "code_barre") // [cite: 12, 92]
    private String codeBarre; // [cite: 12, 40]
    @Column(name = "date_expiration") // [cite: 12, 92]
    private LocalDate dateExpiration; // [cite: 12, 41]

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "categorie_id") // [cite: 12]
    @JsonBackReference("produit-categorie") // Côté "Plusieurs"
    private Categorie categorie;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "fournisseur_id") // [cite: 12]
    @JsonBackReference("produit-fournisseur") // Côté "Plusieurs"
    private Fournisseur fournisseur;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "detail_id", referencedColumnName = "id") // [cite: 12]
    @JsonManagedReference // Côté "Un"
    private DetailProduit detailProduit;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "produit_tag", // [cite: 17]
        joinColumns = @JoinColumn(name = "produit_id"), // [cite: 17]
        inverseJoinColumns = @JoinColumn(name = "tag_id") // [cite: 17]
    )
    private Set<Tag> tags;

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

	public BigDecimal getPrix() {
		return prix;
	}

	public void setPrix(BigDecimal prix) {
		this.prix = prix;
	}

	public String getCodeBarre() {
		return codeBarre;
	}

	public void setCodeBarre(String codeBarre) {
		this.codeBarre = codeBarre;
	}

	public LocalDate getDateExpiration() {
		return dateExpiration;
	}

	public void setDateExpiration(LocalDate dateExpiration) {
		this.dateExpiration = dateExpiration;
	}

	public Categorie getCategorie() {
		return categorie;
	}

	public void setCategorie(Categorie categorie) {
		this.categorie = categorie;
	}

	public Fournisseur getFournisseur() {
		return fournisseur;
	}

	public void setFournisseur(Fournisseur fournisseur) {
		this.fournisseur = fournisseur;
	}

	public DetailProduit getDetailProduit() {
		return detailProduit;
	}

	public void setDetailProduit(DetailProduit detailProduit) {
		this.detailProduit = detailProduit;
	}

	public Set<Tag> getTags() {
		return tags;
	}

	public void setTags(Set<Tag> tags) {
		this.tags = tags;
	}
    

	
}