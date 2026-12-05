package trabalhopratico.view;

//importações de códigos e bibliotecas
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.logging.Level;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.MaskFormatter;
import trabalhopratico.controller.CadastrarCommand;
import trabalhopratico.controller.CommandInvoker;
import trabalhopratico.dao.CompromissoDAO;
import trabalhopratico.model.Compromisso;
import trabalhopratico.controller.ExcluirCommand;

public class TelaPrincipal extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaPrincipal.class.getName());

    //nomeação de variáveis de controle
    private Integer codigoEmEdicao = null;
    private final CompromissoDAO dao = new CompromissoDAO();
    private final CommandInvoker invoker = new CommandInvoker();
    private List<Compromisso> listaVisualizar = new java.util.ArrayList<>();
    private List<Compromisso> listaExclusao = new java.util.ArrayList<>();

    private static final DateTimeFormatter FMT_DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter FMT_HORA = DateTimeFormatter.ofPattern("HH:mm");

    private JComboBox<String> filtroCombo;
    private JFormattedTextField filtroDataTxt;
    private JButton aplicarFiltroBtn, alterarSelBtn, concluirBtn, lembBtn, cadastrarBtn, limparBtn;

    public TelaPrincipal() {
        initComponents();
        configurarTela();
    }

    private void dataCompTxtActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void horarioAddTxtActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void dataCompAltTxt1ActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void horarioAltTxt1ActionPerformed(java.awt.event.ActionEvent evt) {
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        jPanel3 = new javax.swing.JPanel();
        excludeTab = new javax.swing.JTabbedPane();
        JTablePanel = new javax.swing.JPanel();
        TituloCompromissos = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        cadastroPanel = new javax.swing.JPanel();
        painelAddCompTitulo = new javax.swing.JLabel();
        descLabel = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        nomeCompTxt = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        descCompTxt = new javax.swing.JTextArea();
        jLabel2 = new javax.swing.JLabel();
        dataCompTxt = new javax.swing.JFormattedTextField();
        jLabel3 = new javax.swing.JLabel();
        horarioAddTxt = new javax.swing.JFormattedTextField();
        jLabel4 = new javax.swing.JLabel();
        contatoNameAddTxt = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        telContatAddTxt = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        pendCheckBox = new javax.swing.JCheckBox();
        concCheckBox = new javax.swing.JCheckBox();
        excludePanel = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        painelAddCompTitulo1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        excluirBtn = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        alteraPanel1 = new javax.swing.JPanel();
        painelAddCompTitulo2 = new javax.swing.JLabel();
        descLabel1 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        nomeCompAltTxt1 = new javax.swing.JTextField();
        jScrollPane4 = new javax.swing.JScrollPane();
        descCompAltTxt = new javax.swing.JTextArea();
        jLabel9 = new javax.swing.JLabel();
        dataCompAltTxt1 = new javax.swing.JFormattedTextField();
        jLabel10 = new javax.swing.JLabel();
        horarioAltTxt1 = new javax.swing.JFormattedTextField();
        jLabel11 = new javax.swing.JLabel();
        contatoNameAltTxt1 = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        telContatAltTxt1 = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        pendCheckBoxAlt = new javax.swing.JCheckBox();
        concCheckBoxAlt = new javax.swing.JCheckBox();
        confAltBtn = new javax.swing.JButton();

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        TituloCompromissos.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        TituloCompromissos.setText("COMPROMISSOS:");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{
                    {null, null, null, null},
                    {null, null, null, null},
                    {null, null, null, null},
                    {null, null, null, null}
                },
                new String[]{
                    "Title 1", "Title 2", "Title 3", "Title 4"
                }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout JTablePanelLayout = new javax.swing.GroupLayout(JTablePanel);
        JTablePanel.setLayout(JTablePanelLayout);
        JTablePanelLayout.setHorizontalGroup(
                JTablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JTablePanelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 648, Short.MAX_VALUE)
                                .addContainerGap())
                        .addGroup(JTablePanelLayout.createSequentialGroup()
                                .addGap(232, 232, 232)
                                .addComponent(TituloCompromissos)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        JTablePanelLayout.setVerticalGroup(
                JTablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(JTablePanelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(TituloCompromissos)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(27, Short.MAX_VALUE))
        );

        excludeTab.addTab("Visualizar", JTablePanel);

        painelAddCompTitulo.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        painelAddCompTitulo.setText("CADASTRAR COMPROMISSOS:");

        descLabel.setText("Descrição:");

        jLabel1.setText("Nome:");

        descCompTxt.setColumns(20);
        descCompTxt.setRows(5);
        jScrollPane2.setViewportView(descCompTxt);

        jLabel2.setText("Data:");

        dataCompTxt.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.DateFormatter(java.text.DateFormat.getDateInstance(java.text.DateFormat.SHORT))));
        dataCompTxt.setText("                /       /");
        dataCompTxt.addActionListener(this::dataCompTxtActionPerformed);

        jLabel3.setText("Horário:");

        horarioAddTxt.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.DateFormatter(java.text.DateFormat.getTimeInstance(java.text.DateFormat.SHORT))));
        horarioAddTxt.addActionListener(this::horarioAddTxtActionPerformed);

        jLabel4.setText("Nome do contato:");

        jLabel5.setText("Telefone de contato:");

        jLabel6.setText("Situação:");

        pendCheckBox.setText("Pendente");
        pendCheckBox.addActionListener(this::pendCheckBoxActionPerformed);

        concCheckBox.setText("Concluído");
        concCheckBox.addActionListener(this::concCheckBoxActionPerformed);

        javax.swing.GroupLayout cadastroPanelLayout = new javax.swing.GroupLayout(cadastroPanel);
        cadastroPanel.setLayout(cadastroPanelLayout);
        cadastroPanelLayout.setHorizontalGroup(
                cadastroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(cadastroPanelLayout.createSequentialGroup()
                                .addGap(44, 44, 44)
                                .addGroup(cadastroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel2)
                                        .addComponent(descLabel)
                                        .addComponent(jLabel3)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel1)
                                        .addComponent(jLabel5)
                                        .addComponent(jLabel6))
                                .addGap(18, 18, 18)
                                .addGroup(cadastroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(painelAddCompTitulo)
                                        .addGroup(cadastroPanelLayout.createSequentialGroup()
                                                .addComponent(pendCheckBox)
                                                .addGap(18, 18, 18)
                                                .addComponent(concCheckBox))
                                        .addGroup(cadastroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(nomeCompTxt)
                                                .addComponent(jScrollPane2)
                                                .addComponent(horarioAddTxt)
                                                .addComponent(dataCompTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(contatoNameAddTxt)
                                                .addComponent(telContatAddTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addContainerGap(87, Short.MAX_VALUE))
        );
        cadastroPanelLayout.setVerticalGroup(
                cadastroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(cadastroPanelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(painelAddCompTitulo)
                                .addGap(44, 44, 44)
                                .addGroup(cadastroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1)
                                        .addComponent(nomeCompTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(cadastroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(descLabel))
                                .addGap(24, 24, 24)
                                .addGroup(cadastroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel2)
                                        .addComponent(dataCompTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(27, 27, 27)
                                .addGroup(cadastroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel3)
                                        .addComponent(horarioAddTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(28, 28, 28)
                                .addGroup(cadastroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel4)
                                        .addComponent(contatoNameAddTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(25, 25, 25)
                                .addGroup(cadastroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel5)
                                        .addComponent(telContatAddTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 44, Short.MAX_VALUE)
                                .addGroup(cadastroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel6)
                                        .addComponent(pendCheckBox)
                                        .addComponent(concCheckBox))
                                .addGap(34, 34, 34))
        );

        excludeTab.addTab("Cadastro", cadastroPanel);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{
                    {null, null, null, null},
                    {null, null, null, null},
                    {null, null, null, null},
                    {null, null, null, null}
                },
                new String[]{
                    "Title 1", "Title 2", "Title 3", "Title 4"
                }
        ));
        jScrollPane3.setViewportView(jTable2);

        painelAddCompTitulo1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        painelAddCompTitulo1.setText("EXCLUIR COMPROMISSOS:");

        jLabel7.setText("Selecione a linha do compromisso que deseja excluir e confirme no botão");

        excluirBtn.setText("EXCLUIR");
        excluirBtn.addActionListener(this::excluirBtnActionPerformed);

        javax.swing.GroupLayout excludePanelLayout = new javax.swing.GroupLayout(excludePanel);
        excludePanel.setLayout(excludePanelLayout);
        excludePanelLayout.setHorizontalGroup(
                excludePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(excludePanelLayout.createSequentialGroup()
                                .addGroup(excludePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(excludePanelLayout.createSequentialGroup()
                                                .addContainerGap()
                                                .addComponent(jScrollPane3))
                                        .addGroup(excludePanelLayout.createSequentialGroup()
                                                .addGap(197, 197, 197)
                                                .addComponent(painelAddCompTitulo1)
                                                .addGap(0, 0, Short.MAX_VALUE)))
                                .addContainerGap())
                        .addGroup(excludePanelLayout.createSequentialGroup()
                                .addGroup(excludePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(excludePanelLayout.createSequentialGroup()
                                                .addGap(128, 128, 128)
                                                .addComponent(jLabel7))
                                        .addGroup(excludePanelLayout.createSequentialGroup()
                                                .addGap(293, 293, 293)
                                                .addComponent(excluirBtn)))
                                .addGap(0, 144, Short.MAX_VALUE))
        );
        excludePanelLayout.setVerticalGroup(
                excludePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(excludePanelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(painelAddCompTitulo1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(excluirBtn)
                                .addGap(40, 40, 40))
        );

        excludeTab.addTab("Excluir", excludePanel);

        painelAddCompTitulo2.setFont(new java.awt.Font("Segoe UI", 0, 24)); 
        painelAddCompTitulo2.setText("ALTERAR COMPROMISSOS:");

        descLabel1.setText("Descrição:");

        jLabel8.setText("Nome:");

        descCompAltTxt.setColumns(20);
        descCompAltTxt.setRows(5);
        jScrollPane4.setViewportView(descCompAltTxt);

        jLabel9.setText("Data:");

        dataCompAltTxt1.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.DateFormatter(java.text.DateFormat.getDateInstance(java.text.DateFormat.SHORT))));
        dataCompAltTxt1.setText("                /       /");
        dataCompAltTxt1.addActionListener(this::dataCompAltTxt1ActionPerformed);

        jLabel10.setText("Horário:");

        horarioAltTxt1.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.DateFormatter(java.text.DateFormat.getTimeInstance(java.text.DateFormat.SHORT))));
        horarioAltTxt1.addActionListener(this::horarioAltTxt1ActionPerformed);

        jLabel11.setText("Nome do contato:");

        jLabel12.setText("Telefone de contato:");

        jLabel13.setText("Situação:");

        pendCheckBoxAlt.setText("Pendente");
        pendCheckBoxAlt.addActionListener(this::pendCheckBoxAltActionPerformed);

        concCheckBoxAlt.setText("Concluído");
        concCheckBoxAlt.addActionListener(this::concCheckBoxAltActionPerformed);

        confAltBtn.setText("CONFIRMAR ALTERAÇÕES");
        confAltBtn.addActionListener(this::confAltBtnActionPerformed);

        javax.swing.GroupLayout alteraPanel1Layout = new javax.swing.GroupLayout(alteraPanel1);
        alteraPanel1.setLayout(alteraPanel1Layout);
        alteraPanel1Layout.setHorizontalGroup(
                alteraPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(alteraPanel1Layout.createSequentialGroup()
                                .addGap(44, 44, 44)
                                .addGroup(alteraPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel9)
                                        .addComponent(descLabel1)
                                        .addComponent(jLabel10)
                                        .addComponent(jLabel11)
                                        .addComponent(jLabel8)
                                        .addComponent(jLabel12)
                                        .addComponent(jLabel13))
                                .addGap(18, 18, 18)
                                .addGroup(alteraPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(alteraPanel1Layout.createSequentialGroup()
                                                .addComponent(pendCheckBoxAlt)
                                                .addGap(18, 18, 18)
                                                .addComponent(concCheckBoxAlt))
                                        .addGroup(alteraPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(nomeCompAltTxt1)
                                                .addComponent(jScrollPane4)
                                                .addComponent(contatoNameAltTxt1)
                                                .addComponent(telContatAltTxt1, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(horarioAltTxt1)
                                                .addComponent(dataCompAltTxt1))
                                        .addGroup(alteraPanel1Layout.createSequentialGroup()
                                                .addGap(27, 27, 27)
                                                .addComponent(painelAddCompTitulo2)))
                                .addContainerGap(87, Short.MAX_VALUE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, alteraPanel1Layout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(confAltBtn)
                                .addGap(40, 40, 40))
        );
        alteraPanel1Layout.setVerticalGroup(
                alteraPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(alteraPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(painelAddCompTitulo2)
                                .addGap(44, 44, 44)
                                .addGroup(alteraPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel8)
                                        .addComponent(nomeCompAltTxt1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(alteraPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(descLabel1))
                                .addGap(24, 24, 24)
                                .addGroup(alteraPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel9)
                                        .addComponent(dataCompAltTxt1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(27, 27, 27)
                                .addGroup(alteraPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel10)
                                        .addComponent(horarioAltTxt1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(28, 28, 28)
                                .addGroup(alteraPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel11)
                                        .addComponent(contatoNameAltTxt1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(25, 25, 25)
                                .addGroup(alteraPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel12)
                                        .addComponent(telContatAltTxt1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(alteraPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel13)
                                        .addComponent(pendCheckBoxAlt)
                                        .addComponent(concCheckBoxAlt))
                                .addGap(18, 18, 18)
                                .addComponent(confAltBtn)
                                .addContainerGap(19, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 660, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(alteraPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 498, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(alteraPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, Short.MAX_VALUE)))
        );

        excludeTab.addTab("Alterar", jPanel1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(excludeTab)
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(excludeTab)
        );

        pack();
    }
    
    private void excluirBtnActionPerformed(java.awt.event.ActionEvent evt) {
        excluirSelecionado();
    }

    private void confAltBtnActionPerformed(java.awt.event.ActionEvent evt) {
        confirmarAlteracao();
    }

    //evento que permite selecionar apenas um checkBox
    private void concCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {
        if (concCheckBox.isSelected()) {
            pendCheckBox.setEnabled(false);
            pendCheckBox.setSelected(false);
        } else {
            concCheckBox.setEnabled(true);
            pendCheckBox.setEnabled(true);
        }

    }
    //evento que permite selecionar apenas um checkBox
    private void pendCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {
        if (pendCheckBox.isSelected()) {
            concCheckBox.setEnabled(false);
            concCheckBox.setSelected(false);
        } else {
            pendCheckBox.setEnabled(true);
            concCheckBox.setEnabled(true);
        }
    }

    //evento que permite selecionar apenas um checkBox
    private void concCheckBoxAltActionPerformed(java.awt.event.ActionEvent evt) {
        if (concCheckBoxAlt.isSelected()) {
            pendCheckBoxAlt.setEnabled(false);
            pendCheckBoxAlt.setSelected(false);
        } else {
            concCheckBoxAlt.setEnabled(true);
            pendCheckBoxAlt.setEnabled(true);
        }
    }

    //evento que permite selecionar apenas um checkBox
    private void pendCheckBoxAltActionPerformed(java.awt.event.ActionEvent evt) {
        if (pendCheckBoxAlt.isSelected()) {
            concCheckBoxAlt.setEnabled(false);
            concCheckBoxAlt.setSelected(false);
        } else {
            pendCheckBoxAlt.setEnabled(true);
            concCheckBoxAlt.setEnabled(true);
        }
    }

    //formata o padrão das colunas exibidas na JTable de exibição
    private javax.swing.table.DefaultTableModel criarModelo(List<Compromisso> lista) {
        String[] colunas = {"Código", "Nome", "Descrição", "Data", "Horário", "Contato", "Telefone", "Situação"};
        javax.swing.table.DefaultTableModel modelo = new javax.swing.table.DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (Compromisso c : lista) {
            String dataFmt = c.getData() != null ? c.getData().format(FMT_DATA) : "";
            String horaFmt = c.getHorario() != null ? c.getHorario().format(FMT_HORA) : "";
            String sitFmt = Compromisso.CONCLUIDO.equals(c.getSituacao()) ? "Concluído" : "Pendente";
            modelo.addRow(new Object[]{
                c.getCodigo(),
                c.getNome(),
                c.getDescricao(),
                dataFmt,
                horaFmt,
                c.getNomeContato(),
                c.getTelefone(),
                sitFmt
            });
        }
        return modelo;
    }

    
    private void configurarTela() {
        logger.fine("Configurando componentes adicionais da tela");
        setTitle("Agenda de Compromissos");

        //formata os campos de entrada de data e hora (nas telas de cadastro e alterar)
        dataCompTxt.setFormatterFactory(new DefaultFormatterFactory(criarMascara("##/##/####")));
        horarioAddTxt.setFormatterFactory(new DefaultFormatterFactory(criarMascara("##:##")));
        dataCompAltTxt1.setFormatterFactory(new DefaultFormatterFactory(criarMascara("##/##/####")));
        horarioAltTxt1.setFormatterFactory(new DefaultFormatterFactory(criarMascara("##:##")));

        //configura o cabeçalho da página de cadastro
        filtroCombo = new JComboBox<>(new String[]{"Todos", "Pendentes", "Concluídos", "Atrasados", "Hoje", "Por data"});
        filtroDataTxt = new JFormattedTextField(criarMascara("##/##/####"));
        filtroDataTxt.setColumns(8);
        aplicarFiltroBtn = new JButton("Filtrar");
        JPanel barraFiltro = new JPanel(new FlowLayout(FlowLayout.CENTER));
        barraFiltro.add(new JLabel("Exibir:"));
        barraFiltro.add(filtroCombo);
        barraFiltro.add(new JLabel("Data:"));
        barraFiltro.add(filtroDataTxt);
        barraFiltro.add(aplicarFiltroBtn);

        TituloCompromissos.setHorizontalAlignment(JLabel.CENTER);
        JPanel topo = new JPanel(new BorderLayout());
        topo.add(TituloCompromissos, BorderLayout.NORTH);
        topo.add(barraFiltro, BorderLayout.SOUTH);

        //configura o rodapé da página de cadastro
        alterarSelBtn = new JButton("Alterar selecionado");
        concluirBtn = new JButton("Marcar como concluído");
        lembBtn = new JButton("Lembrete");
        JPanel barraAcoes = new JPanel(new FlowLayout(FlowLayout.CENTER));
        barraAcoes.add(alterarSelBtn);
        barraAcoes.add(concluirBtn);
        barraAcoes.add(lembBtn);

        JTablePanel.removeAll();
        JTablePanel.setLayout(new BorderLayout());
        JTablePanel.add(topo, BorderLayout.NORTH);
        JTablePanel.add(jScrollPane1, BorderLayout.CENTER);
        JTablePanel.add(barraAcoes, BorderLayout.SOUTH);

        jTable1.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jTable2.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        
        //configura o rodapé da tela de cadastro
        cadastrarBtn = new JButton("CADASTRAR");
        limparBtn = new JButton("LIMPAR");
        JPanel barraCad = new JPanel(new FlowLayout(FlowLayout.CENTER));
        barraCad.add(cadastrarBtn);
        barraCad.add(limparBtn);
        JPanel cadastroWrapper = new JPanel(new BorderLayout());
        excludeTab.setComponentAt(excludeTab.indexOfComponent(cadastroPanel), cadastroWrapper);
        cadastroWrapper.add(cadastroPanel, BorderLayout.CENTER);
        cadastroWrapper.add(barraCad, BorderLayout.SOUTH);
        cadastroPanel.setVisible(true);

        filtroCombo.addActionListener(e -> {
            logger.fine("Evento: filtro alterado para " + filtroCombo.getSelectedItem());
            aplicarFiltro();
        });
        aplicarFiltroBtn.addActionListener(e -> {
            logger.fine("Evento: clique em FILTRAR");
            aplicarFiltro();
        });
        cadastrarBtn.addActionListener(e -> cadastrar());
        limparBtn.addActionListener(e -> {
            logger.fine("Evento: clique em LIMPAR");
            limparCadastro();
        });
        alterarSelBtn.addActionListener(e -> carregarParaAlteracao());
        concluirBtn.addActionListener(e -> concluirSelecionado());
        lembBtn.addActionListener(e -> enviarLembrete());

        alterarSelBtn.addActionListener(e -> carregarParaAlteracao());
        concluirBtn.addActionListener(e -> concluirSelecionado());
        lembBtn.addActionListener(e -> enviarLembrete());

        //fecha a tela
        limparCadastro();
        limparAlteracao();
        carregarTabelas();
        pack();
        setLocationRelativeTo(null);
    }

    //formata entrada de texto de data e de horário
    private MaskFormatter criarMascara(String mascara) {
        try {
            MaskFormatter mf = new MaskFormatter(mascara);
            mf.setPlaceholderCharacter('_');
            return mf;
        } catch (ParseException ex) {
            logger.severe("Máscara inválida: " + mascara);
            return null;
        }
    }

    //carrega as informações na JTable
    private void carregarTabelas() {
        logger.fine("Recarregando tabelas");
        aplicarFiltro();
        try {
            listaExclusao = dao.listarTodos();
            jTable2.setModel(criarModelo(listaExclusao));
        } catch (Exception ex) {
            erro("Erro ao carregar compromissos", ex);
        }
    }

    //configurando a lista de status dos eventos e selecionando de acordo com a sua situação ou data
    private void aplicarFiltro() {
        if (filtroCombo == null) {
            return;
        }
        String filtro = (String) filtroCombo.getSelectedItem();
        logger.fine("Aplicando filtro: " + filtro);
        try {
            List<Compromisso> lista;
            switch (filtro) {
                case "Pendentes":
                    lista = dao.listarPorSituacao(Compromisso.PENDENTE);
                    break;
                case "Concluídos":
                    lista = dao.listarPorSituacao(Compromisso.CONCLUIDO);
                    break;
                case "Atrasados":
                    lista = dao.listarAtrasados();
                    break;
                case "Hoje":
                    lista = dao.listarPorData(LocalDate.now());
                    break;
                case "Por data":
                    lista = dao.listarPorData(LocalDate.parse(filtroDataTxt.getText().trim(), FMT_DATA));
                    break;
                default:
                    lista = dao.listarTodos();
            }
            listaVisualizar = lista;
            jTable1.setModel(criarModelo(lista));
        } catch (DateTimeParseException ex) {
            logger.warning("Data do filtro inválida: " + filtroDataTxt.getText());
            JOptionPane.showMessageDialog(this, "Data do filtro inválida. Use dd/mm/aaaa.",
                    "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            erro("Erro ao filtrar compromissos", ex);
        }
    }

    //validação das informações inseridas nas telas que pedem informação do usuário, tanto a de cadastro quanto a de alterar
    private Compromisso montarCompromisso(JTextField nome, JTextArea desc, JFormattedTextField data,
            JFormattedTextField hora, JTextField contato, JTextField tel, JCheckBox conc) {
        Compromisso c = new Compromisso();
        if (nome.getText().trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do compromisso.");
        }
        c.setNome(nome.getText().trim());
        c.setDescricao(desc.getText().trim());
        try {
            c.setData(LocalDate.parse(data.getText().trim(), FMT_DATA));
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Data inválida. Use dd/mm/aaaa.");
        }
        try {
            c.setHorario(LocalTime.parse(hora.getText().trim(), FMT_HORA));
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Horário inválido. Use hh:mm.");
        }
        c.setNomeContato(contato.getText().trim());
        String digitos = tel.getText().replaceAll("\\D", "");
        if (digitos.length() < 10 || digitos.length() > 13) {
            throw new IllegalArgumentException("Telefone inválido. Informe DDD + número (ex.: 31999399999).");
        }
        c.setTelefone(digitos);
        c.setSituacao(conc.isSelected() ? Compromisso.CONCLUIDO : Compromisso.PENDENTE);
        return c;
    }

    //limpa as informaçoes inseridas
    private void limparCadastro() {
        nomeCompTxt.setText("");
        descCompTxt.setText("");
        dataCompTxt.setValue(null);
        horarioAddTxt.setValue(null);
        contatoNameAddTxt.setText("");
        telContatAddTxt.setText("");
        pendCheckBox.setSelected(false);
        concCheckBox.setSelected(false);
        pendCheckBox.setEnabled(true);
        concCheckBox.setEnabled(true);
    }

    //limpa as informaçoes inseridas
    private void limparAlteracao() {
        nomeCompAltTxt1.setText("");
        descCompAltTxt.setText("");
        dataCompAltTxt1.setValue(null);
        horarioAltTxt1.setValue(null);
        contatoNameAltTxt1.setText("");
        telContatAltTxt1.setText("");
        pendCheckBoxAlt.setSelected(false);
        concCheckBoxAlt.setSelected(false);
        pendCheckBoxAlt.setEnabled(true);
        concCheckBoxAlt.setEnabled(true);
        codigoEmEdicao = null;
    }

    //chama a classe "CadastrarCommand" e submete a informação ao banco de dados
    private void cadastrar() {
        logger.fine("Evento: clique em CADASTRAR");
        try {
            Compromisso c = montarCompromisso(nomeCompTxt, descCompTxt, dataCompTxt, horarioAddTxt,contatoNameAddTxt, telContatAddTxt, concCheckBox);
            invoker.executar(new CadastrarCommand(dao, c));
            JOptionPane.showMessageDialog(this, "Compromisso cadastrado com sucesso!");
            limparCadastro();
            carregarTabelas();
        } catch (IllegalArgumentException ex) {
            logger.warning("Validação falhou: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            erro("Erro ao cadastrar compromisso", ex);
        }
    }

    //carrega as informações do compromisso selecionado para a aba de alteração
    private void carregarParaAlteracao() {
        logger.fine("Evento: clique em ALTERAR SELECIONADO");
        int linha = jTable1.getSelectedRow();
        if (linha < 0 || linha >= listaVisualizar.size()) {
            JOptionPane.showMessageDialog(this, "Selecione um compromisso na tabela.", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Compromisso c = listaVisualizar.get(linha);
        codigoEmEdicao = c.getCodigo();
        nomeCompAltTxt1.setText(c.getNome());
        descCompAltTxt.setText(c.getDescricao());
        dataCompAltTxt1.setText(c.getData() != null ? c.getData().format(FMT_DATA) : "");
        horarioAltTxt1.setText(c.getHorario() != null ? c.getHorario().format(FMT_HORA) : "");
        contatoNameAltTxt1.setText(c.getNomeContato());
        telContatAltTxt1.setText(c.getTelefone());

        boolean concluido = Compromisso.CONCLUIDO.equals(c.getSituacao());
        concCheckBoxAlt.setSelected(concluido);
        pendCheckBoxAlt.setSelected(!concluido);
        concCheckBoxAlt.setEnabled(!concluido);
        pendCheckBoxAlt.setEnabled(concluido);

        excludeTab.setSelectedComponent(jPanel1);
    }

    //chama a classe "AlterarCommand" e submete a informação ao banco de dados
    private void confirmarAlteracao() {
        logger.fine("Evento: clique em CONFIRMAR ALTERAÇÕES");
        if (codigoEmEdicao == null) {
            JOptionPane.showMessageDialog(this,"Na aba Visualizar, selecione um compromisso e clique em \"Alterar selecionado\".", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Compromisso c = montarCompromisso(nomeCompAltTxt1, descCompAltTxt, dataCompAltTxt1, horarioAltTxt1, contatoNameAltTxt1, telContatAltTxt1, concCheckBoxAlt);
            c.setCodigo(codigoEmEdicao);
            invoker.executar(new trabalhopratico.controller.AlterarCommand(dao, c));
            JOptionPane.showMessageDialog(this, "Compromisso alterado com sucesso!");
            limparAlteracao();
            carregarTabelas();
            excludeTab.setSelectedComponent(JTablePanel);
        } catch (IllegalArgumentException ex) {
            logger.warning("Validação falhou: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            erro("Erro ao alterar compromisso", ex);
        }
    }

    //marca o evento selecionado como concluído
    private void concluirSelecionado() {
        logger.fine("Evento: clique em MARCAR COMO CONCLUÍDO");
        int linha = jTable1.getSelectedRow();
        if (linha < 0 || linha >= listaVisualizar.size()) {
            JOptionPane.showMessageDialog(this, "Selecione um compromisso na tabela.", "Atenção",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        Compromisso c = listaVisualizar.get(linha);
        try {
            c.setSituacao(Compromisso.CONCLUIDO);
            invoker.executar(new trabalhopratico.controller.AlterarCommand(dao, c));
            JOptionPane.showMessageDialog(this, "Compromisso marcado como concluído!");
            carregarTabelas();
        } catch (Exception ex) {
            erro("Erro ao concluir compromisso", ex);
        }
    }

    //exclui o evento selecionado
    private void excluirSelecionado() {
        logger.fine("Evento: clique em EXCLUIR");
        int linha = jTable2.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione a linha do compromisso que deseja excluir.",
                    "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Compromisso c = listaExclusao.get(linha);

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir o compromisso \"" + c.getNome() + "\"?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION
        );
        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            invoker.executar(new ExcluirCommand(dao, c));
            JOptionPane.showMessageDialog(this, "Compromisso excluído com sucesso!");
            carregarTabelas();
        } catch (Exception ex) {
            erro("Erro ao excluir compromisso", ex);
        }
    }

    //configura o lembrete com as informações do evento selecionado
    private void enviarLembrete() {
        logger.fine("Evento: clique em LEMBRETE");
        int linha = jTable1.getSelectedRow();
        if (linha < 0 || linha >= listaVisualizar.size()) {
            JOptionPane.showMessageDialog(this, "Selecione um compromisso na tabela.", "Atenção",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Compromisso c = listaVisualizar.get(linha);

            String dataFmt = c.getData() != null ? c.getData().format(FMT_DATA) : "não informada";
            String horaFmt = c.getHorario() != null ? c.getHorario().format(FMT_HORA) : "não informado";
            String situacaoFmt = Compromisso.CONCLUIDO.equals(c.getSituacao()) ? "Concluído" : "Pendente";

            StringBuilder msg = new StringBuilder();
            msg.append("Lembrete de Compromisso\n\n");
            if (c.getNomeContato() != null && !c.getNomeContato().isBlank()) {
                msg.append("Olá, ").append(c.getNomeContato().trim()).append("!\n");
            }
            msg.append("Compromisso: ").append(c.getNome()).append("\n");
            msg.append("Data: ").append(dataFmt).append("\n");
            msg.append("Horário: ").append(horaFmt).append("\n");
            msg.append("Situação: ").append(situacaoFmt).append("\n");
            if (c.getDescricao() != null && !c.getDescricao().isBlank()) {
                msg.append("Descrição: ").append(c.getDescricao().trim()).append("\n");
            }
            if (c.getTelefone() != null && !c.getTelefone().isBlank()) {
                msg.append("Telefone: ").append(c.getTelefone().trim()).append("\n");
            }

            javax.swing.JTextArea areaTexto = new javax.swing.JTextArea(msg.toString().trim(), 9, 36);
            areaTexto.setEditable(false);
            areaTexto.setLineWrap(true);
            areaTexto.setWrapStyleWord(true);

            JOptionPane.showMessageDialog(this, new javax.swing.JScrollPane(areaTexto), "Lembrete", JOptionPane.INFORMATION_MESSAGE
            );
        } catch (Exception ex) {
            erro("Erro ao gerar lembrete", ex);
        }
    }

    //tela de erro genérico
    private void erro(String mensagem, Exception ex) {
        logger.log(Level.SEVERE, mensagem + ": " + ex.getMessage(), ex);
        JOptionPane.showMessageDialog(this, mensagem + ":\n" + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new TelaPrincipal().setVisible(true));

    }
    private javax.swing.JPanel JTablePanel;
    private javax.swing.JLabel TituloCompromissos;
    private javax.swing.JPanel alteraPanel1;
    private javax.swing.JPanel cadastroPanel;
    private javax.swing.JCheckBox concCheckBox;
    private javax.swing.JCheckBox concCheckBoxAlt;
    private javax.swing.JButton confAltBtn;
    private javax.swing.JTextField contatoNameAddTxt;
    private javax.swing.JTextField contatoNameAltTxt1;
    private javax.swing.JFormattedTextField dataCompAltTxt1;
    private javax.swing.JFormattedTextField dataCompTxt;
    private javax.swing.JTextArea descCompAltTxt;
    private javax.swing.JTextArea descCompTxt;
    private javax.swing.JLabel descLabel;
    private javax.swing.JLabel descLabel1;
    private javax.swing.JPanel excludePanel;
    private javax.swing.JTabbedPane excludeTab;
    private javax.swing.JButton excluirBtn;
    private javax.swing.JFormattedTextField horarioAddTxt;
    private javax.swing.JFormattedTextField horarioAltTxt1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField nomeCompAltTxt1;
    private javax.swing.JTextField nomeCompTxt;
    private javax.swing.JLabel painelAddCompTitulo;
    private javax.swing.JLabel painelAddCompTitulo1;
    private javax.swing.JLabel painelAddCompTitulo2;
    private javax.swing.JCheckBox pendCheckBox;
    private javax.swing.JCheckBox pendCheckBoxAlt;
    private javax.swing.JTextField telContatAddTxt;
    private javax.swing.JTextField telContatAltTxt1;
}
