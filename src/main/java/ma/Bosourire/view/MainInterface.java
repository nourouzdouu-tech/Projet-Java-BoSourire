package ma.Bosourire.view;
import javax.swing.*;
import java.awt.*;

public class MainInterface {
    public static void main(String[] args) {
        // Créer la fenêtre principale
        JFrame frame = new JFrame("BôSourire");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());

        // Panel principal
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(245, 245, 245));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Titre
        JLabel titleLabel = new JLabel("BôSourire", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Icône
        JLabel iconLabel = new JLabel();
        ImageIcon icon = new ImageIcon("tooth_icon.png"); // Remplacez par votre image
        Image scaledIcon = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        iconLabel.setIcon(new ImageIcon(scaledIcon));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Boutons
        JButton dentisteButton = new JButton("Dentiste");
        JButton secretaireButton = new JButton("Secrétaire");

        // Styles des boutons
        dentisteButton.setBackground(new Color(90, 118, 132));
        dentisteButton.setForeground(Color.WHITE);
        secretaireButton.setBackground(new Color(90, 118, 132));
        secretaireButton.setForeground(Color.WHITE);

        // Ajout des actions
        dentisteButton.addActionListener(e -> {
            System.out.println("Redirection vers l'interface Dentiste...");
            // Lancer l'interface dentiste
        });

        secretaireButton.addActionListener(e -> {
            System.out.println("Redirection vers l'interface Secrétaire...");
            // Lancer l'interface secrétaire
        });

        // Ajout au panel principal
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20))); // Espacement
        mainPanel.add(iconLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(dentisteButton);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(secretaireButton);

        // Ajout à la fenêtre
        frame.add(mainPanel, BorderLayout.CENTER);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

