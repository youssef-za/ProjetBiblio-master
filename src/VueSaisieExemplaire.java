import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JSeparator;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.border.LineBorder;
import java.awt.FlowLayout;

/**
 * Fenêtre de saisie d'un exemplaire d'un ouvrage avec design moderne
 * @author IUT,  A.Culet 
 * @version 2.0 - Design moderne
 */
public class VueSaisieExemplaire extends Vue implements Observer {
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldIsbn;
	private JTextField textFieldTitre;
	private JTextField textFieldDateReception;
	private JTextArea textAreaInfosExemplaires;
	
	private JButton buttonRech;
	private JButton buttonEnreg;
	private JButton buttonAnnulerEnreg;
	private JButton buttonFermer;
	private JButton buttonAnnulerRech;
	
	private Ouvrage _ouvrage;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JRadioButton RadioButtonConsultable;
	private JRadioButton RadioButtonEmpruntable;
	
	/**
	 * Create the frame.
	 */
	public VueSaisieExemplaire(Controleur controleur) {
		super(controleur);
		setTitle("➕ Enregistrement d'un nouvel exemplaire");
		setBounds(0, 0, 650, 600);
		
		contentPane = new JPanel(new BorderLayout());
		contentPane.setBackground(BACKGROUND_COLOR);
		contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
		
		this.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				getControleur().fermerVue(VueSaisieExemplaire.this);
			}
		});
		
		setContentPane(contentPane);
		
		// En-tête
		JLabel titleLabel = new JLabel("➕ Nouvel Exemplaire");
		titleLabel.setFont(FONT_TITLE);
		titleLabel.setForeground(PRIMARY_COLOR);
		titleLabel.setBorder(new EmptyBorder(0, 0, 20, 0));
		contentPane.add(titleLabel, BorderLayout.NORTH);
		
		// Panel principal
		JPanel mainPanel = createMainPanel();
		contentPane.add(mainPanel, BorderLayout.CENTER);
		
		// Panel des boutons
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
		buttonPanel.setBackground(BACKGROUND_COLOR);
		
		buttonFermer = createButton("❌ Fermer", new Color(158, 158, 158));
		buttonFermer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				getControleur().fermerVue(VueSaisieExemplaire.this);
			}
		});
		buttonPanel.add(buttonFermer);
		
		contentPane.add(buttonPanel, BorderLayout.SOUTH);
	}
	
	private JPanel createMainPanel() {
		JPanel panel = new JPanel(new GridBagLayout());
		panel.setBackground(BACKGROUND_COLOR);
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);
		gbc.anchor = GridBagConstraints.WEST;
		
		// Panel de recherche
		JPanel searchPanel = createSearchPanel();
		gbc.gridx = 0; gbc.gridy = 0;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 1.0;
		panel.add(searchPanel, gbc);
		
		// Panel d'informations ouvrage
		JPanel ouvragePanel = createOuvragePanel();
		gbc.gridy = 1;
		panel.add(ouvragePanel, gbc);
		
		// Panel de saisie exemplaire
		JPanel exemplairePanel = createExemplairePanel();
		gbc.gridy = 2;
		panel.add(exemplairePanel, gbc);
		
		// Panel liste exemplaires
		JPanel listePanel = createListePanel();
		gbc.gridy = 3;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weighty = 1.0;
		panel.add(listePanel, gbc);
		
		return panel;
	}
	
	private JPanel createSearchPanel() {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		panel.setBackground(CARD_COLOR);
		panel.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(PRIMARY_COLOR, 2, true),
			new EmptyBorder(20, 20, 20, 20)
		));
		
		JLabel lblIsbn = new JLabel("📚 ISBN:");
		lblIsbn.setFont(FONT_BODY);
		lblIsbn.setForeground(TEXT_PRIMARY);
		panel.add(lblIsbn);
		
		textFieldIsbn = new JTextField();
		textFieldIsbn.setFont(FONT_BODY);
		textFieldIsbn.setColumns(15);
		textFieldIsbn.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(new Color(200, 200, 200), 1, true),
			new EmptyBorder(8, 12, 8, 12)
		));
		panel.add(textFieldIsbn);
		
		buttonRech = createButton("🔍 Rechercher", PRIMARY_COLOR);
		buttonRech.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String isbn = textFieldIsbn.getText();
				setOuvrage(getControleur().rechOuvrage(isbn));
			}
		});
		panel.add(buttonRech);
		
		buttonAnnulerRech = createButton("❌ Annuler", new Color(158, 158, 158));
		buttonAnnulerRech.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				getControleur().fermerVue(VueSaisieExemplaire.this);
			}
		});
		panel.add(buttonAnnulerRech);
		
		return panel;
	}
	
	private JPanel createOuvragePanel() {
		JPanel panel = new JPanel(new GridBagLayout());
		panel.setBackground(CARD_COLOR);
		panel.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(PRIMARY_COLOR, 2, true),
			new EmptyBorder(20, 20, 20, 20)
		));
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.anchor = GridBagConstraints.WEST;
		
		gbc.gridx = 0; gbc.gridy = 0;
		JLabel lblTitre = createLabel("📖 Titre:");
		panel.add(lblTitre, gbc);
		
		gbc.gridx = 1;
		textFieldTitre = createInfoField();
		panel.add(textFieldTitre, gbc);
		
		return panel;
	}
	
	private JPanel createExemplairePanel() {
		JPanel panel = new JPanel(new GridBagLayout());
		panel.setBackground(CARD_COLOR);
		panel.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(PRIMARY_COLOR, 2, true),
			new EmptyBorder(20, 20, 20, 20)
		));
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.anchor = GridBagConstraints.WEST;
		
		// Date réception
		gbc.gridx = 0; gbc.gridy = 0;
		JLabel lblDate = createLabel("📅 Date réception (MM/AAAA):");
		panel.add(lblDate, gbc);
		
		gbc.gridx = 1;
		textFieldDateReception = createTextField();
		textFieldDateReception.setEditable(false);
		textFieldDateReception.setColumns(12);
		panel.add(textFieldDateReception, gbc);
		
		// Statut
		gbc.gridx = 0; gbc.gridy = 1;
		JLabel lblStatut = createLabel("📌 Statut:");
		panel.add(lblStatut, gbc);
		
		gbc.gridx = 1;
		JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
		radioPanel.setBackground(CARD_COLOR);
		
		RadioButtonEmpruntable = new JRadioButton("✅ Empruntable");
		RadioButtonEmpruntable.setFont(FONT_BODY);
		RadioButtonEmpruntable.setSelected(true);
		RadioButtonEmpruntable.setBackground(CARD_COLOR);
		buttonGroup.add(RadioButtonEmpruntable);
		radioPanel.add(RadioButtonEmpruntable);
		
		RadioButtonConsultable = new JRadioButton("📖 En consultation");
		RadioButtonConsultable.setFont(FONT_BODY);
		RadioButtonConsultable.setBackground(CARD_COLOR);
		buttonGroup.add(RadioButtonConsultable);
		radioPanel.add(RadioButtonConsultable);
		
		panel.add(radioPanel, gbc);
		
		// Boutons
		gbc.gridx = 2;
		gbc.gridy = 0;
		gbc.gridheight = 2;
		JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
		btnPanel.setBackground(CARD_COLOR);
		
		buttonEnreg = createButton("💾 Enregistrer", PRIMARY_COLOR);
		buttonEnreg.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String dateReception = textFieldDateReception.getText();
				String statut = RadioButtonConsultable.isSelected() ? "consultable" : "empruntable";
				getControleur().nouvExemplaire(getOuvrage(), dateReception, statut);
			}
		});
		btnPanel.add(buttonEnreg);
		
		buttonAnnulerEnreg = createButton("❌ Annuler", new Color(158, 158, 158));
		buttonAnnulerEnreg.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				getControleur().fermerVue(VueSaisieExemplaire.this);
			}
		});
		btnPanel.add(buttonAnnulerEnreg);
		
		panel.add(btnPanel, gbc);
		
		return panel;
	}
	
	private JPanel createListePanel() {
		JPanel panel = new JPanel(new BorderLayout());
		panel.setBackground(CARD_COLOR);
		panel.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(PRIMARY_COLOR, 2, true),
			new EmptyBorder(20, 20, 20, 20)
		));
		
		JLabel lblExemplaires = new JLabel("📚 Liste des Exemplaires");
		lblExemplaires.setFont(FONT_HEADING);
		lblExemplaires.setForeground(PRIMARY_COLOR);
		lblExemplaires.setBorder(new EmptyBorder(0, 0, 10, 0));
		panel.add(lblExemplaires, BorderLayout.NORTH);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(new Color(200, 200, 200), 1, true),
			new EmptyBorder(5, 5, 5, 5)
		));
		
		textAreaInfosExemplaires = new JTextArea();
		textAreaInfosExemplaires.setEditable(false);
		textAreaInfosExemplaires.setFont(FONT_BODY);
		textAreaInfosExemplaires.setBackground(new Color(248, 248, 248));
		scrollPane.setViewportView(textAreaInfosExemplaires);
		
		panel.add(scrollPane, BorderLayout.CENTER);
		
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
	
	private JTextField createInfoField() {
		JTextField field = new JTextField();
		field.setEditable(false);
		field.setFont(FONT_BODY);
		field.setBackground(new Color(248, 248, 248));
		field.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(new Color(200, 200, 200), 1, true),
			new EmptyBorder(8, 12, 8, 12)
		));
		field.setPreferredSize(new java.awt.Dimension(300, 35));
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
	
	private Ouvrage getOuvrage() {
		return _ouvrage;
	}
	
	private void setOuvrage(Ouvrage ouvrage) {
		_ouvrage = ouvrage;
	}
	
	public void alimente(Ouvrage ouv) {
		textFieldTitre.setText(ouv.getTitre());
		textAreaInfosExemplaires.setText("");
		for (Exemplaire exemplaire : ouv.getExemplaires()) {
			textAreaInfosExemplaires.append("Numéro " + String.valueOf(exemplaire.getNumero())
					+ " : " + exemplaire.libStatut() + "\n");
		}
	}
	
	public void update(Observable obs, Object arg) {
		this.alimente(this.getOuvrage());
		this.repaint();
	}
	
	public void setEtat(int etat) {
		switch (etat) {
		case initiale: {
			buttonRech.setEnabled(true);
			buttonEnreg.setEnabled(false);
			buttonAnnulerEnreg.setEnabled(false);
			buttonFermer.setEnabled(false);
			break;
		}
		case inter1: {
			buttonRech.setEnabled(false);
			buttonAnnulerRech.setEnabled(false);
			buttonEnreg.setEnabled(true);
			buttonAnnulerEnreg.setEnabled(true);
			buttonFermer.setEnabled(true);
			textFieldIsbn.setEditable(false);
			textFieldDateReception.setEditable(true);
			break;
		}
		case finale: {
			buttonRech.setEnabled(false);
			buttonEnreg.setEnabled(false);
			buttonAnnulerEnreg.setEnabled(false);
			buttonFermer.setEnabled(true);
			break;
		}
		}
	}
}
