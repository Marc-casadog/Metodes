package Exercici_temperatures_metodes;

public class Main {
    public static float getMeanTemp(float[] temp) {
        if (temp == null || temp.length == 0) {
            throw new IllegalArgumentException("Cal indicar almenys una temperatura.");
        }

        float total = 0.0f;
        for (float value : temp) {
            total += value;
        }
        return total / temp.length;
    }

    public static void main(String[] args) {
        float[] temperatures = {10.5f, 11f, 11f, 11.5f};
        float mean = getMeanTemp(temperatures);
        System.out.println("La temperatura mitjana és: " + mean);
    }
}
