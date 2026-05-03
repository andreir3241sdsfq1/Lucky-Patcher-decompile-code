package p138;

import java.util.HashMap;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.raw.ItemType;

/* JADX INFO: renamed from: ﹳﹳ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC4440 {
    PUBLIC(1, "public", true, true, true),
    PRIVATE(2, "private", true, true, true),
    PROTECTED(4, "protected", true, true, true),
    STATIC(8, "static", true, true, true),
    FINAL(16, "final", true, true, true),
    SYNCHRONIZED(32, "synchronized", false, true, false),
    VOLATILE(64, "volatile", false, false, true),
    BRIDGE(64, "bridge", false, true, false),
    TRANSIENT(Opcode.VOLATILE_FIELD_ACCESSOR, "transient", false, false, true),
    VARARGS(Opcode.VOLATILE_FIELD_ACCESSOR, "varargs", false, true, false),
    NATIVE(256, "native", false, true, false),
    INTERFACE(Opcode.JUMBO_OPCODE, "interface", true, false, false),
    ABSTRACT(1024, "abstract", true, true, false),
    STRICTFP(InternalZipConstants.UFT8_NAMES_FLAG, "strictfp", false, true, false),
    SYNTHETIC(4096, "synthetic", true, true, true),
    ANNOTATION(ItemType.CLASS_DATA_ITEM, "annotation", true, false, false),
    ENUM(16384, "enum", true, false, true),
    CONSTRUCTOR(65536, "constructor", false, true, false),
    DECLARED_SYNCHRONIZED(131072, "declared-synchronized", false, true, false);


    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private static final EnumC4440[] f12012;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private static HashMap<String, EnumC4440> f12013;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f12014;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private String f12015;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f12016;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f12017;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean f12018;

    static {
        EnumC4440[] enumC4440ArrValues = values();
        f12012 = enumC4440ArrValues;
        f12013 = new HashMap<>();
        for (EnumC4440 enumC4440 : enumC4440ArrValues) {
            f12013.put(enumC4440.f12015, enumC4440);
        }
    }

    EnumC4440(int i, String str, boolean z, boolean z2, boolean z3) {
        this.f12014 = i;
        this.f12015 = str;
        this.f12016 = z;
        this.f12017 = z2;
        this.f12018 = z3;
    }

    public int getValue() {
        return this.f12014;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f12015;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean m9967(int i) {
        return (i & this.f12014) != 0;
    }
}
