package tp.example.store.rest;

import org.springframework.web.bind.annotation.*;
import tp.example.store.dao.ArticleRepository;
import tp.example.store.bo.Article;
import org.springframework.web.bind.annotation.*;
import tp.example.store.dao.ArticlesService;
import tp.example.store.bo.ApiResponse;
import tp.example.store.dao.ArticlesService;
import java.util.List;
import java.util.Objects;

@RestController
public class ArticleController {

    public ArticleRepository articleRepository;
    public ArticlesService articlesService;
    public ArticleController(ArticleRepository articleRepository,
                             ArticlesService articlesService) {
        this.articleRepository = articleRepository;
        this.articlesService = articlesService;
    }
    @GetMapping("/articles")
    public ApiResponse<List<Article>> getAll() {
        return articlesService.getAll();
    }

    @GetMapping("/articles/{id}")
    public ApiResponse<Article> getId(@PathVariable("id")Long id) {
        return articlesService.getId(id);
    }

    @PostMapping("/save-title/{id}")
    public ApiResponse<Article> save(@PathVariable Long id, @RequestBody Article article) {  // person → article
        return articlesService.save(id,article);
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse<Object> delete(@PathVariable("id")Long id){
        return articlesService.delete(id);
    }
}
