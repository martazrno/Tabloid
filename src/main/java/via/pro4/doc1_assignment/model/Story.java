package via.pro4.doc1_assignment.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Story {

    @Id // auto generate ids in db
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne // many stories can be of one author
    @JoinColumn(name = "author_id") //make a column that points to author id (FK)
    private Author author;

    private String title;
    private String description;
    private LocalDate date;
    private String content;

    public Story() {}

    public Story(String title, String description, Author author, String content) {
        this.title = title;
        this.description = description;
        this.author = author;
        this.content = content;
    }

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}
    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}
    public Author getAuthor() {return author;}
    public void setAuthor(Author author) {this.author = author;}
    public LocalDate getDate() {return date;}
    public String getContent() {return content;}
    public void setContent(String content) {this.content = content;}
    public int getId() {return id;}
}


