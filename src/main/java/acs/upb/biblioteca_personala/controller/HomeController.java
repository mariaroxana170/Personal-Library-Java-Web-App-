/** Clasa pentru controller-ul paginilor generale (home si about).
 * @author Sultzer Roxana-Maria
 * @version 8 Ianuarie 2026
 */
package acs.upb.biblioteca_personala.controller;

import acs.upb.biblioteca_personala.service.CarteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final CarteService carteService;

    public HomeController(CarteService carteService) {
        this.carteService = carteService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("titluPagina", "Home");
        model.addAttribute("nrCarti", carteService.countCarti());
        return "home";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("titluPagina", "Despre");
        return "about";
    }
}
