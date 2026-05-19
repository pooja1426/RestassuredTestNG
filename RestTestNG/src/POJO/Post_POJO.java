package POJO;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"name","job"})
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Post_POJO {
	private String name;
	private String job;
	private String id;
	private String createdAt;
	@JsonProperty("_meta")
	private Post_Meta_POJO _meta;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getJob() {
		return job;
	}
	public void setJob(String job) {
		this.job = job;
	}
	public String getId() {
		return id;
	}
	public String getCreatedAt() {
		return createdAt;
	}
	public Post_Meta_POJO get_meta() {
		return _meta;
	}
	
}
