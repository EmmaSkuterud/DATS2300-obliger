# Obligatorisk Oppgave 1 i DATS2300 - Algoritmer og Datastrukturer

Denne oppgaven er en innlevering i Algoritmer og Datastruktorer.
Oppgaven er levert av følgende studenter:
* emsku3778, emsku3778@oslomet.no

## Arbeidsfordeling
Jobbet alene så gjprt alle oppgaver selv.

## Oppgavebeskrivelser

### Oppgave 1
I oppgaven sjekket jeg først om tabellen er tom med en if test, dereter går jeg gjenom hele tabellen et element av gangen.
For hvert element sjekker jeg om det er større en neste element i tabellen, og hvis det er bytter jeg plassen dems.
Dette gjør at til slutt er det største elemente i tabellen på siste plass og kan hentes ut med a[a.lenght-1].

a) I denne funksjonen blir det O(n) antall samenligninger. Dette er fordi hver plass i tabellen sjekkes kun en gang.
b) Det blir ferest ombyttinger når tabbelen er sortert i stigende rekefølge.
c) Det vil være flest ombyttinger når det største tallet er i første plass i tabellen, uansett hvilken rekefølge resten av tallene er i.
d) Gjenomsnitlig vil antall ombyttninger være Hn, altså the n-te harmoniske tall. Skrevet ut er det at H(n)=1+(1/2)+(1/3)+(1/4)+...+(1/n).

Siden det er vanskelig å ha en bedre kompleksitet en O(n) og at gjenomsnitlig ombyttninger er så lav vil denne algoritmen fungere på ca samme nivå som de vi har sett på i forelesninger.

### Oppgave 2
For oppgaven må først sjekke at tabbelen ikke er tom, siden hvis den er det vil ikke resten av koden funke, dette er gjort fort med å sjekke lengden til a.
Deretter oppretter jeg en teller for antall ulike, som begynner på 1, siden jeg vet at en tabell med en verdi vil ha ihvertfall en unik verdi.
Deretter sjekker jeg gjenomm alle elementer i tabellen etter først via en for løkke, for hvert element sjekker jeg om elementet er mindre en det forgående, for da er ikke tabbelen sortert. Hvis elementet som blir sjekket istede er støre en det forige så vil telleren for antall unike istede øke.

### Oppgave 3
Forskjellen mellom denne og oppgave 2 sin kode er at her må jeg bruke en nesta for løkke. Jeg opretter også en boolean verdi for å sjekke om verdien er en ny verdi eller er sett før. Denne sjekken blir utført ved at elemente blir samenlignet med alle tidligere verdier i tabellen, og hvis det er en som matcher vil boolean verdien endres til false, når elemente er sjekket mot alle tidligere elementer i tabellen blir boolean verdien sjekket, og hvis den er true vil antallet for ulike opdateres.

### Oppgave 4
Oppgaven her har en del sjekker som må utføres på starten for å vite at begrensningene som er gitt passer innenfor tabellen. Den sjekker også om tabbelen har 1 eller 0 elementer, for den er da alerede sortert.
Jeg hadde en del problemer med å få denne funksjonen til å funke når jeg manuelt satt alle steder jeg har brukt variablet kalt h til å være (til - 1). Jeg vet ikke hvorfor dette skjede, men å lage et variabel med denne verdien og bruke det istede funket.
Funksjonen finner først et punkt midt i den delen av tabellen som er gitt, deretter bytter den plass på dette og det siste elemente i tabellen, dette sørger for at tabellen ikke setter seg fast i en evig løkke like enkelt. Derreter brukes en funksjon som jeg har laget øverst i dokumentet kalt partioner, som utfører en partionering via bruk av while løkker.
Derreter kaller funksjonen på seg selv slikk at den går frem til alle deler av seg selv er sortert.

### Oppgave 5
For delsorteringen var det ganske enkelt, alt som jeg måtte gjøre var å sortere tabellen så alle oddetall er først, og partallene er etter. Dette gjøres vi av en enkel nestet while løkke som sjekker om hvert tall i tabellen er partall eller oddetall. Det er lagt in ekstra sjekk for å ungå overflødige byttinger ved at hvis et tall funnet på starten er alerede oddetall hoppes det over, samme med partall fra slutten. På slutten puttes den delte tabellen inn i sorter funksjonen fra forige oppgave.
For at sorter funksjonen skal vite hvor å sortere holder delsorteringen telling på hvor partall begynner og oddetall slutter.
Funksjonen sjekker om tabellen ineholder fære en 2 elementer, for da er den alerede sortert.

### Oppgave 6
For rotasjon sjekker jeg først om tabellen ineholder fære en 2 elementer, for den vil da ikke endre seg ved en rotasjon.
På starten lagres siste element i et variabel før tabellen gås gjenom av en for løkke og vhert element overskrider det som kommer etter. Til slutt legges det elemente som var sist in som første i tabellen.

## Oppgave 8
For flette funksjonen valgte jeg å konvertere input strenger til char array for lettere behandling. Det er også mulig å bruke den inebygde funksjonen s.charAt(x) hvor s er stringen og x er bokstavens plass i ordet, telt fra plass 0. Jeg brukte denne metoden i den andre funksjonen i oppgaven siden det er vanskelig å bruke char array når du ikke vet hvor mange du trenger.
I første delen lager jeg også en tom char array med lengden lik totalen av begge string inputene sine arrayer, dette gjør at jeg kan direkte plassere de korekte karakterene hvor de skal.
For første while løkken brukes samme kode som ble vist i forelesningen, den går gjenom hver av char arrayene til den har kommet til slutten av en am dem. For hvert steg tar den først karakteren på plass x i første string og legger til i resulat arrayen, så karakteren fra plass x i den andre stringen. For hver av karakterene som blir lagt til vil plassen i resultat arrayet oppdatere seg, mens plassen i de orginale arrayene oppdaterer seg kun etter at begge ahr blitt sjekket.
På slutten blir det sjekket om det er rester av en av arrayene og det som er igjen blir isåfall bare lagt til på slutten. Derreter blir arrayet med karakterer konvertert til en string og returnert.
For andre del er resten litt mer komplisert. Jeg brukte først en string variabel og brukte string+char for å legge sammen stringen, men dette ga av en grunn jeg er usikker på inemelom feil resultat, oftes med mellomrom. Derfor brukte jeg istede den inebygde funksjonen til java kalt StringBuilder som lager en type liste eller array som en kan bruke .append() med.
Funksjonen finner først lengste string i inputet ved å sjekke først om det er en streng på plassen i inputet og deretter om lengden er lengere en forige lengste string.
For selve sammensetting av stringen brukes nesta for løkker som tar å sjekker bokstav 0 i alle ord, og legger dem til med .append hvis den eksisterer, derreter går den oppover og sjekker hver enkelt bokstav, og hvis en streng har en bokstav på plassen som sjekkes så legges den til i resultatet. Til slut konverteres StringBuilderen til en faktisk string og returnes.