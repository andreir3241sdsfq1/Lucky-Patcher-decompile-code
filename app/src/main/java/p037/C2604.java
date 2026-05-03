package p037;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.ContentUris;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.provider.Settings;
import android.system.Os;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.method.ScrollingMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.util.Linkify;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.C0510;
import androidx.core.content.FileProvider;
import com.android.apksig.ApkSigner;
import com.android.apksig.ApkVerifier;
import com.android.apksig.apk.ApkFormatException;
import com.android.apksig.apk.ApkUtils;
import com.android.apksig.apk.MinSdkVersionException;
import com.android.apksig.internal.apk.AndroidBinXmlParser;
import com.android.apksig.internal.apk.v1.V1SchemeVerifier;
import com.android.apksig.internal.asn1.Asn1BerParser;
import com.android.apksig.internal.asn1.Asn1DecodingException;
import com.android.apksig.internal.pkcs7.ContentInfo;
import com.android.apksig.internal.pkcs7.Pkcs7Constants;
import com.android.apksig.internal.pkcs7.SignedData;
import com.android.apksig.internal.pkcs7.SignerInfo;
import com.android.apksig.internal.util.Pair;
import com.android.apksig.internal.x509.Certificate;
import com.android.apksig.internal.zip.CentralDirectoryRecord;
import com.android.apksig.internal.zip.LocalFileRecord;
import com.android.apksig.internal.zip.ZipUtils;
import com.android.apksig.util.DataSource;
import com.android.apksig.util.DataSources;
import com.android.apksig.zip.ZipFormatException;
import com.android.apksigner.ApkSignerTool;
import com.android.apksigner.PasswordRetriever;
import com.android.apksigner.SignerParams;
import com.services.InterfaceC1536;
import com.services.MyService;
import com.v7878.MMapEntry;
import com.v7878.MapParser;
import com.v7878.oat.Oat;
import com.v7878.oat.Reflection;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.io.LineNumberReader;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.lang.Thread;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.DigestException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javaroot.utils.C1666;
import javaroot.utils.C1674;
import javaroot.utils.C1686;
import javaroot.utils.C1695;
import javaroot.utils.C1709;
import javaroot.utils.C1729;
import javaroot.utils.C1736;
import javaroot.utils.C1738;
import javaroot.utils.C1758;
import javaroot.utils.C1763;
import javaroot.utils.C1777;
import javaroot.utils.C1779;
import javaroot.utils.C1783;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.crypto.PBKDF2.BinTools;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.io.ZipInputStream;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.analysis.RegisterType;
import org.jf.dexlib2.dexbacked.DexBackedClassDef;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBackedMethod;
import org.jf.dexlib2.dexbacked.DexBackedMethodImplementation;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.tukaani.xz.XZInputStream;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;
import p027.C2333;
import p029.C2515;
import p030.C2517;
import p030.C2518;
import p031.C2521;
import p031.C2522;
import p031.C2528;
import p034.C2551;
import p036.InterfaceC2566;
import p040.C2704;
import p040.C2705;
import p040.C2707;
import p040.C2710;
import p040.C2712;
import p040.C2714;
import p040.C2715;
import p040.C2719;
import p040.C2720;
import p040.C2726;
import p040.C2727;
import p040.C2728;
import p042.C2735;
import p042.C2736;
import p085.C3005;
import p085.C3006;
import p085.C3027;
import p085.C3032;
import p085.C3033;
import p085.C3067;
import p085.C3069;
import p085.C3591;
import p085.C3609;
import p085.C3610;
import p086.C3651;
import p086.C3851;
import p086.C3857;
import p091.C3875;
import p091.C3877;
import p093.C3880;
import p095.C3905;
import p138.EnumC4440;
import ru.aaaaabai.installer.App;
import ru.aaaaabai.installer.MainActivity;
import ru.aaaaabai.installer.PkgName;
import ru.aaaaabai.installer.R;
import sun.security.util.DerValue;

/* JADX INFO: renamed from: ʼˎ.ᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2604 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static boolean f7071 = false;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static Dialog f7072 = null;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean f7073 = false;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final ThreadLocal<char[]> f7074 = new C2664();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static byte[] f7075 = new byte[0];

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static String f7076 = "";

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected static final char[] f7077 = BinTools.hex.toCharArray();

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static ServiceConnection f7078 = null;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static InterfaceC1536 f7079 = null;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static Random f7080 = new Random();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static String f7081 = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAt8wG5ftmKv4q9OTMLDKwaejxXpSdGSwGuWue5fhMfeDNYJTloVpf89Hqg5Kjiq60HBdnPSXx6Evk4bTtdVZatAjYwJSfhEQQUKhRZT1yIlXonWkE5p+OrIPynU+Sa2guE77EJNFqzMopPIUyvVXVLsVJBrOU/7ywXep0vFCymM/9OtFDD9PXn+g7uFAIjoU48NN03BgAoqxOd1DMnZu184EjH2/gekA/eTWMF8H3XOmCCpPdXwHEpFwUwmjC+alNg/m5xy2ndlCoCej663UR0V8uW/tapDH+84wW5Y6wss9Ozp03Skj45oqL18mKVgTXeXg8tigquBlMMJbFQAoawwIDAQAB";

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    static String f7082 = "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQC3zAbl+2Yq/ir05MwsMrBp6PFelJ0ZLAa5a57l+Ex94M1glOWhWl/z0eqDkqOKrrQcF2c9JfHoS+ThtO11Vlq0CNjAlJ+ERBBQqFFlPXIiVeidaQTmn46sg/KdT5JraC4TvsQk0WrMyik8hTK9VdUuxUkGs5T/vLBd6nS8ULKYz/060UMP09ef6Du4UAiOhTjw03TcGACirE53UMydm7XzgSMfb+B6QD95NYwXwfdc6YIKk91fAcSkXBTCaML5qU2D+bnHLad2UKgJ6PrrdRHRXy5b+1qkMf7zjBbljrCyz07OnTdKSPjmiovXyYpWBNd5eDy2KCq4GUwwlsVAChrDAgMBAAECggEABBM9pV6sJrOEt5T4MfE5aZQcRe98438U8rj6VDkxhJ7NNMQYZMWmY7diV2KqaUF/HNSzpUvNuJGNfT9KFgLYguhMZgRZ86Hl+rVMUuU8yeBJY7QXrBbU2kcYfmGD02aO2Sn0j2I+BiaSbyC5SXZ/MKXsQsP1qFMIJ4FJ2DpUu2jL2anV3WbRW+xAIkKYHKWYbNx7jKOTEvfxbw++/p1bzYH5r94mg0cj6Pe5p2XBfsb+Jf3M3h0iggtIBT0P2aImyoOVbLBN3j3IxiSPO6BBAC7RgkUKbGQzdn7SHKNjH3d+77gtO3ZnNYqJ31GWs/bH9Rg5ccm30aZjms3sy2CfgQKBgQDyhA+/Br+J0ktuadIe60B4aXSGXpfzzA34tzdO+Er966iGYJ/i51HgKV0taQYXryLZAceukK8mNygIXVgzCfQnf52Wtbde2hy+5IKod8au+4mjeFxA7OAWYDMqW0xy2Glqo8eB0xWTpYk7JQglA61hVEv3H2gs3/aLy9vEYJ0D5wKBgQDCBCstK77uwwO+MZEZLctrBNcr7BnavZ1NmPDVD8qnxBLL0/t0e0GrqED5Gncq/QBY2E9lFVZaaDYef1Ucd21SbJ9JdWrxOg3GHatVPO7Jxfpm0lLOYXXPXy5oFjsbx97eijC0T92XbQeRlpkgsRZSe8FqAdIH4rOitrggjBXWxQKBgQCUA5QUtAqtFGOjdQSgiFal5z8OT6eQTcdtOG2STip/BZiqw0hyVVp8ZOKQt5vXUrYDGnoEChxMR7ewO0B8jiOtA89rz2amhpqqy48PQWNLIwyjb+9mVOyD25z+yhBDu9/DDUjT7MAriAnUxkpNRQxJ7ggbQNj1IpA4TGjKV2kdmwKBgQCx34iGHTkrRPdFg8P3RZjdQM7Uod0CQhzZa4JAk/3D2WsyG+LJY8dNTTBkMPNYIiQTUB1aGznUIP6c7zhkpMlBa/yNKG0nQ4YlQEY4G2kA69UqN2FbfNa5jBXLr7X5PkEB3cfRR/dsQLVTsLIq2rAQZw1n1stsF1eBsesVS9kp0QKBgGV9FkWaG7Sl1znszyUQcMPv1rO3/e3q2MaOjlo64XLlLX86DdGzZTsbpuZOpEZnBKzmV1YiSo2W6OgIoaO5on7RWsJ1tSe2+GxCDsre8wEVWWVey+ChIU3FqVlzTHk2dCEQ6w+8SJee9w35KCEqN/WxFvg8Xf27ZwN2LongQfUc";

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    float f7083 = 0.0f;

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʻ, reason: contains not printable characters */
    class C2605 extends TimerTask {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Runnable f7084;

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ʻ$ʻ, reason: contains not printable characters */
        class RunnableC2606 implements Runnable {
            RunnableC2606() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8102("step1");
                if (!C2604.f7071) {
                    C3069.m8102("step2");
                    C2604.f7071 = true;
                    C2604.m7268(C2604.f7072);
                }
                C3069.m8111(11);
            }
        }

        C2605(Runnable runnable) {
            this.f7084 = runnable;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C3069.m8102("Cancel timer 2");
            if (C3069.f9230 != null) {
                C3069.m8102("run to main show ads dialog");
                C3069.m8114(new RunnableC2606());
            }
            Runnable runnable = this.f7084;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʻʻ, reason: contains not printable characters */
    class C2607 implements Thread.UncaughtExceptionHandler {
        C2607() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            System.out.println("Root-java error:" + stringWriter.toString());
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʻʼ, reason: contains not printable characters */
    public class C2608 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public String f7086;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int f7087;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int f7088;

        public C2608(String str, int i, int i2) {
            this.f7086 = str;
            this.f7087 = i;
            this.f7088 = i2;
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʻʽ, reason: contains not printable characters */
    public class C2609 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public String f7090 = null;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public ArrayList<C2608> f7091 = new ArrayList<>();

        public C2609() {
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʻʾ, reason: contains not printable characters */
    class C2610 extends TimerTask {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        C2611 f7093;

        public C2610(C2611 c2611) {
            this.f7093 = c2611;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (System.currentTimeMillis() - this.f7093.f7100 < 300000) {
                C3069.m8102("LuckyPatcher: timeout cancel. Too long process...");
                return;
            }
            String str = "";
            if (C3069.f9287.equals("")) {
                C3069.m8102("LuckyPatcher: timeout for wait root. exit...");
                try {
                    this.f7093.interrupt();
                    this.f7093.f7099.close();
                    try {
                        if (C3069.f9230 != null) {
                            C3069.m8111(23);
                        }
                        C3069.m8111(1);
                        C3069.m8111(11);
                        try {
                            for (String str2 : this.f7093.f7096) {
                                str = "\n" + str2;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        String str3 = C3069.f9219;
                        C3069.m8122("Root error", "Your root hung at commands:" + str + "\nTry restart operation or updating your superSu and binary su.");
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    try {
                        for (String str4 : this.f7093.f7096) {
                            C3069.m8102("Lucky Patcher: freezes root commands:" + str4);
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    C2604.m7017();
                    C3069.f9294.release();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʻʿ, reason: contains not printable characters */
    private class C2611 extends Thread {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private String f7095;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private String[] f7096;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private InputStream f7097;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private Integer f7098;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public DataInputStream f7099;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public long f7100;

        /* synthetic */ C2611(C2604 c2604, RunnableC2632 runnableC2632) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:138:0x03c3, code lost:
        
            r18 = r2;
            r14 = r19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:149:0x03fe, code lost:
        
            r17 = r0;
            r4 = "";
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 1100
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p037.C2604.C2611.run():void");
        }

        private C2611() {
            this.f7095 = "";
            this.f7096 = null;
            this.f7097 = null;
            this.f7098 = null;
            this.f7099 = null;
            this.f7100 = 0L;
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʼ, reason: contains not printable characters */
    class RunnableC2612 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Timer f7102;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ TimerTask f7103;

        RunnableC2612(Timer timer, TimerTask timerTask) {
            this.f7102 = timer;
            this.f7103 = timerTask;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8102("Cancel timer");
            this.f7102.cancel();
            this.f7103.run();
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʼʼ, reason: contains not printable characters */
    class C2613 implements Thread.UncaughtExceptionHandler {
        C2613() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            System.out.println("Root-java error:" + stringWriter.toString());
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʽ, reason: contains not printable characters */
    class RunnableC2614 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7104;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7105;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ String f7106;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ String f7107;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7108;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7109;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnCancelListener f7110;

        RunnableC2614(String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
            this.f7104 = str;
            this.f7105 = str2;
            this.f7106 = str3;
            this.f7107 = str4;
            this.f7108 = onClickListener;
            this.f7109 = onClickListener2;
            this.f7110 = onCancelListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3006 c3006 = new C3006(C3069.f9244);
                String str = this.f7104;
                if (str == null || str.equals("")) {
                    Dialog dialogM8006 = c3006.m8021(this.f7105).m8038(this.f7106).m8036(R.drawable.ic_vopros).m8009(this.f7107, this.f7108).m8032(this.f7110).m8006();
                    C2604.m7268(dialogM8006);
                    dialogM8006.findViewById(android.R.id.message);
                } else {
                    Dialog dialogM80062 = c3006.m8021(this.f7105).m8038(this.f7106).m8036(R.drawable.ic_vopros).m8009(this.f7107, this.f7108).m8040(this.f7104, this.f7109).m8032(this.f7110).m8006();
                    C2604.m7268(dialogM80062);
                    dialogM80062.findViewById(android.R.id.message);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʽʽ, reason: contains not printable characters */
    class RunnableC2615 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7111;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7112;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7113;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7114;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnCancelListener f7115;

        RunnableC2615(String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
            this.f7111 = str;
            this.f7112 = str2;
            this.f7113 = onClickListener;
            this.f7114 = onClickListener2;
            this.f7115 = onCancelListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MainActivity mainActivity = C3069.f9244;
                if (mainActivity == null || mainActivity.isFinishing()) {
                    return;
                }
                Dialog dialogM8006 = new C3006(C3069.f9230.mo1909()).m8021(this.f7111).m8038(this.f7112).m8036(R.drawable.ic_vopros).m8009(C2604.m7144(R.string.Yes), this.f7113).m8040(C2604.m7144(R.string.no), this.f7114).m8034(true).m8032(this.f7115).m8006();
                C2604.m7270(dialogM8006);
                dialogM8006.findViewById(android.R.id.message);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʾ, reason: contains not printable characters */
    class RunnableC2616 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Activity f7116;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7117;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ String f7118;

        RunnableC2616(Activity activity, String str, String str2) {
            this.f7116 = activity;
            this.f7117 = str;
            this.f7118 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3006 c3006 = new C3006(this.f7116);
            c3006.m8021(this.f7117);
            c3006.m8038(this.f7118);
            c3006.m8011(R.string.ok, null);
            try {
                C2604.m7268(c3006.m8006());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʾʾ, reason: contains not printable characters */
    class RunnableC2617 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f7119 = 0;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean f7120 = false;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f7121 = false;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean f7122 = false;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        boolean f7123 = false;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f7124;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ Runnable f7125;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final /* synthetic */ Runnable f7126;

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ʾʾ$ʻ, reason: contains not printable characters */
        class RunnableC2618 implements Runnable {
            RunnableC2618() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8120(23);
            }
        }

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ʾʾ$ʼ, reason: contains not printable characters */
        class RunnableC2619 implements Runnable {
            RunnableC2619() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(23);
            }
        }

        RunnableC2617(ArrayList arrayList, Runnable runnable, Runnable runnable2) {
            this.f7124 = arrayList;
            this.f7125 = runnable;
            this.f7126 = runnable2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable;
            Runnable runnable2;
            C3069.m8114(new RunnableC2618());
            for (C2719 c2719 : this.f7124) {
                C2574 c2574M7121 = null;
                try {
                    c2574M7121 = C2604.m7121(false, c2719.f7504);
                    if (c2574M7121 != null) {
                        this.f7121 = false;
                        int iM6932 = c2574M7121.m6932();
                        this.f7119 = iM6932;
                        if (iM6932 == 0) {
                            this.f7121 = true;
                        }
                        C3069.m8102(String.format("%s bytes found, %s Mb", Integer.valueOf(iM6932), Float.valueOf(this.f7119 / 1048576.0f)));
                    } else {
                        this.f7119 = 0;
                        this.f7121 = true;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (c2574M7121 != null) {
                        c2574M7121.m6935();
                    }
                }
                if (c2574M7121 != null) {
                    c2574M7121.m6935();
                }
                C3857 c3857 = C3069.f9262;
                if (c3857 != null && c3857.m8401()) {
                    C3069.f9262.m8405(this.f7119 / 1024);
                }
                this.f7122 = false;
                if (new File(C3069.f9236 + "/Download/" + c2719.f7504).exists()) {
                    if (this.f7121) {
                        this.f7122 = true;
                    } else {
                        C3069.m8102(Long.valueOf(new File(C3069.f9236 + "/Download/" + c2719.f7504).length()));
                        C3069.m8102(Integer.valueOf(this.f7119));
                        long length = new File(C3069.f9236 + "/Download/" + c2719.f7504).length();
                        int i = this.f7119;
                        if (length == i || i == 0) {
                            this.f7122 = true;
                        }
                    }
                }
                if (this.f7121 || this.f7122) {
                    if (new File(C3069.f9236 + "/Download/" + c2719.f7504).exists() && !this.f7122) {
                        new File(C3069.f9236 + "/Download/" + c2719.f7504).delete();
                    }
                } else {
                    try {
                        new C2586(c2719.f7504).m6954();
                    } catch (Throwable th) {
                        th.printStackTrace();
                        if (c2574M7121 != null) {
                            c2574M7121.m6935();
                        }
                    }
                    if (new File(C3069.f9236 + "/Download/" + c2719.f7504).exists()) {
                        if (new File(C3069.f9236 + "/Download/" + c2719.f7504).length() == this.f7119) {
                            this.f7122 = true;
                            this.f7123 = true;
                        } else {
                            this.f7120 = true;
                            this.f7122 = false;
                        }
                    }
                }
            }
            C3069.m8114(new RunnableC2619());
            if (this.f7120) {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.corrupt_download));
                for (C2719 c27192 : this.f7124) {
                    if (new File(C3069.f9236 + "/Download/" + c27192.f7504).exists()) {
                        new File(C3069.f9236 + "/Download/" + c27192.f7504).delete();
                    }
                }
            }
            if (this.f7121 && !this.f7122) {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.internet_not_found));
            }
            boolean z = this.f7122;
            if (!z || this.f7120) {
                return;
            }
            if (z) {
                try {
                    if (!this.f7123 && (runnable = this.f7125) != null) {
                        runnable.run();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.corrupt_download));
                    return;
                }
            }
            if (!this.f7123 || (runnable2 = this.f7126) == null) {
                return;
            }
            runnable2.run();
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʿ, reason: contains not printable characters */
    class RunnableC2620 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Activity f7129;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7130;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ SpannableStringBuilder f7131;

        RunnableC2620(Activity activity, String str, SpannableStringBuilder spannableStringBuilder) {
            this.f7129 = activity;
            this.f7130 = str;
            this.f7131 = spannableStringBuilder;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3006 c3006 = new C3006(this.f7129);
            c3006.m8021(this.f7130);
            c3006.m8037(this.f7131);
            c3006.m8034(true);
            c3006.m8011(R.string.ok, null);
            try {
                C2604.m7270(c3006.m8006());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ʿʿ, reason: contains not printable characters */
    class RunnableC2621 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f7132 = 0;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean f7133 = false;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f7134 = false;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean f7135 = false;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        boolean f7136 = false;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ String f7137;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ Runnable f7138;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final /* synthetic */ Runnable f7139;

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ʿʿ$ʻ, reason: contains not printable characters */
        class RunnableC2622 implements Runnable {
            RunnableC2622() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8120(23);
            }
        }

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ʿʿ$ʼ, reason: contains not printable characters */
        class RunnableC2623 implements Runnable {
            RunnableC2623() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(23);
            }
        }

        RunnableC2621(String str, Runnable runnable, Runnable runnable2) {
            this.f7137 = str;
            this.f7138 = runnable;
            this.f7139 = runnable2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable;
            Runnable runnable2;
            C3069.m8114(new RunnableC2622());
            C2574 c2574M7121 = null;
            try {
                c2574M7121 = C2604.m7121(false, this.f7137);
                if (c2574M7121 != null) {
                    this.f7134 = false;
                    int iM6932 = c2574M7121.m6932();
                    this.f7132 = iM6932;
                    if (iM6932 == 0) {
                        this.f7134 = true;
                    }
                    C3069.m8102(String.format("%s bytes found, %s Mb", Integer.valueOf(iM6932), Float.valueOf(this.f7132 / 1048576.0f)));
                } else {
                    this.f7132 = 0;
                    this.f7134 = true;
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (0 != 0) {
                    c2574M7121.m6935();
                }
            }
            if (c2574M7121 != null) {
                c2574M7121.m6935();
            }
            C3857 c3857 = C3069.f9262;
            if (c3857 != null && c3857.m8401()) {
                C3069.f9262.m8405(this.f7132 / 1024);
            }
            this.f7135 = false;
            if (new File(C3069.f9236 + "/Download/" + this.f7137).exists()) {
                if (this.f7134) {
                    this.f7135 = true;
                } else {
                    C3069.m8102(Long.valueOf(new File(C3069.f9236 + "/Download/" + this.f7137).length()));
                    C3069.m8102(Integer.valueOf(this.f7132));
                    long length = new File(C3069.f9236 + "/Download/" + this.f7137).length();
                    int i = this.f7132;
                    if (length == i || i == 0) {
                        this.f7135 = true;
                    }
                }
            }
            if (this.f7134 || this.f7135) {
                if (new File(C3069.f9236 + "/Download/" + this.f7137).exists() && !this.f7135) {
                    new File(C3069.f9236 + "/Download/" + this.f7137).delete();
                }
            } else {
                try {
                    new C2586(this.f7137).m6954();
                } catch (Throwable th) {
                    th.printStackTrace();
                    if (c2574M7121 != null) {
                        c2574M7121.m6935();
                    }
                }
                if (new File(C3069.f9236 + "/Download/" + this.f7137).exists()) {
                    if (new File(C3069.f9236 + "/Download/" + this.f7137).length() == this.f7132) {
                        this.f7135 = true;
                        this.f7136 = true;
                    } else {
                        this.f7133 = true;
                        this.f7135 = false;
                    }
                }
            }
            C3069.m8114(new RunnableC2623());
            if (this.f7133) {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.corrupt_download));
            }
            if (this.f7134 && !this.f7135) {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.internet_not_found));
            }
            if (this.f7135) {
                if (new File(C3069.f9236 + "/Download/" + this.f7137).exists()) {
                    try {
                        if (this.f7135 && !this.f7136 && (runnable2 = this.f7138) != null) {
                            runnable2.run();
                        }
                        if (!this.f7136 || (runnable = this.f7139) == null) {
                            return;
                        }
                        runnable.run();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.corrupt_download));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˆ, reason: contains not printable characters */
    class RunnableC2624 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Activity f7142;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7143;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ String f7144;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ String f7145;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7146;

        RunnableC2624(Activity activity, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener) {
            this.f7142 = activity;
            this.f7143 = str;
            this.f7144 = str2;
            this.f7145 = str3;
            this.f7146 = onClickListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3006 c3006 = new C3006(this.f7142);
            c3006.m8021(this.f7143);
            c3006.m8038(this.f7144);
            c3006.m8034(true);
            c3006.f9067 = true;
            c3006.m8026(false);
            c3006.m8009(this.f7145, this.f7146);
            try {
                C2604.m7270(c3006.m8006());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˆˆ, reason: contains not printable characters */
    class RunnableC2625 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ File f7147;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f7148;

        RunnableC2625(File file, int i) {
            this.f7147 = file;
            this.f7148 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            OutputStream outputStreamOpenWrite;
            try {
                PackageInstaller packageInstaller = C3069.m8092().getPackageInstaller();
                PackageInstaller.Session sessionOpenSession = null;
                try {
                    sessionOpenSession = packageInstaller.openSession(packageInstaller.createSession(new PackageInstaller.SessionParams(1)));
                    C3651.m8359(C2604.m7144(R.string.wait), C2604.m7144(R.string.installer_slit_get_apk_from_apks), "", 1, 3, false);
                    if (this.f7147.getAbsolutePath().toLowerCase().endsWith(".apk")) {
                        C3069.m8102("session apk installer:" + this.f7147.getAbsolutePath());
                        FileInputStream fileInputStream = new FileInputStream(this.f7147);
                        try {
                            outputStreamOpenWrite = sessionOpenSession.openWrite(this.f7147.getName(), 0L, this.f7147.length());
                            try {
                                C2604.m6990(fileInputStream, outputStreamOpenWrite);
                                sessionOpenSession.fsync(outputStreamOpenWrite);
                                if (outputStreamOpenWrite != null) {
                                    outputStreamOpenWrite.close();
                                }
                                fileInputStream.close();
                                fileInputStream.close();
                            } finally {
                                if (outputStreamOpenWrite != null) {
                                    try {
                                        outputStreamOpenWrite.close();
                                    } catch (Throwable th) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
                                    }
                                }
                            }
                        } finally {
                        }
                    } else {
                        ZipFile zipFile = new ZipFile(this.f7147);
                        for (FileHeader fileHeader : zipFile.getFileHeaders()) {
                            String fileName = fileHeader.getFileName();
                            if (fileName.toLowerCase().endsWith(".apk")) {
                                C3069.m8102("for " + fileName);
                                C3069.m8102("size for entry:" + fileHeader.getUncompressedSize());
                                ZipInputStream inputStream = zipFile.getInputStream(fileHeader);
                                try {
                                    outputStreamOpenWrite = sessionOpenSession.openWrite(fileName, 0L, fileHeader.getUncompressedSize());
                                    try {
                                        C2604.m6990(inputStream, outputStreamOpenWrite);
                                        sessionOpenSession.fsync(outputStreamOpenWrite);
                                        if (outputStreamOpenWrite != null) {
                                            outputStreamOpenWrite.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                    Intent intent = new Intent(C3069.m8089(), (Class<?>) MyService.class);
                    intent.putExtra("com.ui.extra.file_name_for_install", this.f7147.getAbsolutePath());
                    int i = this.f7148;
                    if (i != 0) {
                        intent.putExtra("activity_result_code", i);
                    }
                    sessionOpenSession.commit(PendingIntent.getService(C3069.m8089(), 0, intent, 33554432).getIntentSender());
                } catch (Throwable th3) {
                    try {
                        th3.printStackTrace();
                        C2604.m7280(C3069.f9244, C2604.m7144(R.string.error), C2604.m7147(R.string.installer_error_rootless, th3.getMessage()));
                        if (sessionOpenSession == null) {
                        }
                    } finally {
                        if (sessionOpenSession != null) {
                            sessionOpenSession.close();
                        }
                    }
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˈ, reason: contains not printable characters */
    class RunnableC2626 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Activity f7150;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7151;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ String f7152;

        RunnableC2626(Activity activity, String str, String str2) {
            this.f7150 = activity;
            this.f7151 = str;
            this.f7152 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3006 c3006 = new C3006(this.f7150);
            c3006.m8021(this.f7151);
            c3006.m8038(this.f7152);
            c3006.m8034(true);
            c3006.m8011(R.string.ok, null);
            try {
                C2604.m7270(c3006.m8006());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˈˈ, reason: contains not printable characters */
    class RunnableC2627 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ File f7153;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Activity f7154;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Integer f7155;

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ˈˈ$ʻ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC2628 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC2628() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_SETTINGS");
                intent.setFlags(131072);
                C3069 c3069 = C3069.f9230;
                if (c3069 != null) {
                    c3069.m1887(intent);
                    C3069.f9380 = new C3033(C3069.m8089(), RunnableC2627.this.f7153, false);
                    C3069.f9230.m1889(intent, C3069.f9388);
                }
            }
        }

        RunnableC2627(File file, Activity activity, Integer num) {
            this.f7153 = file;
            this.f7154 = activity;
            this.f7155 = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3069.f9284 < 26 && Settings.Secure.getInt(C3069.f9230.mo1909().getContentResolver(), "install_non_market_apps", 0) == 0) {
                C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.message_allow_non_market_app), new DialogInterfaceOnClickListenerC2628(), null, null);
            }
            if (Build.VERSION.SDK_INT < 24) {
                Uri uriFromFile = Uri.fromFile(this.f7153);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(uriFromFile, "application/vnd.android.package-archive");
                intent.setFlags(131072);
                this.f7154.startActivityForResult(intent, this.f7155.intValue());
                return;
            }
            Uri uriM1547 = FileProvider.m1547(this.f7154, PkgName.getPkgName() + ".provider", this.f7153);
            C3069.m8102("api 24 install");
            Intent intent2 = new Intent("android.intent.action.INSTALL_PACKAGE");
            intent2.setDataAndType(uriM1547, "application/vnd.android.package-archive");
            intent2.setFlags(1);
            try {
                this.f7154.startActivityForResult(intent2, this.f7155.intValue());
            } catch (Throwable th) {
                if (C3069.f9284 >= 26) {
                    if (C3069.m8092().canRequestPackageInstalls()) {
                        Intent intent3 = new Intent();
                        intent3.setAction("android.settings.APPLICATION_SETTINGS");
                        intent3.setFlags(131072);
                        if (C3069.f9230 != null) {
                            C3069.f9380 = new C3033(C3069.m8089(), this.f7153, false);
                            C3069.f9230.m1889(intent3, C3069.f9388);
                        }
                    } else {
                        C3069.f9380 = new C3033(C3069.m8089(), this.f7153, false);
                        this.f7154.startActivityForResult(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + PkgName.getPkgName())), C3069.f9388);
                    }
                }
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˉ, reason: contains not printable characters */
    class RunnableC2629 implements Runnable {
        RunnableC2629() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3857 c3857 = C3069.f9262;
            if (c3857 == null || !c3857.m8401()) {
                return;
            }
            C3069.f9262.m8406(C2604.m7144(R.string.patch_progress_get_classes));
            C3069.f9262.m8404(false, C3069.f9230.mo1909());
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˉˉ, reason: contains not printable characters */
    class RunnableC2630 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ File f7158;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Activity f7159;

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ˉˉ$ʻ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC2631 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC2631() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_SETTINGS");
                intent.setFlags(131072);
                if (C3069.f9230 != null) {
                    C3069.f9380 = new C3033(C3069.m8089(), RunnableC2630.this.f7158, false);
                    C3069.f9230.m1889(intent, C3069.f9388);
                }
            }
        }

        RunnableC2630(File file, Activity activity) {
            this.f7158 = file;
            this.f7159 = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3069.f9284 < 26 && Settings.Secure.getInt(C3069.f9230.mo1909().getContentResolver(), "install_non_market_apps", 0) == 0) {
                C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.message_allow_non_market_app), new DialogInterfaceOnClickListenerC2631(), null, null);
            }
            if (C3069.f9284 < 24) {
                Uri uriFromFile = Uri.fromFile(this.f7158);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(uriFromFile, "application/vnd.android.package-archive");
                intent.putExtra("android.intent.extra.RETURN_RESULT", true);
                intent.setFlags(131072);
                this.f7159.startActivity(intent);
                return;
            }
            Uri uriM1547 = FileProvider.m1547(this.f7159, PkgName.getPkgName() + ".provider", this.f7158);
            Intent intent2 = new Intent("android.intent.action.INSTALL_PACKAGE");
            intent2.setDataAndType(uriM1547, "application/vnd.android.package-archive");
            intent2.putExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", true);
            intent2.putExtra("android.intent.extra.RETURN_RESULT", true);
            intent2.setFlags(1);
            try {
                this.f7159.startActivityForResult(intent2, C3069.f9382);
            } catch (Throwable th) {
                if (C3069.f9284 < 26) {
                    Intent intent3 = new Intent();
                    intent3.setAction("android.settings.APPLICATION_SETTINGS");
                    intent3.setFlags(131072);
                    if (C3069.f9230 != null) {
                        C3069.f9380 = new C3033(C3069.m8089(), this.f7158, false);
                        C3069.f9230.m1889(intent3, C3069.f9388);
                    }
                } else if (!C3069.m8092().canRequestPackageInstalls()) {
                    C3069.f9380 = new C3033(C3069.m8089(), this.f7158, false);
                    this.f7159.startActivityForResult(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + PkgName.getPkgName())), C3069.f9388);
                }
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˊ, reason: contains not printable characters */
    class RunnableC2632 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Dialog f7161;

        RunnableC2632(Dialog dialog) {
            this.f7161 = dialog;
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity mainActivity = C3069.f9244;
            if (mainActivity == null || mainActivity.isFinishing()) {
                return;
            }
            this.f7161.show();
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˊˊ, reason: contains not printable characters */
    class RunnableC2633 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7162;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Activity f7163;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Integer f7164;

        RunnableC2633(String str, Activity activity, Integer num) {
            this.f7162 = str;
            this.f7163 = activity;
            this.f7164 = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3069.f9284 < 14) {
                Intent intent = new Intent("android.intent.action.DELETE", Uri.parse("package:" + this.f7162));
                intent.setFlags(131072);
                this.f7163.startActivityForResult(intent, this.f7164.intValue());
                return;
            }
            Intent intent2 = new Intent("android.intent.action.UNINSTALL_PACKAGE", Uri.parse("package:" + this.f7162));
            intent2.putExtra("android.intent.extra.UNINSTALL_ALL_USERS", true);
            intent2.setFlags(131072);
            this.f7163.startActivityForResult(intent2, this.f7164.intValue());
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˋ, reason: contains not printable characters */
    class RunnableC2634 implements Runnable {
        RunnableC2634() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3857 c3857 = C3069.f9262;
            if (c3857 == null || !c3857.m8401()) {
                return;
            }
            C3069.f9262.m8406(C2604.m7144(R.string.patch_progress_strings_analisis));
            C3069.f9262.m8404(false, C3069.f9230.mo1909());
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˋˋ, reason: contains not printable characters */
    class RunnableC2635 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7166;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Activity f7167;

        RunnableC2635(String str, Activity activity) {
            this.f7166 = str;
            this.f7167 = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3069.f9284 < 14) {
                Intent intent = new Intent("android.intent.action.DELETE", Uri.parse("package:" + this.f7166));
                intent.setFlags(131072);
                this.f7167.startActivity(intent);
                return;
            }
            Intent intent2 = new Intent("android.intent.action.UNINSTALL_PACKAGE", Uri.parse("package:" + this.f7166));
            intent2.putExtra("android.intent.extra.UNINSTALL_ALL_USERS", true);
            intent2.setFlags(131072);
            this.f7167.startActivity(intent2);
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˎ, reason: contains not printable characters */
    class RunnableC2636 implements Runnable {
        RunnableC2636() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3857 c3857 = C3069.f9262;
            if (c3857 == null || !c3857.m8401()) {
                return;
            }
            C3069.f9262.m8406(C2604.m7144(R.string.patch_progress_data_parse));
            C3069.f9262.m8404(false, C3069.f9230.mo1909());
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˎˎ, reason: contains not printable characters */
    class RunnableC2637 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7169;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7170;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7171;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ String f7172;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ CompoundButton.OnCheckedChangeListener f7173;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ boolean f7174;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ boolean f7175;

        RunnableC2637(String str, String str2, DialogInterface.OnClickListener onClickListener, String str3, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, boolean z, boolean z2) {
            this.f7169 = str;
            this.f7170 = str2;
            this.f7171 = onClickListener;
            this.f7172 = str3;
            this.f7173 = onCheckedChangeListener;
            this.f7174 = z;
            this.f7175 = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MainActivity mainActivity = C3069.f9244;
                if (mainActivity == null || mainActivity.isFinishing()) {
                    return;
                }
                C3006 c3006 = new C3006(C3069.f9230.mo1909());
                c3006.m8021(this.f7169).m8038(this.f7170).m8036(R.drawable.ic_angel).m8009(C2604.m7144(R.string.ok), this.f7171).m8027(this.f7172, this.f7173, this.f7174);
                try {
                    if (this.f7175) {
                        Linkify.addLinks(c3006.f9069, 3);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                Dialog dialogM8006 = c3006.m8006();
                C2604.m7268(dialogM8006);
                dialogM8006.findViewById(android.R.id.message);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˏ, reason: contains not printable characters */
    class RunnableC2638 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7176;

        RunnableC2638(String str) {
            this.f7176 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3857 c3857 = C3069.f9262;
            if (c3857 == null || !c3857.m8401()) {
                return;
            }
            C3069.f9262.m8406(C2604.m7144(R.string.patch_step2));
            try {
                C3069.f9262.m8407(Integer.valueOf(this.f7176.replace("Progress size:", "")).intValue());
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˏˏ, reason: contains not printable characters */
    class RunnableC2639 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7178;

        RunnableC2639(String str) {
            this.f7178 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + this.f7178));
                    intent.setFlags(131072);
                    C3069.f9230.m1887(intent);
                } catch (ActivityNotFoundException unused) {
                    C3069.f9230.m1887(new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS"));
                }
            } catch (ActivityNotFoundException unused2) {
                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent2.setData(Uri.parse("package:" + this.f7178));
                intent2.setFlags(131072);
                C3069.f9230.m1887(intent2);
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˑ, reason: contains not printable characters */
    class RunnableC2640 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7179;

        RunnableC2640(String str) {
            this.f7179 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3857 c3857 = C3069.f9262;
            if (c3857 == null || !c3857.m8401()) {
                return;
            }
            C3069.f9262.m8406(C2604.m7144(R.string.patch_step2));
            try {
                C3069.f9262.m8405(Integer.valueOf(this.f7179.replace("Size file:", "")).intValue());
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
            C3069.f9262.m8408("%1d/%2d bytes");
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ˑˑ, reason: contains not printable characters */
    class RunnableC2641 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7181;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7182;

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ˑˑ$ʻ, reason: contains not printable characters */
        class ServiceConnectionC2642 implements ServiceConnection {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            boolean f7183 = false;

            /* JADX INFO: renamed from: ʼˎ.ᵢ$ˑˑ$ʻ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC2643 implements DialogInterface.OnClickListener {

                /* JADX INFO: renamed from: ʼˎ.ᵢ$ˑˑ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                class RunnableC2644 implements Runnable {

                    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                    final /* synthetic */ Intent f7186;

                    RunnableC2644(Intent intent) {
                        this.f7186 = intent;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            MainActivity mainActivity = C3069.f9244;
                            if (mainActivity != null) {
                                mainActivity.startActivity(this.f7186);
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }

                DialogInterfaceOnClickListenerC2643() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    Intent intentM7019 = C2604.m7019();
                    if (intentM7019 != null) {
                        C3069.m8114(new RunnableC2644(intentM7019));
                    } else {
                        C2604.m7267(RunnableC2641.this.f7182);
                    }
                }
            }

            /* JADX INFO: renamed from: ʼˎ.ᵢ$ˑˑ$ʻ$ʼ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC2645 implements DialogInterface.OnClickListener {

                /* JADX INFO: renamed from: ʼˎ.ᵢ$ˑˑ$ʻ$ʼ$ʻ, reason: contains not printable characters */
                class RunnableC2646 implements Runnable {

                    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                    final /* synthetic */ Intent f7189;

                    RunnableC2646(Intent intent) {
                        this.f7189 = intent;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            MainActivity mainActivity = C3069.f9244;
                            if (mainActivity != null) {
                                mainActivity.startActivity(this.f7189);
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }

                DialogInterfaceOnClickListenerC2645() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    Intent intentM7019 = C2604.m7019();
                    if (intentM7019 != null) {
                        C3069.m8114(new RunnableC2646(intentM7019));
                    } else {
                        C2604.m7267(RunnableC2641.this.f7182);
                    }
                }
            }

            /* JADX INFO: renamed from: ʼˎ.ᵢ$ˑˑ$ʻ$ʽ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC2647 implements DialogInterface.OnClickListener {

                /* JADX INFO: renamed from: ʼˎ.ᵢ$ˑˑ$ʻ$ʽ$ʻ, reason: contains not printable characters */
                class RunnableC2648 implements Runnable {

                    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                    final /* synthetic */ Intent f7192;

                    RunnableC2648(Intent intent) {
                        this.f7192 = intent;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            MainActivity mainActivity = C3069.f9244;
                            if (mainActivity != null) {
                                mainActivity.startActivity(this.f7192);
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }

                DialogInterfaceOnClickListenerC2647() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    Intent intentM7019 = C2604.m7019();
                    if (intentM7019 != null) {
                        C3069.m8114(new RunnableC2648(intentM7019));
                    } else {
                        C2604.m7267(RunnableC2641.this.f7182);
                    }
                }
            }

            ServiceConnectionC2642() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                if (RunnableC2641.this.f7182.equals(C3069.f9222)) {
                    try {
                        if (InterfaceC2566.AbstractBinderC2567.m6905(iBinder).mo3579(3, C3069.m8089().getPackageName(), "inapp") == 0) {
                            C3069.m8122(C2604.m7144(R.string.information), C2604.m7144(R.string.test_services_for_work_success));
                            C3069.m8111(1);
                        } else {
                            try {
                                C2604.m7276(C2604.m7144(R.string.warning), C2604.m7147(R.string.test_services_for_work_failed, C3069.m8092().getApplicationInfo(RunnableC2641.this.f7182, ItemType.CLASS_DATA_ITEM).loadLabel(C3069.m8092()).toString()), new DialogInterfaceOnClickListenerC2643(), null, null);
                            } catch (PackageManager.NameNotFoundException e) {
                                e.printStackTrace();
                            }
                            String str = C3069.f9219;
                            C3069.m8111(1);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                        try {
                            C2604.m7276(C2604.m7144(R.string.warning), C2604.m7147(R.string.test_services_for_work_failed, C3069.m8092().getApplicationInfo(RunnableC2641.this.f7182, ItemType.CLASS_DATA_ITEM).loadLabel(C3069.m8092()).toString()), new DialogInterfaceOnClickListenerC2645(), null, null);
                        } catch (PackageManager.NameNotFoundException e2) {
                            e2.printStackTrace();
                        }
                        String str2 = C3069.f9219;
                        C3069.m8111(1);
                    }
                } else {
                    C3069.m8122(C2604.m7144(R.string.information), C2604.m7144(R.string.test_services_for_work_success));
                    C3069.m8111(1);
                }
                this.f7183 = true;
                C3069.m8089().unbindService(this);
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                if (!this.f7183) {
                    try {
                        C2604.m7276(C2604.m7144(R.string.warning), C2604.m7147(R.string.test_services_for_work_failed, C3069.m8092().getApplicationInfo(RunnableC2641.this.f7182, ItemType.CLASS_DATA_ITEM).loadLabel(C3069.m8092()).toString()), new DialogInterfaceOnClickListenerC2647(), null, null);
                    } catch (PackageManager.NameNotFoundException e) {
                        e.printStackTrace();
                    }
                }
                String str = C3069.f9219;
                C3069.m8111(1);
            }
        }

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ˑˑ$ʼ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC2649 implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: ʼˎ.ᵢ$ˑˑ$ʼ$ʻ, reason: contains not printable characters */
            class RunnableC2650 implements Runnable {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ Intent f7195;

                RunnableC2650(Intent intent) {
                    this.f7195 = intent;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        MainActivity mainActivity = C3069.f9244;
                        if (mainActivity != null) {
                            mainActivity.startActivity(this.f7195);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }

            DialogInterfaceOnClickListenerC2649() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Intent intentM7019 = C2604.m7019();
                if (intentM7019 != null) {
                    C3069.m8114(new RunnableC2650(intentM7019));
                } else {
                    C2604.m7267(RunnableC2641.this.f7182);
                }
            }
        }

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ˑˑ$ʽ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC2651 implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: ʼˎ.ᵢ$ˑˑ$ʽ$ʻ, reason: contains not printable characters */
            class RunnableC2652 implements Runnable {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ Intent f7198;

                RunnableC2652(Intent intent) {
                    this.f7198 = intent;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        MainActivity mainActivity = C3069.f9244;
                        if (mainActivity != null) {
                            mainActivity.startActivity(this.f7198);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }

            DialogInterfaceOnClickListenerC2651() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Intent intentM7019 = C2604.m7019();
                if (intentM7019 != null) {
                    C3069.m8114(new RunnableC2652(intentM7019));
                } else {
                    C2604.m7267(RunnableC2641.this.f7182);
                }
            }
        }

        RunnableC2641(String str, String str2) {
            this.f7181 = str;
            this.f7182 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3069.f9230 != null) {
                C3069.m8120(1);
                C3851 c3851 = C3069.f9260;
                if (c3851 != null) {
                    c3851.m8389(true);
                    C3069.f9260.m8390(C2604.m7144(R.string.test_services_for_work_progress));
                }
                Intent intent = new Intent(this.f7181);
                intent.setPackage(this.f7182);
                try {
                    if (C3069.m8089().bindService(intent, new ServiceConnectionC2642(), 1)) {
                        return;
                    }
                    try {
                        C2604.m7276(C2604.m7144(R.string.warning), C2604.m7147(R.string.test_services_for_work_failed, C3069.m8092().getApplicationInfo(this.f7182, ItemType.CLASS_DATA_ITEM).loadLabel(C3069.m8092()).toString()), new DialogInterfaceOnClickListenerC2649(), null, null);
                    } catch (PackageManager.NameNotFoundException e) {
                        e.printStackTrace();
                    }
                    String str = C3069.f9219;
                    C3069.m8111(1);
                } catch (Throwable th) {
                    th.printStackTrace();
                    try {
                        C2604.m7276(C2604.m7144(R.string.warning), C2604.m7147(R.string.test_services_for_work_failed, C3069.m8092().getApplicationInfo(this.f7182, ItemType.CLASS_DATA_ITEM).loadLabel(C3069.m8092()).toString()), new DialogInterfaceOnClickListenerC2651(), null, null);
                    } catch (PackageManager.NameNotFoundException e2) {
                        e2.printStackTrace();
                    }
                    String str2 = C3069.f9219;
                    C3069.m8111(1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$י, reason: contains not printable characters */
    class RunnableC2653 implements Runnable {
        RunnableC2653() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3857 c3857 = C3069.f9262;
            if (c3857 == null || !c3857.m8401()) {
                return;
            }
            C3069.f9262.m8406(C2604.m7144(R.string.patch_step3));
            C3069.f9262.m8405(6);
            C3069.f9262.m8407(3);
            C3069.f9262.m8408("%1d/%2d");
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$יי, reason: contains not printable characters */
    class C2654 extends ApplicationInfo {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ File f7201;

        C2654(File file) {
            this.f7201 = file;
        }

        @Override // android.content.pm.PackageItemInfo
        public CharSequence loadLabel(PackageManager packageManager) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.f7201, InternalZipConstants.READ_MODE);
                AndroidBinXmlParser androidBinXmlParser = new AndroidBinXmlParser(C2604.m7033(DataSources.asDataSource(randomAccessFile)));
                for (int eventType = androidBinXmlParser.getEventType(); eventType != 2; eventType = androidBinXmlParser.next()) {
                    if (eventType == 3 && androidBinXmlParser.getDepth() == 2 && "application".equals(androidBinXmlParser.getName()) && androidBinXmlParser.getNamespace().isEmpty()) {
                        C3069.m8102(androidBinXmlParser.getName());
                        for (int i = 0; i < androidBinXmlParser.getAttributeCount(); i++) {
                            if ("label".equals(androidBinXmlParser.getAttributeName(i)) && androidBinXmlParser.getNamespace().isEmpty()) {
                                int attributeValueType = androidBinXmlParser.getAttributeValueType(i);
                                if (attributeValueType == 1) {
                                    return androidBinXmlParser.getAttributeStringValue(i);
                                }
                                if (attributeValueType == 3) {
                                    C3880 c3880 = new C3880(C2604.m7122(DataSources.asDataSource(randomAccessFile)));
                                    c3880.m8462();
                                    C3905 c3905M8461 = c3880.m8461();
                                    return c3905M8461.m8539(androidBinXmlParser.getAttributeIntValue(i)).get(0).m8541().mo8523(c3905M8461, null);
                                }
                            }
                        }
                        return null;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ـ, reason: contains not printable characters */
    class RunnableC2655 implements Runnable {
        RunnableC2655() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3857 c3857 = C3069.f9262;
            if (c3857 == null || !c3857.m8401()) {
                return;
            }
            C3069.f9262.m8406(C2604.m7144(R.string.patch_step4));
            C3069.f9262.m8407(4);
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ــ, reason: contains not printable characters */
    class RunnableC2656 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f7203;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7204;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ File f7205;

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ــ$ʻ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC2657 implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: ʼˎ.ᵢ$ــ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC2658 implements Runnable {
                RunnableC2658() {
                }

                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    if (RunnableC2656.this.f7203) {
                        new C2604("").m7366("pm uninstall " + RunnableC2656.this.f7204);
                    }
                    C2604.m7164(C3069.f9235 + "/pinapp.apk", "", true, false);
                    Context contextM8089 = C3069.m8089();
                    String str = C3069.f9222;
                    C2604.m7296(contextM8089, str, str);
                }
            }

            DialogInterfaceOnClickListenerC2657() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) throws Throwable {
                if (C3069.f9268) {
                    new Thread(new RunnableC2658()).start();
                    return;
                }
                File file = new File(C3069.f9236 + "/tmp/pinapp.apk");
                C2604.m6986(RunnableC2656.this.f7205, file);
                if (RunnableC2656.this.f7205.exists() && file.exists() && RunnableC2656.this.f7205.length() == file.length()) {
                    if (!RunnableC2656.this.f7203) {
                        C2604.m7163(C3069.f9244, file, Integer.valueOf(C3069.f9386));
                    } else {
                        C3069.f9380 = new C3033(C3069.m8089(), file, false);
                        C2604.m7304(C3069.f9244, RunnableC2656.this.f7204, Integer.valueOf(C3069.f9384));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ــ$ʼ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC2659 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC2659() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C3069.m8088().edit().putBoolean("dont_show_pinapp", true).commit();
            }
        }

        RunnableC2656(boolean z, String str, File file) {
            this.f7203 = z;
            this.f7204 = str;
            this.f7205 = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2604.m7276(C2604.m7144(R.string.information), C2604.m7144(R.string.message_installation_inapp_proxy), new DialogInterfaceOnClickListenerC2657(), new DialogInterfaceOnClickListenerC2659(), null);
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ٴ, reason: contains not printable characters */
    class RunnableC2660 implements Runnable {
        RunnableC2660() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3857 c3857 = C3069.f9262;
            if (c3857 == null || !c3857.m8401()) {
                return;
            }
            C3069.f9262.m8406(C2604.m7144(R.string.patch_step6));
            C3069.f9262.m8407(6);
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ٴٴ, reason: contains not printable characters */
    class RunnableC2661 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7210;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7211;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7212;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7213;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnCancelListener f7214;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ String f7215;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ CompoundButton.OnCheckedChangeListener f7216;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final /* synthetic */ boolean f7217;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final /* synthetic */ boolean f7218;

        RunnableC2661(String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener, String str3, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, boolean z, boolean z2) {
            this.f7210 = str;
            this.f7211 = str2;
            this.f7212 = onClickListener;
            this.f7213 = onClickListener2;
            this.f7214 = onCancelListener;
            this.f7215 = str3;
            this.f7216 = onCheckedChangeListener;
            this.f7217 = z;
            this.f7218 = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MainActivity mainActivity = C3069.f9244;
                if (mainActivity == null || mainActivity.isFinishing()) {
                    return;
                }
                C3006 c3006 = new C3006(C3069.f9230.mo1909());
                c3006.m8021(this.f7210).m8038(this.f7211).m8036(R.drawable.ic_vopros).m8009(C2604.m7144(R.string.Yes), this.f7212).m8040(C2604.m7144(R.string.no), this.f7213).m8034(true).m8032(this.f7214).m8027(this.f7215, this.f7216, this.f7217);
                try {
                    if (this.f7218) {
                        Linkify.addLinks(c3006.f9069, 3);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                Dialog dialogM8006 = c3006.m8006();
                C2604.m7270(dialogM8006);
                dialogM8006.findViewById(android.R.id.message);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ᐧ, reason: contains not printable characters */
    class C2662 implements Comparator<C2714> {
        C2662() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C2714 c2714, C2714 c27142) {
            if (c2714.f7464.equals(c27142.f7464)) {
                return 0;
            }
            if (c2714.f7464.length() < c27142.f7464.length()) {
                return -1;
            }
            if (c2714.f7464.length() > c27142.f7464.length()) {
                return 1;
            }
            if (c2714.f7464.length() == c27142.f7464.length()) {
                return c2714.f7464.compareTo(c27142.f7464);
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ᐧᐧ, reason: contains not printable characters */
    class RunnableC2663 implements Runnable {
        RunnableC2663() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(C3069.m8089(), C2604.m7144(R.string.reboot_message), 1).show();
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ᴵ, reason: contains not printable characters */
    class C2664 extends ThreadLocal<char[]> {
        C2664() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public char[] initialValue() {
            return new char[256];
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ᴵᴵ, reason: contains not printable characters */
    class RunnableC2665 implements Runnable {
        RunnableC2665() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(C3069.m8089(), C2604.m7144(R.string.reboot_message), 1).show();
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ᵎ, reason: contains not printable characters */
    class RunnableC2666 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7219;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7220;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7221;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7222;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnCancelListener f7223;

        RunnableC2666(String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
            this.f7219 = str;
            this.f7220 = str2;
            this.f7221 = onClickListener;
            this.f7222 = onClickListener2;
            this.f7223 = onCancelListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MainActivity mainActivity = C3069.f9244;
                if (mainActivity == null || mainActivity.isFinishing()) {
                    return;
                }
                Dialog dialogM8006 = new C3006(C3069.f9230.mo1909()).m8021(this.f7219).m8038(this.f7220).m8036(R.drawable.ic_vopros).m8009(C2604.m7144(R.string.Yes), this.f7221).m8040(C2604.m7144(R.string.no), this.f7222).m8032(this.f7223).m8006();
                C2604.m7268(dialogM8006);
                dialogM8006.findViewById(android.R.id.message);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ᵎᵎ, reason: contains not printable characters */
    class RunnableC2667 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ File[] f7224;

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ᵎᵎ$ʻ, reason: contains not printable characters */
        class RunnableC2668 implements Runnable {

            /* JADX INFO: renamed from: ʼˎ.ᵢ$ᵎᵎ$ʻ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC2669 implements DialogInterface.OnClickListener {

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ File f7226;

                DialogInterfaceOnClickListenerC2669(File file) {
                    this.f7226 = file;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    String absolutePath = this.f7226.getAbsolutePath();
                    C3069.m8102("path_to_file:" + absolutePath);
                    Intent intent = new Intent("android.intent.action.SEND");
                    Uri uriM1547 = Uri.parse("file://" + absolutePath);
                    if (C3069.f9284 >= 24) {
                        uriM1547 = FileProvider.m1547(C3069.f9244, PkgName.getPkgName() + ".provider", new File(absolutePath));
                    }
                    intent.setType("*/*");
                    intent.putExtra("android.intent.extra.STREAM", uriM1547);
                    String name = this.f7226.getName();
                    intent.setFlags(131072);
                    intent.addFlags(1);
                    MainActivity mainActivity = C3069.f9244;
                    if (mainActivity != null) {
                        mainActivity.startActivity(Intent.createChooser(intent, C2604.m7144(R.string.share) + " " + name));
                    }
                }
            }

            RunnableC2668() {
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                boolean z;
                ArrayList arrayList = new ArrayList();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
                StringBuilder sb = new StringBuilder();
                boolean z2 = false;
                sb.append(RunnableC2667.this.f7224[0].getAbsolutePath());
                sb.append("/lp_settings");
                sb.append(simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())));
                sb.append(".zip");
                File file = new File(sb.toString());
                HashMap map = new HashMap(C3069.m8088().getAll());
                File file2 = new File(C2604.m7142() + "settings.data");
                ObjectOutputStream objectOutputStream = null;
                try {
                } catch (IOException e) {
                    e.printStackTrace();
                }
                try {
                    try {
                        ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new GZIPOutputStream(new FileOutputStream(file2)));
                        try {
                            objectOutputStream2.writeObject(map);
                            objectOutputStream2.flush();
                            objectOutputStream2.close();
                            z = true;
                        } catch (FileNotFoundException e2) {
                            e = e2;
                            objectOutputStream = objectOutputStream2;
                            e.printStackTrace();
                            if (objectOutputStream != null) {
                                objectOutputStream.flush();
                                objectOutputStream.close();
                            }
                            z = false;
                        } catch (IOException e3) {
                            e = e3;
                            objectOutputStream = objectOutputStream2;
                            e.printStackTrace();
                            if (objectOutputStream != null) {
                                objectOutputStream.flush();
                                objectOutputStream.close();
                            }
                            z = false;
                        } catch (Throwable th) {
                            th = th;
                            objectOutputStream = objectOutputStream2;
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.flush();
                                    objectOutputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException e5) {
                        e = e5;
                    } catch (IOException e6) {
                        e = e6;
                    }
                    if (file2.exists() && file2.length() != 0) {
                        arrayList.add(file2);
                    }
                    File parentFile = C3069.m8089().getDatabasePath("a").getParentFile();
                    C3069.m8102(parentFile);
                    for (File file3 : parentFile.listFiles()) {
                        C3069.m8102(file3.getAbsolutePath());
                        if (file3.length() != 0) {
                            arrayList.add(file3);
                        }
                    }
                    File file4 = new File(C2604.m7142() + ".lucky_patcher_backup");
                    try {
                        file4.createNewFile();
                        z2 = z;
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                    arrayList.add(file4);
                    C2604.m7322(arrayList, file);
                    C2604.m7206(new File(C2604.m7142()));
                    if (!z2) {
                        C2604.m7280(C3069.f9244, C2604.m7144(R.string.warning), C2604.m7144(R.string.lp_backups_export_failed));
                        return;
                    }
                    C2604.m7273(C2604.m7144(R.string.information), C2604.m7144(R.string.lp_backups_export_succes) + ": " + file.getAbsolutePath(), C2604.m7144(R.string.ok), null, C2604.m7144(R.string.share), new DialogInterfaceOnClickListenerC2669(file), null);
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }

        RunnableC2667(File[] fileArr) {
            this.f7224 = fileArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2604.m7295(true, this.f7224[0].getAbsolutePath())) {
                C3069.m8116(new RunnableC2668());
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ᵔ, reason: contains not printable characters */
    class ViewOnKeyListenerC2670 implements View.OnKeyListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ WindowManager f7228;

        ViewOnKeyListenerC2670(WindowManager windowManager) {
            this.f7228 = windowManager;
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            C3069.m8102("keyCode " + i);
            if (i != 4) {
                return false;
            }
            this.f7228.removeView(view.getRootView());
            return false;
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ᵔᵔ, reason: contains not printable characters */
    class RunnableC2671 implements Runnable {

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ᵔᵔ$ʻ, reason: contains not printable characters */
        class C2672 implements CompoundButton.OnCheckedChangeListener {
            C2672() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    C3069.m8088().edit().putBoolean("warning_magisk", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("warning_magisk", true).commit();
                }
            }
        }

        RunnableC2671() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2604.m7281(C2604.m7144(R.string.warning), C2604.m7144(R.string.magisk_warning2), C2604.m7144(R.string.warning_superSu_mount_name_space_separation_3), new C2672(), false, null, true);
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ᵢ, reason: contains not printable characters */
    class ViewOnClickListenerC2673 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ WindowManager f7230;

        ViewOnClickListenerC2673(WindowManager windowManager) {
            this.f7230 = windowManager;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f7230.removeView(view.getRootView());
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ᵢᵢ, reason: contains not printable characters */
    class RunnableC2674 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ File[] f7231;

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ᵢᵢ$ʻ, reason: contains not printable characters */
        class RunnableC2675 implements Runnable {
            RunnableC2675() {
            }

            /* JADX WARN: Removed duplicated region for block: B:111:0x0294  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x02c4  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instruction units count: 728
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p037.C2604.RunnableC2674.RunnableC2675.run():void");
            }
        }

        RunnableC2674(File[] fileArr) {
            this.f7231 = fileArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8116(new RunnableC2675());
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ⁱ, reason: contains not printable characters */
    class ViewOnKeyListenerC2676 implements View.OnKeyListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ WindowManager f7233;

        ViewOnKeyListenerC2676(WindowManager windowManager) {
            this.f7233 = windowManager;
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            C3069.m8102("keyCode " + i);
            if (i != 4) {
                return false;
            }
            this.f7233.removeView(view.getRootView());
            return false;
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ⁱⁱ, reason: contains not printable characters */
    class RunnableC2677 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7234;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7235;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7236;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnCancelListener f7237;

        RunnableC2677(String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener) {
            this.f7234 = str;
            this.f7235 = str2;
            this.f7236 = onClickListener;
            this.f7237 = onCancelListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity mainActivity = C3069.f9244;
            if (mainActivity == null || mainActivity.isFinishing()) {
                return;
            }
            C3006 c3006 = new C3006(C3069.f9230.mo1909());
            c3006.m8021(this.f7234).m8038(this.f7235).m8036(R.drawable.ic_angel).m8009(C2604.m7144(R.string.ok), this.f7236).m8032(this.f7237);
            Dialog dialogM8006 = c3006.m8006();
            C2604.m7268(dialogM8006);
            dialogM8006.findViewById(android.R.id.message);
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ﹳ, reason: contains not printable characters */
    class ServiceConnectionC2678 implements ServiceConnection {
        ServiceConnectionC2678() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            InterfaceC1536 interfaceC1536M5412 = InterfaceC1536.AbstractBinderC1537.m5412(iBinder);
            C2604.f7079 = interfaceC1536M5412;
            boolean zMo5411 = false;
            if (interfaceC1536M5412 != null) {
                try {
                    zMo5411 = interfaceC1536M5412.mo5411();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            C3069.m8102("TestService:" + zMo5411);
            C3069.m8102("TestService:" + zMo5411);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C3069.m8102("test service disconnected.");
            C2604.f7079 = null;
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ﹳﹳ, reason: contains not printable characters */
    class RunnableC2679 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7238;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7239;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7240;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7241;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnCancelListener f7242;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ String f7243;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ CompoundButton.OnCheckedChangeListener f7244;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final /* synthetic */ boolean f7245;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final /* synthetic */ boolean f7246;

        RunnableC2679(String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener, String str3, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, boolean z, boolean z2) {
            this.f7238 = str;
            this.f7239 = str2;
            this.f7240 = onClickListener;
            this.f7241 = onClickListener2;
            this.f7242 = onCancelListener;
            this.f7243 = str3;
            this.f7244 = onCheckedChangeListener;
            this.f7245 = z;
            this.f7246 = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MainActivity mainActivity = C3069.f9244;
                if (mainActivity == null || mainActivity.isFinishing()) {
                    return;
                }
                C3006 c3006 = new C3006(C3069.f9230.mo1909());
                c3006.m8021(this.f7238).m8038(this.f7239).m8036(R.drawable.ic_vopros).m8009(C2604.m7144(R.string.Yes), this.f7240).m8040(C2604.m7144(R.string.no), this.f7241).m8032(this.f7242).m8027(this.f7243, this.f7244, this.f7245);
                try {
                    if (this.f7246) {
                        Linkify.addLinks(c3006.f9069, 3);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                Dialog dialogM8006 = c3006.m8006();
                C2604.m7268(dialogM8006);
                dialogM8006.findViewById(android.R.id.message);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ﹶ, reason: contains not printable characters */
    class RunnableC2680 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f7247;

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ﹶ$ʻ, reason: contains not printable characters */
        class RunnableC2681 implements Runnable {
            RunnableC2681() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (C3069.f9249 != null) {
                        C3069.m8111(11);
                        C3069.f9249.notifyDataSetChanged();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        RunnableC2680(boolean z) {
            this.f7247 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ServiceInfo[] serviceInfoArr;
            new ArrayList();
            PackageInfo packageInfoM7106 = C2604.m7106("com.android.vending", 516);
            if (packageInfoM7106 == null || (serviceInfoArr = packageInfoM7106.services) == null || serviceInfoArr.length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                ServiceInfo[] serviceInfoArr2 = packageInfoM7106.services;
                if (i >= serviceInfoArr2.length) {
                    break;
                }
                try {
                    if (this.f7247) {
                        if ((serviceInfoArr2[i].name.endsWith("InAppBillingService") || packageInfoM7106.services[i].name.endsWith("MarketBillingService")) && C3069.m8092().getComponentEnabledSetting(new ComponentName("com.android.vending", packageInfoM7106.services[i].name)) != 1) {
                            new C2604("").m7366("pm enable 'com.android.vending/" + packageInfoM7106.services[i].name + "'");
                        }
                    } else if (serviceInfoArr2[i].name.endsWith("InAppBillingService") || packageInfoM7106.services[i].name.endsWith("MarketBillingService")) {
                        if (C3069.m8092().getComponentEnabledSetting(new ComponentName("com.android.vending", packageInfoM7106.services[i].name)) != 2) {
                            new C2604("").m7366("pm disable 'com.android.vending/" + packageInfoM7106.services[i].name + "'");
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                i++;
            }
            if (C3069.f9230 != null) {
                C3069.m8114(new RunnableC2681());
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ﹶﹶ, reason: contains not printable characters */
    class RunnableC2682 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f7249;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f7250;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ String f7251;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7252;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f7253;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnCancelListener f7254;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ boolean f7255;

        RunnableC2682(String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener, boolean z) {
            this.f7249 = str;
            this.f7250 = str2;
            this.f7251 = str3;
            this.f7252 = onClickListener;
            this.f7253 = onClickListener2;
            this.f7254 = onCancelListener;
            this.f7255 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MainActivity mainActivity = C3069.f9244;
                if (mainActivity == null || mainActivity.isFinishing()) {
                    return;
                }
                C3006 c3006 = new C3006(C3069.f9230.mo1909());
                c3006.m8021(this.f7249).m8038(this.f7250).m8036(R.drawable.ic_vopros).m8009(this.f7251, this.f7252).m8040(C2604.m7144(R.string.no), this.f7253).m8032(this.f7254);
                try {
                    if (this.f7255) {
                        Linkify.addLinks(c3006.f9069, 3);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                Dialog dialogM8006 = c3006.m8006();
                C2604.m7268(dialogM8006);
                dialogM8006.findViewById(android.R.id.message);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ﾞ, reason: contains not printable characters */
    class RunnableC2683 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f7256;

        /* JADX INFO: renamed from: ʼˎ.ᵢ$ﾞ$ʻ, reason: contains not printable characters */
        class RunnableC2684 implements Runnable {
            RunnableC2684() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (C3069.f9249 != null) {
                        C3069.m8111(11);
                        C3069.f9249.notifyDataSetChanged();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        RunnableC2683(boolean z) {
            this.f7256 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ServiceInfo[] serviceInfoArr;
            new ArrayList();
            PackageInfo packageInfoM7106 = C2604.m7106("com.android.vending", 516);
            if (packageInfoM7106 == null || (serviceInfoArr = packageInfoM7106.services) == null || serviceInfoArr.length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                ServiceInfo[] serviceInfoArr2 = packageInfoM7106.services;
                if (i >= serviceInfoArr2.length) {
                    break;
                }
                try {
                    if (this.f7256) {
                        if (serviceInfoArr2[i].name.endsWith("LicensingService") && C3069.m8092().getComponentEnabledSetting(new ComponentName("com.android.vending", packageInfoM7106.services[i].name)) != 1) {
                            new C2604("").m7366("pm enable 'com.android.vending/" + packageInfoM7106.services[i].name + "'");
                        }
                    } else if (serviceInfoArr2[i].name.endsWith("LicensingService") && C3069.m8092().getComponentEnabledSetting(new ComponentName("com.android.vending", packageInfoM7106.services[i].name)) != 2) {
                        new C2604("").m7366("pm disable 'com.android.vending/" + packageInfoM7106.services[i].name + "'");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                i++;
            }
            if (C3069.f9230 != null) {
                C3069.m8114(new RunnableC2684());
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ.ᵢ$ﾞﾞ, reason: contains not printable characters */
    class RunnableC2685 implements Runnable {
        RunnableC2685() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(C3069.m8089(), C2604.m7144(R.string.reboot_message), 1).show();
        }
    }

    public C2604(String str) {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m6975(File file, String str) {
        File file2;
        byte[] bArr = new byte[InternalZipConstants.UFT8_NAMES_FLAG];
        File file3 = new File(str);
        if (!file3.exists() || file3.isFile()) {
            if (file3.isFile()) {
                file3.delete();
            }
            file3.mkdirs();
        }
        if (!file3.exists()) {
            C3069.m8102("not found dir for ectract xz.");
            return false;
        }
        if (str.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
            file2 = new File(str + m7228(file.getName()));
        } else {
            file2 = new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + m7228(file.getName()));
        }
        String absolutePath = null;
        try {
            absolutePath = file.getAbsolutePath();
            XZInputStream xZInputStream = new XZInputStream(new FileInputStream(file));
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            while (true) {
                int i = xZInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i);
            }
            if (file2.exists()) {
                return true;
            }
            file2.delete();
            return false;
        } catch (EOFException unused) {
            System.err.println("XZDec: Unexpected end of input on " + absolutePath);
            file2.delete();
            return false;
        } catch (FileNotFoundException e) {
            System.err.println("XZDec: Cannot open " + absolutePath + ": " + e.getMessage());
            file2.delete();
            return false;
        } catch (IOException e2) {
            System.err.println("XZDec: Error decompressing from " + absolutePath + ": " + e2.getMessage());
            file2.delete();
            return false;
        }
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public static boolean m6976(long j) {
        long jM7082 = m7082();
        if (j == jM7082 || jM7082 == 0 || jM7082 == 1) {
            return false;
        }
        C3069.m8102("firmware updated: need clear magisk module android patches");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00f8  */
    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m6977(java.io.File r19, p040.C2707 r20) {
        /*
            Method dump skipped, instruction units count: 607
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m6977(java.io.File, ʼי.ʿ):void");
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    public static String m6978(String str) {
        if (str.equals("boolean")) {
            return "Z";
        }
        if (str.equals("int")) {
            return "I";
        }
        if (str.equals("long")) {
            return "J";
        }
        if (str.equals("double")) {
            return "D";
        }
        if (str.equals("void")) {
            return "V";
        }
        if (str.equals("float")) {
            return "F";
        }
        if (str.equals("char")) {
            return "C";
        }
        if (str.equals("short")) {
            return "S";
        }
        if (str.equals("byte")) {
            return "B";
        }
        return "L" + str.replaceAll("\\.", InternalZipConstants.ZIP_FILE_SEPARATOR) + ";";
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    public static File m6979(File file) {
        if (file.getAbsolutePath().startsWith("/sbin/.magisk/modules/luckypatcher_apps")) {
            return new File(file.getAbsolutePath().replaceFirst("/sbin/.magisk/modules/luckypatcher_apps", ""));
        }
        if (file.getAbsolutePath().startsWith("/data/adb/modules/luckypatcher_apps")) {
            return new File(file.getAbsolutePath().replaceFirst("/data/adb/modules/luckypatcher_apps", ""));
        }
        return null;
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    public static ArrayList<File> m6980(String str) {
        String strReplaceAll = str.replaceAll("\n", "");
        String strSubstring = strReplaceAll.substring(1, strReplaceAll.length() - 1);
        ArrayList<File> arrayList = new ArrayList<>();
        String[] strArrSplit = strSubstring.split("--lp--");
        if (strArrSplit != null) {
            for (String str2 : strArrSplit) {
                if (!str2.equals("")) {
                    arrayList.add(new File(str2));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    public static ArrayList<String> m6981(String str) {
        String strSubstring = str.substring(1, str.length() - 1);
        ArrayList<String> arrayList = new ArrayList<>();
        String[] strArrSplit = strSubstring.split("--lp--");
        if (strArrSplit != null) {
            for (String str2 : strArrSplit) {
                if (!str2.equals("")) {
                    arrayList.add(str2);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    public static String[] m6982(String str) {
        String strSubstring = str.substring(1, str.length() - 1);
        new ArrayList();
        String[] strArrSplit = strSubstring.split("--lp--");
        return strArrSplit == null ? new String[0] : strArrSplit;
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public static void m6983(String str, String str2, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        String strTrim = str.trim();
        String[] strArr = new String[strTrim.split("[ \t]+").length];
        String[] strArrSplit = strTrim.split("[ \t]+");
        byte b = 0;
        int i = 0;
        while (i < strArrSplit.length) {
            try {
                if (strArrSplit[i].matches("\\?+")) {
                    strArrSplit[i] = "60";
                    bArr2[i] = 1;
                } else {
                    bArr2[i] = b;
                }
                if (!strArrSplit[i].toUpperCase().contains("R")) {
                    bArr[i] = Integer.valueOf(strArrSplit[i], 16).byteValue();
                }
                if (strArrSplit[i].toUpperCase().contains("R")) {
                    bArr[i] = Integer.valueOf(strArrSplit[i].toUpperCase().replace("R", ""), 16).byteValue();
                    bArr2[i] = DerValue.tag_UtcTime;
                }
                i++;
                b = 0;
            } catch (Exception e) {
                e.printStackTrace();
                C3069.m8102(" " + e);
            }
        }
        String strTrim2 = str2.trim();
        String[] strArr2 = new String[strTrim2.split("[ \t]+").length];
        String[] strArrSplit2 = strTrim2.split("[ \t]+");
        for (int i2 = 0; i2 < strArrSplit2.length; i2++) {
            try {
                if (strArrSplit2[i2].matches("\\?+")) {
                    strArrSplit2[i2] = "60";
                    bArr4[i2] = 0;
                } else {
                    bArr4[i2] = 1;
                }
                if (strArrSplit2[i2].toUpperCase().contains("S1")) {
                    strArrSplit2[i2] = "60";
                    bArr4[i2] = 21;
                }
                if (strArrSplit2[i2].toUpperCase().contains("S0")) {
                    strArrSplit2[i2] = "60";
                    bArr4[i2] = DerValue.tag_T61String;
                }
                if (!strArrSplit2[i2].toUpperCase().contains("W")) {
                    bArr3[i2] = Integer.valueOf(strArrSplit2[i2], 16).byteValue();
                }
                if (strArrSplit2[i2].toUpperCase().contains("W")) {
                    bArr3[i2] = Integer.valueOf(strArrSplit2[i2].toUpperCase().replace("W", ""), 16).byteValue();
                    bArr4[i2] = DerValue.tag_UtcTime;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                C3069.m8102(" " + e2);
            }
        }
        if (bArr4.length != bArr2.length || bArr.length != bArr3.length || bArr3.length < 4 || bArr.length < 4) {
            C3069.m8102("" + strTrim);
            C3069.m8102("Error: Patterns original and replaced not valid!\n- Dimensions of the original hex-string and repleced must be >3.\n- Dimensions of the original hex-string and repleced must be equal.\n- Pattern hex must be: AF 11 4B ** AA **\nCheck the template file and try again!");
        }
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    public static String m6984(String str) {
        return str != null ? str.replaceAll(":", " ").replaceAll("\\s+", ".").replaceAll(InternalZipConstants.ZIP_FILE_SEPARATOR, ".") : "null";
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    public static int m6985(byte b, byte b2) {
        return (b & 255) | ((b2 & 255) << 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0254 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0249 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m6986(java.io.File r23, java.io.File r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 608
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m6986(java.io.File, java.io.File):void");
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    public static boolean m6987(InputStream inputStream, File file) {
        m7075();
        if (!m7063(file).exists()) {
            m7063(file).mkdirs();
        }
        try {
            byte[] bArr = new byte[10240];
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    fileOutputStream.close();
                    return true;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    public static boolean m6988(String str, String str2, boolean z, boolean z2) throws Throwable {
        String str3 = "777";
        if (!C3069.f9309.booleanValue()) {
            try {
                if (m7015(str)) {
                    if (z) {
                        m7226(str2, "RW");
                    }
                    if (z2) {
                        String strM7103 = m7103(str);
                        if (strM7103 != null) {
                            try {
                                if (!strM7103.equals("")) {
                                    str3 = strM7103;
                                }
                            } catch (Exception unused) {
                            }
                        }
                    } else {
                        str3 = "";
                    }
                    m7017();
                    new C2604("").m7366("dd if=" + str + " of=" + str2);
                    File file = new File(str);
                    File file2 = new File(str2);
                    String[] strArr = C3069.f9280;
                    if (strArr != null) {
                        for (String str4 : strArr) {
                            if (m7015(str2) && file.length() == file2.length()) {
                                break;
                            }
                            new C2604("").m7366(str4 + " dd if=" + str + " of=" + str2);
                        }
                        if (!m7015(str2)) {
                            new C2604("").m7366(C3069.f9235 + "/busybox cp -fp " + str + " " + str2);
                        }
                    }
                    m7240(str2);
                    if (z2) {
                        m7242("chmod " + str3 + " " + str2);
                    }
                }
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        File file3 = new File(str);
        File file4 = new File(str2);
        if (z) {
            m7226(str2, "RW");
        }
        if (z2) {
            String strM71032 = m7103(str);
            if (strM71032 != null) {
                try {
                    if (!strM71032.equals("")) {
                        str3 = strM71032;
                    }
                } catch (Exception unused2) {
                }
            }
        } else {
            str3 = "";
        }
        m7233("dd", "if=" + str, "of=" + str2);
        String[] strArr2 = C3069.f9280;
        if (strArr2 != null) {
            int length = strArr2.length;
            int i = 0;
            while (i < length) {
                String str5 = strArr2[i];
                if (new File(str2).exists() && file3.length() == file4.length()) {
                    break;
                }
                m7233(str5, "dd", "if=" + str, "of=" + str2);
                i++;
                strArr2 = strArr2;
            }
            if (!new File(str2).exists() || file3.length() != file4.length()) {
                m7233(C3069.f9235 + "/busybox", "dd", "if=" + str, "of=" + str2);
            }
        }
        if (!new File(str2).exists() || file3.length() != file4.length()) {
            m6986(file3, file4);
        }
        m7240(str2);
        if (file3.length() == file4.length()) {
            if (z2) {
                m7243("chmod", str3, str2);
            }
            return true;
        }
        file4.delete();
        C3069.m8102("LuckyPatcher (cmdCopy): error copy... not enougth space to destination.");
        return false;
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    public static void m6989(File file, File file2, String[] strArr) throws Exception {
        boolean z;
        boolean z2;
        m7075();
        if (!file.isDirectory()) {
            m6986(file, file2);
            return;
        }
        if (strArr != null) {
            z = false;
            for (String str : strArr) {
                if (file.getName().equals(str)) {
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        if (!file2.exists()) {
            file2.mkdir();
            C3069.m8102("Directory copied from " + file + "  to " + file2);
        }
        String[] list = file.list();
        if (list.length > 0) {
            for (String str2 : list) {
                File file3 = new File(file, str2);
                File file4 = new File(file2, str2);
                if (strArr != null) {
                    z2 = false;
                    for (String str3 : strArr) {
                        if (str2.equals(str3)) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (!z2) {
                    m6989(file3, file4, strArr);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    public static void m6990(InputStream inputStream, OutputStream outputStream) throws IOException {
        m7075();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr);
            if (i <= -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    public static File m6991(String str) throws Throwable {
        File file = new File(m7097() + str);
        if (!new File(m7097()).exists()) {
            new File(m7097()).mkdirs();
        }
        String[] strArr = {"odex", "oat", "art", "vdex", "jar"};
        for (int i = 0; i < 5; i++) {
            String strM7335 = m7335(str, strArr[i]);
            File file2 = new File(m7097() + strM7335);
            if (new File(strM7335).exists() && ((new File(strM7335).length() != 0 && file2.exists() && file2.length() != new File(strM7335).length()) || !file2.exists() || file2.length() == 0)) {
                m6988(strM7335, file2.getAbsolutePath(), true, true);
                if (file2.length() == 0) {
                    file2.delete();
                } else {
                    m6995();
                    m7264(file);
                }
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    public static File m6992(File file, ArrayList<File> arrayList, String str) throws Throwable {
        String str2;
        PackageManager.NameNotFoundException nameNotFoundException;
        String str3;
        String string;
        Drawable drawableLoadIcon;
        FileOutputStream fileOutputStream;
        ZipOutputStream zipOutputStream;
        String str4 = "";
        if (arrayList != null) {
            for (File file2 : arrayList) {
                if (file2.getName().toLowerCase().equals("base.apk")) {
                    PackageInfo packageInfoM7039 = m7039(file2.getAbsolutePath(), 1);
                    String str5 = packageInfoM7039.packageName;
                    string = m7038(file2.getAbsolutePath());
                    str2 = "" + packageInfoM7039.versionName;
                    String str6 = "" + packageInfoM7039.versionCode;
                    Drawable drawableM7036 = m7036(file2.getAbsolutePath());
                    C3069.m8102("iconka:" + drawableM7036);
                    drawableLoadIcon = drawableM7036;
                    str = str5;
                    str3 = str6;
                    break;
                }
            }
            str3 = "";
            string = str3;
            str2 = string;
            drawableLoadIcon = null;
        } else {
            try {
                PackageInfo packageInfo = C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM);
                string = packageInfo.applicationInfo.loadLabel(C3069.m8092()).toString();
                try {
                    str2 = "" + packageInfo.versionName;
                    try {
                        str4 = "" + packageInfo.versionCode;
                        str3 = str4;
                        drawableLoadIcon = C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.loadIcon(C3069.m8092());
                    } catch (PackageManager.NameNotFoundException e) {
                        nameNotFoundException = e;
                        str3 = str4;
                        str4 = string;
                        nameNotFoundException.printStackTrace();
                        string = str4;
                        drawableLoadIcon = null;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    str2 = "";
                    nameNotFoundException = e2;
                    str3 = str2;
                }
            } catch (PackageManager.NameNotFoundException e3) {
                str2 = "";
                nameNotFoundException = e3;
                str3 = str2;
            }
        }
        if (file.exists()) {
            file.delete();
        }
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                zipOutputStream = new ZipOutputStream(fileOutputStream);
                try {
                    ArrayList<File> arrayList2 = new ArrayList<>();
                    String str7 = (((string + "\n") + str + "\n") + str2 + "\n") + str3 + "\n";
                    if (arrayList == null) {
                        arrayList2.add(new File(C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir));
                        for (String str8 : C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.splitSourceDirs) {
                            arrayList2.add(new File(str8));
                        }
                        arrayList = arrayList2;
                    }
                    String str9 = m7142() + "tmp/";
                    new File(str9).mkdirs();
                    File file3 = new File(str9 + "icon.png");
                    if (drawableLoadIcon != null) {
                        Bitmap bitmapM7014 = m7014(drawableLoadIcon);
                        C3069.m8102("image:" + bitmapM7014);
                        if (bitmapM7014 != null) {
                            if (file3.exists()) {
                                file3.delete();
                            }
                            bitmapM7014.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(file3));
                            if (file3.exists() && file3.length() > 0) {
                                arrayList.add(file3);
                            }
                        }
                    }
                    m7323(arrayList, zipOutputStream);
                    C3069.m8102(str7);
                    zipOutputStream.setComment(str7);
                    if (file.exists() && file.length() > 0) {
                        zipOutputStream.closeEntry();
                        zipOutputStream.close();
                        fileOutputStream.close();
                        return file;
                    }
                    file.delete();
                    file3.delete();
                    zipOutputStream.closeEntry();
                    zipOutputStream.close();
                } catch (Throwable th) {
                    th = th;
                    try {
                        th.printStackTrace();
                        if (zipOutputStream != null) {
                            zipOutputStream.closeEntry();
                        }
                        if (zipOutputStream != null) {
                            zipOutputStream.close();
                        }
                        if (fileOutputStream != null) {
                        }
                        return null;
                    } catch (Throwable th2) {
                        if (zipOutputStream != null) {
                            zipOutputStream.closeEntry();
                        }
                        if (zipOutputStream != null) {
                            zipOutputStream.close();
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                zipOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            zipOutputStream = null;
        }
        fileOutputStream.close();
        return null;
    }

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    public static String m6993(String str) {
        String string;
        new File(C3069.f9236 + "/Backup/").mkdirs();
        try {
            if (C3069.m8088().getInt("apkname", 0) != 0) {
                string = C3069.f9236 + "/Backup/" + str + ".ver." + m6984(m7107(str)) + ".build." + C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).versionCode + ".apks";
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(C3069.f9236);
                sb.append("/Backup/");
                sb.append(m6984("" + ((Object) C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.loadLabel(C3069.m8092())) + ".ver." + m7107(str)));
                sb.append(".build.");
                sb.append(C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).versionCode);
                sb.append(".apks");
                string = sb.toString();
            }
            if (new File(string).exists()) {
                new File(string).delete();
            }
            File fileM6992 = m6992(new File(string), null, str);
            if (fileM6992 != null) {
                return fileM6992.getAbsolutePath();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return "";
    }

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    public static Element m6994(Document document, String str) {
        Element elementCreateElement = document.createElement("feature");
        Attr attrCreateAttribute = document.createAttribute("name");
        attrCreateAttribute.setValue(str);
        elementCreateElement.setAttributeNode(attrCreateAttribute);
        return elementCreateElement;
    }

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    public static void m6995() {
        String strM7097 = m7097();
        if (!new File(strM7097 + "/module.prop").exists()) {
            long jM7023 = m7023();
            m7250(new File(strM7097 + "/module.prop"), "id=luckypatcher\nname=Patches to Android (Lucky Patcher Module)\nversion=" + jM7023 + "\nversionCode=1\nauthor=Chelpus\ndescription=if you are updating the firmware, be sure to delete this module. Otherwise, there may be BootLoop.");
            StringBuilder sb = new StringBuilder();
            sb.append("write firmware crc:");
            sb.append(jM7023);
            C3069.m8102(sb.toString());
            return;
        }
        long jM7082 = m7082();
        if (m7023() != jM7082) {
            C3069.m8102("firmware updated: need clear magisk module android patches");
        }
        if (jM7082 == 0 && m7083().equals("1.0")) {
            long jM70232 = m7023();
            m7250(new File(strM7097 + "/module.prop"), "id=luckypatcher\nname=Patches to Android (Lucky Patcher Module)\nversion=" + jM70232 + "\nversionCode=1\nauthor=Chelpus\ndescription=if you are updating the firmware, be sure to delete this module. Otherwise, there may be BootLoop.");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("write firmware crc:");
            sb2.append(jM70232);
            C3069.m8102(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    public static void m6996() {
        String strM7098 = m7098();
        if (new File(strM7098 + "/module.prop").exists()) {
            return;
        }
        m7250(new File(strM7098 + "/module.prop"), "id=luckypatcher\nname=System Apps (Lucky Patcher Module)\nversion=1.0\nversionCode=1\nauthor=Chelpus\ndescription=All applications moved to the system through the Lucky Patcher are here.");
    }

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    public static void m6997(File file, String str) {
        String strM7100 = m7100();
        m7308(file, new File(strM7100));
        new C2604().m7360(strM7100, "0", "0", "0755", "0644", "u:object_r:system_file:s0");
        m7250(new File(strM7100 + "/module.prop"), "# Generated by ZygoteLoader. DO NOT EDIT.\nversion=" + str + "\nversionCode=1000000\nminSdkVersion=26\nid=" + new File(m7100()).getName() + "\nname=Hook for Inapp purchases (Lucky Patcher)\nauthor=Chelpus\ndescription=Needed for emulation to work without the Support patch to Applications.\nentrypoint=com.v7878.hooks.pmpatch.Main\ninstaller_package=" + PkgName.getPkgName() + "\n");
    }

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    public static void m6998(File file, File file2) throws Throwable {
        String strM7101 = m7101();
        m7308(file, new File(strM7101));
        File file3 = new File(strM7101 + "/module.prop");
        m6986(file2, new File(strM7101 + "/module.prop"));
        m7243("chmod", "0644", file3.getAbsolutePath());
        m7243("chown", "0.0", file3.getAbsolutePath());
        m7243("chmod", "0:0", file3.getAbsolutePath());
        new C2604().m7360(strM7101, "0", "0", "0755", "0644", "u:object_r:system_file:s0");
    }

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    public static Element m6999(Document document, String str) {
        Element elementCreateElement = document.createElement("permission");
        Attr attrCreateAttribute = document.createAttribute("name");
        attrCreateAttribute.setValue(str);
        elementCreateElement.setAttributeNode(attrCreateAttribute);
        return elementCreateElement;
    }

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    public static void m7000(File file, boolean z, boolean z2, boolean z3, String str) {
        m7250(file, "# Generated by ZygoteLoader. DO NOT EDIT.\nversion=" + str + "\nversionCode=1000002\nminSdkVersion=26\nid=" + new File(m7101()).getName() + "\nname=PMPatchLP\nauthor=v7878\ndescription=Patches to Android (Lucky Patcher Module) by vova7878@4pda\nentrypoint=com.v7878.hooks.pmpatch.Main\ninstaller_package=" + PkgName.getPkgName() + "\nPATCH_3=" + z3 + "\nPATCH_1=" + z + "\nPATCH_2=" + z2);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static final void m7001() {
        Intent intent = new Intent(C3069.f9230.mo1909(), C3069.f9230.m1895().getClass());
        intent.setFlags(131072);
        C3069.f9230.mo1909().startActivity(intent);
    }

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    public static void m7002(File file, File file2, String[] strArr, String[] strArr2) {
        if (file2 != null) {
            file2.mkdirs();
            if (file2.exists()) {
                new File(file2.getAbsolutePath() + "/.all").delete();
                try {
                    new File(file2.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + PkgName.getPkgName()).createNewFile();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        if (file != null) {
            file.mkdirs();
            if (file.exists()) {
                try {
                    new File(file.getAbsolutePath() + "/.all").createNewFile();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                String[] strArrM7141 = m7141();
                if (strArrM7141 != null && strArrM7141.length > 0) {
                    for (String str : strArrM7141) {
                        if (strArr.length <= 0 || !str.equals(strArr[0])) {
                            try {
                                new File(file.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + str).createNewFile();
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                    }
                }
                for (String str2 : strArr2) {
                    File file3 = new File(file.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + str2);
                    if (!file3.exists()) {
                        try {
                            file3.createNewFile();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public static void m7003() {
        try {
            if (m7205() && C3069.m8088().getBoolean("warning_magisk", true)) {
                C3069.m8114(new RunnableC2671());
            }
        } catch (Throwable unused) {
            C3069.m8102("LP:Magisk root not found.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02e5 A[Catch: Exception -> 0x02d9, TRY_ENTER, TryCatch #4 {Exception -> 0x02d9, blocks: (B:104:0x02dd, B:107:0x02e5, B:108:0x031f, B:97:0x02b0, B:99:0x02cd, B:101:0x02d5), top: B:139:0x02b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x031f A[Catch: Exception -> 0x02d9, TRY_LEAVE, TryCatch #4 {Exception -> 0x02d9, blocks: (B:104:0x02dd, B:107:0x02e5, B:108:0x031f, B:97:0x02b0, B:99:0x02cd, B:101:0x02d5), top: B:139:0x02b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0395 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x039c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x038a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0 A[Catch: Exception -> 0x0259, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x0259, blocks: (B:16:0x008c, B:25:0x00a0), top: B:140:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x025e  */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m7004(java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 935
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7004(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):int");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:548|120|(5:525|128|(1:130)|133|(2:138|(1:140))(1:137))|143|(1:147)|148|(8:150|(1:152)(1:153)|154|(1:156)|157|(1:162)(1:161)|163|(8:165|606|166|167|170|(5:172|173|538|174|175)(1:178)|179|(7:181|526|182|(2:189|192)(3:186|187|188)|557|193|(19:201|(2:203|(6:205|(1:207)|208|(1:210)(1:211)|212|213)(4:216|(4:218|622|219|220)|224|(18:226|227|215|288|614|291|604|292|583|293|(3:295|(10:297|298|573|299|300|599|301|(1:303)|304|307)|633)|312|314|612|466|(1:468)(1:471)|472|(5:474|475|558|476|477))(2:228|229)))(1:230)|214|215|288|614|291|604|292|583|293|(0)|312|314|612|466|(0)(0)|472|(0))(0))(4:231|(1:233)|234|(7:236|237|593|238|239|242|(10:244|616|245|246|249|(1:251)|252|(1:258)(1:257)|259|(10:261|581|262|263|266|(1:268)(1:269)|270|(1:274)|275|(2:277|(19:279|229|214|215|288|614|291|604|292|583|293|(0)|312|314|612|466|(0)(0)|472|(0))(19:280|(4:282|608|283|284)|227|215|288|614|291|604|292|583|293|(0)|312|314|612|466|(0)(0)|472|(0))))(6:266|(0)(0)|270|(2:272|274)|275|(0)))(4:249|(0)|252|(5:254|256|258|259|(0)(0))(0)))(2:242|(0)(0))))(4:170|(0)(0)|179|(0)(0)))(1:289)|290|288|614|291|604|292|583|293|(0)|312|314|612|466|(0)(0)|472|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0931, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0932, code lost:
    
        r44 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x045f A[Catch: Exception -> 0x046c, TryCatch #1 {Exception -> 0x046c, blocks: (B:128:0x044c, B:130:0x045f, B:133:0x0470, B:135:0x04c4, B:137:0x04d3, B:138:0x04fa, B:140:0x050d), top: B:525:0x044c, outer: #23 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04fa A[Catch: Exception -> 0x046c, TryCatch #1 {Exception -> 0x046c, blocks: (B:128:0x044c, B:130:0x045f, B:133:0x0470, B:135:0x04c4, B:137:0x04d3, B:138:0x04fa, B:140:0x050d), top: B:525:0x044c, outer: #23 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x050d A[Catch: Exception -> 0x046c, TRY_LEAVE, TryCatch #1 {Exception -> 0x046c, blocks: (B:128:0x044c, B:130:0x045f, B:133:0x0470, B:135:0x04c4, B:137:0x04d3, B:138:0x04fa, B:140:0x050d), top: B:525:0x044c, outer: #23 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0544 A[Catch: Exception -> 0x0308, TryCatch #23 {Exception -> 0x0308, blocks: (B:84:0x02ed, B:90:0x0313, B:94:0x0323, B:97:0x0331, B:100:0x033f, B:103:0x034d, B:109:0x0366, B:111:0x036c, B:112:0x0372, B:114:0x03ae, B:118:0x03c7, B:143:0x051d, B:145:0x0528, B:147:0x0532, B:148:0x0535, B:150:0x0544, B:152:0x055c, B:154:0x057f, B:156:0x058a, B:157:0x05a4, B:159:0x05ac, B:161:0x05b2, B:163:0x05b8, B:167:0x05d4, B:170:0x05db, B:172:0x05ea, B:175:0x05fc, B:179:0x0611, B:181:0x0632, B:187:0x065c, B:224:0x0750, B:231:0x0770, B:233:0x077f, B:234:0x0782, B:236:0x0788, B:239:0x0795, B:242:0x079c, B:246:0x07b8, B:249:0x07bf, B:251:0x07ce, B:252:0x07d3, B:254:0x07dd, B:257:0x07e9, B:259:0x07f2, B:263:0x082d, B:266:0x0834, B:268:0x084c, B:270:0x0879, B:272:0x0884, B:274:0x088e, B:275:0x0891, B:277:0x08a0, B:279:0x08b0, B:280:0x08b6, B:284:0x08d2, B:258:0x07ef, B:142:0x051a, B:125:0x0410, B:89:0x0310, B:324:0x0969, B:327:0x099e, B:330:0x09ce, B:333:0x0a00, B:335:0x0a20, B:337:0x0a41, B:338:0x0a5b, B:340:0x0a78, B:342:0x0a99, B:349:0x0b05, B:350:0x0b09, B:128:0x044c, B:130:0x045f, B:133:0x0470, B:135:0x04c4, B:137:0x04d3, B:138:0x04fa, B:140:0x050d, B:343:0x0ab3), top: B:564:0x02c1, inners: #1, #55 }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05ea A[Catch: Exception -> 0x0308, TRY_LEAVE, TryCatch #23 {Exception -> 0x0308, blocks: (B:84:0x02ed, B:90:0x0313, B:94:0x0323, B:97:0x0331, B:100:0x033f, B:103:0x034d, B:109:0x0366, B:111:0x036c, B:112:0x0372, B:114:0x03ae, B:118:0x03c7, B:143:0x051d, B:145:0x0528, B:147:0x0532, B:148:0x0535, B:150:0x0544, B:152:0x055c, B:154:0x057f, B:156:0x058a, B:157:0x05a4, B:159:0x05ac, B:161:0x05b2, B:163:0x05b8, B:167:0x05d4, B:170:0x05db, B:172:0x05ea, B:175:0x05fc, B:179:0x0611, B:181:0x0632, B:187:0x065c, B:224:0x0750, B:231:0x0770, B:233:0x077f, B:234:0x0782, B:236:0x0788, B:239:0x0795, B:242:0x079c, B:246:0x07b8, B:249:0x07bf, B:251:0x07ce, B:252:0x07d3, B:254:0x07dd, B:257:0x07e9, B:259:0x07f2, B:263:0x082d, B:266:0x0834, B:268:0x084c, B:270:0x0879, B:272:0x0884, B:274:0x088e, B:275:0x0891, B:277:0x08a0, B:279:0x08b0, B:280:0x08b6, B:284:0x08d2, B:258:0x07ef, B:142:0x051a, B:125:0x0410, B:89:0x0310, B:324:0x0969, B:327:0x099e, B:330:0x09ce, B:333:0x0a00, B:335:0x0a20, B:337:0x0a41, B:338:0x0a5b, B:340:0x0a78, B:342:0x0a99, B:349:0x0b05, B:350:0x0b09, B:128:0x044c, B:130:0x045f, B:133:0x0470, B:135:0x04c4, B:137:0x04d3, B:138:0x04fa, B:140:0x050d, B:343:0x0ab3), top: B:564:0x02c1, inners: #1, #55 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0632 A[Catch: Exception -> 0x0308, TRY_LEAVE, TryCatch #23 {Exception -> 0x0308, blocks: (B:84:0x02ed, B:90:0x0313, B:94:0x0323, B:97:0x0331, B:100:0x033f, B:103:0x034d, B:109:0x0366, B:111:0x036c, B:112:0x0372, B:114:0x03ae, B:118:0x03c7, B:143:0x051d, B:145:0x0528, B:147:0x0532, B:148:0x0535, B:150:0x0544, B:152:0x055c, B:154:0x057f, B:156:0x058a, B:157:0x05a4, B:159:0x05ac, B:161:0x05b2, B:163:0x05b8, B:167:0x05d4, B:170:0x05db, B:172:0x05ea, B:175:0x05fc, B:179:0x0611, B:181:0x0632, B:187:0x065c, B:224:0x0750, B:231:0x0770, B:233:0x077f, B:234:0x0782, B:236:0x0788, B:239:0x0795, B:242:0x079c, B:246:0x07b8, B:249:0x07bf, B:251:0x07ce, B:252:0x07d3, B:254:0x07dd, B:257:0x07e9, B:259:0x07f2, B:263:0x082d, B:266:0x0834, B:268:0x084c, B:270:0x0879, B:272:0x0884, B:274:0x088e, B:275:0x0891, B:277:0x08a0, B:279:0x08b0, B:280:0x08b6, B:284:0x08d2, B:258:0x07ef, B:142:0x051a, B:125:0x0410, B:89:0x0310, B:324:0x0969, B:327:0x099e, B:330:0x09ce, B:333:0x0a00, B:335:0x0a20, B:337:0x0a41, B:338:0x0a5b, B:340:0x0a78, B:342:0x0a99, B:349:0x0b05, B:350:0x0b09, B:128:0x044c, B:130:0x045f, B:133:0x0470, B:135:0x04c4, B:137:0x04d3, B:138:0x04fa, B:140:0x050d, B:343:0x0ab3), top: B:564:0x02c1, inners: #1, #55 }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0767  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0770 A[Catch: Exception -> 0x0308, TryCatch #23 {Exception -> 0x0308, blocks: (B:84:0x02ed, B:90:0x0313, B:94:0x0323, B:97:0x0331, B:100:0x033f, B:103:0x034d, B:109:0x0366, B:111:0x036c, B:112:0x0372, B:114:0x03ae, B:118:0x03c7, B:143:0x051d, B:145:0x0528, B:147:0x0532, B:148:0x0535, B:150:0x0544, B:152:0x055c, B:154:0x057f, B:156:0x058a, B:157:0x05a4, B:159:0x05ac, B:161:0x05b2, B:163:0x05b8, B:167:0x05d4, B:170:0x05db, B:172:0x05ea, B:175:0x05fc, B:179:0x0611, B:181:0x0632, B:187:0x065c, B:224:0x0750, B:231:0x0770, B:233:0x077f, B:234:0x0782, B:236:0x0788, B:239:0x0795, B:242:0x079c, B:246:0x07b8, B:249:0x07bf, B:251:0x07ce, B:252:0x07d3, B:254:0x07dd, B:257:0x07e9, B:259:0x07f2, B:263:0x082d, B:266:0x0834, B:268:0x084c, B:270:0x0879, B:272:0x0884, B:274:0x088e, B:275:0x0891, B:277:0x08a0, B:279:0x08b0, B:280:0x08b6, B:284:0x08d2, B:258:0x07ef, B:142:0x051a, B:125:0x0410, B:89:0x0310, B:324:0x0969, B:327:0x099e, B:330:0x09ce, B:333:0x0a00, B:335:0x0a20, B:337:0x0a41, B:338:0x0a5b, B:340:0x0a78, B:342:0x0a99, B:349:0x0b05, B:350:0x0b09, B:128:0x044c, B:130:0x045f, B:133:0x0470, B:135:0x04c4, B:137:0x04d3, B:138:0x04fa, B:140:0x050d, B:343:0x0ab3), top: B:564:0x02c1, inners: #1, #55 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x07bf A[Catch: Exception -> 0x0308, TryCatch #23 {Exception -> 0x0308, blocks: (B:84:0x02ed, B:90:0x0313, B:94:0x0323, B:97:0x0331, B:100:0x033f, B:103:0x034d, B:109:0x0366, B:111:0x036c, B:112:0x0372, B:114:0x03ae, B:118:0x03c7, B:143:0x051d, B:145:0x0528, B:147:0x0532, B:148:0x0535, B:150:0x0544, B:152:0x055c, B:154:0x057f, B:156:0x058a, B:157:0x05a4, B:159:0x05ac, B:161:0x05b2, B:163:0x05b8, B:167:0x05d4, B:170:0x05db, B:172:0x05ea, B:175:0x05fc, B:179:0x0611, B:181:0x0632, B:187:0x065c, B:224:0x0750, B:231:0x0770, B:233:0x077f, B:234:0x0782, B:236:0x0788, B:239:0x0795, B:242:0x079c, B:246:0x07b8, B:249:0x07bf, B:251:0x07ce, B:252:0x07d3, B:254:0x07dd, B:257:0x07e9, B:259:0x07f2, B:263:0x082d, B:266:0x0834, B:268:0x084c, B:270:0x0879, B:272:0x0884, B:274:0x088e, B:275:0x0891, B:277:0x08a0, B:279:0x08b0, B:280:0x08b6, B:284:0x08d2, B:258:0x07ef, B:142:0x051a, B:125:0x0410, B:89:0x0310, B:324:0x0969, B:327:0x099e, B:330:0x09ce, B:333:0x0a00, B:335:0x0a20, B:337:0x0a41, B:338:0x0a5b, B:340:0x0a78, B:342:0x0a99, B:349:0x0b05, B:350:0x0b09, B:128:0x044c, B:130:0x045f, B:133:0x0470, B:135:0x04c4, B:137:0x04d3, B:138:0x04fa, B:140:0x050d, B:343:0x0ab3), top: B:564:0x02c1, inners: #1, #55 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x07ce A[Catch: Exception -> 0x0308, TryCatch #23 {Exception -> 0x0308, blocks: (B:84:0x02ed, B:90:0x0313, B:94:0x0323, B:97:0x0331, B:100:0x033f, B:103:0x034d, B:109:0x0366, B:111:0x036c, B:112:0x0372, B:114:0x03ae, B:118:0x03c7, B:143:0x051d, B:145:0x0528, B:147:0x0532, B:148:0x0535, B:150:0x0544, B:152:0x055c, B:154:0x057f, B:156:0x058a, B:157:0x05a4, B:159:0x05ac, B:161:0x05b2, B:163:0x05b8, B:167:0x05d4, B:170:0x05db, B:172:0x05ea, B:175:0x05fc, B:179:0x0611, B:181:0x0632, B:187:0x065c, B:224:0x0750, B:231:0x0770, B:233:0x077f, B:234:0x0782, B:236:0x0788, B:239:0x0795, B:242:0x079c, B:246:0x07b8, B:249:0x07bf, B:251:0x07ce, B:252:0x07d3, B:254:0x07dd, B:257:0x07e9, B:259:0x07f2, B:263:0x082d, B:266:0x0834, B:268:0x084c, B:270:0x0879, B:272:0x0884, B:274:0x088e, B:275:0x0891, B:277:0x08a0, B:279:0x08b0, B:280:0x08b6, B:284:0x08d2, B:258:0x07ef, B:142:0x051a, B:125:0x0410, B:89:0x0310, B:324:0x0969, B:327:0x099e, B:330:0x09ce, B:333:0x0a00, B:335:0x0a20, B:337:0x0a41, B:338:0x0a5b, B:340:0x0a78, B:342:0x0a99, B:349:0x0b05, B:350:0x0b09, B:128:0x044c, B:130:0x045f, B:133:0x0470, B:135:0x04c4, B:137:0x04d3, B:138:0x04fa, B:140:0x050d, B:343:0x0ab3), top: B:564:0x02c1, inners: #1, #55 }] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x07ef A[Catch: Exception -> 0x0308, TryCatch #23 {Exception -> 0x0308, blocks: (B:84:0x02ed, B:90:0x0313, B:94:0x0323, B:97:0x0331, B:100:0x033f, B:103:0x034d, B:109:0x0366, B:111:0x036c, B:112:0x0372, B:114:0x03ae, B:118:0x03c7, B:143:0x051d, B:145:0x0528, B:147:0x0532, B:148:0x0535, B:150:0x0544, B:152:0x055c, B:154:0x057f, B:156:0x058a, B:157:0x05a4, B:159:0x05ac, B:161:0x05b2, B:163:0x05b8, B:167:0x05d4, B:170:0x05db, B:172:0x05ea, B:175:0x05fc, B:179:0x0611, B:181:0x0632, B:187:0x065c, B:224:0x0750, B:231:0x0770, B:233:0x077f, B:234:0x0782, B:236:0x0788, B:239:0x0795, B:242:0x079c, B:246:0x07b8, B:249:0x07bf, B:251:0x07ce, B:252:0x07d3, B:254:0x07dd, B:257:0x07e9, B:259:0x07f2, B:263:0x082d, B:266:0x0834, B:268:0x084c, B:270:0x0879, B:272:0x0884, B:274:0x088e, B:275:0x0891, B:277:0x08a0, B:279:0x08b0, B:280:0x08b6, B:284:0x08d2, B:258:0x07ef, B:142:0x051a, B:125:0x0410, B:89:0x0310, B:324:0x0969, B:327:0x099e, B:330:0x09ce, B:333:0x0a00, B:335:0x0a20, B:337:0x0a41, B:338:0x0a5b, B:340:0x0a78, B:342:0x0a99, B:349:0x0b05, B:350:0x0b09, B:128:0x044c, B:130:0x045f, B:133:0x0470, B:135:0x04c4, B:137:0x04d3, B:138:0x04fa, B:140:0x050d, B:343:0x0ab3), top: B:564:0x02c1, inners: #1, #55 }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0834 A[Catch: Exception -> 0x0308, TryCatch #23 {Exception -> 0x0308, blocks: (B:84:0x02ed, B:90:0x0313, B:94:0x0323, B:97:0x0331, B:100:0x033f, B:103:0x034d, B:109:0x0366, B:111:0x036c, B:112:0x0372, B:114:0x03ae, B:118:0x03c7, B:143:0x051d, B:145:0x0528, B:147:0x0532, B:148:0x0535, B:150:0x0544, B:152:0x055c, B:154:0x057f, B:156:0x058a, B:157:0x05a4, B:159:0x05ac, B:161:0x05b2, B:163:0x05b8, B:167:0x05d4, B:170:0x05db, B:172:0x05ea, B:175:0x05fc, B:179:0x0611, B:181:0x0632, B:187:0x065c, B:224:0x0750, B:231:0x0770, B:233:0x077f, B:234:0x0782, B:236:0x0788, B:239:0x0795, B:242:0x079c, B:246:0x07b8, B:249:0x07bf, B:251:0x07ce, B:252:0x07d3, B:254:0x07dd, B:257:0x07e9, B:259:0x07f2, B:263:0x082d, B:266:0x0834, B:268:0x084c, B:270:0x0879, B:272:0x0884, B:274:0x088e, B:275:0x0891, B:277:0x08a0, B:279:0x08b0, B:280:0x08b6, B:284:0x08d2, B:258:0x07ef, B:142:0x051a, B:125:0x0410, B:89:0x0310, B:324:0x0969, B:327:0x099e, B:330:0x09ce, B:333:0x0a00, B:335:0x0a20, B:337:0x0a41, B:338:0x0a5b, B:340:0x0a78, B:342:0x0a99, B:349:0x0b05, B:350:0x0b09, B:128:0x044c, B:130:0x045f, B:133:0x0470, B:135:0x04c4, B:137:0x04d3, B:138:0x04fa, B:140:0x050d, B:343:0x0ab3), top: B:564:0x02c1, inners: #1, #55 }] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x084c A[Catch: Exception -> 0x0308, TryCatch #23 {Exception -> 0x0308, blocks: (B:84:0x02ed, B:90:0x0313, B:94:0x0323, B:97:0x0331, B:100:0x033f, B:103:0x034d, B:109:0x0366, B:111:0x036c, B:112:0x0372, B:114:0x03ae, B:118:0x03c7, B:143:0x051d, B:145:0x0528, B:147:0x0532, B:148:0x0535, B:150:0x0544, B:152:0x055c, B:154:0x057f, B:156:0x058a, B:157:0x05a4, B:159:0x05ac, B:161:0x05b2, B:163:0x05b8, B:167:0x05d4, B:170:0x05db, B:172:0x05ea, B:175:0x05fc, B:179:0x0611, B:181:0x0632, B:187:0x065c, B:224:0x0750, B:231:0x0770, B:233:0x077f, B:234:0x0782, B:236:0x0788, B:239:0x0795, B:242:0x079c, B:246:0x07b8, B:249:0x07bf, B:251:0x07ce, B:252:0x07d3, B:254:0x07dd, B:257:0x07e9, B:259:0x07f2, B:263:0x082d, B:266:0x0834, B:268:0x084c, B:270:0x0879, B:272:0x0884, B:274:0x088e, B:275:0x0891, B:277:0x08a0, B:279:0x08b0, B:280:0x08b6, B:284:0x08d2, B:258:0x07ef, B:142:0x051a, B:125:0x0410, B:89:0x0310, B:324:0x0969, B:327:0x099e, B:330:0x09ce, B:333:0x0a00, B:335:0x0a20, B:337:0x0a41, B:338:0x0a5b, B:340:0x0a78, B:342:0x0a99, B:349:0x0b05, B:350:0x0b09, B:128:0x044c, B:130:0x045f, B:133:0x0470, B:135:0x04c4, B:137:0x04d3, B:138:0x04fa, B:140:0x050d, B:343:0x0ab3), top: B:564:0x02c1, inners: #1, #55 }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0877  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x08a0 A[Catch: Exception -> 0x0308, TryCatch #23 {Exception -> 0x0308, blocks: (B:84:0x02ed, B:90:0x0313, B:94:0x0323, B:97:0x0331, B:100:0x033f, B:103:0x034d, B:109:0x0366, B:111:0x036c, B:112:0x0372, B:114:0x03ae, B:118:0x03c7, B:143:0x051d, B:145:0x0528, B:147:0x0532, B:148:0x0535, B:150:0x0544, B:152:0x055c, B:154:0x057f, B:156:0x058a, B:157:0x05a4, B:159:0x05ac, B:161:0x05b2, B:163:0x05b8, B:167:0x05d4, B:170:0x05db, B:172:0x05ea, B:175:0x05fc, B:179:0x0611, B:181:0x0632, B:187:0x065c, B:224:0x0750, B:231:0x0770, B:233:0x077f, B:234:0x0782, B:236:0x0788, B:239:0x0795, B:242:0x079c, B:246:0x07b8, B:249:0x07bf, B:251:0x07ce, B:252:0x07d3, B:254:0x07dd, B:257:0x07e9, B:259:0x07f2, B:263:0x082d, B:266:0x0834, B:268:0x084c, B:270:0x0879, B:272:0x0884, B:274:0x088e, B:275:0x0891, B:277:0x08a0, B:279:0x08b0, B:280:0x08b6, B:284:0x08d2, B:258:0x07ef, B:142:0x051a, B:125:0x0410, B:89:0x0310, B:324:0x0969, B:327:0x099e, B:330:0x09ce, B:333:0x0a00, B:335:0x0a20, B:337:0x0a41, B:338:0x0a5b, B:340:0x0a78, B:342:0x0a99, B:349:0x0b05, B:350:0x0b09, B:128:0x044c, B:130:0x045f, B:133:0x0470, B:135:0x04c4, B:137:0x04d3, B:138:0x04fa, B:140:0x050d, B:343:0x0ab3), top: B:564:0x02c1, inners: #1, #55 }] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0905 A[Catch: Exception -> 0x0931, TryCatch #33 {Exception -> 0x0931, blocks: (B:293:0x08f8, B:295:0x0905, B:297:0x0909), top: B:583:0x08f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0be1 A[Catch: Exception -> 0x0b92, TryCatch #17 {Exception -> 0x0b92, blocks: (B:362:0x0b5f, B:364:0x0b6c, B:366:0x0b8a, B:371:0x0b9b, B:375:0x0bb7, B:378:0x0bc0, B:380:0x0be1, B:382:0x0be9, B:386:0x0c05), top: B:556:0x0b5f }] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0be9 A[Catch: Exception -> 0x0b92, TRY_LEAVE, TryCatch #17 {Exception -> 0x0b92, blocks: (B:362:0x0b5f, B:364:0x0b6c, B:366:0x0b8a, B:371:0x0b9b, B:375:0x0bb7, B:378:0x0bc0, B:380:0x0be1, B:382:0x0be9, B:386:0x0c05), top: B:556:0x0b5f }] */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0e30  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0e3f A[Catch: Exception -> 0x0e51, TryCatch #48 {Exception -> 0x0e51, blocks: (B:466:0x0e39, B:468:0x0e3f, B:472:0x0e6a, B:474:0x0edd, B:477:0x0ef8, B:471:0x0e57), top: B:612:0x0e39 }] */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0e57 A[Catch: Exception -> 0x0e51, TryCatch #48 {Exception -> 0x0e51, blocks: (B:466:0x0e39, B:468:0x0e3f, B:472:0x0e6a, B:474:0x0edd, B:477:0x0ef8, B:471:0x0e57), top: B:612:0x0e39 }] */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0edd A[Catch: Exception -> 0x0e51, TRY_LEAVE, TryCatch #48 {Exception -> 0x0e51, blocks: (B:466:0x0e39, B:468:0x0e3f, B:472:0x0e6a, B:474:0x0edd, B:477:0x0ef8, B:471:0x0e57), top: B:612:0x0e39 }] */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0f35 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0f37  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0f2a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r32v10 */
    /* JADX WARN: Type inference failed for: r32v11 */
    /* JADX WARN: Type inference failed for: r32v12 */
    /* JADX WARN: Type inference failed for: r32v13 */
    /* JADX WARN: Type inference failed for: r32v14 */
    /* JADX WARN: Type inference failed for: r32v15 */
    /* JADX WARN: Type inference failed for: r32v16 */
    /* JADX WARN: Type inference failed for: r32v17 */
    /* JADX WARN: Type inference failed for: r32v18 */
    /* JADX WARN: Type inference failed for: r32v19 */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r32v20 */
    /* JADX WARN: Type inference failed for: r32v22 */
    /* JADX WARN: Type inference failed for: r32v23 */
    /* JADX WARN: Type inference failed for: r32v24 */
    /* JADX WARN: Type inference failed for: r32v25 */
    /* JADX WARN: Type inference failed for: r32v26 */
    /* JADX WARN: Type inference failed for: r32v27 */
    /* JADX WARN: Type inference failed for: r32v28 */
    /* JADX WARN: Type inference failed for: r32v29 */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r32v30 */
    /* JADX WARN: Type inference failed for: r32v31 */
    /* JADX WARN: Type inference failed for: r32v32 */
    /* JADX WARN: Type inference failed for: r32v33 */
    /* JADX WARN: Type inference failed for: r32v34 */
    /* JADX WARN: Type inference failed for: r32v35 */
    /* JADX WARN: Type inference failed for: r32v36 */
    /* JADX WARN: Type inference failed for: r32v37 */
    /* JADX WARN: Type inference failed for: r32v38 */
    /* JADX WARN: Type inference failed for: r32v39 */
    /* JADX WARN: Type inference failed for: r32v4 */
    /* JADX WARN: Type inference failed for: r32v40 */
    /* JADX WARN: Type inference failed for: r32v41 */
    /* JADX WARN: Type inference failed for: r32v5 */
    /* JADX WARN: Type inference failed for: r32v6 */
    /* JADX WARN: Type inference failed for: r32v7 */
    /* JADX WARN: Type inference failed for: r32v8 */
    /* JADX WARN: Type inference failed for: r32v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m7005(java.lang.String r43, java.util.ArrayList<java.io.File> r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, boolean r48, java.io.File r49) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3921
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7005(java.lang.String, java.util.ArrayList, java.lang.String, java.lang.String, java.lang.String, boolean, java.io.File):int");
    }

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    public static boolean m7006(String str, String str2, String str3, boolean z, boolean z2) {
        File file;
        File file2 = new File(str2);
        String strM7335 = m7335(str2, "vdex");
        String strM73352 = m7335(str3, "vdex");
        File file3 = new File(strM7335);
        File file4 = new File(strM73352);
        String strM73353 = m7335(str2, "art");
        String strM73354 = m7335(str3, "art");
        File file5 = new File(strM73353);
        new File(strM73354);
        File file6 = new File(str3);
        if (!file2.exists()) {
            C3069.m8102("Source File not Found!");
            return false;
        }
        m7226(str3, "RW");
        if (z && file3.exists()) {
            file = file6;
            m7233("dd", "if=" + strM7335, "of=" + strM73352);
            String[] strArr = C3069.f9280;
            if (strArr != null) {
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str4 = strArr[i];
                    if (new File(strM73352).exists() && file3.length() == file4.length()) {
                        break;
                    }
                    m7233(str4, "dd", "if=" + strM7335, "of=" + strM73352);
                    i++;
                    strArr = strArr;
                    length = length;
                    strM7335 = strM7335;
                }
            }
        } else {
            file = file6;
        }
        if (z2 && file5.exists()) {
            m7233("dd", "if=" + strM73353, "of=" + strM73354);
            String[] strArr2 = C3069.f9280;
            if (strArr2 != null) {
                int i2 = 0;
                for (int length2 = strArr2.length; i2 < length2; length2 = length2) {
                    String str5 = strArr2[i2];
                    if (new File(strM73352).exists() && file3.length() == file4.length()) {
                        break;
                    }
                    m7233(str5, "dd", "if=" + strM73353, "of=" + strM73354);
                    i2++;
                    strArr2 = strArr2;
                }
            }
        }
        m7233("dd", "if=" + str2, "of=" + str3);
        String[] strArr3 = C3069.f9280;
        if (strArr3 != null) {
            for (String str6 : strArr3) {
                if (new File(strM73352).exists() && file3.length() == file4.length()) {
                    break;
                }
                m7233(str6, "dd", "if=" + str2, "of=" + str3);
            }
        }
        if (file2.length() != file.length() && file2.length() != 0) {
            file.delete();
            C3069.m8102("Length of Files not equals. Destination deleted!");
            return false;
        }
        if (!z || !file3.exists()) {
            C3069.m8102(Long.valueOf(file.length()));
            C3069.m8102("File copied!");
            return true;
        }
        if (file3.length() == file4.length() || file3.length() == 0) {
            C3069.m8102(Long.valueOf(file4.length()));
            C3069.m8102("File copied!");
            return true;
        }
        file4.delete();
        C3069.m8102("Length of Files not equals. Destination deleted!");
        return false;
    }

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    public static String m7007(C3591 c3591) {
        try {
            return m7241(C1736.class, C3069.m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir, "" + c3591.f10092, "" + C3069.m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.uid);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    public static String m7008(C3591 c3591, String... strArr) {
        try {
            return m7241(C1736.class, C3069.m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir, "" + c3591.f10092, "" + C3069.m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.uid, m7338(strArr));
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x03bd A[Catch: Exception -> 0x03b3, TryCatch #5 {Exception -> 0x03b3, blocks: (B:101:0x0396, B:103:0x03a7, B:105:0x03af, B:108:0x03b7, B:110:0x03bd, B:112:0x03d5, B:113:0x03e1, B:115:0x03ee, B:116:0x03f5, B:118:0x0400, B:119:0x0403, B:121:0x0409, B:122:0x0419, B:124:0x042c, B:125:0x0438, B:127:0x0447, B:100:0x0392), top: B:168:0x0392 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0500 A[LOOP:0: B:151:0x04fe->B:152:0x0500, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x052e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0101 A[Catch: Exception -> 0x0112, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x0112, blocks: (B:16:0x00f9, B:19:0x0101, B:27:0x011d, B:30:0x012b, B:33:0x0139, B:36:0x0147), top: B:169:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0294 A[Catch: Exception -> 0x0270, TRY_LEAVE, TryCatch #0 {Exception -> 0x0270, blocks: (B:58:0x0241, B:60:0x025d, B:63:0x026b, B:66:0x0273, B:68:0x0286, B:57:0x0233, B:69:0x0294, B:76:0x02bc, B:79:0x02d0, B:80:0x02f1, B:82:0x02fc, B:83:0x031d, B:85:0x0328, B:88:0x0336, B:89:0x033a, B:91:0x034d, B:92:0x0359, B:94:0x0364, B:96:0x0371, B:98:0x0384, B:75:0x02b9, B:74:0x02b3, B:70:0x02a0), top: B:161:0x00ff, inners: #2, #9 }] */
    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m7009(java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.Boolean r27, boolean r28) {
        /*
            Method dump skipped, instruction units count: 1330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7009(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, boolean):int");
    }

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    public static void m7010() {
        File file = new File(C3069.f9235 + "/dexopt-wrapper");
        String str = Build.CPU_ABI;
        int i = str.toLowerCase().trim().equals("x86") ? R.raw.dexoptx86 : str.toUpperCase().trim().equals("MIPS") ? R.raw.dexoptmips : R.raw.dexopt;
        if (file.exists() && file.length() == m7118(i)) {
            m7242("chmod 777 " + C3069.f9235 + "/dexopt-wrapper");
            m7242("chown 0.0 " + C3069.f9235 + "/dexopt-wrapper");
            m7242("chmod 0:0 " + C3069.f9235 + "/dexopt-wrapper");
            return;
        }
        try {
            m7120(i, new File(C3069.f9235 + "/dexopt-wrapper"));
        } catch (Exception unused) {
        }
        try {
            m7153(new File(C3069.f9235 + "/dexopt-wrapper"), 511);
        } catch (Exception e) {
            C3069.m8102(e);
            e.printStackTrace();
        }
        m7242("chmod 777 " + C3069.f9235 + "/dexopt-wrapper");
        m7242("chown 0.0 " + C3069.f9235 + "/dexopt-wrapper");
        m7242("chmod 0:0 " + C3069.f9235 + "/dexopt-wrapper");
    }

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    public static void m7011(String str, Runnable runnable, Runnable runnable2) {
        Thread thread = new Thread(new RunnableC2621(str, runnable2, runnable));
        thread.setPriority(10);
        thread.start();
    }

    /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
    public static void m7012(ArrayList<C2719> arrayList, Runnable runnable, Runnable runnable2) {
        Thread thread = new Thread(new RunnableC2617(arrayList, runnable2, runnable));
        thread.setPriority(10);
        thread.start();
    }

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    public static float m7013(float f) {
        return f / C3069.m8089().getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    public static Bitmap m7014(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    public static boolean m7015(String str) {
        if (new File(str).exists() && new File(str).canRead()) {
            return true;
        }
        if (C3069.f9268 && !C3069.f9309.booleanValue()) {
            if (new C2604("").m7366(C3069.f9269 + C1777.class.getName() + " '" + str + "'").contains("file found!")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    public static void m7016() {
        boolean zBooleanValue = C3069.f9309.booleanValue();
        C3069.f9309 = Boolean.FALSE;
        if (zBooleanValue) {
            System.exit(0);
        }
    }

    /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
    public static void m7017() {
        if (!C3069.f9309.booleanValue()) {
            C3069.m8102("LuckyPatcher: exit root.");
            try {
                DataOutputStream dataOutputStream = C3069.f9292;
                if (dataOutputStream != null) {
                    dataOutputStream.writeBytes("exit\n");
                }
            } catch (IOException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                Process process = C3069.f9290;
                if (process != null) {
                    process.destroy();
                }
                try {
                    DataOutputStream dataOutputStream2 = C3069.f9292;
                    if (dataOutputStream2 != null) {
                        dataOutputStream2.close();
                    }
                } catch (IOException unused) {
                }
                try {
                    DataInputStream dataInputStream = C3069.f9291;
                    if (dataInputStream != null) {
                        dataInputStream.close();
                    }
                } catch (IOException unused2) {
                }
                try {
                    DataInputStream dataInputStream2 = C3069.f9293;
                    if (dataInputStream2 != null) {
                        dataInputStream2.close();
                    }
                } catch (IOException unused3) {
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            C3069.f9290 = null;
            C3069.f9292 = null;
            C3069.f9291 = null;
            C3069.f9293 = null;
        }
        C3069.f9294.release();
    }

    /* JADX INFO: renamed from: ʼᴵ, reason: contains not printable characters */
    public static void m7018() {
        File[] fileArr = new File[1];
        C3651.m8338(fileArr, new RunnableC2667(fileArr), null);
    }

    /* JADX INFO: renamed from: ʼᵎ, reason: contains not printable characters */
    public static Intent m7019() {
        Intent[] intentArr = {new Intent().setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity")), new Intent().setComponent(new ComponentName("com.letv.android.letvsafe", "com.letv.android.letvsafe.AutobootManageActivity")), new Intent().setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.optimize.process.ProtectActivity")), new Intent().setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.appcontrol.activity.StartupAppControlActivity")), new Intent().setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.startup.StartupAppListActivity")), new Intent().setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.startupapp.StartupAppListActivity")), new Intent().setComponent(new ComponentName("com.oppo.safe", "com.oppo.safe.permission.startup.StartupAppListActivity")), new Intent().setComponent(new ComponentName("com.iqoo.secure", "com.iqoo.secure.ui.phoneoptimize.AddWhiteListActivity")), new Intent().setComponent(new ComponentName("com.iqoo.secure", "com.iqoo.secure.ui.phoneoptimize.BgStartUpManager")), new Intent().setComponent(new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.BgStartUpManagerActivity")), new Intent().setComponent(new ComponentName("com.samsung.android.lool", "com.samsung.android.sm.ui.battery.BatteryActivity")), new Intent().setComponent(new ComponentName("com.htc.pitroad", "com.htc.pitroad.landingpage.activity.LandingPageActivity")), new Intent().setComponent(new ComponentName("com.asus.mobilemanager", "com.asus.mobilemanager.MainActivity"))};
        for (int i = 0; i < 13; i++) {
            Intent intent = intentArr[i];
            if (C3069.m8092().resolveActivity(intent, 65536) != null) {
                return intent;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʼﾞ, reason: contains not printable characters */
    private static C3067 m7020(String str) {
        m7075();
        try {
            ArrayList<C3067> arrayListM7086 = m7086();
            File file = new File(str);
            for (C3067 c3067 : arrayListM7086) {
                if (c3067.m8068().equals(file)) {
                    return c3067;
                }
            }
            ArrayList<C3067> arrayList = new ArrayList();
            for (C3067 c30672 : arrayListM7086) {
                if (c30672 != null && c30672.m8068() != null && !c30672.m8068().equals(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                    String[] strArrSplit = c30672.m8068().getAbsolutePath().split(InternalZipConstants.ZIP_FILE_SEPARATOR);
                    String[] strArrSplit2 = str.split(InternalZipConstants.ZIP_FILE_SEPARATOR);
                    if (strArrSplit2.length >= strArrSplit.length) {
                        boolean z = false;
                        for (int i = 1; i < strArrSplit.length; i++) {
                            if (!strArrSplit2[i].equals(strArrSplit[i])) {
                                z = true;
                            }
                        }
                        if (!z) {
                            arrayList.add(c30672);
                        }
                    }
                }
            }
            C3067 c30673 = null;
            for (C3067 c30674 : arrayList) {
                if (c30673 == null) {
                    c30673 = c30674;
                }
                if (c30673.m8068().getAbsolutePath().length() < c30674.m8068().getAbsolutePath().length()) {
                    c30673 = c30674;
                }
            }
            if (c30673 != null) {
                C3069.m8102("recursive mount " + c30673.m8068().getAbsolutePath());
            } else if (f7073) {
                C3069.m8102("magisk mounts found");
                if (str.startsWith("/system")) {
                    for (C3067 c30675 : arrayListM7086) {
                        if (c30675.m8068().getAbsolutePath().equals(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                            c30673 = c30675;
                        }
                    }
                }
            }
            return c30673;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static void m7021(LinearLayout linearLayout, Runnable runnable, Timer timer, TimerTask timerTask) {
        String str = C3069.f9219;
    }

    /* JADX INFO: renamed from: ʽʻ, reason: contains not printable characters */
    public static ApkUtils.ZipSections m7022(DataSource dataSource) throws IOException, ZipFormatException {
        Pair<ByteBuffer, Long> pairFindZipEndOfCentralDirectoryRecord = ZipUtils.findZipEndOfCentralDirectoryRecord(dataSource);
        if (pairFindZipEndOfCentralDirectoryRecord == null) {
            throw new ZipFormatException("ZIP End of Central Directory record not found");
        }
        ByteBuffer first = pairFindZipEndOfCentralDirectoryRecord.getFirst();
        long jLongValue = pairFindZipEndOfCentralDirectoryRecord.getSecond().longValue();
        first.order(ByteOrder.LITTLE_ENDIAN);
        long zipEocdCentralDirectoryOffset = ZipUtils.getZipEocdCentralDirectoryOffset(first);
        if (zipEocdCentralDirectoryOffset > jLongValue) {
            throw new ZipFormatException("ZIP Central Directory start offset out of range: " + zipEocdCentralDirectoryOffset + ". ZIP End of Central Directory offset: " + jLongValue);
        }
        long zipEocdCentralDirectorySizeBytes = ZipUtils.getZipEocdCentralDirectorySizeBytes(first);
        long j = zipEocdCentralDirectoryOffset + zipEocdCentralDirectorySizeBytes;
        if (j <= jLongValue) {
            return new ApkUtils.ZipSections(zipEocdCentralDirectoryOffset, zipEocdCentralDirectorySizeBytes, ZipUtils.getZipEocdCentralDirectoryTotalRecordCount(first), jLongValue, first);
        }
        throw new ZipFormatException("ZIP Central Directory overlaps with End of Central Directory. CD end: " + j + ", EoCD start: " + jLongValue);
    }

    /* JADX INFO: renamed from: ʽʼ, reason: contains not printable characters */
    public static long m7023() {
        CRC32 crc32 = new CRC32();
        if (C3069.f9309.booleanValue()) {
            return C3069.f9310;
        }
        try {
            crc32.update((Build.FINGERPRINT + Build.DEVICE + Build.MODEL + Build.BRAND + Build.PRODUCT + Build.MANUFACTURER + Build.HARDWARE).getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return crc32.getValue();
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public static boolean m7024() {
        return System.getenv("BOOTCLASSPATH").contains("knoxsdk");
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0448 A[Catch: Exception -> 0x022f, TryCatch #0 {Exception -> 0x022f, blocks: (B:79:0x01b9, B:82:0x01cb, B:84:0x0228, B:159:0x0434, B:161:0x043a, B:163:0x0448, B:165:0x0457, B:167:0x0462, B:177:0x04e3, B:186:0x0541, B:190:0x054a, B:199:0x05aa, B:203:0x05b3, B:212:0x0613, B:214:0x0618, B:225:0x067c, B:226:0x067f, B:172:0x04d8, B:164:0x044d, B:158:0x0431, B:88:0x0232, B:191:0x054f, B:192:0x0553, B:194:0x0559, B:196:0x057f, B:215:0x061d, B:216:0x0621, B:218:0x0627, B:220:0x064d, B:204:0x05b8, B:205:0x05bc, B:207:0x05c2, B:209:0x05e8, B:178:0x04e6, B:179:0x04ea, B:181:0x04f0, B:183:0x0516, B:169:0x0483, B:90:0x0237, B:92:0x023d, B:94:0x0252, B:95:0x025c, B:97:0x0260, B:99:0x0265, B:101:0x0271, B:104:0x0284, B:106:0x0291, B:109:0x02a0, B:111:0x02ab, B:113:0x02b6, B:114:0x02ba, B:116:0x02c0, B:118:0x02d2, B:120:0x02ef, B:122:0x031b, B:125:0x032d, B:127:0x0337, B:129:0x0353, B:130:0x0358, B:132:0x035b, B:134:0x035f, B:136:0x0374, B:137:0x0378, B:139:0x037e, B:141:0x038e, B:143:0x03b0, B:144:0x03d9, B:147:0x03f1, B:152:0x0408), top: B:235:0x01b9, outer: #9, inners: #2, #3, #5, #6, #11, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x044d A[Catch: Exception -> 0x022f, TryCatch #0 {Exception -> 0x022f, blocks: (B:79:0x01b9, B:82:0x01cb, B:84:0x0228, B:159:0x0434, B:161:0x043a, B:163:0x0448, B:165:0x0457, B:167:0x0462, B:177:0x04e3, B:186:0x0541, B:190:0x054a, B:199:0x05aa, B:203:0x05b3, B:212:0x0613, B:214:0x0618, B:225:0x067c, B:226:0x067f, B:172:0x04d8, B:164:0x044d, B:158:0x0431, B:88:0x0232, B:191:0x054f, B:192:0x0553, B:194:0x0559, B:196:0x057f, B:215:0x061d, B:216:0x0621, B:218:0x0627, B:220:0x064d, B:204:0x05b8, B:205:0x05bc, B:207:0x05c2, B:209:0x05e8, B:178:0x04e6, B:179:0x04ea, B:181:0x04f0, B:183:0x0516, B:169:0x0483, B:90:0x0237, B:92:0x023d, B:94:0x0252, B:95:0x025c, B:97:0x0260, B:99:0x0265, B:101:0x0271, B:104:0x0284, B:106:0x0291, B:109:0x02a0, B:111:0x02ab, B:113:0x02b6, B:114:0x02ba, B:116:0x02c0, B:118:0x02d2, B:120:0x02ef, B:122:0x031b, B:125:0x032d, B:127:0x0337, B:129:0x0353, B:130:0x0358, B:132:0x035b, B:134:0x035f, B:136:0x0374, B:137:0x0378, B:139:0x037e, B:141:0x038e, B:143:0x03b0, B:144:0x03d9, B:147:0x03f1, B:152:0x0408), top: B:235:0x01b9, outer: #9, inners: #2, #3, #5, #6, #11, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0462 A[Catch: Exception -> 0x022f, TRY_LEAVE, TryCatch #0 {Exception -> 0x022f, blocks: (B:79:0x01b9, B:82:0x01cb, B:84:0x0228, B:159:0x0434, B:161:0x043a, B:163:0x0448, B:165:0x0457, B:167:0x0462, B:177:0x04e3, B:186:0x0541, B:190:0x054a, B:199:0x05aa, B:203:0x05b3, B:212:0x0613, B:214:0x0618, B:225:0x067c, B:226:0x067f, B:172:0x04d8, B:164:0x044d, B:158:0x0431, B:88:0x0232, B:191:0x054f, B:192:0x0553, B:194:0x0559, B:196:0x057f, B:215:0x061d, B:216:0x0621, B:218:0x0627, B:220:0x064d, B:204:0x05b8, B:205:0x05bc, B:207:0x05c2, B:209:0x05e8, B:178:0x04e6, B:179:0x04ea, B:181:0x04f0, B:183:0x0516, B:169:0x0483, B:90:0x0237, B:92:0x023d, B:94:0x0252, B:95:0x025c, B:97:0x0260, B:99:0x0265, B:101:0x0271, B:104:0x0284, B:106:0x0291, B:109:0x02a0, B:111:0x02ab, B:113:0x02b6, B:114:0x02ba, B:116:0x02c0, B:118:0x02d2, B:120:0x02ef, B:122:0x031b, B:125:0x032d, B:127:0x0337, B:129:0x0353, B:130:0x0358, B:132:0x035b, B:134:0x035f, B:136:0x0374, B:137:0x0378, B:139:0x037e, B:141:0x038e, B:143:0x03b0, B:144:0x03d9, B:147:0x03f1, B:152:0x0408), top: B:235:0x01b9, outer: #9, inners: #2, #3, #5, #6, #11, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ae A[Catch: Exception -> 0x00fe, TryCatch #9 {Exception -> 0x00fe, blocks: (B:9:0x0044, B:78:0x01b1, B:228:0x0683, B:45:0x00fa, B:49:0x0103, B:50:0x0106, B:77:0x01ae, B:75:0x01a9, B:79:0x01b9, B:82:0x01cb, B:84:0x0228, B:159:0x0434, B:161:0x043a, B:163:0x0448, B:165:0x0457, B:167:0x0462, B:177:0x04e3, B:186:0x0541, B:190:0x054a, B:199:0x05aa, B:203:0x05b3, B:212:0x0613, B:214:0x0618, B:225:0x067c, B:226:0x067f, B:172:0x04d8, B:164:0x044d, B:158:0x0431, B:88:0x0232, B:191:0x054f, B:192:0x0553, B:194:0x0559, B:196:0x057f, B:215:0x061d, B:216:0x0621, B:218:0x0627, B:220:0x064d, B:204:0x05b8, B:205:0x05bc, B:207:0x05c2, B:209:0x05e8, B:178:0x04e6, B:179:0x04ea, B:181:0x04f0, B:183:0x0516, B:169:0x0483, B:90:0x0237, B:92:0x023d, B:94:0x0252, B:95:0x025c, B:97:0x0260, B:99:0x0265, B:101:0x0271, B:104:0x0284, B:106:0x0291, B:109:0x02a0, B:111:0x02ab, B:113:0x02b6, B:114:0x02ba, B:116:0x02c0, B:118:0x02d2, B:120:0x02ef, B:122:0x031b, B:125:0x032d, B:127:0x0337, B:129:0x0353, B:130:0x0358, B:132:0x035b, B:134:0x035f, B:136:0x0374, B:137:0x0378, B:139:0x037e, B:141:0x038e, B:143:0x03b0, B:144:0x03d9, B:147:0x03f1, B:152:0x0408), top: B:252:0x0044, outer: #1, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cb A[Catch: Exception -> 0x022f, TRY_ENTER, TryCatch #0 {Exception -> 0x022f, blocks: (B:79:0x01b9, B:82:0x01cb, B:84:0x0228, B:159:0x0434, B:161:0x043a, B:163:0x0448, B:165:0x0457, B:167:0x0462, B:177:0x04e3, B:186:0x0541, B:190:0x054a, B:199:0x05aa, B:203:0x05b3, B:212:0x0613, B:214:0x0618, B:225:0x067c, B:226:0x067f, B:172:0x04d8, B:164:0x044d, B:158:0x0431, B:88:0x0232, B:191:0x054f, B:192:0x0553, B:194:0x0559, B:196:0x057f, B:215:0x061d, B:216:0x0621, B:218:0x0627, B:220:0x064d, B:204:0x05b8, B:205:0x05bc, B:207:0x05c2, B:209:0x05e8, B:178:0x04e6, B:179:0x04ea, B:181:0x04f0, B:183:0x0516, B:169:0x0483, B:90:0x0237, B:92:0x023d, B:94:0x0252, B:95:0x025c, B:97:0x0260, B:99:0x0265, B:101:0x0271, B:104:0x0284, B:106:0x0291, B:109:0x02a0, B:111:0x02ab, B:113:0x02b6, B:114:0x02ba, B:116:0x02c0, B:118:0x02d2, B:120:0x02ef, B:122:0x031b, B:125:0x032d, B:127:0x0337, B:129:0x0353, B:130:0x0358, B:132:0x035b, B:134:0x035f, B:136:0x0374, B:137:0x0378, B:139:0x037e, B:141:0x038e, B:143:0x03b0, B:144:0x03d9, B:147:0x03f1, B:152:0x0408), top: B:235:0x01b9, outer: #9, inners: #2, #3, #5, #6, #11, #15 }] */
    /* JADX INFO: renamed from: ʽʾ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m7025(java.io.File r25, java.util.ArrayList<java.io.File> r26, java.lang.String r27, java.lang.String r28, boolean r29) {
        /*
            Method dump skipped, instruction units count: 1680
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7025(java.io.File, java.util.ArrayList, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX INFO: renamed from: ʽˈ, reason: contains not printable characters */
    public static void m7026(String str) {
        String[] strArr;
        int i;
        String[] strArr2;
        C3069.m8102("fix selinux lp " + str);
        if (C3069.f9309.booleanValue()) {
            String[] strArr3 = {"ls", "-dZ", "/data/media"};
            String[] strArr4 = {"ls", "-dZ", "/data"};
            String[] strArr5 = {"ls", "-dZ", "/data/local/tmp"};
            if (new File("/system/bin/toybox").exists()) {
                C3069.m8102("use toybox");
                strArr2 = new String[]{"toybox", "ls", "-dZ", "/data/media"};
                i = 3;
                strArr4 = new String[]{"toybox", "ls", "-dZ", "/data"};
            } else {
                i = 3;
                strArr2 = strArr3;
            }
            String strM7233 = m7233(strArr2);
            String strM72332 = m7233(strArr4);
            String strM72333 = m7233(strArr5);
            String[] strArr6 = new String[i];
            strArr6[0] = "restorecon";
            strArr6[1] = "-v";
            strArr6[2] = str;
            m7243(strArr6);
            String[] strArr7 = new String[i];
            strArr7[0] = "chmod";
            strArr7[1] = "777";
            strArr7[2] = str;
            m7243(strArr7);
            if (!str.startsWith("/data/ru")) {
                strM72332 = "";
            }
            if (!str.startsWith("/data/data/")) {
                strM7233 = strM72332;
            }
            String str2 = str.startsWith("/data/local/tmp") ? strM72333 : strM7233;
            if (str2 == null || str2.equals("")) {
                String str3 = str.startsWith("/data/misc/") ? "u:object_r:magisk_file:s0" : str.startsWith("/data/local/tmp") ? "u:object_r:shell_data_file:s0" : str.startsWith("/data/data/") ? "u:object_r:media_rw_data_file:s0" : str.startsWith("/data/ru") ? "u:object_r:system_data_file:s0" : str2;
                C3069.m8102("manual:" + str3);
                m7243("chcon", str3, str);
                return;
            }
            String[] strArrSplit = str2.split("\\s+");
            if (strArrSplit.length > 4 && !strArrSplit[0].contains(":") && !strArrSplit[3].contains(":")) {
                C3069.m8102("0:" + strArrSplit[0]);
                C3069.m8102("1:" + strArrSplit[1]);
                C3069.m8102("2:" + strArrSplit[2]);
                C3069.m8102("3:" + strArrSplit[3]);
                C3069.m8102(str2);
            }
            if (strArrSplit.length > 1) {
                if (strArrSplit[0].contains(":")) {
                    C3069.m8102(strArrSplit[0]);
                    m7243("chcon", strArrSplit[0].trim(), str);
                    return;
                } else {
                    if (strArrSplit.length <= 4 || !strArrSplit[3].contains(":")) {
                        return;
                    }
                    C3069.m8102(strArrSplit[3]);
                    m7243("chcon", strArrSplit[3].trim(), str);
                    return;
                }
            }
            return;
        }
        if (C3069.f9268) {
            String[] strArr8 = {"ls", "-dZ", "/data/media"};
            String[] strArr9 = {"ls", "-dZ", "/data"};
            String[] strArr10 = {"ls", "-dZ", "/data/local/tmp"};
            if (new File("/system/bin/toybox").exists()) {
                C3069.m8102("use toybox");
                strArr = new String[]{"toybox", "ls", "-dZ", "/data/media"};
                strArr9 = new String[]{"toybox", "ls", "-dZ", "/data"};
            } else {
                strArr = strArr8;
            }
            String strM72334 = m7233(strArr);
            String strM72335 = m7233(strArr9);
            String strM72336 = m7233(strArr10);
            m7242("restorecon -v " + str);
            m7242("chmod 777 " + str);
            if (!str.startsWith("/data/ru")) {
                strM72335 = "";
            }
            String str4 = str.startsWith("/data/data/") ? strM72334 : strM72335;
            if (!str.startsWith("/data/local/tmp")) {
                strM72336 = str4;
            }
            if (strM72336 == null || strM72336.equals("")) {
                String str5 = str.startsWith("/data/misc/") ? "u:object_r:magisk_file:s0" : str.startsWith("/data/local/tmp") ? "u:object_r:shell_data_file:s0" : str.startsWith("/data/data/") ? "u:object_r:media_rw_data_file:s0" : str.startsWith("/data/ru") ? "u:object_r:system_data_file:s0" : strM72336;
                C3069.m8102("manual:" + str5);
                m7242("chcon " + str5 + " " + str);
                return;
            }
            String[] strArrSplit2 = strM72336.split("\\s+");
            if (strArrSplit2.length > 4 && !strArrSplit2[0].contains(":") && !strArrSplit2[3].contains(":")) {
                C3069.m8102("0:" + strArrSplit2[0]);
                C3069.m8102("1:" + strArrSplit2[1]);
                C3069.m8102("2:" + strArrSplit2[2]);
                C3069.m8102("3:" + strArrSplit2[3]);
                C3069.m8102(strM72336);
            }
            if (strArrSplit2.length > 1) {
                if (strArrSplit2[0].contains(":")) {
                    C3069.m8102(strArrSplit2[0]);
                    m7242("chcon " + strArrSplit2[0].trim() + " " + str);
                    return;
                }
                if (strArrSplit2.length <= 4 || !strArrSplit2[3].contains(":")) {
                    return;
                }
                C3069.m8102(strArrSplit2[3]);
                m7242("chcon " + strArrSplit2[3].trim() + " " + str);
            }
        }
    }

    /* JADX INFO: renamed from: ʽˉ, reason: contains not printable characters */
    public static void m7027(File file, boolean z) {
        m7075();
        try {
            if (C3069.f9309.booleanValue()) {
                m7233("chmod", "777", file.getAbsolutePath());
            }
            if (!z) {
                m7334(file);
            }
            m7330(file);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(2:122|70)|(4:72|(13:73|(3:75|110|76)(1:133)|77|78|84|128|85|(0)|(0)|96|100|102|138)|79|80)|81|128|85|(0)|(0)|96|100|102|138) */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0249, code lost:
    
        p085.C3069.m8102("zeTime:" + r4.getTime());
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0269, code lost:
    
        r9 = (int) m7195(r4.getTime());
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0364, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0366, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x03a9, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x03ad, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02bb A[Catch: Exception -> 0x0362, IOException -> 0x0364, FileNotFoundException -> 0x0366, TryCatch #13 {FileNotFoundException -> 0x0366, IOException -> 0x0364, blocks: (B:85:0x029e, B:87:0x02bb, B:95:0x036a, B:96:0x03a5), top: B:128:0x029e, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x036a A[Catch: Exception -> 0x0362, IOException -> 0x0364, FileNotFoundException -> 0x0366, TryCatch #13 {FileNotFoundException -> 0x0366, IOException -> 0x0364, blocks: (B:85:0x029e, B:87:0x02bb, B:95:0x036a, B:96:0x03a5), top: B:128:0x029e, outer: #12 }] */
    /* JADX INFO: renamed from: ʽˊ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m7028(java.io.File r27, java.lang.String r28) {
        /*
            Method dump skipped, instruction units count: 990
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7028(java.io.File, java.lang.String):void");
    }

    /* JADX INFO: renamed from: ʽˋ, reason: contains not printable characters */
    public static boolean m7029(File file, File file2, String str) {
        String strM7096;
        String absolutePath;
        try {
            strM7096 = m7096(file);
            while (true) {
                file2 = m7063(file2);
                if (file2.getAbsolutePath().equals(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                    absolutePath = "";
                    break;
                }
                File file3 = new File(file2.getAbsolutePath() + "/etc/permissions");
                if (file3.exists()) {
                    C3069.m8102("found dir for allow permissions:" + file3.getAbsolutePath());
                    absolutePath = file3.getAbsolutePath();
                    break;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (absolutePath.equals("")) {
            C3069.m8102("Not found dir for allow permissions.");
            return false;
        }
        File file4 = new File(str + absolutePath + "/privapp_whitelist_" + strM7096 + ".xml");
        m7226(file4.getAbsolutePath(), "RW");
        File fileM7063 = m7063(file4);
        if (!fileM7063.exists()) {
            fileM7063.mkdirs();
        }
        ArrayList<String> arrayListM7104 = m7104(file);
        ArrayList<String> arrayListM7066 = m7066(file);
        Document documentNewDocument = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        documentNewDocument.appendChild(documentNewDocument.createTextNode("\n"));
        Element elementCreateElement = documentNewDocument.createElement("permissions");
        documentNewDocument.appendChild(elementCreateElement);
        documentNewDocument.normalize();
        Element elementCreateElement2 = documentNewDocument.createElement("privapp-permissions");
        Attr attrCreateAttribute = documentNewDocument.createAttribute("package");
        attrCreateAttribute.setValue(strM7096);
        elementCreateElement2.setAttributeNode(attrCreateAttribute);
        elementCreateElement.appendChild(elementCreateElement2);
        elementCreateElement.normalize();
        Iterator<String> it = arrayListM7104.iterator();
        while (it.hasNext()) {
            elementCreateElement2.appendChild(m6999(documentNewDocument, it.next()));
            elementCreateElement2.normalize();
        }
        Iterator<String> it2 = arrayListM7066.iterator();
        while (it2.hasNext()) {
            elementCreateElement2.appendChild(m6994(documentNewDocument, it2.next()));
            elementCreateElement2.normalize();
        }
        documentNewDocument.normalizeDocument();
        Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
        DOMSource dOMSource = new DOMSource(documentNewDocument);
        if (file4.exists()) {
            file4.delete();
        }
        StreamResult streamResult = new StreamResult(file4.getAbsolutePath());
        transformerNewTransformer.setOutputProperty("indent", "yes");
        transformerNewTransformer.transform(dOMSource, streamResult);
        m7243("chmod", "755", file4.getAbsolutePath());
        m7243("chown", "0:0", file4.getAbsolutePath());
        m7243("chown", "0.0", file4.getAbsolutePath());
        return true;
    }

    /* JADX INFO: renamed from: ʽˎ, reason: contains not printable characters */
    public static int m7030(int i, int i2) {
        return new Random().nextInt(i2 - i) + i;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0193  */
    /* JADX INFO: renamed from: ʽˏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList<p040.C2715> m7031(java.lang.String r22, java.util.ArrayList<p040.C2715> r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7031(java.lang.String, java.util.ArrayList, boolean, boolean):java.util.ArrayList");
    }

    /* JADX INFO: renamed from: ʽˑ, reason: contains not printable characters */
    public static String m7032(Context context, String str) {
        NodeList elementsByTagName;
        int i;
        m7075();
        if (C3069.f9284 < 26) {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        }
        File file = new File("/data/system/users/" + ("" + (Process.myUid() / 100000)) + "/settings_ssaid.xml");
        try {
            try {
                m7242("chmod 0777 " + file.getAbsolutePath());
                C3069.m8102(new C2604("").m7366(C3069.f9269 + C1686.class.getName() + " " + file.getAbsolutePath() + " " + context.getDir("packages", 0).getAbsolutePath() + "/settings_ssaid.xml"));
                StringBuilder sb = new StringBuilder();
                sb.append(context.getDir("packages", 0).getAbsolutePath());
                sb.append("/settings_ssaid.xml");
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(context.getDir("packages", 0).getAbsolutePath());
                sb2.append("/settings_ssaid.xml");
                m7254(sb2.toString());
                elementsByTagName = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new FileInputStream(string)).getElementsByTagName("setting");
            } catch (DOMException unused) {
                m7242("chmod 0777 " + file.getAbsolutePath());
                C3069.m8102(new C2604("").m7366(C3069.f9269 + C1686.class.getName() + " " + file.getAbsolutePath() + " " + context.getDir("packages", 0).getAbsolutePath() + "/settings_ssaid.xml"));
                StringBuilder sb3 = new StringBuilder();
                sb3.append(context.getDir("packages", 0).getAbsolutePath());
                sb3.append("/settings_ssaid.xml");
                String string2 = sb3.toString();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(context.getDir("packages", 0).getAbsolutePath());
                sb4.append("/settings_ssaid.xml");
                m7254(sb4.toString());
                XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                xmlPullParserFactoryNewInstance.setNamespaceAware(true);
                XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
                xmlPullParserNewPullParser.setInput(new FileReader(string2));
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                    if (eventType == 0) {
                        System.out.println("Start document");
                    } else {
                        if (eventType == 2) {
                            try {
                                if (xmlPullParserNewPullParser.getName().toLowerCase().equals("setting")) {
                                    try {
                                        if (m7155(xmlPullParserNewPullParser, "package").equals(str)) {
                                            return m7155(xmlPullParserNewPullParser, "value");
                                        }
                                        continue;
                                    } catch (Throwable th) {
                                        th = th;
                                        th.printStackTrace();
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else if (eventType == 3) {
                            System.out.println("End tag " + xmlPullParserNewPullParser.getName());
                        } else if (eventType == 4) {
                            System.out.println("Text " + xmlPullParserNewPullParser.getText());
                        }
                    }
                }
                System.out.println("End document");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        for (i = 0; i < elementsByTagName.getLength(); i++) {
            elementsByTagName.item(i);
            Element element = (Element) elementsByTagName.item(i);
            C3069.m8102(element.getAttribute("package"));
            if (element.getAttribute("package").equals(C3069.f9238.f10070)) {
                return element.getAttribute("value");
            }
            C3069.m8102("Android_ID is empty.");
            return "";
        }
        C3069.m8102("Android_ID is empty.");
        return "";
    }

    /* JADX INFO: renamed from: ʽי, reason: contains not printable characters */
    public static ByteBuffer m7033(DataSource dataSource) throws IOException, ApkFormatException {
        CentralDirectoryRecord next;
        m7075();
        try {
            ApkUtils.ZipSections zipSectionsM7022 = m7022(dataSource);
            Iterator<CentralDirectoryRecord> it = V1SchemeVerifier.parseZipCentralDirectory(dataSource, zipSectionsM7022).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (ApkUtils.ANDROID_MANIFEST_ZIP_ENTRY_NAME.equals(next.getName())) {
                    break;
                }
            }
            if (next == null) {
                throw new ApkFormatException("Missing AndroidManifest.xml");
            }
            DataSource dataSourceSlice = dataSource.slice(0L, zipSectionsM7022.getZipCentralDirectoryOffset());
            try {
                return ByteBuffer.wrap(LocalFileRecord.getUncompressedData(dataSourceSlice, next, dataSourceSlice.size()));
            } catch (ZipFormatException e) {
                throw new ApkFormatException("Failed to read AndroidManifest.xml", e);
            }
        } catch (ZipFormatException e2) {
            throw new ApkFormatException("Not a valid ZIP archive", e2);
        }
    }

    /* JADX INFO: renamed from: ʽـ, reason: contains not printable characters */
    public static String m7034() {
        switch (C3069.f9284) {
            case 9:
                return "Android 2.3";
            case 10:
                return "Android 2.3.3";
            case 11:
                return "Android 3";
            case 12:
                return "Android 3.1";
            case 13:
                return "Android 3.2";
            case 14:
                return "Android 4.0";
            case 15:
                return "Android 4.0.3";
            case 16:
                return "Android 4.1";
            case 17:
                return "Android 4.2";
            case 18:
                return "Android 4.3";
            case 19:
                return "Android 4.4";
            case 20:
                return "Android 4.4W";
            case 21:
                return "Android 5.0";
            case 22:
                return "Android 5.1";
            case 23:
                return "Android 6.0";
            case 24:
                return "Android 7.0";
            case 25:
                return "Android 7.1";
            case 26:
                return "Android 8.0";
            case 27:
                return "Android 8.1";
            case 28:
                return "Android 9";
            case 29:
                return "Android 10";
            default:
                return "Android (api " + C3069.f9284 + ")";
        }
    }

    /* JADX INFO: renamed from: ʽٴ, reason: contains not printable characters */
    public static String m7035() {
        String string = Process.myUserHandle().toString();
        String strSubstring = string.substring(string.lastIndexOf(R.styleable.AppCompatTheme_windowFixedWidthMinor) + 1, string.lastIndexOf(R.styleable.AppCompatTheme_windowMinWidthMinor));
        C3069.m8102("android_user_id:" + strSubstring);
        return strSubstring;
    }

    /* JADX INFO: renamed from: ʽᐧ, reason: contains not printable characters */
    public static Drawable m7036(String str) {
        m7075();
        PackageManager packageManagerM8092 = C3069.m8092();
        PackageInfo packageArchiveInfo = packageManagerM8092.getPackageArchiveInfo(str, 1);
        if (packageArchiveInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        return applicationInfo.loadIcon(packageManagerM8092);
    }

    /* JADX INFO: renamed from: ʽᴵ, reason: contains not printable characters */
    public static ApplicationInfo m7037(String str) {
        m7075();
        PackageInfo packageArchiveInfo = C3069.m8092().getPackageArchiveInfo(str, 1);
        if (packageArchiveInfo != null) {
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            return applicationInfo;
        }
        try {
            ApplicationInfo applicationInfo2 = new ApplicationInfo();
            applicationInfo2.packageName = m7096(new File(str));
            return applicationInfo2;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ʽᵎ, reason: contains not printable characters */
    public static String m7038(String str) {
        m7075();
        PackageManager packageManagerM8092 = C3069.m8092();
        PackageInfo packageArchiveInfo = packageManagerM8092.getPackageArchiveInfo(str, 1);
        if (packageArchiveInfo != null) {
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            return applicationInfo.loadLabel(packageManagerM8092).toString();
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, InternalZipConstants.READ_MODE);
            AndroidBinXmlParser androidBinXmlParser = new AndroidBinXmlParser(m7033(DataSources.asDataSource(randomAccessFile)));
            for (int eventType = androidBinXmlParser.getEventType(); eventType != 2; eventType = androidBinXmlParser.next()) {
                if (eventType == 3 && androidBinXmlParser.getDepth() == 2 && "application".equals(androidBinXmlParser.getName()) && androidBinXmlParser.getNamespace().isEmpty()) {
                    C3069.m8102(androidBinXmlParser.getName());
                    for (int i = 0; i < androidBinXmlParser.getAttributeCount(); i++) {
                        if ("label".equals(androidBinXmlParser.getAttributeName(i)) && androidBinXmlParser.getNamespace().isEmpty()) {
                            C3069.m8102(Integer.valueOf(androidBinXmlParser.getAttributeValueType(i)));
                            int attributeValueType = androidBinXmlParser.getAttributeValueType(i);
                            if (attributeValueType == 1) {
                                return androidBinXmlParser.getAttributeStringValue(i);
                            }
                            if (attributeValueType == 3) {
                                C3880 c3880 = new C3880(m7122(DataSources.asDataSource(randomAccessFile)));
                                c3880.m8462();
                                C3905 c3905M8461 = c3880.m8461();
                                try {
                                    return c3905M8461.m8539(androidBinXmlParser.getAttributeIntValue(i)).get(0).m8541().mo8523(c3905M8461, null);
                                } catch (Throwable unused) {
                                    return null;
                                }
                            }
                        }
                    }
                    return null;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: renamed from: ʽᵔ, reason: contains not printable characters */
    public static PackageInfo m7039(String str, int i) {
        PackageInfo packageArchiveInfo;
        m7075();
        PackageManager packageManagerM8092 = C3069.m8092();
        try {
            C3069.m8102(str);
            packageArchiveInfo = packageManagerM8092.getPackageArchiveInfo(str, i);
        } catch (Throwable th) {
            th.printStackTrace();
            packageArchiveInfo = null;
        }
        if (packageArchiveInfo != null) {
            return packageArchiveInfo;
        }
        try {
            C3069.m8102("Alternative method get PackageInfo used");
            return m7095(new File(str));
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ʽᵢ, reason: contains not printable characters */
    public static String m7040(File file) {
        String str;
        String comment;
        try {
            comment = new ZipFile(file).getComment();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (comment != null) {
            String[] strArrSplit = comment.split("\n");
            if (strArrSplit.length < 4 || strArrSplit.length > 5) {
                throw new Exception("Bad comment!");
            }
            str = strArrSplit[0];
        } else {
            str = "";
        }
        if (!str.equals("")) {
            return str;
        }
        try {
            return m7038(m7047(file).getAbsolutePath());
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "Unknown";
        }
    }

    /* JADX INFO: renamed from: ʽⁱ, reason: contains not printable characters */
    public static String m7041(File file) throws IOException, ApkFormatException {
        RandomAccessFile randomAccessFile;
        m7075();
        try {
            randomAccessFile = new RandomAccessFile(file, InternalZipConstants.READ_MODE);
            try {
                AndroidBinXmlParser androidBinXmlParser = new AndroidBinXmlParser(m7033(DataSources.asDataSource(randomAccessFile)));
                for (int eventType = androidBinXmlParser.getEventType(); eventType != 2; eventType = androidBinXmlParser.next()) {
                    if (eventType == 3 && androidBinXmlParser.getDepth() == 2 && "application".equals(androidBinXmlParser.getName()) && androidBinXmlParser.getNamespace().isEmpty()) {
                        C3069.m8102(androidBinXmlParser.getName());
                        for (int i = 0; i < androidBinXmlParser.getAttributeCount(); i++) {
                            if ("label".equals(androidBinXmlParser.getAttributeName(i)) && androidBinXmlParser.getNamespace().isEmpty()) {
                                int attributeValueType = androidBinXmlParser.getAttributeValueType(i);
                                if (attributeValueType == 1) {
                                    String attributeStringValue = androidBinXmlParser.getAttributeStringValue(i);
                                    randomAccessFile.close();
                                    return attributeStringValue;
                                }
                                if (attributeValueType == 3) {
                                    C3880 c3880 = new C3880(m7122(DataSources.asDataSource(randomAccessFile)));
                                    c3880.m8462();
                                    C3905 c3905M8461 = c3880.m8461();
                                    String strMo8523 = c3905M8461.m8539(androidBinXmlParser.getAttributeIntValue(i)).get(0).m8541().mo8523(c3905M8461, null);
                                    randomAccessFile.close();
                                    return strMo8523;
                                }
                            }
                        }
                        randomAccessFile.close();
                        return null;
                    }
                }
            } catch (Throwable th) {
                th = th;
                try {
                    th.printStackTrace();
                    if (randomAccessFile != null) {
                    }
                    return null;
                } catch (Throwable th2) {
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
        randomAccessFile.close();
        return null;
    }

    /* JADX INFO: renamed from: ʽﹳ, reason: contains not printable characters */
    public static String m7042(File file) {
        String str;
        String comment;
        try {
            comment = new ZipFile(file).getComment();
            C3069.m8102(comment);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (comment != null) {
            String[] strArrSplit = comment.split("\n");
            if (strArrSplit.length < 4 || strArrSplit.length > 5) {
                throw new Exception("Bad comment!");
            }
            str = strArrSplit[1];
        } else {
            str = "";
        }
        return str.equals("") ? m7039(m7047(file).getAbsolutePath(), 1).packageName : str;
    }

    /* JADX INFO: renamed from: ʽﹶ, reason: contains not printable characters */
    public static String m7043(File file) {
        String str;
        String comment;
        try {
            comment = new ZipFile(file).getComment();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (comment != null) {
            String[] strArrSplit = comment.split("\n");
            if (strArrSplit.length < 4 || strArrSplit.length > 5) {
                throw new Exception("Bad comment!");
            }
            str = strArrSplit[3];
        } else {
            str = "";
        }
        if (!str.equals("")) {
            return str;
        }
        return "" + m7039(m7047(file).getAbsolutePath(), 1).versionCode;
    }

    /* JADX INFO: renamed from: ʽﾞ, reason: contains not printable characters */
    public static String m7044(File file) {
        String str;
        String comment;
        try {
            comment = new ZipFile(file).getComment();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (comment != null) {
            String[] strArrSplit = comment.split("\n");
            if (strArrSplit.length < 4 || strArrSplit.length > 5) {
                throw new Exception("Bad comment!");
            }
            str = strArrSplit[2];
        } else {
            str = "";
        }
        if (!str.equals("")) {
            return str;
        }
        return "" + m7039(m7047(file).getAbsolutePath(), 1).versionName;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static void m7045(String str) {
        String str2 = C3069.f9235 + "/inapp_zygisk_exclude/packages/";
        try {
            if (m7167()) {
                File file = new File(str2 + str);
                File file2 = new File(str2 + PkgName.getPkgName());
                File file3 = new File(str2 + ".all");
                if (file.exists()) {
                    try {
                        file.delete();
                        m7199(str);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (file.exists()) {
                        m7241(C1729.class, C3069.f9235 + "/inapp_zygisk_exclude");
                        m7002(new File(C3069.f9235 + "/inapp_zygisk_exclude/packages/"), new File(C3069.f9235 + "/inapp_zygisk_exclude/packages_selected/"), new String[]{PkgName.getPkgName()}, new String[0]);
                        try {
                            file.delete();
                            file3.createNewFile();
                            file2.delete();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            } else {
                str2 = C3069.f9235 + "/inapp_zygisk_exclude/packages_selected/";
                File file4 = new File(str2 + str);
                File file5 = new File(str2 + PkgName.getPkgName());
                File file6 = new File(str2 + ".all");
                try {
                    file4.createNewFile();
                    file5.createNewFile();
                    file6.delete();
                    m7199(str);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                if (!file4.exists()) {
                    m7241(C1729.class, C3069.f9235 + "/inapp_zygisk_exclude");
                    m7002(new File(C3069.f9235 + "/inapp_zygisk_exclude/packages/"), new File(C3069.f9235 + "/inapp_zygisk_exclude/packages_selected/"), new String[]{PkgName.getPkgName()}, new String[0]);
                    try {
                        file4.createNewFile();
                        file5.createNewFile();
                        file6.delete();
                    } catch (IOException e2) {
                        throw new RuntimeException(e2);
                    }
                }
            }
            if (m7271(C3069.f9238.f10070) && m7008(C3069.f9238, "--inline-max-code-units=0").contains("odex file created")) {
                C3069.m8088().edit().putBoolean(C3069.f9238.f10070, false).commit();
                C3069.f9237.m8286(C3069.f9238.f10070);
            }
            m7241(C1666.class, str2, m7100() + "/packages");
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ʾʻ, reason: contains not printable characters */
    public static void m7046(String str, String str2) throws IOException {
        m7075();
        new File(str2).mkdirs();
        InputStream inputStreamOpen = C3069.m8093().getAssets().open(str);
        FileOutputStream fileOutputStream = new FileOutputStream(str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + str);
        byte[] bArr = new byte[ItemType.CLASS_DATA_ITEM];
        while (true) {
            int i = inputStreamOpen.read(bArr);
            if (i == -1) {
                inputStreamOpen.close();
                fileOutputStream.flush();
                fileOutputStream.close();
                return;
            }
            fileOutputStream.write(bArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: ʾʼ, reason: contains not printable characters */
    public static File m7047(File file) {
        FileOutputStream fileOutputStream;
        File file2 = new File(m7142() + "tmp/");
        file2.mkdirs();
        try {
            ZipFile zipFile = new ZipFile(file);
            File file3 = new File(file2.getAbsolutePath() + "/base.apk");
            if (!file3.exists()) {
                for (FileHeader fileHeader : zipFile.getFileHeaders()) {
                    if (!fileHeader.getFileName().contains("split") && fileHeader.getFileName().toLowerCase().endsWith("apk")) {
                        byte[] bArr = new byte[4096];
                        ZipInputStream inputStream = zipFile.getInputStream(fileHeader);
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                            while (true) {
                                int i = inputStream.read(bArr);
                                if (i <= 0) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i);
                            }
                            if (m7038(file3.getAbsolutePath()) != null) {
                                return file3;
                            }
                        } catch (FileNotFoundException e) {
                            e.printStackTrace();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
                C3069.m8102("base.apk not found!");
                return null;
            }
            for (FileHeader fileHeader2 : zipFile.getFileHeaders()) {
                if (fileHeader2.getFileName().contains("split") || !fileHeader2.getFileName().toLowerCase().endsWith("apk") || file3.length() == fileHeader2.getUncompressedSize()) {
                    if (m7038(file3.getAbsolutePath()) == null) {
                        return null;
                    }
                    C3069.m8102("apk label:" + m7038(file3.getAbsolutePath()));
                    return file3;
                }
                byte[] bArr2 = new byte[4096];
                ZipInputStream inputStream2 = zipFile.getInputStream(fileHeader2);
                try {
                    fileOutputStream = new FileOutputStream(file3);
                } catch (FileNotFoundException e3) {
                    e3.printStackTrace();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                while (true) {
                    int i2 = inputStream2.read(bArr2);
                    if (i2 <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr2, 0, i2);
                }
                if (m7038(file3.getAbsolutePath()) != null) {
                    C3069.m8102("apk label:" + m7038(file3.getAbsolutePath()));
                    return file3;
                }
                continue;
            }
            C3069.m8102("base.apk not found!");
            return null;
        } catch (ZipException e5) {
            e5.printStackTrace();
            C3069.m8102("base.apk not found!");
            return null;
        }
        e5.printStackTrace();
        C3069.m8102("base.apk not found!");
        return null;
    }

    /* JADX INFO: renamed from: ʾʽ, reason: contains not printable characters */
    public static File m7048(ArrayList<File> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        for (File file : arrayList) {
            if (file.getName().toLowerCase().equals("base.apk")) {
                return file;
            }
        }
        for (File file2 : arrayList) {
            if (m7038(file2.getAbsolutePath()) != null) {
                return file2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public static boolean m7049() {
        PackageInfo packageInfoM7106 = m7106("com.android.vending", 0);
        if (packageInfoM7106 != null) {
            File file = new File(m7108(packageInfoM7106.applicationInfo.sourceDir, true));
            File fileM7069 = m7069(packageInfoM7106.applicationInfo.sourceDir);
            C3069.m8102(file);
            C3069.m8102(fileM7069);
            try {
                if (m7218(0, ItemType.CLASS_DATA_ITEM, file).contains("/data/tmp/11111")) {
                    return true;
                }
                if (fileM7069 != null) {
                    if (m7218(0, ItemType.CLASS_DATA_ITEM, fileM7069).contains("/data/tmp/11111")) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʾʿ, reason: contains not printable characters */
    public static String m7050(File file) {
        String str;
        String str2 = "";
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
            String[] strArr = new String[2000];
            str = "";
            boolean z = false;
            int i = 0;
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        fileInputStream.close();
                        return str;
                    }
                    strArr[0] = line;
                    if (z && (line.contains("[") || strArr[0].contains("]") || strArr[0].contains("{"))) {
                        C3069.m8102("" + str + "\n");
                        i++;
                        z = false;
                    }
                    if (z) {
                        str = str + "\n" + strArr[0];
                    }
                    if (strArr[0].toUpperCase().contains("[BEGIN]")) {
                        z = true;
                        if (i > 0) {
                            str = str + "\n-------- " + m7144(R.string.next_custom_patch) + " --------\n";
                        }
                    }
                } catch (FileNotFoundException unused) {
                    str2 = str;
                    C3069.m8102("Custom Patch not Found in\n/sdcard/LuckyPatcher/\n");
                    return str2;
                } catch (IOException e) {
                    e = e;
                    C3069.m8102("" + e);
                    return str;
                }
            }
        } catch (FileNotFoundException unused2) {
        } catch (IOException e2) {
            e = e2;
            str = "";
        }
    }

    /* JADX INFO: renamed from: ʾˆ, reason: contains not printable characters */
    public static String[] m7051() {
        String[] strArrM7131 = m7131();
        for (String str : strArrM7131) {
            File file = new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9343);
            if (file.exists() && file.canRead()) {
                try {
                    String[] strArrSplit = m7219(file).split("%chelpus%");
                    if (strArrSplit != null && strArrSplit.length > 0) {
                        for (int i = 0; i < strArrSplit.length; i++) {
                            if (i == 4) {
                                return m6982(strArrSplit[i]);
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                C3069.m8102("Lucky Patcher not found utils.");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʾˈ, reason: contains not printable characters */
    public static List<X509Certificate> m7052(byte[] bArr) {
        m7075();
        try {
            ContentInfo contentInfo = (ContentInfo) Asn1BerParser.parse(ByteBuffer.wrap(bArr), ContentInfo.class);
            if (!Pkcs7Constants.OID_SIGNED_DATA.equals(contentInfo.contentType)) {
                throw new Asn1DecodingException("Unsupported ContentInfo.contentType: " + contentInfo.contentType);
            }
            SignedData signedData = (SignedData) Asn1BerParser.parse(contentInfo.content.getEncoded(), SignedData.class);
            if (signedData.signerInfos.isEmpty()) {
                return null;
            }
            List<X509Certificate> certificates = null;
            for (SignerInfo signerInfo : signedData.signerInfos) {
                if (certificates == null) {
                    try {
                        certificates = Certificate.parseCertificates(signedData.certificates);
                    } catch (CertificateException e) {
                        e.printStackTrace();
                        return null;
                    }
                }
            }
            return certificates;
        } catch (Asn1DecodingException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX INFO: renamed from: ʾˊ, reason: contains not printable characters */
    public static SpannableString m7053(String str, int i, String str2) {
        SpannableString spannableString = new SpannableString(str);
        try {
            ?? Contains = str2.toLowerCase().contains("bold");
            if (str2.toLowerCase().contains("bold_italic")) {
                Contains = 3;
            }
            ?? r1 = Contains;
            if (str2.toLowerCase().contains("italic")) {
                r1 = 2;
            }
            spannableString.setSpan(new ForegroundColorSpan(i), 0, str.length(), 0);
            spannableString.setSpan(new StyleSpan((int) r1), 0, str.length(), 0);
            return spannableString;
        } catch (Exception e) {
            e.printStackTrace();
            if (str.length() == 0) {
                str = " ";
            }
            return new SpannableString(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX INFO: renamed from: ʾˋ, reason: contains not printable characters */
    public static SpannableString m7054(String str, String str2, String str3) {
        if (str == null) {
            str = "";
        }
        SpannableString spannableString = new SpannableString(str);
        try {
            ?? Contains = str3.toLowerCase().contains("bold");
            if (str3.toLowerCase().contains("bold_italic")) {
                Contains = 3;
            }
            ?? r2 = Contains;
            if (str3.toLowerCase().contains("italic")) {
                r2 = 2;
            }
            if (!str2.equals("")) {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(str2)), 0, str.length(), 0);
            }
            spannableString.setSpan(new StyleSpan((int) r2), 0, str.length(), 0);
            return spannableString;
        } catch (Exception e) {
            e.printStackTrace();
            if (str.length() == 0) {
                str = " ";
            }
            return new SpannableString(str);
        }
    }

    /* JADX INFO: renamed from: ʾˎ, reason: contains not printable characters */
    public static String m7055() {
        try {
            return C3069.f9231.contains("ART") ? "ART" : C3069.f9231.contains("DALVIK") ? "Dalvik" : "ART";
        } catch (Exception e) {
            e.printStackTrace();
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                try {
                    Method method = cls.getMethod("get", String.class, String.class);
                    if (method == null) {
                        return "WTF?!";
                    }
                    try {
                        String str = (String) method.invoke(cls, "persist.sys.dalvik.vm.lib", "Dalvik");
                        C3069.m8102(str);
                        return "libdvm.so".equals(str) ? "Dalvik" : "libart.so".equals(str) ? "ART" : "libartd.so".equals(str) ? "ART debug build" : str;
                    } catch (IllegalAccessException unused) {
                        return "IllegalAccessException";
                    } catch (IllegalArgumentException unused2) {
                        return "IllegalArgumentException";
                    } catch (InvocationTargetException unused3) {
                        return "InvocationTargetException";
                    }
                } catch (NoSuchMethodException unused4) {
                    return "SystemProperties.get(String key, String def) method is not found";
                }
            } catch (ClassNotFoundException e2) {
                e2.printStackTrace();
                return "Dalvik";
            } catch (Exception e3) {
                e3.printStackTrace();
                return "Dalvik";
            }
        }
    }

    /* JADX INFO: renamed from: ʾˏ, reason: contains not printable characters */
    public static ArrayList<C2710> m7056(String str) {
        ArrayList arrayList;
        int i;
        m7075();
        ArrayList<C2710> arrayList2 = new ArrayList<>();
        try {
            File[] fileArr = C3069.f9241;
            int i2 = 0;
            if (fileArr == null || fileArr.length == 0 || C3069.f9242) {
                C3069.m8098(C3069.m8089());
                try {
                    C3069.f9236 = C3069.m8088().getString("basepath", C3069.f9236);
                    File file = new File(C3069.f9236 + "/CustomPatches");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    C3069.f9241 = new File[file.listFiles().length];
                    C3069.f9241 = file.listFiles();
                    arrayList = new ArrayList();
                    arrayList.clear();
                    i = 0;
                } catch (Exception unused) {
                    C3069.m8102("Not found dir by Lucky Patcher. Custom patch not found.");
                }
                while (true) {
                    File[] fileArr2 = C3069.f9241;
                    if (i >= fileArr2.length) {
                        break;
                    }
                    if (fileArr2[i].isFile() && C3069.f9241[i].getName().endsWith(".txt")) {
                        arrayList.add(C3069.f9241[i]);
                    }
                    i++;
                    C3069.f9242 = false;
                }
                if (arrayList.size() > 0) {
                    File[] fileArr3 = new File[arrayList.size()];
                    C3069.f9241 = fileArr3;
                    C3069.f9241 = (File[]) arrayList.toArray(fileArr3);
                }
                C3069.f9242 = false;
            }
            File[] fileArr4 = C3069.f9241;
            if (fileArr4 != null && fileArr4.length > 0) {
                while (true) {
                    File[] fileArr5 = C3069.f9241;
                    if (i2 >= fileArr5.length) {
                        break;
                    }
                    String name = fileArr5[i2].getName();
                    if (name.contains("_%ALL%.txt")) {
                        if (str.contains(name.replace("_%ALL%.txt", ""))) {
                            arrayList2.add(new C2710(C3069.f9241[i2]));
                        } else if (name.contains("_%ALL%.txt") && name.contains("%ALL%_") && str.contains(name.split("%ALL%_")[1].replace("_%ALL%.txt", ""))) {
                            arrayList2.add(new C2710(C3069.f9241[i2]));
                        }
                    }
                    if (name.replace(".txt", "").endsWith(str)) {
                        arrayList2.add(new C2710(C3069.f9241[i2]));
                    }
                    i2++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: ʾˑ, reason: contains not printable characters */
    public static String m7057() {
        String str = new File("/system/bin/dalvikvm").exists() ? "/system/bin/dalvikvm" : "";
        if (new File("/system/bin/dalvikvm32").exists()) {
            str = "/system/bin/dalvikvm32";
        }
        if (new File("/apex/com.android.art/bin/dalvikvm").exists()) {
            str = "/apex/com.android.art/bin/dalvikvm";
        }
        return new File("/apex/com.android.art/bin/dalvikvm32").exists() ? "/apex/com.android.art/bin/dalvikvm32" : str;
    }

    /* JADX INFO: renamed from: ʾי, reason: contains not printable characters */
    public static String m7058(Context context) {
        return context.getFilesDir().getAbsolutePath();
    }

    /* JADX INFO: renamed from: ʾـ, reason: contains not printable characters */
    public static String m7059(String str) throws PackageManager.NameNotFoundException {
        return C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.dataDir;
    }

    /* JADX INFO: renamed from: ʾٴ, reason: contains not printable characters */
    public static void m7060(File file, ArrayList<C2728> arrayList, ArrayList<Integer> arrayList2) {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                C3069.m8102("run patchWithRestoreMethodsDex");
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file.getAbsolutePath()));
            } catch (Throwable th) {
                th = th;
            }
            try {
                for (DexBackedClassDef dexBackedClassDef : DexBackedDexFile.fromInputStream(null, bufferedInputStream).getClasses()) {
                    if (dexBackedClassDef != null) {
                        Iterator<Integer> it = arrayList2.iterator();
                        while (it.hasNext()) {
                            C2728 c2728 = arrayList.get(it.next().intValue());
                            if (c2728.f7579.equals("") || dexBackedClassDef.getType().equals(c2728.f7579)) {
                                for (DexBackedMethod dexBackedMethod : dexBackedClassDef.getMethods()) {
                                    if (dexBackedMethod != null && ((dexBackedMethod.getName().toLowerCase().contains(c2728.f7577.toLowerCase()) && !c2728.f7596) || (dexBackedMethod.getName().toLowerCase().equals(c2728.f7577.toLowerCase()) && c2728.f7596))) {
                                        if (dexBackedMethod.getReturnType().equals(c2728.f7583) || c2728.f7583.equals("")) {
                                            DexBackedMethodImplementation implementation = dexBackedMethod.getImplementation();
                                            if (implementation != null) {
                                                if (!c2728.f7581.equals("")) {
                                                    String[] strArrSplit = c2728.f7581.replaceAll("\\s+", "").split(",");
                                                    List<String> parameterTypes = dexBackedMethod.getParameterTypes();
                                                    if (strArrSplit != null && parameterTypes != null && strArrSplit.length == parameterTypes.size()) {
                                                        for (int i = 0; i < strArrSplit.length; i++) {
                                                            C3069.m8102("LP compare paramemeters:" + strArrSplit[i] + " " + parameterTypes.get(i));
                                                            if (!strArrSplit[i].equals(parameterTypes.get(i))) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                int i2 = implementation.codeOffset;
                                                int i3 = i2 + 16;
                                                int i4 = i2 + 12;
                                                PrintStream printStream = System.out;
                                                printStream.println(dexBackedMethod.getName() + " " + i3);
                                                printStream.println(dexBackedMethod.getDefiningClass());
                                                printStream.println(dexBackedMethod.getReturnType());
                                                int instructionsSize = implementation.getInstructionsSize() * 2;
                                                C3069.m8102("instr size:" + instructionsSize);
                                                C3069.m8102("patch.repByte.length:" + c2728.f7568.length);
                                                C3069.m8102("all size:" + implementation.getSizeToByte());
                                                C3069.m8102("tries count:" + implementation.getTryBlocks().size());
                                                if (implementation.getTryBlocks().size() > 0) {
                                                    instructionsSize = (implementation.getSizeToByte() / 2) * 2;
                                                    if (instructionsSize == implementation.getSizeToByte()) {
                                                        C3069.m8102("put new size up:" + (instructionsSize / 2));
                                                    } else {
                                                        C3069.m8102("put new size up:" + ((implementation.getSizeToByte() + 1) / 2));
                                                        instructionsSize = implementation.getSizeToByte() + 1;
                                                    }
                                                    c2728.f7593.add(Integer.valueOf(implementation.codeOffset + 6));
                                                    c2728.f7575.add(Integer.valueOf(i4));
                                                } else {
                                                    c2728.f7593.add(0);
                                                    c2728.f7575.add(0);
                                                }
                                                if (instructionsSize >= c2728.f7568.length) {
                                                    c2728.f7573.add(Integer.valueOf(i3));
                                                    c2728.f7571.add(Integer.valueOf(instructionsSize));
                                                    c2728.f7567 = true;
                                                } else {
                                                    c2728.f7594 = true;
                                                    C3069.m8102(dexBackedMethod.getName() + " exclude - not found space for bytes");
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream2 = bufferedInputStream;
                try {
                    th.printStackTrace();
                    if (bufferedInputStream2 != null) {
                        bufferedInputStream2.close();
                    }
                } finally {
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /* JADX INFO: renamed from: ʾᐧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m7061(java.io.File r17, p040.C2707 r18) {
        /*
            Method dump skipped, instruction units count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7061(java.io.File, ʼי.ʿ):void");
    }

    /* JADX INFO: renamed from: ʾᴵ, reason: contains not printable characters */
    public static String m7062() {
        new File("/data/local/tmp/").mkdirs();
        return "/data/local/tmp/";
    }

    /* JADX INFO: renamed from: ʾᵎ, reason: contains not printable characters */
    public static File m7063(File file) {
        String[] strArrSplit = file.toString().split(File.separator);
        String str = "";
        for (int i = 0; i < strArrSplit.length; i++) {
            if (i != strArrSplit.length - 1) {
                str = str + strArrSplit[i] + File.separator;
            }
        }
        return new File(str);
    }

    /* JADX INFO: renamed from: ʾᵔ, reason: contains not printable characters */
    public static ArrayList<File> m7064(File file) {
        File[] fileArrListFiles;
        ArrayList<File> arrayList = new ArrayList<>();
        if (file != null && file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    arrayList.add(file2);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ʾᵢ, reason: contains not printable characters */
    public static Drawable m7065(C2522 c2522, C2521 c2521) {
        Bitmap bitmapDecodeStream;
        if (c2521 != null) {
            try {
                int i = (int) ((C3069.m8093().getDisplayMetrics().density * 35.0f) + 0.5f);
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(c2522.m6716(c2521));
                } catch (Exception e) {
                    e.printStackTrace();
                    bitmapDecodeStream = null;
                }
                int width = bitmapDecodeStream.getWidth();
                int height = bitmapDecodeStream.getHeight();
                float f = i;
                Matrix matrix = new Matrix();
                matrix.postScale(f / width, f / height);
                return new BitmapDrawable(Bitmap.createBitmap(bitmapDecodeStream, 0, 0, width, height, matrix, true));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʾⁱ, reason: contains not printable characters */
    public static ArrayList<String> m7066(File file) throws IOException, ApkFormatException {
        m7075();
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, InternalZipConstants.READ_MODE);
            AndroidBinXmlParser androidBinXmlParser = new AndroidBinXmlParser(m7033(DataSources.asDataSource(randomAccessFile)));
            for (int eventType = androidBinXmlParser.getEventType(); eventType != 2; eventType = androidBinXmlParser.next()) {
                if (eventType == 3 && androidBinXmlParser.getDepth() == 2 && "uses-feature".equals(androidBinXmlParser.getName()) && androidBinXmlParser.getNamespace().isEmpty()) {
                    for (int i = 0; i < androidBinXmlParser.getAttributeCount(); i++) {
                        if ("name".equals(androidBinXmlParser.getAttributeName(i)) && androidBinXmlParser.getNamespace().isEmpty()) {
                            int attributeValueType = androidBinXmlParser.getAttributeValueType(i);
                            if (attributeValueType == 1) {
                                arrayList.add(androidBinXmlParser.getAttributeStringValue(i));
                            } else if (attributeValueType == 3) {
                                C3880 c3880 = new C3880(m7122(DataSources.asDataSource(randomAccessFile)));
                                c3880.m8462();
                                C3905 c3905M8461 = c3880.m8461();
                                arrayList.add(c3905M8461.m8539(androidBinXmlParser.getAttributeIntValue(i)).get(0).m8541().mo8523(c3905M8461, null));
                            }
                        }
                    }
                }
            }
            randomAccessFile.close();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ʾﹳ, reason: contains not printable characters */
    public static byte[] m7067(File file) throws IOException {
        m7075();
        FileChannel channel = new RandomAccessFile(file, InternalZipConstants.READ_MODE).getChannel();
        MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, (int) channel.size());
        map.position(0);
        int iLimit = map.limit() - map.position();
        if (iLimit <= 0) {
            return null;
        }
        byte[] bArr = new byte[iLimit];
        map.get(bArr);
        channel.close();
        return bArr;
    }

    /* JADX INFO: renamed from: ʾﹶ, reason: contains not printable characters */
    public static byte[] m7068(File file, int i) {
        m7075();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[i];
            fileInputStream.read(bArr);
            return bArr;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c7  */
    /* JADX INFO: renamed from: ʾﾞ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File m7069(java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 653
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7069(java.lang.String):java.io.File");
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static void m7070(String str) {
        String string = C3069.m8088().getString("uninstall_after_reboot", "");
        if (string.equals("")) {
            C3069.m8088().edit().putString("uninstall_after_reboot", str).commit();
            return;
        }
        for (String str2 : string.split(",")) {
            if (str2.equals(str)) {
                return;
            }
        }
        C3069.m8088().edit().putString("uninstall_after_reboot", string + "," + str).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0250 A[PHI: r5
  0x0250: PHI (r5v4 java.lang.String) = (r5v2 java.lang.String), (r5v8 java.lang.String), (r5v8 java.lang.String) binds: [B:85:0x026c, B:69:0x0242, B:71:0x024d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02b2  */
    /* JADX INFO: renamed from: ʿʻ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File m7071(java.lang.String r16) {
        /*
            Method dump skipped, instruction units count: 734
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7071(java.lang.String):java.io.File");
    }

    /* JADX INFO: renamed from: ʿʼ, reason: contains not printable characters */
    public static String m7072(String str) {
        int iLastIndexOf = str.lastIndexOf(".");
        return iLastIndexOf != -1 ? str.substring(iLastIndexOf + 1) : "";
    }

    /* JADX INFO: renamed from: ʿʽ, reason: contains not printable characters */
    public static String m7073(String str) {
        String[] strArrSplit = str.toString().split(File.separator);
        return strArrSplit != null ? strArrSplit[strArrSplit.length - 1] : "";
    }

    /* JADX INFO: renamed from: ʿʾ, reason: contains not printable characters */
    public static String m7074(String str) {
        String[] strArrSplit = str.split("\\.");
        String str2 = "";
        for (int i = 0; i < strArrSplit.length; i++) {
            if (i <= strArrSplit.length - 3) {
                str2 = str2 + strArrSplit[i] + ".";
            }
            if (i == strArrSplit.length - 2) {
                str2 = str2 + strArrSplit[i];
            }
        }
        return str2;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ʿˆ, reason: contains not printable characters */
    public static String m7076(Context context, Uri uri, String str) {
        String str2 = uri.toString().toLowerCase().endsWith(".apkm") ? ".apkm" : "";
        if (uri.toString().toLowerCase().endsWith(".xapk")) {
            str2 = ".xapk";
        }
        if (uri.toString().toLowerCase().endsWith(".apks")) {
            str2 = ".apks";
        }
        if (uri.toString().toLowerCase().endsWith(".lpzip")) {
            str2 = ".lpzip";
        }
        if (uri.toString().toLowerCase().endsWith(".apk")) {
            str2 = ".apk";
        }
        if (str2.equals("") && str.toLowerCase().equals("application/vnd.android.package-archive")) {
            str2 = "apk";
        }
        if (Build.VERSION.SDK_INT >= 19 && DocumentsContract.isDocumentUri(context, uri)) {
            if (m7180(uri)) {
                return Environment.getExternalStorageDirectory() + InternalZipConstants.ZIP_FILE_SEPARATOR + DocumentsContract.getDocumentId(uri).split(":")[1];
            }
            if (m7176(uri)) {
                uri = ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue());
            } else if (m7185(uri)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
                String str3 = strArrSplit[0];
                if ("image".equals(str3)) {
                    uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(str3)) {
                    uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(str3)) {
                    uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                String str4 = strArrSplit[1];
            }
        }
        C3069.m8102(uri.getScheme());
        if (!"content".equalsIgnoreCase(uri.getScheme())) {
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
            return null;
        }
        C3069.m8102("LP: content scheme analize.");
        C3069.m8102("Lucky Patcher: alternative get path from uri");
        try {
            File file = new File(C3069.f9236 + "/tmp2/forAdd." + str2);
            StringBuilder sb = new StringBuilder();
            sb.append(C3069.f9236);
            sb.append("/tmp2/");
            new File(sb.toString()).mkdirs();
            InputStream inputStreamOpenInputStream = C3069.m8089().getContentResolver().openInputStream(uri);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStreamOpenInputStream.read(bArr);
                if (i == -1) {
                    inputStreamOpenInputStream.close();
                    fileOutputStream.close();
                    C3069.m8102(file.getAbsolutePath() + " " + file.length());
                    return file.getAbsolutePath();
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ʿˈ, reason: contains not printable characters */
    public static ArrayList<File> m7077(String[] strArr, String str) {
        ArrayList<File> arrayList = new ArrayList<>();
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String strM7335 = strArr[i];
            if (!str.equals("")) {
                strM7335 = m7335(strM7335, str);
            }
            if (new File(strM7335).exists()) {
                arrayList.add(new File(strM7335));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ʿˉ, reason: contains not printable characters */
    public static void m7078(String str, File file, ArrayList<File> arrayList) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            C3069.m8102("LuckyPatcher: 0 packages found in " + file.getAbsolutePath());
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getAbsolutePath().endsWith(".apk")) {
                try {
                    if (str.equals(new C3033(C3069.m8089(), file2, false).f9136) && m7171(file2)) {
                        arrayList.add(file2);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        for (File file3 : fileArrListFiles) {
            if (file3.isDirectory()) {
                try {
                    File[] fileArrListFiles2 = file3.listFiles();
                    if (fileArrListFiles2 != null && fileArrListFiles2.length != 0) {
                        for (File file4 : fileArrListFiles2) {
                            if (file4.getAbsolutePath().endsWith(".apk")) {
                                try {
                                    if (str.equals(new C3033(C3069.m8089(), file4, false).f9136) && m7171(file4)) {
                                        arrayList.add(file4);
                                    }
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʿˊ, reason: contains not printable characters */
    public static ArrayList<File> m7079(C2705 c2705) throws Throwable {
        ArrayList<File> arrayList;
        ArrayList<File> arrayList2 = new ArrayList<>();
        ArrayList<File> arrayList3 = new ArrayList();
        String[] strArr = {"/system/framework/x86/boot.oat", "/system/framework/x86_64/boot.oat", "/system/framework/arm64/boot.oat", "/system/framework/arm/boot.oat", "/system/framework/oat/x86/boot.oat", "/system/framework/oat/x86_64/boot.oat", "/system/framework/oat/arm64/boot.oat", "/system/framework/oat/arm/boot.oat", "/system/framework/x86/apex.oat", "/system/framework/x86_64/apex.oat", "/system/framework/arm64/apex.oat", "/system/framework/arm/apex.oat", "/system/framework/oat/x86/apex.oat", "/system/framework/oat/x86_64/apex.oat", "/system/framework/oat/arm64/apex.oat", "/system/framework/oat/arm/apex.oat", "/system/apex/com.android.art/javalib/arm64/boot.oat", "/system/apex/com.android.art/javalib/arm/boot.oat", "/system/apex/com.android.art/javalib/x86/boot.oat", "/system/apex/com.android.art/javalib/x86_64/boot.oat", "/system/apex/com.android.art.release/javalib/arm64/boot.oat", "/system/apex/com.android.art.release/javalib/arm/boot.oat", "/system/apex/com.android.art.release/javalib/x86/boot.oat", "/system/apex/com.android.art.release/javalib/x86_64/boot.oat", "/system/apex/com.android.art.debug/javalib/arm64/boot.oat", "/system/apex/com.android.art.debug/javalib/arm/boot.oat", "/system/apex/com.android.art.debug/javalib/x86/boot.oat", "/system/apex/com.android.art.debug/javalib/x86_64/boot.oat", "/system/apex/com.android.runtime.release/javalib/arm64/boot.oat", "/system/apex/com.android.runtime.release/javalib/arm/boot.oat", "/system/apex/com.android.runtime.release/javalib/x86/boot.oat", "/system/apex/com.android.runtime.release/javalib/x86_64/boot.oat", "/system/apex/com.android.runtime.debug/javalib/arm64/boot.oat", "/system/apex/com.android.runtime.debug/javalib/arm/boot.oat", "/system/apex/com.android.runtime.debug/javalib/x86/boot.oat", "/system/apex/com.android.runtime.debug/javalib/x86_64/boot.oat"};
        ArrayList<File> arrayListM7077 = m7077(strArr, "");
        ArrayList<File> arrayListM70772 = m7077(strArr, "vdex");
        ArrayList<File> arrayListM70773 = m7077(strArr, "art");
        String[] strArr2 = {"/data/dalvik-cache/x86/system@framework@boot.oat", "/data/dalvik-cache/x86_64/system@framework@boot.oat", "/data/dalvik-cache/arm64/system@framework@boot.oat", "/data/dalvik-cache/arm/system@framework@boot.oat", "/data/dalvik-cache/oat/x86/system@framework@boot.oat", "/data/dalvik-cache/oat/x86_64/system@framework@boot.oat", "/data/dalvik-cache/oat/arm64/system@framework@boot.oat", "/data/dalvik-cache/oat/arm/system@framework@boot.oat", "/data/dalvik-cache/x86/system@framework@apex.oat", "/data/dalvik-cache/x86_64/system@framework@apex.oat", "/data/dalvik-cache/arm64/system@framework@apex.oat", "/data/dalvik-cache/arm/system@framework@apex.oat", "/data/dalvik-cache/oat/x86/system@framework@apex.oat", "/data/dalvik-cache/oat/x86_64/system@framework@apex.oat", "/data/dalvik-cache/oat/arm64/system@framework@apex.oat", "/data/dalvik-cache/oat/arm/system@framework@apex.oat", "/data/dalvik-cache/x86/apex@com.android.art@javalib@boot.oat", "/data/dalvik-cache/x86_64/apex@com.android.art@javalib@boot.oat", "/data/dalvik-cache/arm64/apex@com.android.art@javalib@boot.oat", "/data/dalvik-cache/arm/apex@com.android.art@javalib@boot.oat", "/data/dalvik-cache/oat/x86/apex@com.android.art@javalib@boot.oat", "/data/dalvik-cache/oat/x86_64/apex@com.android.art@javalib@boot.oat", "/data/dalvik-cache/oat/arm64/apex@com.android.art@javalib@boot.oat", "/data/dalvik-cache/oat/arm/apex@com.android.art@javalib@boot.oat", "/data/misc/apexdata/com.android.art/dalvik-cache/arm/boot.oat", "/data/misc/apexdata/com.android.art/dalvik-cache/arm64/boot.oat", "/data/misc/apexdata/com.android.art/dalvik-cache/x86/boot.oat", "/data/misc/apexdata/com.android.art/dalvik-cache/x86-64/boot.oat"};
        ArrayList<File> arrayListM70774 = m7077(strArr2, "");
        ArrayList<File> arrayListM70775 = m7077(strArr2, "vdex");
        ArrayList<File> arrayListM70776 = m7077(strArr2, "art");
        ArrayList<File> arrayListM70777 = m7077(new String[]{"/data/dalvik-cache/x86/system@framework@boot-conscrypt.oat", "/data/dalvik-cache/x86_64/system@framework@boot-conscrypt.oat", "/data/dalvik-cache/arm64/system@framework@boot-conscrypt.oat", "/data/dalvik-cache/arm/system@framework@boot-conscrypt.oat", "/data/dalvik-cache/oat/x86/system@framework@boot-conscrypt.oat", "/data/dalvik-cache/oat/x86_64/system@framework@boot-conscrypt.oat", "/data/dalvik-cache/oat/arm64/system@framework@boot-conscrypt.oat", "/data/dalvik-cache/oat/arm/system@framework@boot-conscrypt.oat", "/data/dalvik-cache/x86/apex@com.android.conscrypt@javalib@boot-conscrypt.oat", "/data/dalvik-cache/x86_64/apex@com.android.conscrypt@javalib@boot-conscrypt.oat", "/data/dalvik-cache/arm64/apex@com.android.conscrypt@javalib@boot-conscrypt.oat", "/data/dalvik-cache/arm/apex@com.android.conscrypt@javalib@boot-conscrypt.oat", "/data/dalvik-cache/oat/x86/apex@com.android.conscrypt@javalib@boot-conscrypt.oat", "/data/dalvik-cache/oat/x86_64/apex@com.android.conscrypt@javalib@boot-conscrypt.oat", "/data/dalvik-cache/oat/arm64/apex@com.android.conscrypt@javalib@boot-conscrypt.oat", "/data/dalvik-cache/oat/arm/apex@com.android.conscrypt@javalib@boot-conscrypt.oat"}, "");
        ArrayList<File> arrayListM70778 = m7077(new String[]{"/system/framework/x86/boot-conscrypt.oat", "/system/framework/x86_64/boot-conscrypt.oat", "/system/framework/arm64/boot-conscrypt.oat", "/system/framework/arm/boot-conscrypt.oat", "/system/framework/oat/x86/boot-conscrypt.oat", "/system/framework/oat/x86_64/boot-conscrypt.oat", "/system/framework/oat/arm64/boot-conscrypt.oat", "/system/framework/oat/arm/boot-conscrypt.oat", "/system/apex/com.android.conscrypt/javalib/arm64/boot-conscrypt.oat", "/system/apex/com.android.conscrypt/javalib/arm/boot-conscrypt.oat", "/system/apex/com.android.conscrypt/javalib/x86/boot-conscrypt.oat", "/system/apex/com.android.conscrypt/javalib/x86_64/boot-conscrypt.oat"}, "");
        ArrayList<File> arrayListM70779 = m7077(new String[]{"/system/framework/conscrypt.jar", "/system/apex/com.android.conscrypt/javalib/conscrypt.jar"}, "");
        ArrayList<File> arrayListM707710 = m7077(new String[]{"/system/framework/x86/boot-core-oj.oat", "/system/framework/x86_64/boot-core-oj.oat", "/system/framework/arm64/boot-core-oj.oat", "/system/framework/arm/boot-core-oj.oat", "/system/framework/oat/x86/boot-core-oj.oat", "/system/framework/oat/x86_64/boot-core-oj.oat", "/system/framework/oat/arm64/boot-core-oj.oat", "/system/framework/oat/arm/boot-core-oj.oat", "/system/apex/com.android.art/javalib/arm64/boot-core-oj.oat", "/system/apex/com.android.art/javalib/arm/boot-core-oj.oat", "/system/apex/com.android.art/javalib/x86/boot-core-oj.oat", "/system/apex/com.android.art/javalib/x86_64/boot-core-oj.oat", "/system/apex/com.android.art.release/javalib/arm64/boot-core-oj.oat", "/system/apex/com.android.art.release/javalib/arm/boot-core-oj.oat", "/system/apex/com.android.art.release/javalib/x86/boot-core-oj.oat", "/system/apex/com.android.art.release/javalib/x86_64/boot-core-oj.oat", "/system/apex/com.android.art.debug/javalib/arm64/boot-core-oj.oat", "/system/apex/com.android.art.debug/javalib/arm/boot-core-oj.oat", "/system/apex/com.android.art.debug/javalib/x86/boot-core-oj.oat", "/system/apex/com.android.art.debug/javalib/x86_64/boot-core-oj.oat", "/system/apex/com.android.runtime.release/javalib/arm64/boot-core-oj.oat", "/system/apex/com.android.runtime.release/javalib/arm/boot-core-oj.oat", "/system/apex/com.android.runtime.release/javalib/x86/boot-core-oj.oat", "/system/apex/com.android.runtime.release/javalib/x86_64/boot-core-oj.oat", "/system/apex/com.android.runtime.debug/javalib/arm64/boot-core-oj.oat", "/system/apex/com.android.runtime.debug/javalib/arm/boot-core-oj.oat", "/system/apex/com.android.runtime.debug/javalib/x86/boot-core-oj.oat", "/system/apex/com.android.runtime.debug/javalib/x86_64/boot-core-oj.oat"}, "");
        ArrayList<File> arrayListM707711 = m7077(new String[]{"/system/framework/core-oj.jar", "/system/apex/com.android.art/javalib/core-oj.jar", "/system/apex/com.android.art.release/javalib/core-oj.jar", "/system/apex/com.android.art.debug/javalib/core-oj.jar", "/system/apex/com.android.runtime.release/javalib/core-oj.jar", "/system/apex/com.android.runtime.debug/javalib/core-oj.jar"}, "");
        ArrayList<File> arrayListM707712 = m7077(new String[]{"/data/dalvik-cache/x86/system@framework@boot-core-oj.oat", "/data/dalvik-cache/x86_64/system@framework@boot-core-oj.oat", "/data/dalvik-cache/arm64/system@framework@boot-core-oj.oat", "/data/dalvik-cache/arm/system@framework@boot-core-oj.oat", "/data/dalvik-cache/oat/x86/system@framework@boot-core-oj.oat", "/data/dalvik-cache/oat/x86_64/system@framework@boot-core-oj.oat", "/data/dalvik-cache/oat/arm64/system@framework@boot-core-oj.oat", "/data/dalvik-cache/oat/arm/system@framework@boot-core-oj.oat"}, "");
        ArrayList<File> arrayList4 = arrayList2;
        ArrayList<File> arrayListM707713 = m7077(new String[]{"/system/framework/arm/services.odex", "/system/framework/arm64/services.odex", "/system/framework/x86/services.odex", "/system/framework/x86_64/services.odex", "/system/framework/oat/arm/services.odex", "/system/framework/oat/arm64/services.odex", "/system/framework/oat/x86/services.odex", "/system/framework/oat/x86_64/services.odex"}, "");
        String[] strArr3 = {"/data/dalvik-cache/arm/system@framework@services.jar@classes.dex", "/data/dalvik-cache/arm64/system@framework@services.jar@classes.dex", "/data/dalvik-cache/x86/system@framework@services.jar@classes.dex", "/data/dalvik-cache/x86_64/system@framework@services.jar@classes.dex", "/data/dalvik-cache/oat/arm/system@framework@services.jar@classes.dex", "/data/dalvik-cache/oat/arm64/system@framework@services.jar@classes.dex", "/data/dalvik-cache/oat/x86/system@framework@services.jar@classes.dex", "/data/dalvik-cache/oat/x86_64/system@framework@services.jar@classes.dex", "/data/misc/apexdata/com.android.art/dalvik-cache/arm/system@framework@services.jar@classes.odex", "/data/misc/apexdata/com.android.art/dalvik-cache/arm64/system@framework@services.jar@classes.odex", "/data/misc/apexdata/com.android.art/dalvik-cache/x86/system@framework@services.jar@classes.odex", "/data/misc/apexdata/com.android.art/dalvik-cache/x86-64/system@framework@services.jar@classes.odex"};
        ArrayList<File> arrayListM707714 = m7077(strArr3, "");
        ArrayList<File> arrayListM707715 = m7077(strArr3, "art");
        ArrayList<File> arrayListM707716 = m7077(strArr3, "vdex");
        ArrayList<File> arrayListM707717 = m7077(new String[]{"/system/framework/services.jar"}, "");
        ArrayList<File> arrayListM707718 = m7077(new String[]{"/system/framework/arm/services.vdex", "/system/framework/arm64/services.vdex", "/system/framework/x86/services.vdex", "/system/framework/x86_64/services.vdex", "/system/framework/oat/arm/services.vdex", "/system/framework/oat/arm64/services.vdex", "/system/framework/oat/x86/services.vdex", "/system/framework/oat/x86_64/services.vdex"}, "");
        ArrayList<File> arrayListM707719 = m7077(new String[]{"/system/framework/arm/boot-framework.oat", "/system/framework/arm64/boot-framework.oat", "/system/framework/x86/boot-framework.oat", "/system/framework/x86_64/boot-framework.oat", "/system/framework/oat/arm/boot-framework.oat", "/system/framework/oat/arm64/boot-framework.oat", "/system/framework/oat/x86/boot-framework.oat", "/system/framework/oat/x86_64/boot-framework.oat", "/system/framework/arm/apex-framework.oat", "/system/framework/arm64/apex-framework.oat", "/system/framework/x86/apex-framework.oat", "/system/framework/x86_64/apex-framework.oat", "/system/framework/oat/arm/apex-framework.oat", "/system/framework/oat/arm64/apex-framework.oat", "/system/framework/oat/x86/apex-framework.oat", "/system/framework/oat/x86_64/apex-framework.oat", "/system/framework/arm/framework.odex", "/system/framework/arm64/framework.odex", "/system/framework/x86/framework.odex", "/system/framework/x86_64/framework.odex", "/system/framework/oat/arm/framework.odex", "/system/framework/oat/arm64/framework.odex", "/system/framework/oat/x86/framework.odex", "/system/framework/oat/x86_64/framework.odex"}, "");
        ArrayList<File> arrayListM707720 = m7077(new String[]{"/data/dalvik-cache/arm/system@framework@framework.jar@classes.dex", "/data/dalvik-cache/arm64/system@framework@framework.jar@classes.dex", "/data/dalvik-cache/x86/system@framework@framework.jar@classes.dex", "/data/dalvik-cache/x86_64/system@framework@framework.jar@classes.dex", "/data/dalvik-cache/oat/arm/system@framework@framework.jar@classes.dex", "/data/dalvik-cache/oat/arm64/system@framework@framework.jar@classes.dex", "/data/dalvik-cache/oat/x86/system@framework@framework.jar@classes.dex", "/data/dalvik-cache/oat/x86_64/system@framework@framework.jar@classes.dex", "/data/dalvik-cache/arm/system@framework@boot-framework.oat", "/data/dalvik-cache/arm64/system@framework@boot-framework.oat", "/data/dalvik-cache/x86/system@framework@boot-framework.oat", "/data/dalvik-cache/x86_64/system@framework@boot-framework.oat", "/data/dalvik-cache/oat/arm/system@framework@boot-framework.oat", "/data/dalvik-cache/oat/arm64/system@framework@boot-framework.oat", "/data/dalvik-cache/oat/x86/system@framework@boot-framework.oat", "/data/dalvik-cache/oat/x86_64/system@framework@boot-framework.oat"}, "");
        ArrayList<File> arrayListM707721 = m7077(new String[]{"/system/framework/framework.jar"}, "");
        ArrayList<File> arrayListM707722 = m7077(new String[]{"/system/framework/boot-framework.vdex"}, "");
        if (c2705.f7401) {
            Iterator<File> it = arrayListM70776.iterator();
            while (it.hasNext()) {
                arrayList3.add(it.next());
            }
        }
        if (c2705.f7399) {
            Iterator<File> it2 = arrayListM70773.iterator();
            while (it2.hasNext()) {
                arrayList3.add(it2.next());
            }
        }
        if (c2705.f7402) {
            Iterator<File> it3 = arrayListM70775.iterator();
            while (it3.hasNext()) {
                arrayList3.add(it3.next());
            }
        }
        if (c2705.f7400) {
            Iterator<File> it4 = arrayListM70772.iterator();
            while (it4.hasNext()) {
                arrayList3.add(it4.next());
            }
        }
        if (c2705.f7404) {
            Iterator<File> it5 = arrayListM70774.iterator();
            while (it5.hasNext()) {
                arrayList3.add(it5.next());
            }
        }
        if (c2705.f7403) {
            Iterator<File> it6 = arrayListM7077.iterator();
            while (it6.hasNext()) {
                arrayList3.add(it6.next());
            }
        }
        if (c2705.f7406) {
            Iterator<File> it7 = arrayListM70777.iterator();
            while (it7.hasNext()) {
                arrayList3.add(it7.next());
            }
        }
        if (c2705.f7405) {
            Iterator<File> it8 = arrayListM70778.iterator();
            while (it8.hasNext()) {
                arrayList3.add(it8.next());
            }
        }
        if (c2705.f7407) {
            Iterator<File> it9 = arrayListM70779.iterator();
            while (it9.hasNext()) {
                arrayList3.add(it9.next());
            }
        }
        if (c2705.f7409) {
            Iterator<File> it10 = arrayListM707712.iterator();
            while (it10.hasNext()) {
                arrayList3.add(it10.next());
            }
        }
        if (c2705.f7408) {
            Iterator<File> it11 = arrayListM707710.iterator();
            while (it11.hasNext()) {
                arrayList3.add(it11.next());
            }
        }
        if (c2705.f7410) {
            if (arrayListM707711.size() > 0) {
                Iterator<File> it12 = arrayListM707711.iterator();
                while (it12.hasNext()) {
                    arrayList3.add(it12.next());
                }
            } else {
                File file = new File("/system/framework/core.jar");
                File file2 = new File("/system/framework/core-libart.jar");
                if (file2.exists()) {
                    arrayList3.add(file2);
                } else if (file.exists()) {
                    arrayList3.add(file);
                }
            }
        }
        if (c2705.f7412) {
            Iterator<File> it13 = arrayListM707714.iterator();
            while (it13.hasNext()) {
                arrayList3.add(it13.next());
            }
        }
        if (c2705.f7413) {
            Iterator<File> it14 = arrayListM707715.iterator();
            while (it14.hasNext()) {
                arrayList3.add(it14.next());
            }
        }
        if (c2705.f7414) {
            Iterator<File> it15 = arrayListM707716.iterator();
            while (it15.hasNext()) {
                arrayList3.add(it15.next());
            }
        }
        if (c2705.f7411) {
            Iterator<File> it16 = arrayListM707713.iterator();
            while (it16.hasNext()) {
                arrayList3.add(it16.next());
            }
        }
        if (c2705.f7415) {
            Iterator<File> it17 = arrayListM707717.iterator();
            while (it17.hasNext()) {
                arrayList3.add(it17.next());
            }
        }
        if (c2705.f7416) {
            Iterator<File> it18 = arrayListM707718.iterator();
            while (it18.hasNext()) {
                arrayList3.add(it18.next());
            }
        }
        if (c2705.f7418) {
            Iterator<File> it19 = arrayListM707720.iterator();
            while (it19.hasNext()) {
                arrayList3.add(it19.next());
            }
        }
        if (c2705.f7417) {
            Iterator<File> it20 = arrayListM707719.iterator();
            while (it20.hasNext()) {
                arrayList3.add(it20.next());
            }
        }
        if (c2705.f7421) {
            Iterator<File> it21 = arrayListM707721.iterator();
            while (it21.hasNext()) {
                arrayList3.add(it21.next());
            }
        }
        if (c2705.f7422) {
            Iterator<File> it22 = arrayListM707722.iterator();
            while (it22.hasNext()) {
                arrayList3.add(it22.next());
            }
        }
        for (File file3 : arrayList3) {
            if (!c2705.f7423 || file3.getAbsolutePath().startsWith("/data/dalvik-cache/")) {
                arrayList = arrayList4;
                arrayList.add(file3);
            } else {
                File fileM6991 = m6991(file3.getAbsolutePath());
                if (c2705.f7422 && fileM6991.exists() && fileM6991.getAbsolutePath().endsWith(".vdex")) {
                    arrayList = arrayList4;
                    arrayList.add(fileM6991);
                } else {
                    arrayList = arrayList4;
                }
                if (fileM6991.exists() && (fileM6991.getAbsolutePath().endsWith(".oat") || fileM6991.getAbsolutePath().endsWith(".odex") || fileM6991.getAbsolutePath().endsWith(".jar"))) {
                    arrayList.add(fileM6991);
                }
            }
            arrayList4 = arrayList;
        }
        return arrayList4;
    }

    /* JADX INFO: renamed from: ʿˋ, reason: contains not printable characters */
    public static Drawable m7080(File file) {
        Bitmap bitmapDecodeStream;
        m7075();
        try {
            C2522 c2522 = new C2522(file);
            C2521 c2521M6715 = c2522.m6715("icon.png");
            if (c2521M6715 != null) {
                int i = (int) ((C3069.m8093().getDisplayMetrics().density * 35.0f) + 0.5f);
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(c2522.m6716(c2521M6715));
                } catch (Exception e) {
                    e.printStackTrace();
                    bitmapDecodeStream = null;
                }
                Bitmap bitmap = bitmapDecodeStream;
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                float f = i;
                Matrix matrix = new Matrix();
                matrix.postScale(f / width, f / height);
                return new BitmapDrawable(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return m7036(m7047(file).getAbsolutePath());
    }

    /* JADX INFO: renamed from: ʿˎ, reason: contains not printable characters */
    public static Drawable m7081(File file) {
        Bitmap bitmapDecodeStream;
        m7075();
        if (file != null) {
            try {
                if (file.exists()) {
                    int i = (int) ((C3069.m8093().getDisplayMetrics().density * 35.0f) + 0.5f);
                    try {
                        bitmapDecodeStream = BitmapFactory.decodeStream(new FileInputStream(file));
                    } catch (Exception e) {
                        e.printStackTrace();
                        bitmapDecodeStream = null;
                    }
                    int width = bitmapDecodeStream.getWidth();
                    int height = bitmapDecodeStream.getHeight();
                    float f = i;
                    Matrix matrix = new Matrix();
                    matrix.postScale(f / width, f / height);
                    return new BitmapDrawable(Bitmap.createBitmap(bitmapDecodeStream, 0, 0, width, height, matrix, true));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʿˑ, reason: contains not printable characters */
    public static long m7082() {
        String[] strArrSplit;
        String strM7097 = m7097();
        long jLongValue = 0;
        if (new File(strM7097 + "/module.prop").exists()) {
            try {
                String strM7219 = m7219(new File(strM7097 + "/module.prop"));
                if (strM7219 != null && (strArrSplit = strM7219.split("\n")) != null) {
                    for (String str : strArrSplit) {
                        if (str.startsWith("version=")) {
                            try {
                                jLongValue = Long.decode(str.substring(str.indexOf("=") + 1)).longValue();
                            } catch (Throwable unused) {
                            }
                            C3069.m8102("firmware crc:" + jLongValue);
                            return jLongValue;
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        return jLongValue;
    }

    /* JADX INFO: renamed from: ʿי, reason: contains not printable characters */
    public static String m7083() {
        String[] strArrSplit;
        String strM7097 = m7097();
        String strSubstring = "";
        if (new File(strM7097 + "/module.prop").exists()) {
            try {
                String strM7219 = m7219(new File(strM7097 + "/module.prop"));
                if (strM7219 != null && (strArrSplit = strM7219.split("\n")) != null) {
                    for (String str : strArrSplit) {
                        if (str.startsWith("version=")) {
                            try {
                                strSubstring = str.substring(str.indexOf("=") + 1);
                            } catch (Throwable unused) {
                            }
                            C3069.m8102("firmware crc:" + strSubstring);
                            return strSubstring;
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        return strSubstring;
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x02d0 A[LOOP:5: B:96:0x02ca->B:98:0x02d0, LOOP_END] */
    /* JADX INFO: renamed from: ʿٴ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m7084(java.lang.String r22, java.util.ArrayList<p040.C2715> r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instruction units count: 733
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7084(java.lang.String, java.util.ArrayList, boolean, boolean):boolean");
    }

    /* JADX INFO: renamed from: ʿᐧ, reason: contains not printable characters */
    public static File m7085() {
        return new File(C3069.f9235 + "/module.prop.zygisk");
    }

    /* JADX INFO: renamed from: ʿᴵ, reason: contains not printable characters */
    public static ArrayList<C3067> m7086() {
        String strM7233;
        boolean z;
        boolean z2;
        m7075();
        if (C3069.f9309.booleanValue()) {
            strM7233 = m7233(C3069.f9235 + "/busybox", "mount");
            if (strM7233.startsWith("~")) {
                strM7233 = m7233("mount");
                if (strM7233.startsWith("~")) {
                    strM7233 = m7233("busybox", "mount");
                }
                if (strM7233.startsWith("~")) {
                    strM7233 = m7233("toolbox", "mount");
                }
            }
        } else {
            strM7233 = new C2604("").m7366(C3069.f9235 + "/busybox mount");
            if (strM7233.startsWith("~")) {
                m7017();
                try {
                    C3069.m8097();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                strM7233 = new C2604("").m7366("mount");
                if (strM7233.startsWith("~")) {
                    strM7233 = new C2604("").m7366("busybox mount");
                }
                if (strM7233.startsWith("~")) {
                    strM7233 = new C2604("").m7366("toolbox mount");
                }
            }
        }
        String[] strArrSplit = strM7233.split("\n");
        ArrayList<C3067> arrayList = new ArrayList<>();
        try {
            z = false;
            z2 = false;
            for (String str : strArrSplit) {
                try {
                    String[] strArrSplit2 = str.replace(" on ", " ").replace(" type ", " ").split("\\s+");
                    if (strArrSplit2[1].startsWith("/system")) {
                        z = true;
                    }
                    if (strArrSplit2[1].contains("magisk")) {
                        try {
                            f7073 = true;
                            z2 = true;
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            e.printStackTrace();
                            return z ? arrayList : arrayList;
                        }
                    }
                    arrayList.add(new C3067(new File(strArrSplit2[0]), new File(strArrSplit2[1]), strArrSplit2[2], strArrSplit2[3]));
                } catch (Exception e3) {
                    e = e3;
                }
            }
        } catch (Exception e4) {
            e = e4;
            z = false;
            z2 = false;
        }
        if (z && !z2) {
            C3069.m8102("LuckyPatcher: get mounts from /proc/mounts");
            if (C3069.f9309.booleanValue()) {
                m6988("/proc/mounts", "/data/local/RootToolsMounts", false, true);
                m7243("chmod", "777", "/data/local/RootToolsMounts");
            } else {
                m6988("/proc/mounts", "/data/local/RootToolsMounts", false, true);
                m7242("chmod 777 /data/local/RootToolsMounts");
            }
            arrayList.clear();
            try {
                LineNumberReader lineNumberReader = new LineNumberReader(new FileReader("/data/local/RootToolsMounts"));
                ArrayList<C3067> arrayList2 = new ArrayList<>();
                while (true) {
                    try {
                        String line = lineNumberReader.readLine();
                        if (line == null) {
                            lineNumberReader.close();
                            return arrayList2;
                        }
                        String[] strArrSplit3 = line.split(" ");
                        arrayList2.add(new C3067(new File(strArrSplit3[0]), new File(strArrSplit3[1]), strArrSplit3[2], strArrSplit3[3]));
                    } catch (Exception e5) {
                        e = e5;
                        arrayList = arrayList2;
                        e.printStackTrace();
                        return arrayList;
                    }
                }
            } catch (Exception e6) {
                e = e6;
            }
        }
    }

    /* JADX INFO: renamed from: ʿᵎ, reason: contains not printable characters */
    public static String m7087() {
        List<MMapEntry> mMap;
        String oatLocation;
        String str = "";
        try {
            try {
                mMap = null;
                oatLocation = Oat.getOatLocation(Class.forName(Signature.class.getName(), false, (ClassLoader) Reflection.getDeclaredMethod(Class.forName("com.android.internal.os.ZygoteInit"), "getOrCreateSystemServerClassLoader", new Class[0]).invoke(null, null)));
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException(e3);
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            System.out.println("oatLocation:" + oatLocation);
            if (oatLocation == null) {
                return "";
            }
            try {
                mMap = MapParser.readMMap("/\\S+" + new File(oatLocation).getName(), "self");
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (mMap == null || mMap.size() <= 0) {
                return oatLocation;
            }
            str = mMap.get(0).path;
            System.out.println("oatLocationValid:" + str);
        } catch (Throwable th3) {
            th = th3;
            str = oatLocation;
            th.printStackTrace();
        }
        return str;
    }

    /* JADX INFO: renamed from: ʿᵔ, reason: contains not printable characters */
    public static String m7088() {
        String str = "";
        try {
            try {
                List<MMapEntry> mMap = null;
                String oatLocation = Oat.getOatLocation(Class.forName(C3069.m8092().getClass().getName(), false, (ClassLoader) Reflection.getDeclaredMethod(Class.forName("com.android.internal.os.ZygoteInit"), "getOrCreateSystemServerClassLoader", new Class[0]).invoke(null, null)));
                try {
                    System.out.println("oatLocation:" + oatLocation);
                    if (oatLocation == null) {
                        return "";
                    }
                    try {
                        mMap = MapParser.readMMap("/\\S+" + new File(oatLocation).getName(), "self");
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (mMap == null || mMap.size() <= 0) {
                        return oatLocation;
                    }
                    str = mMap.get(0).path;
                    System.out.println("oatLocationValid:" + str);
                } catch (Throwable th2) {
                    th = th2;
                    str = oatLocation;
                    th.printStackTrace();
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException(e3);
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return str;
    }

    /* JADX INFO: renamed from: ʿᵢ, reason: contains not printable characters */
    public static String m7089() {
        String str = "";
        try {
            try {
                List<MMapEntry> mMap = null;
                String oatLocation = Oat.getOatLocation(Class.forName("com.android.server.SystemServer", false, (ClassLoader) Reflection.getDeclaredMethod(Class.forName("com.android.internal.os.ZygoteInit"), "getOrCreateSystemServerClassLoader", new Class[0]).invoke(null, null)));
                try {
                    System.out.println("oatLocation:" + oatLocation);
                    if (oatLocation == null) {
                        return "";
                    }
                    try {
                        mMap = MapParser.readMMap("/\\S+" + new File(oatLocation).getName(), "self");
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (mMap == null || mMap.size() <= 0) {
                        return oatLocation;
                    }
                    str = mMap.get(0).path;
                    System.out.println("oatLocationValid:" + str);
                } catch (Throwable th2) {
                    th = th2;
                    str = oatLocation;
                    th.printStackTrace();
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException(e3);
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return str;
    }

    /* JADX INFO: renamed from: ʿⁱ, reason: contains not printable characters */
    public static String m7090(File file, String str) {
        FileChannel channel = null;
        try {
            try {
                channel = new RandomAccessFile(file, InternalZipConstants.READ_MODE).getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, (int) channel.size());
                byte[] bytes = str.getBytes("UTF-8");
                int i = 4096;
                while (map.hasRemaining() && map.position() < 10000) {
                    map.position(i);
                    for (int i2 = 0; i2 < bytes.length && map.get() == bytes[i2]; i2++) {
                        if (i2 == bytes.length - 1 && map.get() == 61) {
                            int iPosition = map.position();
                            while (map.hasRemaining() && map.position() < 10000) {
                                if (map.get() == 32) {
                                    byte[] bArr = new byte[(map.position() - 1) - iPosition];
                                    map.position(iPosition);
                                    map.get(bArr);
                                    channel.close();
                                    String str2 = new String(bArr, "UTF-8");
                                    try {
                                        channel.close();
                                    } catch (IOException e) {
                                        e.printStackTrace();
                                    }
                                    return str2;
                                }
                            }
                        }
                    }
                    i++;
                }
                channel.close();
                return "";
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    if (channel == null) {
                        return "";
                    }
                    channel.close();
                    return "";
                } catch (Throwable th2) {
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                    throw th2;
                }
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: ʿﹳ, reason: contains not printable characters */
    public static String m7091(File file, String str) {
        FileChannel channel = null;
        try {
            try {
                channel = new RandomAccessFile(file, InternalZipConstants.READ_MODE).getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, (int) channel.size());
                byte[] bytes = str.getBytes("UTF-8");
                C3069.m8102(1);
                int i = 0;
                while (map.hasRemaining() && map.position() < 8192) {
                    map.position(i);
                    for (int i2 = 0; i2 < bytes.length && map.get() == bytes[i2]; i2++) {
                        if (i2 == bytes.length - 1 && map.get() == 0) {
                            int iPosition = map.position();
                            while (map.hasRemaining() && map.position() < 8192) {
                                if (map.get() == 0) {
                                    byte[] bArr = new byte[(map.position() - 1) - iPosition];
                                    map.position(iPosition);
                                    map.get(bArr);
                                    channel.close();
                                    String str2 = new String(bArr, "UTF-8");
                                    try {
                                        channel.close();
                                    } catch (IOException e) {
                                        e.printStackTrace();
                                    }
                                    return str2;
                                }
                            }
                        }
                    }
                    i++;
                }
                channel.close();
                return "";
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    if (channel == null) {
                        return "";
                    }
                    channel.close();
                    return "";
                } catch (Throwable th2) {
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                    throw th2;
                }
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x07c7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b5  */
    /* JADX INFO: renamed from: ʿﹶ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m7092(java.lang.String r47, java.lang.String r48) {
        /*
            Method dump skipped, instruction units count: 2728
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7092(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX INFO: renamed from: ʿﾞ, reason: contains not printable characters */
    public static Byte m7093(File file, int i) {
        m7075();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, InternalZipConstants.READ_MODE);
            FileChannel channel = randomAccessFile.getChannel();
            MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, (int) channel.size());
            map.position(i);
            Byte bValueOf = Byte.valueOf(map.get());
            try {
                channel.close();
            } catch (Throwable unused) {
            }
            try {
                randomAccessFile.close();
            } catch (Throwable unused2) {
            }
            return bValueOf;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static void m7094(File file, ArrayList<File> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            if (arrayList != null) {
                arrayList.add(file);
                return;
            }
            return;
        }
        Iterator<File> it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().length() == file.length()) {
                z = true;
            }
        }
        if (z) {
            return;
        }
        arrayList.add(file);
    }

    /* JADX INFO: renamed from: ˆʼ, reason: contains not printable characters */
    public static PackageInfo m7095(File file) throws IOException, ApkFormatException {
        m7075();
        try {
            PackageInfo packageInfo = new PackageInfo();
            packageInfo.applicationInfo = new C2654(file);
            AndroidBinXmlParser androidBinXmlParser = new AndroidBinXmlParser(m7033(DataSources.asDataSource(new RandomAccessFile(file, InternalZipConstants.READ_MODE))));
            for (int eventType = androidBinXmlParser.getEventType(); eventType != 2; eventType = androidBinXmlParser.next()) {
                if (eventType == 3) {
                    if (androidBinXmlParser.getDepth() == 1 && "manifest".equals(androidBinXmlParser.getName()) && androidBinXmlParser.getNamespace().isEmpty()) {
                        for (int i = 0; i < androidBinXmlParser.getAttributeCount(); i++) {
                            if ("package".equals(androidBinXmlParser.getAttributeName(i)) && androidBinXmlParser.getNamespace().isEmpty()) {
                                packageInfo.packageName = androidBinXmlParser.getAttributeStringValue(i);
                            }
                            if ("versionCode".equals(androidBinXmlParser.getAttributeName(i)) && androidBinXmlParser.getNamespace().isEmpty()) {
                                packageInfo.versionCode = Integer.parseInt(androidBinXmlParser.getAttributeStringValue(i));
                            }
                            if ("versionName".equals(androidBinXmlParser.getAttributeName(i)) && androidBinXmlParser.getNamespace().isEmpty()) {
                                packageInfo.versionName = androidBinXmlParser.getAttributeStringValue(i);
                            }
                        }
                    }
                }
            }
            return packageInfo;
        } catch (AndroidBinXmlParser.XmlParserException e) {
            e.printStackTrace();
            C3069.m8102("Unable to determine APK package name: malformed binary resource: AndroidManifest.xml");
            return null;
        }
    }

    /* JADX INFO: renamed from: ˆʽ, reason: contains not printable characters */
    public static String m7096(File file) throws Throwable {
        m7075();
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, InternalZipConstants.READ_MODE);
                try {
                    AndroidBinXmlParser androidBinXmlParser = new AndroidBinXmlParser(m7033(DataSources.asDataSource(randomAccessFile2)));
                    for (int eventType = androidBinXmlParser.getEventType(); eventType != 2; eventType = androidBinXmlParser.next()) {
                        if (eventType == 3 && androidBinXmlParser.getDepth() == 1 && "manifest".equals(androidBinXmlParser.getName()) && androidBinXmlParser.getNamespace().isEmpty()) {
                            for (int i = 0; i < androidBinXmlParser.getAttributeCount(); i++) {
                                if ("package".equals(androidBinXmlParser.getAttributeName(i)) && androidBinXmlParser.getNamespace().isEmpty()) {
                                    String attributeStringValue = androidBinXmlParser.getAttributeStringValue(i);
                                    randomAccessFile2.close();
                                    return attributeStringValue;
                                }
                            }
                            randomAccessFile2.close();
                            return null;
                        }
                    }
                    randomAccessFile2.close();
                    return null;
                } catch (AndroidBinXmlParser.XmlParserException e) {
                    e = e;
                    throw new ApkFormatException("Unable to determine APK package name: malformed binary resource: AndroidManifest.xml", e);
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    throw th;
                }
            } catch (AndroidBinXmlParser.XmlParserException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: ˆʾ, reason: contains not printable characters */
    public static String m7097() {
        return new File("/data/adb/modules/").exists() ? "/data/adb/modules/luckypatcher" : new File("/sbin/.magisk/modules/").exists() ? "/sbin/.magisk/modules/luckypatcher" : m7015("/data/adb/modules/") ? "/data/adb/modules/luckypatcher" : m7015("/sbin/.magisk/modules/") ? "/sbin/.magisk/modules/luckypatcher" : "";
    }

    /* JADX INFO: renamed from: ˆʿ, reason: contains not printable characters */
    public static String m7098() {
        return new File("/data/adb/modules/").exists() ? "/data/adb/modules/luckypatcher_apps" : new File("/sbin/.magisk/modules/").exists() ? "/sbin/.magisk/modules/luckypatcher_apps" : m7015("/data/adb/modules/") ? "/data/adb/modules/luckypatcher_apps" : m7015("/sbin/.magisk/modules/") ? "/sbin/.magisk/modules/luckypatcher_apps" : "";
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public static String m7099(File file) {
        try {
            Enumeration<C2521> enumerationM6714 = new C2522(file).m6714();
            while (enumerationM6714.hasMoreElements()) {
                String upperCase = enumerationM6714.nextElement().getName().toUpperCase();
                if (!upperCase.startsWith("META-INF/") || (!upperCase.endsWith(".RSA") && !upperCase.endsWith(".DSA"))) {
                }
                return upperCase.substring(upperCase.lastIndexOf(InternalZipConstants.ZIP_FILE_SEPARATOR) + 1, upperCase.lastIndexOf("."));
            }
            return "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: ˆˈ, reason: contains not printable characters */
    public static String m7100() {
        return new File("/data/adb/modules/").exists() ? "/data/adb/modules/luckypatcher_inapp_zygisk" : new File("/sbin/.magisk/modules/").exists() ? "/sbin/.magisk/modules/luckypatcher_inapp_zygisk" : m7015("/data/adb/modules/") ? "/data/adb/modules/luckypatcher_inapp_zygisk" : m7015("/sbin/.magisk/modules/") ? "/sbin/.magisk/modules/luckypatcher_inapp_zygisk" : "";
    }

    /* JADX INFO: renamed from: ˆˉ, reason: contains not printable characters */
    public static String m7101() {
        return new File("/data/adb/modules/").exists() ? "/data/adb/modules/luckypatcher_zygisk" : new File("/sbin/.magisk/modules/").exists() ? "/sbin/.magisk/modules/luckypatcher_zygisk" : m7015("/data/adb/modules/") ? "/data/adb/modules/luckypatcher_zygisk" : m7015("/sbin/.magisk/modules/") ? "/sbin/.magisk/modules/luckypatcher_zygisk" : "";
    }

    /* JADX INFO: renamed from: ˆˊ, reason: contains not printable characters */
    public static String m7102() {
        return new File("/data/adb/magisk.db").exists() ? "/data/adb/magisk.db" : new File("/sbin/.magisk/magisk.db").exists() ? "/sbin/.magisk/magisk.db" : m7015("/data/adb/magisk.db") ? "/data/adb/magisk.db" : m7015("/sbin/.magisk/magisk.db") ? "/sbin/.magisk/magisk.db" : "";
    }

    /* JADX INFO: renamed from: ˆˋ, reason: contains not printable characters */
    public static String m7103(String str) {
        if (!C3069.f9309.booleanValue()) {
            String strTrim = m7233(C3069.f9235 + "/busybox", "stat", "-c", "%a", str).replaceAll("\n", "").replaceAll("\r", "").trim();
            C3069.m8102(strTrim);
            if (!strTrim.matches("(\\d+)")) {
                C3069.m8102("try get permission again");
                strTrim = m7233("busybox", "stat", "-c", "%a", str).replaceAll("\n", "").replaceAll("\r", "").trim();
            }
            return !strTrim.matches("(\\d+)") ? "" : strTrim;
        }
        String strTrim2 = m7233(C3069.f9235 + "/busybox", "stat", "-c", "%a", str).replaceAll("\n", "").replaceAll("\r", "").trim();
        C3069.m8102("'" + strTrim2 + "'");
        if (!strTrim2.matches("(\\d+)")) {
            C3069.m8102("try get permission again");
            strTrim2 = m7233("busybox", "stat", "-c", "%a", str).replaceAll("\n", "").replaceAll("\r", "").trim();
        }
        return !strTrim2.matches("(\\d+)") ? "" : strTrim2;
    }

    /* JADX INFO: renamed from: ˆˎ, reason: contains not printable characters */
    public static ArrayList<String> m7104(File file) throws IOException, ApkFormatException {
        m7075();
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, InternalZipConstants.READ_MODE);
            AndroidBinXmlParser androidBinXmlParser = new AndroidBinXmlParser(m7033(DataSources.asDataSource(randomAccessFile)));
            for (int eventType = androidBinXmlParser.getEventType(); eventType != 2; eventType = androidBinXmlParser.next()) {
                if (eventType == 3 && androidBinXmlParser.getDepth() == 2 && "uses-permission".equals(androidBinXmlParser.getName()) && androidBinXmlParser.getNamespace().isEmpty()) {
                    for (int i = 0; i < androidBinXmlParser.getAttributeCount(); i++) {
                        if ("name".equals(androidBinXmlParser.getAttributeName(i)) && androidBinXmlParser.getNamespace().isEmpty()) {
                            int attributeValueType = androidBinXmlParser.getAttributeValueType(i);
                            if (attributeValueType == 1) {
                                arrayList.add(androidBinXmlParser.getAttributeStringValue(i));
                            } else if (attributeValueType == 3) {
                                C3880 c3880 = new C3880(m7122(DataSources.asDataSource(randomAccessFile)));
                                c3880.m8462();
                                C3905 c3905M8461 = c3880.m8461();
                                arrayList.add(c3905M8461.m8539(androidBinXmlParser.getAttributeIntValue(i)).get(0).m8541().mo8523(c3905M8461, null));
                            }
                        }
                    }
                }
            }
            randomAccessFile.close();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˆˏ, reason: contains not printable characters */
    public static ArrayList<File> m7105(String str, boolean z) {
        ArrayList<File> arrayList = new ArrayList<>();
        String strM7098 = z ? m7098() : "";
        ArrayList<File> arrayList2 = new ArrayList();
        arrayList2.add(new File("/system/app"));
        arrayList2.add(new File("/system/priv-app"));
        arrayList2.add(new File("/system/system_ext/priv-app"));
        arrayList2.add(new File("/system_ext/priv-app"));
        arrayList2.add(new File("/system_ext/app"));
        arrayList2.add(new File("/system/product/app"));
        arrayList2.add(new File("/system/product/priv-app"));
        arrayList2.add(new File("/product/app"));
        arrayList2.add(new File("/product/priv-app"));
        arrayList2.add(new File("/system/vendor/app"));
        arrayList2.add(new File("/system/vendor/priv-app"));
        arrayList2.add(new File("/vendor/app"));
        arrayList2.add(new File("/vendor/priv-app"));
        for (File file : arrayList2) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                C3069.m8102("LuckyPatcher: 0 packages found in " + file.getAbsolutePath());
            } else {
                boolean z2 = false;
                for (File file2 : fileArrListFiles) {
                    if (file2.getAbsolutePath().endsWith(".apk")) {
                        try {
                            if (str.equals(new C3033(C3069.m8089(), file2, false).f9136)) {
                                if (!new File(strM7098 + file2.getAbsolutePath()).exists() || strM7098.equals("")) {
                                    arrayList.add(file2);
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
                int length = fileArrListFiles.length;
                int i = 0;
                while (i < length) {
                    File file3 = fileArrListFiles[i];
                    if (file3.isDirectory()) {
                        try {
                            File[] fileArrListFiles2 = file3.listFiles();
                            if (fileArrListFiles2 != null && fileArrListFiles2.length != 0) {
                                int length2 = fileArrListFiles2.length;
                                int i2 = 0;
                                while (i2 < length2) {
                                    File file4 = fileArrListFiles2[i2];
                                    if (file4.getAbsolutePath().endsWith(".apk")) {
                                        try {
                                            if (str.equals(new C3033(C3069.m8089(), file4, z2).f9136)) {
                                                if (!new File(strM7098 + file4.getAbsolutePath()).exists() || strM7098.equals("")) {
                                                    arrayList.add(file4);
                                                }
                                            }
                                        } catch (Exception e2) {
                                            e2.printStackTrace();
                                        }
                                    }
                                    i2++;
                                    z2 = false;
                                }
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    i++;
                    z2 = false;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˆˑ, reason: contains not printable characters */
    public static PackageInfo m7106(String str, int i) {
        try {
            return C3069.m8092().getPackageInfo(str, i);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ˆי, reason: contains not printable characters */
    public static String m7107(String str) {
        try {
            return "" + C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x01bb A[PHI: r6
  0x01bb: PHI (r6v5 java.lang.String) = (r6v1 java.lang.String), (r6v7 java.lang.String) binds: [B:109:0x01f8, B:87:0x01b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ˆـ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m7108(java.lang.String r16, boolean r17) {
        /*
            Method dump skipped, instruction units count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7108(java.lang.String, boolean):java.lang.String");
    }

    /* JADX INFO: renamed from: ˆٴ, reason: contains not printable characters */
    public static PrivateKey m7109(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(C2735.m7445(str.getBytes())));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ˆᐧ, reason: contains not printable characters */
    public static PublicKey m7110(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(C2735.m7445(str.getBytes())));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ˆᴵ, reason: contains not printable characters */
    public static long m7111(long j, long j2) {
        long jNextLong;
        long j3;
        long j4;
        Random random = new Random();
        do {
            jNextLong = (random.nextLong() << 1) >>> 1;
            j3 = j2 - j;
            j4 = jNextLong % (1 + j3);
        } while ((jNextLong - j4) + j3 < 0);
        return j4 + j;
    }

    /* JADX INFO: renamed from: ˆᵎ, reason: contains not printable characters */
    public static long m7112(long j, long j2, String str) {
        long j3;
        long j4;
        long j5;
        new Random();
        long j6 = 0;
        for (byte b : str.getBytes(StandardCharsets.UTF_8)) {
            j6 += (long) b;
        }
        do {
            j3 = (j6 << 1) >>> 1;
            j4 = j2 - j;
            j5 = j3 % (1 + j4);
        } while ((j3 - j5) + j4 < 0);
        return j5 + j;
    }

    /* JADX INFO: renamed from: ˆᵔ, reason: contains not printable characters */
    public static String m7113(int i) {
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("abcdefghijklmnopqrstuvwxyz".charAt(f7080.nextInt(26)));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ˆᵢ, reason: contains not printable characters */
    public static String m7114(int i) {
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(f7080.nextInt(26)));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ˆⁱ, reason: contains not printable characters */
    public static String m7115(int i) {
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(f7080.nextInt(52)));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ˆﹳ, reason: contains not printable characters */
    public static String m7116(int i, String str) {
        int i2 = ((i / 4) * 3) + 1;
        byte[] bArr = new byte[i2];
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        byte b = 10;
        for (byte b2 : str.getBytes()) {
            b = (byte) (b + b2);
            if (b > 255) {
                b = 10;
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i3 < bytes.length) {
                bArr[i4] = (byte) (bytes[i3] ^ b);
            } else {
                byte b3 = (byte) (b + 1);
                if (b3 > 255) {
                    b3 = 0;
                }
                bArr[i4] = (byte) (bytes[0] ^ b3);
                b = b3;
                i3 = 0;
            }
            i3++;
        }
        return C2735.m7449(bArr).replaceAll("\n", "");
    }

    /* JADX INFO: renamed from: ˆﹶ, reason: contains not printable characters */
    public static byte[] m7117(int i, int i2) {
        m7075();
        try {
            byte[] bArr = new byte[i2];
            C3069.m8093().openRawResource(i).read(bArr);
            return bArr;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ˆﾞ, reason: contains not printable characters */
    public static long m7118(int i) {
        m7075();
        try {
            InputStream inputStreamOpenRawResource = C3069.m8093().openRawResource(i);
            byte[] bArr = new byte[ItemType.CLASS_DATA_ITEM];
            long j = 0;
            while (true) {
                int i2 = inputStreamOpenRawResource.read(bArr);
                if (i2 == -1) {
                    C3069.m8102("LuckyPatcher (RAW): length = " + j);
                    return j;
                }
                j += (long) i2;
            }
        } catch (IOException unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static void m7119(String str, String str2, ArrayList<C3005> arrayList) throws IOException {
        JarEntry jarEntry;
        File file;
        m7063(new File(str2)).mkdirs();
        C3877 c3877M8446 = C3877.m8446(str);
        JarOutputStream jarOutputStream = new JarOutputStream(new FileOutputStream(str2));
        for (C3875 c3875 : c3877M8446.m8448().values()) {
            if (!C3069.f9309.booleanValue()) {
                try {
                    C3651.m8345(m7144(R.string.patch_step7) + "\n" + c3875.m8435());
                } catch (Throwable unused) {
                }
            }
            try {
                if (c3875.m8429() == 0) {
                    jarEntry = new JarEntry(c3875.m8435());
                    jarEntry.setMethod(0);
                    boolean z = false;
                    for (C3005 c3005 : arrayList) {
                        if (c3875.m8435().equals(c3005.f9061.replace(c3005.f9062, ""))) {
                            try {
                                File file2 = new File(c3005.f9061);
                                byte[] bArr = new byte[(int) file2.length()];
                                FileInputStream fileInputStream = new FileInputStream(c3005.f9061);
                                fileInputStream.read(bArr);
                                fileInputStream.close();
                                jarEntry.setCompressedSize(file2.length());
                                jarEntry.setSize(file2.length());
                                CRC32 crc32 = new CRC32();
                                crc32.update(bArr);
                                jarEntry.setCrc(crc32.getValue());
                                jarEntry.setTime(c3875.m8437());
                                z = true;
                            } catch (Exception e) {
                                C3069.m8102(e);
                            }
                        }
                    }
                    if (!z) {
                        jarEntry.setCompressedSize(c3875.m8436());
                        jarEntry.setSize(c3875.m8436());
                        CRC32 crc322 = new CRC32();
                        crc322.update(c3875.m8431());
                        jarEntry.setCrc(crc322.getValue());
                        jarEntry.setTime(c3875.m8437());
                    }
                } else {
                    jarEntry = new JarEntry(c3875.m8435());
                    jarEntry.setTime(c3875.m8437());
                    jarEntry.setMethod(c3875.m8429());
                }
                boolean z2 = false;
                for (C3005 c30052 : arrayList) {
                    if (c3875.m8435().equals(c30052.f9061.replace(c30052.f9062, ""))) {
                        try {
                            file = new File(c30052.f9061);
                            byte[] bArr2 = new byte[ItemType.CLASS_DATA_ITEM];
                            FileInputStream fileInputStream2 = new FileInputStream(c30052.f9061);
                            jarOutputStream.putNextEntry(jarEntry);
                            while (true) {
                                int i = fileInputStream2.read(bArr2);
                                if (i <= 0) {
                                    break;
                                } else {
                                    jarOutputStream.write(bArr2, 0, i);
                                }
                            }
                            jarOutputStream.flush();
                            fileInputStream2.close();
                        } catch (Exception e2) {
                            e = e2;
                        }
                        try {
                            file.delete();
                            C3069.m8102("LuckyPatcher (signer): Additional files added! " + c30052);
                            z2 = true;
                        } catch (Exception e3) {
                            e = e3;
                            z2 = true;
                            C3069.m8102(e);
                        }
                    }
                }
                if (!z2) {
                    jarOutputStream.putNextEntry(jarEntry);
                    InputStream inputStreamM8433 = c3875.m8433();
                    byte[] bArr3 = new byte[ItemType.CLASS_DATA_ITEM];
                    while (true) {
                        int i2 = inputStreamM8433.read(bArr3);
                        if (i2 <= 0) {
                            break;
                        } else {
                            jarOutputStream.write(bArr3, 0, i2);
                        }
                    }
                    jarOutputStream.flush();
                    inputStreamM8433.close();
                }
            } catch (Exception e4) {
                C3069.m8102(e4);
                e4.printStackTrace();
            }
        }
        c3877M8446.m8447();
        jarOutputStream.close();
    }

    /* JADX INFO: renamed from: ˈʻ, reason: contains not printable characters */
    public static boolean m7120(int i, File file) {
        m7075();
        if (file.exists()) {
            file.delete();
        } else {
            m7063(file).mkdirs();
        }
        C3069.m8102("try get file from raw");
        try {
            byte[] bArr = new byte[ItemType.CLASS_DATA_ITEM];
            InputStream inputStreamOpenRawResource = C3069.m8093().openRawResource(i);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            for (int i2 = inputStreamOpenRawResource.read(bArr); i2 > 0; i2 = inputStreamOpenRawResource.read(bArr)) {
                fileOutputStream.write(bArr, 0, i2);
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            inputStreamOpenRawResource.close();
            C3069.m8102("get file from raw");
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0268  */
    /* JADX INFO: renamed from: ˈʼ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p037.C2574 m7121(boolean r14, java.lang.String... r15) {
        /*
            Method dump skipped, instruction units count: 633
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7121(boolean, java.lang.String[]):ʼˎ.ʽ");
    }

    /* JADX INFO: renamed from: ˈʽ, reason: contains not printable characters */
    public static ByteBuffer m7122(DataSource dataSource) throws IOException, ApkFormatException {
        CentralDirectoryRecord next;
        m7075();
        try {
            ApkUtils.ZipSections zipSectionsM7022 = m7022(dataSource);
            Iterator<CentralDirectoryRecord> it = V1SchemeVerifier.parseZipCentralDirectory(dataSource, zipSectionsM7022).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if ("resources.arsc".equals(next.getName())) {
                    break;
                }
            }
            if (next == null) {
                throw new ApkFormatException("Missing resources.arsc");
            }
            DataSource dataSourceSlice = dataSource.slice(0L, zipSectionsM7022.getZipCentralDirectoryOffset());
            try {
                return ByteBuffer.wrap(LocalFileRecord.getUncompressedData(dataSourceSlice, next, dataSourceSlice.size()));
            } catch (ZipFormatException e) {
                throw new ApkFormatException("Failed to read resources.arsc", e);
            }
        } catch (ZipFormatException e2) {
            throw new ApkFormatException("Not a valid ZIP archive", e2);
        }
    }

    /* JADX INFO: renamed from: ˈʾ, reason: contains not printable characters */
    public static void m7123() {
        if (C3069.f9309.booleanValue()) {
            return;
        }
        try {
            if (C3069.f9290 == null) {
                C3069.m8102("LuckyPatcher: GET ROOT.");
                C3069.f9290 = Runtime.getRuntime().exec("su");
                C3069.f9292 = new DataOutputStream(C3069.f9290.getOutputStream());
                C3069.f9291 = new DataInputStream(C3069.f9290.getInputStream());
                C3069.f9293 = new DataInputStream(C3069.f9290.getErrorStream());
            } else {
                try {
                    C3069.f9292.writeBytes("echo chelpusstart!\n");
                } catch (Exception unused) {
                    m7017();
                    C3069.f9290 = Runtime.getRuntime().exec("su");
                    C3069.f9292 = new DataOutputStream(C3069.f9290.getOutputStream());
                    C3069.f9291 = new DataInputStream(C3069.f9290.getInputStream());
                    C3069.f9293 = new DataInputStream(C3069.f9290.getErrorStream());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˈʿ, reason: contains not printable characters */
    public static boolean m7124() {
        try {
            return System.getProperty("user.name").contains("root");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ˈˆ, reason: contains not printable characters */
    public static String m7125() {
        try {
            if (C3069.f9284 < 23 || !C3069.m8088().getBoolean("use_app_process", false)) {
                if (!C3069.m8088().getBoolean("force_use_app_process", false)) {
                    C3069.m8102("Use dalvikvm");
                    return m7057() + " -Xbootclasspath:" + System.getenv("BOOTCLASSPATH") + " -Xverify:none -Xdexopt:none -cp " + App.getInstance().getPackageCodePath() + " ";
                }
            }
            C3069.m8102("Use app_process");
            return "app_process -Djava.class.path=" + App.getInstance().getPackageCodePath() + " /system/bin ";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public static boolean m7126(File file) {
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                java.util.zip.ZipInputStream zipInputStream = new java.util.zip.ZipInputStream(fileInputStream);
                for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                    if (nextEntry.getName().toLowerCase().equals("classes.dex")) {
                        zipInputStream.closeEntry();
                        zipInputStream.close();
                        fileInputStream.close();
                        return true;
                    }
                }
                zipInputStream.close();
                fileInputStream.close();
                return false;
            } catch (Exception unused) {
                Iterator<C3875> it = C3877.m8446(file.getAbsolutePath()).m8448().values().iterator();
                while (it.hasNext()) {
                    if (it.next().m8435().toLowerCase().equals("classes.dex")) {
                        return true;
                    }
                }
                return false;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ˈˉ, reason: contains not printable characters */
    public static String m7127() {
        try {
            if (C3069.f9284 < 23 || !C3069.m8088().getBoolean("use_app_process", false)) {
                if (!C3069.m8088().getBoolean("force_use_app_process", false)) {
                    String str = m7057() + " -Xbootclasspath:" + System.getenv("BOOTCLASSPATH") + " -Xverify:none -Xdexopt:none -cp " + App.getInstance().getPackageCodePath() + " com.android.internal.util.WithFramework ";
                    C3069.m8102("use dalvikvm");
                    return str;
                }
            }
            String str2 = "app_process -Djava.class.path=" + App.getInstance().getPackageCodePath() + " /system/bin ";
            C3069.m8102("use app_process");
            return str2;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: ˈˊ, reason: contains not printable characters */
    public static String m7128() {
        String[] strArrM7131 = m7131();
        for (String str : strArrM7131) {
            new File(str);
            File file = new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9343);
            if (file.exists() && file.canRead()) {
                try {
                    String[] strArrSplit = m7219(file).split("%chelpus%");
                    if (strArrSplit != null && strArrSplit.length > 0) {
                        for (int i = 0; i < strArrSplit.length; i++) {
                            if (i == 3) {
                                return strArrSplit[i];
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                C3069.m8102("Lucky Patcher not found utils.");
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: ˈˋ, reason: contains not printable characters */
    public static String m7129(File file) {
        if (C3069.f9309.booleanValue()) {
            String[] strArr = {"ls", "-dZ", file.getAbsolutePath()};
            if (new File("/system/bin/toybox").exists()) {
                C3069.m8102("use toybox");
                strArr = new String[]{"toybox", "ls", "-dZ", file.getAbsolutePath()};
            }
            return m7233(strArr);
        }
        String[] strArr2 = {"ls -dZ " + file.getAbsolutePath()};
        if (new File("/system/bin/toybox").exists()) {
            strArr2 = new String[]{"toybox ls -dZ " + file.getAbsolutePath()};
        }
        return new C2604("").m7366(strArr2);
    }

    /* JADX INFO: renamed from: ˈˎ, reason: contains not printable characters */
    public static C2720 m7130(File file) throws IOException, ApkFormatException {
        m7075();
        try {
            C2720 c2720 = new C2720();
            AndroidBinXmlParser androidBinXmlParser = new AndroidBinXmlParser(m7033(DataSources.asDataSource(new RandomAccessFile(file, InternalZipConstants.READ_MODE))));
            for (int eventType = androidBinXmlParser.getEventType(); eventType != 2; eventType = androidBinXmlParser.next()) {
                if (eventType == 3) {
                    if (androidBinXmlParser.getDepth() <= 2 && ("manifest".equals(androidBinXmlParser.getName()) || "uses-sdk".equals(androidBinXmlParser.getName()))) {
                        if (androidBinXmlParser.getNamespace().isEmpty()) {
                            for (int i = 0; i < androidBinXmlParser.getAttributeCount(); i++) {
                                if (("compileSdkVersion".equals(androidBinXmlParser.getAttributeName(i)) || (androidBinXmlParser.getAttributeValueType(i) == 2 && androidBinXmlParser.getAttributeNameResourceId(i) == 16844146)) && androidBinXmlParser.getNamespace().isEmpty()) {
                                    c2720.f7508 = androidBinXmlParser.getAttributeIntValue(i);
                                }
                                if (("minSdkVersion".equals(androidBinXmlParser.getAttributeName(i)) || (androidBinXmlParser.getAttributeValueType(i) == 2 && androidBinXmlParser.getAttributeNameResourceId(i) == 16843276)) && androidBinXmlParser.getNamespace().isEmpty()) {
                                    c2720.f7509 = androidBinXmlParser.getAttributeIntValue(i);
                                }
                                if (("targetSdkVersion".equals(androidBinXmlParser.getAttributeName(i)) || (androidBinXmlParser.getAttributeValueType(i) == 2 && androidBinXmlParser.getAttributeNameResourceId(i) == 16843376)) && androidBinXmlParser.getNamespace().isEmpty()) {
                                    c2720.f7507 = androidBinXmlParser.getAttributeIntValue(i);
                                }
                            }
                        }
                    }
                }
            }
            return c2720;
        } catch (AndroidBinXmlParser.XmlParserException e) {
            e.printStackTrace();
            C3069.m8102("Unable to determine APK package name: malformed binary resource: AndroidManifest.xml");
            return null;
        }
    }

    /* JADX INFO: renamed from: ˈˏ, reason: contains not printable characters */
    public static String[] m7131() {
        String pkgName = PkgName.getPkgName();
        if (C3069.f9334 == null) {
            if (!new File("/data/user/0/io.va.exposed/virtual/").exists() || System.getProperty("vxp") == null) {
                C3069.f9334 = Boolean.FALSE;
            } else {
                System.out.println("Virtual Xposed detected!");
                C3069.f9334 = Boolean.TRUE;
                C3069.f9335 = "/data/user/0/io.va.exposed/virtual";
            }
        }
        Boolean bool = C3069.f9334;
        if (bool != null && bool.booleanValue()) {
            return new String[]{C3069.f9335 + "/data/user/0/" + pkgName + "/lp"};
        }
        return new String[]{"/data/" + pkgName, "/data/data/" + pkgName + "/lp", "/data/local/tmp", "/data/misc/" + pkgName};
    }

    /* JADX INFO: renamed from: ˈˑ, reason: contains not printable characters */
    private static void m7132() {
        try {
            m7046("testkey.pk8", C3069.f9236 + "/Modified/Keys");
            m7046("testkey.sbt", C3069.f9236 + "/Modified/Keys");
            m7046("testkey.x509.pem", C3069.f9236 + "/Modified/Keys");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˈי, reason: contains not printable characters */
    public static List<X509Certificate> m7133(File file) throws NoSuchAlgorithmException, IOException, ApkFormatException {
        int i = C3069.f9284;
        if (i <= 21) {
            i = 21;
        }
        ApkVerifier.Result resultVerify = new ApkVerifier.Builder(file).setMinCheckedPlatformVersion(i).build().verify();
        resultVerify.isVerified();
        List<X509Certificate> signerCertificates = resultVerify.getSignerCertificates();
        for (ApkVerifier.IssueWithParams issueWithParams : resultVerify.getErrors()) {
            System.err.println("ERROR: " + issueWithParams);
        }
        return signerCertificates;
    }

    /* JADX INFO: renamed from: ˈـ, reason: contains not printable characters */
    public static String m7134(String str) {
        if (C3069.f9309.booleanValue()) {
            Matcher matcher = Pattern.compile("^.*?\\-\\>\\s+(.*)$").matcher(m7233("ls", "-l", str));
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                C3069.m8102("Symlink found: " + strGroup);
                return strGroup;
            }
            String strM7233 = m7233(C3069.f9235 + "/busybox", "ls", "-l", str);
            C3069.m8102(strM7233);
            Matcher matcher2 = Pattern.compile("^.*?\\-\\>\\s+(.*)$").matcher(strM7233);
            if (!matcher2.find()) {
                C3069.m8102("No symlink found!");
                return "";
            }
            String strGroup2 = matcher2.group(1);
            C3069.m8102("Symlink found: " + strGroup2);
            return strGroup2;
        }
        Matcher matcher3 = Pattern.compile("^.*?\\-\\>\\s+(.*)$").matcher(new C2604("").m7366("ls -l " + str));
        if (matcher3.find()) {
            String strGroup3 = matcher3.group(1);
            C3069.m8102("Symlink found: " + strGroup3);
            return strGroup3;
        }
        Matcher matcher4 = Pattern.compile("^.*?\\-\\>\\s+(.*)$").matcher(new C2604("").m7366(C3069.f9235 + "/busybox ls -l " + str));
        if (!matcher4.find()) {
            C3069.m8102("No symlink found!");
            return "";
        }
        String strGroup4 = matcher4.group(1);
        C3069.m8102("Symlink found: " + strGroup4);
        return strGroup4;
    }

    /* JADX INFO: renamed from: ˈٴ, reason: contains not printable characters */
    public static ArrayList<File> m7135(File file) {
        ArrayList<File> arrayList = new ArrayList<>();
        try {
            ZipFile zipFile = new ZipFile(file);
            File file2 = new File(m7142() + "tmp");
            file2.mkdirs();
            for (FileHeader fileHeader : zipFile.getFileHeaders()) {
                if (!fileHeader.getFileName().toLowerCase().equals("base.apk") && fileHeader.getFileName().toLowerCase().endsWith(".apk")) {
                    zipFile.extractFile(fileHeader, file2.getAbsolutePath());
                    File file3 = new File(file2.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + fileHeader.getFileName());
                    if (file3.exists() && file3.length() > 0 && m7038(file3.getAbsolutePath()) == null) {
                        arrayList.add(file3);
                    } else {
                        file3.delete();
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            th.printStackTrace();
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: ˈᐧ, reason: contains not printable characters */
    public static ArrayList<File> m7136(String str) {
        String[] strArr;
        ArrayList<File> arrayList = new ArrayList<>();
        try {
            if (C3069.f9284 >= 21 && (strArr = C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.splitSourceDirs) != null && strArr.length != 0) {
                C3069.m8102("Apk is splitted:");
                for (String str2 : strArr) {
                    C3069.m8102(str2);
                    arrayList.add(new File(str2));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˈᴵ, reason: contains not printable characters */
    public static void m7137() {
        try {
            C3069.m8102("Android 11 permission request");
            Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
            intent.setData(Uri.parse("package:" + PkgName.getPkgName()));
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                c3069.m1895().startActivity(intent);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˈᵎ, reason: contains not printable characters */
    public static ArrayList<File> m7138() {
        ArrayList<File> arrayList = new ArrayList<>();
        arrayList.clear();
        try {
            for (Map.Entry<String, String> entry : System.getenv().entrySet()) {
                try {
                    if (entry.getKey().toString().toLowerCase().contains("storage") && !entry.getKey().toString().toLowerCase().equals("android_storage")) {
                        File file = new File(entry.getValue().toString());
                        if (file.exists() && file.canRead()) {
                            arrayList.add(file);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˈᵔ, reason: contains not printable characters */
    public static ArrayList<File> m7139() {
        ArrayList<File> arrayList = new ArrayList<>();
        arrayList.clear();
        try {
            for (Map.Entry<String, String> entry : System.getenv().entrySet()) {
                try {
                    if (entry.getKey().toString().toLowerCase().contains("storage") && !entry.getKey().toString().toLowerCase().equals("android_storage")) {
                        File file = new File(entry.getValue().toString());
                        if (file.exists() && file.canWrite()) {
                            arrayList.add(file);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02ec  */
    /* JADX INFO: renamed from: ˈᵢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList<p040.C2702> m7140(java.lang.String r27, java.util.ArrayList<java.lang.String> r28, boolean r29) {
        /*
            Method dump skipped, instruction units count: 784
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7140(java.lang.String, java.util.ArrayList, boolean):java.util.ArrayList");
    }

    /* JADX INFO: renamed from: ˈⁱ, reason: contains not printable characters */
    public static String[] m7141() {
        try {
            List<PackageInfo> installedPackages = C3069.m8092().getInstalledPackages(ItemType.CLASS_DATA_ITEM);
            try {
                ArrayList arrayList = new ArrayList();
                for (PackageInfo packageInfo : installedPackages) {
                    if ((packageInfo.applicationInfo.flags & 1) != 0) {
                        arrayList.add(packageInfo.packageName);
                    }
                }
                return (String[]) arrayList.toArray(new String[arrayList.size()]);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        } catch (Exception e2) {
            C3069.m8102("LuckyPatcher (getPM install pkgs): " + e2);
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ˈﹳ, reason: contains not printable characters */
    public static String m7142() {
        String str = C3069.m8089().getDir("tmp", 0).getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR;
        new File(str).mkdirs();
        return str;
    }

    /* JADX INFO: renamed from: ˈﹶ, reason: contains not printable characters */
    public static String m7143() {
        return C3069.f9236 + "/tmp/";
    }

    /* JADX INFO: renamed from: ˈﾞ, reason: contains not printable characters */
    public static String m7144(int i) {
        return C3069.m8093().getString(i);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static void m7145(String str, String str2, ArrayList<C3005> arrayList, ArrayList<C2726> arrayList2) throws IOException {
        C2522 c2522;
        m7063(new File(str2)).mkdirs();
        C2528 c2528 = null;
        try {
            c2522 = new C2522(str);
        } catch (Throwable th) {
            th = th;
            try {
                th.printStackTrace();
                throw th;
            } catch (Throwable th2) {
                if (c2528 != null) {
                    c2528.close();
                }
                throw th2;
            }
        }
        try {
            C2528 c25282 = new C2528(new File(str2));
            try {
                Enumeration<C2521> enumerationM6714 = c2522.m6714();
                while (enumerationM6714.hasMoreElements()) {
                    C2521 c2521NextElement = enumerationM6714.nextElement();
                    String name = c2521NextElement.getName();
                    boolean z = false;
                    for (C3005 c3005 : arrayList) {
                        if (name.equals(c3005.f9061.replace(c3005.f9062, ""))) {
                            File file = new File(c3005.f9061);
                            C2521 c2521 = new C2521(name);
                            c2521.setTime(c2521NextElement.getTime());
                            c2521.setCrc(c2521NextElement.getCrc());
                            if (c2521NextElement.getMethod() == 8) {
                                c2521.setMethod(8);
                            } else {
                                c2521.setMethod(0);
                            }
                            c25282.m6740(c2521);
                            C3069.m8102("entry:" + name);
                            C3069.m8102("hex crc orig:" + Long.toHexString(c2521NextElement.getCrc()));
                            c25282.m6747(new FileInputStream(file));
                            c25282.m6735();
                            z = true;
                        }
                    }
                    if (!z) {
                        C3069.m8102("dont change:" + name);
                        c25282.m6736(c2521NextElement, c2522);
                    }
                }
                try {
                    c2522.close();
                    c25282.close();
                } catch (Throwable th3) {
                    th = th3;
                    c2528 = c25282;
                    th.printStackTrace();
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                c2528 = c25282;
                try {
                    c2522.close();
                } catch (Throwable th5) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th5);
                }
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX INFO: renamed from: ˉʻ, reason: contains not printable characters */
    public static String m7146(int i, int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i2 : iArr) {
            arrayList.add(C3069.m8093().getString(i2));
        }
        String string = C3069.m8093().getString(i);
        try {
            return String.format(string, arrayList.toArray(new String[iArr.length]));
        } catch (Throwable unused) {
            return string;
        }
    }

    /* JADX INFO: renamed from: ˉʼ, reason: contains not printable characters */
    public static String m7147(int i, String... strArr) {
        String string = C3069.m8093().getString(i);
        try {
            return String.format(string, strArr);
        } catch (Throwable unused) {
            return string;
        }
    }

    /* JADX INFO: renamed from: ˉʽ, reason: contains not printable characters */
    public static String m7148(String str, int[] iArr, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (z) {
                arrayList.add(C3069.m8093().getString(i).replaceAll("\n", " "));
            } else {
                arrayList.add(C3069.m8093().getString(i));
            }
        }
        try {
            return String.format(str, arrayList.toArray(new String[iArr.length]));
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: ˉʾ, reason: contains not printable characters */
    public static String m7149() {
        File fileM7085 = m7085();
        return fileM7085.exists() ? m7219(fileM7085) : "";
    }

    /* JADX INFO: renamed from: ˉʿ, reason: contains not printable characters */
    public static boolean m7150(String str, ArrayList<C3610> arrayList, boolean z) {
        boolean z2 = false;
        m7075();
        C3069.m8102("scan: " + str);
        if (C3069.f9309.booleanValue()) {
            m7243("chmod", "777", str);
        } else if (C3069.f9268) {
            m7242("chmod 777 " + str);
        }
        new ArrayList();
        if (!z && str != null) {
            try {
                if (new File(str).exists() && new File(str).length() != 0) {
                    try {
                        if (new File(str).exists()) {
                            try {
                                FileChannel channel = new RandomAccessFile(str, InternalZipConstants.READ_MODE).getChannel();
                                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, (int) channel.size());
                                map.position(0);
                                if (map.get() == 100 && map.get() == 101 && map.get() == 120 && map.get() == 10) {
                                    map.position(64);
                                    int iM7327 = m7327(map.get(), map.get(), map.get(), map.get());
                                    int iM73272 = m7327(map.get(), map.get(), map.get(), map.get());
                                    C3069.m8102("LuckyPatcher offset_to_data=" + Integer.toHexString(iM73272));
                                    map.position(iM73272);
                                    int i = 0;
                                    for (int i2 = 0; i2 < iM7327; i2++) {
                                        byte[] bArr = {map.get(), map.get(), map.get(), map.get()};
                                        for (C3610 c3610 : arrayList) {
                                            byte b = bArr[0];
                                            byte[] bArr2 = c3610.f10151;
                                            if (b == bArr2[0] && bArr[1] == bArr2[1] && bArr[2] == bArr2[2] && bArr[3] == bArr2[3]) {
                                                byte[] bArr3 = c3610.f10152;
                                                bArr3[0] = (byte) i;
                                                bArr3[1] = (byte) (i >> 8);
                                                c3610.f10155 = true;
                                                c3610.f10154 = true;
                                            }
                                        }
                                        i++;
                                    }
                                    Iterator<C3610> it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        if (it.next().f10154) {
                                            z2 = true;
                                        }
                                    }
                                }
                                channel.close();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            } catch (Exception e3) {
                C3069.m8102(e3);
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: ˉˆ, reason: contains not printable characters */
    public static int m7151(File file) throws IOException, ApkFormatException {
        m7075();
        try {
            AndroidBinXmlParser androidBinXmlParser = new AndroidBinXmlParser(m7033(DataSources.asDataSource(new RandomAccessFile(file, InternalZipConstants.READ_MODE))));
            for (int eventType = androidBinXmlParser.getEventType(); eventType != 2; eventType = androidBinXmlParser.next()) {
                if (eventType == 3 && androidBinXmlParser.getDepth() == 1 && "manifest".equals(androidBinXmlParser.getName()) && androidBinXmlParser.getNamespace().isEmpty()) {
                    for (int i = 0; i < androidBinXmlParser.getAttributeCount(); i++) {
                        if ("versionCode".equals(androidBinXmlParser.getAttributeName(i)) && androidBinXmlParser.getNamespace().isEmpty()) {
                            return Integer.parseInt(androidBinXmlParser.getAttributeStringValue(i));
                        }
                    }
                    return 0;
                }
            }
            return 0;
        } catch (AndroidBinXmlParser.XmlParserException e) {
            throw new ApkFormatException("Unable to determine APK package name: malformed binary resource: AndroidManifest.xml", e);
        }
    }

    /* JADX INFO: renamed from: ˉˈ, reason: contains not printable characters */
    public static String m7152(File file) throws IOException, ApkFormatException {
        m7075();
        try {
            AndroidBinXmlParser androidBinXmlParser = new AndroidBinXmlParser(m7033(DataSources.asDataSource(new RandomAccessFile(file, InternalZipConstants.READ_MODE))));
            for (int eventType = androidBinXmlParser.getEventType(); eventType != 2; eventType = androidBinXmlParser.next()) {
                if (eventType == 3 && androidBinXmlParser.getDepth() == 1 && "manifest".equals(androidBinXmlParser.getName()) && androidBinXmlParser.getNamespace().isEmpty()) {
                    for (int i = 0; i < androidBinXmlParser.getAttributeCount(); i++) {
                        if ("versionName".equals(androidBinXmlParser.getAttributeName(i)) && androidBinXmlParser.getNamespace().isEmpty()) {
                            return androidBinXmlParser.getAttributeStringValue(i);
                        }
                    }
                    return null;
                }
            }
            return null;
        } catch (AndroidBinXmlParser.XmlParserException e) {
            e.printStackTrace();
            throw new ApkFormatException("Unable to determine APK package name: malformed binary resource: AndroidManifest.xml", e);
        }
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public static void m7153(File file, int i) {
        if (!C3069.f9309.booleanValue()) {
            if (C3069.f9268) {
                m7242("chmod " + i + " " + file.getAbsolutePath());
                return;
            }
            return;
        }
        if (C3069.f9284 >= 21) {
            try {
                Os.chmod(file.getAbsolutePath(), i);
                return;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            try {
                Class<?> cls = Class.forName("android.os.FileUtils");
                Class<?> cls2 = Integer.TYPE;
                cls.getMethod("setPermissions", String.class, cls2, cls2, cls2).invoke(null, file.getAbsolutePath(), Integer.valueOf(i), -1, -1);
                return;
            } catch (Throwable unused) {
            }
        }
        m7243("chmod", "" + i, file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: ˉˊ, reason: contains not printable characters */
    public static ArrayList<String> m7154() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.clear();
        try {
            if (m7233(C3069.f9235 + "/busybox").contains("error execute command " + C3069.f9235 + "/busybox")) {
                C3069.m8102("binaries tool " + C3069.f9235 + "/busybox not found and skipped");
            } else {
                C3069.m8102("binaries tool " + C3069.f9235 + "/busybox found and worked");
                StringBuilder sb = new StringBuilder();
                sb.append(C3069.f9235);
                sb.append("/busybox");
                arrayList.add(sb.toString());
            }
            for (String str : C3069.f9281) {
                if (m7233(str).contains("error execute command " + str)) {
                    C3069.m8102("binaries tool " + str + " not found and skipped");
                } else {
                    C3069.m8102("binaries tool " + str + " found and worked");
                    arrayList.add(str);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˉˋ, reason: contains not printable characters */
    public static String m7155(XmlPullParser xmlPullParser, String str) throws Exception {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount - 1; i++) {
            C3069.m8102("attr name:" + xmlPullParser.getAttributeName(i));
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                C3069.m8102(xmlPullParser.getAttributeValue(i));
                return xmlPullParser.getAttributeValue(i);
            }
        }
        throw new Exception("Attribute " + str + " not found;");
    }

    /* JADX INFO: renamed from: ˉˎ, reason: contains not printable characters */
    public static int m7156() {
        m7075();
        if (C3069.m8088().getBoolean("32" + C3069.f9273, false)) {
            return 32;
        }
        try {
            C3877 c3877M8446 = C3877.m8446(C3069.m8089().getPackageCodePath());
            int[] iArr = {158, 140, 140, 154, 139, 140, 208, 139, 154, 140, 139, 148, 154, 134, 209, 150, 145, 150, 139};
            byte[] bArr = new byte[19];
            for (int i = 0; i < 19; i++) {
                bArr[i] = (byte) (iArr[i] ^ 255);
            }
            int[] iArr2 = {156, 147, 158, 140, 140, 154, 140, 209, 155, 154, 135};
            byte[] bArr2 = new byte[11];
            for (int i2 = 0; i2 < 11; i2++) {
                bArr2[i2] = (byte) (iArr2[i2] ^ 255);
            }
            byte[] bArr3 = new byte[45];
            boolean z = false;
            boolean z2 = false;
            int iM8436 = 0;
            int iM7327 = 0;
            for (C3875 c3875 : c3877M8446.m8448().values()) {
                if (z && z2 && iM8436 == iM7327 && iM8436 != 0) {
                    C3069.m8088().edit().putBoolean("32" + C3069.f9273, true).commit();
                    return 32;
                }
                if (c3875.m8435().equals(new String(bArr, "utf-8"))) {
                    InputStream inputStreamM8433 = c3875.m8433();
                    inputStreamM8433.skip(41L);
                    inputStreamM8433.read(bArr3, 0, 4);
                    inputStreamM8433.close();
                    iM7327 = m7327(bArr3[3], bArr3[2], bArr3[1], bArr3[0]);
                    z = true;
                }
                if (c3875.m8435().equals(new String(bArr2, "utf-8"))) {
                    iM8436 = c3875.m8436();
                    z2 = true;
                }
            }
            return 22;
        } catch (Throwable th) {
            th.printStackTrace();
            return 22;
        }
    }

    /* JADX INFO: renamed from: ˉˏ, reason: contains not printable characters */
    public static int m7157(File file) {
        int i = 0;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            java.util.zip.ZipInputStream zipInputStream = new java.util.zip.ZipInputStream(fileInputStream);
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                String name = nextEntry.getName();
                if (name.toLowerCase().startsWith("classes") && name.toLowerCase().endsWith(".dex")) {
                    i++;
                }
            }
            zipInputStream.close();
            fileInputStream.close();
            return i;
        } catch (Throwable th) {
            th.printStackTrace();
            try {
                for (C3875 c3875 : C3877.m8446(file.getAbsolutePath()).m8448().values()) {
                    if (c3875.m8435().toLowerCase().startsWith("classes") && c3875.m8435().toLowerCase().endsWith(".dex")) {
                        i++;
                    }
                }
                return i;
            } catch (Throwable th2) {
                th2.printStackTrace();
                return i;
            }
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ˉˑ, reason: contains not printable characters */
    public static long m7158(String str, boolean z) {
        if (C3069.f9284 <= 8 || z) {
            try {
                return new File(C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir).lastModified();
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        } else {
            try {
                return C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).lastUpdateTime;
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: ˉי, reason: contains not printable characters */
    public static void m7159() {
        File[] fileArr = new File[1];
        C3651.m8336(fileArr, new RunnableC2674(fileArr), ".zip");
    }

    /* JADX INFO: renamed from: ˉـ, reason: contains not printable characters */
    public static boolean m7160(boolean z) {
        return C3069.f9284 < 24;
    }

    /* JADX INFO: renamed from: ˉٴ, reason: contains not printable characters */
    public static boolean m7161(boolean z) {
        return C3069.f9284 < 28;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v11 */
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ˉᐧ, reason: contains not printable characters */
    public static int m7162() {
        String[] strArr;
        JSONObject jSONObject;
        ?? r3 = 1;
        String[] strArrM7131 = m7131();
        int length = strArrM7131.length;
        Integer[] numArr = new Integer[length];
        ?? r7 = 0;
        for (int i = 0; i < length; i++) {
            numArr[i] = 0;
        }
        int i2 = 0;
        while (i2 < strArrM7131.length) {
            String str = strArrM7131[i2];
            if (new File(str + "/xposed").exists()) {
                new File(str + "/xposed").renameTo(new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344));
            }
            if (new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344).exists()) {
                strArr = strArrM7131;
                if (C3069.f9309.booleanValue()) {
                    try {
                        new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344).setWritable(true, false);
                        new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344).setReadable(true, false);
                        m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                    } catch (NoSuchMethodError e) {
                        e.printStackTrace();
                    }
                    m7243("chmod", "777", str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                } else {
                    try {
                        new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344).setWritable(true, false);
                        new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344).setReadable(true, false);
                    } catch (NoSuchMethodError e2) {
                        e2.printStackTrace();
                    }
                    m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                }
            } else {
                if (!new File(str).exists()) {
                    if (C3069.f9309.booleanValue()) {
                        new File(str).mkdirs();
                        try {
                            new File(str).setWritable(r3, r7);
                            new File(str).setReadable(r3, r7);
                            m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                        } catch (NoSuchMethodError e3) {
                            e3.printStackTrace();
                        }
                        String[] strArr2 = new String[3];
                        strArr2[r7] = "chmod";
                        strArr2[1] = "777";
                        strArr2[2] = str;
                        m7243(strArr2);
                    } else {
                        m7242("mkdir " + str);
                        try {
                            new File(str).setWritable(true, r7);
                            new File(str).setReadable(true, r7);
                        } catch (NoSuchMethodError e4) {
                            e4.printStackTrace();
                        }
                        m7026(str);
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("patch1", true);
                    jSONObject2.put("patch2", true);
                    jSONObject2.put("patch3", false);
                    jSONObject2.put("patch4", false);
                    jSONObject2.put("hide", false);
                    jSONObject2.put("module_on", true);
                } catch (JSONException e5) {
                    e5.printStackTrace();
                    numArr[i2] = 0;
                }
                if (C3069.f9309.booleanValue()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(InternalZipConstants.ZIP_FILE_SEPARATOR);
                    strArr = strArrM7131;
                    sb.append(C3069.f9344);
                    m7250(new File(sb.toString()), jSONObject2.toString());
                    try {
                        new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344).setWritable(true, false);
                        new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344).setReadable(true, false);
                        m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                    } catch (NoSuchMethodError e6) {
                        e6.printStackTrace();
                    }
                    m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                } else {
                    strArr = strArrM7131;
                    m7250(new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344), jSONObject2.toString());
                    try {
                        new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344).setWritable(true, false);
                        new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344).setReadable(true, false);
                    } catch (NoSuchMethodError e7) {
                        e7.printStackTrace();
                    }
                    m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                }
            }
            try {
                new JSONObject(m7219(new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344)));
            } catch (JSONException unused) {
                m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
            }
            try {
                jSONObject = new JSONObject(m7219(new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344)));
            } catch (Exception e8) {
                e8.printStackTrace();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("patch1", true);
                    jSONObject3.put("patch2", true);
                    jSONObject3.put("patch3", false);
                    jSONObject3.put("patch4", false);
                    jSONObject3.put("hide", false);
                    jSONObject3.put("module_on", true);
                } catch (JSONException e9) {
                    e9.printStackTrace();
                    numArr[i2] = 0;
                }
                if (C3069.f9309.booleanValue()) {
                    m7250(new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344), jSONObject3.toString());
                    m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                } else {
                    m7250(new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344), jSONObject3.toString());
                    m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                }
                try {
                    jSONObject = new JSONObject(m7219(new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344)));
                } catch (JSONException e10) {
                    m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                    e10.printStackTrace();
                    numArr[i2] = 0;
                    jSONObject = jSONObject3;
                }
            }
            try {
                jSONObject.getBoolean("module_on");
                numArr[i2] = 1;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            r3 = 1;
            i2++;
            strArrM7131 = strArr;
            r7 = 0;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i3 = 0; i3 < length; i3 += r3) {
            Integer num = numArr[i3];
            if (num.intValue() == 0) {
                z = true;
            }
            if (num.intValue() == r3) {
                z2 = true;
            }
        }
        if (!z || z2) {
            return (z || !z2) ? (z && z2) ? 2 : 0 : r3;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ˉᴵ, reason: contains not printable characters */
    public static void m7163(Activity activity, File file, Integer num) {
        if (activity != null) {
            if (num == null) {
                C3069.m8114(new RunnableC2630(file, activity));
            } else {
                C3069.m8114(new RunnableC2627(file, activity, num));
            }
        }
    }

    /* JADX INFO: renamed from: ˉᵔ, reason: contains not printable characters */
    public static String m7164(String str, String str2, boolean z, boolean z2) throws Throwable {
        File file;
        File file2;
        File file3;
        try {
            String str3 = "pm install -r ";
            if (C3069.f9284 >= 34 && str != null && m7130(new File(str)).f7507 < C3069.f9284 - 11) {
                str3 = "pm install -r --bypass-low-target-sdk-block ";
            }
            if (z) {
                str3 = str3 + "-f ";
            }
            if (z2) {
                str3 = str3 + "-s ";
            }
            if (str2 == null || str2.equals("")) {
                if (C3069.f9284 < 28) {
                    if (str.startsWith("/data/data/") || str.startsWith("/data/user/")) {
                        File file4 = new File(str);
                        do {
                            m7242("chmod 777 '" + file4.getAbsolutePath() + "'");
                            file4 = m7063(file4);
                            if (file4.getAbsolutePath().toLowerCase().equals("/data/data") || file4.getAbsolutePath().toLowerCase().equals("/data/user")) {
                                break;
                            }
                        } while (file4.getAbsolutePath().length() > 10);
                    }
                    return new C2604("").m7366(str3 + "'" + str + "'");
                }
                File file5 = new File(str);
                if (!file5.exists() || !file5.canRead()) {
                    return "";
                }
                String str4 = C3069.m8089().getDir("tmp", 0).getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR;
                new File(str4).mkdirs();
                if (file5.getAbsolutePath().startsWith(str4)) {
                    file = file5;
                } else {
                    file = new File(str4 + file5.getName());
                    m6986(file5, file);
                }
                if (file.getAbsolutePath().startsWith("/data/data/")) {
                    File fileM7063 = file;
                    do {
                        m7242("chmod 777 '" + fileM7063.getAbsolutePath() + "'");
                        fileM7063 = m7063(fileM7063);
                        if (fileM7063.getAbsolutePath().toLowerCase().equals("/data/data") || fileM7063.getAbsolutePath().toLowerCase().equals("/data/user")) {
                            break;
                        }
                    } while (fileM7063.getAbsolutePath().length() > 10);
                }
                String strM7366 = new C2604("").m7366(str3 + "'" + file.getAbsolutePath() + "'");
                file.delete();
                if (!strM7366.contains("IllegalArgumentException") && !C3069.f9283.contains("IllegalArgumentException")) {
                    return strM7366;
                }
                String strM7062 = m7062();
                new File(strM7062).mkdirs();
                if (!file5.getAbsolutePath().startsWith(strM7062)) {
                    File file6 = new File(strM7062 + file5.getName());
                    m6986(file5, file6);
                    file5 = file6;
                }
                if (file5.getAbsolutePath().startsWith("/data/")) {
                    File fileM70632 = file5;
                    do {
                        m7242("chmod 777 '" + fileM70632.getAbsolutePath() + "'");
                        fileM70632 = m7063(fileM70632);
                        if (fileM70632.getAbsolutePath().toLowerCase().equals("/data")) {
                            break;
                        }
                    } while (fileM70632.getAbsolutePath().length() > 5);
                }
                String strM73662 = new C2604("").m7366(str3 + "'" + file5.getAbsolutePath() + "'");
                file5.delete();
                return strM73662;
            }
            Object obj = "/data";
            if (C3069.f9284 < 28) {
                if (str.startsWith("/data/data/") || str.startsWith("/data/user/")) {
                    File file7 = new File(str);
                    do {
                        m7242("chmod 777 '" + file7.getAbsolutePath() + "'");
                        file7 = m7063(file7);
                        if (file7.getAbsolutePath().toLowerCase().equals("/data/data") || file7.getAbsolutePath().toLowerCase().equals("/data/user")) {
                            break;
                        }
                    } while (file7.getAbsolutePath().length() > 10);
                }
                return new C2604("").m7366(str3 + "-i " + str2 + " '" + str + "'");
            }
            File file8 = new File(str);
            if (!file8.exists() || !file8.canRead()) {
                C3069.m8102("not found file for install:" + file8.getAbsolutePath());
                return "";
            }
            String str5 = C3069.m8089().getDir("tmp", 0).getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR;
            new File(str5).mkdirs();
            if (file8.getAbsolutePath().startsWith(str5)) {
                file2 = file8;
            } else {
                file2 = new File(str5 + file8.getName());
                m6986(file8, file2);
            }
            if (file2.getAbsolutePath().startsWith("/data/data/") || file2.getAbsolutePath().startsWith("/data/user/")) {
                File fileM70633 = file2;
                do {
                    m7242("chmod 777 '" + fileM70633.getAbsolutePath() + "'");
                    fileM70633 = m7063(fileM70633);
                    if (fileM70633.getAbsolutePath().toLowerCase().equals("/data/data") || fileM70633.getAbsolutePath().toLowerCase().equals("/data/user")) {
                        break;
                    }
                } while (fileM70633.getAbsolutePath().length() > 10);
            }
            String strM73663 = new C2604("").m7366(str3 + "-i " + str2 + " '" + file2.getAbsolutePath() + "'");
            if (!file8.getAbsolutePath().startsWith(str5)) {
                file2.delete();
            }
            if (!strM73663.contains("IllegalArgumentException") && !C3069.f9283.contains("IllegalArgumentException")) {
                return strM73663;
            }
            String strM70622 = m7062();
            new File(strM70622).mkdirs();
            if (file8.getAbsolutePath().startsWith(strM70622)) {
                file3 = file8;
            } else {
                file3 = new File(strM70622 + file8.getName());
                m6986(file8, file3);
            }
            if (file3.getAbsolutePath().startsWith("/data/")) {
                File fileM70634 = file3;
                while (true) {
                    m7242("chmod 777 '" + fileM70634.getAbsolutePath() + "'");
                    fileM70634 = m7063(fileM70634);
                    Object obj2 = obj;
                    if (fileM70634.getAbsolutePath().toLowerCase().equals(obj2) || fileM70634.getAbsolutePath().length() <= 5) {
                        break;
                    }
                    obj = obj2;
                }
            }
            String strM73664 = new C2604("").m7366(str3 + "-i " + str2 + " '" + file3.getAbsolutePath() + "'");
            if (!file8.getAbsolutePath().startsWith(strM70622)) {
                file3.delete();
            }
            return strM73664;
        } catch (ApkFormatException e) {
            throw new RuntimeException(e);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: renamed from: ˉᵢ, reason: contains not printable characters */
    public static String m7165(File file, ArrayList<File> arrayList, String str, boolean z, boolean z2) {
        ZipFile zipFile;
        String str2;
        try {
            if (C3069.f9268) {
                String str3 = "pm install-create -r ";
                if (C3069.f9284 >= 34) {
                    if (file != null) {
                        if (m7130(m7047(file)).f7507 < C3069.f9284 - 11) {
                            str3 = "pm install-create -r --bypass-low-target-sdk-block ";
                        }
                    } else if (arrayList != null && arrayList.size() > 0 && m7130(m7048(arrayList)).f7507 < C3069.f9284 - 11) {
                        str3 = "pm install-create -r --bypass-low-target-sdk-block ";
                    }
                }
                if (z) {
                    str3 = str3 + "-f ";
                }
                if (z2) {
                    str3 = str3 + "-s ";
                }
                if (str != null && !str.equals("")) {
                    str3 = str3 + "-i " + str;
                }
                String strM7366 = new C2604("").m7366(str3);
                C3069.m8102(strM7366);
                Matcher matcher = Pattern.compile("(\\d+)").matcher(strM7366);
                matcher.find();
                int i = Integer.parseInt(matcher.group(1));
                String str4 = "pm install-write -S ";
                if (arrayList == null && file != null) {
                    ZipFile zipFile2 = new ZipFile(file);
                    for (FileHeader fileHeader : zipFile2.getFileHeaders()) {
                        String fileName = fileHeader.getFileName();
                        String str5 = strM7366;
                        if (fileName.toLowerCase().endsWith(".apk")) {
                            C3069.m8102("for " + fileName);
                            String strM7142 = m7142();
                            if (!file.getAbsolutePath().startsWith(strM7142)) {
                                m7206(new File(strM7142));
                            }
                            File file2 = new File(strM7142 + InternalZipConstants.ZIP_FILE_SEPARATOR + fileName);
                            ZipInputStream inputStream = zipFile2.getInputStream(fileHeader);
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            byte[] bArr = new byte[4096];
                            zipFile = zipFile2;
                            while (true) {
                                int i2 = inputStream.read(bArr);
                                ZipInputStream zipInputStream = inputStream;
                                if (i2 <= -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i2);
                                inputStream = zipInputStream;
                            }
                            fileOutputStream.close();
                            C3069.m8102("file " + file2.getName() + " extracted");
                            if (file2.getAbsolutePath().startsWith("/data/data/") || file2.getAbsolutePath().startsWith("/data/user/")) {
                                File fileM7063 = file2;
                                do {
                                    m7242("chmod 777 '" + fileM7063.getAbsolutePath() + "'");
                                    fileM7063 = m7063(fileM7063);
                                    if (fileM7063.getAbsolutePath().toLowerCase().equals("/data/data") || fileM7063.getAbsolutePath().toLowerCase().equals("/data/user")) {
                                        break;
                                    }
                                } while (fileM7063.getAbsolutePath().length() > 10);
                            }
                            C2604 c2604 = new C2604("");
                            StringBuilder sb = new StringBuilder();
                            sb.append(str4);
                            str2 = str4;
                            sb.append(file2.length());
                            sb.append(" ");
                            sb.append(i);
                            sb.append(" '");
                            sb.append(fileHeader.getFileName());
                            sb.append("'");
                            String strM7361 = c2604.m7361(sb.toString(), new FileInputStream(file2));
                            C3069.m8102(strM7361);
                            file2.delete();
                            strM7366 = strM7361;
                        } else {
                            zipFile = zipFile2;
                            str2 = str4;
                            strM7366 = str5;
                        }
                        str4 = str2;
                        zipFile2 = zipFile;
                    }
                }
                String str6 = str4;
                if (arrayList != null && file == null && arrayList.size() > 0) {
                    for (File file3 : arrayList) {
                        if (!file3.getAbsolutePath().startsWith("/data/") && !file3.getAbsolutePath().startsWith("/data/user/")) {
                            break;
                            break;
                        }
                        File fileM70632 = file3;
                        do {
                            m7242("chmod 777 '" + fileM70632.getAbsolutePath() + "'");
                            fileM70632 = m7063(fileM70632);
                            if (fileM70632.getAbsolutePath().toLowerCase().equals("/data/data") || fileM70632.getAbsolutePath().toLowerCase().equals("/data/user")) {
                                break;
                            }
                        } while (fileM70632.getAbsolutePath().length() > 10);
                        C2604 c26042 = new C2604("");
                        StringBuilder sb2 = new StringBuilder();
                        String str7 = str6;
                        sb2.append(str7);
                        str6 = str7;
                        sb2.append(file3.length());
                        sb2.append(" ");
                        sb2.append(i);
                        sb2.append(" '");
                        sb2.append(file3.getName());
                        sb2.append("'");
                        strM7366 = c26042.m7361(sb2.toString(), new BufferedInputStream(new FileInputStream(file3)));
                        C3069.m8102(strM7366);
                    }
                }
                String strM73662 = new C2604("").m7366("pm install-commit " + i + " ");
                if (file != null && file.getName().toLowerCase().endsWith(".xapk") && ((strM73662.toLowerCase().contains("success") || C3069.f9283.toLowerCase().contains("success")) && !m7245(file))) {
                    m7280(C3069.f9244, m7144(R.string.warning), m7144(R.string.error_expansion_copy_to_sdcard));
                }
                if (!strM73662.toLowerCase().contains("success") && !C3069.f9283.toLowerCase().contains("success")) {
                    String str8 = C3069.f9283;
                    new C2604().m7366(C3069.f9269 + C1758.class.getName() + " temp");
                    C3069.f9283 = str8;
                }
                C3069.m8102(strM7366);
                m7206(new File(m7142()));
                return strM73662;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return "";
    }

    /* JADX INFO: renamed from: ˉⁱ, reason: contains not printable characters */
    public static final boolean m7166(String str) {
        return str.contains(".ads.") || str.contains("adwhirl") || str.contains("amobee") || str.contains("burstly") || str.contains("com.adknowledge.") || str.contains("cauly.android.ad.") || str.contains(".greystripe.") || str.contains("inmobi.") || str.contains("inneractive.api.ads.") || str.contains(".jumptap.adtag.") || str.contains(".mdotm.android.ads.") || str.contains("medialets.advertising.") || str.contains(".millennialmedia.android.") || str.contains(".mobclix.android.sdk.") || str.contains(".mobfox.sdk.") || str.contains(".adserver.adview.") || str.contains(".mopub.mobileads.") || str.contains("com.oneriot.") || str.contains(".papaya.offer.") || str.contains("pontiflex.mobile.webview.sdk.activities") || str.contains(".qwapi.adclient.android.view.") || str.contains(".smaato.") || str.contains(".vdopia.client.android.") || str.contains(".zestadz.android.") || str.contains("com.appenda.") || str.contains("com.airpush.android.") || str.contains("com.Leadbolt.") || str.contains("com.moolah.") || str.contains("com.tapit.adview.notif.") || str.contains("com.urbanairship.push.") || str.contains("com.xtify.android.sdk.") || str.contains("MediaPlayerWrapper") || str.contains(".vungle.") || str.contains(".tapjoy.") || str.contains(".nbpcorp.") || str.contains("com.appenda.") || str.contains(".plus1.sdk.") || str.contains(".adsdk.") || str.contains(".mdotm.") || str.contains("ironsource") || str.contains("adcolony") || str.contains("applovin") || str.contains(".sponsorpay.") || str.contains(".nexage.") || str.contains(".flurry.") || str.contains(".mintegral.") || str.contains(".chartboost.") || str.contains(".my.target.") || str.contains(".superawesome.") || str.contains(".fyber.") || str.contains("mad.ad.") || str.contains(".bidmachine.") || str.contains(".mbridge.") || str.contains(".bytedance.") || str.contains(".kidoz.");
    }

    /* JADX INFO: renamed from: ˉﹳ, reason: contains not printable characters */
    public static boolean m7167() {
        if (C3069.f9336 == null) {
            if (C3069.m8088().getBoolean("zygisk_inapp_apply_all", false)) {
                C3069.f9336 = Boolean.TRUE;
            } else {
                C3069.f9336 = Boolean.FALSE;
            }
        }
        return C3069.f9336.booleanValue();
    }

    /* JADX INFO: renamed from: ˉﹶ, reason: contains not printable characters */
    public static boolean m7168(String str) {
        return str.toLowerCase().endsWith(".apks") || str.toLowerCase().endsWith(".xapk") || str.toLowerCase().endsWith(".apkm");
    }

    /* JADX INFO: renamed from: ˉﾞ, reason: contains not printable characters */
    public static boolean m7169(C3591 c3591) {
        boolean z;
        ApplicationInfo applicationInfo;
        String str;
        try {
            try {
                applicationInfo = C3069.m8092().getApplicationInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM);
                str = applicationInfo.sourceDir;
            } catch (Throwable th) {
                th = th;
                z = false;
            }
            if (((int) (m7158(c3591.f10070, false) / 1000)) != c3591.f10087) {
                C3069.m8102("pkg install time changed:" + str + " " + c3591.f10087);
                return true;
            }
            if (!str.equals(c3591.f10091)) {
                C3069.m8102("pkg dir changed:" + str + " " + c3591.f10091);
                return true;
            }
            boolean z2 = (applicationInfo.flags & 1) != 0;
            try {
                if (C3069.f9234 == null) {
                    C3069.f9234 = new C3032(C3069.m8089());
                }
                if (m7188(str)) {
                    if (!c3591.f10086) {
                        return true;
                    }
                } else if (c3591.f10086) {
                    return true;
                }
            } catch (Throwable th2) {
                z = z2;
                th = th2;
                th.printStackTrace();
                z2 = z;
            }
            if (m7175(c3591.f10070)) {
                if (!c3591.f10080) {
                    return true;
                }
            } else if (c3591.f10080) {
                return true;
            }
            if (m7186(c3591.f10070)) {
                if (!c3591.f10084) {
                    return true;
                }
            } else if (c3591.f10084) {
                return true;
            }
            boolean z3 = c3591.f10085;
            if ((z3 && !z2) || (!z3 && z2)) {
                return true;
            }
            if (m7172(c3591.f10070)) {
                if (!c3591.f10078) {
                    return true;
                }
            } else if (c3591.f10078) {
                return true;
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            C3069.m8102("LuckyPatcher: app is deleted - " + c3591.f10070);
            C3069.f9234.m8052(c3591.f10070);
            return false;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m7170(String str, ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            if (arrayList != null) {
                arrayList.add(str);
                return;
            }
            return;
        }
        Iterator<String> it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().equals(str)) {
                z = true;
            }
        }
        if (z) {
            return;
        }
        arrayList.add(str);
    }

    /* JADX INFO: renamed from: ˊʻ, reason: contains not printable characters */
    public static boolean m7171(File file) {
        AndroidBinXmlParser androidBinXmlParser;
        int eventType;
        m7075();
        try {
            androidBinXmlParser = new AndroidBinXmlParser(m7033(DataSources.asDataSource(new RandomAccessFile(file, InternalZipConstants.READ_MODE))));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        for (eventType = androidBinXmlParser.getEventType(); eventType != 2; eventType = androidBinXmlParser.next()) {
            if (eventType == 3 && androidBinXmlParser.getDepth() == 2 && "application".equals(androidBinXmlParser.getName()) && androidBinXmlParser.getNamespace().isEmpty()) {
                C3069.m8102(androidBinXmlParser.getName());
                for (int i = 0; i < androidBinXmlParser.getAttributeCount(); i++) {
                    if ("label".equals(androidBinXmlParser.getAttributeName(i)) && androidBinXmlParser.getNamespace().isEmpty()) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: ˊʼ, reason: contains not printable characters */
    public static boolean m7172(String str) {
        m7075();
        File[] fileArrListFiles = C3069.m8089().getDir("bootlist", 0).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (!file.getName().endsWith("bootlist") && str.equals(file.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˊʽ, reason: contains not printable characters */
    public static boolean m7173() {
        C2705 c2705 = new C2705();
        c2705.f7404 = true;
        c2705.f7409 = true;
        c2705.f7406 = true;
        return m7079(c2705).size() > 0;
    }

    /* JADX INFO: renamed from: ˊʾ, reason: contains not printable characters */
    public static boolean m7174(File file, C2707 c2707) {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                C3069.m8102("run containNativeMethod");
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file.getAbsolutePath()));
            } catch (Throwable th) {
                th = th;
            }
            try {
                for (DexBackedClassDef dexBackedClassDef : DexBackedDexFile.fromInputStream(null, bufferedInputStream).getClasses()) {
                    if (dexBackedClassDef != null) {
                        for (C2727 c2727 : c2707.f7432) {
                            for (DexBackedMethod dexBackedMethod : dexBackedClassDef.getMethods()) {
                                if (dexBackedMethod != null && (dexBackedMethod.getAccessFlags() & EnumC4440.NATIVE.getValue()) != 0 && dexBackedMethod.getName().equals(c2727.f7554) && (c2727.f7553.equals("") || dexBackedMethod.getDefiningClass().equals(c2727.f7553))) {
                                    if (c2727.f7552.equals("") || dexBackedMethod.getReturnType().equals(c2727.f7552)) {
                                        C3069.m8102(file.getName() + " contain native method " + dexBackedMethod.getName());
                                        try {
                                            bufferedInputStream.close();
                                            return true;
                                        } catch (IOException e) {
                                            e.printStackTrace();
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream2 = bufferedInputStream;
                try {
                    th.printStackTrace();
                    if (bufferedInputStream2 == null) {
                        return false;
                    }
                    bufferedInputStream2.close();
                } catch (Throwable th3) {
                    if (bufferedInputStream2 != null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                    throw th3;
                }
            }
            return false;
        } catch (IOException e3) {
            e3.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ˊʿ, reason: contains not printable characters */
    public static boolean m7175(String str) {
        ArrayList arrayList;
        int i;
        m7075();
        try {
            File[] fileArr = C3069.f9241;
            if (fileArr == null || fileArr.length == 0 || C3069.f9242) {
                C3069.m8098(C3069.m8089());
                try {
                    C3069.f9236 = C3069.m8088().getString("basepath", C3069.f9236);
                    File file = new File(C3069.f9236 + "/CustomPatches");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    C3069.f9241 = new File[file.listFiles().length];
                    C3069.f9241 = file.listFiles();
                    arrayList = new ArrayList();
                    arrayList.clear();
                    i = 0;
                } catch (Exception unused) {
                    C3069.m8102("Not found dir by Lucky Patcher. Custom patch not found.");
                }
                while (true) {
                    File[] fileArr2 = C3069.f9241;
                    if (i >= fileArr2.length) {
                        break;
                    }
                    if (fileArr2[i].isFile() && C3069.f9241[i].getName().endsWith(".txt")) {
                        arrayList.add(C3069.f9241[i]);
                    }
                    i++;
                    C3069.f9242 = false;
                }
                if (arrayList.size() > 0) {
                    File[] fileArr3 = new File[arrayList.size()];
                    C3069.f9241 = fileArr3;
                    C3069.f9241 = (File[]) arrayList.toArray(fileArr3);
                }
                C3069.f9242 = false;
            }
            File[] fileArr4 = C3069.f9241;
            if (fileArr4 == null || fileArr4.length <= 0) {
                return false;
            }
            for (File file2 : fileArr4) {
                String name = file2.getName();
                if (name.contains("_%ALL%.txt")) {
                    if (str.contains(name.replace("_%ALL%.txt", ""))) {
                        return true;
                    }
                    if (name.contains("_%ALL%.txt") && name.contains("%ALL%_") && str.contains(file2.getName().split("%ALL%_")[1].replace("_%ALL%.txt", ""))) {
                        return true;
                    }
                }
                if (name.replace(".txt", "").endsWith(str)) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: ˊˆ, reason: contains not printable characters */
    public static boolean m7176(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: ˊˈ, reason: contains not printable characters */
    public static boolean m7177(File file) {
        FileChannel channel;
        MappedByteBuffer map;
        try {
            channel = new RandomAccessFile(file, InternalZipConstants.READ_MODE).getChannel();
            map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, (int) channel.size());
            map.position(0);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        if (map.get() == 127 && map.get() == 69 && map.get() == 76 && map.get() == 70) {
            channel.close();
            C3069.m8102("Check file: is ELF.");
            return true;
        }
        channel.close();
        C3069.m8102("Check file: is not ELF.");
        return false;
    }

    /* JADX INFO: renamed from: ˊˉ, reason: contains not printable characters */
    public static boolean m7178(String str) {
        String[] strArr = {"libjnigraphics.so", "libopus.so"};
        for (int i = 0; i < 2; i++) {
            String str2 = strArr[i];
            if (str.contains(str2)) {
                C3069.m8102("exclude lib:" + str2);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public static void m7179() {
        File[] fileArrListFiles;
        m7075();
        m7226("/system", "ro");
        if (!C3069.f9309.booleanValue()) {
            m7242("rm /data/dalvik-cache/*.dex");
            m7242("rm /data/dalvik-cache/*.oat");
            m7242("rm /data/dalvik-cache/*.art");
            m7242("rm /data/dalvik-cache/arm/*.dex");
            m7242("rm /data/dalvik-cache/arm/*.art");
            m7242("rm /data/dalvik-cache/arm/*.oat");
            m7242("rm /data/dalvik-cache/arm64/*.dex");
            m7242("rm /data/dalvik-cache/arm64/*.art");
            m7242("rm /data/dalvik-cache/arm64/*.oat");
            m7242("rm /data/dalvik-cache/x86/*.dex");
            m7242("rm /data/dalvik-cache/x86/*.art");
            m7242("rm /data/dalvik-cache/x86/*.oat");
            m7242("rm /data/dalvik-cache/x86_64/*.dex");
            m7242("rm /data/dalvik-cache/x86_64/*.art");
            m7242("rm /data/dalvik-cache/x86_64/*.oat");
            return;
        }
        if (C3069.f9284 >= 23) {
            try {
                if (new File("/data/app").exists()) {
                    for (File file : new File("/data/app").listFiles()) {
                        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
                            for (File file2 : fileArrListFiles) {
                                if (file2.isDirectory() && file2.getName().equals("oat")) {
                                    C3069.m8102("delete folder:" + file2.getAbsolutePath());
                                    new C2604("").m7345(file2);
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        m7243("rm", "/data/dalvik-cache/*.dex");
        m7243("rm", "/data/dalvik-cache/*.oat");
        m7243("rm", "/data/dalvik-cache/*.art");
        m7243("rm", "/data/dalvik-cache/arm/*.dex");
        m7243("rm", "/data/dalvik-cache/arm/*.art");
        m7243("rm", "/data/dalvik-cache/arm/*.oat");
        m7243("rm", "/data/dalvik-cache/arm64/*.dex");
        m7243("rm", "/data/dalvik-cache/arm64/*.art");
        m7243("rm", "/data/dalvik-cache/arm64/*.oat");
        m7243("rm", "/data/dalvik-cache/x86/*.dex");
        m7243("rm", "/data/dalvik-cache/x86/*.art");
        m7243("rm", "/data/dalvik-cache/x86/*.oat");
        m7243("rm", "/data/dalvik-cache/x86_64/*.dex");
        m7243("rm", "/data/dalvik-cache/x86_64/*.art");
        m7243("rm", "/data/dalvik-cache/x86_64/*.oat");
    }

    /* JADX INFO: renamed from: ˊˋ, reason: contains not printable characters */
    public static boolean m7180(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: ˊˎ, reason: contains not printable characters */
    public static boolean m7181(String str) {
        if (m7167()) {
            StringBuilder sb = new StringBuilder();
            sb.append(C3069.f9235);
            sb.append("/inapp_zygisk_exclude/packages/");
            sb.append(str);
            return !new File(sb.toString()).exists();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C3069.f9235);
        sb2.append("/inapp_zygisk_exclude/packages_selected/");
        sb2.append(str);
        return new File(sb2.toString()).exists();
    }

    /* JADX INFO: renamed from: ˊˏ, reason: contains not printable characters */
    public static boolean m7182() {
        if (C3069.f9330 == null) {
            C3069.f9330 = Boolean.FALSE;
        }
        if (C3069.f9330.booleanValue()) {
            C3069.f9331 = Boolean.FALSE;
            return false;
        }
        Boolean bool = C3069.f9331;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (C3069.m8089().getApplicationInfo().packageName.contains("installer")) {
            C3069.f9331 = Boolean.TRUE;
            return true;
        }
        C3069.f9331 = Boolean.FALSE;
        return false;
    }

    /* JADX INFO: renamed from: ˊˑ, reason: contains not printable characters */
    public static boolean m7183(String str) {
        if (C3069.f9284 > 7) {
            try {
                return (C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.flags & 262144) == 262144;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        try {
            String str2 = C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
            if (str2.startsWith("/data/")) {
                return false;
            }
            if (!str2.contains("/mnt/")) {
                if (str2.contains("/sdcard/")) {
                }
            }
            return true;
        } catch (Throwable unused2) {
        }
        return false;
    }

    /* JADX INFO: renamed from: ˊי, reason: contains not printable characters */
    public static boolean m7184(String str) {
        return str.toLowerCase().equals("com.android.vending.billing.inappbillingservice.bind") || str.toLowerCase().equals("ir.cafebazaar.pardakht.inappbillingservice.bind") || str.toLowerCase().equals("com.nokia.payment.iapenabler.inappbillingservice.bind") || str.toLowerCase().equals("net.jhoobin.jhub.inappbillingservice.bind") || str.toLowerCase().equals("net.jhoobin.jhub.billing.iinappbillingservice") || str.toLowerCase().equals(C3069.f9222.toLowerCase());
    }

    /* JADX INFO: renamed from: ˊـ, reason: contains not printable characters */
    public static boolean m7185(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: ˊٴ, reason: contains not printable characters */
    public static boolean m7186(String str) {
        m7075();
        byte[] byteArray = null;
        try {
            byteArray = C3069.m8092().getPackageInfo(str, 8256).signatures[0].toByteArray();
            if (C3069.m8088().getBoolean(str, false)) {
                return true;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return C2735.m7449(byteArray).replaceAll("\n", "").equals("MIIEqDCCA5CgAwIBAgIJAJNurL4H8gHfMA0GCSqGSIb3DQEBBQUAMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbTAeFw0wODAyMjkwMTMzNDZaFw0zNTA3MTcwMTMzNDZaMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbTCCASAwDQYJKoZIhvcNAQEBBQADggENADCCAQgCggEBANaTGQTexgskse3HYuDZ2CU+Ps1s6x3i/waMqOi8qM1r03hupwqnbOYOuw+ZNVn/2T53qUPn6D1LZLjk/qLT5lbx4meoG7+yMLV4wgRDvkxyGLhG9SEVhvA4oU6Jwr44f46+z4/Kw9oe4zDJ6pPQp8PcSvNQIg1QCAcy4ICXF+5qBTNZ5qaU7Cyz8oSgpGbIepTYOzEJOmc3Li9kEsBubULxWBjf/gOBzAzURNps3cO4JFgZSAGzJWQTT7/emMkod0jb9WdqVA2BVMi7yge54kdVMxHEa5r3b97szI5p58ii0I54JiCUP5lyfTwE/nKZHZnfm644oLIXf6MdW2r+6R8CAQOjgfwwgfkwHQYDVR0OBBYEFEhZAFY9JyxGrhGGBaR0GawJyowRMIHJBgNVHSMEgcEwgb6AFEhZAFY9JyxGrhGGBaR0GawJyowRoYGapIGXMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbYIJAJNurL4H8gHfMAwGA1UdEwQFMAMBAf8wDQYJKoZIhvcNAQEFBQADggEBAHqvlozrUMRBBVEY0NqrrwFbinZaJ6cVosK0TyIUFf/azgMJWr+kLfcHCHJsIGnlw27drgQAvilFLAhLwn62oX6snb4YLCBOsVMR9FXYJLZW2+TcIkCRLXWG/oiVHQGo/rWuWkJgU134NDEFJCJGjDbiLCpe+ZTWHdcwauTJ9pUbo8EvHRkU3cYfGmLaLfgn9gP+pWA7LFQNvXwBnDa6sppCccEX31I828XzgXpJ4O+mDL1/dBd+ek8ZPUP0IgdyZm5MTYPhvVqGCHzzTy3sIeJFymwrsBbmg2OAUNLEMO6nwmocSdN2ClirfxqCzJOLSDE4QyS9BAH6EhY6UFcOaE0=");
    }

    /* JADX INFO: renamed from: ˊᐧ, reason: contains not printable characters */
    public static boolean m7187() {
        if (C3069.m8088().getBoolean("option_force_turn_off_magisk", false) || !m7205()) {
            return false;
        }
        return true ^ new C2604().m7366(C3069.f9269 + C1763.class.getName()).contains("Magisk modules not found");
    }

    /* JADX INFO: renamed from: ˊᴵ, reason: contains not printable characters */
    public static boolean m7188(String str) {
        try {
            File file = new File(str);
            String strM7335 = m7335(file.getName(), "odex");
            if (C3069.f9284 >= 23) {
                if (new File(m7063(file) + "/oat/arm/" + strM7335).exists()) {
                    return true;
                }
                if (new File(m7063(file) + "/oat/arm64/" + strM7335).exists()) {
                    return true;
                }
                if (new File(m7063(file) + "/oat/x86/" + strM7335).exists()) {
                    return true;
                }
                if (new File(m7063(file) + "/oat/x86_64/" + strM7335).exists()) {
                    return true;
                }
            } else {
                if (new File(m7335(str, "odex")).exists()) {
                    return true;
                }
                if (new File(m7063(file) + "/arm/" + m7335(file.getName(), "odex")).exists()) {
                    return true;
                }
                if (new File(m7063(file) + "/arm64/" + m7335(file.getName(), "odex")).exists()) {
                    return true;
                }
                if (new File(m7063(file) + "/x86/" + m7335(file.getName(), "odex")).exists()) {
                    return true;
                }
                if (new File(m7063(file) + "/x86_64/" + m7335(file.getName(), "odex")).exists()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ˊᵎ, reason: contains not printable characters */
    public static boolean m7189(String str) {
        String[] strArr;
        try {
            if (C3069.f9284 >= 21 && (strArr = C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).splitNames) != null) {
                if (strArr.length != 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: ˊᵔ, reason: contains not printable characters */
    public static final boolean m7190(String str) {
        return str.contains(".sub") || str.contains("_sub") || str.contains("subscription") || str.contains("subscribe") || str.contains("noads") || str.contains(".ads") || str.contains("_ads") || str.contains("full_version") || str.contains("fullversion") || str.contains("full.version") || str.contains("removeads") || str.contains("remove") || str.contains("unlock");
    }

    /* JADX INFO: renamed from: ˊᵢ, reason: contains not printable characters */
    public static boolean m7191(File file) {
        try {
            return Files.isSymbolicLink(file.toPath());
        } catch (Throwable unused) {
            if (C3069.f9309.booleanValue()) {
                if (Pattern.compile("^.*?\\-\\>\\s+(.*)$").matcher(m7233("ls", "-l", file.getAbsolutePath())).find()) {
                    return true;
                }
                String strM7233 = m7233(C3069.f9235 + "/busybox", "ls", "-l", file.getAbsolutePath());
                C3069.m8102(strM7233);
                return Pattern.compile("^.*?\\-\\>\\s+(.*)$").matcher(strM7233).find();
            }
            if (C3069.f9268) {
                if (Pattern.compile("^.*?\\-\\>\\s+(.*)$").matcher(new C2604("").m7366("ls -l " + file.getAbsolutePath())).find()) {
                    return true;
                }
                if (Pattern.compile("^.*?\\-\\>\\s+(.*)$").matcher(new C2604("").m7366(C3069.f9235 + "/busybox ls -l " + file.getAbsolutePath())).find()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ˊⁱ, reason: contains not printable characters */
    public static boolean m7192(String str) {
        return (str.startsWith("/data/") || str.startsWith("/mnt/")) ? false : true;
    }

    /* JADX INFO: renamed from: ˊﹳ, reason: contains not printable characters */
    public static boolean m7193(byte[] bArr) {
        String strReplaceAll = C2735.m7449(bArr).replaceAll("\n", "");
        return strReplaceAll.equals("MIIEqDCCA5CgAwIBAgIJAJNurL4H8gHfMA0GCSqGSIb3DQEBBQUAMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbTAeFw0wODAyMjkwMTMzNDZaFw0zNTA3MTcwMTMzNDZaMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbTCCASAwDQYJKoZIhvcNAQEBBQADggENADCCAQgCggEBANaTGQTexgskse3HYuDZ2CU+Ps1s6x3i/waMqOi8qM1r03hupwqnbOYOuw+ZNVn/2T53qUPn6D1LZLjk/qLT5lbx4meoG7+yMLV4wgRDvkxyGLhG9SEVhvA4oU6Jwr44f46+z4/Kw9oe4zDJ6pPQp8PcSvNQIg1QCAcy4ICXF+5qBTNZ5qaU7Cyz8oSgpGbIepTYOzEJOmc3Li9kEsBubULxWBjf/gOBzAzURNps3cO4JFgZSAGzJWQTT7/emMkod0jb9WdqVA2BVMi7yge54kdVMxHEa5r3b97szI5p58ii0I54JiCUP5lyfTwE/nKZHZnfm644oLIXf6MdW2r+6R8CAQOjgfwwgfkwHQYDVR0OBBYEFEhZAFY9JyxGrhGGBaR0GawJyowRMIHJBgNVHSMEgcEwgb6AFEhZAFY9JyxGrhGGBaR0GawJyowRoYGapIGXMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbYIJAJNurL4H8gHfMAwGA1UdEwQFMAMBAf8wDQYJKoZIhvcNAQEFBQADggEBAHqvlozrUMRBBVEY0NqrrwFbinZaJ6cVosK0TyIUFf/azgMJWr+kLfcHCHJsIGnlw27drgQAvilFLAhLwn62oX6snb4YLCBOsVMR9FXYJLZW2+TcIkCRLXWG/oiVHQGo/rWuWkJgU134NDEFJCJGjDbiLCpe+ZTWHdcwauTJ9pUbo8EvHRkU3cYfGmLaLfgn9gP+pWA7LFQNvXwBnDa6sppCccEX31I828XzgXpJ4O+mDL1/dBd+ek8ZPUP0IgdyZm5MTYPhvVqGCHzzTy3sIeJFymwrsBbmg2OAUNLEMO6nwmocSdN2ClirfxqCzJOLSDE4QyS9BAH6EhY6UFcOaE0=") || strReplaceAll.equals("MIIDkKADAgECAgkAk26svgfyAd8wDQYJKoZIhvcNAQEFBQAwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMB4XDTA4MDIyOTAxMzM0NloXDTM1MDcxNzAxMzM0NlowgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMIIBIDANBgkqhkiG9w0BAQEFAAOCAQ0AMIIBCAKCAQEA1pMZBN7GCySx7cdi4NnYJT4+zWzrHeL/Boyo6LyozWvTeG6nCqds5g67D5k1Wf/ZPnepQ+foPUtkuOT+otPmVvHiZ6gbv7IwtXjCBEO+THIYuEb1IRWG8DihTonCvjh/jr7Pj8rD2h7jMMnqk9Cnw9xK81AiDVAIBzLggJcX7moFM1nmppTsLLPyhKCkZsh6lNg7MQk6ZzcuL2QSwG5tQvFYGN/+A4HMDNRE2mzdw7gkWBlIAbMlZBNPv96YySh3SNv1Z2pUDYFUyLvKB7niR1UzEcRrmvdv3uzMjmnnyKLQjngmIJQ/mXJ9PAT+cpkdmd+brjigshd/ox1bav7pHwIBA6OB/DCB+TAdBgNVHQ4EFgQUSFkAVj0nLEauEYYFpHQZrAnKjBEwgckGA1UdIwSBwTCBvoAUSFkAVj0nLEauEYYFpHQZrAnKjBGhgZqkgZcwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tggkAk26svgfyAd8wDAYDVR0TBAUwAwEB/zANBgkqhkiG9w0BAQUFAAOCAQEAeq+WjOtQxEEFURjQ2quvAVuKdlonpxWiwrRPIhQV/9rOAwlav6Qt9wcIcmwgaeXDbt2uBAC+KUUsCEvCfrahfqydvhgsIE6xUxH0Vdgktlbb5NwiQJEtdYb+iJUdAaj+ta5aQmBTXfg0MQUkIkaMNuIsKl75lNYd1zBq5Mn2lRujwS8dGRTdxh8aYtot+Cf2A/6lYDssVA29fAGcNrqymkJxwRffUjzbxfOBekng76YMvX90F356Txk9Q/QiB3JmbkxNg+G9WoYIfPNPLewh4kXKbCuwFuaDY4BQ0sQw7qfCahxJ03YKWKt/GoLMk4tIMThDJL0EAfoSFjpQVw5oTQ==");
    }

    /* JADX INFO: renamed from: ˊﹶ, reason: contains not printable characters */
    public static boolean m7194() {
        if (C3069.f9284 >= 23) {
            String strM7366 = new C2604("").m7366(C3069.f9269 + C1783.class.getName() + " 123");
            C3069.f9309 = Boolean.FALSE;
            if (strM7366.contains("withoutFramework") || C3069.f9283.contains("java.lang.ClassNotFoundException:")) {
                return false;
            }
            C3069.m8102("WithFramework support");
            return true;
        }
        String strM73662 = new C2604("").m7366(C3069.f9270 + C1783.class.getName() + " 123");
        C3069.f9309 = Boolean.FALSE;
        if (strM73662.contains("withoutFramework") || C3069.f9283.contains("java.lang.ClassNotFoundException:")) {
            return false;
        }
        C3069.m8102("WithFramework support");
        return true;
    }

    /* JADX INFO: renamed from: ˊﾞ, reason: contains not printable characters */
    public static long m7195(long j) {
        if (new Date(j).getYear() + 1900 < 1980) {
            return 2162688L;
        }
        return ((r2 - 80) << 25) | ((r0.getMonth() + 1) << 21) | (r0.getDate() << 16) | (r0.getHours() << 11) | (r0.getMinutes() << 5) | (r0.getSeconds() >> 1);
    }

    /* JADX INFO: renamed from: ˋʻ, reason: contains not printable characters */
    public static String[] m7197(String[] strArr, String[] strArr2) {
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }

    /* JADX INFO: renamed from: ˋʼ, reason: contains not printable characters */
    public static void m7198(String str) {
        if (!C3069.f9309.booleanValue()) {
            m7199(str);
        } else if (C3069.f9268) {
            m7199(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0167  */
    /* JADX INFO: renamed from: ˋʽ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m7199(java.lang.String r19) {
        /*
            Method dump skipped, instruction units count: 910
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7199(java.lang.String):boolean");
    }

    /* JADX INFO: renamed from: ˋʾ, reason: contains not printable characters */
    public static String m7200(File file) throws JSONException {
        try {
            if (file.exists() && file.canRead()) {
                return new JSONObject(m7219(file)).getString("label");
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ˋʿ, reason: contains not printable characters */
    public static void m7201(boolean z) {
        if (C3069.f9268) {
            new Thread(new RunnableC2680(z)).start();
        }
    }

    /* JADX INFO: renamed from: ˋˆ, reason: contains not printable characters */
    public static void m7202(boolean z) {
        PackageInfo packageInfo;
        ServiceInfo[] serviceInfoArr;
        if (!C3069.f9268) {
            return;
        }
        new ArrayList();
        try {
            packageInfo = C3069.m8092().getPackageInfo("com.android.vending", 8708);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        if (packageInfo == null || (serviceInfoArr = packageInfo.services) == null || serviceInfoArr.length == 0) {
            return;
        }
        int i = 0;
        while (true) {
            ServiceInfo[] serviceInfoArr2 = packageInfo.services;
            if (i >= serviceInfoArr2.length) {
                return;
            }
            if (!z) {
                try {
                    if (serviceInfoArr2[i].name.endsWith("InAppBillingService") || packageInfo.services[i].name.endsWith("MarketBillingService")) {
                        if (C3069.m8092().getComponentEnabledSetting(new ComponentName("com.android.vending", packageInfo.services[i].name)) != 2) {
                            new C2604("").m7366("pm disable 'com.android.vending/" + packageInfo.services[i].name + "'", "skipOut");
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } else if ((serviceInfoArr2[i].name.endsWith("InAppBillingService") || packageInfo.services[i].name.endsWith("MarketBillingService")) && C3069.m8092().getComponentEnabledSetting(new ComponentName("com.android.vending", packageInfo.services[i].name)) != 1) {
                new C2604("").m7366("pm enable 'com.android.vending/" + packageInfo.services[i].name + "'", "skipOut");
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ˋˈ, reason: contains not printable characters */
    public static void m7203(boolean z) {
        if (C3069.f9268) {
            new Thread(new RunnableC2683(z)).start();
        }
    }

    /* JADX INFO: renamed from: ˋˉ, reason: contains not printable characters */
    public static void m7204(boolean z) {
        ServiceInfo[] serviceInfoArr;
        if (!C3069.f9268) {
            return;
        }
        new ArrayList();
        PackageInfo packageInfoM7106 = m7106("com.android.vending", 516);
        if (packageInfoM7106 == null || (serviceInfoArr = packageInfoM7106.services) == null || serviceInfoArr.length == 0) {
            return;
        }
        int i = 0;
        while (true) {
            ServiceInfo[] serviceInfoArr2 = packageInfoM7106.services;
            if (i >= serviceInfoArr2.length) {
                return;
            }
            if (!z) {
                try {
                    if (serviceInfoArr2[i].name.endsWith("LicensingService") && C3069.m8092().getComponentEnabledSetting(new ComponentName("com.android.vending", packageInfoM7106.services[i].name)) != 2) {
                        new C2604("").m7366("pm disable 'com.android.vending/" + packageInfoM7106.services[i].name + "'", "skipOut");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (serviceInfoArr2[i].name.endsWith("LicensingService") && C3069.m8092().getComponentEnabledSetting(new ComponentName("com.android.vending", packageInfoM7106.services[i].name)) != 1) {
                new C2604("").m7366("pm enable 'com.android.vending/" + packageInfoM7106.services[i].name + "'", "skipOut");
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ˋˊ, reason: contains not printable characters */
    public static boolean m7205() {
        return !m7097().equals("") && C3069.f9284 >= 23;
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public static void m7206(File file) {
        try {
            new C2604("").m7345(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
        file.mkdirs();
    }

    /* JADX INFO: renamed from: ˋˎ, reason: contains not printable characters */
    public static boolean m7207() {
        try {
            if (Looper.myLooper() != null) {
                return Looper.myLooper() == Looper.getMainLooper();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ˋˏ, reason: contains not printable characters */
    public static boolean m7208(File file, String str, String str2) throws IOException {
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        boolean z = false;
        while (true) {
            int iM6673 = c2518.m6673();
            if (iM6673 == 1) {
                ArrayList arrayList = new ArrayList(c2517M6653.f6740.m6648());
                c2517M6653.f6740.m6650(arrayList);
                arrayList.add(str2);
                c2517M6653.m6657(arrayList, new FileOutputStream(file));
                return z;
            }
            if (iM6673 == 2 && c2518.m6672().equals("meta-data")) {
                int iM6664 = c2518.m6664();
                boolean z2 = false;
                for (int i = 0; i < iM6664; i++) {
                    if ((c2518.m6667(i) == 16842755 || c2518.m6666(i).equals("name")) && c2518.m6669(i).equals(str)) {
                        C3069.m8102("change:" + c2518.m6669(i));
                        z2 = true;
                    }
                    if (c2518.m6667(i) == 16842788 && z2) {
                        int iM6648 = c2517M6653.f6740.m6648();
                        byte[] bArrM6655 = c2517M6653.m6655();
                        int iM6665 = c2518.f6744 + (c2518.m6665() * 4 * i);
                        m7315(bArrM6655, iM6665 + 8, iM6648);
                        m7315(bArrM6655, iM6665 + 12, 50331656);
                        m7315(bArrM6655, iM6665 + 16, iM6648);
                        ArrayList arrayList2 = new ArrayList(c2517M6653.f6740.m6648());
                        c2517M6653.f6740.m6650(arrayList2);
                        c2517M6653.m6657(arrayList2, new FileOutputStream(file));
                        z = true;
                        z2 = false;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˋˑ, reason: contains not printable characters */
    public static boolean m7209(Activity activity) {
        return true;
    }

    /* JADX INFO: renamed from: ˋי, reason: contains not printable characters */
    public static void m7210(int i) {
        try {
            Thread.sleep(i);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˋـ, reason: contains not printable characters */
    public static void m7211(boolean z, boolean z2, boolean z3) {
        File file = new File(C3069.f9235 + "/pinapp.apk");
        long jM7118 = m7118(R.raw.pinapp);
        if (!file.exists() || file.length() != jM7118) {
            if (file.length() != jM7118) {
                File file2 = new File(C3069.f9235 + "/pinapp.apk");
                if (file2.exists()) {
                    file2.delete();
                }
                C3069.m8102("LuckyPatcher: p.info version updated. " + jM7118 + " " + file.length());
                if (file.exists()) {
                    file.delete();
                }
            }
            try {
                m7120(R.raw.pinapp, new File(C3069.f9235 + "/pinapp.apk"));
            } catch (Exception unused) {
            }
            try {
                m7153(new File(file.getAbsolutePath()), 3583);
            } catch (Exception e) {
                C3069.m8102(e);
                e.printStackTrace();
            }
            if (C3069.f9268) {
                m7242("chmod 06777 " + file.getAbsolutePath());
                m7242("chown 0.0 " + file.getAbsolutePath());
                m7242("chown 0:0 " + file.getAbsolutePath());
            }
        }
        boolean z4 = false;
        if (((!new File(C3069.f9235 + "/pinapp.apk").canRead() || C3069.m8088().getBoolean("dont_show_pinapp", false)) && !z) || z2) {
            if (new File(C3069.f9235 + "/pinapp.apk").canRead()) {
                return;
            }
            m7280(C3069.f9244, m7144(R.string.warning), m7144(R.string.warning_internal_data_folder_corrupt));
            return;
        }
        boolean z5 = true;
        PackageInfo packageInfoM7039 = m7039(C3069.f9235 + "/pinapp.apk", 1);
        String str = packageInfoM7039.packageName;
        try {
        } catch (PackageManager.NameNotFoundException unused2) {
            if (!z3) {
                z5 = false;
                z4 = true;
            }
        }
        if (C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).versionCode < packageInfoM7039.versionCode) {
            z4 = true;
        } else {
            z5 = false;
        }
        if (z4) {
            C3069.m8114(new RunnableC2656(z5, str, file));
        }
    }

    /* JADX INFO: renamed from: ˋٴ, reason: contains not printable characters */
    public static void m7212() {
        File file = new File(C3069.f9235 + "/p.apk");
        long jM7118 = m7118(R.raw.p);
        if (!file.exists() || file.length() != jM7118) {
            if (file.length() != jM7118) {
                File file2 = new File(C3069.f9235 + "/p_gp.apk");
                if (file2.exists()) {
                    file2.delete();
                }
                C3069.m8102("LuckyPatcher: p.info version updated. " + jM7118 + " " + file.length());
                if (file.exists()) {
                    file.delete();
                }
            }
            try {
                m7120(R.raw.p, new File(C3069.f9235 + "/p.apk"));
            } catch (Exception unused) {
            }
            try {
                m7153(new File(file.getAbsolutePath()), 3583);
            } catch (Exception e) {
                C3069.m8102(e);
                e.printStackTrace();
            }
            m7242("chmod 06777 " + file.getAbsolutePath());
            m7242("chown 0.0 " + file.getAbsolutePath());
            m7242("chown 0:0 " + file.getAbsolutePath());
        }
        File file3 = new File(C3069.f9235 + "/empty_class");
        long jM71182 = m7118(R.raw.pcl);
        if (file3.exists() && file3.length() == jM71182) {
            return;
        }
        if (file3.length() != jM71182) {
            C3069.m8102("LuckyPatcher: pcl.info version updated. " + jM71182 + " " + file3.length());
            if (file3.exists()) {
                file3.delete();
            }
        }
        try {
            m7120(R.raw.pcl, new File(C3069.f9235 + "/empty_class"));
        } catch (Exception unused2) {
        }
        try {
            m7153(new File(file3.getAbsolutePath()), 3583);
        } catch (Exception e2) {
            C3069.m8102(e2);
            e2.printStackTrace();
        }
        m7242("chmod 06777 " + file3.getAbsolutePath());
        m7242("chown 0.0 " + file3.getAbsolutePath());
        m7242("chown 0:0 " + file3.getAbsolutePath());
    }

    /* JADX INFO: renamed from: ˋᐧ, reason: contains not printable characters */
    public static void m7213(PackageInfo packageInfo) {
        ZipOutputStream zipOutputStream;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        java.util.zip.ZipInputStream zipInputStream;
        try {
            int iM7157 = m7157(new File(packageInfo.applicationInfo.sourceDir));
            File file = new File(C3069.f9235 + "/p_gp.apk");
            if (file.exists() && m7157(file) == iM7157) {
                return;
            }
            C3069.m8102("" + iM7157);
            C3069.m8102("22222222222222222222222222222222222222222222222222222222222");
            byte[] bArr = new byte[4096];
            FileOutputStream fileOutputStream2 = null;
            try {
                if (file.exists()) {
                    file.delete();
                }
                fileInputStream = new FileInputStream(C3069.f9235 + "/p.apk");
                zipInputStream = new java.util.zip.ZipInputStream(fileInputStream);
                fileOutputStream = new FileOutputStream(file, false);
                try {
                    zipOutputStream = new ZipOutputStream(new BufferedOutputStream(fileOutputStream));
                } catch (Throwable th) {
                    th = th;
                    zipOutputStream = null;
                }
            } catch (Throwable th2) {
                th = th2;
                zipOutputStream = null;
            }
            try {
                for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                    zipOutputStream.putNextEntry(new ZipEntry(nextEntry.getName()));
                    while (true) {
                        int i = zipInputStream.read(bArr);
                        if (i != -1) {
                            zipOutputStream.write(bArr, 0, i);
                        }
                    }
                    zipInputStream.closeEntry();
                }
                zipInputStream.close();
                fileInputStream.close();
                for (int i2 = 2; i2 <= iM7157; i2++) {
                    FileInputStream fileInputStream2 = new FileInputStream(C3069.f9235 + "/empty_class");
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream2, 4096);
                    zipOutputStream.putNextEntry(new ZipEntry("classes" + i2 + ".dex"));
                    while (true) {
                        int i3 = bufferedInputStream.read(bArr, 0, 4096);
                        if (i3 != -1) {
                            zipOutputStream.write(bArr, 0, i3);
                        }
                    }
                    bufferedInputStream.close();
                    zipOutputStream.closeEntry();
                    fileInputStream2.close();
                }
                m7242("chmod 06777 " + C3069.f9235 + "/p_gp.apk");
                m7242("chown 0.0 " + C3069.f9235 + "/p_gp.apk");
                m7242("chown 0:0 " + C3069.f9235 + "/p_gp.apk");
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                th.printStackTrace();
                fileOutputStream = fileOutputStream2;
            }
            if (zipOutputStream != null) {
                try {
                    zipOutputStream.flush();
                    zipOutputStream.finish();
                    zipOutputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˋᴵ, reason: contains not printable characters */
    public static float m7214(float f) {
        return f * C3069.m8093().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: ˋᵎ, reason: contains not printable characters */
    public static String m7215(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i = inputStream.read();
            if (i < 0) {
                return null;
            }
            if (i == 10) {
                return new String(byteArrayOutputStream.toByteArray(), "UTF-8");
            }
            byteArrayOutputStream.write(i);
        }
    }

    /* JADX INFO: renamed from: ˋᵔ, reason: contains not printable characters */
    public static int m7216(MappedByteBuffer mappedByteBuffer) {
        int i;
        int i2 = 0;
        int i3 = 0;
        do {
            byte b = mappedByteBuffer.get();
            i2 |= (b & 127) << (i3 * 7);
            i3++;
            i = b & DerValue.TAG_CONTEXT;
            if (i != 128) {
                break;
            }
        } while (i3 < 5);
        if (i == 128) {
            C3069.m8102("LuckyPatcher:invalid LEB128 sequence");
        }
        return i2;
    }

    /* JADX INFO: renamed from: ˋᵢ, reason: contains not printable characters */
    public static JSONObject m7217() throws JSONException {
        JSONObject jSONObject = null;
        for (String str : m7131()) {
            try {
                if (new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344).exists()) {
                    if (new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344).canRead()) {
                        jSONObject = new JSONObject(m7219(new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344)));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˋⁱ, reason: contains not printable characters */
    public static String m7218(int i, int i2, File file) {
        m7075();
        byte[] bArr = new byte[i2];
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, InternalZipConstants.READ_MODE);
            randomAccessFile.seek(i);
            randomAccessFile.read(bArr);
            randomAccessFile.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new String(bArr);
    }

    /* JADX INFO: renamed from: ˋﹳ, reason: contains not printable characters */
    public static String m7219(File file) {
        m7075();
        byte[] bArr = new byte[(int) file.length()];
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, InternalZipConstants.READ_MODE);
            randomAccessFile.seek(0L);
            randomAccessFile.read(bArr);
            randomAccessFile.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new String(bArr);
    }

    /* JADX INFO: renamed from: ˋﹶ, reason: contains not printable characters */
    public static void m7220() {
        if (C3069.f9309.booleanValue()) {
            try {
                m7233("reboot");
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                m7233("/system/bin/reboot");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                m7233("/system/xbin/reboot");
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            try {
                m7233("busybox reboot");
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            try {
                m7258("reboot");
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            try {
                m7243("reboot");
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            try {
                m7243(C3069.f9235 + "/reboot");
                return;
            } catch (Exception e7) {
                e7.printStackTrace();
                return;
            }
        }
        try {
            new C2604("").m7366("reboot");
        } catch (Exception e8) {
            e8.printStackTrace();
        }
        try {
            new C2604("").m7366("/system/bin/reboot");
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        try {
            new C2604("").m7366("/system/xbin/reboot");
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        try {
            new C2604("").m7366("busybox reboot");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        try {
            m7258("reboot");
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        try {
            m7242("reboot");
        } catch (Exception e13) {
            e13.printStackTrace();
        }
        try {
            C3069.f9244.runOnUiThread(new RunnableC2685());
        } catch (Exception e14) {
            e14.printStackTrace();
        }
        new C2604("w").m7365(5000L);
        try {
            m7242(m7058(C3069.m8089()) + "/reboot");
        } catch (Exception e15) {
            e15.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˋﾞ, reason: contains not printable characters */
    public static void m7221() {
        if (C3069.f9309.booleanValue()) {
            return;
        }
        try {
            new C2604("").m7366("reboot bootloader");
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            new C2604("").m7366("/system/bin/reboot bootloader");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            new C2604("").m7366("/system/xbin/reboot bootloader");
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            new C2604("").m7366("busybox reboot bootloader");
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        try {
            m7258("reboot bootloader");
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        try {
            m7242("reboot bootloader");
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        try {
            C3069.f9244.runOnUiThread(new RunnableC2665());
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        new C2604("w").m7365(5000L);
        try {
            m7242(m7058(C3069.m8089()) + "/reboot");
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static void m7222(String str, String str2, String str3, String str4, String str5) throws Throwable {
        C3069.m8102("uid:" + str4);
        if (str.contains("copyDC") || str.contains("deleteDC")) {
            File fileM7069 = m7069(str2);
            if (fileM7069 != null) {
                fileM7069.delete();
                if (str.contains("copyDC")) {
                    m6986(new File(str3), fileM7069);
                    if (fileM7069.exists() && fileM7069.length() == new File(str3).length()) {
                        new File(str3).delete();
                        m7243("chmod", "644", fileM7069.getAbsolutePath());
                        m7243("chown", "1000:" + str4, fileM7069.getAbsolutePath());
                        m7243("chown", "1000." + str4, fileM7069.getAbsolutePath());
                        return;
                    }
                    return;
                }
                return;
            }
            if (str.contains("copyDC")) {
                File fileM7071 = m7071(str2);
                m6986(new File(str3), fileM7071);
                if (fileM7071.exists() && fileM7071.length() == new File(str3).length()) {
                    new File(str3).delete();
                    m7243("chmod", "644", fileM7071.getAbsolutePath());
                    m7243("chown", "1000:" + str4, fileM7071.getAbsolutePath());
                    m7243("chown", "1000." + str4, fileM7071.getAbsolutePath());
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˎʻ, reason: contains not printable characters */
    public static void m7223() {
        if (C3069.f9309.booleanValue()) {
            return;
        }
        try {
            new C2604("").m7366("reboot recovery");
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            new C2604("").m7366("/system/bin/reboot recovery");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            new C2604("").m7366("/system/xbin/reboot recovery");
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            new C2604("").m7366("busybox reboot recovery");
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        try {
            m7258("reboot recovery");
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        try {
            m7242("reboot recovery");
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        try {
            C3069.f9244.runOnUiThread(new RunnableC2663());
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        new C2604("w").m7365(5000L);
        try {
            m7242(m7058(C3069.m8089()) + "/reboot");
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˎʼ, reason: contains not printable characters */
    public static void m7224(String str, String str2, ArrayList<C2726> arrayList, File file) throws IOException {
        m7063(new File(str2)).mkdirs();
        try {
            C2522 c2522 = new C2522(str);
            try {
                C2528 c2528 = new C2528(new File(str2));
                Enumeration<C2521> enumerationM6714 = c2522.m6714();
                while (enumerationM6714.hasMoreElements()) {
                    C2521 c2521NextElement = enumerationM6714.nextElement();
                    String name = c2521NextElement.getName();
                    if (name.toLowerCase().endsWith(".dex") || name.toLowerCase().endsWith(".so") || name.toLowerCase().endsWith(".xml") || name.toLowerCase().endsWith(".arsc")) {
                        boolean z = false;
                        for (C2726 c2726 : arrayList) {
                            if (name.equals(c2726.f7535)) {
                                c2528.m6737(c2521NextElement, c2522, c2726.f7536, c2726.f7537);
                                if (c2521NextElement.getCrc() != c2726.f7536) {
                                    C3069.m8102("correct entry " + c2726.f7535);
                                }
                                z = true;
                            }
                        }
                        if (!z) {
                            m7280(C3069.f9244, m7144(R.string.warning), m7147(R.string.error_file_not_found_in_original_apk, name, file.getName()));
                            c2528.m6736(c2521NextElement, c2522);
                        }
                    } else {
                        c2528.m6736(c2521NextElement, c2522);
                    }
                }
                c2528.close();
                c2522.close();
            } finally {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˎʽ, reason: contains not printable characters */
    public static void m7225(String str, String str2, ArrayList<C2712> arrayList, ArrayList<String> arrayList2, ArrayList<C2704> arrayList3, ArrayList<String> arrayList4) throws IOException {
        m7063(new File(str2)).mkdirs();
        try {
            C2522 c2522 = new C2522(str);
            try {
                C2528 c2528 = new C2528(new File(str2));
                ArrayList arrayList5 = new ArrayList();
                if (arrayList3 != null) {
                    for (C2704 c2704 : arrayList3) {
                        if (c2522.m6715(c2704.f7395) != null) {
                            C3069.m8102("Found file to zip:" + c2704.f7394);
                            arrayList5.add(c2704.f7395);
                            C3069.m8102("Remove file from zip:" + c2704.f7395);
                        }
                        try {
                            File file = new File(c2704.f7394);
                            C2521 c2521 = new C2521(c2704.f7395);
                            c2521.setTime(file.lastModified());
                            if (c2704.f7398) {
                                c2521.setMethod(8);
                            } else {
                                c2521.setMethod(0);
                            }
                            c2528.m6741(c2521);
                            c2528.m6747(new FileInputStream(file));
                            c2528.m6735();
                            C3069.m8102("LuckyPatcher (signer): Add file to entries: " + c2704.f7394);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
                Enumeration<C2521> enumerationM6714 = c2522.m6714();
                while (enumerationM6714.hasMoreElements()) {
                    C2521 c2521NextElement = enumerationM6714.nextElement();
                    String name = c2521NextElement.getName();
                    Iterator it = arrayList5.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        if (name.equals((String) it.next())) {
                            z = true;
                        }
                    }
                    if (arrayList != null) {
                        for (C2712 c2712 : arrayList) {
                            if (name.equals(c2712.f7459)) {
                                C3069.m8102("Found file to zip:" + c2712.f7459);
                                c2521NextElement.m6704(c2712.f7460);
                            }
                        }
                    }
                    if (arrayList2 != null) {
                        for (String str3 : arrayList2) {
                            if (name.equals(str3)) {
                                C3069.m8102("Found file to zip:" + str3);
                                C3069.m8102("Remove file from zip:" + str3);
                                z = true;
                            }
                        }
                    }
                    if (arrayList4 != null) {
                        Iterator<String> it2 = arrayList4.iterator();
                        while (it2.hasNext()) {
                            String next = it2.next();
                            if (!next.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                                next = next + InternalZipConstants.ZIP_FILE_SEPARATOR;
                            }
                            if (name.startsWith(next)) {
                                C3069.m8102("Found folder to zip:" + next);
                                C3069.m8102("Remove file in folder from zip:" + name);
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        c2528.m6736(c2521NextElement, c2522);
                    }
                }
                c2528.close();
                c2522.close();
            } finally {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x028a  */
    /* JADX INFO: renamed from: ˎʾ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m7226(java.lang.String r22, java.lang.String r23) {
        /*
            Method dump skipped, instruction units count: 1021
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7226(java.lang.String, java.lang.String):boolean");
    }

    /* JADX INFO: renamed from: ˎʿ, reason: contains not printable characters */
    public static void m7227(String str) {
        String str2 = C3069.f9235 + "/inapp_zygisk_exclude/packages/";
        if (m7167()) {
            File file = new File(str2 + str);
            File file2 = new File(str2 + PkgName.getPkgName());
            File file3 = new File(str2 + ".all");
            if (!file.exists()) {
                try {
                    file.createNewFile();
                    file3.createNewFile();
                    file2.delete();
                    m7199(str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (!file.exists()) {
                    m7241(C1729.class, C3069.f9235 + "/inapp_zygisk_exclude");
                    m7002(new File(C3069.f9235 + "/inapp_zygisk_exclude/packages/"), new File(C3069.f9235 + "/inapp_zygisk_exclude/packages_selected/"), new String[]{PkgName.getPkgName()}, new String[0]);
                    try {
                        file3.createNewFile();
                        file.createNewFile();
                        file2.delete();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        } else {
            str2 = C3069.f9235 + "/inapp_zygisk_exclude/packages_selected/";
            File file4 = new File(str2 + str);
            File file5 = new File(str2 + PkgName.getPkgName());
            File file6 = new File(str2 + ".all");
            try {
                file4.delete();
                file5.createNewFile();
                file6.delete();
                m7199(str);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (file4.exists()) {
                m7241(C1729.class, C3069.f9235 + "/inapp_zygisk_exclude");
                m7002(new File(C3069.f9235 + "/inapp_zygisk_exclude/packages/"), new File(C3069.f9235 + "/inapp_zygisk_exclude/packages_selected/"), new String[]{PkgName.getPkgName()}, new String[0]);
                try {
                    file5.createNewFile();
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
        m7241(C1666.class, str2, m7100() + "/packages");
    }

    /* JADX INFO: renamed from: ˎˆ, reason: contains not printable characters */
    public static String m7228(String str) {
        String str2 = "";
        if (str == null) {
            return "";
        }
        String[] strArrSplit = str.split("\\.");
        for (int i = 0; i < strArrSplit.length; i++) {
            if (i >= strArrSplit.length - 2) {
                return str2 + strArrSplit[i];
            }
            str2 = str2 + strArrSplit[i] + ".";
        }
        return str2;
    }

    /* JADX INFO: renamed from: ˎˈ, reason: contains not printable characters */
    public static void m7229(String str) {
        String str2;
        m7226("/system", InternalZipConstants.WRITE_MODE);
        try {
            str2 = C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
            try {
                m7059(str);
                m7226(str2, "RW");
                m7242("chmod 777 " + str2);
                m7242("chattr -ai " + str2);
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            str2 = "";
        }
        if (!str2.equals("") && new File(str2).exists() && str2.startsWith("/system/")) {
            m7230(new File(str2));
        }
        ArrayList<File> arrayList = new ArrayList();
        arrayList.add(new File("/system/app"));
        arrayList.add(new File("/system/priv-app"));
        for (File file : arrayList) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                C3069.m8102("LuckyPatcher: 0 packages found in " + file.getAbsolutePath());
            } else {
                for (File file2 : fileArrListFiles) {
                    if (file2.getAbsolutePath().endsWith(".apk")) {
                        try {
                            if (str.equals(new C3033(C3069.m8089(), file2, false).f9136)) {
                                m7230(file2);
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                }
                for (File file3 : fileArrListFiles) {
                    if (file3.isDirectory()) {
                        try {
                            File[] fileArrListFiles2 = file3.listFiles();
                            if (fileArrListFiles2 != null && fileArrListFiles2.length != 0) {
                                for (File file4 : fileArrListFiles2) {
                                    if (file4.getAbsolutePath().endsWith(".apk")) {
                                        try {
                                            if (str.equals(new C3033(C3069.m8089(), file4, false).f9136)) {
                                                m7230(file4);
                                                m7242("rm -rf '" + file3.getAbsolutePath() + "'");
                                            }
                                        } catch (Exception e4) {
                                            e4.printStackTrace();
                                        }
                                    }
                                }
                            }
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˎˉ, reason: contains not printable characters */
    public static void m7230(File file) {
        String strM7134 = m7134(file.getAbsolutePath());
        if (!strM7134.equals("")) {
            m7242("chmod 777 '" + strM7134 + "'");
            m7242("rm '" + strM7134 + "'");
        }
        File fileM7071 = m7071(file.getAbsolutePath());
        if (fileM7071 != null && fileM7071.exists()) {
            m7242("rm '" + fileM7071.getAbsolutePath() + "'");
            m7242("rm '" + m7335(fileM7071.getAbsolutePath(), "art") + "'");
            m7242("rm '" + m7335(fileM7071.getAbsolutePath(), "vdex") + "'");
        }
        m7242("chmod 777 '" + file.getAbsolutePath() + "'");
        m7242("rm '" + file.getAbsolutePath() + "'");
        m7242("rm '" + m7108(file.getAbsolutePath(), false) + "'");
        File fileM7063 = m7063(file);
        String name = fileM7063.getName();
        if (!fileM7063.getAbsolutePath().startsWith("/system/") || name.toLowerCase().equals("app") || name.toLowerCase().equals("priv-app")) {
            return;
        }
        m7242("rm -rf '" + fileM7063.getAbsolutePath() + "'");
    }

    /* JADX INFO: renamed from: ˎˊ, reason: contains not printable characters */
    public static String m7231(String str, String str2, String str3) {
        return str.replaceFirst("(?s)(.*)" + str2, "$1" + str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x016c  */
    /* JADX INFO: renamed from: ˎˋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m7232(java.lang.String r16, java.lang.String[] r17, boolean r18, java.lang.String[] r19) {
        /*
            Method dump skipped, instruction units count: 663
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7232(java.lang.String, java.lang.String[], boolean, java.lang.String[]):int");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|73|3|(4:5|(1:7)|(2:9|76)(2:16|75)|17)|74|18|(6:20|71|21|(7:22|(1:24)(1:77)|57|55|(4:61|(1:63)|78|64)|(1:66)|67)|31|32)(4:33|(2:34|(1:36)(1:79))|37|38)|68|39|(1:41)(1:46)|49|(5:59|61|(0)|78|64)(0)|(0)|67|(2:(0)|(1:70))) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0134, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0135, code lost:
    
        r3 = r2;
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0139, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x013e, code lost:
    
        p085.C3069.f9283 = r3.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0146, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0147, code lost:
    
        r3 = r2;
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x014b, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x014c, code lost:
    
        r3 = r2;
        r2 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0182 A[LOOP:2: B:62:0x0180->B:63:0x0182, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ac  */
    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m7233(java.lang.String... r12) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7233(java.lang.String[]):java.lang.String");
    }

    /* JADX INFO: renamed from: ˎˏ, reason: contains not printable characters */
    public static int m7234(String str, String[] strArr) {
        int i;
        int i2;
        m7075();
        byte[][] bArr = new byte[strArr.length][];
        byte[][] bArr2 = new byte[strArr.length][];
        int length = strArr.length;
        byte[][] bArr3 = new byte[length][];
        byte[][] bArr4 = new byte[strArr.length][];
        if (strArr.length > 0) {
            for (int i3 = 0; i3 < strArr.length; i3++) {
                bArr3[i3] = new byte[strArr[i3].length()];
                bArr3[i3] = strArr[i3].getBytes();
                bArr[i3] = new byte[strArr[i3].length()];
                bArr[i3] = m7292(strArr[i3]).getBytes();
                bArr4[i3] = new byte[(bArr3[i3].length * 2) - 1];
                bArr2[i3] = new byte[(bArr3[i3].length * 2) - 1];
                int i4 = 0;
                for (byte b : bArr3[i3]) {
                    byte[] bArr5 = bArr4[i3];
                    bArr5[i4] = b;
                    if (i4 < bArr5.length - 2) {
                        bArr5[i4 + 1] = 0;
                    }
                    i4 += 2;
                }
                int i5 = 0;
                for (byte b2 : bArr[i3]) {
                    byte[] bArr6 = bArr2[i3];
                    bArr6[i5] = b2;
                    if (i5 < bArr6.length - 2) {
                        bArr6[i5 + 1] = 0;
                    }
                    i5 += 2;
                }
            }
        }
        m7243("chmod", "777", str);
        if (str != null) {
            try {
                if (new File(str).exists()) {
                    if (new File(str).length() != 0) {
                        try {
                            if (new File(str).exists()) {
                                try {
                                    FileChannel channel = new RandomAccessFile(str, InternalZipConstants.WRITE_MODE).getChannel();
                                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, (int) channel.size());
                                    map.position(0);
                                    int i6 = -1;
                                    int i7 = 0;
                                    while (map.hasRemaining()) {
                                        try {
                                            int i8 = i6 + 1;
                                            map.position(i8);
                                            byte b3 = map.get();
                                            int i9 = 0;
                                            while (i9 < length) {
                                                byte[] bArr7 = bArr3[i9];
                                                if (bArr7 == null || b3 != bArr7[0]) {
                                                    i2 = length;
                                                } else {
                                                    int i10 = i6 + 2;
                                                    map.position(i10);
                                                    byte b4 = map.get();
                                                    int i11 = 1;
                                                    while (true) {
                                                        if (!map.hasRemaining()) {
                                                            i2 = length;
                                                            break;
                                                        }
                                                        byte[] bArr8 = bArr3[i9];
                                                        i2 = length;
                                                        if (i11 >= bArr8.length || b4 != bArr8[i11]) {
                                                            break;
                                                        }
                                                        i11++;
                                                        if (i11 == bArr8.length) {
                                                            map.position(i8);
                                                            map.put(bArr[i9]);
                                                            map.force();
                                                            i7++;
                                                        }
                                                        if (map.hasRemaining()) {
                                                            b4 = map.get();
                                                        }
                                                        length = i2;
                                                    }
                                                    map.position(i10);
                                                }
                                                byte[] bArr9 = bArr4[i9];
                                                if (bArr9 != null && b3 == bArr9[0]) {
                                                    map.position(i6 + 2);
                                                    byte b5 = map.get();
                                                    int i12 = 1;
                                                    while (map.hasRemaining()) {
                                                        byte[] bArr10 = bArr4[i9];
                                                        if (i12 >= bArr10.length || b5 != bArr10[i12]) {
                                                            break;
                                                        }
                                                        i12++;
                                                        if (i12 == bArr10.length) {
                                                            map.position(i8);
                                                            map.put(bArr2[i9]);
                                                            map.force();
                                                            i7++;
                                                        }
                                                        if (map.hasRemaining()) {
                                                            b5 = map.get();
                                                        }
                                                    }
                                                }
                                                i9++;
                                                length = i2;
                                            }
                                            i6 = i8;
                                        } catch (Exception e) {
                                            e = e;
                                            i = i7;
                                            try {
                                                e.printStackTrace();
                                                return i;
                                            } catch (Exception e2) {
                                                e = e2;
                                                try {
                                                    e.printStackTrace();
                                                    return i;
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    C3069.m8102(e);
                                                    return i;
                                                }
                                            }
                                        }
                                    }
                                    channel.close();
                                    return i7;
                                } catch (Exception e4) {
                                    e = e4;
                                    i = 0;
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            i = 0;
                        }
                    }
                }
            } catch (Exception e6) {
                e = e6;
                i = 0;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ˎˑ, reason: contains not printable characters */
    public static int m7235(String str, String[] strArr, String[] strArr2) {
        int i;
        int i2;
        char[] cArr;
        m7075();
        byte[][] bArr = new byte[strArr.length][];
        byte[][] bArr2 = new byte[strArr.length][];
        int length = strArr.length;
        byte[][] bArr3 = new byte[length][];
        byte[][] bArr4 = new byte[strArr.length][];
        if (strArr.length > 0) {
            for (int i3 = 0; i3 < strArr.length; i3++) {
                bArr3[i3] = new byte[strArr[i3].length()];
                try {
                    bArr3[i3] = strArr[i3].getBytes("UTF8");
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
                bArr[i3] = new byte[strArr[i3].length()];
                ArrayList arrayList = new ArrayList();
                try {
                    bArr[i3] = strArr2[i3].getBytes("UTF8");
                    char[] charArray = strArr2[i3].toCharArray();
                    int length2 = charArray.length;
                    int i4 = 0;
                    while (i4 < length2) {
                        char c = charArray[i4];
                        C3069.m8102("ch:" + c);
                        if (c == 1089) {
                            byte[] bArr5 = {65, 4};
                            int i5 = 0;
                            for (int i6 = 2; i5 < i6; i6 = 2) {
                                arrayList.add(Byte.valueOf(bArr5[i5]));
                                i5++;
                            }
                        } else if (c == 1082) {
                            byte[] bArr6 = {58, 4};
                            int i7 = 0;
                            for (int i8 = 2; i7 < i8; i8 = 2) {
                                arrayList.add(Byte.valueOf(bArr6[i7]));
                                i7++;
                            }
                        } else if (c == 1056) {
                            byte[] bArr7 = {32, 4};
                            int i9 = 0;
                            for (int i10 = 2; i9 < i10; i10 = 2) {
                                arrayList.add(Byte.valueOf(bArr7[i9]));
                                i9++;
                            }
                        } else if (c == 1077) {
                            byte[] bArr8 = {53, 4};
                            int i11 = 0;
                            for (int i12 = 2; i11 < i12; i12 = 2) {
                                arrayList.add(Byte.valueOf(bArr8[i11]));
                                i11++;
                            }
                        } else if (c == 1072) {
                            byte[] bArr9 = {48, 4};
                            int i13 = 0;
                            for (int i14 = 2; i13 < i14; i14 = 2) {
                                arrayList.add(Byte.valueOf(bArr9[i13]));
                                i13++;
                            }
                        } else if (c == 1091) {
                            byte[] bArr10 = {67, 4};
                            int i15 = 0;
                            for (int i16 = 2; i15 < i16; i16 = 2) {
                                arrayList.add(Byte.valueOf(bArr10[i15]));
                                i15++;
                            }
                        } else {
                            cArr = charArray;
                            for (byte b : new String(new char[]{c}).getBytes("UTF8")) {
                                arrayList.add(Byte.valueOf(b));
                            }
                            arrayList.add((byte) 0);
                            i4++;
                            charArray = cArr;
                        }
                        cArr = charArray;
                        i4++;
                        charArray = cArr;
                    }
                } catch (UnsupportedEncodingException e2) {
                    e2.printStackTrace();
                }
                if (((Byte) arrayList.get(arrayList.size() - 1)).byteValue() == 0) {
                    arrayList.remove(arrayList.size() - 1);
                }
                bArr4[i3] = new byte[(bArr3[i3].length * 2) - 1];
                bArr2[i3] = new byte[arrayList.size()];
                byte[] bArr11 = bArr3[i3];
                int length3 = bArr11.length;
                int i17 = 0;
                int i18 = 0;
                while (i17 < length3) {
                    byte b2 = bArr11[i17];
                    byte[] bArr12 = bArr4[i3];
                    bArr12[i18] = b2;
                    if (i18 < bArr12.length - 2) {
                        i2 = 1;
                        bArr12[i18 + 1] = 0;
                    } else {
                        i2 = 1;
                    }
                    i18 += 2;
                    i17 += i2;
                }
                Iterator it = arrayList.iterator();
                int i19 = 0;
                while (it.hasNext()) {
                    bArr2[i3][i19] = ((Byte) it.next()).byteValue();
                    i19++;
                }
            }
        }
        if (str != null) {
            try {
                if (new File(str).exists()) {
                    if (new File(str).length() != 0) {
                        try {
                            if (new File(str).exists()) {
                                try {
                                    FileChannel channel = new RandomAccessFile(str, InternalZipConstants.WRITE_MODE).getChannel();
                                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, (int) channel.size());
                                    map.position(0);
                                    int i20 = 0;
                                    while (map.hasRemaining()) {
                                        try {
                                            int iPosition = map.position();
                                            byte b3 = map.get();
                                            for (int i21 = 0; i21 < length; i21++) {
                                                byte[] bArr13 = bArr3[i21];
                                                if (bArr13 != null && b3 == bArr13[0]) {
                                                    int i22 = iPosition + 1;
                                                    map.position(i22);
                                                    byte b4 = map.get();
                                                    int i23 = 1;
                                                    while (map.hasRemaining()) {
                                                        byte[] bArr14 = bArr3[i21];
                                                        if (i23 >= bArr14.length || b4 != bArr14[i23]) {
                                                            break;
                                                        }
                                                        i23++;
                                                        if (i23 == bArr14.length) {
                                                            map.position(iPosition);
                                                            map.put(bArr[i21]);
                                                            map.force();
                                                            i20++;
                                                        }
                                                        if (map.hasRemaining()) {
                                                            b4 = map.get();
                                                        }
                                                    }
                                                    map.position(i22);
                                                }
                                                byte[] bArr15 = bArr4[i21];
                                                if (bArr15 != null && b3 == bArr15[0]) {
                                                    int i24 = iPosition + 1;
                                                    map.position(i24);
                                                    byte b5 = map.get();
                                                    int i25 = 1;
                                                    while (map.hasRemaining()) {
                                                        byte[] bArr16 = bArr4[i21];
                                                        if (i25 >= bArr16.length || b5 != bArr16[i25]) {
                                                            break;
                                                        }
                                                        i25++;
                                                        if (i25 == bArr16.length) {
                                                            map.position(iPosition);
                                                            map.put(bArr2[i21]);
                                                            map.force();
                                                            i20++;
                                                        }
                                                        if (map.hasRemaining()) {
                                                            b5 = map.get();
                                                        }
                                                    }
                                                    map.position(i24);
                                                }
                                            }
                                            map.position(iPosition + 1);
                                        } catch (Exception e3) {
                                            e = e3;
                                            i = i20;
                                            try {
                                                e.printStackTrace();
                                                return i;
                                            } catch (Exception e4) {
                                                e = e4;
                                                try {
                                                    e.printStackTrace();
                                                    return i;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    C3069.m8102(e);
                                                    return i;
                                                }
                                            }
                                        }
                                    }
                                    channel.close();
                                    return i20;
                                } catch (Exception e6) {
                                    e = e6;
                                    i = 0;
                                }
                            }
                        } catch (Exception e7) {
                            e = e7;
                            i = 0;
                        }
                    }
                }
            } catch (Exception e8) {
                e = e8;
                i = 0;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ˎי, reason: contains not printable characters */
    public static void m7236(ArrayList<C2727> arrayList) {
        if (arrayList != null) {
            for (C2727 c2727 : arrayList) {
                if (!c2727.f7554.equals("")) {
                    c2727.f7562 = false;
                    c2727.f7558.clear();
                    c2727.f7557.clear();
                    c2727.f7560.clear();
                    c2727.f7559.clear();
                    c2727.f7563 = false;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x02f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: ˎـ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m7237(java.lang.String r18, java.lang.String r19, java.util.ArrayList<p085.C3005> r20, boolean r21, java.io.File r22, boolean r23, java.util.ArrayList<p040.C2726> r24, java.io.File r25, p038.C2692 r26) throws java.lang.IllegalAccessException, com.android.apksig.apk.MinSdkVersionException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instruction units count: 1110
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7237(java.lang.String, java.lang.String, java.util.ArrayList, boolean, java.io.File, boolean, java.util.ArrayList, java.io.File, ʼˏ.ʼ):boolean");
    }

    /* JADX INFO: renamed from: ˎٴ, reason: contains not printable characters */
    public static boolean m7238(String str, String str2, ArrayList<C3005> arrayList, boolean z, boolean z2) throws IllegalAccessException, MinSdkVersionException, InvocationTargetException {
        m7075();
        m7132();
        ArrayList<SignerParams> arrayList2 = new ArrayList(1);
        SignerParams signerParams = new SignerParams();
        signerParams.setKeyFile(C3069.f9236 + "/Modified/Keys/testkey.pk8");
        signerParams.setCertFile(C3069.f9236 + "/Modified/Keys/testkey.x509.pem");
        arrayList2.add(signerParams);
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        PasswordRetriever passwordRetriever = new PasswordRetriever();
        try {
            int i = 0;
            for (SignerParams signerParams2 : arrayList2) {
                i++;
                signerParams2.setName("signer #" + i);
                ApkSigner.SignerConfig signerConfig = ApkSignerTool.getSignerConfig(signerParams2, passwordRetriever);
                if (signerConfig == null) {
                    passwordRetriever.close();
                    return false;
                }
                arrayList3.add(signerConfig);
            }
            passwordRetriever.close();
            String strM7099 = m7099(new File(str));
            ApkSigner.orig_signer_name = strM7099;
            boolean z3 = (strM7099.equals("") && (z || z2)) ? false : true;
            boolean z4 = !m7160(z);
            boolean z5 = !m7160(z);
            int i2 = z5 ? C3069.f9284 : 14;
            ApkSigner.Builder signingCertificateLineage = new ApkSigner.Builder(arrayList3).setInputApk(new File(str)).setOutputApk(new File(str2)).setOtherSignersSignaturesPreserved(false).setV1SigningEnabled(z3).setV2SigningEnabled(z4).setV3SigningEnabled(z5).setV4SigningEnabled(false).setForceSourceStampOverwrite(false).setVerityEnabled(false).setV4ErrorReportingEnabled(false).setDebuggableApkPermitted(true).setSigningCertificateLineage(null);
            signingCertificateLineage.setMinSdkVersion(i2);
            ApkSigner apkSignerBuild = signingCertificateLineage.build();
            ApkSigner.use_original_signature = z;
            ApkSigner.files_for_add_to_zip = arrayList;
            try {
                apkSignerBuild.sign();
                z4 = apkSignerBuild.mV2SigningEnabled;
            } catch (MinSdkVersionException e) {
                e.getMessage().endsWith(".");
                throw new MinSdkVersionException("Failed to determine APK's minimum supported platform version. Use --min-sdk-version to override", e);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (new File(str2 + ".tmp").exists()) {
                new File(str2 + ".tmp").delete();
            }
            return z4;
        } catch (Throwable th2) {
            try {
                passwordRetriever.close();
            } catch (Throwable th3) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: ˎᐧ, reason: contains not printable characters */
    public static void m7239(String str) {
        ArrayList<File> arrayListM7139 = m7139();
        if (arrayListM7139 != null) {
            try {
                if (arrayListM7139.size() > 0) {
                    for (File file : arrayListM7139) {
                        File file2 = new File(file.getAbsolutePath() + "/Android/obb/" + str);
                        File file3 = new File(file.getAbsolutePath() + "/Android/data/" + str);
                        File file4 = new File(file.getAbsolutePath() + "/Android/obb/!lp_backup_" + str);
                        File file5 = new File(file.getAbsolutePath() + "/Android/data/!lp_backup_" + str);
                        if (file4.exists()) {
                            if (file2.exists()) {
                                file2.delete();
                                file4.renameTo(file2);
                            } else {
                                file4.renameTo(file2);
                            }
                        }
                        if (file5.exists()) {
                            if (file3.exists()) {
                                file3.delete();
                                file5.renameTo(file3);
                            } else {
                                file5.renameTo(file3);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ˎᴵ, reason: contains not printable characters */
    public static void m7240(String str) {
        int i;
        File fileM7063 = m7063(new File(str));
        if (C3069.f9309.booleanValue()) {
            String[] strArr = {"ls", "-dZ", fileM7063.getAbsolutePath()};
            if (new File("/system/bin/toybox").exists()) {
                C3069.m8102("use toybox");
                i = 3;
                strArr = new String[]{"toybox", "ls", "-dZ", fileM7063.getAbsolutePath()};
            } else {
                i = 3;
            }
            String strM7233 = m7233(strArr);
            String[] strArr2 = new String[i];
            strArr2[0] = "chmod";
            strArr2[1] = "777";
            strArr2[2] = str;
            m7243(strArr2);
            if (strM7233 == null || strM7233.equals("")) {
                C3069.m8102("manual:u:object_r:media_rw_data_file:s0");
                m7243("chcon", "u:object_r:media_rw_data_file:s0", str);
                return;
            }
            String[] strArrSplit = strM7233.split("\\s+");
            if (strArrSplit.length > 4 && !strArrSplit[0].contains(":") && !strArrSplit[3].contains(":")) {
                C3069.m8102("0:" + strArrSplit[0]);
                C3069.m8102("1:" + strArrSplit[1]);
                C3069.m8102("2:" + strArrSplit[2]);
                C3069.m8102("3:" + strArrSplit[3]);
                C3069.m8102(strM7233);
            }
            if (strArrSplit.length > 1) {
                if (strArrSplit[0].contains(":")) {
                    C3069.m8102(strArrSplit[0]);
                    m7243("chcon", strArrSplit[0].trim(), str);
                    return;
                } else {
                    if (strArrSplit.length <= 4 || !strArrSplit[3].contains(":")) {
                        return;
                    }
                    C3069.m8102(strArrSplit[3]);
                    m7243("chcon", strArrSplit[3].trim(), str);
                    return;
                }
            }
            return;
        }
        if (C3069.f9268) {
            String[] strArr3 = {"ls -dZ " + fileM7063.getAbsolutePath()};
            if (new File("/system/bin/toybox").exists()) {
                C3069.m8102("use toybox");
                strArr3 = new String[]{"toybox ls -dZ " + fileM7063.getAbsolutePath()};
            }
            String strM7366 = new C2604("").m7366(strArr3);
            m7242("chmod 777 " + str);
            if (strM7366 == null || strM7366.equals("")) {
                C3069.m8102("manual:u:object_r:media_rw_data_file:s0");
                m7242("chcon u:object_r:media_rw_data_file:s0 " + str);
                return;
            }
            String[] strArrSplit2 = strM7366.split("\\s+");
            if (strArrSplit2.length > 4 && !strArrSplit2[0].contains(":") && !strArrSplit2[3].contains(":")) {
                C3069.m8102("0:" + strArrSplit2[0]);
                C3069.m8102("1:" + strArrSplit2[1]);
                C3069.m8102("2:" + strArrSplit2[2]);
                C3069.m8102("3:" + strArrSplit2[3]);
                C3069.m8102(strM7366);
            }
            if (strArrSplit2.length > 1) {
                if (strArrSplit2[0].contains(":")) {
                    C3069.m8102(strArrSplit2[0]);
                    m7242("chcon " + strArrSplit2[0].trim() + " " + str);
                    return;
                }
                if (strArrSplit2.length <= 4 || !strArrSplit2[3].contains(":")) {
                    return;
                }
                C3069.m8102(strArrSplit2[3]);
                m7242("chcon " + strArrSplit2[3].trim() + " " + str);
            }
        }
    }

    /* JADX INFO: renamed from: ˎᵎ, reason: contains not printable characters */
    public static String m7241(Class cls, String... strArr) {
        String str = " " + cls.getName();
        for (String str2 : strArr) {
            str = str + " '" + str2 + "'";
        }
        return new C2604("").m7366(C3069.f9269 + str);
    }

    /* JADX INFO: renamed from: ˎᵔ, reason: contains not printable characters */
    public static void m7242(String str) {
        try {
            m7312();
            if (C3069.f9268) {
                if (C3069.f9280 == null) {
                    C3069.f9280 = new String[0];
                }
                String[] strArr = C3069.f9280;
                int i = 1;
                String[] strArr2 = new String[strArr.length + 1];
                strArr2[0] = str;
                for (String str2 : strArr) {
                    strArr2[i] = str2 + " " + str;
                    i++;
                }
                new C2604("").m7366(strArr2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˎᵢ, reason: contains not printable characters */
    public static void m7243(String... strArr) {
        try {
            m7312();
            m7233(strArr);
            String[] strArr2 = C3069.f9280;
            if (strArr2 == null || strArr2.length <= 0) {
                return;
            }
            int i = 1;
            String[] strArr3 = new String[strArr.length + 1];
            for (String str : strArr) {
                strArr3[i] = str;
                i++;
            }
            for (String str2 : C3069.f9280) {
                strArr3[0] = str2;
                m7233(strArr3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˎⁱ, reason: contains not printable characters */
    public static boolean m7244(File file, String str) {
        JSONObject jSONObject;
        if (file.exists()) {
            try {
                jSONObject = new JSONObject(m7219(file));
            } catch (JSONException e) {
                e.printStackTrace();
                jSONObject = null;
            }
        } else {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("label", str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        C3069.m8102(jSONObject.toString());
        m7250(file, jSONObject.toString());
        return file.exists() && file.length() > 0;
    }

    /* JADX INFO: renamed from: ˎﹳ, reason: contains not printable characters */
    public static boolean m7245(File file) {
        JSONArray jSONArray;
        C3069.m8102("save expansion from xapk");
        try {
            C2522 c2522 = new C2522(file);
            try {
                jSONArray = new JSONObject(new String(C2515.m6641(c2522.m6716(c2522.m6715("manifest.json"))), "utf-8")).getJSONArray("expansions");
            } catch (Throwable unused) {
                C3069.m8102("expansion files not found in хapk");
                jSONArray = null;
            }
            if (jSONArray == null) {
                return true;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                String string = ((JSONObject) jSONArray.get(i)).getString("file");
                File file2 = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + ((JSONObject) jSONArray.get(i)).getString("install_path"));
                if (C3069.f9284 >= 30 && C3069.f9268) {
                    if (!new C2604().m7366(C3069.f9269 + C1674.class.getName() + " '" + file.getAbsolutePath() + "' '" + string + "' '" + file2.getAbsolutePath() + "'").contains("File copied!")) {
                        return false;
                    }
                } else if (!m6987(c2522.m6716(c2522.m6715(string)), file2)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ˎﹶ, reason: contains not printable characters */
    public static boolean m7246(Drawable drawable, File file) {
        if (drawable == null) {
            return false;
        }
        try {
            Bitmap bitmapM7014 = m7014(drawable);
            if (bitmapM7014 == null) {
                return false;
            }
            if (file.exists()) {
                file.delete();
            }
            bitmapM7014.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(file));
            if (file.exists()) {
                return file.length() > 0;
            }
            return false;
        } catch (FileNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ˎﾞ, reason: contains not printable characters */
    public static boolean m7247(File file, String str) {
        m7075();
        try {
            if (!file.exists()) {
                m7063(file).mkdirs();
                file.createNewFile();
            }
            C3069.m8102("...rrunning my app...");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, InternalZipConstants.WRITE_MODE);
            long length = file.length();
            randomAccessFile.seek(file.length());
            randomAccessFile.write(str.getBytes());
            C3069.m8102("...file length..." + randomAccessFile.length());
            randomAccessFile.close();
            return file.length() == length + ((long) str.length());
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static String m7248(String str, String str2) {
        return str.replaceAll("%PACKAGE_NAME%", str2);
    }

    /* JADX INFO: renamed from: ˏʻ, reason: contains not printable characters */
    public static boolean m7249(File file, File file2) {
        m7075();
        try {
            C3069.m8102("...rrunning my app...");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, InternalZipConstants.WRITE_MODE);
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, InternalZipConstants.READ_MODE);
            file.length();
            randomAccessFile.seek(file.length());
            try {
                randomAccessFile.write("#Lucky Patcher block Ads start#\n".getBytes());
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = randomAccessFile2.read(bArr);
                    if (i <= 0) {
                        randomAccessFile.write("#Lucky Patcher block Ads finish#\n\n\n".getBytes());
                        randomAccessFile2.close();
                        randomAccessFile.close();
                        return true;
                    }
                    randomAccessFile.write(bArr, 0, i);
                }
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ˏʼ, reason: contains not printable characters */
    public static boolean m7250(File file, String str) {
        m7075();
        try {
            if (!file.exists()) {
                m7063(file).mkdirs();
                file.createNewFile();
                try {
                    file.setReadable(true, false);
                    file.setWritable(true, false);
                } catch (NoSuchMethodError e) {
                    e.printStackTrace();
                }
            }
            C3069.m8102("...rrunning my app...");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, InternalZipConstants.WRITE_MODE);
            randomAccessFile.setLength(0L);
            randomAccessFile.seek(0L);
            randomAccessFile.write(str.getBytes());
            randomAccessFile.close();
            return file.length() == ((long) str.length());
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ˏʽ, reason: contains not printable characters */
    public static boolean m7251(File file, String str) {
        m7075();
        try {
            if (!file.exists()) {
                return false;
            }
            C3069.m8102("...search text to file...");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, InternalZipConstants.READ_MODE);
            randomAccessFile.seek(0L);
            while (randomAccessFile.getFilePointer() < randomAccessFile.length()) {
                String line = randomAccessFile.readLine();
                if (line != null && line.contains(str.replaceAll("\n", ""))) {
                    return true;
                }
            }
            C3069.m8102("...file length..." + randomAccessFile.length());
            randomAccessFile.close();
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ˏʾ, reason: contains not printable characters */
    public static boolean m7252(String str) {
        C3069.m8102(str);
        return false;
    }

    /* JADX INFO: renamed from: ˏʿ, reason: contains not printable characters */
    public static boolean m7253(String str) {
        C3069.m8102(str);
        return false;
    }

    /* JADX INFO: renamed from: ˏˆ, reason: contains not printable characters */
    public static void m7254(String str) {
        int i;
        if (C3069.f9309.booleanValue()) {
            String[] strArr = {"ls", "-dZ", "/data/media"};
            if (new File("/system/bin/toybox").exists()) {
                i = 3;
                strArr = new String[]{"toybox", "ls", "-dZ", "/data/media"};
            } else {
                i = 3;
            }
            String strM7233 = m7233(strArr);
            String[] strArr2 = new String[i];
            strArr2[0] = "restorecon";
            strArr2[1] = "-v";
            strArr2[2] = str;
            m7233(strArr2);
            String[] strArr3 = new String[i];
            strArr3[0] = "chmod";
            strArr3[1] = "777";
            strArr3[2] = str;
            m7243(strArr3);
            if (strM7233 == null || strM7233.equals("")) {
                m7243("chcon", "u:object_r:media_rw_data_file:s0", str);
                return;
            }
            String[] strArrSplit = strM7233.split("\\s+");
            if (strArrSplit.length > 4 && !strArrSplit[0].contains(":")) {
                strArrSplit[3].contains(":");
            }
            if (strArrSplit.length > 1) {
                if (strArrSplit[0].contains(":")) {
                    m7243("chcon", strArrSplit[0].trim(), str);
                    return;
                } else {
                    if (strArrSplit.length <= 4 || !strArrSplit[3].contains(":")) {
                        return;
                    }
                    m7243("chcon", strArrSplit[3].trim(), str);
                    return;
                }
            }
            return;
        }
        if (C3069.f9268) {
            String[] strArr4 = {"ls", "-dZ", "/data/media"};
            if (new File("/system/bin/toybox").exists()) {
                strArr4 = new String[]{"toybox", "ls", "-dZ", "/data/media"};
            }
            String strM72332 = m7233(strArr4);
            new C2604("").m7366("restorecon -v " + str);
            m7242("chmod 777 " + str);
            if (strM72332 == null || strM72332.equals("")) {
                m7242("chcon u:object_r:media_rw_data_file:s0 " + str);
                return;
            }
            String[] strArrSplit2 = strM72332.split("\\s+");
            if (strArrSplit2.length > 4 && !strArrSplit2[0].contains(":")) {
                strArrSplit2[3].contains(":");
            }
            if (strArrSplit2.length > 1) {
                if (strArrSplit2[0].contains(":")) {
                    m7242("chcon " + strArrSplit2[0].trim() + " " + str);
                    return;
                }
                if (strArrSplit2.length <= 4 || !strArrSplit2[3].contains(":")) {
                    return;
                }
                m7242("chcon " + strArrSplit2[3].trim() + " " + str);
            }
        }
    }

    /* JADX INFO: renamed from: ˏˊ, reason: contains not printable characters */
    public static void m7255(C3033 c3033, File file) {
        String[] strArrSplit;
        try {
            String comment = new ZipFile(file.getAbsolutePath() + "/data.lpbkp").getComment();
            if (comment == null || comment.equals("") || (strArrSplit = comment.split("\n")) == null || strArrSplit.length <= 0) {
                return;
            }
            for (String str : strArrSplit) {
                if (str.contains("version=")) {
                    c3033.f9139 = str.substring(str.lastIndexOf("=") + 1, str.length());
                }
                if (str.contains("versionCode=")) {
                    try {
                        c3033.f9140 = Integer.valueOf(str.substring(str.lastIndexOf("=") + 1, str.length())).intValue();
                    } catch (Throwable th) {
                        th.printStackTrace();
                        c3033.f9140 = 0;
                    }
                }
            }
        } catch (ZipException e) {
            e.printStackTrace();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ˏˋ, reason: contains not printable characters */
    public static final void m7256(int i) {
        String[] strArr = {"MainActivity1", "MainActivity2", "MainActivity3", "MainActivity4", "MainActivity5", "MainActivity6", "MainActivity7", "MainActivity10"};
        try {
            switch (i) {
                case 0:
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[0]), 1, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[7]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[1]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[2]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[3]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[4]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[5]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[6]), 2, 1);
                    if (C3069.f9230 != null && C3069.f9284 > 10) {
                        C3069.f9230.m1895().getActionBar().setIcon(R.drawable.ic_launcher);
                    }
                    break;
                case 1:
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[0]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[7]), 1, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[1]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[2]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[3]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[4]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[5]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[6]), 2, 1);
                    if (C3069.f9230 != null && C3069.f9284 > 10) {
                        C3069.f9230.m1895().getActionBar().setIcon(R.mipmap.ic_launcher2);
                    }
                    break;
                case 2:
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[0]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[7]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[1]), 1, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[2]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[3]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[4]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[5]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[6]), 2, 1);
                    if (C3069.f9230 != null && C3069.f9284 > 10) {
                        C3069.f9230.m1895().getActionBar().setIcon(R.mipmap.ic_launcher3);
                    }
                    break;
                case 3:
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[0]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[7]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[1]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[2]), 1, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[3]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[4]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[5]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[6]), 2, 1);
                    if (C3069.f9230 != null && C3069.f9284 > 10) {
                        C3069.f9230.m1895().getActionBar().setIcon(R.mipmap.ic_launcher4);
                    }
                    break;
                case 4:
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[0]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[7]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[1]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[2]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[3]), 1, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[4]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[5]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[6]), 2, 1);
                    if (C3069.f9230 != null && C3069.f9284 > 10) {
                        C3069.f9230.m1895().getActionBar().setIcon(R.mipmap.ic_launcher5);
                    }
                    break;
                case 5:
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[0]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[7]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[1]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[2]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[3]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[4]), 1, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[5]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[6]), 2, 1);
                    if (C3069.f9230 != null && C3069.f9284 > 10) {
                        C3069.f9230.m1895().getActionBar().setIcon(R.mipmap.ic_launcher6);
                    }
                    break;
                case 6:
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[0]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[7]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[1]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[2]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[3]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[4]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[5]), 1, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[6]), 2, 1);
                    if (C3069.f9230 != null && C3069.f9284 > 10) {
                        C3069.f9230.m1895().getActionBar().setIcon(R.mipmap.ic_launcher7);
                    }
                    break;
                case 7:
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[0]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[7]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[1]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[2]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[3]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[4]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[5]), 2, 1);
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), C3069.m8089().getPackageName() + "." + strArr[6]), 1, 1);
                    if (C3069.f9230 != null && C3069.f9284 > 10) {
                        C3069.f9230.m1895().getActionBar().setIcon(R.mipmap.ic_launcher8);
                    }
                    break;
                default:
                    return;
            }
        } catch (Exception | NoSuchMethodError unused) {
        }
    }

    /* JADX INFO: renamed from: ˏˎ, reason: contains not printable characters */
    public static Context m7257(Context context) {
        try {
            String string = C3069.m8088().getString("force_language", "default");
            if (string.equals("default")) {
                Locale locale = Resources.getSystem().getConfiguration().locale;
                Locale.setDefault(Locale.getDefault());
                Configuration configuration = new Configuration();
                int i = Build.VERSION.SDK_INT;
                if (i >= 17) {
                    configuration.setLocale(locale);
                    configuration.locale = locale;
                } else {
                    configuration.locale = locale;
                }
                if (i >= 17) {
                    configuration.setLayoutDirection(locale);
                }
                if (i > 24) {
                    context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
                    return context.createConfigurationContext(configuration);
                }
                context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
            } else {
                String[] strArrSplit = string.split("_");
                Locale locale2 = strArrSplit.length == 1 ? new Locale(strArrSplit[0]) : null;
                if (strArrSplit.length == 2) {
                    locale2 = new Locale(strArrSplit[0], strArrSplit[1], "");
                    if (strArrSplit[1].equals("rBR")) {
                        locale2 = new Locale(strArrSplit[0], "BR");
                    }
                }
                if (strArrSplit.length == 3) {
                    locale2 = new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
                }
                Locale.setDefault(locale2);
                Configuration configuration2 = new Configuration();
                configuration2.setToDefaults();
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 17) {
                    configuration2.setLocale(locale2);
                    configuration2.locale = locale2;
                } else {
                    configuration2.locale = locale2;
                }
                if (i2 >= 17) {
                    configuration2.setLayoutDirection(locale2);
                }
                if (i2 > 24) {
                    context.getResources().updateConfiguration(configuration2, context.getResources().getDisplayMetrics());
                    return context.createConfigurationContext(configuration2);
                }
                context.getResources().updateConfiguration(configuration2, context.getResources().getDisplayMetrics());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        C3069.f9329 = null;
        return null;
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public static String m7258(String... strArr) {
        boolean z = false;
        for (String str : strArr) {
            if (str.equals("skipOut")) {
                z = true;
            }
        }
        String str2 = "";
        Process processExec = null;
        for (String str3 : strArr) {
            try {
                if (!str3.equals("skipOut")) {
                    processExec = Runtime.getRuntime().exec(new String(str3.getBytes(), "ISO-8859-1"));
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                    if (z) {
                        new C2604("w").m7365(2000L);
                    } else {
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            str2 = str2 + line + "\n";
                        }
                        processExec.waitFor();
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
        if (processExec != null) {
            processExec.destroy();
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX INFO: renamed from: ˏˑ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m7259(java.lang.String r10, java.lang.String r11, java.lang.String r12, boolean r13) {
        /*
            r0 = 2
            r1 = 3
            r2 = 0
            r3 = 1
            java.io.File r4 = new java.io.File
            r4.<init>(r11)
            boolean r4 = r4.exists()
            if (r4 == 0) goto L8e
            java.lang.String r4 = java.io.File.separator
            java.lang.String[] r11 = r11.split(r4)
            java.lang.String r4 = "/"
            r6 = r4
            r5 = 0
        L19:
            int r7 = r11.length
            if (r5 >= r7) goto L8e
            r7 = r11[r5]
            java.lang.String r8 = ""
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L37
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r6)
            r6 = r11[r5]
            r7.append(r6)
            java.lang.String r6 = r7.toString()
        L37:
            boolean r7 = r6.startsWith(r10)
            if (r7 != 0) goto L52
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r6)
            r7.append(r4)
            java.lang.String r7 = r7.toString()
            boolean r7 = r7.startsWith(r10)
            if (r7 == 0) goto L75
        L52:
            if (r13 == 0) goto L74
            java.lang.String r13 = "chown"
            java.lang.String[] r7 = new java.lang.String[r1]
            r7[r2] = r13
            r7[r3] = r12
            r7[r0] = r6
            m7233(r7)
            java.lang.String r7 = ":"
            java.lang.String r9 = "."
            java.lang.String r7 = r12.replace(r7, r9)
            java.lang.String[] r9 = new java.lang.String[r1]
            r9[r2] = r13
            r9[r3] = r7
            r9[r0] = r6
            m7233(r9)
        L74:
            r13 = 1
        L75:
            r7 = r11[r5]
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L8c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r6)
            r7.append(r4)
            java.lang.String r6 = r7.toString()
        L8c:
            int r5 = r5 + r3
            goto L19
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7259(java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    /* JADX INFO: renamed from: ˏי, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m7260(java.lang.String r7, java.lang.String r8, java.lang.String r9, boolean r10) {
        /*
            r0 = 0
            r1 = 1
            java.io.File r2 = new java.io.File
            r2.<init>(r8)
            boolean r2 = r2.exists()
            if (r2 == 0) goto L7b
            java.lang.String r2 = java.io.File.separator
            java.lang.String[] r8 = r8.split(r2)
            java.lang.String r2 = "/"
            r4 = r2
            r3 = 0
        L17:
            int r5 = r8.length
            if (r3 >= r5) goto L7b
            r5 = r8[r3]
            java.lang.String r6 = ""
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L35
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r4 = r8[r3]
            r5.append(r4)
            java.lang.String r4 = r5.toString()
        L35:
            boolean r5 = r4.startsWith(r7)
            if (r5 != 0) goto L50
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            boolean r5 = r5.startsWith(r7)
            if (r5 == 0) goto L62
        L50:
            if (r10 == 0) goto L61
            r10 = 3
            java.lang.String[] r10 = new java.lang.String[r10]
            java.lang.String r5 = "chmod"
            r10[r0] = r5
            r10[r1] = r9
            r5 = 2
            r10[r5] = r4
            m7233(r10)
        L61:
            r10 = 1
        L62:
            r5 = r8[r3]
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L79
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r5.append(r2)
            java.lang.String r4 = r5.toString()
        L79:
            int r3 = r3 + r1
            goto L17
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7260(java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX INFO: renamed from: ˏـ, reason: contains not printable characters */
    public static void m7261(String str, String str2) {
        if (C3069.f9309.booleanValue()) {
            m7243("chmod", "0644", str);
            m7243("chown", "1000." + str2, str);
            m7243("chown", "1000:" + str2, str);
            return;
        }
        m7242("chmod 0644 " + str);
        m7242("chown 1000." + str2 + " " + str);
        m7242("chown 1000:" + str2 + " " + str);
    }

    /* JADX INFO: renamed from: ˏٴ, reason: contains not printable characters */
    public static void m7262(String str) {
        if (C3069.f9309.booleanValue()) {
            m7243("chmod", "0644", str);
            m7243("chown", "0.0", str);
            m7243("chown", "0:0", str);
            return;
        }
        m7242("chmod 0644 " + str);
        m7242("chown 0.0 " + str);
        m7242("chown 0:0 " + str);
    }

    /* JADX INFO: renamed from: ˏᐧ, reason: contains not printable characters */
    public static int m7263(String str, byte[][] bArr, byte b, String str2) {
        byte[] bytes;
        int i;
        boolean z;
        int i2;
        int i3;
        byte[][] bArr2 = bArr;
        m7075();
        C3069.m8102("scan: " + str);
        int i4 = 0;
        int i5 = 1;
        int i6 = 2;
        m7243("chmod", "777", str);
        new ArrayList();
        byte[] bytes2 = null;
        try {
            bytes = "schemas".getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e = e;
            bytes = null;
        }
        try {
            if (!str2.equals("")) {
                bytes2 = str2.getBytes("UTF-8");
            }
        } catch (UnsupportedEncodingException e2) {
            e = e2;
            e.printStackTrace();
        }
        if (str != null) {
            try {
                if (new File(str).exists()) {
                    if (new File(str).length() != 0) {
                        try {
                            if (new File(str).exists()) {
                                try {
                                    FileChannel channel = new RandomAccessFile(str, InternalZipConstants.WRITE_MODE).getChannel();
                                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, (int) channel.size());
                                    map.position(0);
                                    if (map.get() == 100 && map.get() == 101 && map.get() == 120 && map.get() == 10) {
                                        map.position(56);
                                        int iM7327 = m7327(map.get(), map.get(), map.get(), map.get());
                                        byte[] bArr3 = new byte[iM7327 / 4];
                                        map.position(m7327(map.get(), map.get(), map.get(), map.get()));
                                        int[] iArr = new int[iM7327];
                                        for (int i7 = 0; i7 < iM7327; i7++) {
                                            try {
                                                iArr[i7] = m7327(map.get(), map.get(), map.get(), map.get());
                                            } catch (Exception e3) {
                                                e = e3;
                                                try {
                                                    e.printStackTrace();
                                                    return i4;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    try {
                                                        e.printStackTrace();
                                                        return i4;
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        C3069.m8102(e);
                                                        return i4;
                                                    }
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        int i9 = 0;
                                        while (i8 < iM7327) {
                                            try {
                                                map.position(iArr[i8]);
                                                int iM7216 = m7216(map);
                                                byte[] bArr4 = new byte[iM7216];
                                                int iPosition = map.position();
                                                for (int i10 = 0; i10 < iM7216; i10 += i5) {
                                                    bArr4[i10] = map.get();
                                                }
                                                int i11 = 0;
                                                while (i11 < bArr2.length) {
                                                    byte[] bArr5 = (byte[]) Array.get(bArr2, i11);
                                                    if (bArr5.length <= iM7216 && bArr5.length > i6 && (bytes2 == null || iM7216 > bytes2.length)) {
                                                        int i12 = 0;
                                                        boolean z2 = false;
                                                        while (true) {
                                                            if (i12 >= iM7216) {
                                                                i = iM7327;
                                                                break;
                                                            }
                                                            if (bytes2 != null) {
                                                                i = iM7327;
                                                                if (bArr4[0] != bytes2[0] || iM7216 <= bytes2.length) {
                                                                    break;
                                                                }
                                                                int i13 = 0;
                                                                while (i13 < bytes2.length) {
                                                                    boolean z3 = z2;
                                                                    if (bArr4[i13] != bytes2[i13]) {
                                                                        z = true;
                                                                        break;
                                                                    }
                                                                    i13++;
                                                                    z2 = z3;
                                                                }
                                                            } else {
                                                                i = iM7327;
                                                            }
                                                            z = z2;
                                                            byte[] bArr6 = bytes2;
                                                            if (bArr4[i12] == bArr5[0] && !z) {
                                                                int i14 = 1;
                                                                while (i14 < bArr5.length && (i3 = i12 + i14) < iM7216 && bArr4[i3] == bArr5[i14] && !z) {
                                                                    i14++;
                                                                    if (i14 == bArr5.length) {
                                                                        if (bArr5.length > 2) {
                                                                            map.position(iPosition + i12 + (bArr5.length - 1));
                                                                            map.put((byte) (bArr4[(bArr5.length - 1) + i12] - 1));
                                                                        }
                                                                        map.force();
                                                                        i9++;
                                                                    }
                                                                }
                                                            }
                                                            if (bArr4[i12] != bytes[0] || z) {
                                                                z2 = z;
                                                            } else {
                                                                boolean z4 = z;
                                                                int i15 = 1;
                                                                while (i15 < bytes.length && (i2 = i12 + i15) < iM7216 && bArr4[i2] == bytes[i15]) {
                                                                    i15++;
                                                                    if (i15 == bytes.length) {
                                                                        z4 = true;
                                                                    }
                                                                }
                                                                z2 = z4;
                                                            }
                                                            i12++;
                                                            iM7327 = i;
                                                            bytes2 = bArr6;
                                                        }
                                                    } else {
                                                        i = iM7327;
                                                    }
                                                    i11++;
                                                    iM7327 = i;
                                                    bArr2 = bArr;
                                                    bytes2 = bytes2;
                                                    i6 = 2;
                                                }
                                                i8++;
                                                bArr2 = bArr;
                                                i6 = 2;
                                                i5 = 1;
                                            } catch (Exception e6) {
                                                e = e6;
                                                i4 = i9;
                                                e.printStackTrace();
                                                return i4;
                                            }
                                        }
                                        i4 = i9;
                                    } else {
                                        i4 = 0;
                                    }
                                    channel.close();
                                    return i4;
                                } catch (Exception e7) {
                                    e = e7;
                                    i4 = 0;
                                }
                            }
                        } catch (Exception e8) {
                            e = e8;
                            i4 = 0;
                        }
                    }
                }
            } catch (Exception e9) {
                e = e9;
                i4 = 0;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ˏᴵ, reason: contains not printable characters */
    public static void m7264(File file) {
        if (C3069.f9309.booleanValue()) {
            m7243("chmod", "0644", file.getAbsolutePath());
            m7243("chown", "0:0", file.getAbsolutePath());
            m7243("chmod", "0.0", file.getAbsolutePath());
            C3069.m8102("try set context:u:object_r:system_file:s0 " + file.getAbsolutePath());
            m7243("chcon", "u:object_r:system_file:s0", file.getAbsolutePath());
            C3069.m8102("test context for " + file.getAbsolutePath() + ": " + m7129(file));
            return;
        }
        m7242("chmod 0644 " + file.getAbsolutePath());
        m7242("chown 0:0 " + file.getAbsolutePath());
        m7242("chmod 0.0 " + file.getAbsolutePath());
        C3069.m8102("try set context:u:object_r:system_file:s0 " + file.getAbsolutePath());
        m7242("chcon u:object_r:system_file:s0 " + file.getAbsolutePath());
        C3069.m8102("test context for " + file.getAbsolutePath() + ": " + m7129(file));
    }

    /* JADX INFO: renamed from: ˏᵔ, reason: contains not printable characters */
    public static String m7265(String str) {
        try {
            Signature signature = Signature.getInstance("SHA1withRSA");
            signature.initSign(m7109(f7082));
            signature.update(str.getBytes());
            return C2735.m7449(signature.sign());
        } catch (InvalidKeyException e) {
            e.printStackTrace();
            return "";
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return "";
        } catch (SignatureException e3) {
            e3.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: ˏᵢ, reason: contains not printable characters */
    public static String m7266(String str) {
        try {
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initSign(m7109(f7082));
            signature.update(str.getBytes());
            return Base64.encodeToString(signature.sign(), 8);
        } catch (InvalidKeyException e) {
            e.printStackTrace();
            return "";
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return "";
        } catch (SignatureException e3) {
            e3.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: ˏⁱ, reason: contains not printable characters */
    public static void m7267(String str) {
        if (C3069.f9230 != null) {
            C3069.m8114(new RunnableC2639(str));
        }
    }

    /* JADX INFO: renamed from: ˏﹳ, reason: contains not printable characters */
    public static void m7268(Dialog dialog) {
        try {
            C3069.m8114(new RunnableC2632(dialog));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˏﹶ, reason: contains not printable characters */
    public static void m7269(String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener, boolean z, Runnable runnable, long j) {
        f7071 = false;
        try {
            MainActivity mainActivity = C3069.f9244;
            if (mainActivity == null || mainActivity.isFinishing()) {
                return;
            }
            C3006 c3006 = new C3006(C3069.f9230.mo1909(), true);
            LinearLayout linearLayout = (LinearLayout) View.inflate(C3069.f9244, R.layout.ads, null);
            TextView textView = (TextView) linearLayout.findViewById(R.id.dialog_message);
            ((ScrollView) linearLayout.findViewById(R.id.dialog_message_container)).setVisibility(0);
            textView.setMovementMethod(new ScrollingMovementMethod());
            textView.setText(str2);
            if (z) {
                try {
                    Linkify.addLinks(textView, 3);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            c3006.m8019(linearLayout);
            f7072 = c3006.m8007().m8021(str).m8036(R.drawable.ic_vopros).m8009(str3, onClickListener).m8040(m7144(R.string.no), onClickListener2).m8032(onCancelListener).m8006();
            if (C3069.m8088().getBoolean("remove_ads", false)) {
                m7272(str, str2, str3, onClickListener, onClickListener2, onCancelListener, z);
                C3069.m8111(11);
                return;
            }
            C3069.m8102("Try show ads dialog");
            try {
                Timer timer = new Timer("ads timer");
                C2605 c2605 = new C2605(runnable);
                C3069.m8102("Start timer");
                timer.schedule(c2605, j);
                m7021(linearLayout, new RunnableC2612(timer, c2605), timer, c2605);
            } catch (Throwable th2) {
                m7272(str, str2, str3, onClickListener, onClickListener2, onCancelListener, z);
                C3069.m8111(11);
                th2.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˏﾞ, reason: contains not printable characters */
    public static void m7270(Dialog dialog) {
        try {
            MainActivity mainActivity = C3069.f9244;
            if (mainActivity == null || mainActivity.isFinishing()) {
                return;
            }
            if (C3069.f9345.size() != 0 && C3069.f9345.size() != 1) {
                return;
            }
            dialog.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static boolean m7271(String str) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return m7241(C1738.class, C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir).contains("art file found");
    }

    /* JADX INFO: renamed from: ˑʻ, reason: contains not printable characters */
    public static void m7272(String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener, boolean z) {
        C3069.m8114(new RunnableC2682(str, str2, str3, onClickListener, onClickListener2, onCancelListener, z));
    }

    /* JADX INFO: renamed from: ˑʼ, reason: contains not printable characters */
    public static void m7273(String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
        try {
            MainActivity mainActivity = C3069.f9244;
            if (mainActivity == null || mainActivity.isFinishing()) {
                return;
            }
            C3069.m8114(new RunnableC2614(str4, str, str2, str3, onClickListener, onClickListener2, onCancelListener));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˑʽ, reason: contains not printable characters */
    public static void m7274(String str, SpannableStringBuilder spannableStringBuilder, String str2, DialogInterface.OnClickListener onClickListener, String str3, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
        try {
            MainActivity mainActivity = C3069.f9244;
            if (mainActivity != null && !mainActivity.isFinishing()) {
                C3006 c3006 = new C3006(C3069.f9244);
                if (str3 == null || str3.equals("")) {
                    Dialog dialogM8006 = c3006.m8021(str).m8037(spannableStringBuilder).m8036(R.drawable.ic_vopros).m8009(str2, onClickListener).m8034(true).m8032(onCancelListener).m8006();
                    m7270(dialogM8006);
                    dialogM8006.findViewById(android.R.id.message);
                } else {
                    Dialog dialogM80062 = c3006.m8021(str).m8037(spannableStringBuilder).m8036(R.drawable.ic_vopros).m8009(str2, onClickListener).m8040(str3, onClickListener2).m8034(true).m8032(onCancelListener).m8006();
                    m7270(dialogM80062);
                    dialogM80062.findViewById(android.R.id.message);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˑʾ, reason: contains not printable characters */
    public static void m7275(String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
        try {
            MainActivity mainActivity = C3069.f9244;
            if (mainActivity != null && !mainActivity.isFinishing()) {
                C3006 c3006 = new C3006(C3069.f9244);
                if (str4 == null || str4.equals("")) {
                    Dialog dialogM8006 = c3006.m8021(str).m8038(str2).m8036(R.drawable.ic_vopros).m8009(str3, onClickListener).m8034(true).m8032(onCancelListener).m8006();
                    m7270(dialogM8006);
                    dialogM8006.findViewById(android.R.id.message);
                } else {
                    Dialog dialogM80062 = c3006.m8021(str).m8038(str2).m8036(R.drawable.ic_vopros).m8009(str3, onClickListener).m8040(str4, onClickListener2).m8034(true).m8032(onCancelListener).m8006();
                    m7270(dialogM80062);
                    dialogM80062.findViewById(android.R.id.message);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˑʿ, reason: contains not printable characters */
    public static void m7276(String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
        if (C3069.f9230 != null) {
            C3069.m8114(new RunnableC2666(str, str2, onClickListener, onClickListener2, onCancelListener));
        }
    }

    /* JADX INFO: renamed from: ˑˆ, reason: contains not printable characters */
    public static void m7277(String str, String str2, String str3, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, boolean z, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener, boolean z2) {
        C3069.m8114(new RunnableC2679(str, str2, onClickListener, onClickListener2, onCancelListener, str3, onCheckedChangeListener, z, z2));
    }

    /* JADX INFO: renamed from: ˑˈ, reason: contains not printable characters */
    public static void m7278(String str, String str2, String str3, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, boolean z, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener, boolean z2) {
        C3069.m8114(new RunnableC2661(str, str2, onClickListener, onClickListener2, onCancelListener, str3, onCheckedChangeListener, z, z2));
    }

    /* JADX INFO: renamed from: ˑˉ, reason: contains not printable characters */
    public static void m7279(String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
        if (C3069.f9230 != null) {
            C3069.m8114(new RunnableC2615(str, str2, onClickListener, onClickListener2, onCancelListener));
        }
    }

    /* JADX INFO: renamed from: ˑˊ, reason: contains not printable characters */
    public static void m7280(Activity activity, String str, String str2) {
        if (activity != null) {
            activity.runOnUiThread(new RunnableC2616(activity, str, str2));
        }
    }

    /* JADX INFO: renamed from: ˑˋ, reason: contains not printable characters */
    public static void m7281(String str, String str2, String str3, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, boolean z, DialogInterface.OnClickListener onClickListener, boolean z2) {
        C3069.m8114(new RunnableC2637(str, str2, onClickListener, str3, onCheckedChangeListener, z, z2));
    }

    /* JADX INFO: renamed from: ˑˎ, reason: contains not printable characters */
    public static void m7282(Activity activity, String str, SpannableStringBuilder spannableStringBuilder) {
        if (activity != null) {
            activity.runOnUiThread(new RunnableC2620(activity, str, spannableStringBuilder));
        }
    }

    /* JADX INFO: renamed from: ˑˏ, reason: contains not printable characters */
    public static void m7283(Activity activity, String str, String str2) {
        if (activity != null) {
            activity.runOnUiThread(new RunnableC2626(activity, str, str2));
        }
    }

    /* JADX INFO: renamed from: ˑי, reason: contains not printable characters */
    public static void m7284(Activity activity, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener) {
        if (activity != null) {
            activity.runOnUiThread(new RunnableC2624(activity, str, str2, str3, onClickListener));
        }
    }

    /* JADX INFO: renamed from: ˑـ, reason: contains not printable characters */
    public static void m7285(String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener) {
        try {
            C3069.m8114(new RunnableC2677(str, str2, onClickListener, onCancelListener));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˑٴ, reason: contains not printable characters */
    public static void m7286(int i, String str, String str2, String str3) {
        if (C3069.m8088().getBoolean("hide_notify", false)) {
            return;
        }
        System.currentTimeMillis();
        C3069.m8089();
        NotificationManager notificationManager = (NotificationManager) C3069.m8089().getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26 && notificationManager.getNotificationChannel("default_channel_id") == null) {
            NotificationChannel notificationChannel = new NotificationChannel("default_channel_id", str, 3);
            notificationChannel.enableVibration(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        notificationManager.notify(i, new C0510.C0513(C3069.m8089(), "default_channel_id").m1536(PendingIntent.getActivity(C3069.m8089(), 0, new Intent(C3069.m8089(), (Class<?>) MainActivity.class), 33554432)).m1538(str).m1537(str3).m1541(R.drawable.ic_notify).m1533());
    }

    /* JADX INFO: renamed from: ˑᐧ, reason: contains not printable characters */
    public static void m7287(String str, String str2, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        WindowManager windowManager = (WindowManager) C3069.m8089().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 17;
        layoutParams.type = 2003;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.alpha = 1.0f;
        layoutParams.packageName = C3069.m8089().getPackageName();
        layoutParams.buttonBrightness = 1.0f;
        layoutParams.windowAnimations = android.R.style.Animation.Dialog;
        View viewInflate = View.inflate(C3069.m8089(), R.layout.sys_dialog, null);
        Button button = (Button) viewInflate.findViewById(R.id.button_yes);
        Button button2 = (Button) viewInflate.findViewById(R.id.button_no);
        TextView textView = (TextView) viewInflate.findViewById(R.id.message);
        ((TextView) viewInflate.findViewById(R.id.TitleText)).setText(str);
        textView.setText(str2);
        button.setOnClickListener(onClickListener);
        button2.setOnClickListener(onClickListener2);
        button.setOnKeyListener(new ViewOnKeyListenerC2670(windowManager));
        windowManager.addView(viewInflate, layoutParams);
    }

    /* JADX INFO: renamed from: ˑᴵ, reason: contains not printable characters */
    public static boolean m7288(String str, String str2) {
        try {
            WindowManager windowManager = (WindowManager) C3069.m8089().getSystemService("window");
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.gravity = 17;
            layoutParams.type = 2003;
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.alpha = 1.0f;
            layoutParams.packageName = C3069.m8089().getPackageName();
            layoutParams.buttonBrightness = 1.0f;
            layoutParams.windowAnimations = R.style.full_screen_dialog;
            View viewInflate = View.inflate(C3069.m8089(), R.layout.sys_dialog_ok, null);
            Button button = (Button) viewInflate.findViewById(R.id.button_ok);
            TextView textView = (TextView) viewInflate.findViewById(R.id.message);
            ((TextView) viewInflate.findViewById(R.id.TitleText)).setText(str);
            textView.setText(str2);
            button.setOnClickListener(new ViewOnClickListenerC2673(windowManager));
            button.setOnKeyListener(new ViewOnKeyListenerC2676(windowManager));
            windowManager.addView(viewInflate, layoutParams);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ˑᵔ, reason: contains not printable characters */
    public static void m7289(String str) {
        Intent launchIntentForPackage = C3069.m8092().getLaunchIntentForPackage(str);
        if (str == null) {
            C3069.m8102("Error LP: pkgname is null");
        }
        if (launchIntentForPackage == null) {
            C3069.m8102("Error LP: launch intent is null");
        }
        if (launchIntentForPackage == null) {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.addCategory("android.intent.category.LAUNCHER");
            List<ResolveInfo> listQueryIntentActivities = C3069.m8092().queryIntentActivities(intent, 0);
            if (listQueryIntentActivities != null) {
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ResolveInfo next = it.next();
                    if (next.activityInfo.packageName.equals(str)) {
                        ActivityInfo activityInfo = next.activityInfo;
                        ComponentName componentName = new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name);
                        launchIntentForPackage = new Intent("android.intent.action.MAIN");
                        launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
                        launchIntentForPackage.setComponent(componentName);
                        break;
                    }
                }
            }
        }
        if (!C3069.f9268) {
            MainActivity mainActivity = C3069.f9244;
            if (mainActivity == null || launchIntentForPackage == null) {
                return;
            }
            mainActivity.startActivity(launchIntentForPackage);
            return;
        }
        if (launchIntentForPackage != null) {
            new C2604("").m7366("am start -n " + str + InternalZipConstants.ZIP_FILE_SEPARATOR + launchIntentForPackage.getComponent().getClassName());
        }
    }

    /* JADX INFO: renamed from: ˑᵢ, reason: contains not printable characters */
    public static void m7290() {
        String[] strArrSplit;
        System.out.println("SU Java-Code Running!");
        C3069.f9309 = Boolean.TRUE;
        C3069.f9235 = "";
        Thread.setDefaultUncaughtExceptionHandler(new C2613());
        for (String str : m7131()) {
            new File(str);
            File file = new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9343);
            if (file.exists() && file.canRead() && (strArrSplit = m7219(file).split("%chelpus%")) != null && strArrSplit.length > 0) {
                for (int i = 0; i < strArrSplit.length; i++) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                    }
                                }
                                C3069.f9282 = true;
                                C3069.f9280 = m6982(strArrSplit[i]);
                            }
                            C3069.f9232 = strArrSplit[i];
                            C3069.f9282 = true;
                            C3069.f9280 = m6982(strArrSplit[i]);
                        } else {
                            C3069.f9284 = Integer.parseInt(strArrSplit[i]);
                        }
                        C3069.f9231 = strArrSplit[i];
                        C3069.f9232 = strArrSplit[i];
                        C3069.f9282 = true;
                        C3069.f9280 = m6982(strArrSplit[i]);
                    } else {
                        C3069.f9235 = strArrSplit[i];
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˑⁱ, reason: contains not printable characters */
    public static void m7291(Object obj) {
        if (obj != null) {
            System.out.println("SU Java-Code Running! " + obj.getClass().getName());
        }
        C3069.f9309 = Boolean.TRUE;
        C3069.f9235 = "";
        Thread.setDefaultUncaughtExceptionHandler(new C2607());
        for (String str : m7131()) {
            new File(str);
            File file = new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9343);
            if (file.exists() && file.canRead()) {
                String[] strArrSplit = m7219(file).split("%chelpus%");
                if (strArrSplit != null && strArrSplit.length > 0) {
                    for (int i = 0; i < strArrSplit.length; i++) {
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i != 4) {
                                        }
                                    }
                                    C3069.f9282 = true;
                                    C3069.f9280 = m6982(strArrSplit[i]);
                                }
                                C3069.f9232 = strArrSplit[i];
                                C3069.f9282 = true;
                                C3069.f9280 = m6982(strArrSplit[i]);
                            } else {
                                C3069.f9284 = Integer.parseInt(strArrSplit[i]);
                            }
                            C3069.f9231 = strArrSplit[i];
                            C3069.f9232 = strArrSplit[i];
                            C3069.f9282 = true;
                            C3069.f9280 = m6982(strArrSplit[i]);
                        } else {
                            C3069.f9235 = strArrSplit[i];
                        }
                    }
                }
                if (obj != null) {
                    System.out.println("tools read:" + C3069.f9235 + "/busybox");
                }
                if (new File(C3069.f9235 + "/busybox").exists()) {
                    if (obj != null) {
                        System.out.println("Lucky Patcher found utils.");
                    } else if (obj != null) {
                        System.out.println("Lucky Patcher not found busybox util.");
                    }
                }
            } else if (obj != null) {
                System.out.println("Lucky Patcher not found utils.");
            }
        }
    }

    /* JADX INFO: renamed from: ˑﹳ, reason: contains not printable characters */
    public static String m7292(String str) {
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        int i = length - 1;
        byte b = bytes[i];
        if (b == 122 || b == 90) {
            int i2 = length - 2;
            bytes[i2] = (byte) (bytes[i2] + 1);
            bytes[i] = 97;
        } else {
            bytes[i] = (byte) (b + 1);
        }
        return new String(bytes);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static void m7293(String str) {
        ArrayList<File> arrayListM7139 = m7139();
        if (arrayListM7139 != null) {
            try {
                if (arrayListM7139.size() > 0) {
                    for (File file : arrayListM7139) {
                        File file2 = new File(file.getAbsolutePath() + "/Android/obb/" + str);
                        File file3 = new File(file.getAbsolutePath() + "/Android/data/" + str);
                        File file4 = new File(file.getAbsolutePath() + "/Android/obb/!lp_backup_" + str);
                        File file5 = new File(file.getAbsolutePath() + "/Android/data/!lp_backup_" + str);
                        if (file2.exists()) {
                            if (file4.exists()) {
                                if (C3069.f9268) {
                                    new C2604("").m7352(file4, "777");
                                }
                                file4.delete();
                                if (C3069.f9268) {
                                    new C2604("").m7352(file2, "777");
                                }
                                file2.renameTo(file4);
                            } else {
                                if (C3069.f9268) {
                                    new C2604("").m7352(file2, "777");
                                }
                                file2.renameTo(file4);
                            }
                        }
                        if (file3.exists()) {
                            if (file5.exists()) {
                                if (C3069.f9268) {
                                    new C2604("").m7352(file5, "777");
                                }
                                file5.delete();
                                if (C3069.f9268) {
                                    new C2604("").m7352(file3, "777");
                                }
                                file3.renameTo(file5);
                            } else {
                                if (C3069.f9268) {
                                    new C2604("").m7352(file3, "777");
                                }
                                file3.renameTo(file5);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: יʻ, reason: contains not printable characters */
    public static void m7294(File file, File file2) {
        new C2604().m7363(file, file2);
        new C2604().m7364(file2, file);
    }

    /* JADX INFO: renamed from: יʼ, reason: contains not printable characters */
    public static boolean m7295(boolean z, String str) {
        C3069.m8102("test path.");
        try {
            if (!new File(str).exists()) {
                new File(str).mkdirs();
            }
            if (!new File(str).exists()) {
                m7280(C3069.f9244, m7144(R.string.warning), m7144(R.string.messagePath));
                return false;
            }
            if (!new File(str + "/tmp.txt").createNewFile()) {
                if (z) {
                    m7280(C3069.f9244, m7144(R.string.warning), m7144(R.string.messagePath));
                }
                return false;
            }
            new File(str + "/tmp.txt").delete();
            return true;
        } catch (IOException unused) {
            if (z) {
                m7280(C3069.f9244, m7144(R.string.warning), m7144(R.string.messagePath));
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: יʽ, reason: contains not printable characters */
    public static void m7296(Context context, String str, String str2) {
        C3069.m8114(new RunnableC2641(str2, str));
    }

    /* JADX INFO: renamed from: יʾ, reason: contains not printable characters */
    private static byte[] m7297(int i, int i2) {
        throw new IllegalArgumentException("bad utf-8 byte " + C2333.m6252(i) + " at offset " + C2333.m6253(i2));
    }

    /* JADX INFO: renamed from: יʿ, reason: contains not printable characters */
    public static String m7298(byte[] bArr) {
        String str = "";
        for (byte b : bArr) {
            int i = b & 255;
            if (i <= 15) {
                str = str + "0";
            }
            str = str + Integer.toHexString(i);
        }
        return str;
    }

    /* JADX INFO: renamed from: יˆ, reason: contains not printable characters */
    public static String m7299(String str) {
        char[] cArr = new char[str.length()];
        try {
            String pkgName = PkgName.getPkgName();
            char[] charArray = str.toCharArray();
            char[] charArray2 = pkgName.toCharArray();
            for (int i = 0; i < charArray.length; i++) {
                char c = charArray[i];
                int i2 = i + 3;
                int length = charArray2.length - 1;
                if (i2 > length) {
                    i2 -= length * (i2 / length);
                }
                char c2 = charArray2[i2];
                int i3 = c > c2 ? c - c2 : c2 - c;
                if (i3 > 62) {
                    i3 -= (i3 / 62) * 62;
                }
                cArr[i] = "01234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(i3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return new String(cArr).toLowerCase();
    }

    /* JADX INFO: renamed from: יˈ, reason: contains not printable characters */
    public static boolean m7300(String[] strArr, String str) throws Throwable {
        m7075();
        long j = 0;
        long j2 = 0;
        int i = 255;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (new File(strArr[i2] + InternalZipConstants.ZIP_FILE_SEPARATOR + str).canRead()) {
                long jLastModified = new File(strArr[i2] + InternalZipConstants.ZIP_FILE_SEPARATOR + str).lastModified();
                if (i2 > 0 && j2 != jLastModified) {
                    if (j2 > jLastModified) {
                        i = i2 - 1;
                    }
                    if (j2 < jLastModified) {
                        i = i2;
                    }
                }
                j2 = jLastModified;
            }
        }
        if (i != 255) {
            for (int i3 = 0; i3 < strArr.length; i3++) {
                if (i3 != i) {
                    if (new File(strArr[i3] + InternalZipConstants.ZIP_FILE_SEPARATOR + str).canWrite()) {
                        m6986(new File(strArr[i] + InternalZipConstants.ZIP_FILE_SEPARATOR + str), new File(strArr[i3] + InternalZipConstants.ZIP_FILE_SEPARATOR + str));
                        m7026(strArr[i] + InternalZipConstants.ZIP_FILE_SEPARATOR + str);
                        m7026(strArr[i3] + InternalZipConstants.ZIP_FILE_SEPARATOR + str);
                        new File(strArr[i3] + InternalZipConstants.ZIP_FILE_SEPARATOR + str).setLastModified(new File(strArr[i] + InternalZipConstants.ZIP_FILE_SEPARATOR + str).lastModified());
                    }
                }
            }
            C3069.m8102("Synchronize files... from " + strArr[i]);
        }
        int i4 = 255;
        for (int i5 = 0; i5 < strArr.length; i5++) {
            if (new File(strArr[i5] + InternalZipConstants.ZIP_FILE_SEPARATOR + str).canRead()) {
                long jLastModified2 = new File(strArr[i5] + InternalZipConstants.ZIP_FILE_SEPARATOR + str).lastModified();
                if (i5 > 0 && j != jLastModified2) {
                    if (j > jLastModified2) {
                        i4 = i5 - 1;
                    }
                    if (j < jLastModified2) {
                        i4 = i5;
                    }
                }
                j = jLastModified2;
            }
        }
        return i4 == 255;
    }

    /* JADX INFO: renamed from: יˉ, reason: contains not printable characters */
    public static final void m7301(String str) {
        String string = C3069.m8088().getString("patch_dalvik_on_boot_patterns", "");
        if (str.contains("patch1")) {
            C3069.m8088().edit().putString("patch_dalvik_on_boot_patterns", string.replaceAll("patch1", "")).commit();
        }
        String string2 = C3069.m8088().getString("patch_dalvik_on_boot_patterns", "");
        if (str.contains("patch2")) {
            C3069.m8088().edit().putString("patch_dalvik_on_boot_patterns", string2.replaceAll("patch2", "")).commit();
        }
        String string3 = C3069.m8088().getString("patch_dalvik_on_boot_patterns", "");
        if (str.contains("patch3")) {
            C3069.m8088().edit().putString("patch_dalvik_on_boot_patterns", string3.replaceAll("patch3", "")).commit();
        }
    }

    /* JADX INFO: renamed from: יˊ, reason: contains not printable characters */
    public static final void m7302() {
        C3069.m8088().edit().putString("patch_dalvik_on_boot_patterns", "").commit();
    }

    /* JADX INFO: renamed from: יˋ, reason: contains not printable characters */
    public static final void m7303(String str) {
        String string = C3069.m8088().getString("patch_dalvik_on_boot_patterns", "");
        if (str.contains("patch1")) {
            C3069.m8088().edit().putString("patch_dalvik_on_boot_patterns", string.replaceAll("patch1", "") + "patch1").commit();
        }
        String string2 = C3069.m8088().getString("patch_dalvik_on_boot_patterns", "");
        if (str.contains("patch2")) {
            C3069.m8088().edit().putString("patch_dalvik_on_boot_patterns", string2.replaceAll("patch2", "") + "patch2").commit();
        }
        String string3 = C3069.m8088().getString("patch_dalvik_on_boot_patterns", "");
        if (str.contains("patch3")) {
            C3069.m8088().edit().putString("patch_dalvik_on_boot_patterns", string3.replaceAll("patch3", "") + "patch3").commit();
        }
    }

    /* JADX INFO: renamed from: יˎ, reason: contains not printable characters */
    public static void m7304(Activity activity, String str, Integer num) {
        if (activity != null) {
            if (num == null) {
                C3069.m8114(new RunnableC2635(str, activity));
            } else {
                C3069.m8114(new RunnableC2633(str, activity, num));
            }
        }
    }

    /* JADX INFO: renamed from: יˏ, reason: contains not printable characters */
    public static void m7305(File file) {
        if (C3069.f9284 < 26) {
            if (C3069.f9309.booleanValue()) {
                m7243("unlink", file.getAbsolutePath());
                return;
            } else {
                if (C3069.f9268) {
                    m7242("unlink " + file.getAbsolutePath());
                    return;
                }
                return;
            }
        }
        try {
            Reflection.getDeclaredMethod(Class.forName("android.system.Os"), "unlink", String.class).invoke(null, file.getAbsolutePath());
        } catch (Throwable unused) {
        }
        if (C3069.f9309.booleanValue()) {
            m7243("unlink", file.getAbsolutePath());
        } else if (C3069.f9268) {
            m7242("unlink " + file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: יˑ, reason: contains not printable characters */
    public static boolean m7306(File file, String str, File file2) {
        Iterator<C3875> it;
        boolean z = false;
        byte[] bArr = new byte[4096];
        try {
            C3877 c3877M8446 = C3877.m8446(file.getAbsolutePath());
            Iterator<C3875> it2 = c3877M8446.m8448().values().iterator();
            boolean z2 = false;
            while (it2.hasNext()) {
                try {
                    C3875 next = it2.next();
                    String strM8435 = next.m8435();
                    if (strM8435.equals(str)) {
                        InputStream inputStreamM8433 = next.m8433();
                        if (file2.exists()) {
                            file2.delete();
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        while (true) {
                            int i = inputStreamM8433.read(bArr);
                            it = it2;
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i);
                            it2 = it;
                        }
                        fileOutputStream.close();
                        if (C3069.f9309.booleanValue()) {
                            if (C3069.f9268) {
                                m7233("chmod", "777", file2.getAbsolutePath());
                            }
                        } else if (C3069.f9268) {
                            m7242("chmod 777 " + file2.getAbsolutePath());
                        }
                        C3069.m8102("unpack " + strM8435);
                        if (file2.exists()) {
                            z2 = true;
                        }
                    } else {
                        it = it2;
                    }
                    it2 = it;
                } catch (Throwable th) {
                    th = th;
                    z = z2;
                    th.printStackTrace();
                }
            }
            if (c3877M8446.m8448().values().size() != 0) {
                return z2;
            }
            C3069.m8102("start alternative unpacker");
            try {
                ZipFile zipFile = new ZipFile(file);
                for (FileHeader fileHeader : zipFile.getFileHeaders()) {
                    String fileName = fileHeader.getFileName();
                    if (fileName.equals(str)) {
                        if (file2.exists()) {
                            file2.delete();
                        }
                        zipFile.extractFile(fileHeader, m7063(file2).getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR);
                        new File(m7063(file2).getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + fileName).renameTo(file2);
                        boolean z3 = file2.exists() ? true : z2;
                        try {
                            if (C3069.f9309.booleanValue()) {
                                if (C3069.f9268) {
                                    m7233("chmod", "777", file2.getAbsolutePath());
                                }
                            } else if (C3069.f9268) {
                                m7242("chmod 777 " + file2.getAbsolutePath());
                            }
                            C3069.m8102("unpack " + fileName);
                            z2 = z3;
                        } catch (Throwable th2) {
                            th = th2;
                            z = z3;
                            th.printStackTrace();
                            return z;
                        }
                    }
                }
                return z2;
            } catch (Throwable th3) {
                th = th3;
                z = z2;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        return z;
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    public static long m7307(String str) throws Exception {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(new File(str));
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[16384];
            CRC32 crc32 = new CRC32();
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    long value = crc32.getValue();
                    try {
                        fileInputStream.close();
                        return value;
                    } catch (IOException unused) {
                        throw new Exception("error while closing the file after calculating crc");
                    }
                }
                crc32.update(bArr, 0, i);
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused2) {
                    throw new Exception("error while closing the file after calculating crc");
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: יـ, reason: contains not printable characters */
    public static void m7308(File file, File file2) {
        InputStream inputStreamM6716;
        file2.mkdirs();
        try {
            C2522 c2522 = new C2522(file);
            Enumeration<C2521> enumerationM6714 = c2522.m6714();
            while (enumerationM6714.hasMoreElements()) {
                C2521 c2521NextElement = enumerationM6714.nextElement();
                c2521NextElement.getName();
                if (c2521NextElement.isDirectory()) {
                    new File(file2 + InternalZipConstants.ZIP_FILE_SEPARATOR + c2521NextElement.getName()).mkdirs();
                } else {
                    try {
                        inputStreamM6716 = c2522.m6716(c2521NextElement);
                    } catch (Throwable th) {
                        th = th;
                        inputStreamM6716 = null;
                    }
                    try {
                        m6987(inputStreamM6716, new File(file2.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + c2521NextElement.getName()));
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            th.printStackTrace();
                            if (inputStreamM6716 != null) {
                            }
                        } catch (Throwable th3) {
                            if (inputStreamM6716 != null) {
                                inputStreamM6716.close();
                            }
                            throw th3;
                        }
                    }
                    if (inputStreamM6716 != null) {
                        inputStreamM6716.close();
                    }
                }
            }
            c2522.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: יٴ, reason: contains not printable characters */
    public static byte[] m7309(MappedByteBuffer mappedByteBuffer, int i) throws UnsupportedEncodingException {
        char c;
        int i2;
        ThreadLocal<char[]> threadLocal = f7074;
        char[] cArr = threadLocal.get();
        if (cArr == null || cArr.length < i) {
            cArr = new char[i];
            threadLocal.set(cArr);
        }
        int i3 = 0;
        while (i > 0) {
            byte b = mappedByteBuffer.get();
            int i4 = b & 255;
            switch (i4 >> 4) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    if (i4 == 0) {
                        return m7297(i4, mappedByteBuffer.position());
                    }
                    c = (char) i4;
                    continue;
                    cArr[i3] = c;
                    i3++;
                    i--;
                    break;
                case 8:
                case 9:
                case 10:
                case 11:
                default:
                    return m7297(i4, mappedByteBuffer.position());
                case 12:
                case 13:
                    byte b2 = mappedByteBuffer.get();
                    int i5 = b2 & 255;
                    if ((b2 & DerValue.TAG_PRIVATE) != 128) {
                        return m7297(i5, mappedByteBuffer.position());
                    }
                    i2 = ((b & 31) << 6) | (b2 & 63);
                    if (i2 != 0 && i2 < 128) {
                        return m7297(i5, mappedByteBuffer.position());
                    }
                    break;
                case 14:
                    byte b3 = mappedByteBuffer.get();
                    int i6 = b3 & 255;
                    if ((b3 & DerValue.TAG_PRIVATE) != 128) {
                        return m7297(i6, mappedByteBuffer.position());
                    }
                    byte b4 = mappedByteBuffer.get();
                    int i7 = b4 & 255;
                    if ((b4 & DerValue.TAG_PRIVATE) != 128) {
                        return m7297(i7, mappedByteBuffer.position());
                    }
                    i2 = ((b & RegisterType.DOUBLE_HI) << 12) | ((b3 & 63) << 6) | (b4 & 63);
                    if (i2 < 2048) {
                        return m7297(i7, mappedByteBuffer.position());
                    }
                    break;
            }
            c = (char) i2;
            cArr[i3] = c;
            i3++;
            i--;
        }
        return new String(cArr, 0, i3).getBytes("UTF-16LE");
    }

    /* JADX INFO: renamed from: יᐧ, reason: contains not printable characters */
    public static boolean m7310(boolean z, boolean z2) {
        if (z) {
            return C3069.f9284 < 23 || z2;
        }
        return false;
    }

    /* JADX INFO: renamed from: יᴵ, reason: contains not printable characters */
    public static boolean m7311(MappedByteBuffer mappedByteBuffer, C2715 c2715, int i) {
        m7075();
        int iPosition = mappedByteBuffer.position();
        if (!c2715.f7476) {
            return true;
        }
        mappedByteBuffer.position(72);
        m7327(mappedByteBuffer.get(), mappedByteBuffer.get(), mappedByteBuffer.get(), mappedByteBuffer.get());
        mappedByteBuffer.position(m7327(mappedByteBuffer.get(), mappedByteBuffer.get(), mappedByteBuffer.get(), mappedByteBuffer.get()) + (i * 12));
        if (c2715.f7477[0] == mappedByteBuffer.get() && c2715.f7477[1] == mappedByteBuffer.get() && c2715.f7477[2] == mappedByteBuffer.get() && c2715.f7477[3] == mappedByteBuffer.get()) {
            mappedByteBuffer.position(iPosition);
            return true;
        }
        mappedByteBuffer.position(iPosition);
        return false;
    }

    /* JADX INFO: renamed from: יᵎ, reason: contains not printable characters */
    public static void m7312() {
        m7075();
        if (C3069.f9268 && !C3069.f9282) {
            if (C3069.f9309.booleanValue()) {
                ArrayList<String> arrayListM7154 = m7154();
                C3069.f9280 = (String[]) arrayListM7154.toArray(new String[arrayListM7154.size()]);
                C3069.f9282 = true;
            } else {
                String strM7366 = new C2604().m7366(C3069.f9269 + C1779.class.getName() + " ");
                C3069.m8102(strM7366);
                String[] strArrSplit = strM7366.split("\n");
                int length = strArrSplit.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    String str = strArrSplit[i];
                    if (str.contains("{") && str.contains("}")) {
                        C3069.m8102(str.substring(str.indexOf("{"), str.lastIndexOf("}") + 1));
                        ArrayList<String> arrayListM6981 = m6981(str.substring(str.indexOf("{"), str.lastIndexOf("}") + 1));
                        C3069.f9280 = (String[]) arrayListM6981.toArray(new String[arrayListM6981.size()]);
                        break;
                    }
                    i++;
                }
                C3069.f9282 = true;
            }
        }
        if (C3069.f9280 == null) {
            C3069.f9280 = new String[0];
        }
    }

    /* JADX INFO: renamed from: יᵔ, reason: contains not printable characters */
    public static void m7313(String str, String str2) {
        C3069.f9283 = "";
        new C2604("").m7366(str + " " + str2);
        if (!C3069.f9283.equals("")) {
            new C2604("").m7366("busybox " + str + " " + str2);
        }
        if (C3069.f9283.equals("")) {
            return;
        }
        new C2604("").m7366(C3069.f9235 + "/busybox " + str + " " + str2);
    }

    /* JADX INFO: renamed from: יᵢ, reason: contains not printable characters */
    public static void m7314(String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        String str7;
        if (str4.trim().startsWith("~chelpus_disabled~")) {
            return;
        }
        String strTrim = str3.trim();
        String strTrim2 = str4.trim();
        if (strTrim.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
            str5 = strTrim;
        } else {
            str5 = strTrim.trim() + InternalZipConstants.ZIP_FILE_SEPARATOR;
        }
        if (strTrim2.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
            str6 = strTrim2;
        } else {
            str6 = strTrim2.trim() + InternalZipConstants.ZIP_FILE_SEPARATOR;
        }
        new File(strTrim2).mkdirs();
        new File(strTrim).mkdirs();
        if (!new File(strTrim2).exists()) {
            m7313("mkdir", "-p '" + strTrim2 + "'");
        }
        if (!new File(strTrim).exists()) {
            m7313("mkdir", "-p '" + strTrim + "'");
        }
        try {
            new File(str5 + "test.txt").createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
        m7242("echo '' >'" + str5 + "test.txt'");
        if (m7015(str6 + "test.txt")) {
            StringBuilder sb = new StringBuilder();
            sb.append("LuckyPatcher(Binder): ");
            str7 = strTrim2;
            sb.append(str7);
            sb.append(" exists!");
            C3069.m8102(sb.toString());
        } else {
            m7242("umount '" + strTrim2 + "'");
            C3069.m8102("data: " + str5 + "test.txt");
            C3069.m8102("target: " + str6 + "test.txt");
            try {
                new File(str5 + "test.txt").createNewFile();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            m7242("echo '' >'" + str5 + "test.txt'");
            if (m7015(str6 + "test.txt")) {
                str7 = strTrim2;
            } else {
                new C2604("").m7366("busybox " + str + " " + str2);
                try {
                    new File(str5 + "test.txt").createNewFile();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                m7242("echo '' >'" + str5 + "test.txt'");
                if (!m7015(str6 + "test.txt")) {
                    new C2604("").m7366(C3069.f9235 + "/busybox " + str + " " + str2);
                    new C2604("").m7366("busybox " + str + " " + str2);
                    try {
                        new File(str5 + "test.txt").createNewFile();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                    m7242("echo '' >'" + str5 + "test.txt'");
                    if (!m7015(str6 + "test.txt")) {
                        C3069.m8102("LuckyPatcher(Binder error): bind not created!");
                    }
                }
                str7 = strTrim2;
            }
        }
        if (m7015(str5 + "test.txt")) {
            if (m7015(str6 + "test.txt")) {
                C3069.m8102("LuckyPatcher(Binder): " + str7 + " binded!");
            } else {
                C3069.m8102("LuckyPatcher(Binder error): " + str7 + " not binded!");
            }
            new File(str5 + "test.txt").delete();
            if (m7015(str5 + "test.txt")) {
                m7242("rm '" + str5 + "test.txt'");
            }
        }
    }

    /* JADX INFO: renamed from: יﹳ, reason: contains not printable characters */
    private static void m7315(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) ((i2 >>> 8) & 255);
        bArr[i + 2] = (byte) ((i2 >>> 16) & 255);
        bArr[i + 3] = (byte) ((i2 >>> 24) & 255);
    }

    /* JADX INFO: renamed from: יﹶ, reason: contains not printable characters */
    public static void m7316(MappedByteBuffer mappedByteBuffer, String str) throws IOException {
        int length = str.length();
        if (f7075.length <= str.length() * 3) {
            f7075 = new byte[str.length() * 3];
        }
        byte[] bArr = f7075;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != 0 && cCharAt < 128) {
                bArr[i] = (byte) cCharAt;
                i++;
            } else if (cCharAt < 2048) {
                int i3 = i + 1;
                bArr[i] = (byte) (((cCharAt >> 6) & 31) | 192);
                i += 2;
                bArr[i3] = (byte) ((cCharAt & '?') | Opcode.VOLATILE_FIELD_ACCESSOR);
            } else {
                bArr[i] = (byte) (((cCharAt >> '\f') & 15) | 224);
                int i4 = i + 2;
                bArr[i + 1] = (byte) (((cCharAt >> 6) & 63) | Opcode.VOLATILE_FIELD_ACCESSOR);
                i += 3;
                bArr[i4] = (byte) ((cCharAt & '?') | Opcode.VOLATILE_FIELD_ACCESSOR);
            }
        }
        mappedByteBuffer.put(bArr, 0, i);
    }

    /* JADX INFO: renamed from: יﾞ, reason: contains not printable characters */
    public static void m7317(byte[] bArr, File file) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    byte[] bArr2 = new byte[10240];
                    while (true) {
                        int i = byteArrayInputStream2.read(bArr2);
                        if (i <= 0) {
                            bufferedOutputStream.flush();
                            byteArrayInputStream2.close();
                            bufferedOutputStream.close();
                            return;
                        }
                        bufferedOutputStream.write(bArr2, 0, i);
                    }
                } catch (Throwable th) {
                    th = th;
                    byteArrayInputStream = byteArrayInputStream2;
                    if (byteArrayInputStream != null) {
                        byteArrayInputStream.close();
                    }
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static String m7318(boolean z) {
        return z ? m7144(R.string.on) : m7144(R.string.off);
    }

    /* JADX INFO: renamed from: ـʻ, reason: contains not printable characters */
    public static void m7319(MappedByteBuffer mappedByteBuffer, int i) throws IOException {
        while (i > 127) {
            mappedByteBuffer.put((byte) ((i & 127) | Opcode.VOLATILE_FIELD_ACCESSOR));
            i >>>= 7;
        }
        mappedByteBuffer.put((byte) i);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c9 A[LOOP:3: B:21:0x00c3->B:23:0x00c9, LOOP_END] */
    /* JADX INFO: renamed from: ـʼ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m7320(java.lang.String r10, java.lang.String r11, java.util.ArrayList<java.io.File> r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7320(java.lang.String, java.lang.String, java.util.ArrayList, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0309 A[LOOP:4: B:91:0x0303->B:93:0x0309, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0339  */
    /* JADX INFO: renamed from: ـʽ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m7321(java.lang.String r16, java.lang.String r17, java.util.ArrayList<java.io.File> r18, java.io.File r19, java.lang.String r20) {
        /*
            Method dump skipped, instruction units count: 887
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7321(java.lang.String, java.lang.String, java.util.ArrayList, java.io.File, java.lang.String):java.lang.String");
    }

    /* JADX INFO: renamed from: ـʾ, reason: contains not printable characters */
    public static void m7322(List<File> list, File file) {
        FileOutputStream fileOutputStream;
        byte[] bArr = new byte[4096];
        ZipOutputStream zipOutputStream = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    ZipOutputStream zipOutputStream2 = new ZipOutputStream(fileOutputStream);
                    try {
                        for (File file2 : list) {
                            System.out.println("Added " + file2);
                            ZipEntry zipEntry = new ZipEntry(file2.getName());
                            zipEntry.setTime(file2.lastModified());
                            zipEntry.setMethod(8);
                            zipOutputStream2.putNextEntry(zipEntry);
                            FileInputStream fileInputStream = new FileInputStream(file2);
                            while (true) {
                                int i = fileInputStream.read(bArr);
                                if (i != -1) {
                                    zipOutputStream2.write(bArr, 0, i);
                                }
                            }
                            fileInputStream.close();
                        }
                        System.out.println("Done");
                        zipOutputStream2.closeEntry();
                        zipOutputStream2.close();
                    } catch (Throwable th) {
                        th = th;
                        zipOutputStream = zipOutputStream2;
                        try {
                            th.printStackTrace();
                            if (zipOutputStream != null) {
                                zipOutputStream.closeEntry();
                            }
                            if (zipOutputStream != null) {
                                zipOutputStream.close();
                            }
                            if (fileOutputStream == null) {
                                return;
                            }
                        } catch (Throwable th2) {
                            if (zipOutputStream != null) {
                                try {
                                    zipOutputStream.closeEntry();
                                } catch (Throwable unused) {
                                    throw th2;
                                }
                            }
                            if (zipOutputStream != null) {
                                zipOutputStream.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
            fileOutputStream.close();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: ـʿ, reason: contains not printable characters */
    public static void m7323(List<File> list, ZipOutputStream zipOutputStream) {
        byte[] bArr = new byte[4096];
        try {
            for (File file : list) {
                System.out.println("Added " + file);
                ZipEntry zipEntry = new ZipEntry(file.getName());
                zipEntry.setTime(file.lastModified());
                zipEntry.setMethod(8);
                zipOutputStream.putNextEntry(zipEntry);
                FileInputStream fileInputStream = new FileInputStream(file);
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i > 0) {
                        zipOutputStream.write(bArr, 0, i);
                    }
                }
                fileInputStream.close();
            }
            System.out.println("Done");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ـˆ, reason: contains not printable characters */
    public static boolean m7324(File file) {
        m7075();
        C3069.m8102("zipalign " + file.getName());
        File file2 = new File(file.getAbsolutePath() + ".tmp");
        file.renameTo(file2);
        try {
            C2551.m6821(file2, file);
            if (!file.exists() || file.length() <= 0) {
                file2.renameTo(file);
                return false;
            }
            file2.delete();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            file2.renameTo(file);
            return false;
        }
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public static String m7325(String str) {
        if (C3069.f9284 < 19) {
            return "DALVIK";
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(m7069(str));
            byte[] bArr = new byte[7];
            fileInputStream.read(bArr);
            fileInputStream.close();
            byte[] bArr2 = {100, 101, 120};
            byte[] bArr3 = {100, 101, 121};
            for (int i = 0; i < 3; i++) {
                byte b = bArr[i];
                if (b != bArr2[i] && b != bArr3[i]) {
                    C3069.m8102("The magic value is not the expected value " + new String(bArr));
                    return "ART";
                }
            }
            return "DALVIK";
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return "UNKNOWN";
        } catch (IOException e2) {
            e2.printStackTrace();
            return "UNKNOWN";
        } catch (Exception e3) {
            e3.printStackTrace();
            try {
                C3069.m8102("Althernative runtime check with java.vm.version");
                String property = System.getProperty("java.vm.version");
                StringBuilder sb = new StringBuilder();
                sb.append("");
                sb.append(property.charAt(0));
                return Integer.parseInt(sb.toString()) > 1 ? "ART" : "DALVIK";
            } catch (Exception e4) {
                e4.printStackTrace();
                return C3069.f9284 >= 21 ? "ART" : "DALVIK";
            }
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static void m7326(Bundle bundle) {
        try {
            C3069.m8102("Bundle{");
            if (bundle != null) {
                for (String str : bundle.keySet()) {
                    C3069.m8102(str + " = \"" + bundle.get(str) + "\"");
                }
            }
            C3069.m8102("}Bundle;");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public static int m7327(byte b, byte b2, byte b3, byte b4) {
        return (b & 255) | ((b2 & 255) << 8) | ((b3 & 255) << 16) | (b4 << DerValue.tag_GeneralizedTime);
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static String m7328(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = f7077;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & RegisterType.DOUBLE_HI];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public static boolean m7329() {
        String strReplaceAll;
        String strReplaceAll2;
        String strReplaceAll3 = "chelpa";
        int i = 8256;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA");
            messageDigest.update(C3069.m8092().getPackageInfo("android", 8256).signatures[0].toByteArray());
            strReplaceAll = C2735.m7449(messageDigest.digest()).trim().replaceAll("\n", "");
        } catch (Exception unused) {
            strReplaceAll = "chelpa";
        }
        try {
            MessageDigest messageDigest2 = MessageDigest.getInstance("SHA");
            messageDigest2.update(C3069.m8092().getPackageInfo(C3069.m8089().getPackageName(), 8256).signatures[0].toByteArray());
            strReplaceAll3 = C2735.m7449(messageDigest2.digest()).trim().replaceAll("\n", "");
        } catch (Exception unused2) {
        }
        String str = strReplaceAll3;
        String[] strArrM8091 = C3069.m8091();
        if (strArrM8091 == null || strArrM8091.length <= 0) {
            return false;
        }
        int length = strArrM8091.length;
        int i2 = 0;
        while (i2 < length) {
            String str2 = strArrM8091[i2];
            if (!str2.equals("android") && !str2.equals(PkgName.getPkgName())) {
                try {
                    android.content.pm.Signature[] signatureArr = C3069.m8092().getPackageInfo(str2, i).signatures;
                    if (signatureArr != null && signatureArr.length == 1) {
                        for (android.content.pm.Signature signature : signatureArr) {
                            try {
                                MessageDigest messageDigest3 = MessageDigest.getInstance("SHA");
                                messageDigest3.update(signature.toByteArray());
                                strReplaceAll2 = C2735.m7449(messageDigest3.digest()).trim().replaceAll("\n", "");
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                            if (!strReplaceAll2.equals(strReplaceAll) && !strReplaceAll2.equals(str)) {
                                return C3069.m8092().checkSignatures(str2, C3069.m8089().getPackageName()) == 0;
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                    C3069.m8102("dont get Android signature");
                }
            }
            i2++;
            i = 8256;
        }
        return false;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private static final void m7330(File file) {
        m7075();
        FileChannel channel = null;
        try {
            try {
                try {
                    try {
                        channel = new RandomAccessFile(file, InternalZipConstants.WRITE_MODE).getChannel();
                        MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, (int) channel.size());
                        map.position(0);
                        if (map.get() == 100 && map.get() == 101 && map.get() == 120 && map.get() == 10) {
                            Adler32 adler32 = new Adler32();
                            map.position(12);
                            MappedByteBuffer map2 = channel.map(FileChannel.MapMode.READ_ONLY, 12L, ((int) channel.size()) - 12);
                            int iPosition = map2.position();
                            int iLimit = map2.limit();
                            int i = iLimit - iPosition;
                            if (i <= 0) {
                                try {
                                    channel.close();
                                    return;
                                } catch (IOException e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                            if (map2.hasArray()) {
                                adler32.update(map2.array(), iPosition + map2.arrayOffset(), i);
                            } else {
                                byte[] bArr = new byte[i];
                                map2.get(bArr);
                                adler32.update(bArr, 0, i);
                            }
                            map2.position(iLimit);
                            int value = (int) adler32.getValue();
                            map.position(8);
                            map.put((byte) value);
                            map.force();
                            map.position(9);
                            map.put((byte) (value >> 8));
                            map.force();
                            map.position(10);
                            map.put((byte) (value >> 16));
                            map.force();
                            map.position(11);
                            map.put((byte) (value >> 24));
                            map.force();
                        }
                        channel.close();
                        channel.close();
                    } catch (FileNotFoundException e2) {
                        e2.printStackTrace();
                        if (channel != null) {
                            channel.close();
                        }
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                    if (channel != null) {
                        channel.close();
                    }
                }
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    channel.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public static boolean m7331() {
        f7078 = new ServiceConnectionC2678();
        try {
            Intent intent = new Intent("com.ui.ITestServiceInterface.BIND");
            intent.setPackage("com.android.vending");
            if (!C3069.m8089().bindService(intent, f7078, 1)) {
                return false;
            }
            if (f7078 != null) {
                C3069.m8089().unbindService(f7078);
            }
            return true;
        } catch (SecurityException e) {
            e.printStackTrace();
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private static void m7332(int i, int i2, File file) {
        m7075();
        try {
            FileChannel channel = new RandomAccessFile(file, InternalZipConstants.WRITE_MODE).getChannel();
            MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, (int) channel.size());
            Adler32 adler32 = new Adler32();
            MappedByteBuffer map2 = channel.map(FileChannel.MapMode.READ_ONLY, 12 + ((long) i), i2);
            int iPosition = map2.position();
            int iLimit = map2.limit();
            int i3 = iLimit - iPosition;
            if (i3 <= 0) {
                return;
            }
            if (map2.hasArray()) {
                adler32.update(map2.array(), iPosition + map2.arrayOffset(), i3);
            } else {
                byte[] bArr = new byte[i3];
                map2.get(bArr);
                adler32.update(bArr, 0, i3);
            }
            map2.position(iLimit);
            int value = (int) adler32.getValue();
            map.position(i + 8);
            map.put((byte) value);
            map.force();
            map.position(i + 9);
            map.put((byte) (value >> 8));
            map.force();
            map.position(i + 10);
            map.put((byte) (value >> 16));
            map.force();
            map.position(i + 11);
            map.put((byte) (value >> 24));
            map.force();
            channel.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    public static String m7333(ArrayList<File> arrayList) {
        String str = "{";
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (i <= arrayList.size() - 2) {
                    str = str + arrayList.get(i).getAbsolutePath() + "--lp--";
                }
                if (i == arrayList.size() - 1) {
                    str = str + arrayList.get(i).getAbsolutePath();
                }
            }
        }
        return str + "}";
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private static final void m7334(File file) {
        m7075();
        try {
            FileChannel channel = new RandomAccessFile(file, InternalZipConstants.WRITE_MODE).getChannel();
            MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, (int) channel.size());
            map.position(0);
            if (map.get() == 100 && map.get() == 101 && map.get() == 120 && map.get() == 10) {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                    byte[] bArr = new byte[20];
                    map.position(32);
                    messageDigest.update(channel.map(FileChannel.MapMode.READ_ONLY, 32L, ((int) channel.size()) - 32));
                    try {
                        int iDigest = messageDigest.digest(bArr, 0, 20);
                        if (iDigest != 20) {
                            throw new RuntimeException("unexpected digest write:" + iDigest + "bytes");
                        }
                        map.position(12);
                        map.put(bArr);
                        map.force();
                    } catch (DigestException e) {
                        throw new RuntimeException(e);
                    }
                } catch (NoSuchAlgorithmException e2) {
                    throw new RuntimeException(e2);
                }
            }
            channel.close();
        } catch (FileNotFoundException e3) {
            e3.printStackTrace();
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public static String m7335(String str, String str2) {
        String str3 = "";
        if (str != null) {
            String[] strArrSplit = str.split("\\.");
            for (int i = 0; i < strArrSplit.length; i++) {
                str3 = i < strArrSplit.length - 1 ? str3 + strArrSplit[i] + "." : str3 + str2;
            }
        }
        return str3;
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    public static String m7336(ArrayList<String> arrayList) {
        String str = "{";
        for (int i = 0; i < arrayList.size(); i++) {
            if (i <= arrayList.size() - 2) {
                str = str + arrayList.get(i) + "--lp--";
            }
            if (i == arrayList.size() - 1) {
                str = str + arrayList.get(i);
            }
        }
        return str + "}";
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public static int m7337(String str, String str2, String str3) {
        String str4 = str2;
        m7075();
        String str5 = "L" + str4.replaceAll("\\.", InternalZipConstants.ZIP_FILE_SEPARATOR);
        String str6 = "L" + str3.replaceAll("\\.", InternalZipConstants.ZIP_FILE_SEPARATOR);
        C3069.m8102(str5 + " " + str6);
        StringBuilder sb = new StringBuilder();
        sb.append("scan: ");
        sb.append(str);
        C3069.m8102(sb.toString());
        new ArrayList();
        int i = 0;
        if (str != null) {
            try {
                if (new File(str).exists() && new File(str).length() != 0) {
                    try {
                        if (new File(str).exists()) {
                            try {
                                FileChannel channel = new RandomAccessFile(str, InternalZipConstants.WRITE_MODE).getChannel();
                                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, (int) channel.size());
                                map.position(0);
                                if (map.get() == 100 && map.get() == 101 && map.get() == 120 && map.get() == 10) {
                                    map.position(56);
                                    int iM7327 = m7327(map.get(), map.get(), map.get(), map.get());
                                    byte[] bArr = new byte[iM7327 / 4];
                                    map.position(m7327(map.get(), map.get(), map.get(), map.get()));
                                    int[] iArr = new int[iM7327];
                                    for (int i2 = 0; i2 < iM7327; i2++) {
                                        iArr[i2] = m7327(map.get(), map.get(), map.get(), map.get());
                                    }
                                    int i3 = 0;
                                    while (i < iM7327) {
                                        try {
                                            int i4 = iArr[i];
                                            map.position(i4);
                                            int iM7216 = m7216(map);
                                            int iPosition = map.position();
                                            byte[] bArrM7309 = m7309(map, iM7216);
                                            int length = bArrM7309.length;
                                            int i5 = iM7327;
                                            if (iM7216 >= str3.length() && new String(bArrM7309, "UTF-16LE").contains(str4)) {
                                                String strReplaceAll = new String(bArrM7309, "UTF-16LE").replaceAll(str4, str3);
                                                if (strReplaceAll.getBytes("UTF-16LE").length <= length) {
                                                    map.position(i4);
                                                    m7319(map, strReplaceAll.length());
                                                    map.position(iPosition);
                                                    m7316(map, strReplaceAll);
                                                    map.force();
                                                    i3++;
                                                }
                                            }
                                            if (iM7216 >= str5.length() && new String(bArrM7309, "UTF-16LE").contains(str5)) {
                                                String strReplaceAll2 = new String(bArrM7309, "UTF-16LE").replaceAll(str5, str6);
                                                if (strReplaceAll2.getBytes("UTF-16LE").length <= length) {
                                                    map.position(i4);
                                                    m7319(map, strReplaceAll2.length());
                                                    map.position(iPosition);
                                                    m7316(map, strReplaceAll2);
                                                    map.force();
                                                    i3++;
                                                }
                                            }
                                            i++;
                                            iM7327 = i5;
                                            str4 = str2;
                                        } catch (Exception e) {
                                            e = e;
                                            i = i3;
                                            e.printStackTrace();
                                            return i;
                                        }
                                    }
                                    i = i3;
                                }
                                channel.close();
                            } catch (Exception e2) {
                                e = e2;
                            }
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            } catch (Exception e4) {
                C3069.m8102(e4);
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public static String m7338(String[] strArr) {
        String str = "{";
        if (strArr != null) {
            for (int i = 0; i < strArr.length; i++) {
                if (i <= strArr.length - 2) {
                    str = str + strArr[i] + "--lp--";
                }
                if (i == strArr.length - 1) {
                    str = str + strArr[i];
                }
            }
        }
        return str + "}";
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public static boolean m7339(C3027 c3027) {
        String str;
        String str2;
        if (c3027.f9113.trim().startsWith("~chelpus_disabled~")) {
            return false;
        }
        String strTrim = c3027.f9112.trim();
        String strTrim2 = c3027.f9113.trim();
        if (strTrim.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
            str = strTrim;
        } else {
            str = strTrim.trim() + InternalZipConstants.ZIP_FILE_SEPARATOR;
        }
        if (strTrim2.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
            str2 = strTrim2;
        } else {
            str2 = strTrim2.trim() + InternalZipConstants.ZIP_FILE_SEPARATOR;
        }
        new File(strTrim2).mkdirs();
        new File(strTrim).mkdirs();
        if (!new File(strTrim2).exists()) {
            m7313("mkdir", "-p '" + strTrim2 + "'");
        }
        if (!new File(strTrim).exists()) {
            m7313("mkdir", "-p '" + strTrim + "'");
        }
        try {
            new File(str + "test.txt").createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
        m7242("echo '' >'" + str + "test.txt'");
        if (!m7015(str2 + "test.txt")) {
            new File(str + "test.txt").delete();
            if (m7015(str + "test.txt")) {
                m7242("rm '" + str + "test.txt'");
            }
            return false;
        }
        new File(str + "test.txt").delete();
        if (!m7015(str + "test.txt")) {
            return true;
        }
        m7242("rm '" + str + "test.txt'");
        return true;
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    public static int m7340(byte b) {
        return b & 255;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public static boolean m7341() {
        try {
            PublicKey publicKeyM7110 = m7110(f7081);
            Signature signature = Signature.getInstance("SHA1withRSA");
            byte[] bArrM7444 = C2735.m7444("PC3OyNNTMGFCvqDfgdZJvTyqRxTC+6IpWfqJX3U9rBFmMP/4vugUgjookno91ZQwPq2y8qOCPfmGy3jvdKv6Y6cLuzlDeRAYywrftuwPTx53WM6a2qSPopYySMeOILTbKPZR7SzzZG3W+uhVkXvdQXt1BWknDjexEI+9tAkpmxHIzMxtsI4OZ+xjhQTdkZPNNxkrWipsL3T4VFJekMJNK3KXlZfQ3kpdKE6rc68s9/yq2sRhYAJeCP3MCtuHr5mE9vs1CZ8b6gnsNtgO0/aAqcyM9IyWbVG0BjP1gucqJIrNEjGPrjA7mNoz9p7qPEzKJNbIWzhXGNRNBsl0gPmPeA==");
            byte[] bArrM74442 = C2735.m7444("PC3OyNNTNGFCvqDfgdZJvTyqRxTC+6IpWfqJX3U9rBFmMP/4vugUgjookno91ZQwPq2y8qOCPfmGy3jvdKv6Y6cLuzlDeRAYywrftuwPTx53WM6a2qSPopYySMeOILTbKPZR7SzzZG3W+uhVkXvdQXt1BWknDjexEI+9tAkpmxHIzMxtsI4OZ+xjhQTdkZPNNxkrWipsL3T4VFJekMJNK3KXlZfQ3kpdKE6rc68s9/yq2sRhYAJeCP3MCtuHr5mE9vs1CZ8b6gnsNtgO0/aAqcyM9IyWbVG0BjP1gucqJIrNEjGPrjA7mNoz9p7qPEzKJNbIWzhXGNRNBsl0gPmPeA==");
            signature.initVerify(publicKeyM7110);
            signature.update("1234567890".getBytes());
            if (signature.verify(bArrM7444)) {
                C3069.m8102("good algorithm rsa");
            } else {
                m7280(C3069.f9244, m7144(R.string.error), m7147(R.string.error_android_patches_lsposed_patch1, m7144(R.string.contextcorepatch1)));
            }
            return signature.verify(bArrM74442);
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException | C2736 unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    public static byte[] m7342(int i) {
        return new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255)};
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public static boolean m7343() {
        try {
            PublicKey publicKeyM7110 = m7110(f7081);
            Signature signature = Signature.getInstance("SHA1withRSA");
            byte[] bArrM7444 = C2735.m7444("PC3OyNNTMGFCvqDfgdZJvTyqRxTC+6IpWfqJX3U9rBFmMP/4vugUgjookno91ZQwPq2y8qOCPfmGy3jvdKv6Y6cLuzlDeRAYywrftuwPTx53WM6a2qSPopYySMeOILTbKPZR7SzzZG3W+uhVkXvdQXt1BWknDjexEI+9tAkpmxHIzMxtsI4OZ+xjhQTdkZPNNxkrWipsL3T4VFJekMJNK3KXlZfQ3kpdKE6rc68s9/yq2sRhYAJeCP3MCtuHr5mE9vs1CZ8b6gnsNtgO0/aAqcyM9IyWbVG0BjP1gucqJIrNEjGPrjA7mNoz9p7qPEzKJNbIWzhXGNRNBsl0gPmPeA==");
            byte[] bArrM74442 = C2735.m7444("PC3OyNNTNGFCvqDfgdZJvTyqRxTC+6IpWfqJX3U9rBFmMP/4vugUgjookno91ZQwPq2y8qOCPfmGy3jvdKv6Y6cLuzlDeRAYywrftuwPTx53WM6a2qSPopYySMeOILTbKPZR7SzzZG3W+uhVkXvdQXt1BWknDjexEI+9tAkpmxHIzMxtsI4OZ+xjhQTdkZPNNxkrWipsL3T4VFJekMJNK3KXlZfQ3kpdKE6rc68s9/yq2sRhYAJeCP3MCtuHr5mE9vs1CZ8b6gnsNtgO0/aAqcyM9IyWbVG0BjP1gucqJIrNEjGPrjA7mNoz9p7qPEzKJNbIWzhXGNRNBsl0gPmPeA==");
            signature.initVerify(publicKeyM7110);
            signature.update("1234567890".getBytes());
            if (signature.verify(bArrM7444)) {
                C3069.m8102("good algorithm rsa");
            } else {
                m7280(C3069.f9244, m7144(R.string.error), m7147(R.string.error_android_patches_lsposed_patch1, m7144(R.string.contextcorepatch1)));
            }
            return signature.verify(bArrM74442, 0, 12);
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException | C2736 unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public static boolean m7344() {
        return MessageDigest.isEqual("12".getBytes(), "45".getBytes());
    }

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    public void m7345(File file) throws IOException {
        m7075();
        if (!file.exists()) {
            m7305(file);
            return;
        }
        if (file.isDirectory()) {
            if (m7191(file)) {
                m7305(file);
            } else {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        m7345(file2);
                    }
                }
            }
        }
        if (m7191(file)) {
            m7305(file);
        } else {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: ʼᵔ, reason: contains not printable characters */
    public String m7346(File file, String str) throws IOException {
        m7075();
        if (!file.exists()) {
            return "";
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                String strM7346 = m7346(file2, str);
                if (!strM7346.equals("")) {
                    return strM7346;
                }
            }
        }
        return file.getName().equals(str) ? file.getAbsolutePath() : "";
    }

    /* JADX INFO: renamed from: ʼᵢ, reason: contains not printable characters */
    public String m7347(File file, String str) throws IOException {
        m7075();
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                String strM7347 = m7347(file2, str);
                if (!strM7347.equals("")) {
                    return strM7347;
                }
            }
        }
        return file.getName().contains(str) ? file.getAbsolutePath() : "";
    }

    /* JADX INFO: renamed from: ʼⁱ, reason: contains not printable characters */
    public String m7348(File file, String str, ArrayList<File> arrayList) throws IOException {
        m7075();
        if (!file.exists()) {
            return "";
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                String strM7348 = m7348(file2, str, arrayList);
                if (!strM7348.equals("")) {
                    m7094(new File(strM7348), arrayList);
                }
            }
        }
        if (!file.getName().endsWith(str)) {
            return "";
        }
        m7094(file, arrayList);
        return file.getAbsolutePath();
    }

    /* JADX INFO: renamed from: ʼﹳ, reason: contains not printable characters */
    public boolean m7349(File file, String str) {
        try {
            m7075();
            if (!file.exists()) {
                return false;
            }
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    boolean zM7349 = m7349(file2, str);
                    if (zM7349) {
                        return zM7349;
                    }
                }
            }
            if (file.getName().endsWith(str)) {
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: ʼﹶ, reason: contains not printable characters */
    public void m7350(ArrayList<File> arrayList, File file, String str) throws IOException {
        String str2;
        String str3;
        m7075();
        String[] strArrSplit = str.split("\\*");
        ArrayList arrayList2 = new ArrayList();
        if (strArrSplit == null || strArrSplit.length <= 0) {
            str2 = "";
            str3 = str2;
        } else {
            str2 = "";
            str3 = str2;
            for (int i = 0; i < strArrSplit.length; i++) {
                if (i == 0) {
                    str2 = strArrSplit[i];
                } else if (i == strArrSplit.length - 1) {
                    str3 = strArrSplit[i];
                } else {
                    arrayList2.add(strArrSplit[i]);
                }
            }
        }
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                m7350(arrayList, file2, str);
            }
            return;
        }
        if (str.equals("")) {
            arrayList.add(file);
            return;
        }
        if (file.getName().startsWith(str2) && file.getName().endsWith(str3)) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (!file.getName().contains((String) it.next())) {
                    return;
                }
            }
            arrayList.add(file);
        }
    }

    /* JADX INFO: renamed from: ʽʿ, reason: contains not printable characters */
    public void m7351(File file, String str) throws IOException {
        m7075();
        m7243("chown", str, file.getAbsolutePath());
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                m7243("chown", str, file.getAbsolutePath());
                m7351(file2, str);
            }
        }
    }

    /* JADX INFO: renamed from: ʽˆ, reason: contains not printable characters */
    public void m7352(File file, String str) throws IOException {
        m7075();
        m7243("chmod", str, file.getAbsolutePath());
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                m7243("chmod", str, file.getAbsolutePath());
                m7352(file2, str);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ, reason: contains not printable characters */
    public String m7353(String str) {
        String strSubstring = str.substring(str.indexOf(32) + 1, str.indexOf(40));
        String strSubstring2 = strSubstring.substring(0, strSubstring.lastIndexOf(46));
        C3069.m8102("class:" + strSubstring2);
        return strSubstring2;
    }

    /* JADX INFO: renamed from: ʿˏ, reason: contains not printable characters */
    public String m7354(boolean z, C2611 c2611) throws Exception {
        String str;
        C3857 c3857;
        String str2 = "";
        Timer timer = new Timer();
        C2610 c2610 = new C2610(c2611);
        if (!c2611.f7096[0].contains(" " + C1695.class.getName() + " ") && !c2611.f7096[0].contains("oatdump ") && !c2611.f7096[0].contains("pm install")) {
            timer.schedule(c2610, 600000L);
            C3069.m8102("Input a string within 3 minuten: ");
        }
        try {
            c2611.f7099 = C3069.f9291;
            str = "";
            while (true) {
                try {
                    String strM7215 = m7215(c2611.f7099);
                    if (strM7215 == null) {
                        break;
                    }
                    c2611.f7100 = System.currentTimeMillis();
                    if (z && (c3857 = C3069.f9262) != null && c3857.m8401()) {
                        if (strM7215.contains("Get classes.dex.")) {
                            C3069.m8114(new RunnableC2629());
                        }
                        if (strM7215.equals("String analysis.")) {
                            C3069.m8114(new RunnableC2634());
                        }
                        if (strM7215.equals("Parse data for patch.")) {
                            C3069.m8114(new RunnableC2636());
                        }
                        if (strM7215.startsWith("Progress size:")) {
                            C3069.m8114(new RunnableC2638(strM7215));
                        }
                        if (strM7215.startsWith("Size file:")) {
                            C3069.m8114(new RunnableC2640(strM7215));
                        }
                        if (strM7215.startsWith("Analise Results:")) {
                            C3069.m8114(new RunnableC2653());
                        }
                        if (strM7215.startsWith("Create ODEX:")) {
                            C3069.m8114(new RunnableC2655());
                        }
                        if (strM7215.startsWith("Optional Steps After Patch:")) {
                            C3069.m8114(new RunnableC2660());
                        }
                    }
                    if (strM7215.contains(C1709.class.getName())) {
                        C3069.m8102(str);
                        str = "";
                    }
                    if (strM7215.contains("chelpus done!")) {
                        break;
                    }
                    if (!strM7215.contains("chelpusstart!")) {
                        str = str + strM7215 + "\n";
                    }
                } catch (InterruptedIOException e) {
                    e = e;
                    str2 = str;
                    e.printStackTrace();
                    m7017();
                    str = str2;
                } catch (Throwable th) {
                    th = th;
                    str2 = str;
                    th.printStackTrace();
                    m7017();
                    str = str2;
                }
            }
        } catch (InterruptedIOException e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
        }
        timer.cancel();
        C3069.m8102("you have entered: " + str);
        return str;
    }

    /* JADX INFO: renamed from: ʿـ, reason: contains not printable characters */
    public String m7355(String str) {
        String strSubstring = str.substring(str.indexOf(32) + 1, str.indexOf(40));
        String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(46) + 1);
        C3069.m8102("method:" + strSubstring2);
        return strSubstring2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x02cd, code lost:
    
        r2.close();
        r20.destroy();
     */
    /* JADX INFO: renamed from: ˆʻ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p037.C2604.C2609 m7356(java.io.File r25, java.util.ArrayList<java.lang.String> r26) {
        /*
            Method dump skipped, instruction units count: 787
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2604.m7356(java.io.File, java.util.ArrayList):ʼˎ.ᵢ$ʻʽ");
    }

    /* JADX INFO: renamed from: ˉᵎ, reason: contains not printable characters */
    public void m7357(File file, int i) {
        MainActivity mainActivity;
        C3069.m8102("install rootless.");
        if (C3069.f9284 >= 26 && !C3069.m8092().canRequestPackageInstalls() && (mainActivity = C3069.f9244) != null) {
            mainActivity.startActivityForResult(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + PkgName.getPkgName())), C3069.f9388);
        }
        C3651.m8319(m7144(R.string.wait), m7144(R.string.installer_prepare), 3, false, false);
        Thread thread = new Thread(new RunnableC2625(file, i));
        thread.setPriority(10);
        thread.start();
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ˏˈ, reason: contains not printable characters */
    public void m7358(File file) {
        try {
            file.setReadable(true);
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    file.setReadable(true);
                    m7358(file2);
                }
            }
        } catch (Exception | NoSuchMethodError e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ˏˉ, reason: contains not printable characters */
    public void m7359(File file) {
        try {
            file.setWritable(true);
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    file.setWritable(true);
                    m7359(file2);
                }
            }
        } catch (Exception | NoSuchMethodError e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˏᵎ, reason: contains not printable characters */
    public void m7360(String str, String str2, String str3, String str4, String str5, String str6) {
        int i;
        int i2;
        File[] fileArr;
        String str7;
        String str8;
        String str9;
        char c;
        File file = new File(str);
        String str10 = "";
        if (!str4.equals("")) {
            m7243("chmod", str4, file.getAbsolutePath());
        }
        String str11 = ":";
        if (!str2.equals("")) {
            m7243("chown", str2 + ":" + str3, file.getAbsolutePath());
        }
        if (!str6.equals("")) {
            m7243("chcon", str6, file.getAbsolutePath());
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        int length = fileArrListFiles.length;
        int i3 = 0;
        while (i3 < length) {
            File file2 = fileArrListFiles[i3];
            if (file2.isDirectory()) {
                i = i3;
                i2 = length;
                fileArr = fileArrListFiles;
                str7 = str11;
                str8 = str10;
                m7360(file2.getAbsolutePath(), str2, str3, str4, str5, str6);
            } else {
                i = i3;
                i2 = length;
                fileArr = fileArrListFiles;
                str7 = str11;
                str8 = str10;
            }
            if (file2.isFile()) {
                if (!str5.equals(str8)) {
                    m7243("chmod", str5, file2.getAbsolutePath());
                }
                if (str2.equals(str8)) {
                    str9 = str7;
                    c = 2;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str2);
                    str9 = str7;
                    sb.append(str9);
                    sb.append(str3);
                    c = 2;
                    m7243("chown", sb.toString(), file2.getAbsolutePath());
                }
                if (!str6.equals(str8)) {
                    String absolutePath = file2.getAbsolutePath();
                    String[] strArr = new String[3];
                    strArr[0] = "chcon";
                    strArr[1] = str6;
                    strArr[c] = absolutePath;
                    m7243(strArr);
                }
            } else {
                str9 = str7;
            }
            i3 = i + 1;
            str11 = str9;
            str10 = str8;
            length = i2;
            fileArrListFiles = fileArr;
        }
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public String m7361(String str, InputStream inputStream) {
        m7075();
        try {
            if (C3069.f9309.booleanValue()) {
                throw new C3609("Application attempted to run a shell command from the main thread");
            }
        } catch (C3609 e) {
            e.printStackTrace();
        }
        if (!C3069.f9268 && !str.equals("checkRoot")) {
            return "lucky patcher root not found!";
        }
        C2611 c2611 = new C2611(this, null);
        c2611.f7096 = new String[]{str};
        c2611.f7097 = inputStream;
        c2611.start();
        try {
            if (str.contains("-Xbootclasspath:") || str.contains("app_process") || str.contains("dd ") || str.contains("cp ") || str.contains("cat ") || str.contains("pm ")) {
                c2611.join();
            } else {
                c2611.join();
                Integer unused = c2611.f7098;
            }
        } catch (InterruptedException e2) {
            e2.printStackTrace();
            c2611.interrupt();
            Thread.currentThread().interrupt();
            m7017();
        } finally {
        }
        C3069.f9309 = Boolean.FALSE;
        return c2611.f7095;
    }

    /* JADX INFO: renamed from: ˑᵎ, reason: contains not printable characters */
    public float m7362(File file, boolean z) throws IOException {
        m7075();
        if (z) {
            this.f7083 = 0.0f;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                m7362(file2, false);
            }
        }
        float length = this.f7083 + new File(file.toString()).length();
        this.f7083 = length;
        return length / 1048576.0f;
    }

    /* JADX INFO: renamed from: ˑﹶ, reason: contains not printable characters */
    public void m7363(File file, File file2) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || file2 == null || !file2.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file3 : fileArrListFiles) {
            if (file3.isFile()) {
                File file4 = new File(file2.getAbsolutePath() + file3.getAbsolutePath().replaceFirst(file.getAbsolutePath(), ""));
                if (!file4.exists()) {
                    try {
                        file4.createNewFile();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            if (file3.isDirectory()) {
                File file5 = new File(file2.getAbsolutePath() + file3.getAbsolutePath().replaceFirst(file.getAbsolutePath(), ""));
                file5.mkdirs();
                m7363(file3, file5);
            }
        }
    }

    /* JADX INFO: renamed from: ˑﾞ, reason: contains not printable characters */
    public void m7364(File file, File file2) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || file2 == null || !file2.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file3 : fileArrListFiles) {
            if (file3.isFile()) {
                if (!new File(file2.getAbsolutePath() + file3.getAbsolutePath().replaceFirst(file.getAbsolutePath(), "")).exists()) {
                    file3.delete();
                }
            }
            if (file3.isDirectory()) {
                File file4 = new File(file2.getAbsolutePath() + file3.getAbsolutePath().replaceFirst(file.getAbsolutePath(), ""));
                if (file4.exists()) {
                    m7364(file3, file4);
                } else {
                    try {
                        new C2604().m7345(file3);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: יⁱ, reason: contains not printable characters */
    public void m7365(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() + j;
        while (System.currentTimeMillis() < jCurrentTimeMillis) {
            synchronized (this) {
                try {
                    wait(jCurrentTimeMillis - System.currentTimeMillis());
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    public String m7366(String... strArr) {
        try {
            m7075();
        } catch (C3609 e) {
            e.printStackTrace();
        }
        try {
            if (C3069.f9309.booleanValue()) {
                throw new C3609("Application attempted to run a shell command from the main thread");
            }
        } catch (C3609 e2) {
            e2.printStackTrace();
        }
        if (!C3069.f9268 && !strArr[0].equals("checkRoot")) {
            return "lucky patcher root not found!";
        }
        C2611 c2611 = new C2611(this, null);
        c2611.f7096 = strArr;
        c2611.start();
        try {
            boolean z = false;
            for (String str : strArr) {
                if (str.contains("-Xbootclasspath:") || str.contains("app_process") || str.contains("dd ") || str.contains("cp ") || str.contains("cat ") || str.contains("pm ")) {
                    z = true;
                }
            }
            if (z) {
                c2611.join();
            } else {
                c2611.join();
                Integer unused = c2611.f7098;
            }
        } catch (InterruptedException e3) {
            e3.printStackTrace();
            c2611.interrupt();
            Thread.currentThread().interrupt();
            m7017();
        } finally {
        }
        C3069.f9309 = Boolean.FALSE;
        return c2611.f7095;
    }

    public C2604() {
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public static void m7075() {
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static void m7196(LinearLayout linearLayout, Runnable runnable, Timer timer, TimerTask timerTask, boolean z) {
    }
}
