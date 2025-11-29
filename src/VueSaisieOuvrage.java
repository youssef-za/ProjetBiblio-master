import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.HashMap;
import java.util.HashSet;
import javax.swing.SwingConstants;
import javax.swing.JComboBox;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.border.TitledBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;

/**
 * Fenêtre de saisie d'un ouvrage avec design moderne
 * @author IUT,  A.Culet 
 * @version 2.0 - Design moderne
 */
public class VueSaisieOuvrage extends Vue {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldIsbn;
	private JTextField textFieldTitre;
	private JTextField textFieldDate;
	private JTextField textFieldEditeur;
	
	private JButton buttonEnreg;
	private JButton buttonAnnuler;
	private JButton buttonAjouterMot;
	private JButton buttonRetirerMot;
	
	private JComboBox<String> comboBoxAuteur;
	private JComboBox<String> comboBoxMotCle;
	private JComboBox<String> comboBoxMotCleChoisis;
	
	/**
	 * Create the frame.
	 */
	public VueSaisieOuvrage(Controleur controleur) {
		super(controleur);
		setTitle("➕ Enregistrement d'un nouvel ouvrage");
		setBounds(0, 0, 700, 650);
		
		contentPane = new JPanel(new BorderLayout());
		contentPane.setBackground(BACKGROUND_COLOR);
		contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
		
		this.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				getControleur().fermerVue(VueSaisieOuvrage.this);
			}
		});
		
		setContentPane(contentPane);
		
		// En-tête
		JLabel titleLabel = new JLabel("➕ Nouvel Ouvrage");
		titleLabel.setFont(FONT_TITLE);
		titleLabel.setForeground(PRIMARY_COLOR);
		titleLabel.setBorder(new EmptyBorder(0, 0, 20, 0));
		contentPane.add(titleLabel, BorderLayout.NORTH);
		
		// Panel principal avec formulaire
		JPanel formPanel = createFormPanel();
		contentPane.add(formPanel, BorderLayout.CENTER);
		
		// Panel des boutons
		JPanel buttonPanel = createButtonPanel();
		contentPane.add(buttonPanel, BorderLayout.SOUTH);
	}
	
	private JPanel createFormPanel() {
		JPanel panel = new JPanel(new GridBagLayout());
		panel.setBackground(CARD_COLOR);
		panel.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(PRIMARY_COLOR, 2, true),
			new EmptyBorder(25, 25, 25, 25)
		));
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);
		gbc.anchor = GridBagConstraints.WEST;
		
		// ISBN
		gbc.gridx = 0; gbc.gridy = 0;
		JLabel lblIsbn = createLabel("📚 Numéro ISBN *");
		panel.add(lblIsbn, gbc);
		
		gbc.gridx = 1;
		textFieldIsbn = createTextField();
		textFieldIsbn.setColumns(15);
		panel.add(textFieldIsbn, gbc);
		
		// Titre
		gbc.gridx = 0; gbc.gridy = 1;
		JLabel lblTitre = createLabel("📖 Titre *");
		panel.add(lblTitre, gbc);
		
		gbc.gridx = 1;
		textFieldTitre = createTextField();
		textFieldTitre.setColumns(20);
		panel.add(textFieldTitre, gbc);
		
		// Auteur
		gbc.gridx = 0; gbc.gridy = 2;
		JLabel lblAuteur = createLabel("👤 Auteur *");
		panel.add(lblAuteur, gbc);
		
		gbc.gridx = 1;
		comboBoxAuteur = new JComboBox<String>();
		comboBoxAuteur.setEditable(true);
		comboBoxAuteur.setFont(FONT_BODY);
		comboBoxAuteur.setPreferredSize(new java.awt.Dimension(300, 30));
		panel.add(comboBoxAuteur, gbc);
		
		// Éditeur
		gbc.gridx = 0; gbc.gridy = 3;
		JLabel lblEditeur = createLabel("🏢 Éditeur *");
		panel.add(lblEditeur, gbc);
		
		gbc.gridx = 1;
		textFieldEditeur = createTextField();
		textFieldEditeur.setColumns(20);
		panel.add(textFieldEditeur, gbc);
		
		// Date
		gbc.gridx = 0; gbc.gridy = 4;
		JLabel lblDate = createLabel("📅 Date édition (MM/AAAA) *");
		panel.add(lblDate, gbc);
		
		gbc.gridx = 1;
		textFieldDate = createTextField();
		textFieldDate.setColumns(12);
		panel.add(textFieldDate, gbc);
		
		// Mots-clés disponibles
		gbc.gridx = 0; gbc.gridy = 5;
		JLabel lblMotsDispo = createLabel("🏷️ Mots-clés disponibles");
		panel.add(lblMotsDispo, gbc);
		
		gbc.gridx = 1;
		comboBoxMotCle = new JComboBox<String>();
		comboBoxMotCle.setFont(FONT_BODY);
		comboBoxMotCle.setPreferredSize(new java.awt.Dimension(300, 30));
		panel.add(comboBoxMotCle, gbc);
		
		gbc.gridx = 2;
		buttonAjouterMot = createActionButton("➡️ Ajouter", ACCENT_COLOR);
		buttonAjouterMot.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				buttonRetirerMot.setEnabled(true);
				String mot = (String) comboBoxMotCle.getSelectedItem();
				if (mot != null) {
					comboBoxMotCleChoisis.addItem(mot);
					comboBoxMotCle.removeItem(mot);
					if (comboBoxMotCleChoisis.getItemCount() != 0) 
						buttonRetirerMot.setEnabled(true);
				}
			}
		});
		panel.add(buttonAjouterMot, gbc);
		
		// Mots-clés choisis
		gbc.gridx = 0; gbc.gridy = 6;
		JLabel lblMotsChoisis = createLabel("✅ Mots-clés choisis");
		panel.add(lblMotsChoisis, gbc);
		
		gbc.gridx = 1;
		comboBoxMotCleChoisis = new JComboBox<String>();
		comboBoxMotCleChoisis.setFont(FONT_BODY);
		comboBoxMotCleChoisis.setPreferredSize(new java.awt.Dimension(300, 30));
		panel.add(comboBoxMotCleChoisis, gbc);
		
		gbc.gridx = 2;
		buttonRetirerMot = createActionButton("⬅️ Retirer", new Color(244, 67, 54));
		buttonRetirerMot.setEnabled(false);
		buttonRetirerMot.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String mot = (String) comboBoxMotCleChoisis.getSelectedItem();
				if (mot != null) {
					comboBoxMotCleChoisis.removeItem(mot);
					comboBoxMotCle.addItem(mot);
					if (comboBoxMotCleChoisis.getItemCount() == 0)
						buttonRetirerMot.setEnabled(false);
				}
			}
		});
		panel.add(buttonRetirerMot, gbc);
		
		return panel;
	}
	
	private JPanel createButtonPanel() {
		JPanel panel = new JPanel(new java.awt.FlowLayout(FlowLayout.RIGHT, 15, 15));
		panel.setBackground(BACKGROUND_COLOR);
		
		buttonAnnuler = createButton("❌ Annuler", new Color(158, 158, 158));
		buttonAnnuler.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				getControleur().fermerVue(VueSaisieOuvrage.this);
			}
		});
		panel.add(buttonAnnuler);
		
		buttonEnreg = createButton("💾 Enregistrer", PRIMARY_COLOR);
		buttonEnreg.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String isbn = textFieldIsbn.getText();
				String titre = textFieldTitre.getText();
				String auteur = (String) comboBoxAuteur.getSelectedItem();
				String editeur = textFieldEditeur.getText();
				String dateEdition = textFieldDate.getText();
				HashSet<String> motCle = new HashSet<String>();
				for (int i = 0; i < comboBoxMotCleChoisis.getItemCount(); i++) {
					motCle.add((String) comboBoxMotCleChoisis.getItemAt(i));
				}
				getControleur().nouvOuvrage(isbn, titre, auteur, editeur, dateEdition, motCle);
			}
		});
		panel.add(buttonEnreg);
		
		return panel;
	}
	
	private JLabel createLabel(String text) {
		JLabel label = new JLabel(text);
		label.setFont(FONT_BODY);
		label.setForeground(TEXT_PRIMARY);
		return label;
	}
	
	private JTextField createTextField() {
		JTextField field = new JTextField();
		field.setFont(FONT_BODY);
		field.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(new Color(200, 200, 200), 1, true),
			new EmptyBorder(8, 12, 8, 12)
		));
		field.setPreferredSize(new java.awt.Dimension(0, 35));
		return field;
	}
	
	private JButton createButton(String text, Color bgColor) {
		JButton button = new JButton(text);
		button.setFont(FONT_BUTTON);
		button.setForeground(Color.WHITE);
		button.setBackground(bgColor);
		button.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));
		button.setFocusPainted(false);
		button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
		return button;
	}
	
	private JButton createActionButton(String text, Color bgColor) {
		JButton button = createButton(text, bgColor);
		button.setPreferredSize(new java.awt.Dimension(120, 35));
		return button;
	}
	
	public void alimente(HashMap<String, Auteur> _auteurs, HashMap<String, MotCle> _motsCles) {
		for (String nom : _auteurs.keySet()) {
			comboBoxAuteur.addItem(nom);
		}
		for (String mot : _motsCles.keySet()) {
			comboBoxMotCle.addItem(mot);
		}
	}
	
	public void setEtat(int etat) {
		switch (etat) {
		case initiale: {
			buttonEnreg.setEnabled(true);
			buttonAnnuler.setEnabled(true);
			break;
		}
		}
	}
}
