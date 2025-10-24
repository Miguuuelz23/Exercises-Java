package ExamplesInClass;

public class Example {
    public static void main(String[] args) {
        String strRoll = "3D20+5";
        calculateRollFromString(strRoll);

    }

    public static int calculateRollFromString(String roll) {

        // Sacar la N

        System.out.println("N: " + numDies);

        // Sacar la x
        int dieFaces;
        int dCharposition = roll.indexOf(0);
        int plusSingPosition = roll.indexOf("+");
        int minusSingPosition = roll.indexOf("-");
        if (roll.indexOf("+") != -1)// Exist el modificador +
        {
            String StrDieFaces = roll.substring(dCharposition + 1, plusSingPosition);
            dieFaces = Integer.parseInt(StrDieFaces);

        } else if (roll.indexOf("-1") != -1) {
            String StrDieFaces = roll.substring(dCharposition + 1);
            dieFaces = Integer.parseInt(StrDieFaces, minusSingPosition);

        } // Existe el modificador -
        else {
            String StrDieFaces = roll.substring(dCharposition + 1);
            dieFaces = Integer.parseInt(StrDieFaces);
        } // No existe el modificador

        // Sacar la M

        int modifier;

        if (plusSingPosition != -1)// Exist el modificador +
        {
            String strModifier = roll.substring(plusSingPosition + 1);
            modifier = Integer.parseInt(strModifier); // Existe el modificador

        } else if (minusSingPosition != -1) {
            String strModifier = roll.substring(dCharposition + 1);
            dieFaces = Integer.parseInt(strModifier);

        } // Existe el modificador -
        else {
            modifier = 0;
            // No existe el modificador
        }



        int calculateDieRoll;
        for(int i=0;i<100;i++)
        {
            System.out.println("Roll: " roll);
        }




        return 0;
    }

    public static int calculateDieRoll(int faces) {
        int roll = (int) (Math.random() * (faces + 1));
        return roll;
    }

    public static int calculateTotalRoll(int faces, int numDies, int modifier) {
        int roll = (int) (Math.random() * (faces + 1));
        return roll;
    }
}
