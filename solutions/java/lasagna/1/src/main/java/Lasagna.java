public class Lasagna {
    // 1. Renvoie simplement le temps de cuisson attendu (40 minutes)
    public int expectedMinutesInOven() {
        return 40;
    }

    // 2. Soustrait le temps déjà passé au four du temps attendu
    public int remainingMinutesInOven(int actualMinutesInOven) {
        return expectedMinutesInOven() - actualMinutesInOven;
    }

    // 3. Multiplie le nombre de couches par 2 minutes
    public int preparationTimeInMinutes(int numberOfLayers) {
        return numberOfLayers * 2;
    }

    // 4. Additionne le temps de préparation (calculé avec la méthode précédente) et le temps au four
    public int totalTimeInMinutes(int numberOfLayers, int actualMinutesInOven) {
        return preparationTimeInMinutes(numberOfLayers) + actualMinutesInOven;
    }
}
