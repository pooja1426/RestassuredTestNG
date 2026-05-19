package POJO.Request;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@JsonPropertyOrder({ "name", "job" })
@Getter
@Setter
@ToString
@Builder
public class Post_Req_POJO_LOMBOK {

	private String name;
	private String job;

}
