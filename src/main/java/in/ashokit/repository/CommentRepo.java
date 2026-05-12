package in.ashokit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import in.ashokit.entity.Comment;

@Repository
public interface CommentRepo extends JpaRepository<Comment, Long> {
	List<Comment> findByBlogId(Long blogId);
	
    @Query("SELECT c FROM Comment c WHERE c.blog.user.id = :userId ORDER BY c.createdAt DESC")
    List<Comment> findAllCommentsByUserBlogs(@Param("userId") Long userId);
}
