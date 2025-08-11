package com.hdfc.policy.models;

public interface PolicyTraits {
    default String riskBucket(double premium) {
        if (premium < 5000) return "LOW";
        if (premium < 20000) return "MEDIUM";
        return "HIGH";
    }
    static void validatePremium(double premium) {
        if (premium <= 0) throw new IllegalArgumentException("Premium must be positive");
    }
}
