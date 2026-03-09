package via.pro4.doc1_assignment.repository;

import via.pro4.doc1_assignment.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAuthorRepository extends JpaRepository<Author, Integer> { }