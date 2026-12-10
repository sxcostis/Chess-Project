Come fare la griglia ?
Array 8x8, ma array di cosa ?
Un array di pedine che dichiariamo [8][8] cosi' é 8x8.
Ma perché di pedine ? 

Pedina é la classe madre da cui nascono piu' superclassi
per ogni tipo di pedina, esse avranno : Tipo,colore e posizione.

Nella classe principale solo colore e posizione ma nella classe che eredita aggiungiamo il tipo.
Per le mosse dobbiamo fare che verifichiamo se la casella é libera e altri fattori.

Prima facciamo la parte di teoria e regole poi vediamo come agganciarla alla grafica,
cmq per grafica riesco a fare la griglia 8x8 con colori bene come si deve, 
mi ci sono messo e ho capito


Quindi

Pedina[8][8] // righe e colonne

Classe Pedina formato da: Colore e posizione
    //Colore -> 0 per Bianchi e 1 per Neri
    //Posiizone in formato (x,y)
Classe pezzo specifico //Una classe per ogni tipo di pezzo
    //poi inseriamo nella scachiera noi i pezzi 
