// SECTION A,Question 3

public class FertilizerAdvisorySystem {

    /**
     * Processes an array of SoilAnalysis objects, generates reports, and skips invalid samples silently.
     */
    public static void processSamples(SoilAnalysis[] samples) {
        int balancedCount = 0;
        int deficientCount = 0;
        int totalValidSamples = 0;

        System.out.println("\n=======================================================");
        System.out.println("            IHINDUKA CONNECT - ADVISORY REPORT");
        System.out.println("=======================================================");

        // Process each soil analysis sample
        for (SoilAnalysis sample : samples) {

            // Skip invalid samples silently (non-positive nutrient levels)
            if (sample.getNitrogenLevel() <= 0 || sample.getPhosphorusLevel() <= 0 || sample.getPotassiumLevel() <= 0) {
                continue; // invalid sample is ignored
            }

            // Get recommendations for valid samples
            String nitrogenRec = sample.calculateFertilizerNeeded("Nitrogen");
            String phosphorusRec = sample.calculateFertilizerNeeded("Phosphorus");
            String potassiumRec = sample.calculateFertilizerNeeded("Potassium");

            // Print details
            System.out.println("\n--- Valid Sample Processed ---");
            System.out.println("Farmer ID: " + sample.getFarmerId());
            System.out.println("District: " + sample.getDistrictName());
            System.out.println("Crop Type: " + sample.getCropType());
            System.out.println("  Nitrogen Recommendation: " + nitrogenRec);
            System.out.println("  Phosphorus Recommendation: " + phosphorusRec);
            System.out.println("  Potassium Recommendation: " + potassiumRec);

            // Update counts
            if (sample.isBalanced()) {
                balancedCount++;
            } else if (nitrogenRec.contains("DEFICIENT") || phosphorusRec.contains("DEFICIENT") || potassiumRec.contains("DEFICIENT")) {
                deficientCount++;
            }
            totalValidSamples++;
        }

        // Summary
        System.out.println("\n=======================================================");
        System.out.println("ADVISORY SUMMARY (from " + totalValidSamples + " valid samples):");
        System.out.println("  Total Balanced Samples: " + balancedCount);
        System.out.println("  Total Deficient Samples: " + deficientCount);
        System.out.println("=======================================================");
    }

    // Main Method
    public static void main(String[] args) {
        SoilAnalysis[] testSamples = {
                new SoilAnalysis("F001", "Kirehe", 50.0, 75.0, 99.0, "Maize"),
                new SoilAnalysis("F002", "Bugesera", 60.0, 15.0, 80.0, "Rice"),
                new SoilAnalysis("F003", "Nyagatare", 110.0, 50.0, 30.0, "Beans"),
                new SoilAnalysis("F004_ERROR", "Rwamagana", 45.0, 70.0, -5.0, "Sorghum"), // skipped silently
                new SoilAnalysis("F005", "Musanze", 10.0, 12.0, 18.0, "Irish Potatoes"),
                new SoilAnalysis("F006", "Huye", 150.0, 120.0, 105.0, "Coffee")
        };

        processSamples(testSamples);
    }
}
