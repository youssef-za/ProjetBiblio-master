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
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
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
 * Fenêtre de consultation d'un ouvrage avec design moderne
 * @author IUT,  A.Culet 
 * @version 2.0 - Design moderne
 */
public class VueConsultOuvrage extends Vue {
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextArea textAreaExemplaire;
	private JTextField txtIsbn;
	private JTextField txtTitre;
	private JTextField txtAuteur;
	private JTextField txtEditeur;
	private JTextField txtEdition;
	
	private JButton buttonConsult;
	private JButton buttonFermer;
	
	private Ouvrage _ouvrage;
	
	/**
	 * Create the frame.
	 */
	public VueConsultOuvrage(Controleur controleur) {
		super(controleur);
		setTitle("🔍 Consultation d'un ouvrage");
		setBounds(0, 0, 650, 600);
		
		contentPane = new JPanel(new BorderLayout());
		contentPane.setBackground(BACKGROUND_COLOR);
		contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
		
		this.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				getControleur().fermerVue(VueConsultOuvrage.this);
			}
		});
		
		setContentPane(contentPane);
		
		// En-tête
		JLabel titleLabel = new JLabel("🔍 Consultation d'un Ouvrage");
		titleLabel.setFont(FONT_TITLE);
		titleLabel.setForeground(PRIMARY_COLOR);
		titleLabel.setBorder(new EmptyBorder(0, 0, 20, 0));
		contentPane.add(titleLabel, BorderLayout.NORTH);
		
		// Panel de recherche
		JPanel searchPanel = createSearchPanel();
		contentPane.add(searchPanel, BorderLayout.CENTER);
		
		// Panel des boutons
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
		buttonPanel.setBackground(BACKGROUND_COLOR);
		
		buttonFermer = createButton("❌ Fermer", new Color(158, 158, 158));
		buttonFermer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				getControleur().fermerVue(VueConsultOuvrage.this);
			}
		});
		buttonPanel.add(buttonFermer);
		
		contentPane.add(buttonPanel, BorderLayout.SOUTH);
	}
	
	private JPanel createSearchPanel() {
		JPanel mainPanel = new JPanel(new BorderLayout());
		mainPanel.setBackground(BACKGROUND_COLOR);
		
		// Panel de recherche ISBN
		JPanel searchBoxPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		searchBoxPanel.setBackground(CARD_COLOR);
		searchBoxPanel.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(PRIMARY_COLOR, 2, true),
			new EmptyBorder(20, 20, 20, 20)
		));
		
		JLabel lblIsbn = new JLabel("📚 ISBN:");
		lblIsbn.setFont(FONT_BODY);
		lblIsbn.setForeground(TEXT_PRIMARY);
		searchBoxPanel.add(lblIsbn);
		
		txtIsbn = new JTextField();
		txtIsbn.setFont(FONT_BODY);
		txtIsbn.setColumns(15);
		txtIsbn.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(new Color(200, 200, 200), 1, true),
			new EmptyBorder(8, 12, 8, 12)
		));
		searchBoxPanel.add(txtIsbn);
		
		buttonConsult = createButton("🔍 Consulter", PRIMARY_COLOR);
		buttonConsult.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String isbn = txtIsbn.getText();
				setOuvrage(getControleur().rechOuvrageConsult(isbn));
			}
		});
		searchBoxPanel.add(buttonConsult);
		
		mainPanel.add(searchBoxPanel, BorderLayout.NORTH);
		
		// Panel d'informations
		JPanel infoPanel = createInfoPanel();
		mainPanel.add(infoPanel, BorderLayout.CENTER);
		
		return mainPanel;
	}
	
	private JPanel createInfoPanel() {
		JPanel panel = new JPanel(new GridBagLayout());
		panel.setBackground(CARD_COLOR);
		panel.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(PRIMARY_COLOR, 2, true),
			new EmptyBorder(25, 25, 25, 25)
		));
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(12, 12, 12, 12);
		gbc.anchor = GridBagConstraints.WEST;
		
		// Titre
		gbc.gridx = 0; gbc.gridy = 0;
		JLabel lblTitre = createInfoLabel("📖 Titre:");
		panel.add(lblTitre, gbc);
		
		gbc.gridx = 1;
		txtTitre = createInfoField();
		panel.add(txtTitre, gbc);
		
		// Auteur
		gbc.gridx = 0; gbc.gridy = 1;
		JLabel lblAuteur = createInfoLabel("👤 Auteur:");
		panel.add(lblAuteur, gbc);
		
		gbc.gridx = 1;
		txtAuteur = createInfoField();
		panel.add(txtAuteur, gbc);
		
		// Éditeur
		gbc.gridx = 0; gbc.gridy = 2;
		JLabel lblEditeur = createInfoLabel("🏢 Éditeur:");
		panel.add(lblEditeur, gbc);
		
		gbc.gridx = 1;
		txtEditeur = createInfoField();
		panel.add(txtEditeur, gbc);
		
		// Date
		gbc.gridx = 0; gbc.gridy = 3;
		JLabel lblDate = createInfoLabel("📅 Date d'édition:");
		panel.add(lblDate, gbc);
		
		gbc.gridx = 1;
		txtEdition = createInfoField();
		panel.add(txtEdition, gbc);
		
		// Exemplaires
		gbc.gridx = 0; gbc.gridy = 4;
		gbc.anchor = GridBagConstraints.NORTHWEST;
		JLabel lblExemplaire = createInfoLabel("📚 Exemplaires:");
		panel.add(lblExemplaire, gbc);
		
		gbc.gridx = 1;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx = 1.0;
		gbc.weighty = 1.0;
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(new Color(200, 200, 200), 1, true),
			new EmptyBorder(5, 5, 5, 5)
		));
		textAreaExemplaire = new JTextArea();
		textAreaExemplaire.setEditable(false);
		textAreaExemplaire.setFont(FONT_BODY);
		textAreaExemplaire.setBackground(new Color(248, 248, 248));
		scrollPane.setViewportView(textAreaExemplaire);
		scrollPane.setPreferredSize(new java.awt.Dimension(0, 150));
		panel.add(scrollPane, gbc);
		
		return panel;
	}
	
	private JLabel createInfoLabel(String text) {
		JLabel label = new JLabel(text);
		label.setFont(FONT_BODY);
		label.setForeground(TEXT_PRIMARY);
		return label;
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
	
	private void setOuvrage(Ouvrage ouvrage) {
		_ouvrage = ouvrage;
	}
	
	@SuppressWarnings("unused")
	private Ouvrage getOuvrage(Ouvrage ouvrage) {
		return _ouvrage;
	}

	public void alimente(Ouvrage ouv) {
		txtTitre.setText(ouv.getTitre());
		txtAuteur.setText(ouv.getAuteur().getNomAut() + " " + ouv.getAuteur().getPrenomAut());
		txtEditeur.setText(ouv.getEditeur());
		txtEdition.setText(ESDate.ecrireDate(ouv.getDateEdition()));
		textAreaExemplaire.setText("");
		for (Exemplaire exemplaire : ouv.getExemplaires()) {
			textAreaExemplaire.append("Numéro " + String.valueOf(exemplaire.getNumero())
					+ " : " + exemplaire.libStatut() + "\n");
		}
	}
}
