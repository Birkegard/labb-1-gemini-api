package se.iths.christoffer.labb1geminiapi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import se.iths.christoffer.labb1geminiapi.model.QAndA;
import se.iths.christoffer.labb1geminiapi.service.QAndAService;

@Controller
@RequestMapping("/")
public class QAndAController {
    private final QAndAService qAndAService;

    public QAndAController(QAndAService qAndAService) {
        this.qAndAService = qAndAService;
    }

    @GetMapping("/ask")
    public String askQuestion() {
        return "ask";
    }

    @PostMapping("/ask")
    public String question(@RequestParam String question, RedirectAttributes redirectAttributes) {
        QAndA qAndA = qAndAService.createQuestion(question);
        redirectAttributes.addFlashAttribute("answer", qAndA);
        return "redirect:/answer";
    }

    @GetMapping("/answer")
    public String answer(Model model) {
        return "answer";
    }

    @GetMapping
    public String getAllQAndA(Model model) {
        model.addAttribute("qandas", qAndAService.getAllQandAs());
        return "qandas";
    }
}
