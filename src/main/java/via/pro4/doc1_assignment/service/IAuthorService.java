package via.pro4.doc1_assignment.service;

import via.pro4.doc1_assignment.model.Author;
import java.util.List;
import java.util.Optional;

public interface IAuthorService {
    Author addAuthor(Author author);
    List<Author> getAllAuthors();
    Optional<Author> getAuthorById(int id);
    void deleteAuthorById(int id);
}