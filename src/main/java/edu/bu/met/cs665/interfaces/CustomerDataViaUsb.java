/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 03/30/2026
 * File Name: CustomerDataViaUsb.java
 * Description: The legacy system interface for accessing customer data via USB.
 */

package edu.bu.met.cs665.interfaces;
import edu.bu.met.cs665.models.Customer;

public interface CustomerDataViaUsb {
    void printCustomer(int customerId);
    Customer getCustomerViaUsb(int customerId);
}