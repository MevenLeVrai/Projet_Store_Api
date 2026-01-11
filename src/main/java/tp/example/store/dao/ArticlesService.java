package tp.example.store.dao;

import tp.example.store.bo.ApiResponse;
import tp.example.store.bo.Article;
import java.util.List;
import org.springframework.stereotype.Service;


@Service
public class ArticlesService {

    public ArticleRepository articleRepository;

    public ArticlesService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public ApiResponse<List<Article>> getAll() {
        List<Article> articles = articleRepository.findAll();
        return new ApiResponse<>(202, "La liste des articles", articles);
    }

    public ApiResponse<Article> getId(Long id) {
        if (articleRepository.findById(id).isPresent()) {
            Article article = articleRepository.findById(id).orElse(null);
            return new ApiResponse<>(202, "L'article : ", article);
        }
        else {
            return new ApiResponse<>(703, "Data :", null);
        }
    }

    public ApiResponse<Article> save(Long id, Article article) {
        // Modifier l'article en fonction de l'ID
        if(articleRepository.findById(id).isPresent()) {
            article.setId(id);
            Article saved = articleRepository.save(article);
            return new ApiResponse<>(203, "Article modifié", saved);
        }
        // Comme @GeneratedValue(strategy = GenerationType.IDENTITY) dans l'id de Person
        // On recreer un id par défaut
        else {
            Article saved = articleRepository.save(article);
            return new ApiResponse<>(202, "Article créé", saved);
        }
    }

    public ApiResponse<Object> delete(Long id) {
        if(articleRepository.findById(id).isPresent()) {
            articleRepository.deleteById(id);
            return new ApiResponse<>(202, "Article suprimé avec succès", null);
        }
        return new ApiResponse<>(703, "L'article n'existe pas",  null);
    }
}
