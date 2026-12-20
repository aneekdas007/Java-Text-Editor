import java.io.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.text.*;

class TextEditor{
	public static void main(String[] args){
		new newGUI("My Text Editor");
	}
}



class newGUI extends JFrame implements ActionListener{
	private JMenuBar mb;

	private JMenu fileMenu, editMenu;
	private JMenuItem newFile, openFile, saveFile, closeFile, cutText, copyText, pasteText;
	private JPanel optArea;
	private JCheckBoxMenuItem bold, italic, underline;
	private JButton boldBtn, italicBtn, underlineBtn, chooseFgColor, chooseBgColor, choosePageColor;
	private Color fontFgColor, fontBgColor, pageBgColor;
	private JLabel changeFontStyle;
	
	private String fontsArr[] = {"Calibri","Cambria","Magneto","Arial","Algerian","Courier New","Comic Sans MS","Parry Hotter","Blackadder ITC"};
	private String sizeArr[] = {"18","20","22","24","26","28","36","48","56","66","72"};
	private int sizeIntArr[] = {18,20,22,24,26,28,36,48,56,66,72};
	private JComboBox fontFamily, fontSize;
	private JLabel chooseFont, chooseSize;

	private JTabbedPane colourPane;
	private SimpleAttributeSet attr;
	private JTextPane textArea;
	private JScrollPane scroll;
	private String savedText = "";


	newGUI(String title){
		super(title);
		setBounds(30,30,680,680);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(null);
		getContentPane().setBackground(new Color(114,181,253));

		mb = new JMenuBar();
		mb.setBackground(new Color(237,209,255));
		mb.setBorder(new LineBorder(new Color(224,173,255),2));
		fileMenu = new JMenu("File");
		fileMenu.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,16));
		fileMenu.setMnemonic(KeyEvent.VK_F);

		newFile = new JMenuItem("New File");
		newFile.setMnemonic(KeyEvent.VK_N);
		newFile.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
		newFile.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
		newFile.addActionListener(this);
		fileMenu.add(newFile);

		openFile = new JMenuItem("Open File...");
		openFile.setMnemonic(KeyEvent.VK_O);
		openFile.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
		openFile.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, ActionEvent.CTRL_MASK));
		openFile.addActionListener(this);
		fileMenu.add(openFile);

		saveFile = new JMenuItem("Save");
		saveFile.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
		saveFile.setMnemonic(KeyEvent.VK_S);
		saveFile.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
		saveFile.addActionListener(this);
		fileMenu.add(saveFile);

		closeFile = new JMenuItem("Exit");
		closeFile.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
		closeFile.setMnemonic(KeyEvent.VK_X);
		closeFile.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, ActionEvent.CTRL_MASK));
		closeFile.addActionListener(this);
		fileMenu.add(closeFile);
		mb.add(fileMenu);


		editMenu = new JMenu("Edit");
		editMenu.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,16));
		editMenu.setMnemonic(KeyEvent.VK_E);

		cutText = new JMenuItem("Cut");
		cutText.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
		cutText.setMnemonic(KeyEvent.VK_T);
		cutText.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, ActionEvent.CTRL_MASK));
		cutText.addActionListener(this);
		editMenu.add(cutText);

		copyText = new JMenuItem("Copy");
		copyText.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
		copyText.setMnemonic(KeyEvent.VK_C);
		copyText.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, ActionEvent.CTRL_MASK));
		copyText.addActionListener(this);
		editMenu.add(copyText);

		pasteText = new JMenuItem("Paste");
		pasteText.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
		pasteText.setMnemonic(KeyEvent.VK_P);
		pasteText.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_V, ActionEvent.CTRL_MASK));
		pasteText.addActionListener(this);
		editMenu.add(pasteText);

		editMenu.addSeparator();
		bold = new JCheckBoxMenuItem("Make Text Bold");
		bold.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
		bold.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_B, ActionEvent.CTRL_MASK));
		bold.addActionListener(this);
		editMenu.add(bold);

		italic = new JCheckBoxMenuItem("Make Text italic");
		italic.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
		italic.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_I, ActionEvent.CTRL_MASK));
		italic.addActionListener(this);
		editMenu.add(italic);

		underline = new JCheckBoxMenuItem("Make Text Underlined");
		underline.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
		underline.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_U, ActionEvent.CTRL_MASK));
		underline.addActionListener(this);
		editMenu.add(underline);
		mb.add(editMenu);
		setJMenuBar(mb);


		optArea = new JPanel();
		optArea.setLayout(null);
		optArea.setBounds(22,7,975,165);
		optArea.setOpaque(true);
		optArea.setBackground(new Color(107,255,211));
		optArea.setBorder(new LineBorder(new Color(255,205,26), 7));
		add(optArea);

		changeFontStyle = new JLabel("Change Font Style");
		changeFontStyle.setBounds(40,30,185,25);
		changeFontStyle.setOpaque(false);
		changeFontStyle.setFont(new Font("Magneto",Font.PLAIN,18));
		optArea.add(changeFontStyle);

		boldBtn = new JButton("B");
		boldBtn.setFont(new Font("Bodoni MT",Font.BOLD,15));
		boldBtn.setBounds(40,70,45,45);
		boldBtn.setBackground(new Color(255,247,128));
		boldBtn.setFocusable(false);
		boldBtn.addActionListener(this);
		optArea.add(boldBtn);

		italicBtn = new JButton("I");
		italicBtn.setFont(new Font("Bodoni MT",Font.ITALIC,15));
		italicBtn.setBounds(100,70,45,45);
		italicBtn.setBackground(new Color(255,247,128));
		italicBtn.setFocusable(false);
		italicBtn.addActionListener(this);
		optArea.add(italicBtn);

		underlineBtn = new JButton("<html><u>U</u></html>");
		underlineBtn.setFont(new Font("Bodoni MT",Font.PLAIN,15));
		underlineBtn.setBounds(160,70,45,45);
		underlineBtn.setBackground(new Color(255,247,128));
		underlineBtn.setFocusable(false);
		underlineBtn.addActionListener(this);
		optArea.add(underlineBtn);

		chooseFont = new JLabel("Choose Font Face");
		chooseFont.setBounds(260,30,185,25);
		chooseFont.setOpaque(false);
		chooseFont.setFont(new Font("Magneto",Font.PLAIN,18));
		optArea.add(chooseFont);

		fontFamily = new JComboBox(fontsArr);
		fontFamily.setBounds(260,70,200,35);
		fontFamily.setBackground(new Color(240,240,240));
		fontFamily.setFont(new Font("Arial",Font.PLAIN,18));
		fontFamily.setFocusable(false);
		fontFamily.addActionListener(this);
		optArea.add(fontFamily);

		chooseSize = new JLabel("Font Size");
		chooseSize.setBounds(500,30,130,25);
		chooseSize.setOpaque(false);
		chooseSize.setFont(new Font("Magneto",Font.PLAIN,18));
		optArea.add(chooseSize);

		fontSize = new JComboBox(sizeArr);
		fontSize.setBounds(500,70,105,35);
		fontSize.setBackground(new Color(240,240,240));
		fontSize.setFocusable(false);
		fontSize.setFont(new Font("Arial",Font.PLAIN,18));
		fontSize.addActionListener(this);
		optArea.add(fontSize);

		chooseFgColor = new JButton("Font Foreground Color");
		chooseFgColor.setBounds(660,20,265,35);
		chooseFgColor.setBackground(new Color(255,186,122));
		chooseFgColor.setFont(new Font("Magneto",Font.PLAIN,17));
		chooseFgColor.setFocusable(false);
		chooseFgColor.setBorder(new LineBorder(new Color(255,186,122),5));
		chooseFgColor.addActionListener(this);
		optArea.add(chooseFgColor);

		chooseBgColor = new JButton("Font Background Color");
		chooseBgColor.setBounds(660,62,265,35);
		chooseBgColor.setBackground(new Color(255,186,122));
		chooseBgColor.setFont(new Font("Magneto",Font.PLAIN,17));
		chooseBgColor.setFocusable(false);
		chooseBgColor.setBorder(new LineBorder(new Color(255,186,122),5));
		chooseBgColor.addActionListener(this);
		optArea.add(chooseBgColor);

		choosePageColor = new JButton("Page Background Color");
		choosePageColor.setBounds(660,107,265,35);
		choosePageColor.setBackground(new Color(255,186,122));
		choosePageColor.setFont(new Font("Magneto",Font.PLAIN,17));
		choosePageColor.setFocusable(false);
		choosePageColor.setBorder(new LineBorder(new Color(255,186,122),5));
		choosePageColor.addActionListener(this);
		optArea.add(choosePageColor);
		
		textArea = new JTextPane();
		attr = new SimpleAttributeSet();
		StyleConstants.setFontFamily(attr, "Calibri");
		StyleConstants.setFontSize(attr, 18);
		textArea.setCharacterAttributes(attr, true);
		scroll = new JScrollPane(textArea);
		scroll.setBounds(22,165,975,485);
		scroll.setBorder(new LineBorder(new Color(255,205,26), 7));
		add(scroll);

		setVisible(true);
	}


	public void boldOn(){
		boldBtn.setBackground(new Color(255,157,46));
    	StyleConstants.setBold(attr, true);
		textArea.setCharacterAttributes(attr, true);
		bold.setSelected(true);
	}
	public void boldOff(){
		boldBtn.setBackground(new Color(255,247,128));
		//AttributeSet attr = textArea.getStyledDocument().getCharacterElement(textArea.getSelectionStart()).getAttributes();
		StyleConstants.setBold(attr, false);
		textArea.setCharacterAttributes(attr, true);
		bold.setSelected(false);
	}
	public void italicOn(){
		italicBtn.setBackground(new Color(255,157,46));
		StyleConstants.setItalic(attr, true);
		textArea.setCharacterAttributes(attr, true);
		italic.setSelected(true);
	}
	public void italicOff(){
		italicBtn.setBackground(new Color(255,247,128));
		StyleConstants.setItalic(attr, false);
		textArea.setCharacterAttributes(attr, true);
		italic.setSelected(false);
	}
	public void underlineOn(){
		underlineBtn.setBackground(new Color(255,157,46));
		StyleConstants.setUnderline(attr, true);
		textArea.setCharacterAttributes(attr, true);
		underline.setSelected(true);
	}
	public void underlineOff(){
		underlineBtn.setBackground(new Color(255,247,128));
		StyleConstants.setUnderline(attr, false);
		textArea.setCharacterAttributes(attr, true);
		underline.setSelected(false);
	}


	public void createNewFile(){
		textArea.setText("");
		boldOff();
		italicOff();
		underlineOff();
		bold.setSelected(false);
		italic.setSelected(false);
		underline.setSelected(false);
		fontFamily.setSelectedIndex(0);
		fontSize.setSelectedIndex(0);
		chooseFgColor.setBackground(new Color(255,186,122));
		chooseFgColor.setBorder(new LineBorder(new Color(255,186,122),5));
		chooseBgColor.setBackground(new Color(255,186,122));
		chooseBgColor.setBorder(new LineBorder(new Color(255,186,122),5));
		choosePageColor.setBackground(new Color(255,186,122));
		choosePageColor.setBorder(new LineBorder(new Color(255,186,122),5));
		textArea.setCharacterAttributes(new SimpleAttributeSet(), true);
		StyleConstants.setFontFamily(attr, "Calibri");
		StyleConstants.setFontSize(attr, 18);
		StyleConstants.setForeground(attr, Color.BLACK);
		StyleConstants.setBackground(attr, Color.WHITE);
		textArea.setCharacterAttributes(attr, true);
		textArea.setBackground(Color.WHITE);
		savedText = "";
	}


	public void actionPerformed(ActionEvent event){
		if (event.getSource() == newFile) {
			if (!savedText.equals(textArea.getText().toString())) {
				int saveConf = JOptionPane.showConfirmDialog(null,"You are going to create a new file.\nDo you want to save your current file?","Save Confirmation",JOptionPane.INFORMATION_MESSAGE);
				if (saveConf == 0) {
					savedText = "";
					JOptionPane.showMessageDialog(null,"File Saved!","Saved",JOptionPane.INFORMATION_MESSAGE);
					createNewFile();
				}
				else if (saveConf == 1){
					createNewFile();
				}
			}
			else {
				createNewFile();
			}
		}
		if (event.getSource() == openFile) {

			JFileChooser fc = new JFileChooser();    
			int a = fc.showOpenDialog(this);    
			if(a == JFileChooser.APPROVE_OPTION){    
				File f = fc.getSelectedFile();    
				String filepath = f.getPath();    
				try{  
					BufferedReader rd = new BufferedReader(new FileReader(filepath));    
					String s1 = "", s2 = "";                         
					while((s1=rd.readLine()) != null){    
						s2 += s1 + "\n";    
					}    
					textArea.setText(s2);    
					rd.close();    
				}
				catch (Exception ex) {
					ex.printStackTrace();
				}                 
			}

		}

		if (event.getSource() == cutText || event.getSource() == copyText || event.getSource() == pasteText) {
			JOptionPane.showMessageDialog(null,"Function not yet developed!","Error",JOptionPane.ERROR_MESSAGE);
		}

		if (event.getSource() == boldBtn) {
			if (!bold.isSelected())
				boldOn();
			else
				boldOff();
		}
		if (event.getSource() == bold) {
			if (bold.isSelected())
				boldOn();
			else
				boldOff();
		}

		if (event.getSource() == italicBtn) {
			if (!italic.isSelected())
				italicOn();
			else
				italicOff();
		}
		if (event.getSource() == italic) {
			if (italic.isSelected())
				italicOn();
			else
				italicOff();
		}

		if (event.getSource() == underlineBtn) {
			if (!underline.isSelected())
				underlineOn();
			else
				underlineOff();
		}
		if (event.getSource() == underline) {
			if (underline.isSelected()){
				underlineOn();
			}
			else{
				underlineOff();
			}
		}

		if (event.getSource() == fontFamily) {
			StyleConstants.setFontFamily(attr, (String) fontFamily.getSelectedItem());
			textArea.setCharacterAttributes(attr, true);
		}
		if (event.getSource() == fontSize) {
			StyleConstants.setFontSize(attr, sizeIntArr[fontSize.getSelectedIndex()]);
			textArea.setCharacterAttributes(attr, true);
		}

		if (event.getSource() == chooseFgColor) {
			try{
				fontFgColor = JColorChooser.showDialog(null,"Select Font Foreground Color",Color.RED);
				StyleConstants.setForeground(attr, fontFgColor);
				textArea.setCharacterAttributes(attr, true);
				chooseFgColor.setBackground(fontFgColor);
				chooseFgColor.setBorder(new LineBorder(Color.BLACK, 5));
			}
			catch (Exception e){}
		}
		if (event.getSource() == chooseBgColor) {
			try{
				fontBgColor = JColorChooser.showDialog(null,"Select Font Background Color",new Color(82,165,255));
				StyleConstants.setBackground(attr, fontBgColor);
				textArea.setCharacterAttributes(attr, true);
				chooseBgColor.setBackground(fontBgColor);
				chooseBgColor.setBorder(new LineBorder(Color.BLACK, 5));
			}
			catch (Exception e){}
		}
		if (event.getSource() == choosePageColor) {
			try{
				pageBgColor = JColorChooser.showDialog(null,"Select Page Background Color",new Color(255,226,148));
				textArea.setBackground(pageBgColor);
				choosePageColor.setBackground(pageBgColor);
				choosePageColor.setBorder(new LineBorder(Color.BLACK, 5));
			}
			catch (Exception e){}
		}



		if (event.getSource() == saveFile){
			savedText = textArea.getText().toString();
			JOptionPane.showMessageDialog(null,"File Saved!","Saved",JOptionPane.INFORMATION_MESSAGE);
		}
		if (event.getSource() == closeFile){
			if (!savedText.equals(textArea.getText().toString())) {
				int saveConf = JOptionPane.showConfirmDialog(null,"You are going to close this current file.\nDo you want to save it?","Exit Confirmation",JOptionPane.INFORMATION_MESSAGE);
				if (saveConf == 0) {
					JOptionPane.showMessageDialog(null,"File Saved!","Saved",JOptionPane.INFORMATION_MESSAGE);
					System.exit(0);
				}
				else if (saveConf == 1){
					System.exit(0);
				}
			}
			else{
				System.exit(0);
			}
		}
	}
}