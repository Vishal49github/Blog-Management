package in.ashokit.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.bindings.CommentForm;
import in.ashokit.entity.Blog;
import in.ashokit.entity.Comment;
import in.ashokit.entity.User;
import in.ashokit.repository.BlogRepo;
import in.ashokit.repository.CommentRepo;
import in.ashokit.repository.UserRepo;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepo commentRepo;

    @Autowired
    private BlogRepo blogRepo;

    @Autowired
    private UserRepo userRepo;

    @Override
    public String saveComment(CommentForm form) {
        // Step 1: Get Blog
        Blog blog = blogRepo.findById(form.getBlogId()).orElse(null);
        if (blog == null) {
            return "Invalid blog reference";
        }

        // Step 2: Check if user already exists by email
        User user = userRepo.findByEmail(form.getEmail());

        if (user == null) {
            // Create temporary user
            user = new User();
            user.setName(form.getName());
            user.setEmail(form.getEmail());
            user.setPassword("temp123"); // Optional, just placeholder
            user.setRole("GUEST");       // Or "READER"
            user = userRepo.save(user);
        }

        // Step 3: Prepare Comment entity
        Comment comment = new Comment();
        comment.setContent(form.getContent());
        comment.setCreatedAt(LocalDateTime.now());
        comment.setUser(user);
        comment.setBlog(blog);

        // Step 4: Save
        commentRepo.save(comment);

        return "Comment saved successfully";
    }

    @Override
    public List<Comment> getCommentsByBlogId(Long blogId) {
        return commentRepo.findByBlogId(blogId);
    }
    
    @Override
    public List<Comment> getCommentsForUserBlogs(Long userId) {
        return commentRepo.findAllCommentsByUserBlogs(userId);
    }
    
    @Override
    public void deleteCommentById(Long commentId, Long userId) {
        Comment comment = commentRepo.findById(commentId).orElse(null);

        if (comment != null && comment.getBlog().getUser().getId().equals(userId)) {
            commentRepo.deleteById(commentId);
        }
    }

}
