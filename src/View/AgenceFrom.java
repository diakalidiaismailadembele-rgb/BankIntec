package View;

import javax.swing.*;
import java.awt.*;

public class AgenceFrom {
    public static void main(String[] args) {
        // 1. Création de la fenêtre
        JFrame jf = new JFrame("Formulaire d'Enregistrement");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 2. Création des composants avec des noms cohérents
        JLabel lblAgence = new JLabel("Agence :");
        JTextField txtAgence = new JTextField();

        JLabel lblNom = new JLabel("Nom :");
        JTextField txtNom = new JTextField();

        JLabel lblAdresse = new JLabel("Adresse :");
        JTextField txtAdresse = new JTextField();

        JLabel lblContact = new JLabel("Contact :");
        JTextField txtContact = new JTextField();

        JLabel lblEmail = new JLabel("Email :");
        JTextField txtEmail = new JTextField();

        JLabel lblNbPersonne = new JLabel("Nombre De Personne :");
        JTextField txtNbPersonne = new JTextField();

        JButton btnListe = new JButton("Liste");
        JButton btnSave = new JButton("Enregistrer");
        JButton btnSupprimer = new JButton("Supprimer");

        // 3. Mise en page principale (6 lignes pour les champs, 1 ligne pour les boutons)
        jf.setLayout(new GridLayout(7, 2, 10, 10));
        ((JPanel)jf.getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 4. Ajout des champs au conteneur principal
        jf.add(lblAgence);     jf.add(txtAgence);
        jf.add(lblNom);        jf.add(txtNom);
        jf.add(lblAdresse);    jf.add(txtAdresse);
        jf.add(lblContact);    jf.add(txtContact);
        jf.add(lblEmail);      jf.add(txtEmail);
        jf.add(lblNbPersonne); jf.add(txtNbPersonne);

        // --- LA SOLUTION POUR LES BOUTONS SUR LA MÊME LIGNE ---
        // On crée un panneau horizontal (FlowLayout) pour regrouper les boutons
        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panelBoutons.add(btnListe);
        panelBoutons.add(btnSave);
        panelBoutons.add(btnSupprimer);

        // On ajoute une cellule vide à gauche et le panneau de boutons à droite dans le GridLayout
        jf.add(new JLabel(""));
        jf.add(panelBoutons);
        // -----------------------------------------------------

        // 5. GESTION DU CLIC (Mise à jour avec les nouvelles variables)
        btnSave.addActionListener(e -> {
            String agence = txtAgence.getText();
            String nom = txtNom.getText();

            if (agence.isEmpty()) {
                JOptionPane.showMessageDialog(jf, "Veuillez saisir le nom de l'agence.", "Champ vide", JOptionPane.WARNING_MESSAGE);
            } else {
                System.out.println("--- Nouvelle Agence Enregistrée ---");
                System.out.println("Agence: " + agence);
                System.out.println("Nom: " + nom);
                System.out.println("-------------------------------------");

                JOptionPane.showMessageDialog(jf, "Données de l'agence \"" + agence + "\" enregistrées avec succès !");
            }
        });

        // 6. Finalisation de la fenêtre
        jf.pack();
        jf.setLocationRelativeTo(null);
        jf.setVisible(true);
    }
}