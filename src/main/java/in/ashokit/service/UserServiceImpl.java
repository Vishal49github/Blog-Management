package in.ashokit.service;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.bindings.BlogPost;
import in.ashokit.bindings.DashBoardResponse;
import in.ashokit.bindings.LoginForm;
import in.ashokit.bindings.RegistrationForm;
import in.ashokit.entity.Blog;
import in.ashokit.entity.User;
import in.ashokit.repository.BlogRepo;
import in.ashokit.repository.UserRepo;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private BlogRepo blogRepo;

	@Override
	public String register(RegistrationForm regForm) {
		
		User existingUser=userRepo.findByEmail(regForm.getEmail());
		
        if (existingUser != null) {
            return "Email already registered!";
        }
		
		User user= new User();
		
		BeanUtils.copyProperties(regForm, user);
		
		user.setRole("USER");
		
		userRepo.save(user);
		
		return "Registration Successfull!";
	}

	@Override
	public String login(LoginForm loginForm) {
		
		User user=userRepo.findByEmail(loginForm.getEmail());
		
		if(user==null) {
			return "invalid email";
		}
		
		if(!user.getPassword().equals(loginForm.getPassword())) {
			return "invalid password";
		}
		
		return "Login Successfull";
	}

	@Override
	public DashBoardResponse getDashBoardData(String email) {

	    DashBoardResponse response = new DashBoardResponse();

	    // 1️⃣ Get the User
	    User user = userRepo.findByEmail(email);

	    if (user == null) {
	        return response;  // return empty response
	    }

	    // 2️⃣ Get blogs for user (only non-deleted)
	    List<Blog> userBlogs = blogRepo.findByUserAndDeletedFalse(user);

	    // 3️⃣ Convert Blog to BlogPost DTO
	    List<BlogPost> posts = new ArrayList<>();

	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

	    for (Blog blog : userBlogs) {
	        BlogPost post = new BlogPost();
	        post.setId(blog.getId());
	        post.setTitle(blog.getTitle());
	        post.setShortDescription(blog.getShortDescription());
	        post.setCreatedOn(blog.getCreatedOn()); // if it's already a String, this is fine
	        posts.add(post);
	    }

	    // 4️⃣ Set response
	    response.setBlogs(posts);
	    response.setUserName(user.getName());

	    return response;
	}


	@Override
	public User getUserByEmailAndPassword(String email, String password) {
		// ✅ userRepo कडून user मिळवा
		return userRepo.findByEmailAndPassword(email, password);
	}


}
