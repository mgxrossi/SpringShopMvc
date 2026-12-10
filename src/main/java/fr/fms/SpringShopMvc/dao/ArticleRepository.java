package fr.fms.SpringShopMvc.dao;

import java.util.List;
import fr.fms.SpringShopMvc.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ArticleRepository extends JpaRepository<Article, Long> {

}
