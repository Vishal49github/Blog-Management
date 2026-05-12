package in.ashokit.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.bindings.BlogPost;
import in.ashokit.bindings.DashBoardResponse;
import in.ashokit.entity.Blog;
import in.ashokit.entity.User;
import in.ashokit.repository.BlogRepo;
import in.ashokit.repository.UserRepo;

@Service
public class BlogServiceImpl implements BlogService {

    @Autowired
    private BlogRepo blogRepo;

    @Autowired
    private UserRepo userRepo; // 👉 user database मधून शोधणे
    
    
//	@Override
//	public DashBoardResponse getDashBoardData(String email) {
//
//	    // ➡️ Email वरून User मिळवा
//	    User user = userRepo.findByEmail(email);
//	    if (user == null) {
//	        throw new RuntimeException("User not found with email: " + email);
//	    }
//
//	    // ➡️ Blogs userId वरून मिळवा
//	    List<Blog> blogs = blogRepo.findByUser(user);
//
//	    // ➡️ BlogPost DTO List तयार करा
//	    List<BlogPost> blogPosts = new ArrayList<>();
//
//	    for (Blog blog : blogs) {
//	        BlogPost dto = new BlogPost();
//
//	        // ✅ Auto-copy for same fields
//	        BeanUtils.copyProperties(blog, dto);
//	        
//	        blogPosts.add(dto);
//	    }
//
//	    // ➡️ Dashboard Response तयार करा
//	    DashBoardResponse response = new DashBoardResponse();
//	    response.setUserName(user.getName());
//	    response.setBlogs(blogPosts);
//
//	    return response;
//	}
//    
    @Override
    public DashBoardResponse getDashBoardData(String email) {
        User user = userRepo.findByEmail(email);
        if (user == null) {
            throw new RuntimeException("User not found with email: " + email);
        }

        List<Blog> blogs = blogRepo.findByUserAndDeletedFalse(user); // ✅ Use only active blogs

        List<BlogPost> blogPosts = new ArrayList<>();
        for (Blog blog : blogs) {
            BlogPost dto = new BlogPost();
            BeanUtils.copyProperties(blog, dto);
            blogPosts.add(dto);
        }

        DashBoardResponse response = new DashBoardResponse();
        response.setUserName(user.getName());
        response.setBlogs(blogPosts);

        return response;
    }

	
	public String savePost(BlogPost post,Long userId) {
		
		Blog blog;
		
		if(post.getId()!=null) {
			blog=blogRepo.findById(post.getId())
					.orElseThrow(()-> new RuntimeException());
		}else {
			blog=new Blog();	
			User user=userRepo.findById(userId).orElseThrow();
			blog.setUser(user);
		}
		  // Step 3: Map fields
	    blog.setTitle(post.getTitle());
	    blog.setShortDescription(post.getShortDescription());
	    blog.setCreatedOn(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));

	    // Step 4: Save
	    blogRepo.save(blog);
		return post.getId()==null ? "Post Created Successfully" : "Post Updated Successfully";
	}

	@Override
	public BlogPost getPostById(Long id) {
		Blog blog = blogRepo.findById(id)
							  .orElseThrow(() -> new RuntimeException("Post not found"));

		BlogPost post = new BlogPost();
		
		post.setId(blog.getId());
		post.setTitle(blog.getTitle());
		post.setShortDescription(blog.getShortDescription());
		post.setCreatedOn(blog.getCreatedOn());			
		
		return post;
	}


	@Override
	public String deletePost(Long id) {
//		blogRepo.deleteById(id);
		Blog blog = blogRepo.findById(id)
		        .orElseThrow(() -> new RuntimeException("Post not found"));
		blog.setDeleted(true);
		blogRepo.save(blog);
	    return "Blog deleted successfully!";
	}


//	@Override
//	public DashBoardResponse getAllBlogs() {
//		List<Blog> allBlogs= blogRepo.findAll();
//		List<BlogPost> blogPosts = new ArrayList<>();
//
//		for(Blog blog:allBlogs) {
//			BlogPost dto=new BlogPost();
//			BeanUtils.copyProperties(blog, dto);
//			blogPosts.add(dto);
//		}
//		
//		DashBoardResponse response=new DashBoardResponse();
//		response.setUserName("Guest User");
//		response.setBlogs(blogPosts);
//		return response;
//	}
	
	@Override
	public DashBoardResponse getAllBlogs() {
	    List<Blog> allBlogs = blogRepo.findByDeletedFalse(); // ✅ Only active blogs

	    List<BlogPost> blogPosts = new ArrayList<>();
	    for (Blog blog : allBlogs) {
	        BlogPost dto = new BlogPost();
	        BeanUtils.copyProperties(blog, dto);
	        blogPosts.add(dto);
	    }

	    DashBoardResponse response = new DashBoardResponse();
	    response.setUserName("Guest User");
	    response.setBlogs(blogPosts);
	    return response;
	}

    public List<Blog> search(String keyword) {
        return blogRepo.findByTitleContainingIgnoreCaseOrShortDescriptionContainingIgnoreCase(keyword, keyword);
    }

}
