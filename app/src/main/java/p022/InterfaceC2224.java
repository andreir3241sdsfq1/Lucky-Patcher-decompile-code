package p022;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: ʻⁱ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2224<Key> {
    int getItemCount();

    int getItemIndex(Key key);

    Collection<? extends Map.Entry<? extends Key, Integer>> getItems();
}
