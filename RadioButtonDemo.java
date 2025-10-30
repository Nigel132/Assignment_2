import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener {
    private JLabel imageLabel;
    private JRadioButton birdBtn, catBtn, dogBtn, rabbitBtn, pigBtn;
    private final String IMAGE_PATH = "/images/"; // images must be on classpath under images/

    public RadioButtonDemo() {
        super("RadioButtonDemo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Left panel with radio buttons
        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 10));

        birdBtn = new JRadioButton("Bird");
        catBtn = new JRadioButton("Cat");
        dogBtn = new JRadioButton("Dog");
        rabbitBtn = new JRadioButton("Rabbit");
        pigBtn = new JRadioButton("Pig");

        birdBtn.addActionListener(this);
        catBtn.addActionListener(this);
        dogBtn.addActionListener(this);
        rabbitBtn.addActionListener(this);
        pigBtn.addActionListener(this);

        ButtonGroup group = new ButtonGroup();
        group.add(birdBtn);
        group.add(catBtn);
        group.add(dogBtn);
        group.add(rabbitBtn);
        group.add(pigBtn);

        left.add(birdBtn);
        left.add(Box.createVerticalStrut(8));
        left.add(catBtn);
        left.add(Box.createVerticalStrut(8));
        left.add(dogBtn);
        left.add(Box.createVerticalStrut(8));
        left.add(rabbitBtn);
        left.add(Box.createVerticalStrut(8));
        left.add(pigBtn);

        add(left, BorderLayout.WEST);

        // Center panel for image
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setVerticalAlignment(JLabel.CENTER);
        imageLabel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(imageLabel, BorderLayout.CENTER);

        // Select default
        pigBtn.setSelected(true);
        showPet("Pig");

        setVisible(true);
    }

    private void showPet(String petName) {
        // Show image
        String filename = petName.toLowerCase() + ".png";
        java.net.URL imgURL = getClass().getResource(IMAGE_PATH + filename);
        if (imgURL != null) {
            ImageIcon icon = new ImageIcon(imgURL);
            // scale if too big
            Image img = icon.getImage();
            Image scaled = img.getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
        } else {
            imageLabel.setIcon(null);
            imageLabel.setText("Image not found: " + filename);
        }

        // Show message box
        JOptionPane.showMessageDialog(this, "You selected: " + petName,
                                      "Selection", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == birdBtn) showPet("Bird");
        else if (src == catBtn) showPet("Cat");
        else if (src == dogBtn) showPet("Dog");
        else if (src == rabbitBtn) showPet("Rabbit");
        else if (src == pigBtn) showPet("Pig");
    }

    public static void main(String[] args) {
        // Ensure GUI on EDT
        SwingUtilities.invokeLater(() -> new RadioButtonDemo());
    }
}
