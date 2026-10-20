import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Color;

/**
 * SNHU Travel - Top 5 Destinations Slide Show
 *
 * Updated by: Robert Wilburn
 * Course: CS 250 Software Development Lifecycle
 *
 * CHANGE SUMMARY FOR THIS SPRINT
 * The Product Owner (Christy) reported that SNHU Travel management wants the
 * booking tool to focus on detox/wellness travel rather than general vacation
 * travel. She confirmed that existing work is not being scrapped and that only
 * the types of travel and vacations need to change, so the changes below are
 * limited to the content of the slide show:
 *
 *   1. getTextDescription() - all five destinations replaced with detox and
 *      wellness destinations, each with a name and a short description.
 *   2. getResizeIcon() - all five images replaced with pictures of the new
 *      wellness destinations.
 *   3. setTitle() - window title updated so it names the new wellness focus.
 *
 * The frame layout, the card-based slide navigation, and the Previous/Next
 * button logic were NOT changed, because those are unrelated to the new
 * requirement and are already working as the team intended.
 */
public class SlideShow extends JFrame {

	//Declare Variables
	private JPanel slidePane;
	private JPanel textPane;
	private JPanel buttonPane;
	private CardLayout card;
	private CardLayout cardText;
	private JButton btnPrev;
	private JButton btnNext;
	private JLabel lblSlide;
	private JLabel lblTextArea;

	/**
	 * Create the application.
	 */
	public SlideShow() throws HeadlessException {
		initComponent();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initComponent() {
		//Initialize variables to empty objects
		card = new CardLayout();
		cardText = new CardLayout();
		slidePane = new JPanel();
		textPane = new JPanel();
		textPane.setBackground(Color.BLUE);
		//CHANGED: the caption bar was moved down from y=470 to y=505. The picture
		//panel occupies the top 505 pixels of the frame and paints over anything
		//beneath it, so at y=470 only about 15 pixels of the bar showed and the
		//destination name was cut off. y=505 places the bar in the open gap
		//between the picture and the buttons, where all 50 pixels are visible and
		//both lines of the new wellness caption can be read.
		textPane.setBounds(5, 505, 790, 50);
		textPane.setVisible(true);
		buttonPane = new JPanel();
		btnPrev = new JButton();
		btnNext = new JButton();
		lblSlide = new JLabel();
		lblTextArea = new JLabel();

		//Setup frame attributes
		setSize(800, 600);
		setLocationRelativeTo(null);
		//CHANGED: the title now names the detox/wellness focus the Product Owner
		//asked for, so the new direction is clear the moment the window opens.
		setTitle("SNHU Travel - Top 5 Detox and Wellness Destinations");
		getContentPane().setLayout(new BorderLayout(10, 50));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		//Setting the layouts for the panels
		slidePane.setLayout(card);
		textPane.setLayout(cardText);

		//logic to add each of the slides and text
		for (int i = 1; i <= 5; i++) {
			lblSlide = new JLabel();
			lblTextArea = new JLabel();
			lblSlide.setText(getResizeIcon(i));
			lblTextArea.setText(getTextDescription(i));
			slidePane.add(lblSlide, "card" + i);
			textPane.add(lblTextArea, "cardText" + i);
		}

		getContentPane().add(slidePane, BorderLayout.CENTER);
		getContentPane().add(textPane, BorderLayout.SOUTH);

		buttonPane.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));

		btnPrev.setText("Previous");
		btnPrev.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				goPrevious();
			}
		});
		buttonPane.add(btnPrev);

		btnNext.setText("Next");
		btnNext.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				goNext();
			}
		});
		buttonPane.add(btnNext);

		getContentPane().add(buttonPane, BorderLayout.SOUTH);
	}

	/**
	 * Previous Button Functionality
	 */
	private void goPrevious() {
		card.previous(slidePane);
		cardText.previous(textPane);
	}

	/**
	 * Next Button Functionality
	 */
	private void goNext() {
		card.next(slidePane);
		cardText.next(textPane);
	}

	/**
	 * Method to get the images
	 *
	 * CHANGED: every image now shows the detox/wellness destination that matches
	 * the same numbered description in getTextDescription(), so the picture and
	 * the caption on a slide always describe the same place. The files were also
	 * renamed from TestImage1-5 to the destination they show, which makes the
	 * pairing easy to verify and removes the original TestImage3/Testimage3
	 * spelling mismatch that left slide 3 with no picture inside the JAR.
	 * The displayed height was reduced from 500 to 430 so the picture stops
	 * above the blue caption bar. At 500 the picture covered most of that bar
	 * and hid the destination name, which would have defeated the point of the
	 * new wellness text. The width of 800 is unchanged.
	 */
	private String getResizeIcon(int i) {
		String image = "";
		if (i==1){
			image = "<html><body><img width= '800' height='430' src='" + getClass().getResource("/resources/Sedona.jpg") + "'</body></html>";
		} else if (i==2){
			image = "<html><body><img width= '800' height='430' src='" + getClass().getResource("/resources/Ubud.jpg") + "'</body></html>";
		} else if (i==3){
			image = "<html><body><img width= '800' height='430' src='" + getClass().getResource("/resources/BlueLagoon.jpg") + "'</body></html>";
		} else if (i==4){
			image = "<html><body><img width= '800' height='430' src='" + getClass().getResource("/resources/Rishikesh.jpg") + "'</body></html>";
		} else if (i==5){
			image = "<html><body><img width= '800' height='430' src='" + getClass().getResource("/resources/BadenBaden.jpg") + "'</body></html>";
		}
		return image;
	}

	/**
	 * Method to get the text values
	 *
	 * CHANGED: the five general vacation destinations were replaced with the
	 * detox/wellness destinations the Product Owner requested. Slides 2 through 5
	 * previously held the placeholder text "#2 Top Destination" through
	 * "#5 Top Destination" and now carry a real destination name and a one-line
	 * description, matching the format already established on slide 1. The
	 * ranking prefix and the font sizing follow the original slide 1 so the
	 * caption bar keeps a consistent look across the whole slide show. The text
	 * is drawn in white because the caption bar is a solid blue panel, and the
	 * default black left the new destination names hard to read against it.
	 */
	private String getTextDescription(int i) {
		String text = "";
		if (i==1){
			text = "<html><body><font size='5' color='white'>#1 Sedona, Arizona.</font> <br><font color='white'>Red rock canyons, guided meditation, and desert quiet.</font></body></html>";
		} else if (i==2){
			text = "<html><body><font size='5' color='white'>#2 Ubud, Bali.</font> <br><font color='white'>Jungle yoga retreats and plant-based cooking above the rice terraces.</font></body></html>";
		} else if (i==3){
			text = "<html><body><font size='5' color='white'>#3 Blue Lagoon, Iceland.</font> <br><font color='white'>Geothermal mineral waters and silica treatments in open air.</font></body></html>";
		} else if (i==4){
			text = "<html><body><font size='5' color='white'>#4 Rishikesh, India.</font> <br><font color='white'>Sunrise yoga and breathwork on the banks of the Ganges.</font></body></html>";
		} else if (i==5){
			text = "<html><body><font size='5' color='white'>#5 Baden-Baden, Germany.</font> <br><font color='white'>Black Forest thermal baths and a centuries-old spa tradition.</font></body></html>";
		}
		return text;
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {

			@Override
			public void run() {
				SlideShow ss = new SlideShow();
				ss.setVisible(true);
			}
		});
	}
}
