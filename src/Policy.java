public class Policy {

    private String policyNumber;
    private String clientName;
    private double basePremium;
    private int riskLevel;
    private double vehicleValue;
    private boolean hasAlarm;
    private boolean claimFreeClient;
    private static int createdPolicyCount = 0;
    private static final double ADMINISTRATIVE_FEE = 50.0;

    public Policy(String policyNumber, String clientName, double basePremium, int riskLevel, double vehicleValue, boolean hasAlarm, boolean claimFreeClient) {
        this.policyNumber = policyNumber;
        this.clientName = clientName;
        this.basePremium = basePremium;
        this.riskLevel = riskLevel;
        this.vehicleValue = vehicleValue;
        this.hasAlarm = hasAlarm;
        this.claimFreeClient = claimFreeClient;
        createdPolicyCount++;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public String getClientName() {
        return clientName;
    }

    public double getBasePremium() {
        return basePremium;
    }

    public int getRiskLevel() {
        return riskLevel;
    }

    public double getVehicleValue() {
        return vehicleValue;
    }

    public boolean isHasAlarm() {
        return hasAlarm;
    }

    public boolean isClaimFreeClient() {
        return claimFreeClient;
    }

    public double calculateFinalPremium() {
        double finalPremium = basePremium;

        if (riskLevel > 3) {
            finalPremium += basePremium * 0.2;
        }
        if (hasAlarm) {
            finalPremium -= basePremium * 0.1;
        }
        if (claimFreeClient) {
            finalPremium -= basePremium * 0.15;
        }
        finalPremium += ADMINISTRATIVE_FEE;

        return finalPremium;
    }

    public double calculateRenewalPremium() {
        double renewalPremium = calculateFinalPremium();
        renewalPremium += (vehicleValue * 0.01);
        return renewalPremium;
    }
    public String getRiskSummary() {
        String riskSummary = "Risk Level: " + riskLevel;
        if (riskLevel > 3) {
            riskSummary += " (High Risk)";
        } else {
            riskSummary += " (Low Risk)";
        }
        return riskSummary;
    }

    public static int getCreatedPolicyCount() {
        return createdPolicyCount;
    }
    @Override
    public String toString() {
        return "Policy Number: " + policyNumber + ", Client: " + clientName + ", Base Premium: " + basePremium;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Policy policy = (Policy) obj;
        return policyNumber.equals(policy.policyNumber);
    }
}