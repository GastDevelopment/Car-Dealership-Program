package inventory.enums;

public enum Make {
    BMW(new String[] {
            "3 Series", "5 Series", "7 Series", "M3", "M4", "M5", "M8",
            "X1", "X3", "X5", "X6", "X7", "iX",
            "Z4", "i4", "i8"
    }),
    AUDI(new String[] {
            "A3", "A4", "A6", "A8",
            "S3", "S4", "S6", "RS6",
            "Q3", "Q5", "Q7", "Q8", "e-tron",
            "TT", "R8"
    }),
    MERCEDES(new String[] {
            "A-Class", "C-Class", "E-Class", "S-Class",
            "GLA", "GLC", "GLE", "GLS", "G-Class",
            "AMG GT", "SL-Class", "CLA", "CLS"
    });

    private String[] models;

    Make(String[] models) {
        this.models = models;
    }

}
