# Obligatorisk Oppgave 2 i DATS2300 - Algoritmer og Datastrukturer

Denne oppgaven er en innlevering i DATS2300 - Algoritmer og datastrukturer. Den er innlevert av følgende studenter:
* emsku3778@oslomet.no

## Arbeidsfordeling
Alle oppgaver gjort av meg.

## Oppgavebeskrivelser

# Oppgave 1
Oppgave 1 var relativt enkel, viktigste var å sørge for at når listen lages så opdateres hale og hode riktig.
Jeg gjorde et valg ved å ha antall starte på 1 istede for 0. Dette er siden den ikke itererer over hode i while løkken.

# Oppgave 2
Jeg valgte å bruke stringbuilder i oppgave 2 siden jeg alerede er kjent med funksjonaliteten den.
Det var ikke veldig vanskelig å bygge en while løkke som henter ut verdien fra hvert element i listen, legge det til i en string og så legge en ", " etter.
For toString funksjonen begynte den å gå gjenom fra hode og bruke .neste for å finne neste, mens i omvendt begyner den på hale og bruker .forige istede, ellers er de funksjonelt identiske.

# Oppgave 3
For at den skal begynne å lette fra riktig ende orndes enkelt med å sjekke om antall i listen - indeks nummeret som ser etter er mindre en indeksen. Da er indeks mindre en halveis i listen.
Må også sjekke hvis indeksen er lik enten 0 eller 1 mindre en antall (siden antall er antall i listen og indeksen går en mindre).
Hvis indeksen er 0 er det hode som letter etter så det er det som returneres, samme for hale på 1 mindre en antall.
Hent var mest bare å sjekke for om en error må kastes.
Samme med opdater funksjonen.
Subliste var enkel og ordne siden alt som må gjøres er å finne første indeksen som skal inn og legge in alle etter til riktig antall er lagt inn.

# Oppgave 4
For å finne indeksen til et element gikk greit med engang fikk ordnet posisjonen til if løkken.
Den måte være før opdaterete hvilken node som blir sett på. Ellers vil den aldri sjekke om hode er en gyldig node.
Ineholder gjør kun en sjekk på om indeksTil funksjonen returnerer -1 eller ikke, hvis den returnerer -1 fant den ikke verdien.

# Oppgave 5
For leggInn var et problem jeg møtte på gjentatt at antall variablet ble feil, så derfor opdateren den altid det når den kjører, det var spesifikt på starten når trenger antall for å sjekke om indeksen er lovlig. (Opps)
Mens jeg drev å skrev dette sjekket jeg indekskontroll funksjonen nærmere, og så at den kjører antall funksjonen i seg, derfor er det ikke nødvendig å kjøre den i leggInn funksjonen alikevel, alt som måtte til er å flytte variabel laggingen til etter sjekken.
Ellers var oppgaven bare å sørge for at alle sjekkene er riktig, og at når endten hode eller hale legges in så opdateres de riktige .neste og .forrige på riktig sted seg.

# Oppgave 6
Fjerne funksjonene er funksjonelt identiske. Den som sjekker på indeks bruker noen enkle if tester for å sjekke om målet er endten første eller siste element, for da er det egne regler for fjerning. 
Hvis noden er et annet sted må jeg bare sørge for at alle verdier på noden før og etter opdateres rikgtig.
For fjern med verdier måtte det sjekkes noen flere ting, først om det er en node med verdien i seg, deretter gjør den samme for/if løken som gjøres i inneholder funksjonen for å finne hvor den er.
Hvis indeksTil funksjonen hade returnert noden den ser etter ville den kunne ha blitt brukt istedefor for/if løkken.
Ellers sjekkes det om enten .neste, .forrige, eller begge er lik null, for da er noden enten hale, hode eller siste element i listen.
Noe som gjorde at jeg hade frustrasjoner med oppgave 8 var at jeg hade glemt å opdatere endringer variable i if løkkene i begge fjern funksjonene, de oppdaterte bare på slutten.

# Oppgave 8
For oppgave 8 var det ikke noe sørlige problemer med å lage selve funksjonene, største problemet jeg hade, som flaut nok tok nesten 1 time å finne, var at endringer ikke ble opdatert riktig i oppgave 6.
Alt annet var egentelig veldig ret frem å ordne.