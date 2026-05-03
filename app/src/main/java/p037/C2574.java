package p037;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.concurrent.Callable;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.jf.dexlib2.dexbacked.raw.ItemType;

/* JADX INFO: renamed from: ʼˎ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2574 {

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static SSLSocketFactory f7038;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private static HostnameVerifier f7039;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final URL f7042;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final String f7043;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private String f7049;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f7050;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static final String[] f7037 = new String[0];

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static InterfaceC2579 f7040 = InterfaceC2579.f7057;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private HttpURLConnection f7041 = null;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f7044 = true;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean f7045 = false;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f7046 = ItemType.CLASS_DATA_ITEM;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private long f7047 = -1;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private long f7048 = 0;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private InterfaceC2583 f7051 = InterfaceC2583.f7058;

    /* JADX INFO: renamed from: ʼˎ.ʽ$ʼ, reason: contains not printable characters */
    class C2576 implements HostnameVerifier {
        C2576() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ʽ$ʽ, reason: contains not printable characters */
    class C2577 extends AbstractC2578<C2574> {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ InputStream f7052;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ OutputStream f7053;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2577(Closeable closeable, boolean z, InputStream inputStream, OutputStream outputStream) {
            super(closeable, z);
            this.f7052 = inputStream;
            this.f7053 = outputStream;
        }

        @Override // p037.C2574.AbstractCallableC2582
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2574 mo6945() throws IOException {
            byte[] bArr = new byte[C2574.this.f7046];
            while (true) {
                int i = this.f7052.read(bArr);
                if (i == -1) {
                    return C2574.this;
                }
                this.f7053.write(bArr, 0, i);
                C2574.m6912(C2574.this, i);
                C2574.this.f7051.mo6951(C2574.this.f7048, C2574.this.f7047);
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ʽ$ʾ, reason: contains not printable characters */
    protected static abstract class AbstractC2578<V> extends AbstractCallableC2582<V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final Closeable f7055;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final boolean f7056;

        protected AbstractC2578(Closeable closeable, boolean z) {
            this.f7055 = closeable;
            this.f7056 = z;
        }

        @Override // p037.C2574.AbstractCallableC2582
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        protected void mo6947() throws IOException {
            Closeable closeable = this.f7055;
            if (closeable instanceof Flushable) {
                ((Flushable) closeable).flush();
            }
            if (!this.f7056) {
                this.f7055.close();
            } else {
                try {
                    this.f7055.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ʽ$ʿ, reason: contains not printable characters */
    public interface InterfaceC2579 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static final InterfaceC2579 f7057 = new C2580();

        /* JADX INFO: renamed from: ʼˎ.ʽ$ʿ$ʻ, reason: contains not printable characters */
        class C2580 implements InterfaceC2579 {
            C2580() {
            }

            @Override // p037.C2574.InterfaceC2579
            /* JADX INFO: renamed from: ʻ */
            public HttpURLConnection mo6948(URL url) throws IOException {
                return (HttpURLConnection) url.openConnection();
            }

            @Override // p037.C2574.InterfaceC2579
            /* JADX INFO: renamed from: ʼ */
            public HttpURLConnection mo6949(URL url, Proxy proxy) throws IOException {
                return (HttpURLConnection) url.openConnection(proxy);
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        HttpURLConnection mo6948(URL url) throws IOException;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        HttpURLConnection mo6949(URL url, Proxy proxy) throws IOException;
    }

    /* JADX INFO: renamed from: ʼˎ.ʽ$ˆ, reason: contains not printable characters */
    public static class C2581 extends RuntimeException {
        public C2581(IOException iOException) {
            super(iOException);
        }

        @Override // java.lang.Throwable
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IOException getCause() {
            return (IOException) super.getCause();
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ʽ$ˈ, reason: contains not printable characters */
    protected static abstract class AbstractCallableC2582<V> implements Callable<V> {
        protected AbstractCallableC2582() {
        }

        @Override // java.util.concurrent.Callable
        public V call() throws Throwable {
            boolean z;
            try {
                try {
                    V vMo6945 = mo6945();
                    try {
                        mo6947();
                        return vMo6945;
                    } catch (IOException e) {
                        throw new C2581(e);
                    }
                } catch (IOException e2) {
                    throw new C2581(e2);
                } catch (C2581 e3) {
                    throw e3;
                } catch (Throwable th) {
                    th = th;
                    z = false;
                    try {
                        mo6947();
                    } catch (IOException e4) {
                        if (!z) {
                            throw new C2581(e4);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                z = true;
                mo6947();
                throw th;
            }
        }

        /* JADX INFO: renamed from: ʻ */
        protected abstract void mo6947() throws IOException;

        /* JADX INFO: renamed from: ʼ */
        protected abstract V mo6945() throws C2581, IOException;
    }

    public C2574(CharSequence charSequence, String str) throws C2581 {
        try {
            this.f7042 = new URL(charSequence.toString());
            this.f7043 = str;
        } catch (MalformedURLException e) {
            throw new C2581(e);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static /* synthetic */ long m6912(C2574 c2574, long j) {
        long j2 = c2574.f7048 + j;
        c2574.f7048 = j2;
        return j2;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private HttpURLConnection m6915() {
        try {
            HttpURLConnection httpURLConnectionMo6949 = this.f7049 != null ? f7040.mo6949(this.f7042, m6916()) : f7040.mo6948(this.f7042);
            httpURLConnectionMo6949.setRequestMethod(this.f7043);
            return httpURLConnectionMo6949;
        } catch (IOException e) {
            throw new C2581(e);
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private Proxy m6916() {
        return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f7049, this.f7050));
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public static C2574 m6917(CharSequence charSequence) throws C2581 {
        return new C2574(charSequence, "GET");
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private static SSLSocketFactory m6918() throws C2581 {
        if (f7038 == null) {
            TrustManager[] trustManagerArr = {new C2575()};
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                f7038 = sSLContext.getSocketFactory();
            } catch (GeneralSecurityException e) {
                IOException iOException = new IOException("Security exception configuring SSL context");
                iOException.initCause(e);
                throw new C2581(iOException);
            }
        }
        return f7038;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private static HostnameVerifier m6919() {
        if (f7039 == null) {
            f7039 = new C2576();
        }
        return f7039;
    }

    public String toString() {
        return m6944() + ' ' + m6934();
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public C2574 m6920(OutputStream outputStream) throws C2581 {
        try {
            return m6933(m6925(), outputStream);
        } catch (IOException e) {
            throw new C2581(e);
        }
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public C2574 m6921() throws C2581 {
        HttpURLConnection httpURLConnectionM6939 = m6939();
        if (httpURLConnectionM6939 instanceof HttpsURLConnection) {
            ((HttpsURLConnection) httpURLConnectionM6939).setSSLSocketFactory(m6918());
        }
        return this;
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public InputStream m6922() throws C2581 {
        InputStream inputStream;
        if (m6929() < 400) {
            try {
                inputStream = m6939().getInputStream();
            } catch (IOException e) {
                throw new C2581(e);
            }
        } else {
            inputStream = m6939().getErrorStream();
            if (inputStream == null) {
                try {
                    inputStream = m6939().getInputStream();
                } catch (IOException e2) {
                    if (m6932() > 0) {
                        throw new C2581(e2);
                    }
                    inputStream = new ByteArrayInputStream(new byte[0]);
                }
            }
        }
        if (!this.f7045 || !"gzip".equals(m6931())) {
            return inputStream;
        }
        try {
            return new GZIPInputStream(inputStream);
        } catch (IOException e3) {
            throw new C2581(e3);
        }
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public C2574 m6923(boolean z) {
        this.f7045 = z;
        return this;
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public C2574 m6924() {
        HttpURLConnection httpURLConnectionM6939 = m6939();
        if (httpURLConnectionM6939 instanceof HttpsURLConnection) {
            ((HttpsURLConnection) httpURLConnectionM6939).setHostnameVerifier(m6919());
        }
        return this;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public BufferedInputStream m6925() throws C2581 {
        return new BufferedInputStream(m6922(), this.f7046);
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public C2574 m6926(boolean z) {
        m6939().setUseCaches(z);
        return this;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected C2574 m6927() throws IOException {
        m6938(null);
        return this;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected C2574 m6928() throws C2581 {
        try {
            return m6927();
        } catch (IOException e) {
            throw new C2581(e);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public int m6929() throws C2581 {
        try {
            m6927();
            return m6939().getResponseCode();
        } catch (IOException e) {
            throw new C2581(e);
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public C2574 m6930(int i) {
        m6939().setConnectTimeout(i);
        return this;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public String m6931() {
        return m6940("Content-Encoding");
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public int m6932() {
        return m6942("Content-Length");
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    protected C2574 m6933(InputStream inputStream, OutputStream outputStream) throws IOException {
        return new C2577(inputStream, this.f7044, inputStream, outputStream).call();
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public URL m6934() {
        return m6939().getURL();
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public C2574 m6935() {
        m6939().disconnect();
        return this;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public C2574 m6936(boolean z) {
        m6939().setInstanceFollowRedirects(z);
        return this;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public boolean m6937() throws C2581 {
        return 200 == m6929();
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public C2574 m6938(InterfaceC2583 interfaceC2583) {
        if (interfaceC2583 == null) {
            this.f7051 = InterfaceC2583.f7058;
        } else {
            this.f7051 = interfaceC2583;
        }
        return this;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public HttpURLConnection m6939() {
        if (this.f7041 == null) {
            this.f7041 = m6915();
        }
        return this.f7041;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public String m6940(String str) throws C2581 {
        m6928();
        return m6939().getHeaderField(str);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public C2574 m6941(String str, String str2) {
        m6939().setRequestProperty(str, str2);
        return this;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public int m6942(String str) throws C2581 {
        return m6943(str, -1);
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public int m6943(String str, int i) throws C2581 {
        m6928();
        return m6939().getHeaderFieldInt(str, i);
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public String m6944() {
        return m6939().getRequestMethod();
    }

    /* JADX INFO: renamed from: ʼˎ.ʽ$ˉ, reason: contains not printable characters */
    public interface InterfaceC2583 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static final InterfaceC2583 f7058 = new C2584();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void mo6951(long j, long j2);

        /* JADX INFO: renamed from: ʼˎ.ʽ$ˉ$ʻ, reason: contains not printable characters */
        class C2584 implements InterfaceC2583 {
            C2584() {
            }

            @Override // p037.C2574.InterfaceC2583
            /* JADX INFO: renamed from: ʻ */
            public void mo6951(long j, long j2) {
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ʽ$ʻ, reason: contains not printable characters */
    class C2575 implements X509TrustManager {
        C2575() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }
    }
}
