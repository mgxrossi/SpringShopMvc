package fr.fms.SpringShopMvc.web;

import java.util.List;

//dire à Java où trouver ces deux annotations (bibliothèque Spring Web)
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import fr.fms.SpringShopMvc.entities.Article;
import fr.fms.SpringShopMvc.service.ArticleService;

@Controller // cad que cette classe répond au navigateur avec des pages
public class ArticleController {

      // la boîte pour le service (le vendeur)
    private final ArticleService articleService;

    // Spring livre le service (injection)
    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    // 1. Adresse "/" (l'accueil) : on renvoie le navigateur vers /index
    @GetMapping("/") //quand on ouvre l'adresse http://localhost:8080/
    public String accueil() {
        return "redirect:/index";
    }

    @GetMapping("/index")
    public String index(Model model) {   // Spring vous donne un panier vide et fournit le panier tout seul
        List<Article> articles = articleService.getAllArticles(); // demander les articles au service, List<Article> c'est le nom de l'étiquette collée sur les données
        model.addAttribute("listArticle", articles);         // les mettre dans le panier, sous le nom "listArticle"
        return "articles";
        //Spring (avec Thymeleaf) va chercher le fichier src/main/resources/templates/articles.html pour l'afficher dans le navigateur
    }
    
}
