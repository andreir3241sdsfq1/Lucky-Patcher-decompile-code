package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.app.C0510;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jf.dexlib2.Opcode;
import p115.C4131;
import p131.C4364;

/* JADX INFO: renamed from: androidx.core.app.ʻᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0438 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Context f1851;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Notification.Builder f1852;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C0510.C0513 f1853;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private RemoteViews f1854;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private RemoteViews f1855;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final List<Bundle> f1856 = new ArrayList();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final Bundle f1857 = new Bundle();

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f1858;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private RemoteViews f1859;

    C0438(C0510.C0513 c0513) {
        Icon icon;
        List<String> listM1414;
        this.f1853 = c0513;
        this.f1851 = c0513.f1906;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            this.f1852 = new Notification.Builder(c0513.f1906, c0513.f1921);
        } else {
            this.f1852 = new Notification.Builder(c0513.f1906);
        }
        Notification notification = c0513.f1944;
        this.f1852.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, c0513.f1922).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(c0513.f1914).setContentText(c0513.f1916).setContentInfo(c0513.f1926).setContentIntent(c0513.f1918).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(c0513.f1920, (notification.flags & Opcode.VOLATILE_FIELD_ACCESSOR) != 0).setLargeIcon(c0513.f1924).setNumber(c0513.f1928).setProgress(c0513.f1941, c0513.f1943, c0513.f1945);
        if (i < 21) {
            this.f1852.setSound(notification.sound, notification.audioStreamType);
        }
        if (i >= 16) {
            this.f1852.setSubText(c0513.f1936).setUsesChronometer(c0513.f1934).setPriority(c0513.f1930);
            Iterator<C0510.C0511> it = c0513.f1908.iterator();
            while (it.hasNext()) {
                m1413(it.next());
            }
            Bundle bundle = c0513.f1907;
            if (bundle != null) {
                this.f1857.putAll(bundle);
            }
            if (Build.VERSION.SDK_INT < 20) {
                if (c0513.f1950) {
                    this.f1857.putBoolean("android.support.localOnly", true);
                }
                String str = c0513.f1947;
                if (str != null) {
                    this.f1857.putString("android.support.groupKey", str);
                    if (c0513.f1948) {
                        this.f1857.putBoolean("android.support.isGroupSummary", true);
                    } else {
                        this.f1857.putBoolean("android.support.useSideChannel", true);
                    }
                }
                String str2 = c0513.f1949;
                if (str2 != null) {
                    this.f1857.putString("android.support.sortKey", str2);
                }
            }
            this.f1854 = c0513.f1913;
            this.f1855 = c0513.f1935;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 17) {
            this.f1852.setShowWhen(c0513.f1932);
        }
        if (i2 >= 19 && i2 < 21 && (listM1414 = m1414(m1415(c0513.f1910), c0513.f1946)) != null && !listM1414.isEmpty()) {
            this.f1857.putStringArray("android.people", (String[]) listM1414.toArray(new String[listM1414.size()]));
        }
        if (i2 >= 20) {
            this.f1852.setLocalOnly(c0513.f1950).setGroup(c0513.f1947).setGroupSummary(c0513.f1948).setSortKey(c0513.f1949);
            this.f1858 = c0513.f1927;
        }
        if (i2 >= 21) {
            this.f1852.setCategory(c0513.f1940).setColor(c0513.f1911).setVisibility(c0513.f1909).setPublicVersion(c0513.f1915).setSound(notification.sound, notification.audioAttributes);
            List listM14142 = i2 < 28 ? m1414(m1415(c0513.f1910), c0513.f1946) : c0513.f1946;
            if (listM14142 != null && !listM14142.isEmpty()) {
                Iterator it2 = listM14142.iterator();
                while (it2.hasNext()) {
                    this.f1852.addPerson((String) it2.next());
                }
            }
            this.f1859 = c0513.f1917;
            if (c0513.f1912.size() > 0) {
                Bundle bundle2 = c0513.m1534().getBundle("android.car.EXTENSIONS");
                bundle2 = bundle2 == null ? new Bundle() : bundle2;
                Bundle bundle3 = new Bundle(bundle2);
                Bundle bundle4 = new Bundle();
                for (int i3 = 0; i3 < c0513.f1912.size(); i3++) {
                    bundle4.putBundle(Integer.toString(i3), C0440.m1421(c0513.f1912.get(i3)));
                }
                bundle2.putBundle("invisible_actions", bundle4);
                bundle3.putBundle("invisible_actions", bundle4);
                c0513.m1534().putBundle("android.car.EXTENSIONS", bundle2);
                this.f1857.putBundle("android.car.EXTENSIONS", bundle3);
            }
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 23 && (icon = c0513.f1942) != null) {
            this.f1852.setSmallIcon(icon);
        }
        if (i4 >= 24) {
            this.f1852.setExtras(c0513.f1907).setRemoteInputHistory(c0513.f1939);
            RemoteViews remoteViews = c0513.f1913;
            if (remoteViews != null) {
                this.f1852.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = c0513.f1935;
            if (remoteViews2 != null) {
                this.f1852.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = c0513.f1917;
            if (remoteViews3 != null) {
                this.f1852.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (i4 >= 26) {
            this.f1852.setBadgeIconType(c0513.f1919).setSettingsText(c0513.f1937).setShortcutId(c0513.f1925).setTimeoutAfter(c0513.f1929).setGroupAlertBehavior(c0513.f1927);
            if (c0513.f1938) {
                this.f1852.setColorized(c0513.f1951);
            }
            if (!TextUtils.isEmpty(c0513.f1921)) {
                this.f1852.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i4 >= 28) {
            Iterator<C0452> it3 = c0513.f1910.iterator();
            while (it3.hasNext()) {
                this.f1852.addPerson(it3.next().m1444());
            }
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            this.f1852.setAllowSystemGeneratedContextualActions(c0513.f1931);
            this.f1852.setBubbleMetadata(C0510.C0512.m1530(null));
            C4364 c4364 = c0513.f1923;
            if (c4364 != null) {
                this.f1852.setLocusId(c4364.m9757());
            }
        }
        if (c0513.f1933) {
            if (this.f1853.f1948) {
                this.f1858 = 2;
            } else {
                this.f1858 = 1;
            }
            this.f1852.setVibrate(null);
            this.f1852.setSound(null);
            int i6 = notification.defaults & (-4);
            notification.defaults = i6;
            this.f1852.setDefaults(i6);
            if (i5 >= 26) {
                if (TextUtils.isEmpty(this.f1853.f1947)) {
                    this.f1852.setGroup("silent");
                }
                this.f1852.setGroupAlertBehavior(this.f1858);
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m1413(C0510.C0511 c0511) {
        int i = Build.VERSION.SDK_INT;
        if (i < 20) {
            if (i >= 16) {
                this.f1856.add(C0440.m1425(this.f1852, c0511));
                return;
            }
            return;
        }
        IconCompat iconCompatM1524 = c0511.m1524();
        Notification.Action.Builder builder = i >= 23 ? new Notification.Action.Builder(iconCompatM1524 != null ? iconCompatM1524.m1569() : null, c0511.m1528(), c0511.m1520()) : new Notification.Action.Builder(iconCompatM1524 != null ? iconCompatM1524.m1563() : 0, c0511.m1528(), c0511.m1520());
        if (c0511.m1525() != null) {
            for (RemoteInput remoteInput : C0453.m1447(c0511.m1525())) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = c0511.m1523() != null ? new Bundle(c0511.m1523()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", c0511.m1521());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            builder.setAllowGeneratedReplies(c0511.m1521());
        }
        bundle.putInt("android.support.action.semanticAction", c0511.m1526());
        if (i2 >= 28) {
            builder.setSemanticAction(c0511.m1526());
        }
        if (i2 >= 29) {
            builder.setContextual(c0511.m1529());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", c0511.m1527());
        builder.addExtras(bundle);
        this.f1852.addAction(builder.build());
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static List<String> m1414(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        C4131 c4131 = new C4131(list.size() + list2.size());
        c4131.addAll(list);
        c4131.addAll(list2);
        return new ArrayList(c4131);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static List<String> m1415(List<C0452> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C0452> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m1443());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m1416(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public Notification m1417() {
        this.f1853.getClass();
        Notification notificationM1418 = m1418();
        RemoteViews remoteViews = this.f1853.f1913;
        if (remoteViews != null) {
            notificationM1418.contentView = remoteViews;
        }
        return notificationM1418;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected Notification m1418() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            return this.f1852.build();
        }
        if (i >= 24) {
            Notification notificationBuild = this.f1852.build();
            if (this.f1858 != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & Opcode.JUMBO_OPCODE) != 0 && this.f1858 == 2) {
                    m1416(notificationBuild);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & Opcode.JUMBO_OPCODE) == 0 && this.f1858 == 1) {
                    m1416(notificationBuild);
                }
            }
            return notificationBuild;
        }
        if (i >= 21) {
            this.f1852.setExtras(this.f1857);
            Notification notificationBuild2 = this.f1852.build();
            RemoteViews remoteViews = this.f1854;
            if (remoteViews != null) {
                notificationBuild2.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.f1855;
            if (remoteViews2 != null) {
                notificationBuild2.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.f1859;
            if (remoteViews3 != null) {
                notificationBuild2.headsUpContentView = remoteViews3;
            }
            if (this.f1858 != 0) {
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & Opcode.JUMBO_OPCODE) != 0 && this.f1858 == 2) {
                    m1416(notificationBuild2);
                }
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & Opcode.JUMBO_OPCODE) == 0 && this.f1858 == 1) {
                    m1416(notificationBuild2);
                }
            }
            return notificationBuild2;
        }
        if (i >= 20) {
            this.f1852.setExtras(this.f1857);
            Notification notificationBuild3 = this.f1852.build();
            RemoteViews remoteViews4 = this.f1854;
            if (remoteViews4 != null) {
                notificationBuild3.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.f1855;
            if (remoteViews5 != null) {
                notificationBuild3.bigContentView = remoteViews5;
            }
            if (this.f1858 != 0) {
                if (notificationBuild3.getGroup() != null && (notificationBuild3.flags & Opcode.JUMBO_OPCODE) != 0 && this.f1858 == 2) {
                    m1416(notificationBuild3);
                }
                if (notificationBuild3.getGroup() != null && (notificationBuild3.flags & Opcode.JUMBO_OPCODE) == 0 && this.f1858 == 1) {
                    m1416(notificationBuild3);
                }
            }
            return notificationBuild3;
        }
        if (i >= 19) {
            SparseArray<Bundle> sparseArrayM1420 = C0440.m1420(this.f1856);
            if (sparseArrayM1420 != null) {
                this.f1857.putSparseParcelableArray("android.support.actionExtras", sparseArrayM1420);
            }
            this.f1852.setExtras(this.f1857);
            Notification notificationBuild4 = this.f1852.build();
            RemoteViews remoteViews6 = this.f1854;
            if (remoteViews6 != null) {
                notificationBuild4.contentView = remoteViews6;
            }
            RemoteViews remoteViews7 = this.f1855;
            if (remoteViews7 != null) {
                notificationBuild4.bigContentView = remoteViews7;
            }
            return notificationBuild4;
        }
        if (i < 16) {
            return this.f1852.getNotification();
        }
        Notification notificationBuild5 = this.f1852.build();
        Bundle bundleM1519 = C0510.m1519(notificationBuild5);
        Bundle bundle = new Bundle(this.f1857);
        for (String str : this.f1857.keySet()) {
            if (bundleM1519.containsKey(str)) {
                bundle.remove(str);
            }
        }
        bundleM1519.putAll(bundle);
        SparseArray<Bundle> sparseArrayM14202 = C0440.m1420(this.f1856);
        if (sparseArrayM14202 != null) {
            C0510.m1519(notificationBuild5).putSparseParcelableArray("android.support.actionExtras", sparseArrayM14202);
        }
        RemoteViews remoteViews8 = this.f1854;
        if (remoteViews8 != null) {
            notificationBuild5.contentView = remoteViews8;
        }
        RemoteViews remoteViews9 = this.f1855;
        if (remoteViews9 != null) {
            notificationBuild5.bigContentView = remoteViews9;
        }
        return notificationBuild5;
    }
}
