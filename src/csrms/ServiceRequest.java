package csrms;

public abstract class ServiceRequest {

	// data fields
	protected String requestId;
	protected RequestStatus requestStatus;
	public static int instanceCounter = 0;
	public String requestNote;

	// parameterized constructor
	public ServiceRequest(String requestId, RequestStatus requestStatus) {
		addIdPrefix();
		this.requestId = this.requestId + requestId;
		this.requestStatus = requestStatus;
		instanceCounter++;
	}

//abstract methods
	public abstract void addIdPrefix(); // adds a char in ID to identify request type from ID

	public abstract RequestType getRequestType();

//access methods
	public String getRequestId() {
		return requestId;
	}

	public RequestStatus getRequestStatus() {
		return requestStatus;
	}

	public String getRequestNote() {
		return requestNote;
	}

//mutator methods
	public void setRequestStatus(RequestStatus requestStatus) {
		this.requestStatus = requestStatus;
	}
}
