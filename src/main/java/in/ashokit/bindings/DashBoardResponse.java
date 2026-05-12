package in.ashokit.bindings;

import java.util.List;

public class DashBoardResponse {

    private String userName;
    private List<BlogPost> blogs;
       
	public DashBoardResponse() {
		
	}

	public DashBoardResponse(String userName, List<BlogPost> blogs) {
		super();
		this.userName = userName;
		this.blogs = blogs;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public List<BlogPost> getBlogs() {
		return blogs;
	}

	public void setBlogs(List<BlogPost> blogs) {
		this.blogs = blogs;
	}

    
}
