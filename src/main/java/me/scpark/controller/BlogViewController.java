package me.scpark.controller;

import lombok.RequiredArgsConstructor;
import me.scpark.domain.Article;
import me.scpark.dto.ArticleResponse;
import me.scpark.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BlogViewController {

    private final BlogService blogService;
    @GetMapping("/articles")
    public String getArticles(Model model){
        List<Article> articles=blogService.getAll();
        model.addAttribute("articles",articles);
        return "articles";



    }
    @GetMapping("/articles/{id}")
    public String getArticle(@PathVariable("id") Long id, Model model) {
        Article article = blogService.getId(id);
        model.addAttribute("article", article);
        return "article";
    }
    @GetMapping("/new-article")
    public String  newArticle(@RequestParam(required = false) Long id, Model model){
        if(id==null){
            model.addAttribute("article",new ArticleResponse());

        }else {
            Article article=blogService.getId(id);
            model.addAttribute("article",new ArticleResponse(article));
        }
        return "newArticle";
    }
}
