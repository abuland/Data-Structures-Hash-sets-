
import java.util.Objects;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Alyss
 */
public class Coin {
    private int denom;

    public Coin(int denom) {
        this.denom = denom;
    }

    public int getDenom() {
        return denom;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coin coin = (Coin) o;
        return denom == coin.denom;
    }

    @Override
    public int hashCode() {
        return Objects.hash(denom);
    }
}
    

