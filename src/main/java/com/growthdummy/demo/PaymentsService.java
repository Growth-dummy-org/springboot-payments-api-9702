package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PaymentsService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Payments> items = new ArrayList<>();
    private long seq = 0;

    public List<Payments> findAll() {
        return items;
    }

    public Payments create(String name) {
        Payments item = new Payments(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Payments item) {
        System.out.println("created payments " + item.getId());
    }
}
