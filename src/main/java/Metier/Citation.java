package Metier;

public class Citation {
    private int citationId;
    private String citationtxt;

    public Citation(int citationId, String citationtxt) {
        this.citationId = citationId;
        this.citationtxt = citationtxt;
    }

    public Citation(String citationtxt) {
        this.citationtxt = citationtxt;
    }

    public int getCitationId() {
        return citationId;
    }

    public void setCitationId(int citationId) {
        this.citationId = citationId;
    }

    public String getCitationtxt() {
        return citationtxt;
    }

    public void setCitationtxt(String citationtxt) {
        this.citationtxt = citationtxt;
    }

    public String toString(){
        String resultat =  this.citationtxt;
        return resultat;
    }
}
