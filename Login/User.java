package Login;

import java.sql.Connection;     //importaçoes
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class User {
    public Connection conectarBD(){ //metodo do tipo Connection para conectar ao banco.
        Connection conn = null; //declara variavel do tipo Connection como nulo.
        
        try{
            Class.forName("com.mysql.Driver.Manager").newInstance();//na atenção em amarela diz : newInstance()"is deprecated since version 9"
            String url = "jdbc:mysql://127.0.0.1/test?user=lopes&password=123";//falha em deixar visivel as credencias na url, pois não é ideal.
            conn = DriverManager.getConnection(url);
        }catch (Exception e) { }//Precisa ter tratamento de exceções no codigo, precisa tratar o null do conn neste ponto, para identificar as falhas corretamente.
        return conn;//retornando o conn, null ou não.
    }
    
    public String nome=""; //variavel pra receber o nome.
    public boolean result = false; //resultado começa falso, para caso encontre mude para true.
    public boolean verificarUsuario(String login, String senha){
        String sql = ""; //variavel para receber codigo sql.
        Connection conn = conectarBD(); //tenta conexão com banco.
        //INSTRUÇÃO SQL
        sql += "select nome from usuarios ";
        sql +="where login = " + "'" + login + "'";
        sql += " and senha = " + "'" + senha + "'";     //codigos no sql
        try{
            Statement st = conn.createStatement();  //fazendo a autenticação
            ResultSet rs = st.executeQuery(sql);    //
            if(rs.next()){              
                result = true;
                nome = rs.getString("nome");//pega string da coluna "Nome" do SQL e a variavel criada la em cima recebe ela.
              
            }
            //Falha em não fechar as conexões, como abaixo:
            //st.close();
            //rs.close();
            //conn.close();
        }catch (Exception e) { //Mesmo ponto de cima, precisa ter tratamento de exceções no codigo para identificar as falhas corretamente.
           
         }
         //volta o resultado da autenticação, true se tiver encontrado ou false se não tiver, mantendo como no começo.
        return result;

       //ideal colocar identação corretamente para melhorar visibilidade e organização do código.
    }
    
}//fim da class