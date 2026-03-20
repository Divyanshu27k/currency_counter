/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package currency_counter_dao;

import currency_counter_model.CurrencyEntry;
import currency_counter_model.CurrencyEntryItem;
import currency_counter_model.CurrencyNote;
import currency_counter_util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author heett
 */
public class CurrencyEntryDAO {

    public void save(CurrencyEntry entry) {

        String masterSQL = "INSERT INTO currency_entry (entry_date, total_amount) VALUES (?, ?)";
        String detailSQL = "INSERT INTO currency_entry_detail (entry_id, note_value, quantity, amount) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            // Insert master record
            PreparedStatement psMaster
                    = con.prepareStatement(masterSQL, PreparedStatement.RETURN_GENERATED_KEYS);

            psMaster.setDate(1, java.sql.Date.valueOf(entry.getEntryDate()));
            psMaster.setInt(2, entry.getTotalAmount());
            psMaster.executeUpdate();

            ResultSet rs = psMaster.getGeneratedKeys();
            rs.next();
            int entryId = rs.getInt(1);

            // Insert details
            PreparedStatement psDetail = con.prepareStatement(detailSQL);

            for (CurrencyEntryItem item : entry.getItems()) {
                if (item.getQuantity() > 0) {
                    psDetail.setInt(1, entryId);
                    psDetail.setInt(2, item.getNote().getValue());
                    psDetail.setInt(3, item.getQuantity());
                    psDetail.setInt(4, item.getAmount());
                    psDetail.addBatch();
                }
            }

            psDetail.executeBatch();
            con.commit();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to save currency entry");
        }
    }

    public CurrencyEntry findByDate(LocalDate date) {

        CurrencyEntry entry = null;

        String masterSQL = "SELECT id, total_amount FROM currency_entry WHERE entry_date = ?";
        String detailSQL = "SELECT note_value, quantity, amount FROM currency_entry_detail WHERE entry_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement psMaster = con.prepareStatement(masterSQL);
            psMaster.setDate(1, java.sql.Date.valueOf(date));
            ResultSet rsMaster = psMaster.executeQuery();

            if (rsMaster.next()) {

                entry = new CurrencyEntry();
                entry.setEntryDate(date);
                entry.setTotalAmount(rsMaster.getInt("total_amount"));

                int entryId = rsMaster.getInt("id");

                List<CurrencyEntryItem> items = new ArrayList<>();

                PreparedStatement psDetail = con.prepareStatement(detailSQL);
                psDetail.setInt(1, entryId);
                ResultSet rsDetail = psDetail.executeQuery();

                while (rsDetail.next()) {

                    int noteValue = rsDetail.getInt("note_value");
                    int qty = rsDetail.getInt("quantity");
                    int amount = rsDetail.getInt("amount");

                    CurrencyNote note = new CurrencyNote(noteValue, "Rs " + noteValue);
                    CurrencyEntryItem item = new CurrencyEntryItem(note);
                    item.setQuantity(qty);
                    item.setAmount(amount);

                    items.add(item);
                }

                entry.setItems(items);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return entry; // null if not found
    }
    
    public void deleteByDate(LocalDate date) {

    String sql = "DELETE FROM currency_entry WHERE entry_date = ?";

    try (Connection con = DBConnection.getConnection()) {
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setDate(1, java.sql.Date.valueOf(date));
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}


}
