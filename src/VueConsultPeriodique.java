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
 * Fenêtre de consultation d'un périodique avec design moderne
 * @author IUT,  A.Culet 
 * @version 2.0 - Design moderne
 */
public class VueConsultPeriodique extends Vue {
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtIssn;
	private JTextField txtNom;
	private JTextField txtNbParu;
	
	private JButton buttonConsult;
	private JButton buttonFermer;
	
	private Periodique _periodique;
	
	/**
	 * Create the frame.
	 */
	public VueConsultPeriodique(Controleur controleur) {
		super(controleur);
		setTitle("🔍 Consultation d'un périodique");
		setBounds(0, 0, 600, 450);
		
		contentPane = new JPanel(new BorderLayout());
		contentPane.setBackground(BACKGROUND_COLOR);
		contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
		
		this.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				getControleur().fermerVue(VueConsultPeriodique.this);
			}
		});
		
		setContentPane(contentPane);
		
		// En-tête
		JLabel titleLabel = new JLabel("🔍 Consultation d'un Périodique");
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
				getControleur().fermerVue(VueConsultPeriodique.this);
			}
		});
		buttonPanel.add(buttonFermer);
		
		contentPane.add(buttonPanel, BorderLayout.SOUTH);
	}
	
	private JPanel createMainPanel() {
		JPanel mainPanel = new JPanel(new BorderLayout());
		mainPanel.setBackground(BACKGROUND_COLOR);
		
		// Panel de recherche
		JPanel searchPanel = createSearchPanel();
		mainPanel.add(searchPanel, BorderLayout.NORTH);
		
		// Panel d'informations
		JPanel infoPanel = createInfoPanel();
		mainPanel.add(infoPanel, BorderLayout.CENTER);
		
		return mainPanel;
	}
	
	private JPanel createSearchPanel() {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		panel.setBackground(CARD_COLOR);
		panel.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(PRIMARY_COLOR, 2, true),
			new EmptyBorder(20, 20, 20, 20)
		));
		
		JLabel lblIssn = new JLabel("📰 ISSN:");
		lblIssn.setFont(FONT_BODY);
		lblIssn.setForeground(TEXT_PRIMARY);
		panel.add(lblIssn);
		
		txtIssn = new JTextField();
		txtIssn.setFont(FONT_BODY);
		txtIssn.setColumns(15);
		txtIssn.setBorder(BorderFactory.createCompoundBorder(
			new LineBorder(new Color(200, 200, 200), 1, true),
			new EmptyBorder(8, 12, 8, 12)
		));
		panel.add(txtIssn);
		
		buttonConsult = createButton("🔍 Consulter", PRIMARY_COLOR);
		buttonConsult.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String issn = txtIssn.getText();
				setPeriodique(getControleur().rechPeriodiqueConsult(issn));
			}
		});
		panel.add(buttonConsult);
		
		return panel;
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
		
		// Nom
		gbc.gridx = 0; gbc.gridy = 0;
		JLabel lblNom = createInfoLabel("📰 Nom:");
		panel.add(lblNom, gbc);
		
		gbc.gridx = 1;
		txtNom = createInfoField();
		panel.add(txtNom, gbc);
		
		// Nombre de parutions
		gbc.gridx = 0; gbc.gridy = 1;
		JLabel lblNbParu = createInfoLabel("📑 Nombre de parutions:");
		panel.add(lblNbParu, gbc);
		
		gbc.gridx = 1;
		txtNbParu = createInfoField();
		panel.add(txtNbParu, gbc);
		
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
	
	private void setPeriodique(Periodique period) {
		_periodique = period;
	}
	
	@SuppressWarnings("unused")
	private Periodique getPeriodique(Periodique period) {
		return _periodique;
	}
	
	public void alimente(Periodique periodique) {
		txtNom.setText(periodique.getNom());
		txtNbParu.setText(String.valueOf(periodique.getNbParutions()));
	}
}
