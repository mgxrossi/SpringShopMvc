package fr.fms.SpringShopMvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

import fr.fms.SpringShopMvc.dao.ArticleRepository;
import fr.fms.SpringShopMvc.entities.Article;

@SpringBootApplication
public class SpringShopMvcApplication implements CommandLineRunner{

	private final ArticleRepository articleRepository;
	
	public SpringShopMvcApplication(ArticleRepository articleRepository) {
		this.articleRepository = articleRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringShopMvcApplication.class, args);
	}

	@Override
	public void run(String... args) {
		articleRepository.save(new Article(null, "Iphone 18", "Apple", 1400));
		articleRepository.save(new Article(null, "Samsung S50", "Samsung", 1100));
		articleRepository.save(new Article(null, "Huawei P15", "Huawei", 700));
		articleRepository.save(new Article(null, "Nokia 3310", "Nokia", 30));

		articleRepository.findAll().forEach(System.out::println);
	}

}
