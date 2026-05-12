package in.ashokit.bindings;

public class BlogPost {

	private Long id;
	private String title;
	private String shortDescription;
	private String createdOn; // String मध्ये पाठवतो कारण Thymeleaf ला सोपं आहे

	public BlogPost() {

	}

	public BlogPost(Long id, String title, String shortDescription, String createdOn) {
		super();
		this.id = id;
		this.title = title;
		this.shortDescription = shortDescription;
		this.createdOn = createdOn;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getShortDescription() {
		return shortDescription;
	}

	public void setShortDescription(String shortDescription) {
		this.shortDescription = shortDescription;
	}

	public String getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(String createdOn) {
		this.createdOn = createdOn;
	}

	// Getters आणि Setters

}
