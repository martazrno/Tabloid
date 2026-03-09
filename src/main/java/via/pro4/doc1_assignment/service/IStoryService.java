package via.pro4.doc1_assignment.service;

import via.pro4.doc1_assignment.model.Story;
import java.util.List;
import java.util.Optional;

public interface IStoryService {
    Story addStory(Story story);
    List<Story> getAllStories();
    Optional<Story> getStoryById(int id);
    void deleteStoryById(int id);
}