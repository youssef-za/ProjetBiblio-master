import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JPanel;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JMenu;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.border.EmptyBorder;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JLabel;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;

/**
 * Fenêtre principale de l'application Bibliothèque avec le menu moderne
 * @author IUT,  A.Culet 
 * @version 2.0 - Design moderne
 */
public class VueMenuBiblio extends Vue {
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel mainPanel;
	
	// ************************************************************************************************************
	// Constructeur
	// ************************************************************************************************************
	public VueMenuBiblio(Controleur controleur) {
		super(controleur);
		setTitle("📚 Gestion de Bibliothèque - Système Moderne");
		setBounds(100, 100, 900, 700);
		
		// Configuration de la fenêtre
		this.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				getControleur().fermerVue(VueMenuBiblio.this);
			}
		});
		
		// Panel principal avec layout moderne
		contentPane = new JPanel(new BorderLayout());
		contentPane.setBackground(BACKGROUND_COLOR);
		contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
		setContentPane(contentPane);
		
		// En-tête moderne
		JPanel headerPanel = createHeaderPanel();
		contentPane.add(headerPanel, BorderLayout.NORTH);
		
		// Panel principal avec les boutons
		mainPanel = new JPanel(new GridBagLayout());
		mainPanel.setBackground(BACKGROUND_COLOR);
		mainPanel.setBorder(new EmptyBorder(30, 30, 30, 30));
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(15, 15, 15, 15);
		gbc.fill = GridBagConstraints.BOTH;
		
		// Section Ouvrages
		gbc.gridx = 0; gbc.gridy = 0;
		gbc.gridwidth = 2;
		mainPanel.add(createSectionTitle("📖 Gestion des Ouvrages"), gbc);
		
		gbc.gridwidth = 1;
		gbc.gridy = 1;
		mainPanel.add(createModernButton("➕ Nouvel Ouvrage", "Ajouter un nouvel ouvrage à la bibliothèque", 
			e -> getControleur().saisirOuvrage()), gbc);
		
		gbc.gridx = 1;
		mainPanel.add(createModernButton("📄 Nouvel Exemplaire", "Enregistrer un nouvel exemplaire", 
			e -> getControleur().saisirExemplaire()), gbc);
		
		gbc.gridx = 0; gbc.gridy = 2;
		gbc.gridwidth = 2;
		mainPanel.add(createModernButton("🔍 Consultation Ouvrage", "Consulter les informations d'un ouvrage", 
			e -> getControleur().ConsultOuvrage()), gbc);
		
		// Section Périodiques
		gbc.gridy = 3;
		mainPanel.add(createSectionTitle("📰 Gestion des Périodiques"), gbc);
		
		gbc.gridwidth = 1;
		gbc.gridy = 4;
		gbc.gridx = 0;
		mainPanel.add(createModernButton("➕ Nouveau Périodique", "Ajouter un nouveau périodique", 
			e -> getControleur().saisirPeriodique()), gbc);
		
		gbc.gridx = 1;
		mainPanel.add(createModernButton("📑 Nouvelle Parution", "Enregistrer une nouvelle parution", 
			e -> getControleur().saisirParution()), gbc);
		
		gbc.gridx = 0; gbc.gridy = 5;
		gbc.gridwidth = 2;
		mainPanel.add(createModernButton("🔍 Consultation Périodique", "Consulter les informations d'un périodique", 
			e -> getControleur().consultPeriod()), gbc);
		
		// Section Recherche
		gbc.gridy = 6;
		mainPanel.add(createSectionTitle("🔎 Recherche"), gbc);
		
		gbc.gridwidth = 1;
		gbc.gridy = 7;
		gbc.gridx = 0;
		mainPanel.add(createModernButton("👤 Recherche par Auteur", "Rechercher des documents par auteur", 
			e -> getControleur().rechercheAuteur()), gbc);
		
		gbc.gridx = 1;
		mainPanel.add(createModernButton("🏷️ Recherche par Mot-clé", "Rechercher des documents par mot-clé", 
			e -> getControleur().rechercheMotCle()), gbc);
		
		contentPane.add(mainPanel, BorderLayout.CENTER);
		
		// Menu bar moderne
		JMenuBar menuBar = createModernMenuBar();
		setJMenuBar(menuBar);
	}
	
	private JPanel createHeaderPanel() {
		JPanel header = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Graphics2D g2d = (Graphics2D) g;
				GradientPaint gradient = new GradientPaint(
					0, 0, PRIMARY_COLOR,
					getWidth(), 0, SECONDARY_COLOR
				);
				g2d.setPaint(gradient);
				g2d.fillRect(0, 0, getWidth(), getHeight());
			}
		};
		header.setLayout(new BorderLayout());
		header.setPreferredSize(new Dimension(0, 120));
		header.setBorder(new EmptyBorder(20, 30, 20, 30));
		
		JLabel titleLabel = new JLabel("📚 Système de Gestion de Bibliothèque");
		titleLabel.setFont(FONT_TITLE);
		titleLabel.setForeground(Color.WHITE);
		header.add(titleLabel, BorderLayout.CENTER);
		
		JLabel subtitleLabel = new JLabel("Gérez votre collection de livres et périodiques facilement");
		subtitleLabel.setFont(FONT_BODY);
		subtitleLabel.setForeground(new Color(255, 255, 255, 200));
		header.add(subtitleLabel, BorderLayout.SOUTH);
		
		return header;
	}
	
	private JLabel createSectionTitle(String title) {
		JLabel label = new JLabel(title);
		label.setFont(FONT_HEADING);
		label.setForeground(PRIMARY_COLOR);
		label.setBorder(new EmptyBorder(10, 0, 10, 0));
		return label;
	}
	
	private JButton createModernButton(String text, String tooltip, ActionListener action) {
		JButton button = new JButton(text) {
			@Override
			protected void paintComponent(Graphics g) {
				if (getModel().isPressed()) {
					g.setColor(PRIMARY_COLOR.darker());
				} else if (getModel().isRollover()) {
					g.setColor(PRIMARY_COLOR.brighter());
				} else {
					g.setColor(PRIMARY_COLOR);
				}
				g.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
				super.paintComponent(g);
			}
		};
		
		button.setFont(FONT_BUTTON);
		button.setForeground(Color.WHITE);
		button.setBackground(PRIMARY_COLOR);
		button.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
		button.setFocusPainted(false);
		button.setContentAreaFilled(false);
		button.setOpaque(false);
		button.setPreferredSize(new Dimension(300, 60));
		button.setToolTipText(tooltip);
		button.addActionListener(action);
		
		return button;
	}
	
	private JMenuBar createModernMenuBar() {
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(CARD_COLOR);
		menuBar.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, PRIMARY_COLOR));
		
		JMenu mnApplication = new JMenu("Application");
		mnApplication.setFont(FONT_BODY);
		
		JMenuItem menuItemQuitter = new JMenuItem("Quitter");
		menuItemQuitter.setFont(FONT_BODY);
		menuItemQuitter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				getControleur().fermerVue(VueMenuBiblio.this);
			}
		});
		mnApplication.add(menuItemQuitter);
		menuBar.add(mnApplication);
		
		return menuBar;
	}
	
	/**
	 * méthode exécutée lorsque la croix de fermeture de la fenêtre a été cliquée
	 */
	public void windowClosing(WindowEvent e) {
		getControleur().fermerVue(VueMenuBiblio.this);
	}
}
