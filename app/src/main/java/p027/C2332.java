package p027;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: renamed from: ʼʻ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2332 extends RuntimeException {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private StringBuffer f6617;

    public C2332(String str, Object... objArr) {
        this(null, str, objArr);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static String m6249(String str, Object... objArr) {
        if (str == null) {
            return null;
        }
        return String.format(str, objArr);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C2332 m6250(Throwable th, String str, Object... objArr) {
        C2332 c2332 = th instanceof C2332 ? (C2332) th : new C2332(th);
        c2332.m6251(String.format(str, objArr));
        return c2332;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        printStream.println(this.f6617);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m6251(String str) {
        if (str == null) {
            throw new NullPointerException("str == null");
        }
        this.f6617.append(str);
        if (str.endsWith("\n")) {
            return;
        }
        this.f6617.append('\n');
    }

    public C2332(Throwable th) {
        this(th, null, new Object[0]);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2332(Throwable th, String str, Object... objArr) {
        String message;
        if (str != null) {
            message = m6249(str, objArr);
        } else {
            message = th != null ? th.getMessage() : null;
        }
        super(message, th);
        if (th instanceof C2332) {
            String string = ((C2332) th).f6617.toString();
            StringBuffer stringBuffer = new StringBuffer(string.length() + 200);
            this.f6617 = stringBuffer;
            stringBuffer.append(string);
            return;
        }
        this.f6617 = new StringBuffer(200);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        printWriter.println(this.f6617);
    }
}
