package GaneshPakage;

public class AuditLog {
	private String event;
	private String timestamp;
	private String ip;
	private String location;
	private String device;
	private Changes changes;
	
	public String getEvent() {
		return event;
	}
	
	public String getTimestamp() {
		return timestamp;
	}
	
	public String getIp() {
		return ip;
	}
	
	public String getLocation() {
		return location;
	}
	
	public String getDevice() {
		return device;
	}
	
	public Changes getChanges() {
		return changes;
	}

}
