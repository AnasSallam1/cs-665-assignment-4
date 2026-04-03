/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 04/01/2026
 * File Name: CustomerAdapter.java
 * Description: The Adapter class that allows the new system interface to work with the legacy system's API.
 */

package edu.bu.met.cs665.adapter;

import edu.bu.met.cs665.interfaces.CustomerDataViaHttps;
import edu.bu.met.cs665.interfaces.CustomerDataViaUsb;
import edu.bu.met.cs665.models.Customer;

/**
 * The Adapter implements the new interface (Https)
 * but uses the old interface (Usb) internally.
 */
public class CustomerAdapter implements CustomerDataViaHttps {
    private final CustomerDataViaUsb legacyUsbSystem;

    /**
     * Constructor for the Adapter.
     * It takes the legacy system as a dependency.
     * @param legacyUsbSystem, the object that implements the Legacy (USB) interface
     */
    public CustomerAdapter(CustomerDataViaUsb legacyUsbSystem) {
        this.legacyUsbSystem = legacyUsbSystem;
    }

    /**
     * Maps the modern HTTPS print request to the legacy USB print logic.
     * @param customerId The ID of the customer record to be printed.
     */
    @Override
    public void printCustomer(int customerId) {
        // Modern print request to legacy print
        legacyUsbSystem.printCustomer(customerId);
    }

    /**
     * The translation logic of the Adapter Pattern.
     *
     * @param customerId, id of the customer to retrieve
     * @return Customer
     */
    @Override
    public Customer getCustomerViaHttps(int customerId) {
        System.out.println("Adapter: Routing HTTPS request through Legacy USB connection...");
        // Modern data request to legacy data request
        return legacyUsbSystem.getCustomerViaUsb(customerId);
    }
}