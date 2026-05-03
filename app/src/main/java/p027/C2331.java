package p027;

import com.google.common.collect.AbstractC1444;
import com.google.common.collect.AbstractC1487;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import p077.InterfaceC2939;
import p083.C3000;

/* JADX INFO: renamed from: ʼʻ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2331 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <T> int m6242(Comparator<? super T> comparator, Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        Iterator<? extends T> it = iterable2.iterator();
        Iterator<? extends T> it2 = iterable.iterator();
        while (it2.hasNext()) {
            try {
                int iCompare = comparator.compare(it2.next(), it.next());
                if (iCompare != 0) {
                    return iCompare;
                }
            } catch (NoSuchElementException unused) {
                return 1;
            }
        }
        return it.hasNext() ? -1 : 0;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static <T extends Comparable<? super T>> int m6243(Collection<? extends T> collection, Collection<? extends T> collection2) {
        int iM8001 = C3000.m8001(collection.size(), collection2.size());
        if (iM8001 != 0) {
            return iM8001;
        }
        Iterator<? extends T> it = collection2.iterator();
        Iterator<? extends T> it2 = collection.iterator();
        while (it2.hasNext()) {
            int iCompareTo = it2.next().compareTo(it.next());
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static <T extends Comparable<T>> int m6244(Collection<? extends T> collection, Collection<? extends T> collection2) {
        int iM8001 = C3000.m8001(collection.size(), collection2.size());
        if (iM8001 != 0) {
            return iM8001;
        }
        m6248(collection);
        m6248(collection2);
        Iterator<? extends T> it = collection2.iterator();
        Iterator<? extends T> it2 = collection.iterator();
        while (it2.hasNext()) {
            int iCompareTo = it2.next().compareTo(it.next());
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static <T> boolean m6245(Iterable<? extends T> iterable) {
        if (!(iterable instanceof SortedSet)) {
            return false;
        }
        Comparator comparator = ((SortedSet) iterable).comparator();
        return comparator == null || comparator.equals(AbstractC1444.m5197());
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static <T> int m6246(Iterable<T> iterable, InterfaceC2939<? super T> interfaceC2939) {
        Iterator<T> it = iterable.iterator();
        int i = 0;
        int i2 = -1;
        while (it.hasNext()) {
            if (interfaceC2939.apply(it.next())) {
                i2 = i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static <T> int m6247(Iterable<T> iterable) {
        Iterator<T> it = iterable.iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + it.next().hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static <T> SortedSet<? extends T> m6248(Collection<? extends T> collection) {
        return m6245(collection) ? (SortedSet) collection : AbstractC1487.m5314(collection);
    }
}
