package fr.fms.SpringShopMvc.web;

//dire à Java où trouver ces deux annotations (bibliothèque Spring Web)
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // cad que cette classe répond au navigateur avec des pages
public class ArticleController {

    // 1. Adresse "/" (l'accueil) : on renvoie le navigateur vers /index
    @GetMapping("/") //quand on ouvre l'adresse http://localhost:8080/
    public String accueil() {
        return "redirect:/index";
    }

    @GetMapping("/index")
    public String index() {
        return "articles"; //Spring (avec Thymeleaf) va chercher le fichier src/main/resources/templates/articles.html pour l'afficher dans le navigateur
    }
}