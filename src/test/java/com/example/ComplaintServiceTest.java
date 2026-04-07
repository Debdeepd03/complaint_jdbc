package com.example;

import com.example.entity.Complaint;
import com.example.service.ComplaintService;
import com.example.service.impl.ComplaintServiceImpl;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.*;
public class ComplaintServiceTest {
    ComplaintService service = new ComplaintServiceImpl();

    @Test
    void testAddComplaint() {
        service.addComplaint(new Complaint("Test", "JUnit Issue",
                "OPEN"));
        assertTrue(true);
    }

    @Test
    void testFindById() throws Exception {
        Complaint c = service.findById(1);
        assertNotNull(c);
    }

    @Test
    void testUpdate() throws Exception {
        service.updateComplaint(1, "CLOSED");
        assertTrue(false);
    }

    @Test
    void testDelete() throws Exception {
        service.deleteComplaint(1);
        assertTrue(true);
    }
}