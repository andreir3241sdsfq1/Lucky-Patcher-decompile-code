package com.google.common.cache;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.common.cache.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnumC1361 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final EnumC1361 f4579;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static final EnumC1361 f4580;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static final EnumC1361 f4581;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static final EnumC1361 f4582;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC1361 f4583;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static final /* synthetic */ EnumC1361[] f4584;

    /* JADX INFO: renamed from: com.google.common.cache.ˑ$ʻ, reason: contains not printable characters */
    enum C1362 extends EnumC1361 {
        C1362(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.common.cache.EnumC1361
        /* JADX INFO: renamed from: ʻ */
        boolean mo5061() {
            return false;
        }
    }

    static {
        C1362 c1362 = new C1362("EXPLICIT", 0);
        f4579 = c1362;
        EnumC1361 enumC1361 = new EnumC1361("REPLACED", 1) { // from class: com.google.common.cache.ˑ.ʼ
            {
                C1362 c13622 = null;
            }

            @Override // com.google.common.cache.EnumC1361
            /* JADX INFO: renamed from: ʻ */
            boolean mo5061() {
                return false;
            }
        };
        f4580 = enumC1361;
        EnumC1361 enumC13612 = new EnumC1361("COLLECTED", 2) { // from class: com.google.common.cache.ˑ.ʽ
            {
                C1362 c13622 = null;
            }

            @Override // com.google.common.cache.EnumC1361
            /* JADX INFO: renamed from: ʻ */
            boolean mo5061() {
                return true;
            }
        };
        f4581 = enumC13612;
        EnumC1361 enumC13613 = new EnumC1361("EXPIRED", 3) { // from class: com.google.common.cache.ˑ.ʾ
            {
                C1362 c13622 = null;
            }

            @Override // com.google.common.cache.EnumC1361
            /* JADX INFO: renamed from: ʻ */
            boolean mo5061() {
                return true;
            }
        };
        f4582 = enumC13613;
        EnumC1361 enumC13614 = new EnumC1361("SIZE", 4) { // from class: com.google.common.cache.ˑ.ʿ
            {
                C1362 c13622 = null;
            }

            @Override // com.google.common.cache.EnumC1361
            /* JADX INFO: renamed from: ʻ */
            boolean mo5061() {
                return true;
            }
        };
        f4583 = enumC13614;
        f4584 = new EnumC1361[]{c1362, enumC1361, enumC13612, enumC13613, enumC13614};
    }

    private EnumC1361(String str, int i) {
    }

    public static EnumC1361 valueOf(String str) {
        return (EnumC1361) Enum.valueOf(EnumC1361.class, str);
    }

    public static EnumC1361[] values() {
        return (EnumC1361[]) f4584.clone();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    abstract boolean mo5061();

    /* synthetic */ EnumC1361(String str, int i, C1362 c1362) {
        this(str, i);
    }
}
