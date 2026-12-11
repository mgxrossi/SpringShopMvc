package fr.fms.SpringShopMvc.service;

import fr.fms.SpringShopMvc.entities.Article;
import fr.fms.SpringShopMvc.dao.ArticleRepository;

import java.util.List;

import org.springframework.stereotype.Service;


@Service  // « Spring, fabrique cette classe et garde-la prête »
public class ArticleService {

    private final ArticleRepository articleRepository;   // la boîte pour le magasinier, le type de la boîte c'est mon repository

    public ArticleService(ArticleRepository articleRepository) {   // Spring livre le magasinier
        this.articleRepository = articleRepository;
    }

    public List<Article> getAllArticles() {
        return articleRepository.findAll();                         // pour « tous les articles », c'est une méthode gratuite du repository
    }
}

