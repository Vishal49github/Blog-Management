package in.ashokit.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;

    private LocalDateTime createdAt;

    // ➤ Foreign Key: blog_id
    @ManyToOne
    @JoinColumn(name = "blog_id")   // 👉 Database मध्ये blog_id नावाचा FK column
    private Blog blog;

    // ➤ Foreign Key: user_id
    @ManyToOne
    @JoinColumn(name = "user_id")   // 👉 Database मध्ये user_id नावाचा FK column
    private User user;

    // ➤ Default Constructor
    public Comment() {
    }

    // ➤ All-Arguments Constructor
    public Comment(Long id, String content, LocalDateTime createdAt, Blog blog, User user) {
        this.id = id;
        this.content = content;
        this.createdAt = createdAt;
        this.blog = blog;
        this.user = user;
    }

    // ➤ Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Blog getBlog() {
        return blog;
    }

    public void setBlog(Blog blog) {
        this.blog = blog;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
