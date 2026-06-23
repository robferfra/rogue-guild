package org.sopra.rogueguild.view.components;

public class SellResultView {

    /**
     * Prints a message on screen stating the result of a sale.
     * 
     * @param name    sold tiem's name
     * @param earning sold item's earning
     */
    public static void showSellSuccess(String name, int earning) {
        System.out.println("[+] Has vendido " + name + " por " + earning + " monedas.");
    }
}
