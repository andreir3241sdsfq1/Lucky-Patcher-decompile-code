package p093;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import org.jf.dexlib2.Opcode;
import p092.C3879;
import p094.C3882;
import p094.C3895;
import p094.C3896;
import p095.C3897;
import p095.C3898;
import p095.C3899;
import p095.C3900;
import p095.C3901;
import p095.C3904;
import p095.C3905;
import p095.C3907;
import p095.C3909;
import p095.C3910;
import p095.C3911;
import p095.C3912;
import p096.C3913;
import p096.C3915;
import p096.C3916;

/* JADX INFO: renamed from: ʾـ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3880 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private ByteOrder f10643 = ByteOrder.LITTLE_ENDIAN;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C3895 f10644;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private ByteBuffer f10645;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C3905 f10646;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private Set<Locale> f10647;

    public C3880(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        this.f10645 = byteBufferDuplicate;
        byteBufferDuplicate.order(this.f10643);
        this.f10647 = new HashSet();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private C3882 m8458() {
        long jPosition = this.f10645.position();
        int iM8587 = C3913.m8587(this.f10645);
        int iM85872 = C3913.m8587(this.f10645);
        int iM8586 = (int) C3913.m8586(this.f10645);
        if (iM8587 != 0) {
            if (iM8587 == 1) {
                C3896 c3896 = new C3896(iM85872, iM8586);
                c3896.m8489(C3913.m8586(this.f10645));
                c3896.m8491(C3913.m8586(this.f10645));
                c3896.m8488(C3913.m8586(this.f10645));
                c3896.m8490(C3913.m8586(this.f10645));
                c3896.m8492(C3913.m8586(this.f10645));
                C3913.m8582(this.f10645, jPosition + ((long) iM85872));
                return c3896;
            }
            if (iM8587 == 2) {
                C3907 c3907 = new C3907(iM85872, iM8586);
                c3907.m8545(C3913.m8586(this.f10645));
                C3913.m8582(this.f10645, jPosition + ((long) iM85872));
                return c3907;
            }
            switch (iM8587) {
                case Opcode.JUMBO_OPCODE /* 512 */:
                    C3900 c3900 = new C3900(iM85872, iM8586);
                    c3900.m8499(C3913.m8586(this.f10645));
                    c3900.m8503(C3916.m8600(this.f10645, Opcode.VOLATILE_FIELD_ACCESSOR));
                    c3900.m8504(C3913.m8586(this.f10645));
                    c3900.m8502(C3913.m8586(this.f10645));
                    c3900.m8500(C3913.m8586(this.f10645));
                    c3900.m8501(C3913.m8586(this.f10645));
                    C3913.m8582(this.f10645, jPosition + ((long) iM85872));
                    return c3900;
                case 513:
                    C3910 c3910 = new C3910(iM85872, iM8586);
                    c3910.m8567(C3913.m8585(this.f10645));
                    c3910.m8568(C3913.m8585(this.f10645));
                    c3910.m8569(C3913.m8587(this.f10645));
                    c3910.m8566(C3913.m8586(this.f10645));
                    c3910.m8565(C3913.m8586(this.f10645));
                    c3910.m8564(m8460());
                    C3913.m8582(this.f10645, jPosition + ((long) iM85872));
                    return c3910;
                case 514:
                    C3912 c3912 = new C3912(iM85872, iM8586);
                    c3912.m8578(C3913.m8585(this.f10645));
                    c3912.m8579(C3913.m8585(this.f10645));
                    c3912.m8580(C3913.m8587(this.f10645));
                    c3912.m8577(C3913.m8586(this.f10645));
                    C3913.m8582(this.f10645, jPosition + ((long) iM85872));
                    return c3912;
                case 515:
                    C3898 c3898 = new C3898(iM85872, iM8586);
                    c3898.m8494(C3913.m8586(this.f10645));
                    C3913.m8582(this.f10645, jPosition + ((long) iM85872));
                    return c3898;
                case 516:
                    break;
                default:
                    throw new C3879("Unexpected chunk Type: 0x" + Integer.toHexString(iM8587));
            }
        }
        C3913.m8582(this.f10645, jPosition + ((long) iM85872));
        return new C3899(iM85872, iM8586);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C3915<C3904, C3900> m8459(C3900 c3900) {
        C3915<C3904, C3900> c3915 = new C3915<>();
        C3904 c3904 = new C3904(c3900);
        c3915.m8593(c3904);
        long jPosition = this.f10645.position();
        if (c3900.m8498() > 0) {
            C3913.m8582(this.f10645, (((long) c3900.m8498()) + jPosition) - ((long) c3900.m8467()));
            c3904.m8536(C3916.m8599(this.f10645, (C3896) m8458()));
        }
        if (c3900.m8496() > 0) {
            C3913.m8582(this.f10645, (jPosition + ((long) c3900.m8496())) - ((long) c3900.m8467()));
            c3904.m8535(C3916.m8599(this.f10645, (C3896) m8458()));
        }
        while (true) {
            if (this.f10645.hasRemaining()) {
                C3882 c3882M8458 = m8458();
                long jPosition2 = this.f10645.position();
                int iM8466 = c3882M8458.m8466();
                if (iM8466 != 0) {
                    int i = 0;
                    switch (iM8466) {
                        case Opcode.JUMBO_OPCODE /* 512 */:
                            c3915.m8594((C3900) c3882M8458);
                            break;
                        case 513:
                            C3910 c3910 = (C3910) c3882M8458;
                            long[] jArr = new long[c3910.m8562()];
                            while (i < c3910.m8562()) {
                                jArr[i] = C3913.m8586(this.f10645);
                                i++;
                            }
                            C3909 c3909 = new C3909(c3910);
                            c3909.m8557(c3904.m8533().m8482(c3910.m8563() - 1));
                            C3913.m8582(this.f10645, (((long) c3910.m8561()) + jPosition2) - ((long) c3910.m8467()));
                            ByteBuffer byteBufferSlice = this.f10645.slice();
                            byteBufferSlice.order(this.f10643);
                            c3909.m8555(byteBufferSlice);
                            c3909.m8556(c3904.m8531());
                            c3909.m8558(jArr);
                            c3909.m8559(this.f10644);
                            c3904.m8528(c3909);
                            this.f10647.add(c3909.m8553());
                            C3913.m8582(this.f10645, jPosition2 + ((long) c3910.m8465()));
                            continue;
                        case 514:
                            C3912 c3912 = (C3912) c3882M8458;
                            long[] jArr2 = new long[c3912.m8575()];
                            while (i < c3912.m8575()) {
                                jArr2[i] = C3913.m8586(this.f10645);
                                i++;
                            }
                            C3911 c3911 = new C3911(c3912);
                            c3911.m8573(jArr2);
                            c3911.m8574(c3904.m8533().m8482(c3912.m8576() - 1));
                            c3904.m8529(c3911);
                            C3913.m8582(this.f10645, jPosition2 + ((long) c3912.m8465()));
                            continue;
                        case 515:
                            C3898 c3898 = (C3898) c3882M8458;
                            for (long j = 0; j < c3898.m8493(); j++) {
                                new C3897(this.f10645.getInt(), C3913.m8588(this.f10645, Opcode.VOLATILE_FIELD_ACCESSOR));
                            }
                            C3913.m8582(this.f10645, jPosition2 + ((long) c3882M8458.m8465()));
                            continue;
                        default:
                            throw new C3879("unexpected chunk type: 0x" + c3882M8458.m8466());
                    }
                } else {
                    ByteBuffer byteBuffer = this.f10645;
                    C3913.m8581(byteBuffer, byteBuffer.position() + this.f10645.remaining());
                }
            }
        }
        return c3915;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private C3901 m8460() {
        long jPosition = this.f10645.position();
        C3901 c3901 = new C3901();
        long jM8586 = C3913.m8586(this.f10645);
        c3901.m8511(this.f10645.getShort());
        c3901.m8512(this.f10645.getShort());
        c3901.m8510(new String(C3913.m8583(this.f10645, 2)).replace("\u0000", ""));
        c3901.m8508(new String(C3913.m8583(this.f10645, 2)).replace("\u0000", ""));
        c3901.m8513(C3913.m8585(this.f10645));
        c3901.m8514(C3913.m8585(this.f10645));
        c3901.m8509(C3913.m8587(this.f10645));
        C3913.m8589(this.f10645, (int) (jM8586 - (((long) this.f10645.position()) - jPosition)));
        return c3901;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public C3905 m8461() {
        return this.f10646;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m8462() {
        C3907 c3907 = (C3907) m8458();
        this.f10644 = C3916.m8599(this.f10645, (C3896) m8458());
        C3905 c3905 = new C3905();
        this.f10646 = c3905;
        c3905.m8540(this.f10644);
        if (c3907.m8544() != 0) {
            C3900 c3900M8592 = (C3900) m8458();
            for (int i = 0; i < c3907.m8544(); i++) {
                C3915<C3904, C3900> c3915M8459 = m8459(c3900M8592);
                this.f10646.m8537(c3915M8459.m8591());
                c3900M8592 = c3915M8459.m8592();
            }
        }
    }
}
