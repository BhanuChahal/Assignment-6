package com.hdfc.policy.services;

import com.hdfc.policy.exceptions.CustomerNotFoundException;
import com.hdfc.policy.exceptions.PolicyNotFoundException;
import com.hdfc.policy.models.Customer;
import com.hdfc.policy.models.Policy;
import com.hdfc.policy.repository.Repository;

import java.util.*;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

/** Thread-safe Singleton service. */
public final class PolicyService {

    // --- Singleton (double-checked locking) ---
    private static volatile PolicyService INSTANCE;
    private static final ReentrantLock LOCK = new ReentrantLock();
    public static PolicyService getInstance() {
        if (INSTANCE == null) {
            LOCK.lock();
            try {
                if (INSTANCE == null) INSTANCE = new PolicyService();
            } finally { LOCK.unlock(); }
        }
        return INSTANCE;
    }

    private final Repository<Customer> customers = new Repository<>();
    private PolicyService() {}

    // --- Customer ops ---
    public void addCustomer(Customer c) { customers.add(c.getCustomerId(), c); }

    public void removeCustomer(String customerId) {
        if (!customers.contains(customerId)) throw new CustomerNotFoundException(customerId);
        customers.remove(customerId);
    }

    public Collection<Customer> listCustomers() { return customers.listAll(); }

    public Customer getCustomer(String id) {
        Customer c = customers.get(id);
        if (c == null) throw new CustomerNotFoundException(id);
        return c;
    }

    // --- Policy ops ---
    public void addPolicyToCustomer(String customerId, Policy policy) {
        Customer c = getCustomer(customerId);
        c.addPolicy(policy);
    }

    public void removePolicyFromCustomer(String customerId, String policyId) {
        Customer c = getCustomer(customerId);
        if (c.removePolicy(policyId) == null) throw new PolicyNotFoundException(policyId);
    }

    public double totalMaturityForCustomer(String customerId) {
        Customer c = getCustomer(customerId);
        return c.getPolicies().values().stream()
                .mapToDouble(Policy::calculateMaturityAmount)
                .sum();
    }

    public String formatCustomerWithPolicies(String customerId) {
        Customer c = getCustomer(customerId);
        StringBuilder sb = new StringBuilder();
        sb.append("Customer: ").append(c.getCustomerId()).append(" | ").append(c.getName())
                .append(" (").append(c.getAge()).append(")\nPolicies:\n");
        // iteration using entrySet()
        c.getPolicies().entrySet().forEach(e -> sb.append("  - ")
                .append(e.getKey()).append(": ").append(e.getValue()).append("\n"));
        sb.append("Total Maturity: ").append(String.format("%.2f", totalMaturityForCustomer(customerId)));
        return sb.toString();
    }

    // --- Sorting/Exporting ---
    /** Customers sorted by name using TreeMap requirement. */
    public Map<String, Customer> customersSortedByName() {
        Map<String, Customer> tm = new TreeMap<>();
        customers.asMap().values().forEach(c -> tm.put(c.getName(), c));
        return tm;
    }

    /** Policies of all customers sorted by premium using a custom Comparator. */
    public List<Policy> allPoliciesSortedByPremium() {
        Comparator<Policy> byPremium = Comparator.comparingDouble(Policy::getPremiumAmount);
        return customers.listAll().stream()
                .flatMap(c -> c.getPolicies().values().stream())
                .sorted(byPremium)
                .collect(Collectors.toList());
    }

    /** Export to Map<customerName, List<policyIds>> */
    public Map<String, List<String>> exportCustomerPolicies() {
        Map<String, List<String>> out = new LinkedHashMap<>();
        for (Customer c : customers.listAll()) {
            List<String> ids = new ArrayList<>(c.getPolicies().keySet());
            out.put(c.getName(), ids);
        }
        return out;
    }
}