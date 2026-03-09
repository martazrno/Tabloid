package via.pro4.doc1_assignment.repository;

import via.pro4.doc1_assignment.model.Story;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IStoryRepository extends JpaRepository<Story, Integer> { }