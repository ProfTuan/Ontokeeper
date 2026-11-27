package suite.social;

import models.AbstractMetric;

public class Social extends AbstractMetric {
    
    private Authority authority = null;
    
    
    public Social(){
        authority = new Authority();
    }

    public static void main(String[] args) {
        // TODO Auto-generated method stub

    }
    
    public double getAuthority(){
        return authority.getScore();
    }
    
    public void updateAuthority(long total_links, long total_library_links){
        authority = new Authority();
        
        authority.setLinkValues(total_links, total_library_links);
    }
    
    public void setEqualWeightedScoring(){
        
        authority.setWeight(1);
    }

    @Override
    public double calculate() {
 
        score = 0.0;
        
        authority.calculate();
        
        score = (authority.getScore() * authority.getWeight());

        return score;
    }

}
