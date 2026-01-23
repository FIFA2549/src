package Class_s;

import java.util.Scanner;

class Dept {
    //filed
    int ministryBudget;
    int eduFee;
    int serviceFee;
    int donation;
    int salary;
    int elec;
    int edCost;
    int totalIncome;
    int totalexpense;
    //constructor
    public Dept(int  CountPeople,int CountStudent){
        totalIncome = computeIncome(CountPeople, CountStudent);
        totalexpense = computeExpense(CountPeople, CountStudent);
    }
    int computeIncome(int CountPeople, int CountStudent){
        ministryBudget = (CountPeople*500000)+(CountStudent*3000);
        eduFee = (CountStudent*5000);
        serviceFee = 300000;
        donation = 100000;
        return ministryBudget + eduFee + serviceFee + donation;
    }
    int computeExpense(int CountPeople, int CountStudent){
        salary = CountPeople * 600000;
        elec = (CountStudent+CountPeople) * 2000;
        edCost = (CountStudent) *4000;
        return salary + elec + edCost;
    }

    void printReport(){
        System.out.println("total income = "+totalIncome);
        System.out.println("total expense = "+ totalexpense);
        System.out.println("income - expense = " + (totalIncome-totalexpense));
        System.out.println("ministry budget = " + ministryBudget);
        System.out.println("education fee = " + eduFee);
        System.out.println("service fee = " + serviceFee);
        System.out.println("donation = "+ donation);
        System.out.println("salary = "+salary);
        System.out.println("electricity = "+elec);
        System.out.println("educational cost = "+edCost);
    }
}
public class Department1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int CountPeople = sc.nextInt();
        int CountStudent = sc.nextInt();
        Dept de = new Dept(CountPeople, CountStudent);
        de.printReport();
    }
}
