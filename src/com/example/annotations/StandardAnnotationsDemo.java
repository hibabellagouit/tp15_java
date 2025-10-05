package com.example.annotations;

import java.util.ArrayList;
import java.util.List;

public class StandardAnnotationsDemo {
    
    /**
     * Méthode obsolète, à ne plus utiliser
     */
    @Deprecated
    public void ancienneMethode() {
        System.out.println("Cette méthode est obsolète");
    }
    
    /**
     * Remplace la méthode toString de la classe Object
     */
    @Override
    public String toString() {
        return "StandardAnnotationsDemo";
    }
    
    /**
     * Méthode avec avertissement supprimé
     */
    public List<String> getList() {
      
        ArrayList<String> list = new ArrayList<String>();
        return list;
    }
    
    public static void main(String[] args) {
        StandardAnnotationsDemo demo = new StandardAnnotationsDemo();
        
  
        demo.ancienneMethode();
        
     
        System.out.println(demo);
        
    
        List<String> liste = demo.getList();
        System.out.println("Liste créée: " + liste);
    }
}
