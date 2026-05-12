package in.ashokit.service;

import in.ashokit.bindings.DashBoardResponse;
import in.ashokit.bindings.LoginForm;
import in.ashokit.bindings.RegistrationForm;
import in.ashokit.entity.User;

public interface UserService {

	public String register(RegistrationForm regForm);
	
	public String login(LoginForm loginForm);
	
	public DashBoardResponse getDashBoardData(String email);
	
	public User getUserByEmailAndPassword(String email, String password);
	
}
