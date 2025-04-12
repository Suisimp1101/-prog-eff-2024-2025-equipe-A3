package src;
import java.util.ArrayList;

public class Calculator {
    public static long[][] solution(int n,long[][] arriereTrié,long[][] avantTrié , long[][] arriereNonTrié,long[][] avantNonTrié) {
        long[][] solution = new long[2][n];
        // On va créer un liste de liste pour chaque rangé, chaque sous liste contient le ou les elements qui ont ce prix
        // On a besoin de le faire avec une liste trié car la fonction "initList" se base sur le fait qu'ils soient  trié
        ArrayList<ArrayList<Long>> devant = initList(avantTrié);
        ArrayList<ArrayList<Long>> derriere = initList(arriereTrié);
        for (int i = 0; i < n; i++) {
            // On récupère les sous liste avec lesquels on va travaillé pour cet indice i
            ArrayList<Long> devantListeActuel = devant.getFirst();
            ArrayList<Long> derriereListeActuel = derriere.getFirst();
            if(derriereListeActuel.size() == 1 && devantListeActuel.size() == 1) { // dans ce cas , on a pas le choix : il faut fixé ces 2 elements et verifié si ils sont compatible
                //TODO : verif que la condition de taille sois respecté, dans le cas contraire renvoyer null
                solution[0][i] = derriereListeActuel.getFirst();
                solution[1][i] = devantListeActuel.getFirst();
                devant.removeFirst();
                derriere.removeFirst();
            } else if(devantListeActuel.size() == 1){ // dans le cas ou on a pas le choix que de fixé l'element de la rangé de devant
                int indAvant = devantListeActuel.getFirst().intValue(); //on recupère l'indice de l'element de devant
                int tmp = findHigestNearestNumber(arriereNonTrié,derriereListeActuel, avantNonTrié[indAvant][2]); //se référer a la doc de la fonction
                if (tmp == -1) return null; // le cas ou aucun des elements de la rangé de derriere est plus grand que notre element fixé
                solution[1][i] = indAvant;
                solution[0][i] = derriereListeActuel.get(tmp);
                derriereListeActuel.remove(tmp); // on supprime les elements qu'on a fixé des listes
                devant.removeFirst();
            } else if(derriereListeActuel.size() == 1){ // le cas symetrique ou c'est l'élement de derriere qui est fixé
                int indArriere = derriereListeActuel.getFirst().intValue();
                int tmp = findPreviousNearestNumber(avantNonTrié , devantListeActuel,arriereNonTrié[indArriere][2]);
                if (tmp == -1) return null;
                solution[0][i] = indArriere;
                solution[1][i] = devantListeActuel.get(tmp);
                devantListeActuel.remove(tmp);
                derriere.removeFirst();
            } else { // dans le cas ou les 2 premieres list ont plusieurs element , il faut faire un tri de l 'un et cherché/ decalé un element de l'autre de memoire (pour plus d'info : demandez a Dan
                // TODO (cest la plus grosse partie, force et honneur a la personne qui va s y mettre)
                // TODO : ne pas oublié de gerer le cas ou il n'y a pas de solution qui ne viole pas les conditions du sujet (renvoyer null dans ce cas)

            }
        }
        return solution;
    }
    public static int findPreviousNearestNumber(long[][] avant, ArrayList<Long> devantListeActuel , long tailleIndiceRef) {
        // Fonction qui renvoie l'INDICE de l'element qui a un taille inferieur que la taille de reference mais qui est aussi le plus grand possible
        // Renvoie -1 dans le cas ou aucun element n'est plus petit que la taille de reference -> aucun solutiion
        int indiceRetour = 0;
        boolean flag = false;
        for(int i = 0 ; i< devantListeActuel.size() ; i++) {
            int tmp = devantListeActuel.get(i).intValue();
            if (avant[tmp][2] < tailleIndiceRef
                    && avant[tmp][2] >= avant[devantListeActuel.get(indiceRetour).intValue()][2]){
                flag = true;
                indiceRetour = i;
            }
        }
        if (flag) return -1;
        return indiceRetour;
    }
    public static int findHigestNearestNumber(long[][] arriere, ArrayList<Long> derriereListeActuel , long tailleIndiceRef) {
        // Fonction qui renvoie l'INDICE de l'element qui a un taille superieur que la taille de reference mais qui est aussi le plus petit possible
        // Renvoie -1 dans le cas ou aucun element n'est plus grand que la taille de reference -> aucun solutiion
        int indiceRetour = 0;
        boolean flag = true;
        for(int i = 0 ; i< derriereListeActuel.size() ; i++) {
            int tmp = derriereListeActuel.get(i).intValue();
            if (arriere[tmp][2] > tailleIndiceRef && arriere[tmp][2] <= arriere[derriereListeActuel.get(indiceRetour).intValue()][2]){
                flag = false;
                indiceRetour = i;
            }
        }
        if (flag) return -1;
        return indiceRetour;
    }
    public static ArrayList<ArrayList<Long>> initList(long[][] rangee) {
        ArrayList<ArrayList<Long>> rangeeList = new ArrayList<>();
        long lastValue = -1;
        for (long[] i : rangee) {
            if (rangeeList.isEmpty()) { // Premiere element de la liste
                ArrayList<Long> list = new ArrayList<>();
                list.add(i[0]);
                rangeeList.add(list);
                lastValue = i[1];
            } else if (lastValue == i[1]){ // dans le cas ou il faut mettre 2 element de meme prix dans la meme sous liste
                rangeeList.getLast().add(i[0]);
            } else { // dans le cas ou il faut faire une nouvelle sous liste
                ArrayList<Long> list = new ArrayList<>();
                list.add(i[0]);
                rangeeList.add(list);
                lastValue = i[1];
            }
        }
        return rangeeList;
    }
    public static void printArrayArrayList(ArrayList<ArrayList<Long>> list) {
        for (int i = 0; i < list.size(); i++) {
            ArrayList<Long> innerList = list.get(i);
            System.out.print("Ligne " + i + ": ");
            for (Long value : innerList) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
    public static void printArrayList(ArrayList<Long> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }
}
