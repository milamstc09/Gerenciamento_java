import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.UIManager;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JCheckBox;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Tela_Principal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	private ConexaoBD conexao;
	private JTextField txtnomeT;
	private JTextField txtano;
	private JTextField txtnomeA;
	private JTextField txtmat;
	private JTextField txtcr;
	private JTable tblTurmas;
	private JTable tblAlunos;
	private JComboBox <String> cbxcurso;
	private JComboBox <String> cbxturma;
	private JComboBox <String> cbxfiltro;
	private JCheckBox ckbf;
	private List <JCheckBox> ListaTurma;
	private JPanel pnlturma;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela_Principal frame = new Tela_Principal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Tela_Principal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(50, 50, 1326, 640);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(14, 50, 79));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		conexao = new ConexaoBD();
		
		if(! conexao.ConectaBD()) {
			System.out.println("Erro de BD!");
		}
		
		JLabel lblIMG = new JLabel("");
		lblIMG.setHorizontalAlignment(SwingConstants.CENTER);
		
		lblIMG.setBounds(40, 11, 300, 311);

		int Alt, Lag;
		Alt = lblIMG.getHeight();

				Lag = lblIMG.getWidth();
				ImageIcon IM = new ImageIcon("C:\\\\Users\\\\Mila\\\\eclipse-workspace\\\\Trabalho_3TRI\\\\src\\\\GERENCIAMENTO.png");
				Image Original = IM.getImage();
				Image Nova = Original.getScaledInstance(Lag, Alt, Image.SCALE_SMOOTH);
				IM = new ImageIcon(Nova);
				contentPane.setLayout(null);
				
				JLabel lblCadastroDeTurmas = new JLabel("Cadastro de Turmas:");
				lblCadastroDeTurmas.setForeground(Color.WHITE);
				lblCadastroDeTurmas.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 25));
				lblCadastroDeTurmas.setBounds(44, 279, 273, 43);
				contentPane.add(lblCadastroDeTurmas);
				
				JLabel lblNewLabel = new JLabel("Cadastro de Alunos:");
				lblNewLabel.setForeground(new Color(255, 255, 255));
				lblNewLabel.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 25));
				lblNewLabel.setBounds(363, 279, 298, 43);
				contentPane.add(lblNewLabel);
				lblIMG.setIcon(IM);
		
		lblIMG.setBounds(90, 11, 500, 311);
		contentPane.add(lblIMG);
		
		JLabel lblNome = new JLabel("Nome:");
		lblNome.setForeground(new Color(255, 255, 255));
		lblNome.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		lblNome.setBounds(32, 333, 92, 24);
		contentPane.add(lblNome);
		
		JLabel lblAno = new JLabel("Ano:");
		lblAno.setForeground(Color.WHITE);
		lblAno.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		lblAno.setBounds(32, 379, 92, 24);
		contentPane.add(lblAno);
		
		JLabel lblNome_1_1 = new JLabel("Curso:");
		lblNome_1_1.setForeground(Color.WHITE);
		lblNome_1_1.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		lblNome_1_1.setBounds(32, 427, 92, 24);
		contentPane.add(lblNome_1_1);
		
		txtnomeT = new JTextField();
		txtnomeT.setBounds(100, 333, 201, 27);
		contentPane.add(txtnomeT);
		txtnomeT.setColumns(10);
		
		txtano = new JTextField();
		txtano.setColumns(10);
		txtano.setBounds(85, 383, 216, 27);
		contentPane.add(txtano);
		
		cbxcurso = new JComboBox();
		cbxcurso.setBounds(100, 428, 201, 32);
		contentPane.add(cbxcurso);
		this.AtualizaCBCurso();
		
		JLabel lblNome_1 = new JLabel("Nome:");
		lblNome_1.setForeground(Color.WHITE);
		lblNome_1.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		lblNome_1.setBounds(363, 333, 92, 24);
		contentPane.add(lblNome_1);
		
		JLabel lblNome_1_2 = new JLabel("Matrícula:");
		lblNome_1_2.setForeground(Color.WHITE);
		lblNome_1_2.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		lblNome_1_2.setBounds(363, 379, 92, 24);
		contentPane.add(lblNome_1_2);
		
		JLabel lblNome_1_2_1 = new JLabel("CR:");
		lblNome_1_2_1.setForeground(Color.WHITE);
		lblNome_1_2_1.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		lblNome_1_2_1.setBounds(363, 427, 92, 24);
		contentPane.add(lblNome_1_2_1);
		
		JLabel lblNome_1_2_1_1 = new JLabel("Turma:");
		lblNome_1_2_1_1.setForeground(Color.WHITE);
		lblNome_1_2_1_1.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		lblNome_1_2_1_1.setBounds(363, 476, 92, 24);
		contentPane.add(lblNome_1_2_1_1);
		
		txtnomeA = new JTextField();
		txtnomeA.setColumns(10);
		txtnomeA.setBounds(438, 333, 201, 27);
		contentPane.add(txtnomeA);
		
		txtmat = new JTextField();
		txtmat.setColumns(10);
		txtmat.setBounds(465, 376, 174, 27);
		contentPane.add(txtmat);
		
		txtcr = new JTextField();
		txtcr.setColumns(10);
		txtcr.setBounds(399, 427, 240, 27);
		contentPane.add(txtcr);
		
		cbxturma = new JComboBox();
		cbxturma.setBounds(438, 477, 201, 32);
		contentPane.add(cbxturma);
		
		JLabel lblTabelaDeTurmas = new JLabel("Tabela de Turmas:");
		lblTabelaDeTurmas.setForeground(Color.WHITE);
		lblTabelaDeTurmas.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 25));
		lblTabelaDeTurmas.setBounds(908, 11, 221, 43);
		contentPane.add(lblTabelaDeTurmas);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(785, 63, 462, 167);
		contentPane.add(scrollPane);
		
		tblTurmas = new JTable();
		tblTurmas.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int Linha = tblTurmas.getSelectedRow();
				String Nome = (String) tblTurmas.getValueAt(Linha, 1);
				txtnomeT.setText(Nome);
				String Ano = (String) tblTurmas.getValueAt(Linha, 2);
				txtano.setText(Ano);
				String curso = (String) tblTurmas.getValueAt(Linha, 3);
				cbxcurso.setSelectedItem(curso);
				
			}
		});
		tblTurmas.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"ID", "Nome", "Ano", "Curso"
			}
		));
		scrollPane.setViewportView(tblTurmas);
		
		JButton btninserirT = new JButton("Inserir");
		btninserirT.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Nome = txtnomeT.getText();
				String Ano = txtano.getText();
				String Curso = (String) cbxcurso.getSelectedItem();
				
				
				String SQL = "INSERT INTO ativ5_prog2_2025.turma (Nome, Ano, idCurso) " +
						"VALUES ('" + Nome + "', '" + Ano + "', " +
						"(SELECT idCurso FROM ativ5_prog2_2025.curso WHERE Nome = '" + Curso + "'));";
				conexao.ExecutaSQL(SQL);
				
				txtnomeT.setText("");
				txtano.setText("");
				cbxcurso.setSelectedIndex(0);
				AtualizaCBTruma();
				
			}
		});
		btninserirT.setBackground(new Color(240, 240, 240));
		btninserirT.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		btninserirT.setBounds(785, 241, 104, 32);
		contentPane.add(btninserirT);
		
		JButton btnEditarT = new JButton("Editar");
		btnEditarT.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String Nome = txtnomeT.getText();
				String Ano = txtano.getText();
				String Curso = (String) cbxcurso.getSelectedItem();
				
				int LinhaSelect = tblTurmas.getSelectedRow();
				String ID = (String) tblTurmas.getValueAt(LinhaSelect, 0);
				
				String SQL =  "UPDATE Ativ5_Prog2_2025.turma " +
			    	    "SET Nome = '" + Nome + "', " +
			    	    "Ano = '" + Ano + "', " +
			    	    "idCurso = (SELECT idCurso FROM ativ5_prog2_2025.curso WHERE Nome = '" + Curso + "')" +
			    	    "WHERE IdTurma = " + ID + ";";
		conexao.ExecutaSQL(SQL);
				
			}
		});
		btnEditarT.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		btnEditarT.setBackground(UIManager.getColor("Button.background"));
		btnEditarT.setBounds(899, 241, 104, 32);
		contentPane.add(btnEditarT);
		
		JButton btnExcluirT = new JButton("Excluir");
		btnExcluirT.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int LinhaSelect = tblTurmas.getSelectedRow();
				String ID = (String) tblTurmas.getValueAt(LinhaSelect, 0);
						
				String SQL = "DELETE FROM Ativ5_Prog2_2025.turma WHERE IdTurma = " + ID + ";";
				conexao.ExecutaSQL(SQL);
				
				
			}
		});
		btnExcluirT.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		btnExcluirT.setBackground(UIManager.getColor("Button.background"));
		btnExcluirT.setBounds(1013, 241, 104, 32);
		contentPane.add(btnExcluirT);
		
		JButton btnAtualizarT = new JButton("Atualizar");
		btnAtualizarT.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				AtualizaTabelaTurmas();
				
				
			}
		});
		btnAtualizarT.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		btnAtualizarT.setBackground(UIManager.getColor("Button.background"));
		btnAtualizarT.setBounds(1127, 241, 120, 32);
		contentPane.add(btnAtualizarT);
		
		JLabel lblTabelaDeTurmas_1 = new JLabel("_________________________________________________");
		lblTabelaDeTurmas_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblTabelaDeTurmas_1.setForeground(Color.WHITE);
		lblTabelaDeTurmas_1.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 25));
		lblTabelaDeTurmas_1.setBounds(759, 258, 546, 43);
		contentPane.add(lblTabelaDeTurmas_1);
		
		JLabel lblTabelaDeAlunos = new JLabel("Tabela de Alunos:");
		lblTabelaDeAlunos.setForeground(Color.WHITE);
		lblTabelaDeAlunos.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 25));
		lblTabelaDeAlunos.setBounds(908, 292, 221, 43);
		contentPane.add(lblTabelaDeAlunos);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				
				
			}
		});
		scrollPane_1.setBounds(785, 336, 462, 154);
		contentPane.add(scrollPane_1);
		
		tblAlunos = new JTable();
		tblAlunos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int Linha = tblAlunos.getSelectedRow();
				String Nome = (String) tblAlunos.getValueAt(Linha, 1);
				txtnomeA.setText(Nome);
				String Mat = (String) tblAlunos.getValueAt(Linha, 3);
				txtmat.setText(Mat);
				
				String turma = (String) tblAlunos.getValueAt(Linha, 2);
				cbxturma.setSelectedItem(turma);
				
			}
		});
		tblAlunos.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"ID", "Nome", "Turma", "Matricula"
			}
		));
		scrollPane_1.setViewportView(tblAlunos);
		
		JButton btninserirA = new JButton("Inserir");
		btninserirA.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String Nome = txtnomeA.getText();
				String Mat = txtmat.getText();
				String CR = txtcr.getText();
				String Turma = (String) cbxturma.getSelectedItem();
				
				
				
				String SQL = "insert into ativ5_prog2_2025.aluno (Nome, Matricula, CR, idTurma) values ('" + Nome + "', '" + Mat + "', " + CR + ", (select idTurma from ativ5_prog2_2025.turma where Nome = '" + Turma + "'));";             
				conexao.ExecutaSQL(SQL);
				
				txtnomeA.setText("");
				txtmat.setText("");
				txtcr.setText("");
				cbxturma.setSelectedIndex(0);
				
				
			}
		});
		btninserirA.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		btninserirA.setBackground(UIManager.getColor("Button.background"));
		btninserirA.setBounds(785, 501, 104, 32);
		contentPane.add(btninserirA);
		
		JButton btnEditarA = new JButton("Editar");
		btnEditarA.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String Nome = txtnomeA.getText();
				String Mat = txtmat.getText();
				String Turma = (String) cbxturma.getSelectedItem();
				
				
				int LinhaSelect = tblAlunos.getSelectedRow();
				String ID = (String) tblAlunos.getValueAt(LinhaSelect, 0);
				
				String SQL = "Update ativ5_prog2_2025.aluno Set Nome = '" + Nome + "', Matricula = '" + Mat + "', idTurma = "
			              + "(Select idTurma From ativ5_prog2_2025.turma Where Nome = '" + Turma + "') Where idAluno = " + ID + ";";
						  conexao.ExecutaSQL(SQL);
				
			}
		});
		btnEditarA.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		btnEditarA.setBackground(UIManager.getColor("Button.background"));
		btnEditarA.setBounds(899, 501, 104, 32);
		contentPane.add(btnEditarA);
		
		JButton btnExcluirA = new JButton("Excluir");
		btnExcluirA.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int LinhaSelect = tblAlunos.getSelectedRow();
				String ID = (String) tblAlunos.getValueAt(LinhaSelect, 0);
						
				String SQL = "DELETE FROM Ativ5_Prog2_2025.aluno WHERE IdAluno = " + ID + ";";
				conexao.ExecutaSQL(SQL);
				
			}
		});
		btnExcluirA.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		btnExcluirA.setBackground(UIManager.getColor("Button.background"));
		btnExcluirA.setBounds(1013, 501, 104, 32);
		contentPane.add(btnExcluirA);
		
		JButton btnAtualizarT_1 = new JButton("Atualizar");
		btnAtualizarT_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AtualizaTabelaAlunos();
			}
		});
		btnAtualizarT_1.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		btnAtualizarT_1.setBackground(UIManager.getColor("Button.background"));
		btnAtualizarT_1.setBounds(1127, 501, 120, 32);
		contentPane.add(btnAtualizarT_1);
		
		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);			}
		});
		btnSair.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		btnSair.setBackground(UIManager.getColor("Button.background"));
		btnSair.setBounds(44, 530, 104, 32);
		contentPane.add(btnSair);
		
		ckbf = new JCheckBox("Filtrar");
		ckbf.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AtualizaTabelaAlunos();
			}
		});
		ckbf.setMnemonic(1);
		ckbf.setForeground(new Color(255, 255, 255));
		ckbf.setBackground(new Color(14, 50, 79));
		ckbf.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
		ckbf.setBounds(790, 550, 79, 32);
		contentPane.add(ckbf);
		
		cbxfiltro = new JComboBox();
		cbxfiltro.setBounds(881, 560, 122, 22);
		contentPane.add(cbxfiltro);
		
		pnlturma = new JPanel();
		pnlturma.setBackground(new Color(14, 50, 79));
		pnlturma.setBounds(1044, 550, 201, 42);
		contentPane.add(pnlturma);
		
		this.AtualizaCBCurso();
		this.AtualizaCBTruma();
		this.AtualizaTabelaTurmas();
		this.AtualizaTabelaAlunos();
		this.AtualizaCBFiltro();
		

	}
	
	
	
	
	
	private void AtualizaCBCurso(){
		ResultSet resultado = null;
		String SQL = "select * from Ativ5_Prog2_2025.curso order by Nome;";
		resultado = conexao.ExecutaConsulta(SQL);
		
		cbxcurso.removeAllItems();
		
		cbxcurso.addItem("[selecione o curso]");
		try {
			while(resultado.next()) {
				String Nome = resultado.getString("Nome");
				cbxcurso.addItem(Nome);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	private void AtualizaCBTruma(){
		ResultSet resultado = null;
		String SQL = "select * from Ativ5_Prog2_2025.turma order by Nome;";
		resultado = conexao.ExecutaConsulta(SQL);
		
		cbxturma.removeAllItems();
		
		cbxturma.addItem("[selecione a turma]");
		try {
			while(resultado.next()) {
				String Nome = resultado.getString("Nome");
				cbxturma.addItem(Nome);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	private void AtualizaCBFiltro(){
		ResultSet resultado = null;
		String SQL = "select * from Ativ5_Prog2_2025.turma order by Nome;";
		resultado = conexao.ExecutaConsulta(SQL);
		
		cbxfiltro.removeAllItems();
		
		try {
			while(resultado.next()) {
				String Nome = resultado.getString("Nome");
				cbxfiltro.addItem(Nome);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	
	
	
	private void AtualizaTabelaTurmas() {
	    ResultSet Resultado;

	    String SQL = "select t.idTurma, t.nome, t.ano, c.nome as nomecurso from ativ5_prog2_2025.turma t join ativ5_prog2_2025.curso c on t.idCurso = c.idCurso order by t.nome;";
	    

	    Resultado = conexao.ExecutaConsulta(SQL);

	    try {
	        String id = "";
	        String nome = "";
	        String ano = "";
	        String nomecurso = "";

	        DefaultTableModel Modelo = (DefaultTableModel) tblTurmas.getModel();
	        Modelo.setRowCount(0);

	        while (Resultado.next()) {
	            id = Resultado.getString("idTurma");
	            nome = Resultado.getString("Nome");
	            ano = Resultado.getString("Ano");
	            nomecurso = Resultado.getString("NomeCurso");

	            Modelo.addRow(new Object[]{id, nome, ano, nomecurso});
	        }

	    } catch (SQLException e) {
	        System.out.println("O comando não pode ser executado!");
	        e.printStackTrace();
	    }
	}

	
	private void AtualizaTabelaAlunos() {
	    ResultSet Resultado;

	    String SQL = "";
	       
	    
	    if (ckbf.isSelected()) {
	          String Turma = (String) cbxfiltro.getSelectedItem();
	          SQL = "Select A.*, T.Nome As NomeTurma From ativ5_prog2_2025.aluno A, ativ5_prog2_2025.turma T Where A.idTurma = T.idTurma "
	                  + "And T.Nome = '" + Turma + "' Order By A.Nome;";

	      } else {
	          SQL = "Select A.*, T.Nome As NomeTurma From ativ5_prog2_2025.aluno A, ativ5_prog2_2025.turma T Where A.idTurma = T.idTurma Order By A.Nome;";
	      }
	     
	      Resultado = conexao.ExecutaConsulta(SQL);
	    
	   
	    try {
	        String id = "";
	        String nome = "";
	        String mat = "";
	        String nometurma = "";

	       
	        DefaultTableModel Modelo = (DefaultTableModel) tblAlunos.getModel();
	        Modelo.setRowCount(0);

	        while (Resultado.next()) {
	            id = Resultado.getString("idAluno");
	            nome = Resultado.getString("Nome");
	            mat = Resultado.getString("Matricula");
	            nometurma = Resultado.getString("NomeTurma");

	            
	            Modelo.addRow(new Object[]{id, nome, nometurma, mat});
	        }

	    } catch (SQLException e) {
	        System.out.println("O comando não pode ser executado!");
	        e.printStackTrace();
	    }
	}
	
	
	
}
