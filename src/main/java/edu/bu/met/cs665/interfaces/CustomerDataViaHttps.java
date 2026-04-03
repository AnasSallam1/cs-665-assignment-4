/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 03/30/2026
 * File Name: CustomerDataViaHttps.java
 * Description: The new system interface for accessing customer data via HTTPS.
 */

package edu.bu.met.cs665.interfaces;
import edu.bu.met.cs665.models.Customer;

public interface CustomerDataViaHttps {
    void printCustomer(int customerId);
    Customer getCustomerViaHttps(int customerId);
}