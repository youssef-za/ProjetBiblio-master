import javax.swing.JFrame;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import java.awt.Color;
import java.awt.Font;

/**
 * Super classe des vues avec design moderne
 * @author IUT,  A.Culet 
 * @version 2.0 - Design moderne
 */
public abstract class Vue extends JFrame  {
	
	// enumeration des etats possibles pour une vue
	// cet etat permet de controler l'enchainement des dialogues possibles pour l'utilisateur
	// dans une vue
	private static final long serialVersionUID = 1L;
	final static int initiale = 0, inter1 = 1, inter2 = 2, inter3 = 3, inter4 = 4, finale = 5;
	
	// Couleurs modernes du thème
	public static final Color PRIMARY_COLOR = new Color(63, 81, 181); // Bleu moderne
	public static final Color SECONDARY_COLOR = new Color(156, 39, 176); // Violet moderne
	public static final Color ACCENT_COLOR = new Color(255, 152, 0); // Orange accent
	public static final Color BACKGROUND_COLOR = new Color(250, 250, 250); // Fond clair
	public static final Color CARD_COLOR = Color.WHITE; // Couleur des cartes
	public static final Color TEXT_PRIMARY = new Color(33, 33, 33); // Texte principal
	public static final Color TEXT_SECONDARY = new Color(117, 117, 117); // Texte secondaire
	
	// Police moderne
	public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 24);
	public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, 16);
	public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 14);
	public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 14);
	
	// toute vue communique avec le controleur
	private Controleur _controleur;
	private int _etat;
	
	static {
		// Configuration du look and feel moderne
		try {
			// Essayer Nimbus (moderne)
			for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
				if ("Nimbus".equals(info.getName())) {
					UIManager.setLookAndFeel(info.getClassName());
					break;
				}
			}
			
			// Personnalisation des couleurs Nimbus
			UIManager.put("nimbusBase", PRIMARY_COLOR);
			UIManager.put("nimbusBlueGrey", new Color(173, 216, 230));
			UIManager.put("control", BACKGROUND_COLOR);
			UIManager.put("text", TEXT_PRIMARY);
			
		} catch (ClassNotFoundException | InstantiationException | 
				 IllegalAccessException | UnsupportedLookAndFeelException e) {
			// Si Nimbus n'est pas disponible, utiliser le système par défaut
			try {
				UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			} catch (Exception ex) {
				// Utiliser le look and feel par défaut
			}
		}
	}

	public Vue(Controleur controleur) {
		this.pack();
		JFrame.setDefaultLookAndFeelDecorated(true);
		this.setExtendedState(Vue.MAXIMIZED_BOTH);
		this.setControleur(controleur);
		this.getContentPane().setBackground(BACKGROUND_COLOR);
	}
	
	protected Controleur getControleur() {
		return _controleur;
	}
	
	protected void setControleur(Controleur cont) {
		_controleur = cont;
	}
	
	public int getEtat() {
		return _etat;
	}
	
	public void setEtat(int etat) {
		_etat = etat;
	}	
}
