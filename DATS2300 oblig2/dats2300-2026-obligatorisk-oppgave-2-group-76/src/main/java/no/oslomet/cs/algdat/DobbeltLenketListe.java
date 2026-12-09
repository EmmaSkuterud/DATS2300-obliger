package no.oslomet.cs.algdat;

import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class DobbeltLenketListe<T> implements Liste<T> {
    // Innebygd (Trenger ikke endres)

    /**
     * Node class
     *
     * @param <T>
     */
    private static final class Node<T> {
        private T verdi;
        private Node<T> forrige, neste;

        private Node(T verdi, Node<T> forrige, Node<T> neste) {
            this.verdi = verdi; this.forrige = forrige; this.neste = neste;
        }
        private Node(T verdi) {this(verdi, null, null);}
    }

    private Node<T> hode;
    private Node<T> hale;
    private int antall;
    private int endringer;

    public void fraTilKontroll(int fra, int til) {
        if (fra < 0) throw new IndexOutOfBoundsException("fra("+fra+") er negativ.");
        if (til > antall) throw new IndexOutOfBoundsException("til("+til+") er større enn antall("+antall+")");
        if (fra > til) throw new IllegalArgumentException("fra("+fra+") er større enn til("+til+") - Ulovlig intervall.");
    }

    // Oppgave 0
    public static int gruppeMedlemmer() {
        return 1; // Returner hvor mange som er i gruppa deres
    }

    // Oppgave 1
    public DobbeltLenketListe() {
        hode = null;
        hale = null;
    }

    public DobbeltLenketListe(T[] a) {
        hode = null;
        hale = null;
        if (a.length < 1) {
            return;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] == null) {
                continue;
            }
            Node<T> tmp = new Node<>(a[i]);
            if (hale == null) {
                hode = tmp;
                hale = tmp;
            } else {
                tmp.forrige = hale;
                hale.neste = tmp;
                hale = hale.neste;
            }
        }
        antall();
    }

    @Override
    public int antall() {
        if (hode == null) {
            return 0;
        }
        antall = 1;
        Node<T> tmp = hode;
        while (tmp.neste != null) {
            antall++;
            tmp = tmp.neste;
        }

        return antall;
    }

    @Override
    public boolean tom() {
        return hode == null;
    }

    // Oppgave 2
    @Override
    public String toString() {
        if (hode == null) {
            return "[]";
        }
        StringBuilder tekst = new StringBuilder("[");
        Node<T> tmp = hode;
        while (tmp != null) {
            tekst.append(tmp.verdi);
            tmp = tmp.neste;
            if (tmp != null) {
                tekst.append(", ");
            }
        }
        tekst.append("]");
        return tekst.toString();
    }

    public String omvendtString() {
        if (hode == null) {
            return "[]";
        }
        StringBuilder tekst = new StringBuilder("[");
        Node<T> tmp = hale;
        while (tmp !=null) {
            tekst.append(tmp.verdi);
            tmp = tmp.forrige;
            if (tmp != null) {
                tekst.append(", ");
            }
        }
        tekst.append("]");
        return tekst.toString();
    }

    @Override
    public boolean leggInn(T verdi) {
        if (verdi == null) throw new NullPointerException("Verdien er null");
        Node<T> tmp = new Node<T>(verdi);
        if (hale == null) {
            hode = tmp;
            hale = tmp;
        } else {
            tmp.forrige = hale;
            hale.neste = tmp;
            hale = hale.neste;
        }
        endringer++;
        return true;
    }

    // Oppgave 3
    private Node<T> finnNode(int indeks) {
        if (indeks == 0) {
            return hode;
        } else if (indeks == antall - 1) {
            return hale;
        }
        if (antall - indeks < indeks) {
            Node<T> tmp = hode;
            for (int i = 1; i < indeks; i++) {
                tmp = tmp.neste;
            }
            return tmp;
        } else {
            Node<T> tmp = hale;
            for (int i = antall - 1; i > indeks; i--) {
                tmp = tmp.forrige;
            }
            return tmp;
        }
    }

    @Override
    public T hent(int indeks) {
        if (antall == 0) throw new IndexOutOfBoundsException("Listen er tom");
        if (indeks < 0) throw new IndexOutOfBoundsException("Indeks er mindre en 0");
        if (indeks >= antall) throw new IndexOutOfBoundsException("Indeks er støre en listen");
        Node<T> finn = finnNode(indeks);
        return finn.verdi;
    }

    @Override
    public T oppdater(int indeks, T nyverdi) {
        if (antall == 0) throw new IndexOutOfBoundsException("Listen er tom");
        if (indeks < 0) throw new IndexOutOfBoundsException("Indeks er mindre en 0");
        if (indeks >= antall) throw new IndexOutOfBoundsException("Indeks er støre en listen");
        if (nyverdi == null) throw new NullPointerException("Nyverdi er null");
        Node<T> finn = finnNode(indeks);
        T tmp = finn.verdi;
        finn.verdi = nyverdi;
        endringer++;
        return tmp;
    }


    public Liste<T> subliste(int fra, int til) {
        fraTilKontroll(fra, til);
        int antallGjenomm = til - fra;
        Node<T> node = finnNode(fra);
        Liste<T> nyListe = new DobbeltLenketListe<T>();
        for (int i = 0; i < antallGjenomm; i++) {
            nyListe.leggInn(node.verdi);
            node = node.neste;
        }
        return nyListe;
    }

    // Oppgave 4
    @Override
    public int indeksTil(T verdi) {
        antall();
        Node<T> tmp = hode;
        for (int i = 0; i < antall; i++) {
            if (tmp.verdi.equals(verdi)) return i;
            tmp = tmp.neste;
        }
        return -1;
    }

    @Override
    public boolean inneholder(T verdi) {
        return indeksTil(verdi) != -1;
    }

    // Oppgave 5
    @Override
    public void leggInn(int indeks, T verdi) {
        indeksKontroll(indeks, true);
        int teller = antall;
        if (verdi == null) throw new NullPointerException("Verdi er null");
        Node<T> ny = new Node<T>(verdi);
        if (teller < 1) {
            hode = ny;
            hale = ny;
            return;
        }
        if (indeks == teller) {
            ny.forrige = hale;
            hale.neste = ny;
            hale = ny;
        } else if (indeks == 0) {
            ny.neste = hode;
            hode.forrige = ny;
            hode = ny;
        } else {
            Node<T> før = finnNode(indeks - 1);
            Node<T> etter = finnNode(indeks);
            ny.forrige = før;
            ny.neste = før.neste;
            før.neste = ny;
            etter.forrige = ny;
        }
        endringer++;
        antall++;

    }

    // Oppgave 6
    @Override
    public T fjern(int indeks) {
        indeksKontroll(indeks, false);
        if (indeks == 0) {
            T tmp = hode.verdi;
            hode = hode.neste;
            if (hode == null) {
                hale = null;
                endringer++;
                return tmp;
            }
            hode.forrige = null;
            endringer++;
            return tmp;
        } else if (indeks == antall - 1) {
            T tmp = hale.verdi;
            hale = hale.forrige;
            hale.neste = null;
            endringer++;
            return tmp;
        }
        Node<T> tmpNode = finnNode(indeks);
        T tmp = tmpNode.verdi;
        Node<T> tmpForrige = tmpNode.forrige;
        Node<T> tmpNeste = tmpNode.neste;
        tmpForrige.neste = tmpNeste;
        tmpNeste.forrige = tmpForrige;
        endringer++;
        return tmp;
    }

    @Override
    public boolean fjern(T verdi) {
        if (verdi == null) return false;
        if (!inneholder(verdi)) return false;
        Node<T> tmp = hode;
        for (int i = 0; i < antall; i++) {
            if (tmp.verdi.equals(verdi)) {
               break;
            }
            tmp = tmp.neste;
        }
        if (tmp.neste == null && tmp.forrige == null) {
            hode = null;
            hale = null;
            endringer++;
            return true;
        } else if (tmp.neste == null){
            hale = tmp.forrige;
            hale.neste = null;
            endringer++;
            return true;
        } else if (tmp.forrige == null) {
            hode = tmp.neste;
            hode.forrige = null;
            endringer++;
            return true;
        }
        Node<T> neste = tmp.neste;
        Node<T> forrige = tmp.forrige;
        neste.forrige = forrige;
        forrige.neste = neste;
        endringer++;
        return true;
    }

    // Oppgave 7
    @Override
    public void nullstill() {
        throw new UnsupportedOperationException();
    }

    // Oppgave 8

    @Override
    public Iterator<T> iterator() {
        return new DobbeltLenketListeIterator();
    }

    public Iterator<T> iterator(int indeks) {
        antall();
        if (indeks > antall - 1 || indeks < 0) {
            System.out.println(endringer);
            throw new IndexOutOfBoundsException("indeks ulovlig");
        }
        return new DobbeltLenketListeIterator(indeks);
    }

    private class DobbeltLenketListeIterator implements Iterator<T> {
        private Node<T> denne;
        private boolean kanFjerne;
        private int iteratorendringer;

        private DobbeltLenketListeIterator() {
            denne = hode;                   // Starter på første i lista
            kanFjerne = false;              // Settes true når next() kalles
            iteratorendringer = endringer;  // Teller endringer
        }

        private DobbeltLenketListeIterator(int indeks) {
            denne = finnNode(indeks);
            kanFjerne = false;
            iteratorendringer = endringer;
        }

        @Override
        public boolean hasNext() {
            return denne != null;
        }

        @Override
        public T next() {
            if (iteratorendringer != endringer) throw new ConcurrentModificationException("Endringer er feil");
            if (denne == null) throw new NoSuchElementException("Liste er tom");
            T verdi = denne.verdi;
            kanFjerne = true;
            denne = denne.neste;
            return verdi;
        }

        // Oppgave 9:
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    // Oppgave 10
    public static <T> void sorter(Liste<T> liste, Comparator<? super T> c) {
        throw new UnsupportedOperationException();
    }
}
