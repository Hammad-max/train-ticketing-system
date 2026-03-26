import java.util.*;
import java.io.*;

class Ticket {
    int id;
    String passengerName;
    String trainName;

    Ticket(int id, String passengerName, String trainName) {
        this.id = id;
        this.passengerName = passengerName;
        this.trainName = trainName;
    }

    @Override
    public String toString() {
        return id + "," + passengerName + "," + trainName;
    }
}

public class TrainTicketSystem {
    static ArrayList<Ticket> tickets = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE = "tickets.txt";

    public static void main(String[] args) throws IOException {
        loadTickets();

        while (true) {
            System.out.println("\n--- Train Ticketing System ---");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Tickets");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: bookTicket(); break;
                case 2: viewTickets(); break;
                case 3: cancelTicket(); break;
                case 4: saveTickets(); System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void loadTickets() throws IOException {
        File file = new File(FILE);
        if (!file.exists()) file.createNewFile();

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            Ticket t = new Ticket(Integer.parseInt(parts[0]), parts[1], parts[2]);
            tickets.add(t);
        }
        br.close();
    }

    static void saveTickets() throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(FILE));
        for (Ticket t : tickets) {
            bw.write(t.toString());
            bw.newLine();
        }
        bw.close();
    }

    static void bookTicket() throws IOException {
        System.out.print("Enter Ticket ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Train Name: ");
        String train = sc.nextLine();

        tickets.add(new Ticket(id, name, train));
        saveTickets();
        System.out.println("Ticket booked successfully!");
    }

    static void viewTickets() {
        System.out.println("\n--- Booked Tickets ---");
        for (Ticket t : tickets) {
            System.out.println("ID: " + t.id + ", Passenger: " + t.passengerName + ", Train: " + t.trainName);
        }
    }

    static void cancelTicket() throws IOException {
        System.out.print("Enter Ticket ID to cancel: ");
        int id = sc.nextInt();
        tickets.removeIf(t -> t.id == id);
        saveTickets();
        System.out.println("Ticket canceled!");
    }
}
