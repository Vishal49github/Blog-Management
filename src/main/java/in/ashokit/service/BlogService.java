package in.ashokit.service;

import java.util.List;

import in.ashokit.bindings.BlogPost;
import in.ashokit.bindings.DashBoardResponse;
import in.ashokit.entity.Blog;

public interface BlogService {
	
	public DashBoardResponse getDashBoardData(String email);

	public String savePost(BlogPost post, Long userId);
	
	public BlogPost getPostById(Long id);
	
	public String deletePost(Long id);
	
	public DashBoardResponse getAllBlogs();
	
    public List<Blog> search(String keyword);
	
}
