/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package currency_counter_model;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author heett
 */
public class CurrencyEntry {

    private LocalDate entryDate;
    private List<CurrencyEntryItem> items;
    private int totalAmount;

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public List<CurrencyEntryItem> getItems() {
        return items;
    }

    public void setItems(List<CurrencyEntryItem> items) {
        this.items = items;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }
}