/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 04/02/2026
 * File Name: TestApp.java
 * Description: This class is responsible for testing the application.
 */

package edu.bu.met.cs665;

import static org.junit.Assert.*;

import edu.bu.met.cs665.adapter.CustomerAdapter;
import edu.bu.met.cs665.interfaces.CustomerDataViaHttps;
import edu.bu.met.cs665.interfaces.CustomerDataViaUsb;
import edu.bu.met.cs665.legacy.LegacyUsbSystem;
import edu.bu.met.cs665.models.Customer;
import org.junit.Test;

public class TestApp {

    /**
     * Test 1: Verifies the "Adapter" behavior by checking if the
     * Https interface correctly returns the Legacy data.
     */
    @Test
    public void testDataIntegrityAcrossSystems() {
        CustomerDataViaUsb legacy = new LegacyUsbSystem();
        CustomerDataViaHttps adapter = new CustomerAdapter(legacy);

        int testId = 555;
        Customer customer = adapter.getCustomerViaHttps(testId);

        // Verify the ID was passed correctly through the adapter to the legacy system
        assertNotNull("Customer object should not be null", customer);
        // We check if the toString contains our testId to ensure it wasn't lost
        assertTrue("Customer data should contain the requested ID",
                customer.toString().contains(String.valueOf(testId)));
    }

    /**
     * Test 2: Verifies that the Adapter correctly handles multiple
     * different IDs in succession without state cross-contamination.
     */
    @Test
    public void testMultipleSequentialRequests() {
        CustomerDataViaUsb legacy = new LegacyUsbSystem();
        CustomerDataViaHttps adapter = new CustomerAdapter(legacy);

        Customer c1 = adapter.getCustomerViaHttps(1);
        Customer c2 = adapter.getCustomerViaHttps(2);

        assertNotNull(c1);
        assertNotNull(c2);
        // Ensure the adapter is correctly mapping unique IDs to unique requests
        assertTrue("First ID should be 1", c1.toString().contains("1"));
        assertTrue("Second ID should be 2", c2.toString().contains("2"));
    }

    /**
     * Test 3: Verifies that the printCustomer method executes
     * without throwing exceptions when called through the Https interface.
     */
    @Test
    public void testPrintMethodFunctionality() {
        CustomerDataViaUsb legacy = new LegacyUsbSystem();
        CustomerDataViaHttps adapter = new CustomerAdapter(legacy);

        // Since printCustomer is void, we verify it completes without error
        try {
            adapter.printCustomer(123);
            assertTrue("Print method should execute successfully", true);
        } catch (Exception e) {
            fail("Print method through adapter threw an exception: " + e.getMessage());
        }
    }
}