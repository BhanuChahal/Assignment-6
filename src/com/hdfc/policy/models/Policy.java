package com.hdfc.policy.models;

import java.util.Objects;

public abstract class Policy implements PolicyTraits {
    protected final String policyId;
    protected double premiumAmount;
    protected int termYears;

    protected Policy(String policyId, double premiumAmount, int termYears) {
        PolicyTraits.validatePremium(premiumAmount);
        if (policyId == null || policyId.trim().isEmpty())
            throw new IllegalArgumentException("policyId cannot be empty");
        if (termYears <= 0) throw new IllegalArgumentException("termYears must be positive");
        this.policyId = policyId;
        this.premiumAmount = premiumAmount;
        this.termYears = termYears;
    }

    public String getPolicyId() { return policyId; }
    public double getPremiumAmount() { return premiumAmount; }
    public int getTermYears() { return termYears; }

    public abstract double calculateMaturityAmount();

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Policy)) return false;
        Policy policy = (Policy) o;
        return Objects.equals(policyId, policy.policyId);
    }
    @Override public int hashCode() { return Objects.hash(policyId); }

    @Override public String toString() {
        return getClass().getSimpleName() +
                "{policyId='" + policyId + '\'' +
                ", premium=" + premiumAmount +
                ", termYears=" + termYears +
                ", maturity=" + String.format("%.2f", calculateMaturityAmount()) +
                ", risk=" + riskBucket(premiumAmount) + "}";
    }
}
