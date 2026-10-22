package GaneshPakage;

import java.util.ArrayList;

public class Projects {
	private String project_id;
	private String name;
	private String status;
	private ArrayList<Members> members;
	private Metadata metadata;
	
	public String getProjId() {
		return project_id;
	}
	
	public String getName() {
		return name;
	}
	
	public String getStatus() {
		return status;
	}
	
	public ArrayList<Members> getMember(){
		return members;
	}
	
	public Metadata getMeta() {
		return metadata;
	}

}
