package com.voting.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.voting.db.DBConnection;
import com.voting.model.Voter;

public class VoterDAO {

    public void addVote(Voter voter) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO voters VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, voter.getId());
            ps.setString(2, voter.getName());
            ps.setString(3, voter.getCandidate());

            ps.executeUpdate();
            System.out.println("Vote Added Successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public void viewVotes() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM voters";

            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getString(3)
                );
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}

