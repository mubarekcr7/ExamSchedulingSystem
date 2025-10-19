package Student_pkg;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class ReschedulingRequest {
    private static final String FILE_NAME = "src/main/java/Source_file/reschedule_requests.txt";
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static List<Request> requests = new ArrayList<>();
    private static int nextRequestId = 1;

    static {
        loadRequestsFromFile(); // Load on startup
    }

    public static class Request {
        public final int requestId;
        public final String studentName;
        public final String studentId;
        public final String examName;
        public final LocalDate originalDate;
        public final LocalDate requestedDate;
        public final String status;
        public final String adminDecision;

        public Request(int requestId, String studentName, String studentId, String examName,
                       LocalDate originalDate, LocalDate requestedDate,
                       String status, String adminDecision) {
            this.requestId = requestId;
            this.studentName = studentName;
            this.studentId = studentId;
            this.examName = examName;
            this.originalDate = originalDate;
            this.requestedDate = requestedDate;
            this.status = status;
            this.adminDecision = adminDecision;
        }

        public String toFileString() {
            return requestId + "," + studentName + "," + studentId + "," + examName + "," +
                   originalDate + "," + requestedDate + "," + status + "," + adminDecision;
        }

        public void display() {
            System.out.println("\n--- Request Details ---");
            System.out.println("ID: " + requestId);
            System.out.println("Student: " + studentName + " (" + studentId + ")");
            System.out.println("Exam: " + examName);
            System.out.println("Original Date: " + originalDate);
            System.out.println("Requested Date: " + requestedDate);
            System.out.println("Status: " + status);
            System.out.println("Decision: " + adminDecision);
        }
    }

    public static void submitRequest(String studentName, String studentId, String examName,
                                     String originalDateStr, String requestedDateStr) {
        try {
            LocalDate originalDate = LocalDate.parse(originalDateStr, dateFormatter);
            LocalDate requestedDate = LocalDate.parse(requestedDateStr, dateFormatter);

            if (requestedDate.isBefore(originalDate)) {
                System.out.println("❌ Requested date cannot be before the original date.");
                return;
            }

            Request request = new Request(
                nextRequestId++, studentName, studentId, examName,
                originalDate, requestedDate, "PENDING", "NOT REVIEWED"
            );
            requests.add(request);
            saveRequestToFile(request);
            System.out.println("✅ Request submitted successfully! ID: " + request.requestId);
        } catch (DateTimeParseException e) {
            System.out.println("❌ Invalid date format! Please use yyyy-MM-dd (e.g., 2024-05-20)");
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    public static void processRequests(Scanner input) {
        List<Request> pending = getPendingRequests();
        if (pending.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        for (int i = 0; i < pending.size(); i++) {
            System.out.println((i + 1) + ".");
            pending.get(i).display();
        }

        System.out.print("\nEnter request number to process (0 to cancel): ");
        int choice = input.nextInt();
        input.nextLine(); // consume newline

        if (choice <= 0 || choice > pending.size()) return;

        Request selected = pending.get(choice - 1);

        System.out.println("1. Approve");
        System.out.println("2. Reject");
        System.out.print("Enter your decision: ");
        int decision = input.nextInt();
        input.nextLine(); // consume newline

        System.out.print("Enter comment/reason: ");
        String comment = input.nextLine();

        if (decision == 1) {
            updateRequestStatus(selected.requestId, "APPROVED", comment);
        } else if (decision == 2) {
            updateRequestStatus(selected.requestId, "REJECTED", comment);
        } else {
            System.out.println("Invalid choice.");
        }
    }

    public static List<Request> getPendingRequests() {
        List<Request> pending = new ArrayList<>();
        for (Request r : requests) {
            if ("PENDING".equalsIgnoreCase(r.status)) {
                pending.add(r);
            }
        }
        return pending;
    }

    public static void updateRequestStatus(int requestId, String newStatus, String adminDecision) {
        boolean found = false;
        for (int i = 0; i < requests.size(); i++) {
            Request r = requests.get(i);
            if (r.requestId == requestId) {
                Request updated = new Request(
                    r.requestId, r.studentName, r.studentId, r.examName,
                    r.originalDate, r.requestedDate, newStatus, adminDecision
                );
                requests.set(i, updated);
                found = true;
                break;
            }
        }

        if (found) {
            saveAllRequestsToFile();
            System.out.println("✅ Request updated successfully.");
        } else {
            System.out.println("❌ Request ID not found.");
        }
    }

    private static void saveRequestToFile(Request request) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME, true))) {
            writer.println(request.toFileString());
        } catch (IOException e) {
            System.out.println("❌ Error writing to file: " + e.getMessage());
        }
    }

    private static void saveAllRequestsToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Request r : requests) {
                writer.println(r.toFileString());
            }
        } catch (IOException e) {
            System.out.println("❌ Error saving requests: " + e.getMessage());
        }
    }

    private static void loadRequestsFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",", -1);
                if (parts.length >= 8) {
                    try {
                        int id = Integer.parseInt(parts[0]);
                        String studentName = parts[1];
                        String studentId = parts[2];
                        String examName = parts[3];
                        LocalDate originalDate = LocalDate.parse(parts[4], dateFormatter);
                        LocalDate requestedDate = LocalDate.parse(parts[5], dateFormatter);
                        String status = parts[6];
                        String decision = parts[7];

                        requests.add(new Request(id, studentName, studentId, examName,
                                originalDate, requestedDate, status, decision));

                        nextRequestId = Math.max(nextRequestId, id + 1);
                    } catch (DateTimeParseException | NumberFormatException e) {
                        System.out.println("⚠️ Skipping invalid entry in file: " + Arrays.toString(parts));
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Error reading from file: " + e.getMessage());
        }
    }
}
