import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import javax.swing.*;
public class GestorAcademicoGUI extends JFrame{
    private JLabel Curso, Fase, NotaContinua,NotaParcial, PesoContinua, PesoParcial;
    private JTextField txtCurso, txtNumFase,txtNotaContinua,txtNotaParcial,txtPesoContinua,txtPesoParcial;
    private JButton btnCurso, btnFase, btnEliminarCurso, btnGuardar, btnCargar,btnBorrar,btnBuscar;
    private JPanel PanelCursos,SummaryCourses;
    private JComboBox<String> ComboCursos;
    private GestorAcademico gestor = new GestorAcademico();
    public GestorAcademicoGUI(){
        setIconImage(new ImageIcon(getClass().getResource("/img/icono.jpg")).getImage());
        setSize(Toolkit.getDefaultToolkit().getScreenSize());
        setLocationRelativeTo(null);
        setTitle("AppCu");
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        createsContents();
        setVisible(true);
    }  
    private void createsContents(){
        JPanel Titulo =  new JPanel(new BorderLayout());
            JLabel nombreAPP = new JLabel("Bienvenido a AppCU, esperamos que este pasando un bonito dia...",SwingConstants.CENTER);
            nombreAPP.setFont(new Font("Segoe UI",Font.BOLD,20));
            nombreAPP.setForeground(Color.WHITE);
            JLabel Advertencia = new JLabel("Prohibido su venta",SwingConstants.CENTER);
            Advertencia.setFont(new Font("Segoe UI",Font.BOLD,16));
            Advertencia.setForeground(Color.RED);
            Titulo.setBackground(new Color(27, 54, 93));
        Titulo.add(nombreAPP,BorderLayout.NORTH);
        Titulo.add(Advertencia,BorderLayout.SOUTH);
        add(Titulo,BorderLayout.NORTH);
        JPanel Body = new JPanel(new GridLayout(1,2));
        JPanel LeftPanel = new JPanel(new BorderLayout());
            JPanel MenuPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
                JPanel NewCourse = new JPanel();
                    JPanel NewCourseElements = new JPanel(new GridLayout(3,1));
                        JPanel NewCourseName = new JPanel();
                            Curso = new JLabel("Nombre del curso:");
                            Curso.setFont(new Font(Curso.getFont().getFontName(),Curso.getFont().getStyle(),15));
                            NewCourseName.add(Curso);
                        JPanel NewCourseTXT = new JPanel();
                            txtCurso = new JTextField(20);
                            txtCurso.setFont(new Font(txtCurso.getFont().getName(),txtCurso.getFont().getStyle(),txtCurso.getFont().getSize()+2));
                            NewCourseTXT.add(txtCurso);
                    NewCourseElements.add(NewCourseName);
                    NewCourseElements.add(NewCourseTXT);
                        JPanel ButtonCourse = new JPanel();
                            btnCurso = new JButton("Agregar Curso");
                            btnCurso.setFont(new Font(btnCurso.getFont().getName(),btnCurso.getFont().getStyle(),btnCurso.getFont().getSize()+2));
                            btnCurso.setBackground(new Color(197, 160, 89));
                            btnCurso.setForeground(Color.BLACK);
                            btnCurso.addActionListener(e -> {
                                    String nombre = txtCurso.getText().trim().toUpperCase();
                                    if(gestor.getListaCursos().size()>=14){
                                        JOptionPane.showMessageDialog(GestorAcademicoGUI.this, "Se alcanzo el límite de cursos, elimine antes de agregar","Cursos",JOptionPane.INFORMATION_MESSAGE);
                                    }
                                    else{
                                        if(gestor.buscarCurso(nombre)!=null){
                                            JOptionPane.showMessageDialog(GestorAcademicoGUI.this, "Este curso ya existe","Cursos",JOptionPane.INFORMATION_MESSAGE);
                                            txtCurso.setText("");
                                        }
                                        else{
                                            if((nombre.isEmpty())){
                                                JOptionPane.showMessageDialog(GestorAcademicoGUI.this, "Ingrese el nombre del curso","Cursos",JOptionPane.INFORMATION_MESSAGE);
                                            }
                                            else{
                                                Curso curso = new Curso(nombre);
                                                for (int i=0;i<3;i++){
                                                    curso.agregarFase(new Fase(i+1, new NotaContinua(1,-1),new ExamenParcial(i+1,1,-1)));
                                                }
                                                gestor.agregarCurso(curso);
                                                txtCurso.setText("");
                                                if(!gestor.getListaCursos().isEmpty()){
                                                    NewFaseEnabled(true);
                                                }
                                                actualizarPanelCursos();
                                                actualizarComboCursos();
                                                actualizarCurrentStatus();                        
                                            }
                                        }
                                    }
                                });
                            btnCurso.setFocusPainted(false);
                            ButtonCourse.add(btnCurso);
                    NewCourseElements.add(ButtonCourse);
                NewCourse.add(NewCourseElements);
            MenuPanel.add(NewCourse);

                JPanel NewFase = new JPanel();
                    JPanel NewFaseElements = new JPanel(new GridLayout(7,1));
                        JPanel NewFaseComboBox = new JPanel();
                            ComboCursos = new JComboBox<>();
                            ComboCursos.setFont(new Font(ComboCursos.getFont().getName(),ComboCursos.getFont().getStyle(),ComboCursos.getFont().getSize()+2));
                            int altoPorDefecto = (int)ComboCursos.getPreferredSize().getHeight();
                            ComboCursos.setPreferredSize(new Dimension(300,altoPorDefecto));
                            ComboCursos.setEnabled(false);
                            btnEliminarCurso = new JButton("Eliminar");
                            btnEliminarCurso.setFont(new Font(btnEliminarCurso.getFont().getName(),btnEliminarCurso.getFont().getStyle(),btnEliminarCurso.getFont().getSize()+2));
                            btnEliminarCurso.setEnabled(false);
                            btnEliminarCurso.addActionListener(e->{
                                    String nombreCurso = (String) ComboCursos.getSelectedItem();
                                    if(nombreCurso.equals("Seleccione un curso")){
                                        JOptionPane.showMessageDialog(GestorAcademicoGUI.this, "Seleccione un curso para poder eliminar","Curso",JOptionPane.INFORMATION_MESSAGE);
                                    }
                                    else{
                                        gestor.eliminarCurso(nombreCurso);
                                        actualizarInterfaz();
                                        if(gestor.getListaCursos().isEmpty()){
                                            NewFaseEnabled(false);
                                        }
                                    }
                                }
                            );
                            btnEliminarCurso.setFocusPainted(false);
                            NewFaseComboBox.add(ComboCursos);
                            NewFaseComboBox.add(btnEliminarCurso);
                        NewFaseElements.add(NewFaseComboBox);
                        JPanel NewFaseNum = new JPanel();   
                            Fase = new JLabel("N. de la fase:  ");
                            Fase.setFont(new Font(Fase.getFont().getName(),Fase.getFont().getStyle(),Fase.getFont().getSize()+2));
                            txtNumFase = new JTextField(5);
                            txtNumFase.setFont(new Font(txtNumFase.getFont().getName(),txtNumFase.getFont().getStyle(),txtNumFase.getFont().getSize()+2));
                            txtNumFase.setEditable(false);
                            NewFaseNum.add(Fase);
                            NewFaseNum.add(txtNumFase);
                        NewFaseElements.add(NewFaseNum);
                        JPanel NewFaseNotaParcial = new JPanel();
                            NotaParcial = new JLabel("Nota Parcial:   ");
                            NotaParcial.setFont(new Font(NotaParcial.getFont().getName(),NotaParcial.getFont().getStyle(),NotaParcial.getFont().getSize()+2));
                            txtNotaParcial = new JTextField(5);
                            txtNotaParcial.setFont(new Font(txtNotaParcial.getFont().getName(),txtNotaParcial.getFont().getStyle(),txtNotaParcial.getFont().getSize()+2));
                            txtNotaParcial.setEditable(false);
                            NewFaseNotaParcial.add(NotaParcial);
                            NewFaseNotaParcial.add(txtNotaParcial);
                        NewFaseElements.add(NewFaseNotaParcial);
                        JPanel NewFasePesoParcial = new JPanel();
                            PesoParcial = new JLabel("Peso Parcial:   ");
                            PesoParcial.setFont(new Font(PesoParcial.getFont().getName(),PesoParcial.getFont().getStyle(),PesoParcial.getFont().getSize()+2));
                            txtPesoParcial = new JTextField(5);
                            txtPesoParcial.setFont(new Font(txtPesoParcial.getFont().getName(),txtPesoParcial.getFont().getStyle(),txtPesoParcial.getFont().getSize()+2));
                            txtPesoParcial.setEditable(false);
                            NewFasePesoParcial.add(PesoParcial);
                            NewFasePesoParcial.add(txtPesoParcial);
                        NewFaseElements.add(NewFasePesoParcial);
                        JPanel NewFaseNotaContinua = new JPanel();
                            NotaContinua = new JLabel("Nota Continua:");
                            NotaContinua.setFont(new Font(NotaContinua.getFont().getName(),NotaContinua.getFont().getStyle(),NotaContinua.getFont().getSize()+2));
                            txtNotaContinua = new JTextField(5);
                            txtNotaContinua.setFont(new Font(txtNotaContinua.getFont().getName(),txtNotaContinua.getFont().getStyle(),txtNotaContinua.getFont().getSize()+2));
                            txtNotaContinua.setEditable(false);
                            NewFaseNotaContinua.add(NotaContinua);
                            NewFaseNotaContinua.add(txtNotaContinua);
                        NewFaseElements.add(NewFaseNotaContinua);
                        JPanel NewFasePesoContinua = new JPanel();
                            PesoContinua = new JLabel("Peso Continua:"); 
                            PesoContinua.setFont(new Font(PesoContinua.getFont().getName(),PesoContinua.getFont().getStyle(),PesoContinua.getFont().getSize()+2));
                            txtPesoContinua = new JTextField(5);
                            txtPesoContinua.setFont(new Font(txtPesoContinua.getFont().getName(),txtPesoContinua.getFont().getStyle(),txtPesoContinua.getFont().getSize()+2));
                            txtPesoContinua.setEditable(false);
                            NewFasePesoContinua.add(PesoContinua);
                            NewFasePesoContinua.add(txtPesoContinua);
                        NewFaseElements.add(NewFasePesoContinua);
                        JPanel ButtonFase = new JPanel();
                            btnFase = new JButton("Registrar / Modificar Nota(s)");
                            btnFase.setFont(new Font(btnFase.getFont().getName(),btnFase.getFont().getStyle(),btnFase.getFont().getSize()+2));
                            btnFase.setEnabled(false);
                            btnFase.setBackground(new Color(197, 160, 89));
                            btnFase.setForeground(Color.BLACK);
                            btnFase.addActionListener(e -> {
                                    int nFase;
                                    double NP,NC,PNP,PNC;
                                    try {
                                        if(((String)ComboCursos.getSelectedItem()).equals("Seleccione un curso")){
                                            JOptionPane.showMessageDialog(GestorAcademicoGUI.this, "Selecione un curso");
                                        }
                                        else if(txtNumFase.getText().isEmpty()){
                                            JOptionPane.showMessageDialog(GestorAcademicoGUI.this, "Ingrese el número de fase");
                                        }
                                        else {
                                            nFase = Integer.parseInt(txtNumFase.getText());
                                            String nombre = (String) ComboCursos.getSelectedItem();
                                            Curso curso = gestor.buscarCurso(nombre);
                                            if(nFase>curso.getListaFases().size()){
                                                JOptionPane.showMessageDialog(GestorAcademicoGUI.this, "Ingrese un número de fase del 1-3");
                                            }
                                            else{
                                                if (!txtNotaParcial.getText().isEmpty() && !txtPesoParcial.getText().isEmpty() && !txtNotaContinua.getText().isEmpty() && !txtPesoContinua.getText().isEmpty()){
                                                    NP = Double.parseDouble(txtNotaParcial.getText());
                                                    PNP = Double.parseDouble(txtPesoParcial.getText());
                                                    NC = Double.parseDouble(txtNotaContinua.getText());
                                                    PNC = Double.parseDouble(txtPesoContinua.getText());
                                                    curso.registrarParcial(NP, PNP, nFase);
                                                    curso.registrarContinua(NC, PNC, nFase);
                                                    txtNumFase.setText("");
                                                    txtNotaParcial.setText("");
                                                    txtNotaContinua.setText("");
                                                    txtPesoContinua.setText("");
                                                    txtPesoParcial.setText("");
                                                }
                                                else if(txtNotaParcial.getText().isEmpty() && txtPesoParcial.getText().isEmpty() && !txtNotaContinua.getText().isEmpty() && !txtPesoContinua.getText().isEmpty()){
                                                    NC = Double.parseDouble(txtNotaContinua.getText());
                                                    PNC = Double.parseDouble(txtPesoContinua.getText());
                                                    curso.registrarContinua(NC, PNC, nFase);
                                                    txtNumFase.setText("");
                                                    txtNotaContinua.setText("");
                                                    txtPesoContinua.setText("");
                                                }
                                                else if (!txtNotaParcial.getText().isEmpty() && !txtPesoParcial.getText().isEmpty() && txtNotaContinua.getText().isEmpty() && txtPesoContinua.getText().isEmpty()){
                                                    NP = Double.parseDouble(txtNotaParcial.getText());
                                                    PNP = Double.parseDouble(txtPesoParcial.getText());
                                                    curso.registrarParcial(NP, PNP, nFase);
                                                    txtNumFase.setText("");
                                                    txtNotaParcial.setText("");
                                                    txtPesoParcial.setText("");
                                                }
                                                else{
                                                    JOptionPane.showMessageDialog(GestorAcademicoGUI.this,"Ingrese al menos una evalución con su peso correspondiente");
                                                }
                                                if(ExamenSustitutorio.esElegible(curso.getListaFases()) && !curso.isDistribucionPesosCorrecto()){
                                                    JOptionPane.showMessageDialog(GestorAcademicoGUI.this,"Verifique los pesos del curso "+nombre);
                                                }
                                            }
                                        }
                                    } catch (NumberFormatException ex) {
                                        JOptionPane.showMessageDialog(GestorAcademicoGUI.this, "Ingrese numeros, no letras");
                                    } 
                                    finally{
                                        actualizarPanelCursos();
                                        actualizarCurrentStatus();
                                    }
                                }
                            );
                            btnFase.setFocusPainted(false);
                            ButtonFase.add(btnFase);
                    NewFaseElements.add(ButtonFase);
                NewFase.add(NewFaseElements);
            MenuPanel.add(NewFase);
        LeftPanel.add(MenuPanel,BorderLayout.NORTH);
            JPanel CurrentStatus = new JPanel(new BorderLayout(0, 10));
            CurrentStatus.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            JLabel SummaryCoursesMensaje = new JLabel("Estado Actual de los Cursos del Semestre", SwingConstants.CENTER);
            SummaryCoursesMensaje.setFont(new Font("SansSerif", Font.BOLD, 17));
            SummaryCoursesMensaje.setForeground(new Color(27, 54, 93));

            SummaryCourses = new JPanel(new GridLayout(0, 1, 12, 12)); 
            JPanel contenedorWrapper = new JPanel(new BorderLayout());
            contenedorWrapper.add(SummaryCourses, BorderLayout.NORTH); 

            JScrollPane scrollStatus = new JScrollPane(contenedorWrapper);
            scrollStatus.setBorder(null);
            scrollStatus.getVerticalScrollBar().setUnitIncrement(12);

            CurrentStatus.add(SummaryCoursesMensaje, BorderLayout.NORTH);
            CurrentStatus.add(scrollStatus, BorderLayout.CENTER);
        LeftPanel.add(CurrentStatus,BorderLayout.CENTER);
        JPanel RightPanel = new JPanel(new BorderLayout());
            PanelCursos = new JPanel(new GridLayout(0,2,15,5));
            JPanel panelIntermedioCursos = new JPanel();
            panelIntermedioCursos.add(PanelCursos);
            JScrollPane ScrollCursos = new JScrollPane(panelIntermedioCursos);
            JLabel PanelCursosMensaje = new JLabel("Lista de Cursos del Semestre");
            PanelCursosMensaje.setFont(new Font("SansSerif", Font.BOLD, 17));
            PanelCursosMensaje.setForeground(new Color(27, 54, 93));
            JPanel btnArchivos= new JPanel();
                btnGuardar = new JButton("Guardar");
                btnGuardar.setFont(new Font(btnGuardar.getFont().getName(),btnGuardar.getFont().getStyle(),btnGuardar.getFont().getSize()+2));
                btnGuardar.setBackground(new Color(197, 160, 89));
                btnGuardar.setForeground(Color.BLACK);
                btnGuardar.addActionListener(e -> {
                        JPanel panel= new JPanel(new GridLayout(0,1,0,5));
                        JLabel lNombre = new JLabel("Ingrese el nombre del archivo: ");
                        lNombre.setFont(new Font(lNombre.getFont().getName(),lNombre.getFont().getStyle(),lNombre.getFont().getSize()+2));
                        JTextField txtNombre = new JTextField(15);
                        txtNombre.setFont(new Font(txtNombre.getFont().getName(),txtNombre.getFont().getStyle(),txtNombre.getFont().getSize()+2));
                        panel.add(lNombre);
                        panel.add(txtNombre);  
                        int opcion = JOptionPane.showConfirmDialog(GestorAcademicoGUI.this,panel,"Guardar",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
                        if(opcion == JOptionPane.OK_OPTION){
                            String nombre = txtNombre.getText();
                            if((nombre == null || nombre.equals("") || nombre.equals(" "))){
                                JOptionPane.showMessageDialog(GestorAcademicoGUI.this,"Nombre vacío, ingrese el nombre y vuelva a intentarlo","Guardar",JOptionPane.ERROR_MESSAGE);
                            }
                            else{
                                try{
                                    gestor.setNombre(nombre);
                                    GestorArchivos.guardar(nombre, gestor);
                                }catch(IOException a){
                                    JOptionPane.showMessageDialog(GestorAcademicoGUI.this, "Error al guardar "+a.getMessage(),"Guardado",JOptionPane.ERROR_MESSAGE);
                                }
                                finally{
                                    gestor = new GestorAcademico();
                                    JOptionPane.showMessageDialog(GestorAcademicoGUI.this, "Se guardo correctamente","Guardar",JOptionPane.INFORMATION_MESSAGE);
                                }
                                actualizarInterfaz();
                                NewFaseEnabled(false);
                            }
                        }
                    }
                );
                btnCargar = new JButton("Cargar");
                btnCargar.setFont(new Font(btnCargar.getFont().getName(),btnCargar.getFont().getStyle(),btnCargar.getFont().getSize()+2));
                btnCargar.setBackground(new Color(197, 160, 89));
                btnCargar.setForeground(Color.BLACK);
                btnCargar.addActionListener(e -> {
                        JPanel panel= new JPanel(new GridLayout(0,1,0,5));
                        JLabel lNombre = new JLabel("Ingrese el nombre del archivo: ");
                        lNombre.setFont(new Font(lNombre.getFont().getName(),lNombre.getFont().getStyle(),lNombre.getFont().getSize()+2));
                        JTextField txtNombre = new JTextField(15);
                        txtNombre.setFont(new Font(txtNombre.getFont().getName(),txtNombre.getFont().getStyle(),txtNombre.getFont().getSize()+2));
                        panel.add(lNombre);
                        panel.add(txtNombre);  
                        int opcion = JOptionPane.showConfirmDialog(GestorAcademicoGUI.this,panel,"Cargar",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
                        if (opcion == JOptionPane.OK_OPTION){
                            String nombre = txtNombre.getText();
                            if(nombre == null||nombre.trim().isEmpty()){
                                JOptionPane.showConfirmDialog(GestorAcademicoGUI.this, "Nombre vacío, ingrese el nombre y vuelva a intentarlo","Cargar",JOptionPane.ERROR_MESSAGE);
                            }
                            else{
                                try{
                                    gestor = GestorArchivos.cargar(nombre.trim());
                                    if(!gestor.getListaCursos().isEmpty()){
                                        NewFaseEnabled(true);
                                    }
                                    else{
                                        NewFaseEnabled(false);
                                    }
                                    actualizarInterfaz();
                                    JOptionPane.showMessageDialog(GestorAcademicoGUI.this, "Se cargo correctamente","Cargar",JOptionPane.INFORMATION_MESSAGE);
                                }catch(IOException a){
                                    JOptionPane.showMessageDialog(GestorAcademicoGUI.this, "No se encontro el archivo","Cargar", JOptionPane.ERROR_MESSAGE);
                                }catch(ClassNotFoundException cls){
                                    System.out.println("Clase GestorAcademico Inexistente");
                                }
                            }
                        }
                    }
                );
                btnBorrar = new JButton("Borrar");
                btnBorrar.setFont(new Font(btnBorrar.getFont().getName(),btnBorrar.getFont().getStyle(),btnBorrar.getFont().getSize()+2));
                btnBorrar.setBackground(new Color(197, 160, 89));
                btnBorrar.setForeground(Color.BLACK);
                btnBorrar.addActionListener(e -> {
                        JPanel panel= new JPanel(new GridLayout(0,1,0,5));
                        JLabel lNombre = new JLabel("Ingrese el nombre del archivo: ");
                        lNombre.setFont(new Font(lNombre.getFont().getName(),lNombre.getFont().getStyle(),lNombre.getFont().getSize()+2));
                        JTextField txtNombre = new JTextField(15);
                        txtNombre.setFont(new Font(txtNombre.getFont().getName(),txtNombre.getFont().getStyle(),txtNombre.getFont().getSize()+2));
                        panel.add(lNombre);
                        panel.add(txtNombre);  
                        int opcion = JOptionPane.showConfirmDialog(GestorAcademicoGUI.this,panel,"Borrar",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
                        if (opcion == JOptionPane.OK_OPTION){
                            String nombre = txtNombre.getText();
                            if (nombre == null || nombre.trim().isEmpty()) {
                                JOptionPane.showMessageDialog(GestorAcademicoGUI.this,"Nombre vacío, ingrese el nombre y vuelva a intentarlo", "Borrar", JOptionPane.ERROR_MESSAGE);
                            } else if (!GestorArchivos.existe(nombre.trim())) {
                                JOptionPane.showMessageDialog(GestorAcademicoGUI.this,"No se encontro el archivo", "Borrar", JOptionPane.ERROR_MESSAGE);
                            } else {
                                int respuesta = JOptionPane.showConfirmDialog(GestorAcademicoGUI.this,"Está seguro?, una vez confirmado no se podrá recuperar el archivo", "Borrar", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
                                if (respuesta == JOptionPane.YES_OPTION) {
                                    try {
                                        if (GestorArchivos.borrar(nombre.trim())) {
                                            JOptionPane.showMessageDialog(GestorAcademicoGUI.this,"Se elimino correctamente del equipo", "Borrar", JOptionPane.INFORMATION_MESSAGE);
                                            if(gestor.getNombre().toUpperCase().equals(nombre.toUpperCase())){
                                                gestor = new GestorAcademico();
                                                actualizarInterfaz();
                                            }
                                        }
                                    } catch (IOException ex) {
                                        JOptionPane.showMessageDialog(GestorAcademicoGUI.this,"No se pudo eliminar el archivo: " + ex.getMessage(), "Borrar", JOptionPane.ERROR_MESSAGE);
                                    }
                                }
                            }
                        }
                    });
                btnBuscar = new JButton("Buscar");
                btnBuscar.setFont(new Font(btnBuscar.getFont().getName(),btnBuscar.getFont().getStyle(),btnBuscar.getFont().getSize()+2));
                btnBuscar.setBackground(new Color(197, 160, 89));
                btnBuscar.setForeground(Color.BLACK);
                btnBuscar.addActionListener(e -> {
                        AsignaturaDAO dao = new AsignaturaDAO();
                        ArrayList<String> escuelas = dao.obtenerEscuelasProfesionales();

                        if (escuelas.isEmpty()) {
                            JOptionPane.showMessageDialog(this,
                                    "No se encontraron escuelas profesionales en la base de datos.",
                                    "Sin resultados",
                                    JOptionPane.WARNING_MESSAGE);
                            return;
                        }


                        JComboBox<String> comboEscuelas = new JComboBox<>(escuelas.toArray(new String[0]));
                        comboEscuelas.setFont(new Font(comboEscuelas.getFont().getName(),comboEscuelas.getFont().getStyle(),comboEscuelas.getFont().getSize()+2));
                        Integer[] semestres = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
                        JComboBox<Integer> comboSemestres = new JComboBox<>(semestres);
                        comboSemestres.setFont(new Font(comboSemestres.getFont().getName(),comboSemestres.getFont().getStyle(),comboSemestres.getFont().getSize()+2));
                        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
                        JLabel Escuela = new JLabel("Escuela Profesional:");
                        Escuela.setFont(new Font(Escuela.getFont().getName(),Escuela.getFont().getStyle(),Escuela.getFont().getSize()+2));
                        panel.add(Escuela);
                        panel.add(comboEscuelas);
                        JLabel Semestre = new JLabel("Semestre:");
                        Semestre.setFont(new Font(Semestre.getFont().getName(),Semestre.getFont().getStyle(),Semestre.getFont().getSize()+2));
                        panel.add(Semestre);
                        panel.add(comboSemestres);
                        int opcion = JOptionPane.showConfirmDialog(GestorAcademicoGUI.this,panel,"Seleccionar Escuela y Semestre",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
                        if (opcion == JOptionPane.OK_OPTION) {
                            String escuelaSeleccionada = (String) comboEscuelas.getSelectedItem();
                            int semestreSeleccionado = (Integer) comboSemestres.getSelectedItem();
                            ArrayList<String> nombresCursos = dao.obtenerPorSemestre(escuelaSeleccionada, semestreSeleccionado);
                            gestor = new GestorAcademico();
                            for(int i=0;i<nombresCursos.size();i++){
                                Curso curso = new Curso(nombresCursos.get(i));
                                for (int j=0;j<3;j++){
                                    curso.agregarFase(new Fase(j+1, new NotaContinua(1,-1),new ExamenParcial(j+1,1,-1)));
                                }
                                gestor.agregarCurso(curso);
                                txtCurso.setText("");
                                if(!gestor.getListaCursos().isEmpty()){
                                    NewFaseEnabled(true);
                                }
                            }
                            actualizarInterfaz();
                        }
                });
            btnGuardar.setFocusPainted(false);
            btnCargar.setFocusPainted(false);
            btnBorrar.setFocusPainted(false);
            btnArchivos.add(btnGuardar);
            btnArchivos.add(btnCargar);
            btnArchivos.add(btnBorrar);
            btnArchivos.add(btnBuscar);
        RightPanel.add(PanelCursosMensaje,BorderLayout.NORTH);
        RightPanel.add(ScrollCursos,BorderLayout.CENTER);
        RightPanel.add(btnArchivos,BorderLayout.SOUTH);
        Body.add(LeftPanel);
        Body.add(RightPanel);
        add(Body,BorderLayout.CENTER);
    }
    private void actualizarPanelCursos(){
        PanelCursos.removeAll();
        JPanel PanelCursoN = new JPanel(new GridLayout(0,1,5,0));
        for (Curso c : gestor.getListaCursos()) { 
            String nombre = c.getNombre();
            JLabel nombreLabel = new JLabel(nombre);
            nombreLabel.setFont(new Font("SansSerif",Font.BOLD,14));
            nombreLabel.setForeground(new Color(30, 58, 138));
            JLabel datosLabel = new JLabel("    (%) N.Fase  |  N.Parcial (%)  |  N.Continua (%)  |  Aporte de Fase");
            datosLabel.setForeground(new Color(75, 85, 99));
            datosLabel.setFont(new Font("SansSerif",Font.BOLD,12));
            PanelCursoN.add(nombreLabel);
            PanelCursoN.add(datosLabel);
            for(Fase f : c.getListaFases()){
                NotaContinua NC = f.getContinua();
                ExamenParcial NP = f.getExamen();
                String textoNC = (NC.getNota() != -1) ? " "+String.valueOf(NC.getNota())+" " : "Sin nota";
                String textoNP = (NP.getNota() != -1) ? " "+String.valueOf(NP.getNota())+" " : "Sin nota";
                String textoPNC = (NC.getPeso() != 1) ? " "+String.valueOf(NC.getPeso()*100)+"%" : "?%";
                String textoPNP = (NP.getPeso() != 1) ? " "+String.valueOf(NP.getPeso()*100)+"%" : "?%";
                String textoAporteFase = String.format("%.2f pts",f.calcularAporteTotal()); 
                int valorPT = ((NC.getPeso() != 1) ? (int) Math.round(NC.getPeso()*100) : 0) + ((NP.getPeso() != 1) ? (int) Math.round(NP.getPeso()*100): 0);
                JLabel fLabel = new JLabel("    ("+((valorPT!=0)? valorPT:"?")+"%) Fase "  + f.getNumeroFase() + " |   " + textoNP+ " (" + textoPNP+")" + "   |   " + textoNC +" (" + textoPNC + ")"+"  |  "+ textoAporteFase );
                fLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
                fLabel.setForeground(new Color(55, 65, 81));
                PanelCursoN.add(fLabel);
                PanelCursos.add(PanelCursoN);
            }
            JLabel aporteLabel = new JLabel(String.format("    Nota Final Acumulada:  %.2f",c.calcularPromedioPonderadoActual()));
            aporteLabel.setFont(new Font("SansSerif",Font.BOLD, 12));
            aporteLabel.setForeground(new Color(20, 40, 80));
            
            PanelCursoN = new JPanel(new GridLayout(0,1,5,5));
        }
        PanelCursos.revalidate();
        PanelCursos.repaint();
    }
    private void actualizarComboCursos(){
        String[] nombres = new String[gestor.getListaCursos().size()+1];
        if(!gestor.getListaCursos().isEmpty()){
            nombres[0] = "Seleccione un curso"; 
        }
        int c=0;
        for(Curso curso:gestor.getListaCursos()){
            nombres[c+1] = curso.getNombre();
            c++;
        }
        DefaultComboBoxModel<String> actual = new DefaultComboBoxModel<>(nombres); 
        ComboCursos.setModel(actual);
    }
    private void actualizarCurrentStatus() {
        SummaryCourses.removeAll();

        for (Curso c : gestor.getListaCursos()) {
            double valorNotaFinal = c.calcularPromedioPonderadoActual();
            boolean elegible = ExamenSustitutorio.esElegible(c.getListaFases());

            String textoEstado;
            Color colorEstado;
            if (valorNotaFinal < 10.5 && elegible) {
                textoEstado = "Desaprobado";
                colorEstado = new Color(185, 28, 28);
            } else if (valorNotaFinal >= 10.5 && elegible) { 
                textoEstado = "Aprobado";
                colorEstado = new Color(21, 128, 61);
            } else {
                textoEstado = "Esperando calificaciones";
                colorEstado = new Color(107, 114, 128);
            }

            JPanel card = new JPanel(new GridLayout(0, 1, 2, 4));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(1, 25, 1, 1, colorEstado), BorderFactory.createEmptyBorder(10,12,10,12)));

            JLabel nombreLabel = new JLabel(c.getNombre());
            nombreLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
            nombreLabel.setForeground(new Color(27, 54, 93));

            JLabel notaLabel = new JLabel(String.format("Nota Final: %.0f / 20", valorNotaFinal));
            notaLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
            notaLabel.setForeground(new Color(30, 41, 59));

            JLabel estadoLabel = new JLabel(textoEstado);
            estadoLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
            estadoLabel.setForeground(colorEstado);

            card.add(nombreLabel);
            card.add(notaLabel);
            card.add(estadoLabel);

            SummaryCourses.add(card);
        }

        SummaryCourses.revalidate();
        SummaryCourses.repaint();
    }
    private void NewFaseEnabled(boolean v){
        ComboCursos.setEnabled(v);
        btnEliminarCurso.setEnabled(v);
        btnFase.setEnabled(v);
        txtNumFase.setEditable(v);
        txtNotaParcial.setEditable(v);
        txtPesoParcial.setEditable(v);
        txtNotaContinua.setEditable(v);
        txtPesoContinua.setEditable(v);
        txtNumFase.setText("");
        txtNotaParcial.setText("");
        txtPesoParcial.setText("");
        txtNotaContinua.setText("");
        txtPesoContinua.setText("");
    }
    public void actualizarInterfaz(){
        actualizarComboCursos();
        actualizarPanelCursos();
        actualizarCurrentStatus();
    }
}
