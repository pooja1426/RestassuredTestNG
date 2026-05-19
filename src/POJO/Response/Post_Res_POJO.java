package POJO.Response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Post_Res_POJO {
	
	private String name;
	private String job;
	private String id;
	private String createdAt;
	@JsonProperty("_meta")
	private Post_Res_Meta_POJO _meta;

	public String getName() {
		return name;
	}

	public String getJob() {
		return job;
	}

	public String getId() {
		return id;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public Post_Res_Meta_POJO get_meta() {
		return _meta;
	}


}
