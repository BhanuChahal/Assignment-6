package com.hdfc.policy.models;

public class LifeInsurancePolicy extends Policy {
    public LifeInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }
    @Override public double calculateMaturityAmount() {
        double rate = 0.06;
        return premiumAmount * termYears * Math.pow(1 + rate, termYears);
    }
}
