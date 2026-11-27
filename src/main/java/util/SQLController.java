/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Singleton.java to edit this template
 */
package util;

import java.sql.Array;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashSet;
import java.util.Set;
import org.semanticweb.owlapi.model.IRI;

/**
 *
 * @author mac
 */
public class SQLController {
    
    private Connection connection = null;
    private Statement statement = null;
    private SQLController() {
        
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection("jdbc:sqlite:oax.db");
            
            statement = connection.createStatement();
            
            statement.execute(sql_drop_authority);
            
            statement.execute(sql_create_authority);
            
        } catch (ClassNotFoundException ex) {
            System.getLogger(SQLController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (SQLException ex) {
            System.getLogger(SQLController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public static SQLController getInstance() {
        return SQLControllerHolder.INSTANCE;
    }
    
    private void createAuthorityArchive(){
        //does the database exist
        
        //
    }
    
    public void addAuthorityData(IRI ontology_id, IRI entity_iri){
        
        try {
            String sql_insert = "INSERT INTO authority (id, uri) VALUES (?,?)";
            PreparedStatement p_statement = connection.prepareStatement(sql_insert);
            
            p_statement.setString(1, ontology_id.toString());
            p_statement.setString(2, entity_iri.toString());
            p_statement.executeUpdate();
            
        } catch (SQLException ex) {
            System.getLogger(SQLController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }
    
    public Set<String> getOntologyLibraryList(){
        
        Set<String> list = new HashSet<String>();
        
        try {
            String sql_unique = "SELECT DISTINCT id from authority;";
            
            PreparedStatement p_statement = connection.prepareStatement(sql_unique);
            
            ResultSet rs = p_statement.executeQuery();
            
            while(rs.next()){
                
                String string = rs.getString("id");
                
                list.add(string);
                
            }
            
            
            
        } catch (SQLException ex) {
            System.getLogger(SQLController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        return list;
    }
    
    public long getSharedCountOfURI(String ontology_id_string, String uri_string){
        long count = 0;
//SELECT COUNT (*) from authority where id !="http://w3id.org/nco" AND uri ="http://purl.obolibrary.org/obo/BFO_0000001";
        String sql_complement = "SELECT COUNT (*) from authority where id!='" + ontology_id_string + "' AND uri='" + uri_string + "';";
        
        PreparedStatement p_statement;
        try {
            p_statement = connection.prepareStatement(sql_complement);
            ResultSet rs = p_statement.executeQuery();
            
            while(rs.next()){
                count = rs.getLong(1);
            }
            
        } catch (SQLException ex) {
            System.getLogger(SQLController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        
        return count;

    }
    
    public Set<String> getURIsOfOntology(String ontology_id_string){
        Set<String> list = new HashSet<String>();
        String sql_uris = "SELECT uri from authority WHERE id='" + ontology_id_string + "';";
        
        try {
            PreparedStatement p_statement = connection.prepareStatement(sql_uris);
            ResultSet rs = p_statement.executeQuery();
            
            while(rs.next()){
                String string = rs.getString("uri");
                list.add(string);
            }
            
        } catch (SQLException ex) {
            System.getLogger(SQLController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        return list;
        
    }
    
    public long getCountByOntologyID(IRI ontology_id){
        long count = 0;
        try {
            
            
            String sql_count_by_ontology = "SELECT COUNT (*) From authority WHERE id='" + ontology_id.toString() + "';";
            
            statement.execute(sql_count_by_ontology);
            
            
        } catch (SQLException ex) {
            System.getLogger(SQLController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        return count;
    }
    
    private static class SQLControllerHolder {

        private static final SQLController INSTANCE = new SQLController();
    }
    
    public static void main(String[] args) {
        
        SQLController instance = SQLController.getInstance();
        
    }
    
    private String sql_create_authority = "CREATE TABLE IF NOT EXISTS authority (id text, uri text); ";
    private String sql_drop_authority = "DROP TABLE IF EXISTS authority";
}
