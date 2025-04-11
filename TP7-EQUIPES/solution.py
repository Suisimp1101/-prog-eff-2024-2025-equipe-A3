#! /usr/bin/env python3

import heapq
from math import inf as infini
from time import process_time as clock
from sys import argv, stderr
from pathlib import Path

def pOK(message,end='\n'): print(f'\033[92m{message}\033[00m', end=end)
def pWarning(message,end='\n'): print(f'\033[91m{message}\033[00m', end=end)

# G = (S,A)
# S = liste de noms de sommets 
# A = dictionnaire S --> liste de (s,d) : sommet d'arrivée et longueur de l'arc

def PCC_Dijkstra(G, s) :
    S, A = G.keys(), G 
    nbs = len(S)
    Dist, L, DejaVu = {s:0}, [(0,s)], set()
    for x in S :
        if x!=s :
            Dist[x] = infini
            L.append((infini,x))
    heapq.heapify(L)
    while len(DejaVu) < nbs :
        (dx,x) = heapq.heappop(L)
        if x in DejaVu :
            continue
        DejaVu.add(x)
        if Dist[x] != infini :
            for (y,dxy) in A[x] :
                if (Dist[y] > dx + dxy) :
                    Dist[y] = dx+dxy
                    heapq.heappush(L,(dx+dxy,y))
        else : # dans ce cas, tout ce qui reste dans L est à l'infini
            return Dist
    return Dist

## concordance avec l'énoncé : b = m, s = p

def parser(fichier) :
    with open(fichier, 'r') as f :
        # n : nb de sommets, b : nb de joueurs, s : nb d'équipes, r : nb d'arcs
        n, b, s, r = [ int(x) for x in f.readline().split() ]
        A = { x : [] for x in range(n) }
        At = { x : [] for x in range(n) }
        for i in range(r) :  # attention, numéros des sommets décrémentés de 1
            x, y, l = [ int(i) for i in f.readline().split() ]
            A[x-1].append((y-1,l))
            At[y-1].append((x-1,l))
    return (n, b, s, r, A, At)


def algProgDyn (fichier) :
    deb = clock()
    n, b, s, r, A, At  = parser(fichier)
    print(f'n = {n}, b = {b}, s = {s}, r = {r}', file=stderr)

    if b<=1 : # un seul joueur
        return 0

    # l'arbitre est b (décalage de 1)
    print('Dijkstra...', end=' ', file=stderr, flush=True) 
    D = PCC_Dijkstra(A, b)  # S = A.keys()
    Dt = PCC_Dijkstra(At, b)
    print('done (cumul : %.2fs)' % (clock()-deb), file=stderr)

    print('tri...', end=' ', file=stderr, flush=True)
    T = [ (i, D[i]+Dt[i]) for i in range(b) ]
    T.sort(key=lambda x:x[1], reverse=False)
    print('done (cumul : %.2fs)' % (clock()-deb), file=stderr)

    print('somPoids...', end=' ', file=stderr, flush=True)
    SomPoids = [0]*b
    SomPoids[0] = T[0][1]
    for i in range(1, b) :
        SomPoids[i] = SomPoids[i-1] + T[i][1]
    print('done (cumul : %.2fs)' % (clock()-deb), file=stderr)

    print('première ligne...', end=' ', file=stderr, flush=True)
    # premiere ligne Tab[1,i] : une seule équipe, multiplicité i si i+1 joueurs
    # optimisation : seules les b-s premières cases (de 1 à b-s) se propageront 
    Tab = [ (i+1)*SomPoids[i+1] for i in range(b-s) ]
    print('done (cumul : %.2fs)' % (clock()-deb), file=stderr)

    # stockage pour éviter les recalculs ?
    print('somPoidsMult...', end=' ', file=stderr, flush=True)
    SomPoidsMult = [ [ (k-1)*(SomPoids[i]-SomPoids[i-k]) for k in range(i//2+2) ] for i in range(b) ]
    print('done (cumul : %.2fs)' % (clock()-deb), file=stderr)

    print('lignes 2 à s...', end=' ', file=stderr, flush=True)
    # on ne stocke que 2 lignes, et en se décalant en diagonale : les j
    # premières cases sont inutiles puisqu'elles restent nulles et les
    # s-j dernières ne servent pas; donc on peut se contenter d'un
    # tableau de longueur b-s
    Tprec = [0] * (b-s)
    for j in range(2, s+1) : # j équipes 
        Tprec, Tab = Tab, Tprec
        # il faut au moins j+1 joueurs pour j équipes non triviales
        for i in range(b-s) : # position dans Tab
            i_reel = i+j
            Tab[i] = infini
            for k in range((i_reel//j)+1) :
                # gain impressionnant en évitant Tab[i] = min(Tab[i],...), pourquoi???
                tmp = Tprec[i-k] + SomPoidsMult[i_reel][k+1]
                if tmp < Tab[i] : Tab[i] = tmp
    print('done (cumul : %.2fs)' % (clock()-deb), file=stderr)
    return Tab[-1]
        

 
def test(repertoire, write_output=False) :
    listePbs = []
    for fic_input in sorted(Path(repertoire).glob('*.in')) :
        my_res = algProgDyn(fic_input.as_posix())
        answer = fic_input.with_suffix('.ans')
        output = fic_input.with_suffix('.out')
        backup = fic_input.with_suffix('.bak')

        if write_output : 
            if output.exists() : output.rename(backup)
            with open(output.as_posix(), 'w') as f : print(my_res, file=f)

        if answer.exists() :
            with open(answer.as_posix()) as f :
                real_res = int(f.readline())
            if my_res != real_res : 
                pWarning(f'Pb avec {fic_input.name} : {my_res} vs {real_res}')
                listePbs.append(fic_input.name)
            else :
                pOK(f'OK pour {fic_input.name}')
        else :
            print(f'Manque {answer.name}')
        print(file=stderr)

    if len(listePbs)>0 : 
        print(f'{len(listePbs)} problèmes :')
        print(listePbs)
    

if __name__ == '__main__' :
    test(argv[1])

