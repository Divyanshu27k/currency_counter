/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package currency_counter_service;

import currency_counter_model.CurrencyEntryItem;
import java.util.List;

/**
 *
 * @author heett
 */
public class CurrencyCalculationService {

    public int calculateRowAmount(int noteValue, int quantity) {
        return noteValue * quantity;
    }

    public int calculateTotal(List<CurrencyEntryItem> items) {
        int total = 0;
        for (CurrencyEntryItem item : items) {
            total += item.getAmount();
        }
        return total;
    }
}