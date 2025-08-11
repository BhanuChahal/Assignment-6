package com.hdfc.policy.models;

public class HealthInsurancePolicy extends Policy {
    public HealthInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }
    @Override public double calculateMaturityAmount() {
        double ncbBonus = 0.03; // 3% per year of total paid
        return (premiumAmount * termYears) * (1 + ncbBonus * termYears);
    }
}