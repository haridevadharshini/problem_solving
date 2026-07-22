import java.util.*;

public class TransactionSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        Set<String> seen = new HashSet<>();

        int prevTime = -1;

        for(int i = 0; i < N; i++) {
            String sender = sc.next();
            String receiver = sc.next();
            int timestamp = sc.nextInt();
            int amount = sc.nextInt();

            String key = sender + "-" + receiver;

            if(seen.contains(key)) {
                System.out.println("Error: Duplicate Transaction");
                return;
            }

            seen.add(key);

            if(prevTime != -1 && (timestamp - prevTime > 60)) {
                System.out.println("Fraud Detected");
                return;
            }

            prevTime = timestamp;
        }

        System.out.println("All Transactions Valid");
    }
}
