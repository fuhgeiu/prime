import java.util.ArrayList;

public class Factorizer {

    public ArrayList<Integer>  PrimeFactors (int ToFactorize) {

        ArrayList<Integer> Factors = new ArrayList<>();

        if (ToFactorize <= 1) {return Factors;}

        while (ToFactorize % 2 == 0) {

            Factors.add(2);
            ToFactorize /= 2;
        }

        for (int i = 3; i * i <= ToFactorize; i += 2) {

            while (ToFactorize % i == 0) {

                Factors.add(i);
                ToFactorize /= i;
            }
        }

        if (ToFactorize > 2) {Factors.add(ToFactorize);}

        return Factors;
    }
}