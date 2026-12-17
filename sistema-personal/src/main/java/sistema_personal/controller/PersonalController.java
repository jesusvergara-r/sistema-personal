
package sistema_personal.controller;

import sistema_personal.model.Personal;
import sistema_personal.repository.PersonalRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PersonalController {

    private final PersonalRepository repository;

    public PersonalController(PersonalRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String listar(Model model) {
        model.addAttribute("personales", repository.findAll());
        model.addAttribute("personal", new Personal());
        return "index";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Personal personal) {
        repository.save(personal);
        return "redirect:/";
    }
}
