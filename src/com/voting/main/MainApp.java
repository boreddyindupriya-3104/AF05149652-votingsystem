package com.voting.main;

import java.util.Scanner;

import com.voting.dao.VoterDAO;
import com.voting.model.Voter;

public class MainApp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
			VoterDAO dao = new VoterDAO();

			while (true) {
			    System.out.println("\n1. Vote");
			    System.out.println("2. View Votes");
			    System.out.println("3. Exit");
			    System.out.print("Enter choice: ");

			    int ch = sc.nextInt();

			    switch (ch) {
			        case 1:
			            System.out.print("Enter ID: ");
			            int id = sc.nextInt();
			            sc.nextLine();

			            System.out.print("Enter Name: ");
			            String name = sc.nextLine();

			            System.out.print("Enter Candidate: ");
			            String candidate = sc.nextLine();

			            Voter v = new Voter(id, name, candidate);
			            dao.addVote(v);
			            break;

			        case 2:
			            dao.viewVotes();
			            break;

			        case 3:
			            System.exit(0);
			    }
			}
		}
    }
}
