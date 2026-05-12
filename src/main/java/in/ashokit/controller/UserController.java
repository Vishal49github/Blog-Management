package in.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokit.bindings.LoginForm;
import in.ashokit.bindings.RegistrationForm;
import in.ashokit.entity.User;
import in.ashokit.service.UserService;
import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private HttpSession session;
	
	
	@GetMapping("/register")
	public String registerPage(Model model) {
		
		model.addAttribute("regForm", new RegistrationForm());
		
		return "register";
	}
	
	@PostMapping("/register")
	public String registerUser(@ModelAttribute("regForm") RegistrationForm regForm,Model model) {
		
		String msg=userService.register(regForm);
		
		model.addAttribute("msg", msg);
		
		System.out.println("msg......"+msg);
		
		return "register";
	}
	
	@GetMapping("/login")
	public String Login(Model model) {
		
		model.addAttribute("loginForm", new LoginForm());
		
		return "login";
	}
	
    @PostMapping("/login")
    public String login(@ModelAttribute("loginForm") LoginForm loginForm, Model model) {

        // ✅ userRepo कडून user मिळवा
        User user = userService.getUserByEmailAndPassword(loginForm.getEmail(), loginForm.getPassword());

        if (user != null) {
            // 🟢 Login success → session मध्ये user आणि email सेट करा
            session.setAttribute("email", user.getEmail());
            session.setAttribute("user", user);

            return "redirect:/dashboard";
        } else {
            // 🔴 Login fail → error message पाठवा
            model.addAttribute("msg", "Invalid Email or Password");
            return "login";
        }
    }
    
    @GetMapping("/logout")
    public String logout() {
        session.invalidate(); // Invalidate entire session
        return "redirect:/login?logout"; // Redirect to login with optional logout param
    }

}
