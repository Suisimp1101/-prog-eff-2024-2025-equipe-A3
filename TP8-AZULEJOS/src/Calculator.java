package src;
import java.util.ArrayList;
import java.util.LinkedList;

public class Calculator {
    public static long[][] solution(int n,long[][] arriereTrié,long[][] avantTrié , long[][] arriereNonTrié,long[][] avantNonTrié) {
        long[][] solution = new long[2][n];
        // On va créer un liste de liste pour chaque rangé, chaque sous liste contient le ou les elements qui ont ce prix
        // On a besoin de le faire avec une liste trié car la fonction "initList" se base sur le fait qu'ils soient  trié
        ArrayList<ArrayList<Long>> devant = initList(avantTrié);
        ArrayList<ArrayList<Long>> derriere = initList(arriereTrié);

        // Affichages de debug pout trouver ou est le souci
        /*printMatrix(arriereNonTrié);
        printMatrix(avantNonTrié);;
        System.out.println("derriere : taille "+derriere.size());
        printArrayArrayList(derriere);
        System.out.println("devant : taille "+devant.size());
        printArrayArrayList(devant);*/

        for (int i = 0; i < n; i++) {
            // On récupère les sous liste avec lesquels on va travaillé pour cet indice i
            ArrayList<Long> devantListeActuel = devant.getFirst();
            ArrayList<Long> derriereListeActuel = derriere.getFirst();
            if(derriereListeActuel.size() == 1 && devantListeActuel.size() == 1) { // dans ce cas , on a pas le choix : il faut fixé ces 2 elements et verifié si ils sont compatible
                if(arriereNonTrié[derriereListeActuel.getFirst().intValue()][2]<=avantNonTrié[devantListeActuel.getFirst().intValue()][2]){
                    return null;
                }
                solution[0][i] = derriereListeActuel.getFirst()+1;
                solution[1][i] = devantListeActuel.getFirst()+1;
                devant.removeFirst();
                derriere.removeFirst();
            } else if(devantListeActuel.size() == 1){ // dans le cas ou on a pas le choix que de fixé l'element de la rangé de devant
                int indAvant = devantListeActuel.getFirst().intValue(); //on recupère l'indice de l'element de devant
                int tmp = findHigestNearestNumber(arriereNonTrié,derriereListeActuel, avantNonTrié[indAvant][2]); //se référer a la doc de la fonction
                if (tmp == -1) return null; // le cas ou aucun des elements de la rangé de derriere est plus grand que notre element fixé
                solution[1][i] = indAvant+1;
                solution[0][i] = derriereListeActuel.get(tmp)+1;
                derriereListeActuel.remove(tmp); // on supprime les elements qu'on a fixé des listes
                devant.removeFirst();
            } else if(derriereListeActuel.size() == 1){ // le cas symetrique ou c'est l'élement de derriere qui est fixé
                int indArriere = derriereListeActuel.getFirst().intValue();
                int tmp = findPreviousNearestNumber(avantNonTrié , devantListeActuel,arriereNonTrié[indArriere][2]);
                if (tmp == -1) return null;
                solution[0][i] = indArriere + 1;
                solution[1][i] = devantListeActuel.get(tmp)+1;
                devantListeActuel.remove(tmp);
                derriere.removeFirst();
            } else {
                // On tente les éléments de devant tant que le décalage ne dépasse pas un certain nombre (sinon on sait que c'est impossible)
                // TODO : Le problème sur les  tests restants (11,15,17,18,19) est sans doute dû à ça (pour les 4 premiers : mauvaise détection d'un matcing -> dit que c'est impossible alors que non. pour le 19 : soupconne juste mauvais ordre de la solution)
                LinkedList<Long> fileDevants = new LinkedList<>(devantListeActuel);
                int reports = 0;
                int maxReports = derriereListeActuel.size() - devantListeActuel.size();

                //System.out.println("Début du cas compliqué là | Max reports = " + maxReports);

                boolean matchTrouvé = false;

                while (!fileDevants.isEmpty()) {
                    Long idDevant = fileDevants.pollFirst(); // On essaie ce devant
                    long hDevant = avantNonTrié[idDevant.intValue()][2];

                    // Chercher le plus petit arrière > ce devant
                    int idxChoisi = -1;
                    long minHauteur = Long.MAX_VALUE;

                    for (int idx = 0; idx < derriereListeActuel.size(); idx++) {
                        Long idDerriere = derriereListeActuel.get(idx);
                        long hDerriere = arriereNonTrié[idDerriere.intValue()][2];

                        if (hDerriere > hDevant && hDerriere < minHauteur) {
                            minHauteur = hDerriere;
                            idxChoisi = idx;
                        }
                    }

                    if (idxChoisi != -1) {
                        // Match trouvé
                        Long idDerriereChoisi = derriereListeActuel.get(idxChoisi);

                        solution[0][i] = idDerriereChoisi + 1;
                        solution[1][i] = idDevant + 1;

                        derriereListeActuel.remove(idxChoisi);
                        devantListeActuel.remove(idDevant);

                        //System.out.println("Match réussi : avant=" + (idDevant + 1) + " -> arrière=" + (idDerriereChoisi + 1));
                        matchTrouvé = true;
                        break;
                    } else {
                        // Pas de match, on reporte
                        reports++;
                        fileDevants.addLast(idDevant);
                        //System.out.println("Aucun match pour avant=" + (idDevant + 1) + " (h=" + hDevant + "). Report " + reports);

                        if (reports > maxReports) {
                            //System.out.println("Trop de reports : pas de solution possible");
                            return null;
                        }
                    }
                }

                if (!matchTrouvé) {
                    //System.out.println("Aucun match trouvé après reports. Ratio c'est impossible.");
                    return null;
                }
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
        if (!flag) return -1;
        return indiceRetour;
    }
    public static int findHigestNearestNumber(long[][] arriere, ArrayList<Long> derriereListeActuel , long tailleIndiceRef) {
        // Fonction qui renvoie l'INDICE de l'element qui a un taille superieur que la taille de reference mais qui est aussi le plus petit possible
        // Renvoie -1 dans le cas ou aucun element n'est plus grand que la taille de reference -> aucun solutiion
        int indiceRetour = -1;
        long minHauteurValide = Long.MAX_VALUE; //
        for (int i = 0; i < derriereListeActuel.size(); i++) {
            int tmp = derriereListeActuel.get(i).intValue();
            long hauteur = arriere[tmp][2];
            if (hauteur > tailleIndiceRef && hauteur < minHauteurValide) {
                minHauteurValide = hauteur;
                indiceRetour = i;
            }
        }
        return indiceRetour; // Retourne -1 si aucun ne convient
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
    //Fonction pour afficher un tableau de tableaux
    public static void printMatrix(long[][] tab) {
        System.out.print("[");
        for(int i = 0; i < tab.length; i++) {
            System.out.print("[");
            for(int j = 0; j < tab[i].length-1; j++) {
                if (tab[i][j] == Integer.MAX_VALUE) System.out.print("+, ");
                else System.out.print(tab[i][j] + ", ");
            }
            System.out.println(tab[i][tab[i].length - 1] + "]");
        }
        System.out.println("]");
    }

    /************************************************** FONCTIONS DE TRI **************************************************/

    public static void inverseElts(long[][] rangee, int indice1, int indice2){
        long[] temp = rangee[indice1].clone();
        rangee[indice1] = rangee[indice2].clone();
        rangee[indice2] = temp.clone();
    }
    
    public static int comparer(long[] a, long[] b) {
        // Compare d'abord par prix
        if (a[1] < b[1]) return -1;
        if (a[1] > b[1]) return 1;
        // Si prix égaux, compare par taille
        if (a[2] < b[2]) return -1;
        if (a[2] > b[2]) return 1;
        // Prix et taille égaux
        return 0;
    }
    
    public static long partition(long[][] t, int debut, int fin) {
        long[] pivot = t[debut];
        int i = debut - 1;
        int j = fin + 1;
    
        while (true) {
            do {
                j--;
            } while (comparer(t[j], pivot) > 0);
    
            do {
                i++;
            } while (comparer(t[i], pivot) < 0);
    
            if (i < j) {
                inverseElts(t, i, j);
            } else {
                return j;
            }
        }
    }
    
    public static void triRapideParPrix(long[][] t, int debut, int fin) {
        if (debut<fin) {
            int p = Long.valueOf(partition(t, debut, fin)).intValue();
            triRapideParPrix(t, debut, p);
            triRapideParPrix(t, p+1, fin);
        }
    }
}
