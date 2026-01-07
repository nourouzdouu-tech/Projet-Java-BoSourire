package ma.Bosourire.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginView extends JFrame {
    // Composants Swing
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginView() {
        // Configuration de la fenêtre principale
        setTitle("Connexion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel pour l'icône et les champs de saisie
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        // Ajout de l'icône
        JLabel iconLabel = new JLabel(new ImageIcon("resources/dentist_icon.png"));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(iconLabel);

        // Email
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        JLabel emailLabel = new JLabel("Email");
        mainPanel.add(emailLabel);
        emailField = new JTextField();
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        mainPanel.add(emailField);

        // Mot de passe
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        JLabel passwordLabel = new JLabel("Password");
        mainPanel.add(passwordLabel);
        passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        mainPanel.add(passwordField);

        // Bouton de connexion
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        loginButton = new JButton("Log In");
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(loginButton);

        // Ajout du panel principal
        add(mainPanel, BorderLayout.CENTER);

        // Listener pour le bouton de connexion
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String email = emailField.getText();
                String password = new String(passwordField.getPassword());
                if (validateLogin(email, password)) {
                    JOptionPane.showMessageDialog(LoginView.this, "Connexion réussie !");
                    // Ouvrir la prochaine interface
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(LoginView.this, "Email ou mot de passe incorrect.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    // Méthode pour valider les identifiants
    private boolean validateLogin(String email, String password) {
        // Simulation d'un utilisateur valide
        String validEmail = "dentiste@example.com";
        String validPassword = "123456";

        return email.equals(validEmail) && password.equals(validPassword);
    }

    // Méthode principale pour tester l'interface
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginView loginView = new LoginView();
            loginView.setVisible(true);
        });
    }
}

