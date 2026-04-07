package com.example.service.impl;

import com.example.entity.Complaint;
import com.example.exception.ComplaintNotFoundException;
import com.example.service.ComplaintService;
import com.example.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ComplaintServiceImpl implements ComplaintService {

    @Override
    public void addComplaint(Complaint complaint) {
        try (Connection con = DBUtil.getConnection_new()) {
            String sql = "INSERT INTO complaints(name, description, status) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, DBUtil.handleNull(complaint.getName()));
            ps.setString(2, DBUtil.handleNull(complaint.getDescription()));
            ps.setString(3, DBUtil.handleNull(complaint.getStatus()));
            ps.executeUpdate();
            System.out.println("Complaint Added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Complaint findById(int id) throws ComplaintNotFoundException {
        return getAllComplaints().stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElseThrow(() -> new
                        ComplaintNotFoundException("Complaint not found"));
    }

    @Override
    public List<Complaint> getAllComplaints() {
        List<Complaint> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection_new()) {
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM complaints");
            while (rs.next()) {
                list.add(new Complaint(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString("status")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list.stream().filter(c -> "OPEN".equalsIgnoreCase(c.getStatus()))
                .collect(Collectors.toList());
    }

    @Override
    public void updateComplaint(int id, String status) throws ComplaintNotFoundException {
        try (Connection con = DBUtil.getConnection_new()) {
            String sql = "UPDATE complaints SET status=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, id);
            if (ps.executeUpdate() == 0) {
                throw new ComplaintNotFoundException("No complaint found");
            }
        } catch (SQLException e) {
            IO.println("error is "+e.getMessage());
        }

    }

    @Override
    public void deleteComplaint(int id) throws ComplaintNotFoundException {
        try (Connection con = DBUtil.getConnection_new()) {
            String sql = "DELETE FROM complaints WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) {
                throw new ComplaintNotFoundException("Delete failed");
            }
        } catch (SQLException e) {
            IO.println("error is "+e.getMessage());
        }

    }

    @Override
    public void updateStatusUsingProcedure(int id, String status) {
        try (Connection con = DBUtil.getConnection_new()) {
            CallableStatement cs = con.prepareCall("{call update_status_proc(?, ?)}");
        cs.setInt(1, id);
        cs.setString(2, status);
        cs.execute();
        System.out.println("Updated via procedure!");
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}

