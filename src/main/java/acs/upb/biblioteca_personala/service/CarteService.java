/** Clasa care implementeaza logica aplicației pentru gestionarea cărților (adăugare, modificare, ștergere, upload poza, statistici)
 * @author Sultzer Roxana-Maria
 * @version 8Ianuarie 2026
 */
package acs.upb.biblioteca_personala.service;

import acs.upb.biblioteca_personala.model.Carte;
import acs.upb.biblioteca_personala.repository.CarteRepository;
import acs.upb.biblioteca_personala.dto.CarteStatisticiDto;
import acs.upb.biblioteca_personala.model.StadiuLectura;
import acs.upb.biblioteca_personala.model.StatusCarte;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.EnumMap;
import java.util.Map;


@Service
public class CarteService {

    private final CarteRepository repo;
    private final Path folderUploads = Paths.get("uploads");

    public CarteService(CarteRepository repo) {
        this.repo = repo;

        try {
            if (!Files.exists(folderUploads)) {
                Files.createDirectories(folderUploads);
            }
        } catch (IOException e) {
            throw new RuntimeException("Nu pot crea folderul uploads: " + e.getMessage());
        }
    }
    public long countCarti() {
        return repo.count();
    }

    public List<Carte> getToateCartile() {
        return repo.findAll();
    }
    public List<Carte> cauta(String q) {
        if (q == null || q.trim().isEmpty()) {
            return repo.findAll();
        }
        String query = q.trim();
        return repo.findByTitluContainingIgnoreCaseOrAutorContainingIgnoreCase(query, query);
    }

    public CarteStatisticiDto calculeazaStatistici() {
        long tStart = System.nanoTime();

        List<Carte> carti = repo.findAll();
        CarteStatisticiDto dto = new CarteStatisticiDto();
        dto.setTotalCarti(carti.size());

        Map<StatusCarte, Integer> peStatus = new EnumMap<>(StatusCarte.class);
        for (StatusCarte s : StatusCarte.values()) peStatus.put(s, 0);

        Map<StadiuLectura, Integer> peStadiu = new EnumMap<>(StadiuLectura.class);
        for (StadiuLectura st : StadiuLectura.values()) peStadiu.put(st, 0);

        double sumaRating = 0.0;
        int nrRating = 0;

        double sumaProc = 0.0;
        int nrProc = 0;

        Carte maxRating = null;
        Carte minAn = null;
        Carte maxAn = null;

        for (Carte c : carti) {
            if (c.getStatus() != null) {
                peStatus.put(c.getStatus(), peStatus.get(c.getStatus()) + 1);
            }

            if (c.getStadiuLectura() != null) {
                peStadiu.put(c.getStadiuLectura(), peStadiu.get(c.getStadiuLectura()) + 1);
            }

            if (c.getRating() != null) {
                sumaRating += c.getRating();
                nrRating++;

                if (maxRating == null || c.getRating() > maxRating.getRating()) {
                    maxRating = c;
                }
            }

            if (c.getProcentCitit() != null) {
                sumaProc += c.getProcentCitit();
                nrProc++;
            }

            if (c.getAnAparitie() != null) {
                if (minAn == null || c.getAnAparitie() < minAn.getAnAparitie()) minAn = c;
                if (maxAn == null || c.getAnAparitie() > maxAn.getAnAparitie()) maxAn = c;
            }
        }

        dto.setNrPeStatus(peStatus);
        dto.setNrPeStadiu(peStadiu);

        dto.setRatingMediu(nrRating == 0 ? 0.0 : (sumaRating / nrRating));
        dto.setProcentMediu(nrProc == 0 ? 0.0 : (sumaProc / nrProc));

        dto.setCarteRatingMax(maxRating);
        dto.setCarteCeaMaiVeche(minAn);
        dto.setCarteCeaMaiNoua(maxAn);

        int maxStatus = 0;
        for (Integer v : peStatus.values()) if (v > maxStatus) maxStatus = v;
        dto.setMaxPeStatus(maxStatus);

        int maxStadiu = 0;
        for (Integer v : peStadiu.values()) if (v > maxStadiu) maxStadiu = v;
        dto.setMaxPeStadiu(maxStadiu);

        long tEnd = System.nanoTime();
        dto.setTimpCalculMs((tEnd - tStart) / 1_000_000);

        return dto;
    }

    public Optional<Carte> getCarte(Long id) {
        return repo.findById(id);
    }

    public void adaugaCarte(Carte carte, MultipartFile pozaFisier) {
        if (pozaFisier != null && !pozaFisier.isEmpty()) {
            String numePoza = salveazaPoza(pozaFisier);
            carte.setNumePoza(numePoza);
        }
        repo.save(carte);
    }

    public void updateCarte(Long id, Carte carteNoua, MultipartFile pozaFisier) {
        Carte carteVeche = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cartea nu exista"));

        String numePozaDePastrat = carteVeche.getNumePoza();

        if (pozaFisier != null && !pozaFisier.isEmpty()) {
            String numePozaNou = salveazaPoza(pozaFisier);

            if (numePozaDePastrat != null && !numePozaDePastrat.isBlank()) {
                stergeFisierPoza(numePozaDePastrat);
            }

            numePozaDePastrat = numePozaNou;
        }

        carteVeche.setTitlu(carteNoua.getTitlu());
        carteVeche.setAutor(carteNoua.getAutor());
        carteVeche.setGen(carteNoua.getGen());
        carteVeche.setLimba(carteNoua.getLimba());
        carteVeche.setAnAparitie(carteNoua.getAnAparitie());
        carteVeche.setRating(carteNoua.getRating());
        carteVeche.setStatus(carteNoua.getStatus());
        carteVeche.setNumePoza(numePozaDePastrat);
        carteVeche.setStadiuLectura(carteNoua.getStadiuLectura());
        carteVeche.setProcentCitit(carteNoua.getProcentCitit());

        repo.save(carteVeche);
    }

    public void stergeCarte(Long id) {
        Carte c = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cartea nu exista"));

        if (c.getNumePoza() != null && !c.getNumePoza().isBlank()) {
            stergeFisierPoza(c.getNumePoza());
        }

        repo.deleteById(id);
    }

    private String salveazaPoza(MultipartFile pozaFisier) {
        try {
            String numeOriginal = pozaFisier.getOriginalFilename();
            String extensie = iaExtensie(numeOriginal);

            String numeFinal = UUID.randomUUID().toString();
            if (!extensie.isEmpty()) {
                numeFinal += "." + extensie;
            }

            Path destinatie = folderUploads.resolve(numeFinal);
            Files.copy(pozaFisier.getInputStream(), destinatie, StandardCopyOption.REPLACE_EXISTING);

            return numeFinal;
        } catch (IOException e) {
            throw new RuntimeException("Nu am putut salva poza: " + e.getMessage());
        }
    }

    private void stergeFisierPoza(String numePoza) {
        try {
            Files.deleteIfExists(folderUploads.resolve(numePoza));
        } catch (IOException e) {
            System.out.println("Nu am putut sterge poza: " + e.getMessage());
        }
    }

    private String iaExtensie(String nume) {
        if (nume == null) return "";
        int poz = nume.lastIndexOf('.');
        if (poz < 0 || poz == nume.length() - 1) return "";
        return nume.substring(poz + 1).toLowerCase();
    }
}
