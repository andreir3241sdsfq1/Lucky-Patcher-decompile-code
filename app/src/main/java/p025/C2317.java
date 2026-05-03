package p025;

import com.google.common.collect.C1465;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p011.InterfaceC2075;
import p011.InterfaceC2080;
import p027.C2332;
import p124.AbstractC4198;

/* JADX INFO: renamed from: ʻﾞ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2317<EH extends InterfaceC2075> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C2320<EH> f6599;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C2320<EH> f6600;

    /* JADX INFO: renamed from: ʻﾞ.ʻ$ʻ, reason: contains not printable characters */
    class C2318 implements Iterator<InterfaceC2080<EH>> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private C2320<EH> f6601;

        C2318() {
            this.f6601 = C2317.this.f6599;
            this.f6601 = m6222();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6601 != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceC2080<EH> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            C2320<EH> c2320 = this.f6601;
            this.f6601 = m6222();
            return c2320;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        protected C2320<EH> m6222() {
            C2320<EH> c2320 = this.f6601.f6604;
            if (c2320 == C2317.this.f6600) {
                return null;
            }
            while (c2320.f6604 != C2317.this.f6600 && c2320.f6606 == c2320.f6604.f6605 && c2320.getExceptionHandlers().equals(c2320.f6604.getExceptionHandlers())) {
                c2320.m6226();
            }
            return c2320;
        }
    }

    /* JADX INFO: renamed from: ʻﾞ.ʻ$ʼ, reason: contains not printable characters */
    public static class C2319 extends C2332 {
        public C2319(String str, Object... objArr) {
            super(str, objArr);
        }
    }

    /* JADX INFO: renamed from: ʻﾞ.ʻ$ʾ, reason: contains not printable characters */
    private static class C2321<EH extends InterfaceC2075> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public final C2320<EH> f6608;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public final C2320<EH> f6609;

        public C2321(C2320<EH> c2320, C2320<EH> c23202) {
            this.f6608 = c2320;
            this.f6609 = c23202;
        }
    }

    public C2317() {
        C2320<EH> c2320 = new C2320<>(0, 0);
        this.f6599 = c2320;
        C2320<EH> c23202 = new C2320<>(0, 0);
        this.f6600 = c23202;
        c2320.f6604 = c23202;
        c23202.f6603 = c2320;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        if (r0 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        r0 = new p025.C2317.C2320<>(r4, r5);
        r3.f6600.m6227(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        return new p025.C2317.C2321<>(r0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        r4 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        r1 = r3.f6600;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        if (r4 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
    
        r1 = r4.f6605;
        r2 = r4.f6606;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        if (r5 != r2) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        return new p025.C2317.C2321<>(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        if (r5 <= r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005d, code lost:
    
        if (r5 >= r2) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005f, code lost:
    
        r4.m6228(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0067, code lost:
    
        return new p025.C2317.C2321<>(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
    
        if (r5 > r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        r1 = new p025.C2317.C2320<>(r4.f6603.f6606, r5);
        r4.m6227(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
    
        return new p025.C2317.C2321<>(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
    
        r4 = r4.f6604;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007f, code lost:
    
        r4 = new p025.C2317.C2320<>(r1.f6603.f6606, r5);
        r3.f6600.m6227(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0092, code lost:
    
        return new p025.C2317.C2321<>(r0, r4);
     */
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private p025.C2317.C2321<EH> m6217(int r4, int r5) {
        /*
            r3 = this;
            ʻﾞ.ʻ$ʽ<EH extends ʻˎ.ʾ> r0 = r3.f6599
            ʻﾞ.ʻ$ʽ<EH extends ʻˎ.ʾ> r0 = r0.f6604
        L4:
            ʻﾞ.ʻ$ʽ<EH extends ʻˎ.ʾ> r1 = r3.f6600
            if (r0 == r1) goto L37
            int r1 = r0.f6605
            int r2 = r0.f6606
            if (r4 != r1) goto Lf
            goto L38
        Lf:
            if (r4 <= r1) goto L18
            if (r4 >= r2) goto L18
            ʻﾞ.ʻ$ʽ r0 = r0.m6228(r4)
            goto L38
        L18:
            if (r4 >= r1) goto L34
            if (r5 > r1) goto L2a
            ʻﾞ.ʻ$ʽ r1 = new ʻﾞ.ʻ$ʽ
            r1.<init>(r4, r5)
            r0.m6227(r1)
            ʻﾞ.ʻ$ʾ r4 = new ʻﾞ.ʻ$ʾ
            r4.<init>(r1, r1)
            return r4
        L2a:
            ʻﾞ.ʻ$ʽ r2 = new ʻﾞ.ʻ$ʽ
            r2.<init>(r4, r1)
            r0.m6227(r2)
            r0 = r2
            goto L38
        L34:
            ʻﾞ.ʻ$ʽ<EH extends ʻˎ.ʾ> r0 = r0.f6604
            goto L4
        L37:
            r0 = 0
        L38:
            if (r0 != 0) goto L4a
            ʻﾞ.ʻ$ʽ r0 = new ʻﾞ.ʻ$ʽ
            r0.<init>(r4, r5)
            ʻﾞ.ʻ$ʽ<EH extends ʻˎ.ʾ> r4 = r3.f6600
            r4.m6227(r0)
            ʻﾞ.ʻ$ʾ r4 = new ʻﾞ.ʻ$ʾ
            r4.<init>(r0, r0)
            return r4
        L4a:
            r4 = r0
        L4b:
            ʻﾞ.ʻ$ʽ<EH extends ʻˎ.ʾ> r1 = r3.f6600
            if (r4 == r1) goto L7f
            int r1 = r4.f6605
            int r2 = r4.f6606
            if (r5 != r2) goto L5b
            ʻﾞ.ʻ$ʾ r5 = new ʻﾞ.ʻ$ʾ
            r5.<init>(r0, r4)
            return r5
        L5b:
            if (r5 <= r1) goto L68
            if (r5 >= r2) goto L68
            r4.m6228(r5)
            ʻﾞ.ʻ$ʾ r5 = new ʻﾞ.ʻ$ʾ
            r5.<init>(r0, r4)
            return r5
        L68:
            if (r5 > r1) goto L7c
            ʻﾞ.ʻ$ʽ r1 = new ʻﾞ.ʻ$ʽ
            ʻﾞ.ʻ$ʽ<EH extends ʻˎ.ʾ> r2 = r4.f6603
            int r2 = r2.f6606
            r1.<init>(r2, r5)
            r4.m6227(r1)
            ʻﾞ.ʻ$ʾ r4 = new ʻﾞ.ʻ$ʾ
            r4.<init>(r0, r1)
            return r4
        L7c:
            ʻﾞ.ʻ$ʽ<EH extends ʻˎ.ʾ> r4 = r4.f6604
            goto L4b
        L7f:
            ʻﾞ.ʻ$ʽ r4 = new ʻﾞ.ʻ$ʽ
            ʻﾞ.ʻ$ʽ<EH extends ʻˎ.ʾ> r1 = r1.f6603
            int r1 = r1.f6606
            r4.<init>(r1, r5)
            ʻﾞ.ʻ$ʽ<EH extends ʻˎ.ʾ> r5 = r3.f6600
            r5.m6227(r4)
            ʻﾞ.ʻ$ʾ r5 = new ʻﾞ.ʻ$ʾ
            r5.<init>(r0, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p025.C2317.m6217(int, int):ʻﾞ.ʻ$ʾ");
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static <EH extends InterfaceC2075> List<InterfaceC2080<EH>> m6218(List<? extends InterfaceC2080<? extends EH>> list) {
        C2317 c2317 = new C2317();
        for (InterfaceC2080<? extends EH> interfaceC2080 : list) {
            int startCodeAddress = interfaceC2080.getStartCodeAddress();
            int codeUnitCount = interfaceC2080.getCodeUnitCount() + startCodeAddress;
            Iterator<? extends EH> it = interfaceC2080.getExceptionHandlers().iterator();
            while (it.hasNext()) {
                c2317.m6219(startCodeAddress, codeUnitCount, it.next());
            }
        }
        return c2317.m6220();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m6219(int i, int i2, EH eh) {
        C2321<EH> c2321M6217 = m6217(i, i2);
        C2320<EH> c2320 = c2321M6217.f6608;
        C2320<EH> c23202 = c2321M6217.f6609;
        do {
            int i3 = c2320.f6605;
            if (i3 > i) {
                C2320<EH> c23203 = new C2320<>(i, i3);
                c2320.m6227(c23203);
                c2320 = c23203;
            }
            c2320.m6223(eh);
            i = c2320.f6606;
            c2320 = c2320.f6604;
        } while (c2320.f6603 != c23202);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public List<InterfaceC2080<EH>> m6220() {
        return C1465.m5260(new C2318());
    }

    /* JADX INFO: renamed from: ʻﾞ.ʻ$ʽ, reason: contains not printable characters */
    private static class C2320<EH extends InterfaceC2075> extends AbstractC4198<EH> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C2320<EH> f6603;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C2320<EH> f6604;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int f6605;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public int f6606;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public List<EH> f6607;

        public C2320(int i, int i2) {
            this.f6603 = null;
            this.f6604 = null;
            this.f6607 = C1465.m5258();
            this.f6605 = i;
            this.f6606 = i2;
        }

        @Override // p011.InterfaceC2080
        public int getCodeUnitCount() {
            return this.f6606 - this.f6605;
        }

        @Override // p011.InterfaceC2080
        public List<EH> getExceptionHandlers() {
            return this.f6607;
        }

        @Override // p011.InterfaceC2080
        public int getStartCodeAddress() {
            return this.f6605;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m6223(EH eh) {
            for (EH eh2 : this.f6607) {
                String exceptionType = eh2.getExceptionType();
                String exceptionType2 = eh.getExceptionType();
                if (exceptionType == null) {
                    if (exceptionType2 == null) {
                        if (eh2.getHandlerCodeAddress() != eh.getHandlerCodeAddress()) {
                            throw new C2319("Multiple overlapping catch all handlers with different handlers", new Object[0]);
                        }
                        return;
                    }
                } else if (exceptionType.equals(exceptionType2)) {
                    return;
                }
            }
            this.f6607.add(eh);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void m6224(C2320<EH> c2320) {
            C2320<EH> c23202 = this.f6604;
            c23202.f6603 = c2320;
            c2320.f6604 = c23202;
            c2320.f6603 = this;
            this.f6604 = c2320;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void m6225() {
            C2320<EH> c2320 = this.f6604;
            c2320.f6603 = this.f6603;
            this.f6603.f6604 = c2320;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void m6226() {
            C2320<EH> c2320 = this.f6604;
            this.f6606 = c2320.f6606;
            c2320.m6225();
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public void m6227(C2320<EH> c2320) {
            C2320<EH> c23202 = this.f6603;
            c23202.f6604 = c2320;
            c2320.f6603 = c23202;
            c2320.f6604 = this;
            this.f6603 = c2320;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public C2320<EH> m6228(int i) {
            C2320<EH> c2320 = new C2320<>(i, this.f6606, this.f6607);
            this.f6606 = i;
            m6224(c2320);
            return c2320;
        }

        public C2320(int i, int i2, List<EH> list) {
            this.f6603 = null;
            this.f6604 = null;
            this.f6607 = C1465.m5258();
            this.f6605 = i;
            this.f6606 = i2;
            this.f6607 = C1465.m5259(list);
        }
    }
}
