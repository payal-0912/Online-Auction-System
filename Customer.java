import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.io.*;
import java.sql.*;
import java.util.Vector;

import static java.lang.Class.*;

import static java.lang.Integer.parseInt;

public class Customer extends Admin {
    private JPanel customPanel;
    private JTable bidDetails;
    private JTextField bidPrice;
    private JTextField bidName;
    private JButton ADDBIDButton;
    private JButton CLOSE;
    private JLabel timerLabel;

    private JLabel itemName;
    private JLabel image;
    private JLabel price;
    private String priceS = "", name = "", bidder = "";
    private ImageIcon imageS;
    private int bid;
    Timer timer;
    private static int sec;
    JFrame customerF = new JFrame();

    public void StartTimer() {
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (sec == 60) timerLabel.setText("AUCTION NOT STARTED!");
                else sec--;

                if (sec == -1) {
                    timer.stop();
                    String sql = "select * from bid where bid =(select max(bid) from bid)";
                    try {
                        forName("com.mysql.cj.jdbc.Driver");
                        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/intern", "root", "");
                        Statement statement = connection.createStatement();
                        ResultSet rs = statement.executeQuery(sql);
                        while (rs.next()) {
                            bidder = rs.getString(1);
                            bid = rs.getInt(2);

                        }
                        String sql1 = "UPDATE auction " +
                                "SET BIDDER_NAME = '" + bidder + "'" +
                                ",SOLD_AT= " + bid +
                                " WHERE ITEM_NAME= '" + name + "'";
                        String sql2 = "delete from bid";
                        PreparedStatement preparedStatement = connection.prepareStatement(sql1);
                        preparedStatement.executeUpdate();
                        PreparedStatement preparedStatement1 = connection.prepareStatement(sql2);
                        preparedStatement1.executeUpdate();
                        JOptionPane.showMessageDialog(null, "ITEM:  " + name
                                + " SOLD TO : " + bidder +
                                " AT : " + bid);
                    } catch (Exception e2) {
                        JOptionPane.showMessageDialog(null, "some error");
                    }
                    tableData();
                } else if (sec >= 0 && sec < 10) timerLabel.setText("00:0" + sec);
                else if (sec > 10 && sec < 60) timerLabel.setText("00:" + sec);
            }
        });
    }

    public Customer() {
        customerF.setContentPane(customPanel);
        customerF.pack();
        customerF.setVisible(true);
        sec = Admin.sec;
        StartTimer();
        timer.start();
        name = Admin.adminNameData;
        priceS = Admin.adminPriceData;
        imageS = Admin.adminImageData;
        itemName.setText(name);
        price.setText(priceS);
        image.setIcon(imageS);



        CLOSE.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                customerF.dispose();
                adminF.dispose();
            }
        });
        ADDBIDButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (bidName.getText().equals("") || bidPrice.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Please Fill All Fields to add Record.");
                } else {
                    int i = parseInt(bidPrice.getText());
                    while (i < parseInt(adminPriceData)) {
                        JOptionPane.showMessageDialog(null, "please bid grater than original price");
                        break;
                    }
                    if (i > parseInt(adminPriceData)) {
                        try {
                            String sql = "insert into bid" + "(Bidder_Name,Bid)" + "values (?,?)";
                            forName("com.mysql.cj.jdbc.Driver");
                            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/intern", "root", "");
                            PreparedStatement statement = connection.prepareStatement(sql);
                            statement.setString(1, bidName.getText());

                            statement.setInt(2, i);


                            statement.executeUpdate();
                            JOptionPane.showMessageDialog(null, "ITEM ADDED SUCCESSFULLY");
                            bidName.setText("");
                            bidPrice.getX();
                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(null, ex.getMessage());
                        }
                        tableData();
                    }
                }
            }

        });
    }

            public void tableData() {
                try {
                    String a = "Select* from bid";
                    forName("com.mysql.cj.jdbc.Driver");
                    Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/intern", "root", "");
                    Statement statement = connection.createStatement();
                    ResultSet rs = statement.executeQuery(a);
                    bidDetails.setModel(buildTableModel(rs));
                } catch (Exception ex1) {
                    JOptionPane.showMessageDialog(null, ex1.getMessage());
                }
            }

            public static DefaultTableModel buildTableModel(ResultSet rs)
                    throws SQLException {
                ResultSetMetaData metaData = rs.getMetaData();
// names of columns
                Vector<String> columnNames = new Vector<>();
                int columnCount;
                columnCount = metaData.getColumnCount();
                for (int column = 1; column <= columnCount; column++) {
                    columnNames.add(metaData.getColumnName(column));
                }
// data of the table
                Vector<Vector<Object>> data = new Vector<>();
                while (rs.next()) {
                    Vector<Object> vector = new Vector<>();
                    for (int columnIndex = 1; columnIndex <= columnCount; columnIndex++) {
                        vector.add(rs.getObject(columnIndex));
                    }
                    data.add(vector);
                }
                return new DefaultTableModel(data, columnNames);
            }
    }


