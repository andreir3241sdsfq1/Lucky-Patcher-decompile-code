package p030;

import java.io.IOException;
import java.io.InputStream;
import p029.C2516;
import p136.C4414;

/* JADX INFO: renamed from: ʼʾ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2518 {

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private static int f6743 = 5;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int f6744;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C4414 f6745;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C2516 f6747;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int[] f6748;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean f6750;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f6751;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f6752;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f6753;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f6754;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int[] f6755;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private int f6756;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private int f6757;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private int f6758;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f6746 = false;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private C2519 f6749 = new C2519();

    /* JADX INFO: renamed from: ʼʾ.ʼ$ʻ, reason: contains not printable characters */
    private static final class C2519 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private int[] f6759 = new int[32];

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private int f6760;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private int f6761;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private int f6762;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private void m6675(int i) {
            int[] iArr = this.f6759;
            int length = iArr.length;
            int i2 = this.f6760;
            int i3 = length - i2;
            if (i3 > i) {
                return;
            }
            int[] iArr2 = new int[(iArr.length + i3) * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f6759 = iArr2;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public final void m6676() {
            int i = this.f6760;
            if (i == 0) {
                return;
            }
            int i2 = this.f6759[i - 1];
            int i3 = i2 * 2;
            if ((i - 2) - i3 == 0) {
                return;
            }
            this.f6760 = i - (i3 + 2);
            this.f6761 -= i2;
            this.f6762--;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public final int m6677() {
            int i = this.f6760;
            if (i == 0) {
                return 0;
            }
            return this.f6759[i - 1];
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public final int m6678() {
            return this.f6762;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public final void m6679() {
            m6675(2);
            int i = this.f6760;
            int[] iArr = this.f6759;
            iArr[i] = 0;
            iArr[i + 1] = 0;
            this.f6760 = i + 2;
            this.f6762++;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public final boolean m6680() {
            int[] iArr;
            int i;
            int i2 = this.f6760;
            if (i2 == 0 || (i = (iArr = this.f6759)[i2 - 1]) == 0) {
                return false;
            }
            int i3 = i - 1;
            int i4 = i2 - 3;
            iArr[i4] = i3;
            iArr[i4 - ((i3 * 2) + 1)] = i3;
            this.f6760 = i2 - 2;
            this.f6761--;
            return true;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public final void m6681(int i, int i2) {
            if (this.f6762 == 0) {
                m6679();
            }
            m6675(2);
            int i3 = this.f6760;
            int i4 = i3 - 1;
            int[] iArr = this.f6759;
            int i5 = iArr[i4];
            int i6 = (i3 - 2) - (i5 * 2);
            int i7 = i5 + 1;
            iArr[i6] = i7;
            iArr[i4] = i;
            iArr[i3] = i2;
            iArr[i3 + 1] = i7;
            this.f6760 = i3 + 2;
            this.f6761++;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public final void m6682() {
            this.f6760 = 0;
            this.f6761 = 0;
            this.f6762 = 0;
        }
    }

    public C2518() {
        m6661();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
    
        throw new java.io.IOException("Invalid resource ids size (" + r2 + ").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01c2, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r7 + ").");
     */
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m6659() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p030.C2518.m6659():void");
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static void m6660(C4414 c4414, int i) throws IOException {
        int iM9866 = c4414.m9866();
        if (iM9866 == i) {
            return;
        }
        throw new IOException("Expected chunk of type 0x" + Integer.toHexString(i) + ", read 0x" + Integer.toHexString(iM9866) + ".");
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private final void m6661() {
        this.f6751 = -1;
        this.f6752 = -1;
        this.f6753 = -1;
        this.f6754 = -1;
        this.f6755 = null;
        this.f6756 = -1;
        this.f6757 = -1;
        this.f6758 = -1;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m6662() {
        if (this.f6746) {
            this.f6746 = false;
            try {
                this.f6745.m9861();
            } catch (IOException unused) {
            }
            this.f6745 = null;
            this.f6747 = null;
            this.f6748 = null;
            this.f6749.m6682();
            m6661();
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m6663(int i) {
        if (this.f6748 == null) {
            return -1;
        }
        int i2 = 0;
        while (true) {
            int[] iArr = this.f6748;
            if (i2 >= iArr.length) {
                return -1;
            }
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public int m6664() {
        if (this.f6751 != 2) {
            return -1;
        }
        return this.f6755.length / f6743;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int m6665() {
        return f6743;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public String m6666(int i) {
        int i2 = this.f6755[m6668(i) + 1];
        return i2 == -1 ? "" : this.f6747.m6649(i2);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int m6667(int i) {
        int i2 = this.f6755[m6668(i) + 1];
        int[] iArr = this.f6748;
        if (iArr == null || i2 < 0 || i2 >= iArr.length) {
            return 0;
        }
        return iArr[i2];
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public final int m6668(int i) {
        if (this.f6751 != 2) {
            throw new IndexOutOfBoundsException("Current event is not START_TAG.");
        }
        int i2 = f6743 * i;
        if (i2 < this.f6755.length) {
            return i2;
        }
        throw new IndexOutOfBoundsException("Invalid attribute index (" + i + ").");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public String m6669(int i) {
        int iM6668 = m6668(i);
        int[] iArr = this.f6755;
        if (iArr[iM6668 + 3] != 3) {
            return "";
        }
        return this.f6747.m6649(iArr[iM6668 + 2]);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public int m6670(int i) {
        return this.f6755[m6668(i) + 3];
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public String m6671() {
        int i = this.f6756;
        if (i == -1) {
            return null;
        }
        return this.f6747.m6649(this.f6755[m6668(i) + 2]);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public String m6672() {
        int i = this.f6753;
        if (i == -1) {
            return null;
        }
        int i2 = this.f6751;
        if (i2 == 2 || i2 == 3) {
            return this.f6747.m6649(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public int m6673() throws IOException {
        if (this.f6745 == null) {
            throw new IOException("Parser is not opened.");
        }
        try {
            m6659();
            return this.f6751;
        } catch (IOException e) {
            m6662();
            throw e;
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m6674(InputStream inputStream, C2516 c2516) throws IOException {
        m6662();
        this.f6745 = new C4414(inputStream);
        this.f6747 = c2516;
        this.f6749.m6679();
        this.f6746 = true;
    }
}
