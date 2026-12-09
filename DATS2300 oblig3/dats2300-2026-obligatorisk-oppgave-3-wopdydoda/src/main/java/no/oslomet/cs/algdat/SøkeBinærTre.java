package no.oslomet.cs.algdat;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.StringJoiner;

public class SøkeBinærTre<T>  implements Beholder<T> {

    // En del kode er ferdig implementert, hopp til linje 91 for Oppgave 1

    private static final class Node<T> { // En indre nodeklasse
        private T verdi; // Nodens verdi
        private Node<T> venstre, høyre, forelder; // barn og forelder

        // Konstruktører
        private Node(T verdi, Node<T> v, Node<T> h, Node<T> f) {
            this.verdi = verdi;
            venstre = v; høyre = h; forelder = f;
        }
        private Node(T verdi, Node<T> f) {
            this(verdi, null, null, f);
        }

        @Override
        public String toString() {return verdi.toString();}
    } // class Node

    private final class SBTIterator implements Iterator<T> {
        Node<T> neste;
        public SBTIterator() {
            neste = førstePostorden(rot);
        }

        public boolean hasNext() {
            return (neste != null);
        }

        public T next() {
            Node<T> denne = neste;
            neste = nestePostorden(denne);
            return denne.verdi;
        }
    }

    public Iterator<T> iterator() {
        return new SBTIterator();
    }

    private Node<T> rot;
    private int antall;
    private int endringer;

    private final Comparator<? super T> comp;

    public SøkeBinærTre(Comparator<? super T> c) {
        rot = null; antall = 0;
        comp = c;
    }

    public boolean inneholder(T verdi) {
        if (verdi == null) return false;

        Node<T> p = rot;
        while (p != null) {
            int cmp = comp.compare(verdi, p.verdi);
            if (cmp < 0) p = p.venstre;
            else if (cmp > 0) p = p.høyre;
            else return true;
        }
        return false;
    }

    public int antall() { return antall; }

    public String toStringPostOrder() {
        if (tom()) return "[]";

        StringJoiner s = new StringJoiner(", ", "[", "]");

        Node<T> p = førstePostorden(rot);
        while (p != null) {
            s.add(p.verdi.toString());
            p = nestePostorden(p);
        }

        return s.toString();
    }

    public boolean tom() { return antall == 0; }

    // Oppgave 1
    public boolean leggInn(T verdi) {
        if (verdi == null) throw new NullPointerException("Verdien er null");
        if (rot == null) {
            rot = new Node<T>(verdi, null);
            antall++;
            return true;
        }
        Node forrige = null;
        Node<T> denne = rot;
        int cmp = 0;
        while (denne != null) {
            cmp = comp.compare(verdi, denne.verdi);
            forrige = denne;
            if (cmp < 0) {
                denne = denne.venstre;
            }
            else {
                denne = denne.høyre;
            }
        }
        if (cmp < 0) forrige.venstre = new Node(verdi, forrige);
        else forrige.høyre = new Node(verdi, forrige);
        antall++;
        return true;
    }


    // Oppgave 2
    public int antall(T verdi){
        if (verdi == null) return 0;
        Node<T> denne = rot;
        int teller = 0;
        while (denne != null) {
            int cmpVal = comp.compare(verdi, denne.verdi);
            if (cmpVal < 0)
                denne = denne.venstre;
            else if (cmpVal > 0)
                denne = denne.høyre;
            else if (denne != null) {
                teller++;
                denne = denne.høyre;
            }
        }
        return teller;
    }

    // Oppgave 3
    private Node<T> førstePostorden(Node<T> p) {
        while (true) {
            if (p.venstre != null) {
                p = p.venstre;
            } else if (p.høyre != null) {
                p = p.høyre;
            } else {
                return p;
            }
        }
    }

    private Node<T> nestePostorden(Node<T> p) {
        Node<T> forelder = p.forelder;
        if (forelder == null) return null;
        if (p == forelder.høyre || forelder.høyre == null) return forelder;
        return førstePostorden(forelder.høyre);
    }

    // Oppgave 4
    public void postOrden(Oppgave<? super T> oppgave) {
        Node<T> node = førstePostorden(rot);
        while (node != null) {
            oppgave.utførOppgave(node.verdi);
            node = nestePostorden(node);
        }
    }

    public void postOrdenRekursiv(Oppgave<? super T> oppgave) {
        postOrdenRekursiv(rot, oppgave); // Ferdig implementert
    }

    private void postOrdenRekursiv(Node<T> p, Oppgave<? super T> oppgave) {
        if (p == null) return;
        postOrdenRekursiv(p.venstre, oppgave);
        postOrdenRekursiv(p.høyre, oppgave);
        oppgave.utførOppgave(p.verdi);
    }

    // Oppgave 5
    public boolean fjern(T verdi) {
        if (!inneholder(verdi)) return false;
        Node<T> node = rot, forelderNode = null;
        while ( node != null) {
            int cmp = comp.compare(verdi, node.verdi);
            if (cmp < 0) {
                forelderNode = node;
                node = node.venstre;
                node.forelder = forelderNode;
            } else if (cmp > 0) {
                forelderNode = node;
                node = node.høyre;
                node.forelder = forelderNode;
            } else break;
        }
        if (node == null) return false;
        if (node.venstre == null || node.høyre == null) {
            Node<T> barn = node.venstre != null ? node.venstre : node.høyre;
            if (node == rot) {
                rot = barn;
            } else if (node == forelderNode.venstre) {
                forelderNode.venstre = barn;
                if (barn != null) {
                    barn.forelder = forelderNode;
                }
            } else {
                forelderNode.høyre = barn;
                if (barn != null) {
                    barn.forelder = forelderNode;
                }
            }
        } else {
            Node<T> node1 = node, nesteNode = node.høyre;
            while (nesteNode.venstre != null) {
                node1 = nesteNode;
                nesteNode = nesteNode.venstre;
            }
            node.verdi = nesteNode.verdi;
            if (node1 != node) {
                node1.venstre = nesteNode.høyre;
                if (nesteNode.høyre != null) nesteNode.høyre.forelder = node1;
            } else {
                node1.høyre = nesteNode.høyre;
                if (nesteNode.høyre != null) nesteNode.høyre.forelder = node1;
            }
        }
        antall--;
        return true;
    }

    public int fjernAlle(T verdi) {
        boolean c = fjern(verdi);
        int ganger = 0;
        while (c) {
            ganger++;
            c = fjern(verdi);
        }
        return ganger;
    }

    public void nullstill() {
        while (rot != null) {
            fjern(rot.verdi);
        }
    }
}