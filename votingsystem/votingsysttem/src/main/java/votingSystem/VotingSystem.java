package votingSystem;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashSet;

import javax.swing.*;

public class VotingSystem extends JFrame implements ActionListener {

    private JLabel lbltitle, lblregname, lblcandname, lblvoterid, lblcandid, lblparty;
    private JTextField txtregname, txtvoterid, txtcandname, txtcandid, txtparty;
    private JTextField txtVoteID, txtVoterCast, txtCandCast;

    private JButton btnRegister, btnAddcand, btnCast;
    
    private HashSet<String> registeredVoters = new HashSet<>();

    public VotingSystem() {

        setTitle("E-VOTING SYSTEM");
        setSize(550, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        //ttitle
        lbltitle = new JLabel("E-VOTING SYSTEM", SwingConstants.CENTER);
        lbltitle.setFont(new Font("Times New Roman", Font.BOLD, 22));
        lbltitle.setBounds(100, 20, 300, 30);
        add(lbltitle);

        //  Register section
        lbltitle = new JLabel("REGISTRATION");
        lbltitle.setFont(new Font("Arial", Font.BOLD, 15));
        lbltitle.setBounds(190, 70, 200, 25);
        add(lbltitle);

        lblregname = new JLabel("Name: ");
        lblregname.setBounds(100, 110, 100, 25);
        add(lblregname);

        txtregname = new JTextField();
        txtregname.setBounds(200, 110, 200, 25);
        add(txtregname);

        lblvoterid = new JLabel("Voter's ID: ");
        lblvoterid.setBounds(100, 150, 200, 25);
        add(lblvoterid);

        txtvoterid = new JTextField();
        txtvoterid.setBounds(200, 150, 200, 25);
        add(txtvoterid);

        btnRegister = new JButton("Register");
        btnRegister.setFont(new Font("Arial", Font.BOLD, 12));
        btnRegister.setBackground(Color.GRAY);
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setBounds(235, 190, 120, 30);
        btnRegister.addActionListener(this); 
        add(btnRegister);

        JLabel regisborder = new JLabel();
        regisborder.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        regisborder.setBounds(70, 60, 360, 170);
        add(regisborder);

        // add candidte section
        lbltitle = new JLabel("ADD CANDIDATE");
        lbltitle.setBounds(190, 270, 200, 25);
        lbltitle.setFont(new Font("Arial", Font.BOLD, 15));
        add(lbltitle);

        lblcandname = new JLabel("Name: ");
        lblcandname.setBounds(100, 310, 100, 25);
        add(lblcandname);

        txtcandname = new JTextField();
        txtcandname.setBounds(200, 310, 200, 25);
        add(txtcandname);

        lblcandid = new JLabel("Candidate's ID: ");
        lblcandid.setBounds(100, 350, 200, 25);
        add(lblcandid);

        txtcandid = new JTextField();
        txtcandid.setBounds(200, 350, 200, 25);
        add(txtcandid);

        lblparty = new JLabel("Party: ");
        lblparty.setBounds(100, 390, 200, 25);
        add(lblparty);

        txtparty = new JTextField();
        txtparty.setBounds(200, 390, 200, 25);
        add(txtparty);

        btnAddcand = new JButton("Add Candidate");
        btnAddcand.setFont(new Font("Arial", Font.BOLD, 12));
        btnAddcand.setBackground(Color.GRAY);
        btnAddcand.setForeground(Color.WHITE);
        btnAddcand.setBounds(235, 430, 120, 30);
        btnAddcand.addActionListener(this);   
        add(btnAddcand);

        JLabel candidborder = new JLabel();
        candidborder.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        candidborder.setBounds(70, 250, 360, 220);
        add(candidborder);

        //cast vote section
        lbltitle = new JLabel("CAST VOTE");
        lbltitle.setBounds(190, 510, 200, 25);
        lbltitle.setFont(new Font("Arial", Font.BOLD, 15));
        add(lbltitle);

        lblcandname = new JLabel("Vote ID: ");
        lblcandname.setBounds(100, 550, 100, 25);
        add(lblcandname);

        txtVoteID = new JTextField();
        txtVoteID.setBounds(200, 550, 200, 25);
        add(txtVoteID);

        lblcandid = new JLabel("Voter's ID: ");
        lblcandid.setBounds(100, 590, 200, 25);
        add(lblcandid);

        txtVoterCast = new JTextField();
        txtVoterCast.setBounds(200, 590, 200, 25);
        add(txtVoterCast);

        lblparty = new JLabel("Candidate ID: ");
        lblparty.setBounds(100, 630, 200, 25);
        add(lblparty);

        txtCandCast = new JTextField();
        txtCandCast.setBounds(200, 630, 200, 25);
        add(txtCandCast);

        btnCast = new JButton("Cast Vote");
        btnCast.setFont(new Font("Arial", Font.BOLD, 12));
        btnCast.setBackground(Color.GRAY);
        btnCast.setForeground(Color.WHITE);
        btnCast.setBounds(235, 670, 120, 30);
        btnCast.addActionListener(this);   
        add(btnCast);

        JLabel border = new JLabel();
        border.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        border.setBounds(70, 495, 360, 220);
        add(border);
    }

    public static void main(String[] args) {
        new VotingSystem().setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // register
        if (e.getSource() == btnRegister) {

            String name = txtregname.getText().trim();
            String id = txtvoterid.getText().trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter name", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter ID", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else if (!id.matches("[0-9]+")) {
                JOptionPane.showMessageDialog(this, "ID must be numeric", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else if (registeredVoters.contains(id)) {
                JOptionPane.showMessageDialog(this, "This Voter ID is already registered!", 
                                              "Duplicate ID", JOptionPane.ERROR_MESSAGE);
            } else {
                registeredVoters.add(id);
                JOptionPane.showMessageDialog(this, "Voter Registered Successfully");
                txtregname.setText("");
                txtvoterid.setText("");
            }
        }
        

        // adding candidate
        if (e.getSource() == btnAddcand) {

            String candName = txtcandname.getText().trim();
            String candId = txtcandid.getText().trim();
            String candParty = txtparty.getText().trim();

            if (candName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter name", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else if (candId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Candidate ID", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else if (!candId.matches("[0-9]+")) {
                JOptionPane.showMessageDialog(this, "ID must be numeric", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else if (candParty.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter party", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Candidate Added Successfully");
                txtcandname.setText("");
                txtcandid.setText("");
                txtparty.setText("");
                
            }
        }
        
        

        // casting vote
        if (e.getSource() == btnCast) {

            String voteId = txtVoteID.getText().trim();
            String voterId = txtVoterCast.getText().trim();
            String candId = txtCandCast.getText().trim();

            if (voteId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Vote ID", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else if (!voteId.matches("[0-9]+")) {
                JOptionPane.showMessageDialog(this, "ID must be numeric", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else if (voterId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Voter ID", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else if (!voterId.matches("[0-9]+")) {
                JOptionPane.showMessageDialog(this, "ID must be numeric", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else if (candId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Candidate ID", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else if (!candId.matches("[0-9]+")) {
                JOptionPane.showMessageDialog(this, "ID must be numeric", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Voted Successfully");
                txtVoteID.setText("");
                txtVoterCast.setText("");
                txtCandCast.setText("");
                
           
                
            }
        }
    }
}
