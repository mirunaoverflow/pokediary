package Metier;

public class Emotion {
    private int emotionId;
    private String nomEmotion;
    private String cheminSpriteEmo;

    public Emotion(int emotionId, String nomEmotion, String cheminSpriteEmo) {
        this.emotionId = emotionId;
        this.nomEmotion = nomEmotion;
        this.cheminSpriteEmo = cheminSpriteEmo;
    }

    public int getEmotionId() {
        return emotionId;
    }

    public void setEmotionId(int emotionId) {
        this.emotionId = emotionId;
    }

    public String getNomEmotion() {
        return nomEmotion;
    }

    public void setNomEmotion(String nomEmotion) {
        this.nomEmotion = nomEmotion;
    }

    public String getCheminSpriteEmo() {
        return cheminSpriteEmo;
    }

    public void setCheminSpriteEmo(String cheminSpriteEmo) {
        this.cheminSpriteEmo = cheminSpriteEmo;
    }

    public String toString(){
        String resultat = "Id : " + this.emotionId + "\n" + "Nom de l'émotion : " + this.nomEmotion;
        return resultat;
    }
}
