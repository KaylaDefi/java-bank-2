import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.text.NumberFormat;

public class BankBalanceApp extends JFrame implements ActionListener {

    // UI components
    private final JTextField initialBalanceField = new JTextField(10);
    private final JTextField amountField = new JTextField(10);
    private final JLabel balanceLabel = new JLabel("$0.00");

    private final JButton setBalanceBtn = new JButton("Set Initial Balance");
    private final JButton depositBtn = new JButton("Deposit");
    private final JButton withdrawBtn = new JButton("Withdraw");
    private final JButton exitBtn = new JButton("Exit");

    // Model
    private BigDecimal balance = BigDecimal.ZERO;
    private final NumberFormat currency = NumberFormat.getCurrencyInstance();
    private boolean initialBalanceSet = false;

    public BankBalanceApp() {
        super("Bank Balance App");

        // Main panel (JPanel)
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: Current balance
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1;
        panel.add(new JLabel("Current Balance:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        balanceLabel.setFont(balanceLabel.getFont().deriveFont(Font.BOLD));
        panel.add(balanceLabel, gbc);

        // Row 1: Initial balance input + set button
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Set Initial Balance:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        panel.add(initialBalanceField, gbc);
        gbc.gridx = 2; gbc.gridy = 1;
        panel.add(setBalanceBtn, gbc);

        // Row 2: Amount input
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Amount:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(amountField, gbc);

        // Row 3: Action buttons
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.add(depositBtn);
        buttons.add(withdrawBtn);
        buttons.add(exitBtn);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 3;
        panel.add(buttons, gbc);

        // Wire listeners (ActionListener)
        setBalanceBtn.addActionListener(this);
        depositBtn.addActionListener(this);
        withdrawBtn.addActionListener(this);
        exitBtn.addActionListener(this);

        // Frame setup
        setContentPane(panel); // uses a JPanel
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // show final balance on close
        setSize(520, 230);
        setLocationRelativeTo(null);
        setVisible(true);

        // Confirm-on-close to show final balance
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) {
                showFinalBalanceAndExit();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) { // implements ActionListener
        Object src = e.getSource();
        try {
            if (src == setBalanceBtn) {
                BigDecimal newBal = parseMoney(initialBalanceField.getText());
                if (newBal.compareTo(BigDecimal.ZERO) < 0) {
                    warn("Initial balance cannot be negative.");
                    return;
                }
                balance = newBal;
                updateBalanceLabel();
                
                // Disable initial balance components after first use
                initialBalanceField.setEnabled(false);
                setBalanceBtn.setEnabled(false);
                initialBalanceSet = true;
                
                info("Initial balance set to " + currency.format(balance) + 
                     "\nYou can now make deposits and withdrawals.");

            } else if (src == depositBtn) {
                BigDecimal amt = parseMoney(amountField.getText());
                requirePositive(amt, "Deposit amount must be positive.");
                balance = balance.add(amt);
                updateBalanceLabel();
                info("Deposited " + currency.format(amt));

            } else if (src == withdrawBtn) {
                BigDecimal amt = parseMoney(amountField.getText());
                requirePositive(amt, "Withdrawal amount must be positive.");
                if (amt.compareTo(balance) > 0) {
                    warn("Insufficient funds. You tried to withdraw " + currency.format(amt) +
                            " but only have " + currency.format(balance) + ".");
                    return;
                }
                balance = balance.subtract(amt);
                updateBalanceLabel();
                info("Withdrew " + currency.format(amt));

            } else if (src == exitBtn) {
                showFinalBalanceAndExit();
            }
        } catch (NumberFormatException ex) {
            warn("Please enter a valid dollar amount (e.g., 125.50).");
        }
    }

    private void showFinalBalanceAndExit() {
        JOptionPane.showMessageDialog(
                this,
                "Final balance: " + currency.format(balance),
                "Exiting",
                JOptionPane.INFORMATION_MESSAGE
        );
        System.exit(0);
    }

    private void updateBalanceLabel() {
        balanceLabel.setText(currency.format(balance));
    }

    private BigDecimal parseMoney(String text) {
        // Accepts inputs like "1,000", "$100", "100.25"
        String cleaned = text.trim().replaceAll("[,$]", "");
        if (cleaned.isEmpty()) throw new NumberFormatException();
        return new BigDecimal(cleaned);
    }

    private void requirePositive(BigDecimal amt, String msg) {
        if (amt.compareTo(BigDecimal.ZERO) <= 0) throw new NumberFormatException(msg);
    }

    private void warn(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Warning", JOptionPane.WARNING_MESSAGE);
    }

    private void info(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BankBalanceApp::new);
    }
}
