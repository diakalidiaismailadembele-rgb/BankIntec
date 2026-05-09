package View;

import javax.swing.*;
import java.awt.*;

public class PersonneFrom {
    public static void main(String[] args) {
        // 1. Création de la fenêtre
        JFrame jf = new JFrame("Formulaire d'Enregistrement");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 2. Création des composants avec des noms clairs
        JLabel lblId = new JLabel("ID :");
        JTextField txtId = new JTextField();

        JLabel lblNom = new JLabel("Nom :");
        JTextField txtNom = new JTextField();

        JLabel lblPrenom = new JLabel("Prénom :");
        JTextField txtPrenom = new JTextField();

        JLabel lblAge = new JLabel("Âge :");
        JTextField txtAge = new JTextField();

        JLabel lblAdresse = new JLabel("Adresse :");
        JTextField txtAdresse = new JTextField();

        JLabel lblPhone = new JLabel("Téléphone :");
        JTextField txtPhone = new JTextField();

        JLabel lblDateNaiss = new JLabel("Date de Naissance :");
        JTextField txtDateNaiss = new JTextField();

        JLabel lblCreateDate = new JLabel("Date Création :");
        JTextField txtCreateDate = new JTextField();

        JLabel lblUpdateDate = new JLabel("Date Mise à jour :");
        JTextField txtUpdateDate = new JTextField();

        JButton btnSave = new JButton("Enregistrer");

        // 3. Mise en page (Layout)
        jf.setLayout(new GridLayout(10, 2, 10, 10));
        // Ajout de marges intérieures (Padding)
        ((JPanel)jf.getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 4. Ajout des composants au conteneur
        jf.add(lblId);         jf.add(txtId);
        jf.add(lblNom);        jf.add(txtNom);
        jf.add(lblPrenom);     jf.add(txtPrenom);
        jf.add(lblAge);        jf.add(txtAge);
        jf.add(lblAdresse);    jf.add(txtAdresse);
        jf.add(lblPhone);      jf.add(txtPhone);
        jf.add(lblDateNaiss);  jf.add(txtDateNaiss);
        jf.add(lblCreateDate); jf.add(txtCreateDate);
        jf.add(lblUpdateDate); jf.add(txtUpdateDate);

        jf.add(new JLabel("")); // Cellule vide pour l'alignement
        jf.add(btnSave);

        // --- SECTION AJOUTÉE : GESTION DU CLIC ---
        btnSave.addActionListener(e -> {
            // On récupère le contenu des champs
            String id = txtId.getText();
            String nom = txtNom.getText();
            String prenom = txtPrenom.getText();

            // Vérification simple (exemple sur le nom)
            if (nom.isEmpty()) {
                JOptionPane.showMessageDialog(jf, "Veuillez saisir au moins un nom.", "Champ vide", JOptionPane.WARNING_MESSAGE);
            } else {
                // Ici, on simule l'enregistrement (affichage console)
                System.out.println("--- Nouvelle Personne Enregistrée ---");
                System.out.println("ID: " + id);
                System.out.println("Nom complet: " + nom + " " + prenom);
                System.out.println("-------------------------------------");

                // Message de succès
                JOptionPane.showMessageDialog(jf, "Données de " + nom + " enregistrées avec succès !");
            }
        });
        // -----------------------------------------

        // 5. Finalisation de la fenêtre
        jf.pack();
        jf.setLocationRelativeTo(null);
        jf.setVisible(true);
    }
}