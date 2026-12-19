package csrms;

import java.util.Random;

public class RequestManager implements RequestManagement {
	public static int MAX_ENTRIES = 50;
	String generatedIds[] = new String[MAX_ENTRIES];

	public String generateRequestId() {
		Random random = new Random();
		String id;
		boolean conflict = false;
		do {
			conflict = false;
			id = String.valueOf(10000 + random.nextInt(90000));

			for (int i = 0; i < ServiceRequest.instanceCounter; i++) {
				if (id.equals(generatedIds[i])) {
					conflict = true;
				}
			}
		} while (conflict);
		generatedIds[ServiceRequest.instanceCounter] = id;
		return id;
	}

	public void addRequest(String requestId, RequestType requestType, String requestNote,
			ServiceRequest serviceRequests[]) {
		System.out.println("Request Added");
		if (requestType == RequestType.EquipmentLoanRequest) {
			serviceRequests[ServiceRequest.instanceCounter] = new EquipmentLoanRequest(requestId,
					RequestStatus.SUBMITTED, requestNote);
		} else if (requestType == RequestType.RoomBookingRequest) {
			serviceRequests[ServiceRequest.instanceCounter] = new RoomBookingRequest(requestId, RequestStatus.SUBMITTED,
					requestNote);
		} else
			serviceRequests[ServiceRequest.instanceCounter] = new TechnicalSupportRequest(requestId, requestNote);
	}

	public ServiceRequest findRequest(String requestId, ServiceRequest serviceRequests[]) {// search by ID
		for (int i = 0; i < ServiceRequest.instanceCounter; i++) {
			if (requestId.equals(serviceRequests[i].getRequestId())) {
				return serviceRequests[i];
			}
		}
		return null;
	}

	public ServiceRequest[] findRequest(RequestType requestType, ServiceRequest[] serviceRequests) {// search by type
		boolean none = true;
		ServiceRequest matchingRequests[] = new ServiceRequest[MAX_ENTRIES];
		int count = 0;
		for (int i = 0; i < ServiceRequest.instanceCounter; i++) {
			if (requestType == serviceRequests[i].getRequestType()) {
				matchingRequests[count] = serviceRequests[i];
				count++;
				none = false;
			}
		}
		if (none) {
			return null;
		}
		return java.util.Arrays.copyOf(matchingRequests, count);
	}

	public ServiceRequest[] findRequest(RequestStatus requestStatus, ServiceRequest[] serviceRequests) {// search by
																										// status
		boolean none = true;
		ServiceRequest matchingRequests[] = new ServiceRequest[MAX_ENTRIES];
		int count = 0;
		for (int i = 0; i < ServiceRequest.instanceCounter; i++) {
			if (requestStatus == serviceRequests[i].getRequestStatus()) {
				matchingRequests[count] = serviceRequests[i];
				count++;
				none = false;
			}
		}
		if (none) {
			return null;
		}
		return java.util.Arrays.copyOf(matchingRequests, count);
	}

	public boolean changeRequestStatus(String requestId, RequestStatus newRequestStatus,
			ServiceRequest[] serviceRequests) {
		boolean none = true;
		for (int i = 0; i < ServiceRequest.instanceCounter; i++) {
			if (requestId.equals(serviceRequests[i].getRequestId())) {
				serviceRequests[i].setRequestStatus(newRequestStatus);
				none = false;
			}
		}
		if (none) {
			return false;
		}
		return true;
	}

	public boolean cancelRequest(String requestId, ServiceRequest[] serviceRequests) {
		if (!changeRequestStatus(requestId, RequestStatus.CANCELLED, serviceRequests)) {
			return false;
		}
		return true;
	}

	public ServiceRequest[] getCancelled(ServiceRequest[] serviceRequests) {
		ServiceRequest matchingRequests[] = new ServiceRequest[MAX_ENTRIES];
		int count = 0;
		boolean none = true;
		for (int i = 0; i < ServiceRequest.instanceCounter; i++) {
			if (RequestStatus.CANCELLED == serviceRequests[i].getRequestStatus()) {
				matchingRequests[count] = serviceRequests[i];
				count++;
				none = false;
			}
		}
		if (none) {
			return null;
		}
		return java.util.Arrays.copyOf(matchingRequests, count);
	}

	public ServiceRequest[] getAll(ServiceRequest[] serviceRequests) {
		ServiceRequest matchingRequests[] = new ServiceRequest[MAX_ENTRIES];
		int count = 0;
		for (int i = 0; i < ServiceRequest.instanceCounter; i++) {
			matchingRequests[count] = serviceRequests[i];
			count++;
		}
		return java.util.Arrays.copyOf(matchingRequests, count);
	}

	public ServiceRequest[] getPendingApproval(ServiceRequest[] serviceRequests) {
		ServiceRequest matchingRequests[] = new ServiceRequest[MAX_ENTRIES];
		int count = 0;
		boolean none = true;
		for (int i = 0; i < ServiceRequest.instanceCounter; i++) {
			if (RequestStatus.SUBMITTED == serviceRequests[i].getRequestStatus()) {
				matchingRequests[count] = serviceRequests[i];
				count++;
				none = false;
			}
		}
		if (none) {
			return null;
		}
		return java.util.Arrays.copyOf(matchingRequests, count);
	}
}
