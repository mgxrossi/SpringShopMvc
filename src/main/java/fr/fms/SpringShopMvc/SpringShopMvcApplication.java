package fr.fms.SpringShopMvc;  //ce fichier habite dans le dossier où il est rangé, Spring cherchera tous mes autres fichiers (entities, dao…) à partir d'ici

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

import fr.fms.SpringShopMvc.dao.ArticleRepository;
import fr.fms.SpringShopMvc.entities.Article;

//C'est ici que l'application commence.
// Spring fouille ce dossier et tous ses sous-dossiers. 
// Il trouve @Entity, ArticleRepository, et plus tard mes contrôleurs. 
// Il lit aussi application.properties pour se connecter à la base, et démarre Tomcat (le serveur web)

@SpringBootApplication
public class SpringShopMvcApplication implements CommandLineRunner{
//La classe principale. Son nom doit être exactement celui du fichier
//une promesse : cette classe a une méthode run à lancer au démarrage
//en gros SpringShopMvcApplication s'engage à savoir faire ce que demande CommandLineRunner
//Conséquence : Spring appellera run automatiquement, une fois que tout est prêt

	private final ArticleRepository articleRepository; //place réservée pour le magasinier des articles, le type donc ce qu'on y range puis le nom de la boite
	
	//le constructeur : l'injection de dépendance se fait ici, Spring va chercher un ArticleRepository et le mettre dans la boite articleRepository
	//porte par laquelle Spring livre le magasinier
	public SpringShopMvcApplication(ArticleRepository articleRepository) {
		this.articleRepository = articleRepository;
	}

	//la méthode main est le point d'entrée de l'application,la toute premiere methode et celle qui lance Spring
	//Spring, démarre l'application dont la classe principale est SpringShopMvcApplication
	//args pour d'éventuels paramètres de lancement
	public static void main(String[] args) {
		SpringApplication.run(SpringShopMvcApplication.class, args);
	}

	@Override //cette méthode tient la promesse faite par implements CommandLineRunner
	public void run(String... args) { //le nom et la forme imposés par CommandLineRunner
		if (articleRepository.count() > 0) {
			return;
		} //si le nombre d'articles en base est plus grand que 0, alors arrête-toi là
		//count() est une méthode gratuite, héritée de JpaRepository
		//return; : on sort tout de suite de la méthode, donc les save en dessous ne sont pas exécutés

		articleRepository.save(new Article(null, "Iphone 18", "Apple", 1400));
		articleRepository.save(new Article(null, "Samsung S50", "Samsung", 1100));
		articleRepository.save(new Article(null, "Huawei P15", "Huawei", 700));
		articleRepository.save(new Article(null, "Nokia 3310", "Nokia", 30));
		//fabrique un article en mémoire
		//Où Java va chercher le constructeur : dans Article.java mais il n'est pas écrit dedans c'est Lombok qui l'a fabriqué
		//on demande au magasinier de ranger cet article dans la base, save c est une méthode gratuite de JpaRepository
		//Hibernate transforme l'objet en SQL, l'envoie à MariaDB en utilisant la connexion décrite dans application.properties, et MariaDB donne l'id

		articleRepository.findAll().forEach(System.out::println);
		//le magasinier rapporte tous les articles de la base, et pour chacun d'eux, on demande à Java d'appeler System.out.println(article)
	}	

}
