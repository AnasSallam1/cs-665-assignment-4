/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 03/30/2026
 * File Name: Customer.java
 * Description: Data model representing a customer.
 */

package edu.bu.met.cs665.models;

public class Customer {
    private final int id;
    private final String name;

    /**
     * Create a Customer object using id and name.
     *
     * @param id, id of the customer
     * @param name, name of the customer
     */
    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Returns the id of the customer
     */
    public int getId() { return id; }
    /**
     * Returns the name of the customer
     */
    public String getName() { return name; }

    @Override
    public String toString() {
        return "Customer [ID=" + id + ", Name=" + name + "]";
    }
}