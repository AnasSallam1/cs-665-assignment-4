/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 04/02/2026
 * File Name: Main.java
 * Description: This is the Main class.
 */

package edu.bu.met.cs665;

import edu.bu.met.cs665.adapter.CustomerAdapter;
import edu.bu.met.cs665.interfaces.CustomerDataViaHttps;
import edu.bu.met.cs665.interfaces.CustomerDataViaUsb;
import edu.bu.met.cs665.legacy.LegacyUsbSystem;
import edu.bu.met.cs665.models.Customer;

public class Main {

  public static void main(String[] args) {
    System.out.println("================================================");
    System.out.println("   System Integration:       USB to HTTPS       ");
    System.out.println("================================================\n");

    // Initializing the Legacy System
    CustomerDataViaUsb legacySystem = new LegacyUsbSystem();

    // Initializing the Adapter
    CustomerDataViaHttps modernInterface = new CustomerAdapter(legacySystem);

    // Client Interaction
    int targetId = 1024;

    System.out.println("[Client] Requesting customer data via HTTPS Interface...");

    // This call is routed through the adapter to the legacy system
    Customer customer = modernInterface.getCustomerViaHttps(targetId);

    System.out.println("\n[Client] Received Data Object:");
    System.out.println(" > " + customer.toString());

    System.out.println("\n[Client] Triggering remote print command...");
    modernInterface.printCustomer(targetId);

    System.out.println("\n================================================");
    System.out.println("          Integration Task Completed            ");
    System.out.println("================================================");
  }
}