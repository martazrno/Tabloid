package via.pro4.doc1_assignment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import via.pro4.doc1_assignment.model.Author;
import via.pro4.doc1_assignment.repository.IAuthorRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService implements IAuthorService {

    @Autowired // injecting repo into service
    private IAuthorRepository authorRepository;

    @Override
    public Author addAuthor(Author author){return authorRepository.save(author);}

    @Override
    public List<Author> getAllAuthors(){return authorRepository.findAll();}

    @Override
    public Optional<Author> getAuthorById(int id){return authorRepository.findById(id);}

    @Override
    public void deleteAuthorById(int id){authorRepository.deleteById(id);}
}
