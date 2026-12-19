package csrms;

public class EquipmentLoanRequest extends ServiceRequest {
	public RequestType requestType = RequestType.EquipmentLoanRequest;

	public EquipmentLoanRequest(String requestId, RequestStatus requestStatus, String requestNote) {
		super(requestId, requestStatus);
		this.requestNote = requestNote;
	}

	public RequestType getRequestType() {
		return requestType;
	}

	public void addIdPrefix() {
		requestId = "E";
	}
}
