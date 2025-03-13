package src;

public class Calculator {
    public static int formatcalcul (int tailleaugmente , int[][] augmente , int taillediminue , int[][] diminue){
        int achat = 0;
        int utilise = 0; //On ne fait que des additions
        int libre = 0; //On ne fait que des additions alors la vraie place libre = libre - utilise
        //Ceux qui augmentent d'abord
        for(int i = 0 ; i<tailleaugmente ; i++){
            utilise += augmente[i][0];
            if(utilise > libre){ //Si on a pas assez de place libre on en rachète
                achat += utilise - libre; //On regarde la différence à acheter pour avoir assez de place
                libre += utilise - libre; //Ce qui rajoute de la place libre
            }
            libre += augmente[i][1]; //On rajoute la nouvelle place après reformatage
        }
        //Puis ceux qui diminue
        for(int i = 0 ; i<taillediminue ; i++){
            utilise += diminue[i][0];
            if(utilise > libre){
                achat += utilise - libre;
                libre += utilise - libre;
            }
            libre += diminue[i][1];
        }
        return achat; //On renvoie le nombre de place acheté
    }
}
