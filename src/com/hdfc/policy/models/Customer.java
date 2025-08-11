package com.hdfc.policy.models;

import java.util.*;

public class Customer {
    private final String customerId;
    private String name;
    private int age;
    private final Map<String, Policy> policies;

    public Customer(String customerId, String name, int age) {
        if (customerId == null || customerId.trim().isEmpty())
            throw new IllegalArgumentException("customerId cannot be empty");
        this.customerId = customerId;
        this.name = Objects.requireNonNull(name);
        if (age <= 0) throw new IllegalArgumentException("age must be positive");
        this.age = age;
        this.policies = new LinkedHashMap<>();
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public void setName(String name) { this.name = Objects.requireNonNull(name); }
    public void setAge(int age) { if (age <= 0) throw new IllegalArgumentException("age>0"); this.age = age; }

    public Map<String, Policy> getPolicies() { return Collections.unmodifiableMap(policies); }
    public void addPolicy(Policy policy) { policies.put(policy.getPolicyId(), policy); }
    public Policy removePolicy(String policyId) { return policies.remove(policyId); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer c = (Customer) o;
        return Objects.equals(customerId, c.customerId);
    }
    @Override public int hashCode() { return Objects.hash(customerId); }

    @Override public String toString() {
        return "Customer{id='" + customerId + "', name='" + name + "', age=" + age + ", policies=" + policies.values() + "}";
    }
}
