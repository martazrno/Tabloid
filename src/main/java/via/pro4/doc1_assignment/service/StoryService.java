package via.pro4.doc1_assignment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import via.pro4.doc1_assignment.model.Story;
import via.pro4.doc1_assignment.repository.IStoryRepository;

import java.util.List;
import java.util.Optional;

@Service
public class StoryService implements IStoryService {

    @Autowired
    private IStoryRepository storyRepository;

    @Override
    public Story addStory(Story story){return storyRepository.save(story);}

    @Override
    public List<Story> getAllStories(){return  storyRepository.findAll();}

    @Override
    public Optional<Story> getStoryById(int id){return storyRepository.findById(id);}

    @Override
    public void deleteStoryById(int id){storyRepository.deleteById(id);}
}
