package via.pro4.doc1_assignment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import via.pro4.doc1_assignment.model.Story;
import via.pro4.doc1_assignment.service.IStoryService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/stories")
public class StoryController {

    @Autowired
    private IStoryService storyService;

    @GetMapping
    public List<Story> getAllStories() {return storyService.getAllStories();}

    @GetMapping("/{id}")
    public Optional<Story> getStoryById(@PathVariable int id) {return storyService.getStoryById(id);}

    @PostMapping
    public Story addStory(@RequestBody Story story) {return storyService.addStory(story);}

    @DeleteMapping("/{id}")
    public void deleteStoryById(@PathVariable int id) {storyService.deleteStoryById(id);}
}
