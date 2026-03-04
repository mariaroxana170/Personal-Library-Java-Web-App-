/** Clasa pentru gestionarea rutelor /carti si interactiunea cu paginile Thymeleaf
 * @author Sultzer Roxana-Maria
 * @version 8 Ianuarie 2026
 */
package acs.upb.biblioteca_personala.controller;

import acs.upb.biblioteca_personala.model.Carte;
import acs.upb.biblioteca_personala.model.StatusCarte;
import acs.upb.biblioteca_personala.model.StadiuLectura;
import acs.upb.biblioteca_personala.service.CarteService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/carti")
public class CarteController {

    private final CarteService service;

    public CarteController(CarteService service) {
        this.service = service;
    }

    private void puneListeInModel(Model model) {
        model.addAttribute("statusuri", StatusCarte.values());
        model.addAttribute("stadiiLectura", StadiuLectura.values());
    }

    @GetMapping
    public String lista(
            @RequestParam(required = false) String q,
            @RequestParam(required = false, defaultValue = "titlu_asc") String sort,
            Model model) {

        var carti = service.cauta(q);

        switch (sort) {
            case "titlu_desc" -> carti.sort((a, b) -> safe(a.getTitlu()).compareToIgnoreCase(safe(b.getTitlu())) * -1);
            case "an_asc" -> carti.sort((a, b) -> safeInt(a.getAnAparitie()) - safeInt(b.getAnAparitie()));
            case "an_desc" -> carti.sort((a, b) -> safeInt(b.getAnAparitie()) - safeInt(a.getAnAparitie()));
            case "rating_asc" -> carti.sort((a, b) -> Double.compare(safeDouble(a.getRating()), safeDouble(b.getRating())));
            case "rating_desc" -> carti.sort((a, b) -> Double.compare(safeDouble(b.getRating()), safeDouble(a.getRating())));
            default -> carti.sort((a, b) -> safe(a.getTitlu()).compareToIgnoreCase(safe(b.getTitlu())));
        }

        model.addAttribute("carti", carti);
        model.addAttribute("q", q == null ? "" : q);
        model.addAttribute("sort", sort);

        return "carti/lista";
    }

    private String safe(String s) {
        return s == null ? "" : s;
    }

    private int safeInt(Integer x) {
        return x == null ? 0 : x;
    }

    private double safeDouble(Double x) {
        return x == null ? 0.0 : x;
    }

    @GetMapping("/adauga")
    public String adaugaForm(Model model) {
        model.addAttribute("carte", new Carte());
        model.addAttribute("esteEdit", false);
        puneListeInModel(model);
        return "carti/formular";
    }

    @GetMapping("/statistici")
    public String statistici(Model model) {
        model.addAttribute("stats", service.calculeazaStatistici());
        return "carti/statistici";
    }

    @PostMapping
    public String adaugaSubmit(@Valid @ModelAttribute("carte") Carte carte,
                               BindingResult br,
                               @RequestParam(name = "pozaFisier", required = false) MultipartFile pozaFisier,
                               Model model) {

        if (br.hasErrors()) {
            model.addAttribute("esteEdit", false);
            puneListeInModel(model);
            return "carti/formular";
        }

        service.adaugaCarte(carte, pozaFisier);
        return "redirect:/carti";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Carte c = service.getCarte(id)
                .orElseThrow(() -> new RuntimeException("Cartea nu exista"));

        model.addAttribute("carte", c);
        model.addAttribute("esteEdit", true);
        puneListeInModel(model);
        return "carti/formular";
    }

    @PostMapping("/update/{id}")
    public String updateSubmit(@PathVariable Long id,
                               @Valid @ModelAttribute("carte") Carte carte,
                               BindingResult br,
                               @RequestParam(name = "pozaFisier", required = false) MultipartFile pozaFisier,
                               Model model) {

        if (br.hasErrors()) {
            model.addAttribute("esteEdit", true);
            puneListeInModel(model);
            return "carti/formular";
        }

        service.updateCarte(id, carte, pozaFisier);
        return "redirect:/carti";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.stergeCarte(id);
        return "redirect:/carti";
    }
}
