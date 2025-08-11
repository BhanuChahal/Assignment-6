package com.hdfc.policy.models;

public class TermInsurancePolicy extends Policy {
    public TermInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }
    @Override public double calculateMaturityAmount() {
        double loyalty = 0.02; // return of premium + small bonus
        return premiumAmount * termYears * (1 + loyalty);
    }
}