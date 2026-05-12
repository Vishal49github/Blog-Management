package in.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.ashokit.bindings.DashBoardResponse;
import in.ashokit.service.BlogService;
import jakarta.servlet.http.HttpSession;

@Controller
public class IndexController {

	@Autowired
	private BlogService blogService;

	@Autowired
	private HttpSession session;

//	@GetMapping("/")
//	public String showAllBlogs(Model model) {
//		DashBoardResponse response= blogService.getAllBlogs();
//		model.addAttribute("blogList", response);
//		return "index";
//	}
	
	@GetMapping("/")
	public String showAllBlogs(Model model) {
	    DashBoardResponse response = blogService.getAllBlogs();
	    model.addAttribute("blogList", response.getBlogs()); // ✅ pass only the list
	    return "index";
	}

	
	@GetMapping("/search")
	public String searchBlogs(@RequestParam String keyword, Model model) {
	    if (keyword == null || keyword.trim().isEmpty()) {
	        return "redirect:/"; // Or show all blogs again
	    }

	    model.addAttribute("blogList", blogService.search(keyword));
	    return "index";
	}


}
