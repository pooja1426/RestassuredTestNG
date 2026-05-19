package POJO;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"name","job"})
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Put_POJO {
	private String name;
	private String job;
	private String updatedAt;
	@JsonProperty("_meta")
	private Put_Meta_POJO _meta;
	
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
	public String getUpdatedAt() {
		return updatedAt;
	}
	public Put_Meta_POJO get_meta() {
		return _meta;
	}
}
