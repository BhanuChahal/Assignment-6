package com.hdfc.policy.factory;

import com.hdfc.policy.models.*;

public final class PolicyFactory {
    private PolicyFactory() {}

    public static Policy createPolicy(String type, String policyId, double premium, int termYears) {
        String key = type == null ? "" : type.trim().toLowerCase();
        switch (key) {
            case "life":   return new LifeInsurancePolicy(policyId, premium, termYears);
            case "health": return new HealthInsurancePolicy(policyId, premium, termYears);
            case "term":   return new TermInsurancePolicy(policyId, premium, termYears);
            default: throw new IllegalArgumentException("Unknown policy type: " + type);
        }
    }
}