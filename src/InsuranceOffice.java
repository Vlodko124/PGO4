import java.util.ArrayList;

public class InsuranceOffice {
    private String officeName;
    private ArrayList<Policy> policies;

    public InsuranceOffice(String officeName) {
        this.officeName = officeName;
        this.policies = new ArrayList<>();
    }

    public void addPolicy(Policy policy) {
        policies.add(policy);
    }

    public void printReport() {
        System.out.println("Insurance Office: " + officeName);
        System.out.println("Policies Report:");
        for (Policy policy : policies) {
            System.out.println(policy);
        }
    }

    public double calculateTotalPremium() {
        double totalPremium = 0;
        for (Policy policy : policies) {
            totalPremium += policy.calculateFinalPremium();
        }
        return totalPremium;
    }

    public double calculateTotalRenewalForecast() {
        double totalRenewal = 0;
        for (Policy policy : policies) {
            totalRenewal += policy.calculateRenewalPremium();
        }
        return totalRenewal;
    }

    public int countHighRiskPolicies() {
        int highRiskCount = 0;
        for (Policy policy : policies) {
            if (policy.getRiskLevel() > 3) {
                highRiskCount++;
            }
        }
        return highRiskCount;
    }

    public Policy findByNumber(String policyNumber) {
        for (Policy policy : policies) {
            if (policy.getPolicyNumber().equals(policyNumber)) {
                return policy;
            }
        }
        return null;
    }
}