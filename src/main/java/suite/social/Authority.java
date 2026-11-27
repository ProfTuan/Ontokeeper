/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package suite.social;

import models.AbstractMetric;

/**
 *
 * @author mac
 */
public class Authority extends AbstractMetric {
    
    private static Authority INSTANCE = null;
    
    private long total_links_library = 0;
    private long total_links = 0;
    public Authority(){
        
    }
    
    public static Authority getInstance() {
		if(INSTANCE == null) {
			INSTANCE = new Authority();
		}

		return INSTANCE;
	}

    
    public void setTotalLibraryLinks (long value){
        total_links_library = value;
    }
    
    public void setLinkValues (long total_links, long total_library_links){
        setTotalLibraryLinks(total_library_links);
        setTotalLinks(total_links);
    }
    
    public void setTotalLinks(long value){
        total_links = value;
    }
    
    @Override
    public double calculate() {
        if(total_links_library == 0){
            score = 0.00;
        }
        else{
            score = (double)total_links/ (double)total_links_library;
        }
        
        
        return score;
    }
    
}
