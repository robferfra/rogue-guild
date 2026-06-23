package org.sopra.rogueguild.view.utils;

public class RounderFive {
    /**
     * Returns the given int rounded to its closest five multiply.
     * 
     * @param number given int
     * @return
     */
    public static int roundToFive(int number) {
        return (int) (Math.round(number / 5.0) * 5);
    }
}