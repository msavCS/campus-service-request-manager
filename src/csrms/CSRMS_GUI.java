package csrms;

import javax.swing.*;
import java.awt.Color;
import java.awt.GridLayout;

public class CSRMS_GUI extends RequestManager {
	public static void main(String[] args) {
		RequestManager rm = new RequestManager();
		ServiceRequest serviceRequests[] = new ServiceRequest[MAX_ENTRIES];
		UIManager.put("Label.font", new java.awt.Font("Serif", java.awt.Font.PLAIN, 20));
		JPanel displayPanel = new JPanel();
		displayPanel.setLayout(new BoxLayout(displayPanel, BoxLayout.Y_AXIS));
		displayPanel.setBackground(Color.white);

		JScrollPane displayScroll = new JScrollPane(displayPanel);
		displayScroll.setBounds(170, 0, 350, 230);

		JComboBox<RequestType> RequestTypeDropdown = new JComboBox<>(RequestType.values());

		JComboBox<RequestStatus> RequestStatusDropdown = new JComboBox<>(RequestStatus.values());

		JComboBox<String> ViewAllDropDown = new JComboBox<>();
		ViewAllDropDown.addItem("All");
		ViewAllDropDown.addItem("Pending Approval");
		ViewAllDropDown.addItem("Cancelled");

		JButton addRequestButton = new JButton("Add Request");// Add Request Button
		addRequestButton.setIcon(new ImageIcon(CSRMS_GUI.class.getResource("/icons/add.png")));
		addRequestButton.setBackground(Color.white);
		addRequestButton.setForeground(Color.black);
		addRequestButton.setFont(new java.awt.Font("Trebuchet MS", java.awt.Font.PLAIN, 14));
		addRequestButton.addActionListener(event -> {
			resetPanel(displayPanel);
			System.out.println("Add Request clicked");
			RequestTypeDropdown.setVisible(true);

			if (JOptionPane.showConfirmDialog(displayPanel, RequestTypeDropdown, "Choose request type",
					JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION)
				return;
			RequestType requestType = (RequestType) RequestTypeDropdown.getSelectedItem();

			if (requestType == RequestType.RoomBookingRequest) {
				String requestNote = JOptionPane.showInputDialog(displayPanel, "Enter date and time: ");
				if (requestNote == null || requestNote.trim().isEmpty()) {
					return;
				}
				rm.addRequest(rm.generateRequestId(), requestType, requestNote, serviceRequests);
			} else if (requestType == RequestType.EquipmentLoanRequest) {
				String requestNote = JOptionPane.showInputDialog(displayPanel, "Enter loan details: ");
				if (requestNote == null || requestNote.trim().isEmpty()) {
					return;
				}
				rm.addRequest(rm.generateRequestId(), requestType, requestNote, serviceRequests);
			} else if (requestType == RequestType.TechnicalSupportRequest) {
				String requestNote = JOptionPane.showInputDialog(displayPanel, "Describe the issue: ");
				if (requestNote == null || requestNote.trim().isEmpty()) {
					return;
				}
				rm.addRequest(rm.generateRequestId(), requestType, requestNote, serviceRequests);
			}

			String newRequestId = serviceRequests[ServiceRequest.instanceCounter - 1].getRequestId();
			JLabel addRequestDisplayIdLabel = new JLabel("Request Added ID: " + newRequestId);
			displayPanel.add(addRequestDisplayIdLabel);
			displayPanel.revalidate();
			displayPanel.repaint();
		});

		JButton findRequestByIdButton = new JButton("Search ID");
		findRequestByIdButton.setIcon(new ImageIcon(CSRMS_GUI.class.getResource("/icons/search.png")));
		findRequestByIdButton.setBackground(Color.white);
		findRequestByIdButton.setForeground(Color.black);
		findRequestByIdButton.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
		findRequestByIdButton.addActionListener(event -> {
			if (ServiceRequest.instanceCounter == 0) {
				java.awt.Toolkit.getDefaultToolkit().beep();
				JOptionPane.showMessageDialog(displayPanel, "No requests added ");
				return;
			}
			resetPanel(displayPanel);
			String requestId = JOptionPane.showInputDialog(displayPanel, "Enter request ID:");
			if (requestId == null || requestId.trim().isEmpty()) {
				return;
			}
			ServiceRequest found = rm.findRequest(requestId.trim(), serviceRequests);
			resetPanel(displayPanel);
			if (found == null) {
				java.awt.Toolkit.getDefaultToolkit().beep();
				displayPanel.add(new JLabel("Request not found"));
			} else {
				displayPanel.add(new JLabel("Found Request:"));
				displayPanel.add(new JLabel("ID: " + found.getRequestId()));
				displayPanel.add(new JLabel("Type: " + found.getRequestType()));
				displayPanel.add(new JLabel("Status: " + found.getRequestStatus()));
				displayPanel.add(new JLabel("Note: " + found.getRequestNote()));
			}
			displayPanel.revalidate();
			displayPanel.repaint();
		});
		JButton findRequestByTypeButton = new JButton("Search Type");
		findRequestByTypeButton.setIcon(new ImageIcon(CSRMS_GUI.class.getResource("/icons/search.png")));
		findRequestByTypeButton.setBackground(Color.white);
		findRequestByTypeButton.setForeground(Color.black);
		findRequestByTypeButton.setFont(new java.awt.Font("Trebuchet MS", java.awt.Font.PLAIN, 14));
		findRequestByTypeButton.addActionListener(event -> {
			if (ServiceRequest.instanceCounter == 0) {
				java.awt.Toolkit.getDefaultToolkit().beep();
				JOptionPane.showMessageDialog(displayPanel, "No requests added ");
				return;
			}
			resetPanel(displayPanel);
			if (JOptionPane.showConfirmDialog(displayPanel, RequestTypeDropdown, "Choose request type",
					JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION)
				return;
			RequestType requestType = (RequestType) RequestTypeDropdown.getSelectedItem();

			ServiceRequest[] found = rm.findRequest(requestType, serviceRequests);
			resetPanel(displayPanel);
			if (found == null) {
				java.awt.Toolkit.getDefaultToolkit().beep();
				displayPanel.add(new JLabel("Request(s) not found"));
			} else {
				displayPanel.add(new JLabel("Found Request(s):"));
				int i = 0;
				while (found[i] != null) {
					displayPanel.add(new JLabel("ID: " + found[i].getRequestId()));
					displayPanel.add(new JLabel("Type: " + found[i].getRequestType()));
					displayPanel.add(new JLabel("Status: " + found[i].getRequestStatus()));
					displayPanel.add(new JLabel("Note: " + found[i].getRequestNote()));
					displayPanel.add(new JLabel(" "));
					i++;
				}
			}
			displayPanel.revalidate();
			displayPanel.repaint();
		});

		JButton findRequestByStatusButton = new JButton("Search Status");
		findRequestByStatusButton.setIcon(new ImageIcon(CSRMS_GUI.class.getResource("/icons/search.png")));
		findRequestByStatusButton.setBackground(Color.white);
		findRequestByStatusButton.setForeground(Color.black);
		findRequestByStatusButton.setFont(new java.awt.Font("Trebuchet MS", java.awt.Font.PLAIN, 14));
		findRequestByStatusButton.addActionListener(event -> {
			if (ServiceRequest.instanceCounter == 0) {
				java.awt.Toolkit.getDefaultToolkit().beep();
				JOptionPane.showMessageDialog(displayPanel, "No requests added ");
				return;
			}
			resetPanel(displayPanel);
			if (JOptionPane.showConfirmDialog(displayPanel, RequestStatusDropdown, "Choose request type",
					JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION)
				return;
			RequestStatus requestStatus = (RequestStatus) RequestStatusDropdown.getSelectedItem();

			ServiceRequest[] found = rm.findRequest(requestStatus, serviceRequests);
			resetPanel(displayPanel);
			if (found == null) {
				java.awt.Toolkit.getDefaultToolkit().beep();
				displayPanel.add(new JLabel("Request(s) not found"));
				;
			} else {
				displayPanel.add(new JLabel("Found Request(s):"));
				int i = 0;
				while (found[i] != null) {
					displayPanel.add(new JLabel("Found Request:"));
					displayPanel.add(new JLabel("ID: " + found[i].getRequestId()));
					displayPanel.add(new JLabel("Type: " + found[i].getRequestType()));
					displayPanel.add(new JLabel("Status: " + found[i].getRequestStatus()));
					displayPanel.add(new JLabel("Note: " + found[i].getRequestNote()));
					displayPanel.add(new JLabel(" "));
					i++;
				}
			}
			displayPanel.revalidate();
			displayPanel.repaint();
		});

		JButton viewAllButton = new JButton("View All");
		viewAllButton.setIcon(new ImageIcon(CSRMS_GUI.class.getResource("/icons/view.png")));
		viewAllButton.setBackground(Color.white);
		viewAllButton.setForeground(Color.black);
		viewAllButton.setFont(new java.awt.Font("Trebuchet MS", java.awt.Font.PLAIN, 14));
		viewAllButton.addActionListener(event -> {
			if (ServiceRequest.instanceCounter == 0) {
				java.awt.Toolkit.getDefaultToolkit().beep();
				JOptionPane.showMessageDialog(displayPanel, "No requests added ");
				return;
			}
			resetPanel(displayPanel);
			if (JOptionPane.showConfirmDialog(displayPanel, ViewAllDropDown, "Filter:",
					JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION)
				return;
			String viewAllFilter = (String) ViewAllDropDown.getSelectedItem();
			ServiceRequest[] found = null;

			if (viewAllFilter == "Cancelled") {
				found = rm.getCancelled(serviceRequests);
			} else if (viewAllFilter == "All") {
				found = rm.getAll(serviceRequests);
			} else if (viewAllFilter == "Pending Approval") {
				found = rm.getPendingApproval(serviceRequests);
			}

			resetPanel(displayPanel);
			if (found == null) {
				java.awt.Toolkit.getDefaultToolkit().beep();
				displayPanel.add(new JLabel("Request(s) not found"));
			} else {
				displayPanel.add(new JLabel("Found Request(s):"));
				int i = 0;
				while (found[i] != null) {
					displayPanel.add(new JLabel("ID: " + found[i].getRequestId()));
					displayPanel.add(new JLabel("Type: " + found[i].getRequestType()));
					displayPanel.add(new JLabel("Status: " + found[i].getRequestStatus()));
					displayPanel.add(new JLabel("Note: " + found[i].getRequestNote()));
					displayPanel.add(new JLabel(" "));
					i++;
				}
			}
			displayPanel.revalidate();
			displayPanel.repaint();
		});

		JButton cancelRequestButton = new JButton("Cancel");
		cancelRequestButton.setBackground(Color.white);
		cancelRequestButton.setForeground(Color.black);
		cancelRequestButton.setIcon(new ImageIcon(CSRMS_GUI.class.getResource("/icons/cancel.png")));
		cancelRequestButton.setFont(new java.awt.Font("Trebuchet MS", java.awt.Font.PLAIN, 14));
		cancelRequestButton.addActionListener(event -> {
			if (ServiceRequest.instanceCounter == 0) {
				java.awt.Toolkit.getDefaultToolkit().beep();
				JOptionPane.showMessageDialog(displayPanel, "No requests added ");
				return;
			}
			resetPanel(displayPanel);
			String requestId = JOptionPane.showInputDialog(displayPanel, "Enter request ID:");
			if (requestId == null || requestId.trim().isEmpty()) {
				return;
			}
			ServiceRequest found = rm.findRequest(requestId.trim(), serviceRequests);
			resetPanel(displayPanel);
			if (found == null) {
				displayPanel.add(new JLabel("Request not found"));
				java.awt.Toolkit.getDefaultToolkit().beep();
			} else {
				found.setRequestStatus(RequestStatus.CANCELLED);
				displayPanel.add(new JLabel("Request ID: " + found.getRequestId()));
				displayPanel.add(new JLabel("Cancelled"));
			}
			displayPanel.revalidate();
			displayPanel.repaint();
		});

		JButton changeRequestStatusButton = new JButton("Set Status");
		changeRequestStatusButton.setBackground(Color.white);
		changeRequestStatusButton.setForeground(Color.black);
		changeRequestStatusButton.setIcon(new ImageIcon(CSRMS_GUI.class.getResource("/icons/status.png")));
		changeRequestStatusButton.setFont(new java.awt.Font("Trebuchet MS", java.awt.Font.PLAIN, 14));
		changeRequestStatusButton.addActionListener(event -> {
			if (ServiceRequest.instanceCounter == 0) {
				java.awt.Toolkit.getDefaultToolkit().beep();
				JOptionPane.showMessageDialog(displayPanel, "No requests added ");
				return;
			}
			String requestId = JOptionPane.showInputDialog(displayPanel, "Enter request ID:");

			if (requestId == null || requestId.trim().isEmpty()) {
				return;
			}

			if (JOptionPane.showConfirmDialog(displayPanel, RequestStatusDropdown, "Choose request type",
					JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION)
				return;
			RequestStatus requestStatus = (RequestStatus) RequestStatusDropdown.getSelectedItem();

			ServiceRequest found = rm.findRequest(requestId.trim(), serviceRequests);
			resetPanel(displayPanel);
			if (found == null) {
				java.awt.Toolkit.getDefaultToolkit().beep();
				displayPanel.add(new JLabel("Request not found"));
			} else {
				rm.changeRequestStatus(requestId.trim(), requestStatus, serviceRequests);
				displayPanel.add(new JLabel("Request ID:" + found.getRequestId()));
				displayPanel.add(new JLabel("Status changed to: " + found.getRequestStatus()));
			}
			displayPanel.revalidate();
			displayPanel.repaint();
		});

		JPanel buttonPanel = new JPanel(new GridLayout(9, 1, 0, 5));// Menu Button Container

		// admin mode:
		JButton adminModeButton = new JButton("Admin Mode");
		adminModeButton.setIcon(new ImageIcon(CSRMS_GUI.class.getResource("/icons/admin.png")));
		adminModeButton.setBackground(Color.white);
		adminModeButton.setForeground(Color.black);
		adminModeButton.setFont(new java.awt.Font("Trebuchet MS", java.awt.Font.PLAIN, 14));
		adminModeButton.addActionListener(event -> {
			resetPanel(displayPanel);
			final String password = "1234";
			String enteredPassword = JOptionPane.showInputDialog(displayPanel, "Enter password:");
			if (enteredPassword == null || enteredPassword.trim().isEmpty()) {
				return;
			}
			if (!password.equals(enteredPassword.trim())) {
				java.awt.Toolkit.getDefaultToolkit().beep();
				JOptionPane.showMessageDialog(displayPanel, "Incorrect Password");
				return;
			} else {
				buttonPanel.remove(adminModeButton);
				buttonPanel.add(viewAllButton);
				buttonPanel.add(changeRequestStatusButton);
				buttonPanel.revalidate();
				buttonPanel.repaint();
			}
		});

		// buttonPanel.setBackground(Color.green);
		buttonPanel.setBounds(0, 0, 150, 350);
		buttonPanel.add(addRequestButton);
		buttonPanel.add(findRequestByIdButton);
		buttonPanel.add(findRequestByTypeButton);
		buttonPanel.add(findRequestByStatusButton);
		buttonPanel.add(adminModeButton);

		JButton backButton = new JButton("Go back");// Reset button
		backButton.setBackground(Color.white);
		backButton.setIcon(new ImageIcon(CSRMS_GUI.class.getResource("/icons/back.png")));
		backButton.setIconTextGap(8);
		backButton.setForeground(Color.black);
		backButton.setFont(new java.awt.Font("Trebuchet MS", java.awt.Font.PLAIN, 14));
		buttonPanel.add(backButton);
		backButton.addActionListener(event -> {
			resetPanel(displayPanel);
		});

		ImageIcon logo = new ImageIcon(CSRMS_GUI.class.getResource("/icons/CSRMS_LOGO.png"));
		JLabel logoLabel = new JLabel(logo);
		logoLabel.setBounds(330, 235, 200, 70);

		JLabel devTag = new JLabel("Developed by Mike");
		devTag.setBounds(413, 295, 300, 25);
		devTag.setFont(new java.awt.Font("Lucida Sans Unicode", java.awt.Font.PLAIN, 12));
		devTag.setForeground(new Color(0, 0, 0, 128));

		JFrame frame = new JFrame("Campus Service Request Management");// Main Window
		ImageIcon icon = new ImageIcon(CSRMS_GUI.class.getResource("/icons/CSRMS_ICON.png"));
		frame.setIconImage(icon.getImage());
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		// frame.getContentPane().setBackground(Color.BLACK);
		frame.setLayout(null);
		frame.add(buttonPanel);
		frame.add(displayScroll);
		frame.add(logoLabel);
		frame.add(devTag);
		buttonPanel.add(cancelRequestButton);
		frame.setResizable(false);
		frame.setSize(560, 360);
		frame.setVisible(true);
		JLabel welcomeLogo = new JLabel(new ImageIcon(CSRMS_GUI.class.getResource("/icons/mascot.png")));
		JPanel welcomePanel = new JPanel(new java.awt.GridBagLayout());
		welcomePanel.add(welcomeLogo);
		displayPanel.add(welcomePanel);
		displayPanel.revalidate();
		displayPanel.repaint();
	}

	private static void resetPanel(JPanel panel) {
		panel.removeAll();
		panel.revalidate();
		panel.repaint();

	}
}
