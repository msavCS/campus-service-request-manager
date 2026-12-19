package csrms;

public class RoomBookingRequest extends ServiceRequest {
	public RequestType requestType = RequestType.RoomBookingRequest;

	public RoomBookingRequest(String requestId, RequestStatus requestStatus, String requestNote) {
		super(requestId, requestStatus);
		this.requestNote = requestNote;
	}

	public RequestType getRequestType() {
		return requestType;
	}

	public void addIdPrefix() {
		requestId = "R";
	}
}
