package via.pro4.doc1_assignment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import via.pro4.doc1_assignment.model.Author;
import via.pro4.doc1_assignment.service.IAuthorService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping ("/authors")
public class AuthorController {

    @Autowired
    private IAuthorService authorService;

    @GetMapping
    public List<Author> getAllAuthors() {return authorService.getAllAuthors();}

    @GetMapping("/{id}")
    public Optional<Author> getAuthorById(@PathVariable int id) {return authorService.getAuthorById(id);}

    @PostMapping
    public Author addAuthor(@RequestBody Author author) {return authorService.addAuthor(author);}

    @DeleteMapping("/{id}")
    public void deleteAuthorById(@PathVariable int id) {authorService.deleteAuthorById(id);}
}
