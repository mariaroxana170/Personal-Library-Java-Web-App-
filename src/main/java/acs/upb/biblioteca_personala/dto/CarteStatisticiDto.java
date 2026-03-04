/** Clasa pentru transferul datelor de statistici catre interfata (DTO).
 * @author Sultzer Roxana-Maria
 * @version 8 Ianuarie 2025
 */
package acs.upb.biblioteca_personala.dto;

import acs.upb.biblioteca_personala.model.Carte;
import acs.upb.biblioteca_personala.model.StadiuLectura;
import acs.upb.biblioteca_personala.model.StatusCarte;
import java.util.EnumMap;
import java.util.Map;

public class CarteStatisticiDto {

    private int totalCarti;

    private Map<StatusCarte, Integer> nrPeStatus = new EnumMap<>(StatusCarte.class);
    private Map<StadiuLectura, Integer> nrPeStadiu = new EnumMap<>(StadiuLectura.class);

    private double ratingMediu;
    private double procentMediu;

    private Carte carteRatingMax;
    private Carte carteCeaMaiVeche;
    private Carte carteCeaMaiNoua;

    private int maxPeStatus;
    private int maxPeStadiu;
    private long timpCalculMs;

    public int getTotalCarti() {
        return totalCarti;
    }
    public void setTotalCarti(int totalCarti) {
        this.totalCarti = totalCarti;
    }

    public Map<StatusCarte, Integer> getNrPeStatus() {
        return nrPeStatus;
    }
    public void setNrPeStatus(Map<StatusCarte, Integer> nrPeStatus) {
        this.nrPeStatus = nrPeStatus;
    }

    public Map<StadiuLectura, Integer> getNrPeStadiu() {
        return nrPeStadiu;
    }
    public void setNrPeStadiu(Map<StadiuLectura, Integer> nrPeStadiu) {
        this.nrPeStadiu = nrPeStadiu;
    }

    public double getRatingMediu() {
        return ratingMediu;
    }
    public void setRatingMediu(double ratingMediu) {
        this.ratingMediu = ratingMediu;
    }

    public double getProcentMediu() {
        return procentMediu;
    }
    public void setProcentMediu(double procentMediu) {
        this.procentMediu = procentMediu;
    }

    public Carte getCarteRatingMax() {
        return carteRatingMax;
    }
    public void setCarteRatingMax(Carte carteRatingMax) {
        this.carteRatingMax = carteRatingMax;
    }

    public Carte getCarteCeaMaiVeche() {
        return carteCeaMaiVeche;
    }
    public void setCarteCeaMaiVeche(Carte carteCeaMaiVeche) {
        this.carteCeaMaiVeche = carteCeaMaiVeche;
    }

    public Carte getCarteCeaMaiNoua() {
        return carteCeaMaiNoua;
    }
    public void setCarteCeaMaiNoua(Carte carteCeaMaiNoua) {
        this.carteCeaMaiNoua = carteCeaMaiNoua;
    }

    public int getMaxPeStatus() {
        return maxPeStatus;
    }
    public void setMaxPeStatus(int maxPeStatus) {
        this.maxPeStatus = maxPeStatus;
    }

    public int getMaxPeStadiu() {
        return maxPeStadiu;
    }
    public void setMaxPeStadiu(int maxPeStadiu) {
        this.maxPeStadiu = maxPeStadiu;
    }

    public long getTimpCalculMs() {
        return timpCalculMs;
    }
    public void setTimpCalculMs(long timpCalculMs) {
        this.timpCalculMs = timpCalculMs;
    }
}
