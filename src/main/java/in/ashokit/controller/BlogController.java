package in.ashokit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import in.ashokit.bindings.BlogPost;
import in.ashokit.bindings.CommentForm;
import in.ashokit.bindings.DashBoardResponse;
import in.ashokit.entity.Comment;
import in.ashokit.entity.User;
import in.ashokit.service.BlogService;
import in.ashokit.service.CommentService;
import jakarta.servlet.http.HttpSession;

@Controller
public class BlogController {

	@Autowired
	private BlogService blogService;

	@Autowired
	private CommentService commentService;

	@Autowired
	private HttpSession session;

	// ✅ Dashboard logic
	@GetMapping("/dashboard")
	public String dashboard(Model model) {

		String email = (String) session.getAttribute("email");

		if (email == null) {
			return "redirect:/login";
		}

		DashBoardResponse response = blogService.getDashBoardData(email);
		model.addAttribute("dashboard", response);

		return "dashboard"; // dashboard.html
	}

	@GetMapping("/add")
	public String createPost(Model model) {
		model.addAttribute("post", new BlogPost());
		return "create-post";
	}

	@PostMapping("/add")
	public String savePost(@ModelAttribute("post") BlogPost post, RedirectAttributes redirectAttribute) {
		User user = (User) session.getAttribute("user");
		String message = blogService.savePost(post, user.getId());
		redirectAttribute.addFlashAttribute("msg", message);
		return "redirect:/dashboard";
	}

	@GetMapping("/edit/{id}")
	public String editPost(@PathVariable("id") long id, Model model) {
		BlogPost post = blogService.getPostById(id);
		model.addAttribute("post", post);
		return "create-post"; // same form वापरतो
	}

	// ✅ Delete Blog Post
	@GetMapping("/delete/{id}")
	public String deletePost(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {

		String message = blogService.deletePost(id);
		redirectAttributes.addFlashAttribute("msg", message);

		return "redirect:/dashboard";
	}

	@GetMapping("/posts")
	public String showAllBlogs(Model model) {
		DashBoardResponse response = blogService.getAllBlogs();
		model.addAttribute("dashboard", response);
		return "posts";
	}

	  @GetMapping("/blog/{id}")
	    public String viewBlog(@PathVariable("id") Long id, Model model) {

	        BlogPost blogPost = blogService.getPostById(id);
	        List<Comment> comments = commentService.getCommentsByBlogId(id);

	        CommentForm commentForm = new CommentForm();
	        commentForm.setBlogId(id); // Required to bind blogId in form submission

	        model.addAttribute("blog", blogPost);
	        model.addAttribute("comments", comments);
	        model.addAttribute("commentForm", commentForm);

	        return "view-blog"; // HTML file with blog, comments, and form
	    }

	    // ✅ Post comment handler
	    @PostMapping("/comment")
	    public String postComment(@ModelAttribute("commentForm") CommentForm form) {
	        commentService.saveComment(form);
	        return "redirect:/blog/" + form.getBlogId(); // reload blog with new comment
	    }

}
