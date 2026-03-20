/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package currency_counter_controller;

import currency_counter_dao.CurrencyEntryDAO;
import currency_counter_model.CurrencyEntry;
import currency_counter_model.CurrencyEntryItem;
import currency_counter_model.CurrencyNote;
import currency_counter_service.CurrencyCalculationService;
import currency_counter_service.CurrencyValidationService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author heett
 */
public class CurrencyDialogController {

    private final CurrencyCalculationService calcService = new CurrencyCalculationService();
    private final CurrencyValidationService validationService = new CurrencyValidationService();
    private final CurrencyEntryDAO dao = new CurrencyEntryDAO();

    public List<CurrencyEntryItem> loadDefaultCurrencyItems() {

        List<CurrencyEntryItem> list = new ArrayList<>();

        list.add(new CurrencyEntryItem(new CurrencyNote(500, "Rs 500")));
        list.add(new CurrencyEntryItem(new CurrencyNote(200, "Rs 200")));
        list.add(new CurrencyEntryItem(new CurrencyNote(100, "Rs 100")));
        list.add(new CurrencyEntryItem(new CurrencyNote(50, "Rs 50")));
        list.add(new CurrencyEntryItem(new CurrencyNote(20, "Rs 20")));
        list.add(new CurrencyEntryItem(new CurrencyNote(10, "Rs 10")));
        list.add(new CurrencyEntryItem(new CurrencyNote(1, "Misc (Rs 1 Coin)")));

        return list;
    }

    public void onQuantityChanged(CurrencyEntryItem item) {
        int amount = calcService.calculateRowAmount(
                item.getNote().getValue(),
                item.getQuantity()
        );
        item.setAmount(amount);
    }

    public int recalculateTotal(List<CurrencyEntryItem> items) {
        return calcService.calculateTotal(items);
    }

    public void onSubmit(CurrencyEntry entry) {
        validationService.validate(entry);

        // delete old entry if exists
        dao.deleteByDate(entry.getEntryDate());

        entry.setTotalAmount(calcService.calculateTotal(entry.getItems()));
        dao.save(entry);
    }

    public CurrencyEntry loadEntryByDate(LocalDate date) {
        return dao.findByDate(date);
    }

}
