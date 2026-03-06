import db.DBConnection;
import model.Expense;


import java.util.ArrayList;
import java.util.HashMap;

public class Main{
    public static void main(String[] args) {



        int numberOfFriends = 3;

        ArrayList<Expense> expenses = new ArrayList<>();

        expenses.add(new Expense("pawan","rice",325));
        expenses.add(new Expense("rohit","aata",125));
        expenses.add(new Expense("ankit","sugar",305));

        double total = 0;

        for(Expense e : expenses){
            total += e.getAmount();
        }
        System.out.println("total Expense = "+total);

        double perPersonShare = total/numberOfFriends;
        System.out.println("per person share = "+perPersonShare);

        HashMap<String, Double> spendMap = new HashMap<>();
        for (Expense e : expenses) {
            String name = e.getPaidBy();
            spendMap.put(name, spendMap.getOrDefault(name, 0.0) + e.getAmount());
        }


        HashMap<String, Double> receivers = new HashMap<>();
        HashMap<String, Double> payers = new HashMap<>();
        for (String name : spendMap.keySet()) {

            double diff = spendMap.get(name) - perPersonShare;

            if (diff > 0) {
                receivers.put(name, diff);
                System.out.println(name + " will receive " + String.format("%.2f", diff));
            }
            else if (diff < 0) {
                payers.put(name, Math.abs(diff));
                System.out.println(name + " will pay " + String.format("%.2f", Math.abs(diff)));
            }
            else {
                System.out.println(name + " is settled");
            }
        }

        System.out.println("\nSettlement Summary:");

        for (String payer : payers.keySet()) {

            double payAmount = payers.get(payer);

            for (String receiver : new ArrayList<>(receivers.keySet())) {

                if (payAmount <= 0) break;

                double receiveAmount = receivers.get(receiver);

                double transfer = Math.min(payAmount, receiveAmount);

                System.out.println(
                        payer + " pays " + String.format("%.2f", transfer) +
                                " to " + receiver
                );

                payAmount -= transfer;
                receivers.put(receiver, receiveAmount - transfer);
            }
        }


    }
}