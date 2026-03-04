/** Clasa pentru entitatea Carte (mapare JPA pe tabela carti)
 * @author Sultzer Roxana-Maria
 * @version 8 Ianuarie 2025
 */
package acs.upb.biblioteca_personala.model;

import acs.upb.biblioteca_personala.model.StadiuLectura;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name = "carti")
public class Carte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Titlul este obligatoriu")
    @Size(max = 200, message = "Titlul e prea lung")
    private String titlu;

    @NotBlank(message = "Autorul este obligatoriu")
    @Size(max = 200, message = "Autorul e prea lung")
    private String autor;

    @Size(max = 100, message = "Genul e prea lung")
    private String gen;

    @NotNull(message = "Alege stadiul lecturii")
    @Enumerated(EnumType.STRING)
    private StadiuLectura stadiuLectura;

    @Min(value = 0, message = "Procentul nu poate fi negativ")
    @Max(value = 100, message = "Procentul maxim este 100")
    private Integer procentCitit;


    @Min(value = 0, message = "Anul nu poate fi negativ")
    @Max(value = 2026, message = "Anul pare prea mare")
    private Integer anAparitie;
    private String limba;

    @DecimalMin(value = "0.0", message = "Rating minim 0")
    @DecimalMax(value = "10.0", message = "Rating maxim 10")
    private Double rating;

    @NotNull(message = "Alege un status")
    @Enumerated(EnumType.STRING)
    private StatusCarte status;

    @Column(name = "nume_poza")
    private String numePoza;

    public Carte() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitlu() {
        return titlu;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGen() {
        return gen;
    }
    public String getLimba() {
        return limba;
    }

    public void setLimba(String limba) {
        this.limba = limba;
    }


    public void setGen(String gen) {
        this.gen = gen;
    }

    public StadiuLectura getStadiuLectura() {
        return stadiuLectura;
    }

    public void setStadiuLectura(StadiuLectura stadiuLectura) {
        this.stadiuLectura = stadiuLectura;
    }

    public Integer getProcentCitit() {
        return procentCitit;
    }

    public void setProcentCitit(Integer procentCitit) {
        this.procentCitit = procentCitit;
    }

    public Integer getAnAparitie() {
        return anAparitie;
    }

    public void setAnAparitie(Integer anAparitie) {
        this.anAparitie = anAparitie;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public StatusCarte getStatus() {
        return status;
    }

    public void setStatus(StatusCarte status) {
        this.status = status;
    }

    public String getNumePoza() {
        return numePoza;
    }

    public void setNumePoza(String numePoza) {
        this.numePoza = numePoza;
    }
}
