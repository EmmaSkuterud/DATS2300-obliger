# Obligatorisk Oppgave 3 i DATS2300 - Algoritmer og Datastrukturer

Denne oppgaven er en innlevering i DATS2300 - Algoritmer og datastrukturer. Den er innlevert av følgende student:
* emsku3778@oslomet.no

## Oppgavebeskrivelser

# Oppgave 1
leggInn funksjonen er nesten lik den som ble vist i forelesningen, eneste untakket er når det kommer til forelder verdien.
Alt som må endres er å legge in forrige noden når den nye noden lages i if-else løkken i slutten av funksjonen.
Ellers var alt som måtte huskes var at antall må opdateres når rot noden lages, og ikke bare i slutten av funksjonen.

# Oppgave 2
For antall(T verdi) funskjonen var alt som måtte gjøres var å se gjenom listen mens den sjekker om verdien er større eller mindre en neste i listen.
Hver gang verdien som ser etter er større sjekker man det høyere treet, hvis den er mindre sjekker man ned vesntre treet.
Hvis verdien ikke er støre eller mindre er den enten lik eller "null", hvis den ikke er "null" økkes teller med 1.
Denne løkken fortsetter frem til verdien som sjekker er lik "null", men det betyr at den vil sjekke en gang mens den er "null" som er grunnen til sjekken i siste steg av If-Else løkken.

# Oppgave 3
For å finne første node i Postorden fra git node er det bare å sjekke om noden har en vesntre verdi, deretter hvis den ikke har det sjekk om den har en høyre verdi, og hvis ingen av disse så er du på første verdi i postorden.
For hver gang du finner en verdi enten til venstre eller høyre så endrer man noden som sjekkers til den.
Funksjonen slutter kun via en return i siste else.
For neste postorden node så finner den foreldren til noden gitt og sjekker om den gitte noden er høyre node til foreldren, eller om høyre node til foreldren er "null", isåfall er foreldre noden neste node i postorden.
Hvis foreldre noden er lik "null" er noden gitt rot og har ingen neste.
Elers er neste node i postorden høyre noden til forelder.

# Oppgave 4
FOr å implementer å gå gjenom i postorden rekefølge uten rekrusjon var alt som ble gjort å bruke funksjonene fra oppgave 3.
Finner første via førstePostorden funksjonen, og mens noden ikke er lik "null" så utfører på oppgave funksjonen med veriden til noden, derreter finner neste node med nestePostorden funksjonen.
For rekursivt var det bare å skrive en kort funksjon som sjekker om noden gitt er "null", for da stopper den, ellers kjører den seg selv på sin venstre verdi, osv, osv, derret sin høyre verdi, osv, osv, før den utfører oppgaven på sin gitte verdi.

# Oppgave 5
For nullstill og fjern alle funksjonene var det ganske enkelt, nullstill fjerner rot noden frem til den ikke lenger eksisterer, da er alle noder fjernet.
fjernAlle prøver å fjerne en verdi, vis den klarer teller den en fjerning og prøver å fjerne verdien igjen. Når den ikke klarer å fjerne en verdi lengre returnerer den hvor mange av verdien den fjernet.
Fjern funksjonen var vanskligere å få riktig med henhold til forelder pekkeren. Det var en god del med prøving og feiling for å finne hvor forelder måtte opdateres, og i hvilke situasjoner den måtte opdateres.
Siste som ahng igjen, og det som tok lengst tid var i siste if-else testen hvor det måtte en if test in i hver av tilfelene for å sjekke om en forelder pekker måtte opdateres.