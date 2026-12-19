package csrms;

public interface RequestManagement {
	public String generateRequestId();

	public void addRequest(String requestId, RequestType requestType, String requestNote,
			ServiceRequest serviceRequests[]);

	public ServiceRequest findRequest(String requestId, ServiceRequest serviceRequest[]); // search by ID

	public ServiceRequest[] findRequest(RequestType requestType, ServiceRequest serviceRequest[]); // search by type

	public ServiceRequest[] findRequest(RequestStatus requestStatus, ServiceRequest serviceRequest[]); // search by status

	public boolean changeRequestStatus(String requestId, RequestStatus newRequestStatus,
			ServiceRequest[] serviceRequests);

	public boolean cancelRequest(String requestId, ServiceRequest[] serviceRequests);

	public ServiceRequest[] getCancelled(ServiceRequest[] serviceRequests);

	public ServiceRequest[] getAll(ServiceRequest[] serviceRequests);

	public ServiceRequest[] getPendingApproval(ServiceRequest[] serviceRequests);

}
