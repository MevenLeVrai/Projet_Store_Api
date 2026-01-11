package tp.example.store.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tp.example.store.bo.Article;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {

}
