package no.oslomet.cs.algdat;

import java.util.NoSuchElementException;

public class Oblig1 {

    private Oblig1() {}
    // Gjenbrukte funksjoner.
    public static void bytt(int[] a, int i, int j) {
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }

    public static int partioner(int[] a, int f, int t, int s) {
        while(true) {
            while (f <= t && a[f] < s) f++;
            while (f <= t && a[t] >= s) t--;
            if (f < t) bytt(a, f, t);
            else break;
        }
        return f;
    }

    public static boolean erOddetall(int a) {
        if (a % 2 == 0) return false;
        else return true;

    }

    // Oppgave 0
    public static int gruppeMedlemmer() {
        return 1;
    }

    // Oppgave 1
    public static int maks(int[] a) {
        if (a.length == 0) throw new NoSuchElementException("Tabbeln har ingen innhold, og derfor ingen av veridene er størst.");
        
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] > a[i+1]) bytt(a, i, i+1);
        }
        return a[a.length-1];
    }

    public static int ombyttinger(int[] a) {
        if (a.length == 0) throw new NoSuchElementException("Tabbeln har ingen innhold, og derfor ingen av veridene er størst.");
        
        int ombyttinger = 0;
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] > a[i+1]) {
                bytt(a, i, i+1);
                ombyttinger++;
            }
        }
        return ombyttinger;
    }

    // Oppgave 2
    public static int antallUlikeSortert(int[] a) {
        if (a.length == 0) return 0;

        int ulike = 1;
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[i-1]) throw new IllegalStateException("Tabbelen er ikke sortert");
            else if (a[i] > a[i-1]) ulike++;
        }
        return ulike;
    }

    // Oppgave 3
    public static int antallUlikeUsortert(int[] a) {
        if (a.length == 0) return 0;

        int ulike = 1;
        boolean newvalue;
        for (int i = 1; i < a.length; i++) {
            newvalue = true;
            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    newvalue = false;
                    break;
                }
            }
            if (newvalue) ulike++;
        }
        return ulike;
    }

    // Oppgave 4
    public static void sorter(int[] a, int fra, int til) {
        if (fra < 0 || til > a.length) throw new IndexOutOfBoundsException("Begrensningene er utenfor tabllens grenser.");
        if (fra >= til) return;
        if (a.length < 2) return;

        int h = til - 1;

        int midt = (fra+h) / 2;
        bytt(a, midt, h);
        int skilleverdi = a[h];
        int start = partioner(a, fra, h - 1, skilleverdi);
        bytt(a, h, start);
        sorter(a, fra, start);
        sorter(a, start + 1, til);
    }

    // Oppgave 5
    public static void delsortering(int[] a) {
        if (a.length < 2) return;
        int v = 0;
        int h = a.length - 1;
        while (true) {
            while (v <= h && erOddetall(a[v])) v++;
            while (v <= h && !erOddetall(a[h])) h--;
            if (v < h) bytt(a, v, h);
            else break;
        }
        sorter(a, 0, v);
        sorter(a, v, a.length);
    }

    // Oppgave 6
    public static void rotasjon(char[] a) {
        if (a.length < 2) return;
        char last = a[a.length - 1];
        for (int i = a.length - 1; i > 0; i--) a[i] = a[i-1];
        a[0] = last;
    }

    // Oppgave 7
    public static void rotasjon(char[] a, int k) {throw new UnsupportedOperationException();}

    // Oppgave 8
    public static String flett(String s, String t) {
        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();
        char[] rArray = new char[sArray.length + tArray.length];
        int i = 0, j = 0;
        while (i < sArray.length && i < tArray.length) {
            rArray[j] = sArray[i];
            j++;
            rArray[j] = tArray[i];
            j++;
            i++;
        }
        while (i < sArray.length) rArray[j++] = sArray[i++];
        while (i < tArray.length) rArray[j++] = tArray[i++];
        return new String(rArray);
    }

    public static String flett(String... s) {
        if (s == null || s.length == 0) return "";
        StringBuilder r = new StringBuilder();
        int m = 0;
        for (String tekst : s)
            if (tekst != null && tekst.length() > m) m = tekst.length();
        for (int j = 0; j < m; j++) {
            for (int i = 0; i < s.length; i++) {
                if (s[i] == null) continue;
                if (j < s[i].length()) r.append(s[i].charAt(j));
            }
        }
        return r.toString();
    }

    // Oppgave 9
    public static int[] indeksSortering(int[] a) {throw new UnsupportedOperationException();}

    // Oppgave 10
    public static int[] tredjeMin(int[] a) {throw new UnsupportedOperationException();}

    // Oppgave 11
    public static boolean inneholdt(String a, String b) {throw new UnsupportedOperationException();}
}