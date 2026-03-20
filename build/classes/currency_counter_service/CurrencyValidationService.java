/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package currency_counter_service;

import currency_counter_model.CurrencyEntry;
import currency_counter_model.CurrencyEntryItem;

/**
 *
 * @author heett
 */
public class CurrencyValidationService {

    public void validate(CurrencyEntry entry) {

        if (entry.getEntryDate() == null) {
            throw new IllegalArgumentException("Date is required");
        }

        boolean hasAtLeastOneValue = false;

        for (CurrencyEntryItem item : entry.getItems()) {

            if (item.getQuantity() < 0) {
                throw new IllegalArgumentException("Quantity cannot be negative");
            }

            if (item.getQuantity() > 0) {
                hasAtLeastOneValue = true;
            }
        }

        if (!hasAtLeastOneValue) {
            throw new IllegalArgumentException("Enter at least one currency quantity");
        }
    }
}