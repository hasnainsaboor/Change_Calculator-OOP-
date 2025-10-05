🧾 Cashier System (Java OOP Project)
📘 Overview

This Java program simulates a cashier system that handles transactions between a Customer and a Cashier.
It demonstrates key Object-Oriented Programming (OOP) concepts such as inheritance, encapsulation, cloning, and exception handling.

🧩 Class Structure
1. Person

Represents a generic person with basic attributes.

Fields:

String name — Person’s name

int id — Unique ID number

Methods:

Getters and setters for name and id

toString() — Returns person’s details

clone() — Returns a shallow copy of the Person object

2. Cashier

Handles money transactions and calculates change using currency denominations.

Fields:

int moneyGiven — Amount of money the customer pays

int charged — Amount to be charged

int change — Total change to be given back

int[] denomination — Available denominations {5000, 1000, 500, 100, 50, 20, 10}

int[] count — Number of each denomination used

Constructors:

Default constructor

Parameterized constructor (moneyGiven, charged) — throws an exception if moneyGiven < charged

Key Methods:

getTotalChange() — Calculates moneyGiven - charged

changeCalculate() — Determines how many notes of each denomination are needed

toString() — Displays transaction details and denomination breakdown

3. Customer

Inherits from Person and has a Cashier object to handle payment.

Fields:

Cashier cashier — Handles the transaction for the customer

Constructor:

Customer(String name, int id, int moneyGiven, int charged)
Creates a new Cashier, performs the change calculation, and links it with the customer.

Methods:

getCashier() — Returns the associated cashier

toString() — Combines customer and cashier details

⚙️ Example Usage
public class Main {
    public static void main(String[] args) {
        try {
            Customer c1 = new Customer("Ali", 101, 10000, 2350);
            System.out.println(c1);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}


Output:

Person name is Ali id is101
Amount Given By Cashier: 10000
Amount Charged: 2350
Change Given: 7650
Change Breakdown:
1 x Rs 5000
2 x Rs 1000
1 x Rs 500
1 x Rs 100
1 x Rs 50

🧠 Concepts Demonstrated

Encapsulation — Data is hidden using private fields and accessed via methods

Inheritance — Customer inherits from Person

Composition — Customer has a Cashier

Cloning — Implemented in Person class

Exception Handling — Ensures moneyGiven >= charged
