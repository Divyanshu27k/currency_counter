
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package currency_counter_model;

/**
 *
 * @author heett
 */
public class CurrencyEntryItem {

    private CurrencyNote note;
    private int quantity;
    private int amount;

    public CurrencyEntryItem(CurrencyNote note) {
        this.note = note;
        this.quantity = 0;
        this.amount = 0;
    }

    public CurrencyNote getNote() {
        return note;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}