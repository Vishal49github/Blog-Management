package in.ashokit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokit.entity.Blog;
import in.ashokit.entity.User;

public interface BlogRepo extends JpaRepository<Blog, Long> {

//    // Custom finder method: User वरून blogs मिळवा
//    List<Blog> findByUser(User user);
    

    // ✅ Active (not deleted) blogs for a specific user (used in dashboard)
    List<Blog> findByUserAndDeletedFalse(User user);

    // ✅ Trashed (deleted = true) blogs for a user (used in trash section)
    List<Blog> findByUserAndDeletedTrue(User user);

    // ✅ All active blogs (used for public/home page display)
    List<Blog> findByDeletedFalse();

    // ✅ Optional: All trashed blogs (admin or future cleanup)
    List<Blog> findByDeletedTrue();
    
    
    List<Blog> findByTitleContainingIgnoreCaseOrShortDescriptionContainingIgnoreCase(String title, String description);
   
}
