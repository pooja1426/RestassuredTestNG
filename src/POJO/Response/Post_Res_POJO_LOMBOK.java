package POJO.Response;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;

@Getter  //for all the fields getters method will be generated if we import getter from lombok
public class Post_Res_POJO_LOMBOK {

	private String name;
	private String job;
	private String id;
	private String createdAt;
	@JsonProperty("_meta")
	private Post_Res_Meta_POJO_LOMBOK _meta;

}
