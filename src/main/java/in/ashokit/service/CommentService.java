package in.ashokit.service;

import java.util.List;

import in.ashokit.bindings.CommentForm;
import in.ashokit.entity.Comment;

public interface CommentService {

	String saveComment(CommentForm form);
    List<Comment> getCommentsByBlogId(Long blogId);
    public List<Comment> getCommentsForUserBlogs(Long userId);
    void deleteCommentById(Long commentId, Long userId);
}
