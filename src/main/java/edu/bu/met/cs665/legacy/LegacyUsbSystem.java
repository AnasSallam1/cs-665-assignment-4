/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 03/31/2026
 * File Name: LegacyUsbSystem.java
 * Description: The outdated system that retrieves data from USB disks using binary files.
 */

package edu.bu.met.cs665.legacy;

import edu.bu.met.cs665.interfaces.CustomerDataViaUsb;
import edu.bu.met.cs665.models.Customer;

public class LegacyUsbSystem implements CustomerDataViaUsb {

    /**
     * Simulates the legacy process of sending a print command via USB.
     * @param customerId, id of the customer to print
     */
    @Override
    public void printCustomer(int customerId) {
        System.out.println("USB Legacy: Printing customer " + customerId + " from binary file.");
    }

    /**
     * Simulates retrieving raw binary data from a USB and return a new Customer object.
     *
     * @param customerId, id of the customer to retrieve
     * @return Customer
     */
    @Override
    public Customer getCustomerViaUsb(int customerId) {
        // Legacy data retrieval
        return new Customer(customerId, "Legacy User (USB)");
    }
}