package in.ashokit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import in.ashokit.entity.Comment;
import in.ashokit.entity.User;
import in.ashokit.service.CommentService;
import jakarta.servlet.http.HttpSession;

@Controller
public class CommentController {
	
	@Autowired
	private HttpSession session;
	
	@Autowired
	private CommentService commentService;

    @GetMapping("/comments")
    public String viewMyComments(Model model) {
        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        List<Comment> myComments = commentService.getCommentsForUserBlogs(user.getId());
        model.addAttribute("myComments", myComments);

        return "my-comments";  // Create this page
    }
    
    @GetMapping("/comment/delete/{id}")
    public String deleteComment(@PathVariable("id") Long commentId) {
        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        commentService.deleteCommentById(commentId, user.getId());
        return "redirect:/comments";
    }
}


