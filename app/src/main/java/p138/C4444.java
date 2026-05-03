package p138;

import com.google.common.collect.C1398;
import java.util.EnumMap;
import java.util.HashMap;

/* JADX INFO: renamed from: ﹳﹳ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4444 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final int f12330;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final int f12331;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final EnumC4442[] f12332 = new EnumC4442[255];

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final EnumMap<EnumC4442, Short> f12333;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final HashMap<String, EnumC4442> f12334;

    private C4444(int i, int i2) {
        if (i >= 21) {
            this.f12330 = i;
            this.f12331 = C4448.m9986(i);
        } else if (i2 < 0 || i2 >= 39) {
            this.f12330 = i;
            this.f12331 = i2;
        } else {
            this.f12330 = C4448.m9987(i2);
            this.f12331 = i2;
        }
        this.f12333 = new EnumMap<>(EnumC4442.class);
        this.f12334 = C1398.m5084();
        int i3 = m9982() ? this.f12331 : this.f12330;
        for (EnumC4442 enumC4442 : EnumC4442.values()) {
            Short shMo5123 = (m9982() ? enumC4442.f12321 : enumC4442.f12320).mo5123(Integer.valueOf(i3));
            if (shMo5123 != null) {
                if (!enumC4442.f12324.f12058) {
                    this.f12332[shMo5123.shortValue()] = enumC4442;
                }
                this.f12333.put(enumC4442, shMo5123);
                this.f12334.put(enumC4442.f12322.toLowerCase(), enumC4442);
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static C4444 m9978(int i) {
        return new C4444(i, -1);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C4444 m9979() {
        return m9978(20);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public EnumC4442 m9980(int i) {
        if (i == 256) {
            return EnumC4442.f12282;
        }
        if (i == 512) {
            return EnumC4442.f12283;
        }
        if (i == 768) {
            return EnumC4442.f12284;
        }
        if (i < 0) {
            return null;
        }
        EnumC4442[] enumC4442Arr = this.f12332;
        if (i < enumC4442Arr.length) {
            return enumC4442Arr[i];
        }
        return null;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public Short m9981(EnumC4442 enumC4442) {
        return this.f12333.get(enumC4442);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean m9982() {
        return this.f12331 != -1;
    }
}
