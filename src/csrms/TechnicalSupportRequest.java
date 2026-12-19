package csrms;

public class TechnicalSupportRequest extends ServiceRequest { // NON APPROVABLE
	public RequestType requestType = RequestType.TechnicalSupportRequest;

	public TechnicalSupportRequest(String requestId, String requestNote) {
		super(requestId, RequestStatus.APPROVED);
		this.requestNote = requestNote;
	}

	public RequestType getRequestType() {
		return requestType;
	}

	public void addIdPrefix() {
		requestId = "T";
	}
}
