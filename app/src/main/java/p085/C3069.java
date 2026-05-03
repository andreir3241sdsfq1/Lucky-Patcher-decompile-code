package p085;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.NotificationManager;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.StatFs;
import android.os.Vibrator;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.RelativeSizeSpan;
import android.text.util.Linkify;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ExpandableListView;
import android.widget.Filter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.core.graphics.drawable.IconCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.ActivityC0618;
import androidx.fragment.app.Fragment;
import com.android.Zygisk;
import com.android.apksig.apk.ApkFormatException;
import com.android.vending.licensing.ILicensingService;
import com.android.vending.licensing.InterfaceC0946;
import com.google.android.finsky.services.LicensingService;
import com.google.android.material.navigation.NavigationView;
import com.ui.EditTextFix;
import com.v7878.MMapEntry;
import com.v7878.MapParser;
import com.widgets.Widget1;
import com.widgets.Widget2;
import com.widgets.Widget3;
import com.widgets.Widget5;
import com.xposed.XposedUtils;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.MalformedURLException;
import java.net.ServerSocket;
import java.net.URL;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.Semaphore;
import javaroot.utils.C1619;
import javaroot.utils.C1621;
import javaroot.utils.C1631;
import javaroot.utils.C1633;
import javaroot.utils.C1635;
import javaroot.utils.C1637;
import javaroot.utils.C1641;
import javaroot.utils.C1643;
import javaroot.utils.C1647;
import javaroot.utils.C1656;
import javaroot.utils.C1658;
import javaroot.utils.C1660;
import javaroot.utils.C1670;
import javaroot.utils.C1684;
import javaroot.utils.C1686;
import javaroot.utils.C1695;
import javaroot.utils.C1726;
import javaroot.utils.C1745;
import javaroot.utils.C1762;
import javaroot.utils.C1766;
import javaroot.utils.C1768;
import javaroot.utils.C1773;
import javaroot.utils.C1775;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.analysis.RegisterType;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlSerializer;
import p030.C2517;
import p037.C2574;
import p037.C2586;
import p037.C2604;
import p038.C2692;
import p040.C2705;
import p040.C2710;
import p040.C2719;
import p040.C2721;
import p041.C2731;
import p041.C2732;
import p041.C2733;
import p075.C2906;
import p076.C2908;
import p076.C2909;
import p086.C3619;
import p086.C3651;
import p086.C3812;
import p086.C3816;
import p086.C3819;
import p086.C3841;
import p086.C3844;
import p086.C3847;
import p086.C3851;
import p086.C3854;
import p086.C3857;
import p131.C4362;
import p133.C4385;
import p133.C4391;
import ru.aaaaabai.installer.App;
import ru.aaaaabai.installer.MainActivity;
import ru.aaaaabai.installer.PkgName;
import ru.aaaaabai.installer.R;
import sun.security.util.DerValue;
import sun.security.x509.PolicyMappingsExtension;

/* JADX INFO: renamed from: ʾˈ.ᐧᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3069 extends Fragment {

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    public static String f9219 = "";

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    public static boolean f9220 = false;

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    public static boolean f9221 = false;

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    public static String f9222 = "com.android.vending.billing.InAppBillingService.BINN";

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    public static String f9223 = "com.android.vending.billing.InAppBillingService.COIN";

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    public static boolean f9224 = false;

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    public static String f9225 = null;

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    public static byte[] f9226 = null;

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    private static Context f9227 = null;

    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    public static boolean f9228 = false;

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    public static int f9229 = 255;

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    public static C3069 f9230 = null;

    /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
    public static String f9231 = "";

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    public static String f9232 = "permissive";

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    public static String f9233 = null;

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    public static C3032 f9234 = null;

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    public static String f9235 = null;

    /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
    public static String f9236 = null;

    /* JADX INFO: renamed from: ʼᴵ, reason: contains not printable characters */
    public static C3592 f9237 = null;

    /* JADX INFO: renamed from: ʼᵎ, reason: contains not printable characters */
    public static C3591 f9238 = null;

    /* JADX INFO: renamed from: ʼᵔ, reason: contains not printable characters */
    public static int f9239 = -1;

    /* JADX INFO: renamed from: ʼᵢ, reason: contains not printable characters */
    public static File f9240 = null;

    /* JADX INFO: renamed from: ʼⁱ, reason: contains not printable characters */
    public static File[] f9241 = null;

    /* JADX INFO: renamed from: ʼﹳ, reason: contains not printable characters */
    public static boolean f9242 = false;

    /* JADX INFO: renamed from: ʼﹶ, reason: contains not printable characters */
    public static ExpandableListView f9243 = null;

    /* JADX INFO: renamed from: ʼﾞ, reason: contains not printable characters */
    public static MainActivity f9244 = null;

    /* JADX INFO: renamed from: ʽʻ, reason: contains not printable characters */
    public static ArrayList<C3591> f9245 = null;

    /* JADX INFO: renamed from: ʽʼ, reason: contains not printable characters */
    public static boolean f9246 = false;

    /* JADX INFO: renamed from: ʽʿ, reason: contains not printable characters */
    public static ArrayAdapter f9248;

    /* JADX INFO: renamed from: ʽˆ, reason: contains not printable characters */
    public static ArrayAdapter f9249;

    /* JADX INFO: renamed from: ʽˈ, reason: contains not printable characters */
    public static C3025<C3590> f9250;

    /* JADX INFO: renamed from: ʽˉ, reason: contains not printable characters */
    public static C3025<C3029> f9251;

    /* JADX INFO: renamed from: ʽˊ, reason: contains not printable characters */
    public static C3028 f9252;

    /* JADX INFO: renamed from: ʽˏ, reason: contains not printable characters */
    public static Context f9255;

    /* JADX INFO: renamed from: ʽˑ, reason: contains not printable characters */
    public static String f9256;

    /* JADX INFO: renamed from: ʽـ, reason: contains not printable characters */
    public static String f9258;

    /* JADX INFO: renamed from: ʽᐧ, reason: contains not printable characters */
    public static C3851 f9260;

    /* JADX INFO: renamed from: ʽᴵ, reason: contains not printable characters */
    public static C3854 f9261;

    /* JADX INFO: renamed from: ʽᵎ, reason: contains not printable characters */
    public static C3857 f9262;

    /* JADX INFO: renamed from: ʽᵔ, reason: contains not printable characters */
    public static C3857 f9263;

    /* JADX INFO: renamed from: ʽᵢ, reason: contains not printable characters */
    public static String f9264;

    /* JADX INFO: renamed from: ʿˊ, reason: contains not printable characters */
    public static C3477 f9300;

    /* JADX INFO: renamed from: ʿˋ, reason: contains not printable characters */
    public static C3475 f9301;

    /* JADX INFO: renamed from: ʿᴵ, reason: contains not printable characters */
    public static Boolean f9309;

    /* JADX INFO: renamed from: ˆʼ, reason: contains not printable characters */
    public static ArrayList<C3591> f9318;

    /* JADX INFO: renamed from: ˆʽ, reason: contains not printable characters */
    public static ExpandableListView f9319;

    /* JADX INFO: renamed from: ˆʿ, reason: contains not printable characters */
    public static C3037 f9321;

    /* JADX INFO: renamed from: ˆᐧ, reason: contains not printable characters */
    public static Vibrator f9332;

    /* JADX INFO: renamed from: ˈˊ, reason: contains not printable characters */
    static Menu f9348;

    /* JADX INFO: renamed from: ˈᐧ, reason: contains not printable characters */
    public static C2721 f9356;

    /* JADX INFO: renamed from: ˈᴵ, reason: contains not printable characters */
    public static File f9357;

    /* JADX INFO: renamed from: ˉـ, reason: contains not printable characters */
    static ServiceConnection f9378;

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public int f9406;

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    public String f9408;

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    public String f9409;

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    public String f9410;

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    ILicensingService f9413;

    /* JADX INFO: renamed from: ʽʾ, reason: contains not printable characters */
    public static String[] f9247 = {"empty"};

    /* JADX INFO: renamed from: ʽˋ, reason: contains not printable characters */
    public static String f9253 = "beleberda";

    /* JADX INFO: renamed from: ʽˎ, reason: contains not printable characters */
    public static String f9254 = "beleberda";

    /* JADX INFO: renamed from: ʽי, reason: contains not printable characters */
    public static int f9257 = 0;

    /* JADX INFO: renamed from: ʽٴ, reason: contains not printable characters */
    public static boolean f9259 = true;

    /* JADX INFO: renamed from: ʽⁱ, reason: contains not printable characters */
    public static C3068 f9265 = null;

    /* JADX INFO: renamed from: ʽﹳ, reason: contains not printable characters */
    public static boolean f9266 = false;

    /* JADX INFO: renamed from: ʽﹶ, reason: contains not printable characters */
    public static String f9267 = "";

    /* JADX INFO: renamed from: ʽﾞ, reason: contains not printable characters */
    public static boolean f9268 = false;

    /* JADX INFO: renamed from: ʾʻ, reason: contains not printable characters */
    public static String f9269 = "";

    /* JADX INFO: renamed from: ʾʼ, reason: contains not printable characters */
    public static String f9270 = "";

    /* JADX INFO: renamed from: ʾʽ, reason: contains not printable characters */
    public static boolean f9271 = false;

    /* JADX INFO: renamed from: ʾʿ, reason: contains not printable characters */
    public static C3034 f9272 = null;

    /* JADX INFO: renamed from: ʾˆ, reason: contains not printable characters */
    public static int f9273 = 0;

    /* JADX INFO: renamed from: ʾˈ, reason: contains not printable characters */
    public static boolean f9274 = false;

    /* JADX INFO: renamed from: ʾˉ, reason: contains not printable characters */
    public static Boolean f9275 = null;

    /* JADX INFO: renamed from: ʾˊ, reason: contains not printable characters */
    public static boolean f9276 = false;

    /* JADX INFO: renamed from: ʾˋ, reason: contains not printable characters */
    public static String f9277 = null;

    /* JADX INFO: renamed from: ʾˎ, reason: contains not printable characters */
    public static boolean f9278 = false;

    /* JADX INFO: renamed from: ʾˏ, reason: contains not printable characters */
    public static boolean f9279 = false;

    /* JADX INFO: renamed from: ʾˑ, reason: contains not printable characters */
    public static String[] f9280 = null;

    /* JADX INFO: renamed from: ʾי, reason: contains not printable characters */
    public static String[] f9281 = {"busybox", "/data/adb/magisk/busybox", "toolbar", "/system/bin/failsafe/toolbox"};

    /* JADX INFO: renamed from: ʾـ, reason: contains not printable characters */
    public static boolean f9282 = false;

    /* JADX INFO: renamed from: ʾٴ, reason: contains not printable characters */
    public static String f9283 = "";

    /* JADX INFO: renamed from: ʾᐧ, reason: contains not printable characters */
    public static int f9284 = 0;

    /* JADX INFO: renamed from: ʾᴵ, reason: contains not printable characters */
    public static int f9285 = 0;

    /* JADX INFO: renamed from: ʾᵎ, reason: contains not printable characters */
    public static ArrayAdapter<C3027> f9286 = null;

    /* JADX INFO: renamed from: ʾᵔ, reason: contains not printable characters */
    public static String f9287 = "";

    /* JADX INFO: renamed from: ʾᵢ, reason: contains not printable characters */
    public static int f9288 = 0;

    /* JADX INFO: renamed from: ʾⁱ, reason: contains not printable characters */
    public static SharedPreferences f9289 = null;

    /* JADX INFO: renamed from: ʾﹳ, reason: contains not printable characters */
    public static Process f9290 = null;

    /* JADX INFO: renamed from: ʾﹶ, reason: contains not printable characters */
    public static DataInputStream f9291 = null;

    /* JADX INFO: renamed from: ʾﾞ, reason: contains not printable characters */
    public static DataOutputStream f9292 = null;

    /* JADX INFO: renamed from: ʿʻ, reason: contains not printable characters */
    public static DataInputStream f9293 = null;

    /* JADX INFO: renamed from: ʿʼ, reason: contains not printable characters */
    public static Semaphore f9294 = new Semaphore(1);

    /* JADX INFO: renamed from: ʿʽ, reason: contains not printable characters */
    public static boolean f9295 = false;

    /* JADX INFO: renamed from: ʿʾ, reason: contains not printable characters */
    public static boolean f9296 = false;

    /* JADX INFO: renamed from: ʿˆ, reason: contains not printable characters */
    public static Handler f9297 = null;

    /* JADX INFO: renamed from: ʿˈ, reason: contains not printable characters */
    public static Handler f9298 = null;

    /* JADX INFO: renamed from: ʿˉ, reason: contains not printable characters */
    public static C3812 f9299 = null;

    /* JADX INFO: renamed from: ʿˎ, reason: contains not printable characters */
    public static int f9302 = 0;

    /* JADX INFO: renamed from: ʿˏ, reason: contains not printable characters */
    public static boolean f9303 = false;

    /* JADX INFO: renamed from: ʿˑ, reason: contains not printable characters */
    public static boolean f9304 = false;

    /* JADX INFO: renamed from: ʿי, reason: contains not printable characters */
    public static boolean f9305 = false;

    /* JADX INFO: renamed from: ʿـ, reason: contains not printable characters */
    public static boolean f9306 = false;

    /* JADX INFO: renamed from: ʿٴ, reason: contains not printable characters */
    public static ServerSocket f9307 = null;

    /* JADX INFO: renamed from: ʿᐧ, reason: contains not printable characters */
    public static boolean f9308 = false;

    /* JADX INFO: renamed from: ʿᵎ, reason: contains not printable characters */
    public static long f9310 = 0;

    /* JADX INFO: renamed from: ʿᵔ, reason: contains not printable characters */
    public static ArrayList<C3591> f9311 = new ArrayList<>();

    /* JADX INFO: renamed from: ʿᵢ, reason: contains not printable characters */
    public static boolean f9312 = false;

    /* JADX INFO: renamed from: ʿⁱ, reason: contains not printable characters */
    public static int f9313 = 0;

    /* JADX INFO: renamed from: ʿﹳ, reason: contains not printable characters */
    public static boolean f9314 = false;

    /* JADX INFO: renamed from: ʿﹶ, reason: contains not printable characters */
    public static boolean f9315 = false;

    /* JADX INFO: renamed from: ʿﾞ, reason: contains not printable characters */
    public static SQLiteDatabase f9316 = null;

    /* JADX INFO: renamed from: ˆʻ, reason: contains not printable characters */
    public static SQLiteDatabase f9317 = null;

    /* JADX INFO: renamed from: ˆʾ, reason: contains not printable characters */
    public static boolean f9320 = false;

    /* JADX INFO: renamed from: ˆˈ, reason: contains not printable characters */
    public static Intent f9322 = null;

    /* JADX INFO: renamed from: ˆˉ, reason: contains not printable characters */
    public static C3591 f9323 = null;

    /* JADX INFO: renamed from: ˆˊ, reason: contains not printable characters */
    public static ArrayList<File> f9324 = null;

    /* JADX INFO: renamed from: ˆˋ, reason: contains not printable characters */
    public static boolean f9325 = false;

    /* JADX INFO: renamed from: ˆˎ, reason: contains not printable characters */
    public static Boolean f9326 = null;

    /* JADX INFO: renamed from: ˆˏ, reason: contains not printable characters */
    public static boolean f9327 = false;

    /* JADX INFO: renamed from: ˆˑ, reason: contains not printable characters */
    public static PackageManager f9328 = null;

    /* JADX INFO: renamed from: ˆי, reason: contains not printable characters */
    public static Resources f9329 = null;

    /* JADX INFO: renamed from: ˆـ, reason: contains not printable characters */
    public static Boolean f9330 = null;

    /* JADX INFO: renamed from: ˆٴ, reason: contains not printable characters */
    public static Boolean f9331 = null;

    /* JADX INFO: renamed from: ˆᴵ, reason: contains not printable characters */
    public static Boolean f9333 = null;

    /* JADX INFO: renamed from: ˆᵎ, reason: contains not printable characters */
    public static Boolean f9334 = null;

    /* JADX INFO: renamed from: ˆᵔ, reason: contains not printable characters */
    public static String f9335 = "";

    /* JADX INFO: renamed from: ˆᵢ, reason: contains not printable characters */
    public static Boolean f9336 = null;

    /* JADX INFO: renamed from: ˆⁱ, reason: contains not printable characters */
    public static ArrayList<String[]> f9337 = new ArrayList<>();

    /* JADX INFO: renamed from: ˆﹳ, reason: contains not printable characters */
    public static ArrayList<String[]> f9338 = new ArrayList<>();

    /* JADX INFO: renamed from: ˆﹶ, reason: contains not printable characters */
    public static ArrayList<String[]> f9339 = new ArrayList<>();

    /* JADX INFO: renamed from: ˆﾞ, reason: contains not printable characters */
    public static boolean f9340 = false;

    /* JADX INFO: renamed from: ˈʻ, reason: contains not printable characters */
    public static boolean f9341 = false;

    /* JADX INFO: renamed from: ˈʼ, reason: contains not printable characters */
    public static boolean f9342 = false;

    /* JADX INFO: renamed from: ˈʽ, reason: contains not printable characters */
    public static String f9343 = C2604.m7299("lp_utils");

    /* JADX INFO: renamed from: ˈʾ, reason: contains not printable characters */
    public static String f9344 = C2604.m7299("xposed");

    /* JADX INFO: renamed from: ˈʿ, reason: contains not printable characters */
    public static ArrayList<Dialog> f9345 = new ArrayList<>();

    /* JADX INFO: renamed from: ˈˆ, reason: contains not printable characters */
    public static String[] f9346 = null;

    /* JADX INFO: renamed from: ˈˉ, reason: contains not printable characters */
    public static String f9347 = "http://chelpus.com/luckypatcher/,https://chelpus.com/luckypatcher/";

    /* JADX INFO: renamed from: ˈˋ, reason: contains not printable characters */
    private static final char[] f9349 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: ˈˎ, reason: contains not printable characters */
    public static ArrayList<String> f9350 = new ArrayList<>();

    /* JADX INFO: renamed from: ˈˏ, reason: contains not printable characters */
    public static String f9351 = "";

    /* JADX INFO: renamed from: ˈˑ, reason: contains not printable characters */
    public static ArrayList<String> f9352 = null;

    /* JADX INFO: renamed from: ˈי, reason: contains not printable characters */
    public static boolean f9353 = true;

    /* JADX INFO: renamed from: ˈـ, reason: contains not printable characters */
    public static boolean f9354 = true;

    /* JADX INFO: renamed from: ˈٴ, reason: contains not printable characters */
    public static int f9355 = 0;

    /* JADX INFO: renamed from: ˈᵎ, reason: contains not printable characters */
    public static boolean f9358 = false;

    /* JADX INFO: renamed from: ˈᵔ, reason: contains not printable characters */
    public static boolean f9359 = false;

    /* JADX INFO: renamed from: ˈᵢ, reason: contains not printable characters */
    public static boolean f9360 = false;

    /* JADX INFO: renamed from: ˈⁱ, reason: contains not printable characters */
    public static boolean f9361 = false;

    /* JADX INFO: renamed from: ˈﹳ, reason: contains not printable characters */
    public static boolean f9362 = false;

    /* JADX INFO: renamed from: ˈﹶ, reason: contains not printable characters */
    public static boolean f9363 = false;

    /* JADX INFO: renamed from: ˈﾞ, reason: contains not printable characters */
    public static boolean f9364 = false;

    /* JADX INFO: renamed from: ˉʻ, reason: contains not printable characters */
    public static boolean f9365 = false;

    /* JADX INFO: renamed from: ˉʼ, reason: contains not printable characters */
    public static boolean f9366 = false;

    /* JADX INFO: renamed from: ˉʽ, reason: contains not printable characters */
    public static boolean f9367 = false;

    /* JADX INFO: renamed from: ˉʾ, reason: contains not printable characters */
    public static boolean f9368 = false;

    /* JADX INFO: renamed from: ˉʿ, reason: contains not printable characters */
    public static boolean f9369 = false;

    /* JADX INFO: renamed from: ˉˆ, reason: contains not printable characters */
    public static boolean f9370 = false;

    /* JADX INFO: renamed from: ˉˈ, reason: contains not printable characters */
    public static boolean f9371 = false;

    /* JADX INFO: renamed from: ˉˊ, reason: contains not printable characters */
    public static boolean f9372 = false;

    /* JADX INFO: renamed from: ˉˋ, reason: contains not printable characters */
    public static boolean f9373 = false;

    /* JADX INFO: renamed from: ˉˎ, reason: contains not printable characters */
    public static boolean f9374 = false;

    /* JADX INFO: renamed from: ˉˏ, reason: contains not printable characters */
    public static boolean f9375 = false;

    /* JADX INFO: renamed from: ˉˑ, reason: contains not printable characters */
    public static boolean f9376 = false;

    /* JADX INFO: renamed from: ˉי, reason: contains not printable characters */
    public static boolean f9377 = false;

    /* JADX INFO: renamed from: ˉٴ, reason: contains not printable characters */
    static byte[] f9379 = {-33, 43, 12, -98, -78, -24, 65, -42, DerValue.tag_UniversalString, RegisterType.UNINIT_THIS, -112, 99, 66, -34, -11, RegisterType.LONG_HI, -99, 32, -62, 89};

    /* JADX INFO: renamed from: ˉᐧ, reason: contains not printable characters */
    public static C3033 f9380 = null;

    /* JADX INFO: renamed from: ˉᴵ, reason: contains not printable characters */
    public static int f9381 = 106;

    /* JADX INFO: renamed from: ˉᵎ, reason: contains not printable characters */
    public static int f9382 = 105;

    /* JADX INFO: renamed from: ˉᵔ, reason: contains not printable characters */
    public static int f9383 = 104;

    /* JADX INFO: renamed from: ˉᵢ, reason: contains not printable characters */
    public static int f9384 = 103;

    /* JADX INFO: renamed from: ˉⁱ, reason: contains not printable characters */
    public static int f9385 = 102;

    /* JADX INFO: renamed from: ˉﹳ, reason: contains not printable characters */
    public static int f9386 = 101;

    /* JADX INFO: renamed from: ˉﹶ, reason: contains not printable characters */
    public static int f9387 = 100;

    /* JADX INFO: renamed from: ˉﾞ, reason: contains not printable characters */
    public static int f9388 = 99;

    /* JADX INFO: renamed from: ˊʻ, reason: contains not printable characters */
    public static int f9389 = 98;

    /* JADX INFO: renamed from: ˊʼ, reason: contains not printable characters */
    public static int f9390 = 97;

    /* JADX INFO: renamed from: ˊʽ, reason: contains not printable characters */
    public static int f9391 = 96;

    /* JADX INFO: renamed from: ˊʾ, reason: contains not printable characters */
    public static boolean f9392 = false;

    /* JADX INFO: renamed from: ˊʿ, reason: contains not printable characters */
    public static String f9393 = "";

    /* JADX INFO: renamed from: ˊˆ, reason: contains not printable characters */
    public static String f9394 = "";

    /* JADX INFO: renamed from: ˊˈ, reason: contains not printable characters */
    static C3816 f9395 = null;

    /* JADX INFO: renamed from: ˊˉ, reason: contains not printable characters */
    static C3844 f9396 = null;

    /* JADX INFO: renamed from: ˊˋ, reason: contains not printable characters */
    static C3847 f9397 = null;

    /* JADX INFO: renamed from: ˊˎ, reason: contains not printable characters */
    static C3819 f9398 = null;

    /* JADX INFO: renamed from: ˊˏ, reason: contains not printable characters */
    static C3619 f9399 = null;

    /* JADX INFO: renamed from: ˊˑ, reason: contains not printable characters */
    public static String f9400 = "";

    /* JADX INFO: renamed from: ˊי, reason: contains not printable characters */
    private static final String[] f9401 = {"android.permission.WRITE_EXTERNAL_STORAGE"};

    /* JADX INFO: renamed from: ˊـ, reason: contains not printable characters */
    private static final String[] f9402 = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};

    /* JADX INFO: renamed from: ˊٴ, reason: contains not printable characters */
    private static final String[] f9403 = {"android.permission.READ_PHONE_STATE"};

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    int f9404 = 0;

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    Runnable f9405 = new RunnableC3232();

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    public String f9407 = "";

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    public String f9411 = "";

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    View f9412 = null;

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    int f9414 = 255;

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    String f9415 = "com.emulator.fpse";

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    String f9416 = "shared_prefs";

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    String[] f9417 = {"com.android.vending.licensing.ServerManagedPolicy.xml", "com.google.android.vending.licensing.ServerManagedPolicy.xml"};

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    private File f9418 = null;

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    public boolean f9419 = false;

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    String f9420 = "empty";

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    Runnable f9421 = null;

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻ, reason: contains not printable characters */
    class RunnableC3070 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻ$ʻ, reason: contains not printable characters */
        class RunnableC3071 implements Runnable {
            RunnableC3071() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069 c3069 = C3069.this;
                c3069.m8108(C3069.f9318, c3069.m8095());
            }
        }

        RunnableC3070() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3069.f9315 || C2604.m7156() != 32) {
                return;
            }
            if (C3069.f9318 == null) {
                C3069.m8117(true);
            } else {
                C3069.m8114(new RunnableC3071());
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻʻ, reason: contains not printable characters */
    class RunnableC3072 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f9424;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻʻ$ʻ, reason: contains not printable characters */
        class RunnableC3073 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻʻ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3074 implements Runnable {
                RunnableC3074() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(23);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻʻ$ʻ$ʼ, reason: contains not printable characters */
            class RunnableC3075 implements Runnable {
                RunnableC3075() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.information), C2604.m7144(R.string.custom_patches_update_not_found));
                }
            }

            RunnableC3073() {
            }

            /* JADX WARN: Removed duplicated region for block: B:72:0x013c  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instruction units count: 566
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p085.C3069.RunnableC3072.RunnableC3073.run():void");
            }
        }

        RunnableC3072(ArrayList arrayList) {
            this.f9424 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8102("Unpack custom patches");
            C3069.m8116(new RunnableC3073());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻʼ, reason: contains not printable characters */
    class RunnableC3076 implements Runnable {
        RunnableC3076() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ArrayAdapter arrayAdapter = C3069.f9249;
                if (arrayAdapter != null) {
                    arrayAdapter.notifyDataSetChanged();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻʽ, reason: contains not printable characters */
    class C3077 implements CompoundButton.OnCheckedChangeListener {
        C3077() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            C3069.this.f9419 = z;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻʾ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3078 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3033 f9430;

        DialogInterfaceOnClickListenerC3078(C3033 c3033) {
            this.f9430 = c3033;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.f9380 = this.f9430;
            if (C3069.this.f9419) {
                ArrayList<File> arrayListM7139 = C2604.m7139();
                String str = "/Android/data/" + this.f9430.f9136;
                String str2 = "/Android/obb/" + this.f9430.f9136;
                String str3 = "/Android/data/!lpbackup" + this.f9430.f9136;
                String str4 = "/Android/obb/!lpbackup" + this.f9430.f9136;
                if (arrayListM7139 != null && arrayListM7139.size() > 0) {
                    for (File file : arrayListM7139) {
                        File file2 = new File(file.getAbsolutePath() + str);
                        File file3 = new File(file.getAbsolutePath() + str2);
                        File file4 = new File(file.getAbsolutePath() + str3);
                        File file5 = new File(file.getAbsolutePath() + str4);
                        if (file2.exists()) {
                            if (file4.exists()) {
                                file4.delete();
                            }
                            file2.renameTo(file4);
                        }
                        if (file3.exists()) {
                            if (file5.exists()) {
                                file5.delete();
                            }
                            file3.renameTo(file5);
                        }
                    }
                }
                C3069.m8088().edit().putBoolean("restore_cache_and_data_for_" + this.f9430.f9136, true).commit();
            }
            try {
                C3069.m8092().getPackageInfo(C3069.f9380.f9136, ItemType.CLASS_DATA_ITEM);
                C2604.m7304(C3069.f9244, C3069.f9380.f9136, Integer.valueOf(C3069.f9388));
                C3069.f9266 = false;
                C3069.m8109(false);
            } catch (PackageManager.NameNotFoundException unused) {
                C2604.m7163(C3069.f9244, C3069.f9380.f9141, null);
                C3069.f9266 = false;
                C3069.m8109(false);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻʿ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3079 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻʿ$ʻ, reason: contains not printable characters */
        class RunnableC3080 implements Runnable {
            RunnableC3080() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String strM8079 = (C3069.f9238 == null || !C3069.f9267.equals("")) ? C3069.f9267 : C3069.m8079(C3069.f9238, true);
                C3069.m8102("path_to_file:" + strM8079);
                Intent intent = new Intent("android.intent.action.SEND");
                Uri uriM1547 = Uri.parse("file://" + strM8079);
                if (C3069.f9284 >= 24) {
                    uriM1547 = FileProvider.m1547(C3069.f9244, PkgName.getPkgName() + ".provider", new File(strM8079));
                }
                intent.setType("*/*");
                intent.putExtra("android.intent.extra.STREAM", uriM1547);
                C3591 c3591 = C3069.f9238;
                String name = c3591 == null ? new File(C3069.f9267).getName() : c3591.f10071;
                intent.setFlags(131072);
                intent.addFlags(1);
                C3069.this.m1887(Intent.createChooser(intent, C2604.m7144(R.string.share) + " " + name));
                C3069.f9267 = "";
            }
        }

        DialogInterfaceOnClickListenerC3079() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i == -2) {
                C3069.f9267 = "";
            } else {
                if (i != -1) {
                    return;
                }
                C3069.m8116(new RunnableC3080());
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˆ, reason: contains not printable characters */
    class RunnableC3081 implements Runnable {
        RunnableC3081() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(C3069.this.mo1909(), "SDCard mounted:\n" + C3069.f9236.replace("/LuckyPatcher", ""), 0).show();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˈ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3082 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˈ$ʻ, reason: contains not printable characters */
        class RunnableC3083 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˈ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3084 implements Runnable {
                RunnableC3084() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.file_not_deleted));
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˈ$ʻ$ʼ, reason: contains not printable characters */
            class RunnableC3085 implements Runnable {
                RunnableC3085() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (C3651.f10210 == null || new File(C3069.f9267).exists()) {
                        return;
                    }
                    ((ArrayAdapter) C3651.f10210.getAdapter()).remove(C3069.f9356);
                    ((ArrayAdapter) C3651.f10210.getAdapter()).notifyDataSetChanged();
                }
            }

            RunnableC3083() {
            }

            @Override // java.lang.Runnable
            public void run() {
                new File(C3069.f9267).delete();
                if (new File(C3069.f9267).exists()) {
                    C3069.m8114(new RunnableC3084());
                } else {
                    C3069.m8114(new RunnableC3085());
                }
                C3069.f9267 = "";
            }
        }

        DialogInterfaceOnClickListenerC3082() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i == -2) {
                C3069.f9267 = "";
            } else {
                if (i != -1) {
                    return;
                }
                Thread thread = new Thread(new RunnableC3083());
                thread.setPriority(10);
                thread.start();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˉ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3086 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3033 f9439;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˉ$ʻ, reason: contains not printable characters */
        class RunnableC3087 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ String f9441;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˉ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3088 implements Runnable {
                RunnableC3088() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(11);
                    C3069.m8122(C3069.this.m1904(R.string.warning), C3069.this.m1904(R.string.error_apk_to_system));
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˉ$ʻ$ʼ, reason: contains not printable characters */
            class RunnableC3089 implements Runnable {
                RunnableC3089() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    String str = C3069.f9269 + C1768.class.getName() + " " + RunnableC3087.this.f9441 + " '" + DialogInterfaceOnClickListenerC3086.this.f9439.f9141.getAbsolutePath() + "' " + C3069.this.f9420 + " " + C3069.f9235 + " " + Build.CPU_ABI + " armeabi " + C3069.f9393 + " " + C3069.f9394 + " " + C3069.f9392 + "\n";
                    C3069.m8102(str);
                    RunnableC3087 runnableC3087 = RunnableC3087.this;
                    C3069.this.m8099(runnableC3087.f9441, str, C3069.f9392);
                }
            }

            RunnableC3087(String str) {
                this.f9441 = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str;
                C2604.m7098();
                try {
                    str = C3069.m8092().getPackageInfo(this.f9441, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                    C3069 c3069 = C3069.this;
                    c3069.f9420 = "empty";
                    c3069.f9420 = C2604.m7059(this.f9441);
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (str.equals(DialogInterfaceOnClickListenerC3086.this.f9439.f9141.getAbsoluteFile().toString().trim())) {
                    C3069.m8114(new RunnableC3088());
                    return;
                }
                if (!str.startsWith("/system/")) {
                    new C2604("").m7366("pm clear " + this.f9441);
                    new C2604("").m7366("pm uninstall " + this.f9441);
                    new C2604("w").m7365(6000L);
                }
                C3069.f9393 = C2604.m7333(C2604.m7105(this.f9441, true));
                C3069.m8102("sys:" + C3069.f9393);
                C3069.f9394 = C2604.m7241(C1762.class, this.f9441).replaceAll("\n", "");
                C3069.m8102("magisk:" + C3069.f9394);
                C3069.m8114(new RunnableC3089());
            }
        }

        DialogInterfaceOnClickListenerC3086(C3033 c3033) {
            this.f9439 = c3033;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i == -2) {
                C3069.f9267 = "";
            } else {
                if (i != -1) {
                    return;
                }
                C3069.this.f9420 = "empty";
                C3069.m8116(new RunnableC3087(this.f9439.f9136));
                C3069.f9267 = "";
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˊ, reason: contains not printable characters */
    class C3090 implements CompoundButton.OnCheckedChangeListener {
        C3090() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            C3069.f9392 = z;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˋ, reason: contains not printable characters */
    class RunnableC3091 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9446;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3033 f9447;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˋ$ʻ, reason: contains not printable characters */
        class RunnableC3092 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˋ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3093 implements Runnable {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ String f9450;

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ String f9451;

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˋ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                class RunnableC3094 implements Runnable {
                    RunnableC3094() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        C3069 c3069 = C3069.this;
                        c3069.m8123(c3069.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.no_space_in_system));
                        C3069.m8111(11);
                    }
                }

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˋ$ʻ$ʻ$ʼ, reason: contains not printable characters */
                class RunnableC3095 implements Runnable {

                    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                    final /* synthetic */ String f9454;

                    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                    final /* synthetic */ String f9455;

                    RunnableC3095(String str, String str2) {
                        this.f9454 = str;
                        this.f9455 = str2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            File fileM7069 = C2604.m7069(this.f9454 + this.f9455 + ".apk");
                            if (fileM7069 != null) {
                                C2604.m7242("rm " + fileM7069.getAbsolutePath());
                                C3069.m8102("LuckyPatcher: dalvik-cache deleted.");
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˋ$ʻ$ʻ$ʽ, reason: contains not printable characters */
                class RunnableC3096 implements Runnable {
                    RunnableC3096() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.unknown_error));
                        C3651.m8352();
                    }
                }

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˋ$ʻ$ʻ$ʾ, reason: contains not printable characters */
                class RunnableC3097 implements Runnable {

                    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˋ$ʻ$ʻ$ʾ$ʻ, reason: contains not printable characters */
                    class DialogInterfaceOnClickListenerC3098 implements DialogInterface.OnClickListener {
                        DialogInterfaceOnClickListenerC3098() {
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            if (RunnableC3091.this.f9447.f9141.getAbsolutePath().contains("/files/p.apk")) {
                                if (C2604.m7069("/system/framework/core.jar") == null || C2604.m7055().equals("ART")) {
                                    C3069.f9303 = false;
                                } else {
                                    C3069.f9303 = true;
                                }
                                C3069.f9306 = true;
                                C3069.this.m8163("_patch1");
                                return;
                            }
                            if (RunnableC3091.this.f9447.f9141.getName().contains("mod.")) {
                                if (C2604.m7069("/system/framework/core.jar") != null && !C2604.m7055().equals("ART")) {
                                    C3069.f9303 = true;
                                } else if (C3069.f9284 >= 20 && C2604.m7055().equals("ART") && C2604.m7173()) {
                                    C3069.f9303 = true;
                                } else {
                                    C3069.f9303 = false;
                                }
                                C3069.f9306 = true;
                                C3069.this.m8163("_patch1_patch2");
                            }
                        }
                    }

                    RunnableC3097() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.final_market_message), new DialogInterfaceOnClickListenerC3098(), null, null);
                        C3651.m8352();
                    }
                }

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˋ$ʻ$ʻ$ʿ, reason: contains not printable characters */
                class DialogInterfaceOnClickListenerC3099 implements DialogInterface.OnClickListener {
                    DialogInterfaceOnClickListenerC3099() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        C2604.m7220();
                    }
                }

                RunnableC3093(String str, String str2) {
                    this.f9450 = str;
                    this.f9451 = str2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String str = this.f9450;
                        C2604.m7198(str);
                        if (!C3069.f9392) {
                            C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
                        }
                        C3069.m8102("root code start");
                        C3651.m8343();
                        String strM7366 = new C2604("").m7366(this.f9451);
                        C3069.m8102("" + strM7366);
                        if (strM7366.contains("In /system space not found!")) {
                            C3069.m8114(new RunnableC3094());
                            return;
                        }
                        String strM7098 = C3069.f9392 ? C2604.m7098() : "";
                        String str2 = strM7098 + "/system/app/";
                        try {
                            if (new File(strM7098 + "/system/priv-app").exists()) {
                                if (new File(strM7098 + "/system/priv-app").list() != null) {
                                    str2 = strM7098 + "/system/priv-app/";
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (C3069.f9284 >= 21) {
                            str2 = strM7098 + "/system/priv-app/" + RunnableC3091.this.f9446 + InternalZipConstants.ZIP_FILE_SEPARATOR;
                        }
                        C2604.m7242("chmod 0644 " + str2 + str + ".apk");
                        C2604.m7242("chown 0.0 " + str2 + str + ".apk");
                        C2604.m7242("chown 0:0 " + str2 + str + ".apk");
                        if (!C2604.m7055().contains("ART")) {
                            C3069.m8114(new RunnableC3095(str2, str));
                        }
                        if ((RunnableC3091.this.f9447.f9141.getName().contains("mod.") || RunnableC3091.this.f9447.f9141.getAbsolutePath().contains("/files/p.apk")) && !C2604.m7341()) {
                            C3069.m8114(new RunnableC3097());
                        } else {
                            C2604.m7276(C2604.m7144(R.string.information), C2604.m7144(R.string.reboot_after_install_google_play_to_system_partition), new DialogInterfaceOnClickListenerC3099(), null, null);
                        }
                    } catch (Exception e2) {
                        C3069.m8102("Move to system " + e2);
                        e2.printStackTrace();
                        C3069.m8114(new RunnableC3096());
                    }
                }
            }

            RunnableC3092() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8102("useMagiskModule " + C3069.f9392);
                String str = C3069.f9269 + C1768.class.getName() + " " + RunnableC3091.this.f9446 + " '" + RunnableC3091.this.f9447.f9141.getAbsolutePath() + "' " + C3069.this.f9420 + " " + C3069.f9235 + " " + Build.CPU_ABI + " armeabi " + C3069.f9393 + " " + C3069.f9394 + " " + C3069.f9392 + "\n";
                if (!RunnableC3091.this.f9447.f9141.exists() || !C3069.m8126(false)) {
                    C3651.m8352();
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.apk_not_found_error));
                } else {
                    C3069.m8102(str);
                    Thread thread = new Thread(new RunnableC3093(RunnableC3091.this.f9446, str));
                    thread.setPriority(10);
                    thread.start();
                }
            }
        }

        RunnableC3091(String str, C3033 c3033) {
            this.f9446 = str;
            this.f9447 = c3033;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2604.m7015("/system/framework/core.jar.jex") || C2604.m7015("/system/framework/core-libart.jar.jex") || C2604.m7015("/system/framework/services.jar.jex")) {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_jex_optimised_firmware));
                return;
            }
            C2604.m7098();
            try {
                String str = C3069.m8092().getPackageInfo(this.f9446, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                C3069 c3069 = C3069.this;
                c3069.f9420 = "empty";
                c3069.f9420 = C2604.m7059(this.f9446);
                if (!str.startsWith("/system/")) {
                    new C2604("").m7366("pm clear " + this.f9446);
                    new C2604("").m7366("pm uninstall " + this.f9446);
                    new C2604("w").m7365(6000L);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            C3069.f9393 = C2604.m7333(C2604.m7105(this.f9446, true));
            C3069.m8102("sys:" + C3069.f9393);
            C3069.f9394 = C2604.m7241(C1762.class, this.f9446).replaceAll("\n", "");
            C3069.m8102("magisk:" + C3069.f9394);
            if (C3069.f9325) {
                new C2604("").m7366("pm clear " + this.f9446);
                new C2604("").m7366("pm clear com.google.android.gms");
                try {
                    new C2604("").m7366(C3069.f9269 + C1621.class.getName() + " " + C2604.m7059("com.google.android.gms") + "\n");
                } catch (Throwable unused2) {
                }
            }
            C3069.m8114(new RunnableC3092());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˎ, reason: contains not printable characters */
    class RunnableC3100 implements Runnable {
        RunnableC3100() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8120(11);
            C3069.f9261.m8396(true);
            C3069.f9261.m8397(C2604.m7144(R.string.wait));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˏ, reason: contains not printable characters */
    class RunnableC3101 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9461;

        RunnableC3101(C3591 c3591) {
            this.f9461 = c3591;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8111(11);
            C3069.m8124(C3069.f9244, this.f9461.f10071, C2604.m7144(R.string.integrate_updates_result) + ": " + C2604.m7144(R.string.no_space_in_system_all));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻˑ, reason: contains not printable characters */
    class RunnableC3102 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9462;

        RunnableC3102(C3591 c3591) {
            this.f9462 = c3591;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8111(11);
            C3069.m8125(this.f9462.f10071, C2604.m7144(R.string.integrate_updates_result) + ": " + C2604.m7144(R.string.unknown_error));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻי, reason: contains not printable characters */
    class RunnableC3103 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9463;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻי$ʻ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3104 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3104() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C2604.m7220();
            }
        }

        RunnableC3103(C3591 c3591) {
            this.f9463 = c3591;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8111(11);
            C2604.m7276(this.f9463.f10071, C2604.m7144(R.string.integrate_updates_result) + ": " + C2604.m7144(R.string.well_done) + " " + C2604.m7144(R.string.integrate_updates_result_message) + " " + C2604.m7144(R.string.message_to_reboot_device), new DialogInterfaceOnClickListenerC3104(), null, null);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻـ, reason: contains not printable characters */
    class RunnableC3105 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9465;

        RunnableC3105(C3591 c3591) {
            this.f9465 = c3591;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8111(11);
            C3069.m8124(C3069.f9244, this.f9465.f10071, C2604.m7144(R.string.integrate_updates_result) + ": " + C2604.m7144(R.string.no_space_in_system_all));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻٴ, reason: contains not printable characters */
    class RunnableC3106 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9466;

        RunnableC3106(C3591 c3591) {
            this.f9466 = c3591;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8111(11);
            C3069.m8124(C3069.f9244, this.f9466.f10071, C2604.m7144(R.string.integrate_updates_result) + ": " + C2604.m7144(R.string.no_space_in_system_all));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻᐧ, reason: contains not printable characters */
    class RunnableC3107 implements Runnable {
        RunnableC3107() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(C3069.this.mo1909(), C2604.m7144(R.string.not_detect), 0).show();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻᴵ, reason: contains not printable characters */
    class RunnableC3108 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9468;

        RunnableC3108(C3591 c3591) {
            this.f9468 = c3591;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8111(11);
            C3069.m8125(this.f9468.f10071, C2604.m7144(R.string.integrate_updates_result) + ": " + C2604.m7144(R.string.unknown_error));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻᵎ, reason: contains not printable characters */
    class RunnableC3109 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9469;

        RunnableC3109(C3591 c3591) {
            this.f9469 = c3591;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8111(11);
            C2604.m7280(C3069.f9244, this.f9469.f10071, C2604.m7144(R.string.integrate_updates_result) + ": " + C2604.m7144(R.string.well_done));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻᵔ, reason: contains not printable characters */
    class RunnableC3110 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9470;

        RunnableC3110(C3591 c3591) {
            this.f9470 = c3591;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8111(11);
            C2604.m7280(C3069.f9244, this.f9470.f10071, C2604.m7144(R.string.integrate_updates_result) + ": " + C2604.m7144(R.string.well_done));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻᵢ, reason: contains not printable characters */
    class RunnableC3111 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻᵢ$ʻ, reason: contains not printable characters */
        class RunnableC3112 implements Runnable {
            RunnableC3112() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
            }
        }

        RunnableC3111() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8115(new RunnableC3112());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻⁱ, reason: contains not printable characters */
    class RunnableC3113 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9472;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻⁱ$ʻ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3114 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3114() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C2604.m7220();
            }
        }

        RunnableC3113(String str) {
            this.f9472 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8111(11);
            C2604.m7276(C2604.m7144(R.string.integrate_updates_result), this.f9472, new DialogInterfaceOnClickListenerC3114(), null, null);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻﹳ, reason: contains not printable characters */
    class RunnableC3115 implements Runnable {
        RunnableC3115() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(C3069.this.mo1909(), C2604.m7144(R.string.not_detect), 0).show();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻﹶ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3116 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻﹶ$ʻ, reason: contains not printable characters */
        class RunnableC3117 implements Runnable {
            RunnableC3117() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7241(C1647.class, "");
                C2604.m7220();
            }
        }

        DialogInterfaceOnClickListenerC3116() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            new Thread(new RunnableC3117()).start();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻﾞ, reason: contains not printable characters */
    class C3118 extends C3025<C3590> {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʻﾞ$ʻ, reason: contains not printable characters */
        class C3119 extends Filter {
            C3119() {
            }

            @Override // android.widget.Filter
            protected Filter.FilterResults performFiltering(CharSequence charSequence) {
                Filter.FilterResults filterResults = new Filter.FilterResults();
                ArrayList arrayList = new ArrayList();
                C3118 c3118 = C3118.this;
                if (c3118.f9109 == null) {
                    c3118.f9109 = c3118.f9107;
                }
                if (charSequence != null) {
                    List<Object> list = c3118.f9109;
                    if (list != 0 && list.size() > 0) {
                        for (Object object : C3118.this.f9109) {
                            if (object.f10068.toLowerCase().contains(charSequence.toString().toLowerCase())) {
                                arrayList.add(object);
                            }
                        }
                    }
                    arrayList.toArray(new C3590[arrayList.size()]);
                    filterResults.values = arrayList;
                }
                return filterResults;
            }

            @Override // android.widget.Filter
            protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
                C3118 c3118 = C3118.this;
                c3118.f9107 = (List) filterResults.values;
                c3118.notifyDataSetChanged();
            }
        }

        C3118(Context context, int i, List list) {
            super(context, i, list);
        }

        @Override // p085.C3025, android.widget.ArrayAdapter, android.widget.Filterable
        public Filter getFilter() {
            return new C3119();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            TextView textView = (TextView) view2.findViewById(R.id.conttext);
            textView.setTextAppearance(getContext(), C3069.m8094());
            textView.setCompoundDrawablePadding((int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f));
            String str = getItem(i).f10068.replace("disabled_", "").replace("chelpa_per_", "").replace("chelpus_", "").replace("android.permission.", "").replace("com.android.vending.", "") + "\n";
            if (getItem(i).f10069) {
                textView.setText(C2604.m7054(str, "#ff00ffff", "bold"));
                if (C2604.m7166(getItem(i).f10068)) {
                    textView.setText(C2604.m7054(str, "#ffffff00", "bold"));
                }
            } else {
                textView.setText(C2604.m7054(str, "#ffff0000", "bold"));
            }
            textView.append(C2604.m7054(C2604.m7166(getItem(i).f10068) ? C2604.m7144(R.string.activity_ads_descr) : C2604.m7144(R.string.activity_descr), "#ff888888", "italic"));
            return view2;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼ, reason: contains not printable characters */
    class RunnableC3120 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼ$ʻ, reason: contains not printable characters */
        class RunnableC3121 implements Runnable {
            RunnableC3121() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069 c3069 = C3069.this;
                c3069.m8123(c3069.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.no_space_in_data_all));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼ$ʼ, reason: contains not printable characters */
        class RunnableC3122 implements Runnable {
            RunnableC3122() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069 c3069 = C3069.this;
                c3069.m8123(c3069.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.no_space_in_system_all));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼ$ʽ, reason: contains not printable characters */
        class RunnableC3123 implements Runnable {
            RunnableC3123() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(C3069.m8089(), C2604.m7144(R.string.hosts_updated), 1).show();
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼ$ʾ, reason: contains not printable characters */
        class RunnableC3124 implements Runnable {
            RunnableC3124() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069 c3069 = C3069.this;
                c3069.m8123(c3069.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.error_out_of_memory));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼ$ʿ, reason: contains not printable characters */
        class RunnableC3125 implements Runnable {
            RunnableC3125() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.unknown_error));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼ$ˆ, reason: contains not printable characters */
        class RunnableC3126 implements Runnable {
            RunnableC3126() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
            }
        }

        RunnableC3120() {
        }

        @Override // java.lang.Runnable
        public void run() {
            File file = new File(C3069.m8089().getDir("tmp", 0) + "/hosts.txt");
            File file2 = new File(C3069.m8089().getDir("tmp", 0) + "/raw.txt");
            C2604.m7120(R.raw.xost, file2);
            String strM7366 = new C2604("").m7366(C3069.f9269 + C1670.class.getName() + " /system/etc/hosts " + file.getAbsolutePath() + " " + file2.getAbsolutePath() + " " + C3069.f9235);
            C3069.m8102(strM7366);
            if (strM7366.contains("no_space_to_data")) {
                C3069.m8114(new RunnableC3121());
            }
            if (strM7366.contains("no_space_to_system")) {
                C3069.m8114(new RunnableC3122());
            }
            if (strM7366.contains("host updated!")) {
                C3069.m8114(new RunnableC3123());
            }
            if (strM7366.contains("out.of.memory")) {
                C3069.m8114(new RunnableC3124());
            }
            if (strM7366.contains("unknown error")) {
                C3069.m8114(new RunnableC3125());
            }
            C3069.m8114(new RunnableC3126());
            if (file2.exists()) {
                file2.delete();
            }
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼʻ, reason: contains not printable characters */
    class C3127 implements Comparator<C3590> {
        C3127() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C3590 c3590, C3590 c35902) {
            if (c3590 == null || c35902 == null) {
                throw new ClassCastException();
            }
            if (C2604.m7166(c3590.f10068) && !C2604.m7166(c35902.f10068)) {
                return -1;
            }
            if (!C2604.m7166(c3590.f10068) && C2604.m7166(c35902.f10068)) {
                return 1;
            }
            if (C2604.m7166(c3590.f10068) && C2604.m7166(c35902.f10068)) {
                return c3590.f10068.compareTo(c35902.f10068);
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼʼ, reason: contains not printable characters */
    class RunnableC3128 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9487;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean f9488;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ String f9489;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼʼ$ʻ, reason: contains not printable characters */
        class RunnableC3129 implements Runnable {
            RunnableC3129() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069 c3069 = C3069.this;
                c3069.m8123(c3069.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.no_space_in_system));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼʼ$ʼ, reason: contains not printable characters */
        class RunnableC3130 implements Runnable {
            RunnableC3130() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.unknown_error));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼʼ$ʽ, reason: contains not printable characters */
        class RunnableC3131 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼʼ$ʽ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3132 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3132() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    C2604.m7220();
                }
            }

            RunnableC3131() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.system_app_change), new DialogInterfaceOnClickListenerC3132(), null, null);
                C3069.m8111(11);
            }
        }

        RunnableC3128(String str, boolean z, String str2) {
            this.f9487 = str;
            this.f9488 = z;
            this.f9489 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C2604.m7198(this.f9487);
                if (this.f9488) {
                    C2604.m7098();
                }
                if (!this.f9488) {
                    C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
                }
                String strM7366 = new C2604("").m7366(this.f9489);
                C3069.m8102("" + strM7366);
                if (strM7366.contains("In /system space not found!")) {
                    C3069.m8114(new RunnableC3129());
                } else {
                    C3069.m8114(new RunnableC3131());
                }
            } catch (Exception e) {
                C3069.m8102("Move to system " + e);
                C3069.m8114(new RunnableC3130());
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼʽ, reason: contains not printable characters */
    class C3133 extends C3025<C3029> {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼʽ$ʻ, reason: contains not printable characters */
        class C3134 extends Filter {
            C3134() {
            }

            @Override // android.widget.Filter
            protected Filter.FilterResults performFiltering(CharSequence charSequence) {
                Filter.FilterResults filterResults = new Filter.FilterResults();
                ArrayList arrayList = new ArrayList();
                C3133 c3133 = C3133.this;
                if (c3133.f9109 == null) {
                    c3133.f9109 = c3133.f9107;
                }
                if (charSequence != null) {
                    List<Object> list = c3133.f9109;
                    if (list != 0 && list.size() > 0) {
                        for (Object object : C3133.this.f9109) {
                            if (object.f9128 || object.f9121.toLowerCase().contains(charSequence.toString().toLowerCase())) {
                                arrayList.add(object);
                            }
                        }
                    }
                    arrayList.toArray(new C3029[arrayList.size()]);
                    filterResults.values = arrayList;
                }
                return filterResults;
            }

            @Override // android.widget.Filter
            protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
                C3133 c3133 = C3133.this;
                c3133.f9107 = (List) filterResults.values;
                c3133.notifyDataSetChanged();
            }
        }

        C3133(Context context, int i, List list) {
            super(context, i, list);
        }

        @Override // p085.C3025, android.widget.ArrayAdapter, android.widget.Filterable
        public Filter getFilter() {
            return new C3134();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View viewInflate = ((LayoutInflater) C3069.m8089().getSystemService("layout_inflater")).inflate(R.layout.contextmenu, viewGroup, false);
            TextView textView = (TextView) viewInflate.findViewById(R.id.conttext);
            textView.setTextAppearance(getContext(), C3069.m8094());
            textView.setCompoundDrawablePadding((int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f));
            if (getItem(i).f9128) {
                textView.setText(C2604.m7054(getItem(i).f9121, "#ffffffff", "bold"));
                viewInflate.setBackgroundColor(-12303292);
            } else {
                if (getItem(i).f9124) {
                    String str = getItem(i).f9121 + "\n";
                    if (getItem(i).f9122) {
                        textView.setText(C2604.m7054(str, "#ff00ffff", "bold"));
                        if (C2604.m7166(getItem(i).f9121)) {
                            textView.setText(C2604.m7054(str, "#ffffff00", "bold"));
                        }
                    } else {
                        textView.setText(C2604.m7054(str, "#ffff0000", "bold"));
                    }
                    textView.append(C2604.m7054(C2604.m7166(getItem(i).f9121) ? C2604.m7144(R.string.activity_ads_descr) : C2604.m7144(R.string.activity_descr), "#ff888888", "italic"));
                }
                if (getItem(i).f9123) {
                    String str2 = getItem(i).f9121 + "\n";
                    if (getItem(i).f9122) {
                        textView.setText(C2604.m7054(str2, "#ff00ff00", "bold"));
                    } else {
                        textView.setText(C2604.m7054(str2, "#ffff0000", "bold"));
                    }
                    PackageManager packageManagerM8092 = C3069.m8092();
                    try {
                        String string = packageManagerM8092.getPermissionInfo(getItem(i).f9121.replace("chelpa_per_", "").replace("chelpus_", ""), 0).loadDescription(packageManagerM8092).toString();
                        if (string == null) {
                            textView.append(C2604.m7054(C2604.m7144(R.string.permission_not_descr), "#ff888888", "italic"));
                        } else {
                            textView.append(C2604.m7054(string, "#ff888888", "italic"));
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        textView.append(C2604.m7054(C2604.m7144(R.string.permission_not_descr), "#ff888888", "italic"));
                    } catch (NullPointerException unused2) {
                        textView.append(C2604.m7054(C2604.m7144(R.string.permission_not_descr), "#ff888888", "italic"));
                    }
                }
                if (getItem(i).f9126) {
                    String str3 = getItem(i).f9121 + "\n";
                    if (getItem(i).f9122) {
                        textView.setText(C2604.m7054(str3, "#ff00ff00", "bold"));
                    } else {
                        textView.setText(C2604.m7054(str3, "#ffff0000", "bold"));
                    }
                }
                if (getItem(i).f9127) {
                    String str4 = getItem(i).f9121 + "\n";
                    if (getItem(i).f9122) {
                        textView.setText(C2604.m7054(str4, "#ff00ffff", "bold"));
                    } else {
                        textView.setText(C2604.m7054(str4, "#ffff0000", "bold"));
                    }
                }
                if (getItem(i).f9125) {
                    String str5 = getItem(i).f9121 + "\n";
                    if (getItem(i).f9122) {
                        textView.setText(C2604.m7054(str5, "#ff00ff00", "bold"));
                    } else {
                        textView.setText(C2604.m7054(str5, "#ffff0000", "bold"));
                    }
                }
            }
            return viewInflate;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼʾ, reason: contains not printable characters */
    class RunnableC3135 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9497;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f9498;

        RunnableC3135(String str, String str2) {
            this.f9497 = str;
            this.f9498 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3006 c3006 = new C3006(C3069.f9244);
            c3006.m8021(this.f9497);
            c3006.m8038(this.f9498);
            c3006.m8011(R.string.ok, null);
            try {
                C2604.m7268(c3006.m8006());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼʿ, reason: contains not printable characters */
    class RunnableC3136 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f9499;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼʿ$ʻ, reason: contains not printable characters */
        class RunnableC3137 implements Runnable {
            RunnableC3137() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.f9237 == null || C3069.f9230 == null) {
                    return;
                }
                Collections.sort(C3069.f9318, C3069.f9230.m8095());
                C3069.f9237.f10103 = new C3591[C3069.f9318.size()];
                C3069.f9237.f10103 = (C3591[]) C3069.f9318.toArray(C3069.f9237.f10103);
                C3069.f9237.m8284();
                C3069.f9237.notifyDataSetChanged();
            }
        }

        RunnableC3136(boolean z) {
            this.f9499 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.f9499) {
                    C3069.m8102("LuckyPatcher: fast scan at start.");
                    for (C3591 c3591 : C3069.f9318) {
                        if (C2604.m7169(c3591)) {
                            C3069.m8102("update PkgListItem for " + c3591.f10071);
                            C3592 c3592 = C3069.f9237;
                            if (c3592 != null) {
                                c3592.m8286(c3591.f10070);
                            }
                        }
                    }
                } else {
                    C3069.m8102("LuckyPatcher: full scan at start.");
                    if (C3069.f9234 == null) {
                        C3069.f9234 = new C3032(C3069.m8089());
                    }
                    C3069.f9318 = C3069.f9234.m8053(false, false, true);
                    C3069.m8114(new RunnableC3137());
                }
                C3069.f9266 = false;
                C3069.m8102("Lucky Patcher: time refresh apps is " + (System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                th.printStackTrace();
                C3069.f9266 = false;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˆ, reason: contains not printable characters */
    class RunnableC3138 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Integer f9501;

        RunnableC3138(Integer num) {
            this.f9501 = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int iIntValue = this.f9501.intValue();
                if (iIntValue == 1) {
                    C3851 c3851 = C3069.f9260;
                    if (c3851 == null) {
                        C3851 c3851M8386 = C3851.m8386();
                        C3069.f9260 = c3851M8386;
                        c3851M8386.m8391();
                        return;
                    } else {
                        c3851.m8387();
                        C3069.f9260 = null;
                        C3851 c3851M83862 = C3851.m8386();
                        C3069.f9260 = c3851M83862;
                        c3851M83862.m8391();
                        return;
                    }
                }
                if (iIntValue == 7) {
                    C3844 c3844 = C3069.f9396;
                    if (c3844 != null) {
                        c3844.m8380();
                        C3069.f9396 = null;
                    }
                    C3844 c38442 = new C3844();
                    C3069.f9396 = c38442;
                    c38442.m8382();
                    return;
                }
                if (iIntValue == 11) {
                    C3854 c3854 = C3069.f9261;
                    if (c3854 == null) {
                        C3854 c3854M8392 = C3854.m8392();
                        C3069.f9261 = c3854M8392;
                        c3854M8392.m8398();
                        return;
                    } else {
                        c3854.m8393();
                        C3069.f9261 = null;
                        C3854 c3854M83922 = C3854.m8392();
                        C3069.f9261 = c3854M83922;
                        c3854M83922.m8398();
                        return;
                    }
                }
                if (iIntValue == 23) {
                    C3857 c3857 = C3069.f9262;
                    if (c3857 == null) {
                        C3857 c3857M8399 = C3857.m8399();
                        C3069.f9262 = c3857M8399;
                        c3857M8399.f10568 = false;
                        c3857M8399.m8410();
                        return;
                    }
                    c3857.m8400();
                    C3069.f9262 = null;
                    C3857 c3857M83992 = C3857.m8399();
                    C3069.f9262 = c3857M83992;
                    c3857M83992.f10568 = false;
                    c3857M83992.m8410();
                    return;
                }
                if (iIntValue == 25) {
                    C3857 c38572 = C3069.f9262;
                    if (c38572 == null) {
                        C3857 c3857M83993 = C3857.m8399();
                        C3069.f9262 = c3857M83993;
                        c3857M83993.f10568 = true;
                        c3857M83993.m8410();
                        return;
                    }
                    c38572.m8400();
                    C3069.f9262 = null;
                    C3857 c3857M83994 = C3857.m8399();
                    C3069.f9262 = c3857M83994;
                    c3857M83994.f10568 = true;
                    c3857M83994.m8410();
                    return;
                }
                if (iIntValue == 30) {
                    C3819 c3819 = C3069.f9398;
                    if (c3819 != null) {
                        c3819.m8374();
                        C3069.f9398 = null;
                    }
                    C3819 c38192 = new C3819();
                    C3069.f9398 = c38192;
                    c38192.m8376();
                    return;
                }
                if (iIntValue == 38) {
                    C3847 c3847 = C3069.f9397;
                    if (c3847 != null) {
                        c3847.m8383();
                        C3069.f9397 = null;
                    }
                    C3847 c38472 = new C3847();
                    C3069.f9397 = c38472;
                    c38472.m8385();
                    return;
                }
                if (iIntValue == 40) {
                    C3816 c3816 = C3069.f9395;
                    if (c3816 != null) {
                        c3816.m8371();
                        C3069.f9395 = null;
                    }
                    C3816 c38162 = new C3816();
                    C3069.f9395 = c38162;
                    c38162.m8373();
                    return;
                }
                if (iIntValue == 41) {
                    C3857 c38573 = C3069.f9263;
                    if (c38573 == null) {
                        C3857 c3857M83995 = C3857.m8399();
                        C3069.f9263 = c3857M83995;
                        c3857M83995.m8410();
                        return;
                    } else {
                        c38573.m8400();
                        C3069.f9263 = null;
                        C3857 c3857M83996 = C3857.m8399();
                        C3069.f9263 = c3857M83996;
                        c3857M83996.m8410();
                        return;
                    }
                }
                C3069.m8102("dialog " + this.f9501);
                C3619 c3619 = C3069.f9399;
                if (c3619 != null) {
                    if (c3619.m8308()) {
                        C3069.f9399.m8307();
                    }
                    C3069.f9399 = null;
                }
                C3069.f9399 = new C3619();
                C3069.f9229 = this.f9501.intValue();
                C3069.f9399.f10162 = this.f9501.intValue();
                C3069.f9399.m8310();
            } catch (RuntimeException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˈ, reason: contains not printable characters */
    class RunnableC3139 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Integer f9502;

        RunnableC3139(Integer num) {
            this.f9502 = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int iIntValue = this.f9502.intValue();
                if (iIntValue == 1) {
                    C3851 c3851 = C3069.f9260;
                    if (c3851 != null) {
                        c3851.m8387();
                        C3069.f9260 = null;
                        return;
                    }
                    return;
                }
                if (iIntValue == 7) {
                    C3844 c3844 = C3069.f9396;
                    if (c3844 != null) {
                        c3844.m8380();
                        C3069.f9396 = null;
                        return;
                    }
                    return;
                }
                if (iIntValue == 11) {
                    C3854 c3854 = C3069.f9261;
                    if (c3854 != null) {
                        c3854.m8393();
                        C3069.f9261 = null;
                        return;
                    }
                    return;
                }
                if (iIntValue == 23) {
                    C3857 c3857 = C3069.f9262;
                    if (c3857 != null) {
                        c3857.m8400();
                        C3069.f9262 = null;
                        return;
                    }
                    return;
                }
                if (iIntValue == 30) {
                    C3819 c3819 = C3069.f9398;
                    if (c3819 != null) {
                        c3819.m8374();
                        C3069.f9398 = null;
                        return;
                    }
                    return;
                }
                if (iIntValue == 38) {
                    C3847 c3847 = C3069.f9397;
                    if (c3847 != null) {
                        c3847.m8383();
                        C3069.f9397 = null;
                        return;
                    }
                    return;
                }
                if (iIntValue == 41) {
                    C3857 c38572 = C3069.f9263;
                    if (c38572 != null) {
                        c38572.m8400();
                        C3069.f9263 = null;
                        return;
                    }
                    return;
                }
                C3619 c3619 = C3069.f9399;
                if (c3619 != null) {
                    if (c3619.f10162 == this.f9502.intValue()) {
                        C3069.f9399.m8307();
                    }
                    C3069.f9399 = null;
                }
            } catch (RuntimeException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˉ, reason: contains not printable characters */
    class RunnableC3140 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˉ$ʻ, reason: contains not printable characters */
        class RunnableC3141 implements Runnable {
            RunnableC3141() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_not_found_storage_lic));
                C3069.f9267 = "";
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˉ$ʼ, reason: contains not printable characters */
        class RunnableC3142 implements Runnable {
            RunnableC3142() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_not_found_storage_lic));
                C3069.f9267 = "";
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˉ$ʽ, reason: contains not printable characters */
        class RunnableC3143 implements Runnable {
            RunnableC3143() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_not_found_lic_data));
                C3069.f9267 = "";
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˉ$ʾ, reason: contains not printable characters */
        class RunnableC3144 implements Runnable {
            RunnableC3144() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_not_found_lic_data));
                C3069.f9267 = "";
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˉ$ʿ, reason: contains not printable characters */
        class RunnableC3145 implements Runnable {
            RunnableC3145() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.well_done), C2604.m7144(R.string.create_lic_done));
                C3069.f9267 = "";
                C3069.m8111(11);
                try {
                    C3069.f9237.m8278(C3069.f9238.f10070).f10084 = true;
                    C3592 c3592 = C3069.f9237;
                    c3592.m8280(c3592.m8278(C3069.f9238.f10070));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                C3069.m8088().edit().putBoolean(C3069.f9237.m8278(C3069.f9238.f10070).f10070, true).commit();
            }
        }

        RunnableC3140() {
        }

        /* JADX WARN: Can't wrap try/catch for region: R(24:323|(1:332)(1:330)|331|333|(20:335|(2:337|(0))|342|(1:347)(1:346)|(1:351)|(1:355)|(1:359)|360|399|361|364|(1:366)|367|401|368|431|369|(1:377)|378|379)(1:340)|341|342|(2:344|347)(0)|(2:349|351)|(2:353|355)|(2:357|359)|360|399|361|364|(0)|367|401|368|431|369|(0)|378|379) */
        /* JADX WARN: Can't wrap try/catch for region: R(6:(6:443|143|144|411|145|(16:(11:148|435|149|150|437|151|(2:(3:157|(3:476|159|160)(1:477)|153)|475)|273|(6:276|441|277|(4:423|279|280|(4:455|291|292|(4:397|298|299|(7:409|305|306|(2:429|312)|318|321|473)(4:(0)|318|321|473))(1:(0)(0)))(1:(0)(0)))(1:(0)(0))|289|274)|471|(24:323|(1:332)(1:330)|331|333|(20:335|(2:337|(0))|342|(1:347)(1:346)|(1:351)|(1:355)|(1:359)|360|399|361|364|(1:366)|367|401|368|431|369|(1:377)|378|379)(1:340)|341|342|(2:344|347)(0)|(2:349|351)|(2:353|355)|(2:357|359)|360|399|361|364|(0)|367|401|368|431|369|(0)|378|379)(2:380|381))(1:168)|165|(20:170|427|171|172|447|173|174|(3:176|(4:459|181|(3:480|183|184)(1:481)|177)|479)|187|(17:195|425|196|197|445|198|199|(3:201|(4:457|206|(2:484|208)(1:485)|202)|483)|211|(12:219|220|451|221|222|(3:224|(3:229|(2:488|231)(1:489)|225)|487)|232|(6:238|239|453|240|241|(8:243|(3:248|(3:492|250|251)(1:493)|244)|491|252|255|392|265|266)(5:252|255|392|265|266))(0)|273|(1:274)|471|(0)(0))(1:235)|236|232|(0)(0)|273|(1:274)|471|(0)(0))(1:216)|217|211|(0)(0)|236|232|(0)(0)|273|(1:274)|471|(0)(0))(1:192)|193|187|(0)(0)|217|211|(0)(0)|236|232|(0)(0)|273|(1:274)|471|(0)(0))(1:256))(1:263)|257|264|392|265|266) */
        /* JADX WARN: Code restructure failed: missing block: B:267:0x062a, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00fb, code lost:
        
            r36 = r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00fd, code lost:
        
            r2 = new java.io.FileOutputStream(p085.C3069.f9236 + net.lingala.zip4j.util.InternalZipConstants.ZIP_FILE_SEPARATOR + r11);
            r1 = new byte[net.lingala.zip4j.util.InternalZipConstants.UFT8_NAMES_FLAG];
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0118, code lost:
        
            r4 = r10.read(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x011c, code lost:
        
            r37 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x011f, code lost:
        
            if (r4 == (-1)) goto L496;
         */
        /* JADX WARN: Code restructure failed: missing block: B:371:0x08d1, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:373:0x08d3, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:374:0x08d4, code lost:
        
            r8 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:375:0x08d5, code lost:
        
            r0.printStackTrace();
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0122, code lost:
        
            r2.write(r1, 0, r4);
            r6 = r37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x012d, code lost:
        
            r4 = new java.lang.StringBuilder();
            r6 = p085.C3069.f9236;
            r4.append(r6);
            r4.append(net.lingala.zip4j.util.InternalZipConstants.ZIP_FILE_SEPARATOR);
            r4.append(r11);
            r4 = r4.toString();
            r1 = new java.io.File(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0146, code lost:
        
            r10.closeEntry();
            r2.close();
            r2 = r2;
            r34 = r34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x014d, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x014e, code lost:
        
            r2 = r0;
            r10 = r10;
            r34 = r34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0150, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:129:0x03e0  */
        /* JADX WARN: Removed duplicated region for block: B:132:0x03e9  */
        /* JADX WARN: Removed duplicated region for block: B:195:0x051a  */
        /* JADX WARN: Removed duplicated region for block: B:216:0x054f  */
        /* JADX WARN: Removed duplicated region for block: B:219:0x055a A[Catch: Exception -> 0x0541, TRY_LEAVE, TryCatch #42 {Exception -> 0x0541, blocks: (B:206:0x0533, B:208:0x053a, B:219:0x055a, B:229:0x0573, B:231:0x057a, B:238:0x0591, B:248:0x05aa, B:250:0x05b1), top: B:457:0x0533 }] */
        /* JADX WARN: Removed duplicated region for block: B:235:0x058a  */
        /* JADX WARN: Removed duplicated region for block: B:238:0x0591 A[Catch: Exception -> 0x0541, TRY_LEAVE, TryCatch #42 {Exception -> 0x0541, blocks: (B:206:0x0533, B:208:0x053a, B:219:0x055a, B:229:0x0573, B:231:0x057a, B:238:0x0591, B:248:0x05aa, B:250:0x05b1), top: B:457:0x0533 }] */
        /* JADX WARN: Removed duplicated region for block: B:252:0x05c0 A[PHI: r27
  0x05c0: PHI (r27v4 java.lang.String) = (r27v2 java.lang.String), (r27v7 java.lang.String), (r27v7 java.lang.String), (r27v7 java.lang.String) binds: [B:237:0x058f, B:242:0x05a0, B:490:0x05c0, B:491:0x05c0] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:276:0x06aa  */
        /* JADX WARN: Removed duplicated region for block: B:297:0x06e6 A[PHI: r10
  0x06e6: PHI (r10v14 java.lang.String) = (r10v6 java.lang.String), (r10v13 java.lang.String) binds: [B:290:0x06d8, B:292:0x06de] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:304:0x06f4 A[PHI: r1
  0x06f4: PHI (r1v28 java.lang.String) = (r1v5 java.lang.String), (r1v27 java.lang.String) binds: [B:297:0x06e6, B:299:0x06ec] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:311:0x0702 A[PHI: r8
  0x0702: PHI (r8v36 java.lang.String) = (r8v14 java.lang.String), (r8v35 java.lang.String) binds: [B:304:0x06f4, B:306:0x06fa] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:323:0x071c  */
        /* JADX WARN: Removed duplicated region for block: B:347:0x078a  */
        /* JADX WARN: Removed duplicated region for block: B:366:0x088c  */
        /* JADX WARN: Removed duplicated region for block: B:377:0x08da  */
        /* JADX WARN: Removed duplicated region for block: B:380:0x092f  */
        /* JADX WARN: Removed duplicated region for block: B:386:0x094e  */
        /* JADX WARN: Removed duplicated region for block: B:397:0x06e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:409:0x06f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:429:0x0704 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:455:0x06da A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0259 A[Catch: Exception -> 0x02a1, TryCatch #16 {Exception -> 0x02a1, blocks: (B:80:0x0253, B:82:0x0259, B:84:0x0266, B:87:0x0274, B:88:0x0279, B:90:0x027d, B:92:0x0283, B:94:0x0295, B:103:0x02b4, B:106:0x0394, B:109:0x039f, B:99:0x02a4, B:101:0x02ac, B:105:0x0389), top: B:417:0x0253 }] */
        /* JADX WARN: Type inference failed for: r0v144 */
        /* JADX WARN: Type inference failed for: r0v145 */
        /* JADX WARN: Type inference failed for: r0v33, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r10v15 */
        /* JADX WARN: Type inference failed for: r10v19 */
        /* JADX WARN: Type inference failed for: r10v20 */
        /* JADX WARN: Type inference failed for: r10v21 */
        /* JADX WARN: Type inference failed for: r10v22 */
        /* JADX WARN: Type inference failed for: r10v25 */
        /* JADX WARN: Type inference failed for: r10v26 */
        /* JADX WARN: Type inference failed for: r10v27 */
        /* JADX WARN: Type inference failed for: r10v28 */
        /* JADX WARN: Type inference failed for: r10v29 */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v31 */
        /* JADX WARN: Type inference failed for: r10v32 */
        /* JADX WARN: Type inference failed for: r10v33, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v38 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v40 */
        /* JADX WARN: Type inference failed for: r10v46 */
        /* JADX WARN: Type inference failed for: r10v47 */
        /* JADX WARN: Type inference failed for: r10v48 */
        /* JADX WARN: Type inference failed for: r10v49 */
        /* JADX WARN: Type inference failed for: r10v50, types: [java.io.InputStream, java.util.zip.ZipInputStream] */
        /* JADX WARN: Type inference failed for: r10v51 */
        /* JADX WARN: Type inference failed for: r10v52 */
        /* JADX WARN: Type inference failed for: r10v53 */
        /* JADX WARN: Type inference failed for: r10v54 */
        /* JADX WARN: Type inference failed for: r10v55 */
        /* JADX WARN: Type inference failed for: r10v56 */
        /* JADX WARN: Type inference failed for: r10v57 */
        /* JADX WARN: Type inference failed for: r10v58 */
        /* JADX WARN: Type inference failed for: r10v59 */
        /* JADX WARN: Type inference failed for: r10v60 */
        /* JADX WARN: Type inference failed for: r10v61 */
        /* JADX WARN: Type inference failed for: r10v62 */
        /* JADX WARN: Type inference failed for: r10v63 */
        /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r15v38 */
        /* JADX WARN: Type inference failed for: r15v6 */
        /* JADX WARN: Type inference failed for: r33v0 */
        /* JADX WARN: Type inference failed for: r33v1 */
        /* JADX WARN: Type inference failed for: r33v2 */
        /* JADX WARN: Type inference failed for: r33v21 */
        /* JADX WARN: Type inference failed for: r33v23 */
        /* JADX WARN: Type inference failed for: r33v24 */
        /* JADX WARN: Type inference failed for: r33v25 */
        /* JADX WARN: Type inference failed for: r33v26 */
        /* JADX WARN: Type inference failed for: r33v27 */
        /* JADX WARN: Type inference failed for: r33v28 */
        /* JADX WARN: Type inference failed for: r33v29 */
        /* JADX WARN: Type inference failed for: r33v3 */
        /* JADX WARN: Type inference failed for: r33v30 */
        /* JADX WARN: Type inference failed for: r33v7, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r33v9 */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14 */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v20 */
        /* JADX WARN: Type inference failed for: r3v21 */
        /* JADX WARN: Type inference failed for: r3v3, types: [ʽﹳ.ʻ] */
        /* JADX WARN: Type inference failed for: r3v7, types: [org.xmlpull.v1.XmlSerializer] */
        /* JADX WARN: Type inference failed for: r3v8 */
        /* JADX WARN: Type inference failed for: r3v9 */
        /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r7v14 */
        /* JADX WARN: Type inference failed for: r8v74, types: [java.lang.String] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 2402
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p085.C3069.RunnableC3140.run():void");
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˊ, reason: contains not printable characters */
    class RunnableC3146 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Runnable f9509;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˊ$ʻ, reason: contains not printable characters */
        class RunnableC3147 implements Runnable {
            RunnableC3147() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8120(11);
                C3854 c3854 = C3069.f9261;
                if (c3854 != null) {
                    c3854.m8396(true);
                    C3069.f9261.m8397(C2604.m7144(R.string.wait));
                }
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˊ$ʼ, reason: contains not printable characters */
        class RunnableC3148 implements Runnable {
            RunnableC3148() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
            }
        }

        RunnableC3146(Runnable runnable) {
            this.f9509 = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8114(new RunnableC3147());
            try {
                this.f9509.run();
            } catch (Exception e) {
                e.printStackTrace();
            }
            C3069.m8114(new RunnableC3148());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˋ, reason: contains not printable characters */
    class RunnableC3149 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˋ$ʻ, reason: contains not printable characters */
        class C3150 implements CompoundButton.OnCheckedChangeListener {
            C3150() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    C3069.m8088().edit().putBoolean("warning_supersu", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("warning_supersu", true).commit();
                }
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˋ$ʼ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3151 implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˋ$ʼ$ʻ, reason: contains not printable characters */
            class RunnableC3152 implements Runnable {
                RunnableC3152() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    String strM7059;
                    try {
                        strM7059 = C2604.m7059("eu.chainfire.supersu");
                    } catch (PackageManager.NameNotFoundException unused) {
                        strM7059 = "none";
                    } catch (Exception e) {
                        e.printStackTrace();
                        strM7059 = "none";
                    }
                    new C2604("supersu").m7366(C3069.f9269 + C1658.class.getName() + " " + strM7059);
                }
            }

            DialogInterfaceOnClickListenerC3151() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                new Thread(new RunnableC3152()).start();
            }
        }

        RunnableC3149() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!C3069.m8088().getBoolean("warning_supersu", true)) {
                Toast.makeText(C3069.m8089(), C2604.m7144(R.string.warning_superSu_mount_name_space_separation), 1).show();
                return;
            }
            C2604.m7278(C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_superSu_mount_name_space_separation) + "\n" + C2604.m7144(R.string.warning_superSu_mount_name_space_separation_2), C2604.m7144(R.string.warning_superSu_mount_name_space_separation_3), new C3150(), false, new DialogInterfaceOnClickListenerC3151(), null, null, false);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˎ, reason: contains not printable characters */
    class ViewOnClickListenerC3153 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˎ$ʻ, reason: contains not printable characters */
        class RunnableC3154 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˎ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3155 implements Runnable {
                RunnableC3155() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.f9237.m8283();
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˎ$ʻ$ʼ, reason: contains not printable characters */
            class RunnableC3156 implements Runnable {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ C3591 f9519;

                RunnableC3156(C3591 c3591) {
                    this.f9519 = c3591;
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7147(R.string.warning_for_get_apk, this.f9519.f10071));
                }
            }

            RunnableC3154() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String str;
                if (C3069.f9311.size() == 0) {
                    if (C3069.f9237 != null) {
                        C3069.m8114(new RunnableC3155());
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                String str2 = C3069.f9268 ? "pm install -r -s -i com.android.vending " : "pm install -r -s ";
                ArrayList<C3591> arrayList2 = new ArrayList(C3069.f9311);
                C3069.f9311.clear();
                try {
                    for (C3591 c3591 : arrayList2) {
                        if (C2604.m7189(c3591.f10070)) {
                            C3069.m8114(new RunnableC3156(c3591));
                        } else {
                            try {
                                str = C3069.m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                                try {
                                    C2604.m7242("chmod 644 " + str);
                                    C3069.m8102("Start move to sdcard" + str);
                                } catch (Exception unused) {
                                }
                            } catch (Exception unused2) {
                                str = "";
                            }
                            if (!str.equals("")) {
                                arrayList.add(str2 + str);
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (arrayList.size() > 0) {
                    String[] strArr = new String[arrayList.size()];
                    arrayList.toArray(strArr);
                    if (C3069.f9268) {
                        new C2604("").m7366(strArr);
                    } else {
                        C2604.m7258(strArr);
                    }
                }
                C3069.m8112();
            }
        }

        ViewOnClickListenerC3153() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3069.m8116(new RunnableC3154());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˏ, reason: contains not printable characters */
    class ViewOnClickListenerC3157 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˏ$ʻ, reason: contains not printable characters */
        class RunnableC3158 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˏ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3159 implements Runnable {
                RunnableC3159() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.f9237.m8283();
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˏ$ʻ$ʼ, reason: contains not printable characters */
            class RunnableC3160 implements Runnable {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ C3591 f9524;

                RunnableC3160(C3591 c3591) {
                    this.f9524 = c3591;
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7147(R.string.warning_for_get_apk, this.f9524.f10071));
                }
            }

            RunnableC3158() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String str;
                if (C3069.f9311.size() == 0) {
                    if (C3069.f9237 != null) {
                        C3069.m8114(new RunnableC3159());
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                String str2 = C3069.f9268 ? "pm install -r -f -i com.android.vending " : "pm install -r -f ";
                ArrayList<C3591> arrayList2 = new ArrayList(C3069.f9311);
                C3069.f9311.clear();
                for (C3591 c3591 : arrayList2) {
                    if (C2604.m7189(c3591.f10070)) {
                        C3069.m8114(new RunnableC3160(c3591));
                    } else {
                        try {
                            str = C3069.m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                            try {
                                C2604.m7242("chmod 644 " + str);
                                C3069.m8102("Start move to internal " + str);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            str = "";
                        }
                        if (!str.equals("")) {
                            arrayList.add(str2 + str);
                        }
                    }
                }
                if (arrayList.size() > 0) {
                    String[] strArr = new String[arrayList.size()];
                    arrayList.toArray(strArr);
                    if (C3069.f9268) {
                        new C2604("").m7366(strArr);
                    } else {
                        C2604.m7258(strArr);
                    }
                }
                C3069.m8112();
            }
        }

        ViewOnClickListenerC3157() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3069.m8116(new RunnableC3158());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˑ, reason: contains not printable characters */
    class ViewOnClickListenerC3161 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˑ$ʻ, reason: contains not printable characters */
        class RunnableC3162 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼˑ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3163 implements Runnable {
                RunnableC3163() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.f9237.m8283();
                }
            }

            RunnableC3162() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.f9311.size() == 0) {
                    if (C3069.f9237 != null) {
                        C3069.m8114(new RunnableC3163());
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList(C3069.f9311);
                C3069.f9311.clear();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add("pm disable " + ((C3591) it.next()).f10070);
                }
                if (arrayList.size() > 0) {
                    String[] strArr = new String[arrayList.size()];
                    arrayList.toArray(strArr);
                    if (C3069.f9268) {
                        new C2604("").m7366(strArr);
                    } else {
                        C2604.m7258(strArr);
                    }
                }
                C3069.m8112();
            }
        }

        ViewOnClickListenerC3161() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3069.m8116(new RunnableC3162());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼי, reason: contains not printable characters */
    class ViewOnClickListenerC3164 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼי$ʻ, reason: contains not printable characters */
        class RunnableC3165 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼי$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3166 implements Runnable {
                RunnableC3166() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.f9237.m8283();
                }
            }

            RunnableC3165() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.f9311.size() == 0) {
                    if (C3069.f9237 != null) {
                        C3069.m8114(new RunnableC3166());
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList(C3069.f9311);
                C3069.f9311.clear();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add("pm enable " + ((C3591) it.next()).f10070);
                }
                if (arrayList.size() > 0) {
                    String[] strArr = new String[arrayList.size()];
                    arrayList.toArray(strArr);
                    if (C3069.f9268) {
                        new C2604("").m7366(strArr);
                    } else {
                        C2604.m7258(strArr);
                    }
                }
                C3069.m8112();
            }
        }

        ViewOnClickListenerC3164() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3069.m8116(new RunnableC3165());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼـ, reason: contains not printable characters */
    class ViewOnClickListenerC3167 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼـ$ʻ, reason: contains not printable characters */
        class RunnableC3168 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼـ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3169 implements Runnable {
                RunnableC3169() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.f9237.m8283();
                }
            }

            RunnableC3168() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.f9311.size() == 0) {
                    if (C3069.f9237 != null) {
                        C3069.m8114(new RunnableC3169());
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList<C3591> arrayList2 = new ArrayList(C3069.f9311);
                C3069.f9311.clear();
                for (C3591 c3591 : arrayList2) {
                    C3069.m8102("Uninstall");
                    arrayList.add("pm uninstall " + c3591.f10070);
                }
                if (arrayList.size() > 0) {
                    String[] strArr = new String[arrayList.size()];
                    arrayList.toArray(strArr);
                    if (C3069.f9268) {
                        new C2604("").m7366(strArr);
                    } else {
                        C2604.m7258(strArr);
                    }
                }
                C3069.m8112();
            }
        }

        ViewOnClickListenerC3167() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3069.m8116(new RunnableC3168());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼٴ, reason: contains not printable characters */
    class ViewOnClickListenerC3170 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼٴ$ʻ, reason: contains not printable characters */
        class RunnableC3171 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼٴ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3172 implements Runnable {
                RunnableC3172() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.f9237.m8283();
                }
            }

            RunnableC3171() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.f9311.size() == 0) {
                    if (C3069.f9237 != null) {
                        C3069.m8114(new RunnableC3172());
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList<C3591> arrayList2 = new ArrayList(C3069.f9311);
                C3069.f9311.clear();
                for (C3591 c3591 : arrayList2) {
                    C3069.m8102("Block Internet");
                    arrayList.add("pm revoke " + c3591.f10070 + "/android.permission.INTERNET");
                }
                if (arrayList.size() > 0) {
                    String[] strArr = new String[arrayList.size()];
                    arrayList.toArray(strArr);
                    if (C3069.f9268) {
                        new C2604("").m7366(strArr);
                    } else {
                        C2604.m7258(strArr);
                    }
                }
                C3069.m8112();
            }
        }

        ViewOnClickListenerC3170() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3069.m8116(new RunnableC3171());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼᐧ, reason: contains not printable characters */
    class ViewOnClickListenerC3173 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼᐧ$ʻ, reason: contains not printable characters */
        class RunnableC3174 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼᐧ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3175 implements Runnable {
                RunnableC3175() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.f9237.m8283();
                }
            }

            RunnableC3174() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.f9311.size() == 0) {
                    if (C3069.f9237 != null) {
                        C3069.m8114(new RunnableC3175());
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList<C3591> arrayList2 = new ArrayList(C3069.f9311);
                C3069.f9311.clear();
                for (C3591 c3591 : arrayList2) {
                    C3069.m8102("Unblock Internet");
                    arrayList.add("pm grant " + c3591.f10070 + "/android.permission.INTERNET");
                }
                if (arrayList.size() > 0) {
                    String[] strArr = new String[arrayList.size()];
                    arrayList.toArray(strArr);
                    if (C3069.f9268) {
                        new C2604("").m7366(strArr);
                    } else {
                        C2604.m7258(strArr);
                    }
                }
                C3069.m8112();
            }
        }

        ViewOnClickListenerC3173() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3069.m8116(new RunnableC3174());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼᴵ, reason: contains not printable characters */
    class ViewOnClickListenerC3176 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼᴵ$ʻ, reason: contains not printable characters */
        class RunnableC3177 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼᴵ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3178 implements Runnable {
                RunnableC3178() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.f9237.m8283();
                }
            }

            RunnableC3177() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.f9311.size() == 0) {
                    if (C3069.f9237 != null) {
                        C3069.m8114(new RunnableC3178());
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList(C3069.f9311);
                C3069.f9311.clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C3069.m8102("Integrate update for " + ((C3591) it.next()).f10070);
                }
                C3069.m8101(arrayList, false, false, true);
                C3069.m8112();
            }
        }

        ViewOnClickListenerC3176() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            new Thread(new RunnableC3177()).start();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼᵎ, reason: contains not printable characters */
    class ViewOnClickListenerC3179 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼᵎ$ʻ, reason: contains not printable characters */
        class RunnableC3180 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼᵎ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3181 implements Runnable {
                RunnableC3181() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.f9237.m8283();
                }
            }

            RunnableC3180() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.f9311.size() == 0) {
                    if (C3069.f9237 != null) {
                        C3069.m8114(new RunnableC3181());
                        return;
                    }
                    return;
                }
                ArrayList<C3591> arrayList = new ArrayList(C3069.f9311);
                C3069.f9311.clear();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.context_result_backup_settings) + "\n", "#FFCCCCCC", ""));
                for (C3591 c3591 : arrayList) {
                    C3069.m8102("Backup App Settings for " + c3591.f10070);
                    if (C3069.this.m8132(c3591, false)) {
                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + c3591.f10071 + " - ", "#FFCCCCCC", ""));
                        spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.success), "#CC00FF00", ""));
                    } else {
                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + c3591.f10071 + " - ", "#FFCCCCCC", ""));
                        spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.failed), "#CCFF0000", ""));
                    }
                }
                C3069.m8121(C2604.m7144(R.string.information), spannableStringBuilder);
                C3069.m8112();
            }
        }

        ViewOnClickListenerC3179() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3069.m8116(new RunnableC3180());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼᵔ, reason: contains not printable characters */
    class ViewOnClickListenerC3182 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼᵔ$ʻ, reason: contains not printable characters */
        class RunnableC3183 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼᵔ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3184 implements Runnable {
                RunnableC3184() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.f9237.m8283();
                }
            }

            RunnableC3183() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.f9311.size() == 0) {
                    if (C3069.f9237 != null) {
                        C3069.m8114(new RunnableC3184());
                        return;
                    }
                    return;
                }
                ArrayList<C3591> arrayList = new ArrayList(C3069.f9311);
                C3069.f9311.clear();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.context_result_backup_apks) + "\n", "#FFCCCCCC", ""));
                for (C3591 c3591 : arrayList) {
                    C3069.m8102("Backup Apk for " + c3591.f10070);
                    if (new File(C3069.m8079(c3591, false)).exists()) {
                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + c3591.f10071 + " - ", "#FFCCCCCC", ""));
                        spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.success), "#CC00FF00", ""));
                    } else {
                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + c3591.f10071 + " - ", "#FFCCCCCC", ""));
                        spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.failed), "#CCFF0000", ""));
                    }
                }
                C3069.m8121(C2604.m7144(R.string.information), spannableStringBuilder);
                C3069.m8112();
            }
        }

        ViewOnClickListenerC3182() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3069.m8116(new RunnableC3183());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼᵢ, reason: contains not printable characters */
    class RunnableC3185 implements Runnable {
        RunnableC3185() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.f9312 = false;
            C3069.f9311.clear();
            C3069.f9302 = 0;
            TextView textView = (TextView) C3069.f9244.findViewById(R.id.line_hide_horisontal);
            TextView textView2 = (TextView) C3069.f9244.findViewById(R.id.line_hide_vertical);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            ((TextView) C3069.f9244.findViewById(R.id.title_list)).setVisibility(8);
            ((Button) C3069.f9244.findViewById(R.id.title_button)).setVisibility(8);
            if (C3069.f9237 != null) {
                C3069.m8117(true);
            }
            C3069.m8111(11);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼⁱ, reason: contains not printable characters */
    class RunnableC3186 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Uri f9550;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f9551;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼⁱ$ʻ, reason: contains not printable characters */
        class RunnableC3187 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ String f9553;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼⁱ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3188 implements Runnable {
                RunnableC3188() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        File file = new File(C2604.m7143() + RunnableC3187.this.f9553);
                        if (file.exists()) {
                            if (file.getName().toLowerCase().endsWith("lpzip")) {
                                C3069.m8102("Downloaded file:" + file.getName());
                                C3069.this.m8184(file, true);
                            }
                            if (C2604.m7168(file.getName())) {
                                C3069.m8102("Downloaded file:" + file.getName());
                                if (C3069.f9284 >= 21) {
                                    C3651.m8347(file);
                                } else {
                                    C2604.m7280(C3069.f9230.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.installer_not_support_by_firmware));
                                }
                            }
                            if (file.getName().toLowerCase().endsWith(".apk")) {
                                C3069.m8102("Downloaded file:" + file.getName());
                                C3651.m8347(file);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            RunnableC3187(String str) {
                this.f9553 = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8116(new RunnableC3188());
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼⁱ$ʼ, reason: contains not printable characters */
        class RunnableC3189 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ String f9556;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼⁱ$ʼ$ʻ, reason: contains not printable characters */
            class RunnableC3190 implements Runnable {
                RunnableC3190() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        File file = new File(C2604.m7143() + RunnableC3189.this.f9556);
                        if (file.exists()) {
                            if (file.getName().toLowerCase().endsWith("lpzip")) {
                                C3069.m8102("Downloaded file:" + file.getName());
                                C3069.this.m8184(file, true);
                            }
                            if (C2604.m7168(file.getName())) {
                                C3069.m8102("Downloaded file:" + file.getName());
                                if (C3069.f9284 < 21) {
                                    C2604.m7280(C3069.f9230.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.installer_not_support_by_firmware));
                                } else if (C2604.m7047(file) != null) {
                                    C3651.m8347(file);
                                } else {
                                    C2604.m7280(C3069.f9230.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.installer_error_bad_apks_file));
                                }
                            }
                            if (file.getName().toLowerCase().endsWith(".apk")) {
                                C3069.m8102("Downloaded file:" + file.getName());
                                C3651.m8347(file);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            RunnableC3189(String str) {
                this.f9556 = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8102(this.f9556);
                C3069.m8116(new RunnableC3190());
            }
        }

        RunnableC3186(Uri uri, String str) {
            this.f9550 = uri;
            this.f9551 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            URL url;
            if (this.f9550.toString().startsWith("http://") || this.f9550.toString().startsWith("https://")) {
                try {
                    url = new URL(this.f9550.toString());
                } catch (MalformedURLException e) {
                    e.printStackTrace();
                    url = null;
                }
                String strM7073 = C2604.m7073(url.getPath());
                C3069.m8102("file name from world:" + strM7073);
                if (strM7073.toLowerCase().endsWith("lpzip") || C2604.m7168(strM7073) || strM7073.toLowerCase().endsWith(".apk")) {
                    C3069.this.m8170(this.f9550.toString(), strM7073, new RunnableC3187(strM7073), new RunnableC3189(strM7073));
                    return;
                }
                return;
            }
            File file = new File(C2604.m7076(C3069.this.mo1909(), this.f9550, this.f9551));
            C3069.m8102("file name from world:" + file.getAbsolutePath());
            if (file.getAbsolutePath().toLowerCase().endsWith("lpzip")) {
                try {
                    C3069.this.m8184(file, false);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            if (C2604.m7168(file.getAbsolutePath())) {
                try {
                    if (C3069.f9284 < 21) {
                        C2604.m7280(C3069.f9230.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.installer_not_support_by_firmware));
                    } else if (C2604.m7047(file) != null) {
                        C3651.m8347(file);
                    } else {
                        C2604.m7280(C3069.f9230.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.installer_error_bad_apks_file));
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
            if (file.getAbsolutePath().toLowerCase().endsWith(".apk")) {
                try {
                    C3651.m8347(file);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼﹳ, reason: contains not printable characters */
    class RunnableC3191 implements Runnable {
        RunnableC3191() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                List<ResolveInfo> listQueryIntentActivities = C3069.m8089().getPackageManager().queryIntentActivities(new Intent("com.google.android.gms.settings.VERIFY_APPS_SETTINGS"), 66048);
                if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
                    return;
                }
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    int componentEnabledSetting = C3069.m8089().getPackageManager().getComponentEnabledSetting(new ComponentName(listQueryIntentActivities.get(0).activityInfo.packageName, listQueryIntentActivities.get(0).activityInfo.name));
                    if (componentEnabledSetting == 1 || componentEnabledSetting == 0) {
                        new C2604("").m7366("pm disable " + resolveInfo.activityInfo.packageName + InternalZipConstants.ZIP_FILE_SEPARATOR + resolveInfo.activityInfo.name);
                    } else {
                        new C2604("").m7366("pm enable " + resolveInfo.activityInfo.packageName + InternalZipConstants.ZIP_FILE_SEPARATOR + resolveInfo.activityInfo.name);
                    }
                }
            } catch (SecurityException unused) {
                C3069.m8102("Security exception occurred");
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼﹶ, reason: contains not printable characters */
    class RunnableC3192 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ File f9559;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean f9560;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼﹶ$ʻ, reason: contains not printable characters */
        class RunnableC3193 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ String f9562;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ PackageInfo f9563;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            final /* synthetic */ File f9564;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼﹶ$ʻ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3194 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3194() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    C3069.m8128(new C3033(C3069.m8089(), RunnableC3193.this.f9564, false), false);
                }
            }

            RunnableC3193(String str, PackageInfo packageInfo, File file) {
                this.f9562 = str;
                this.f9563 = packageInfo;
                this.f9564 = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7276(C2604.m7144(R.string.warning), C2604.m7147(R.string.warning_for_unstall_apk_from_import_file, this.f9562, "" + this.f9563.versionName, "" + this.f9563.versionCode), new DialogInterfaceOnClickListenerC3194(), null, null);
            }
        }

        RunnableC3192(File file, boolean z) {
            this.f9559 = file;
            this.f9560 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            File[] fileArrListFiles;
            try {
                C3069.m8102("5");
                ZipFile zipFile = new ZipFile(this.f9559);
                try {
                    new C2604("").m7345(new File(C3069.f9236 + "/tmp/"));
                } catch (IOException e) {
                    e.printStackTrace();
                }
                String str = C3069.f9236 + "/tmp/";
                zipFile.extractAll(str);
                if (new File(str).exists() && (fileArrListFiles = new File(str).listFiles()) != null && fileArrListFiles.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (File file : fileArrListFiles) {
                        if (C2604.m7072(file.getName()).toLowerCase().equals("apk")) {
                            PackageInfo packageInfoM7039 = C2604.m7039(file.getAbsolutePath(), 1);
                            String strM7038 = C2604.m7038(file.getAbsolutePath());
                            if (strM7038 != null && packageInfoM7039 != null) {
                                String str2 = C3069.f9219;
                                C3069.m8114(new RunnableC3193(strM7038, packageInfoM7039, file));
                            }
                        } else {
                            file.renameTo(new File(C3069.f9236 + "/CustomPatches/" + file.getName()));
                            arrayList.add(file.getName());
                        }
                    }
                    if (arrayList.size() > 0) {
                        Iterator it = arrayList.iterator();
                        String str3 = "\n";
                        while (it.hasNext()) {
                            str3 = str3 + ((String) it.next()) + "\n";
                        }
                        C3069.m8122(C2604.m7144(R.string.well_done), C2604.m7144(R.string.lp_import_custom_patches) + str3);
                        C3069.f9242 = true;
                        C3069.m8109(false);
                    }
                }
            } catch (ZipException e2) {
                e2.printStackTrace();
                C3069.m8122(C2604.m7144(R.string.error), C2604.m7144(R.string.error_import_custom_patch));
            } catch (Exception e3) {
                e3.printStackTrace();
                C3069.m8122(C2604.m7144(R.string.error), C2604.m7144(R.string.unknown_error));
            }
            if (this.f9560) {
                this.f9559.delete();
            }
            C3069.f9267 = "";
            if (new File(C3069.f9236 + "/tmp2/").exists()) {
                try {
                    new C2604("").m7345(new File(C3069.f9236 + "/tmp2"));
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʼﾞ, reason: contains not printable characters */
    class RunnableC3195 implements Runnable {
        RunnableC3195() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3857 c3857 = C3069.f9262;
            if (c3857 == null || !c3857.m8401()) {
                return;
            }
            C3069.f9262.m8406(C2604.m7144(R.string.patch_step1));
            C3069.f9262.m8407(6);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽ, reason: contains not printable characters */
    class RunnableC3196 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽ$ʻ, reason: contains not printable characters */
        class RunnableC3197 implements Runnable {
            RunnableC3197() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069 c3069 = C3069.this;
                c3069.m8123(c3069.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.no_space_in_data_all));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽ$ʼ, reason: contains not printable characters */
        class RunnableC3198 implements Runnable {
            RunnableC3198() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069 c3069 = C3069.this;
                c3069.m8123(c3069.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.no_space_in_system_all));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽ$ʽ, reason: contains not printable characters */
        class RunnableC3199 implements Runnable {
            RunnableC3199() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(C3069.m8089(), C2604.m7144(R.string.hosts_updated), 1).show();
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽ$ʾ, reason: contains not printable characters */
        class RunnableC3200 implements Runnable {
            RunnableC3200() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069 c3069 = C3069.this;
                c3069.m8123(c3069.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.error_out_of_memory));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽ$ʿ, reason: contains not printable characters */
        class RunnableC3201 implements Runnable {
            RunnableC3201() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.unknown_error));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽ$ˆ, reason: contains not printable characters */
        class RunnableC3202 implements Runnable {
            RunnableC3202() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(C3069.m8089(), C2604.m7144(R.string.hosts_not_found_changes), 1).show();
                C3069.m8111(11);
            }
        }

        RunnableC3196() {
        }

        @Override // java.lang.Runnable
        public void run() {
            File file = new File(C3069.m8089().getDir("tmp", 0) + "/hosts.txt");
            String strM7366 = new C2604("").m7366(C3069.f9269 + C1619.class.getName() + " /system/etc/hosts " + file.getAbsolutePath() + " " + C3069.f9235);
            C3069.m8102(strM7366);
            if (strM7366.contains("no_space_to_data")) {
                C3069.m8114(new RunnableC3197());
            }
            if (strM7366.contains("no_space_to_system")) {
                C3069.m8114(new RunnableC3198());
            }
            if (strM7366.contains("host updated!")) {
                C3069.m8114(new RunnableC3199());
            }
            if (strM7366.contains("out.of.memory")) {
                C3069.m8114(new RunnableC3200());
            }
            if (strM7366.contains("unknown error")) {
                C3069.m8114(new RunnableC3201());
            }
            if (strM7366.contains("Changes remove from host")) {
                return;
            }
            C3069.m8114(new RunnableC3202());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽʻ, reason: contains not printable characters */
    class RunnableC3203 implements Runnable {
        RunnableC3203() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3857 c3857 = C3069.f9262;
            if (c3857 == null || !c3857.m8401()) {
                return;
            }
            C3069.f9262.m8406(C2604.m7144(R.string.patch_step7));
            C3069.f9262.m8407(7);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽʼ, reason: contains not printable characters */
    class RunnableC3204 implements Runnable {
        RunnableC3204() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.file_not_found));
            C3069.f9267 = "";
            C3069.m8111(23);
            C3069.m8130();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽʽ, reason: contains not printable characters */
    class RunnableC3205 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Integer f9574;

        RunnableC3205(Integer num) {
            this.f9574 = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3857 c3857 = C3069.f9263;
            if (c3857 == null || !c3857.m8401()) {
                return;
            }
            C3069.f9263.m8405(this.f9574.intValue() / 1024);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽʿ, reason: contains not printable characters */
    class RunnableC3207 implements Runnable {
        RunnableC3207() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8111(23);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˆ, reason: contains not printable characters */
    class RunnableC3208 implements Runnable {
        RunnableC3208() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.root_access_not_found));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˈ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3209 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC3209() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.this.mo1909().finish();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˉ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC3210 implements DialogInterface.OnCancelListener {
        DialogInterfaceOnCancelListenerC3210() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C3069.this.mo1909().finish();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˊ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3211 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String[] f9579;

        DialogInterfaceOnClickListenerC3211(String[] strArr) {
            this.f9579 = strArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.this.m8207(this.f9579, 555);
            for (String str : this.f9579) {
                C3069.m8102("ask:" + str);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˋ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC3212 implements DialogInterface.OnCancelListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String[] f9581;

        DialogInterfaceOnCancelListenerC3212(String[] strArr) {
            this.f9581 = strArr;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C3069.this.m8207(this.f9581, 555);
            for (String str : this.f9581) {
                C3069.m8102("ask:" + str);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˎ, reason: contains not printable characters */
    class RunnableC3213 implements Runnable {
        RunnableC3213() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(C3069.this.mo1909(), C2604.m7144(R.string.busybox_not_found), 1).show();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˏ, reason: contains not printable characters */
    class RunnableC3214 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9584;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ File f9585;

        RunnableC3214(String str, File file) {
            this.f9584 = str;
            this.f9585 = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2604.m7242("mkdir " + this.f9584);
            C2604.m7026(this.f9584);
            if (new C2604("").m7366("getenforce").toLowerCase().contains("enforcing")) {
                C3069.f9232 = "enforce";
            }
            C2604.m7250(this.f9585, C3069.f9235 + "%chelpus%" + C3069.f9284 + "%chelpus%" + C3069.f9231 + "%chelpus%" + C3069.f9232 + "%chelpus%" + C2604.m7338(C3069.f9280));
            StringBuilder sb = new StringBuilder();
            sb.append(this.f9584);
            sb.append(InternalZipConstants.ZIP_FILE_SEPARATOR);
            sb.append(C3069.f9343);
            C2604.m7026(sb.toString());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽי, reason: contains not printable characters */
    class C3224 extends ArrayList<Integer> {
        C3224() {
            add(Integer.valueOf(R.string.toolbar_switchers));
            add(Integer.valueOf(R.string.toolbar_system_utils));
            add(Integer.valueOf(R.string.toolbar_backups));
            add(Integer.valueOf(R.string.toolbar_rebuild));
            add(0);
            add(Integer.valueOf(R.string.settings));
            if (XposedUtils.isXposedEnabled()) {
                add(Integer.valueOf(R.string.xposed_settings));
            }
            if (C3069.f9268) {
                add(Integer.valueOf(R.string.manage_magisk_module_apps));
            }
            add(0);
            add(Integer.valueOf(R.string.menu_download_custom_patches));
            add(Integer.valueOf(R.string.update_lp));
            add(0);
            add(Integer.valueOf(R.string.context_menu_settings_show_last_added_custom_patches));
            add(Integer.valueOf(R.string.toolbar_refresh_apps));
            add(0);
            if (C3069.f9268) {
                add(Integer.valueOf(R.string.truble));
            }
            add(Integer.valueOf(R.string.share_lucky_patcher));
            if (!C3069.m8089().getApplicationInfo().loadLabel(C3069.m8092()).toString().startsWith("L") && C4391.m9788(C3069.m8089())) {
                add(Integer.valueOf(R.string.add_icon_to_desktop));
            }
            add(Integer.valueOf(R.string.import_settings));
            add(Integer.valueOf(R.string.export_settings));
            add(Integer.valueOf(R.string.help));
            add(Integer.valueOf(R.string.aboutmenu));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽـ, reason: contains not printable characters */
    class C3225 extends ArrayAdapter<Integer> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        ArrayAdapter<Integer> f9603;

        C3225(Context context, int i, List list) {
            super(context, i, list);
            this.f9603 = this;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            Integer num = (Integer) getItem(i);
            if (num.intValue() == 0) {
                return ((LayoutInflater) C3069.m8089().getSystemService("layout_inflater")).inflate(R.layout.razdelitel, viewGroup, false);
            }
            View viewInflate = ((LayoutInflater) C3069.m8089().getSystemService("layout_inflater")).inflate(R.layout.icon_context_menu, viewGroup, false);
            TextView textView = (TextView) viewInflate.findViewById(R.id.conttext);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.imgIcon);
            imageView.setImageDrawable(null);
            textView.setTextAppearance(getContext(), C3069.m8094());
            textView.setCompoundDrawablePadding((int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f));
            textView.setTextColor(-1);
            textView.setText(C2604.m7054(C2604.m7144(num.intValue()), "#A1C2F3", "bold"));
            switch (num.intValue()) {
                case R.string.aboutmenu /* 2131820578 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_info_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.add_icon_to_desktop /* 2131820582 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.baseline_install_desktop_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.context_menu_settings_show_last_added_custom_patches /* 2131820744 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_perm_device_information_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.export_settings /* 2131820987 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_settings_backup_restore_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.help /* 2131821046 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_help_outline_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.import_settings /* 2131821205 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_refresh_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.manage_magisk_module_apps /* 2131821329 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_settings_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.menu_download_custom_patches /* 2131821356 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_get_app_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.settings /* 2131821630 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_settings_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.share_lucky_patcher /* 2131821654 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_share_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.toolbar_backups /* 2131821740 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_settings_backup_restore_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.toolbar_rebuild /* 2131821742 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_extension_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.toolbar_refresh_apps /* 2131821743 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_refresh_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.toolbar_switchers /* 2131821744 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_toggle_on_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.toolbar_system_utils /* 2131821745 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_business_center_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.truble /* 2131821749 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_wb_sunny_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.update_lp /* 2131821763 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_get_app_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
                case R.string.xposed_settings /* 2131821810 */:
                    imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_settings_white_24));
                    imageView.setColorFilter(Color.parseColor("#A1C2F3"), PorterDuff.Mode.MULTIPLY);
                    break;
            }
            return viewInflate;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i) {
            return ((Integer) getItem(i)).intValue() != 0;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽٴ, reason: contains not printable characters */
    class C3226 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ MainActivity f9604;

        C3226(MainActivity mainActivity) {
            this.f9604 = mainActivity;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            Integer num = (Integer) adapterView.getAdapter().getItem(i);
            DrawerLayout drawerLayout = this.f9604.mDrawerLayout;
            if (drawerLayout != null) {
                drawerLayout.m1750();
            }
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                c3069.m8210(num.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽᐧ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3227 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC3227() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.this.m8201();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽᴵ, reason: contains not printable characters */
    class RunnableC3228 implements Runnable {
        RunnableC3228() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3069.f9268) {
                C3069.m8102("Enf: " + C2604.m7128());
                if (C2604.m7128().equals("enforce")) {
                    try {
                        new C2604("").m7366("setenforce 1");
                    } catch (Exception unused) {
                    }
                }
            }
            if (C3069.f9268) {
                C3069.m8086();
            }
            C3069.m8102("LuckyPatcher: EXIT!");
            C3069.this.mo1909().finish();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽᵎ, reason: contains not printable characters */
    class RunnableC3229 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9607;

        RunnableC3229(String str) {
            this.f9607 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(C3069.m8089(), this.f9607, 1).show();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽᵔ, reason: contains not printable characters */
    class RunnableC3230 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9608;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f9609;

        RunnableC3230(String str, String str2) {
            this.f9608 = str;
            this.f9609 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3006 c3006 = new C3006(C3069.f9230.mo1909());
            c3006.m8021(this.f9608);
            c3006.m8038(this.f9609);
            c3006.m8011(R.string.ok, null);
            try {
                C2604.m7268(c3006.m8006());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽᵢ, reason: contains not printable characters */
    class RunnableC3231 implements Runnable {
        RunnableC3231() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                new C2604().m7345(new File(C2604.m7143()));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽⁱ, reason: contains not printable characters */
    class RunnableC3232 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽⁱ$ʻ, reason: contains not printable characters */
        class RunnableC3233 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽⁱ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3234 implements Runnable {

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽⁱ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                class DialogInterfaceOnClickListenerC3235 implements DialogInterface.OnClickListener {

                    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                    final /* synthetic */ String f9614;

                    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽⁱ$ʻ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                    class RunnableC3236 implements Runnable {
                        RunnableC3236() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            String str = DialogInterfaceOnClickListenerC3235.this.f9614;
                            if (str == null || str.equals("")) {
                                return;
                            }
                            for (String str2 : DialogInterfaceOnClickListenerC3235.this.f9614.split(",")) {
                                C3069.m8102("emd for integrate update to /system:" + str2);
                                new C2604("").m7366("pm uninstall -k " + str2);
                            }
                            C3069.m8088().edit().putString("uninstall_after_reboot", "").commit();
                        }
                    }

                    DialogInterfaceOnClickListenerC3235(String str) {
                        this.f9614 = str;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        C3069.m8116(new RunnableC3236());
                    }
                }

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽⁱ$ʻ$ʻ$ʼ, reason: contains not printable characters */
                class RunnableC3237 implements Runnable {
                    RunnableC3237() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        Toast.makeText(C3069.this.mo1909(), C2604.m7144(R.string.error_app_installed_on_sdcard), 1).show();
                    }
                }

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽⁱ$ʻ$ʻ$ʽ, reason: contains not printable characters */
                class RunnableC3238 implements Runnable {
                    RunnableC3238() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        C3069.m8118(C3069.f9244);
                    }
                }

                RunnableC3234() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Handler handler;
                    File file = new File(C2604.m7058(App.getInstance()) + "/AndroidManifest.xml");
                    if (file.exists()) {
                        file.delete();
                    }
                    File file2 = new File(C2604.m7058(App.getInstance()) + "/classes.dex");
                    if (file2.exists()) {
                        file2.delete();
                    }
                    File file3 = new File(C2604.m7058(App.getInstance()) + "/classes.dex.apk");
                    if (file3.exists()) {
                        file3.delete();
                    }
                    if (C3069.f9273 == 0) {
                        C3069.f9273 = 2000;
                    }
                    String string = C3069.m8088().getString("uninstall_after_reboot", "");
                    if (string != null && !string.equals("")) {
                        C2604.m7279(C2604.m7144(R.string.integrate_updates_result), C2604.m7144(R.string.integrate_updates_result_message_not_finished), new DialogInterfaceOnClickListenerC3235(string), null, null);
                    }
                    if (C2604.m7183(C3069.m8089().getPackageName()) && (handler = C3069.f9297) != null) {
                        handler.post(new RunnableC3237());
                    }
                    SharedPreferences.Editor editorEdit = C3069.m8088().edit();
                    editorEdit.putBoolean("Update0", true);
                    editorEdit.commit();
                    C3069.this.m8223();
                    if (!C3069.m8088().getBoolean("first_run_ads_init", false)) {
                        C3069.m8088().edit().putBoolean("first_run_ads_init", true).commit();
                        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(C3069.m8089().getApplicationContext());
                        defaultSharedPreferences.edit().putString("IABConsent_SubjectToGDPR", "1").apply();
                        defaultSharedPreferences.edit().putString("IABConsent_ConsentString", "1").apply();
                    }
                    if (C3069.m8088().getBoolean("first_run_def_set_for_lp7", true)) {
                        C3069.m8088().edit().putBoolean("first_run_lvl_emulation", true).commit();
                        C3069.m8088().edit().putBoolean("first_run_fake_inapp_emulation", true).commit();
                        C3069.m8088().edit().putBoolean("first_run_def_set_for_lp7", false).commit();
                        C3069.m8088().edit().putBoolean("first_run_copy_custom_patches", true).commit();
                    } else {
                        C3069.this.m8162();
                    }
                    if (C3069.m8088().getBoolean("first_run_lvl_emulation_new", true)) {
                        C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), (Class<?>) LicensingService.class), 1, 1);
                        C3069.m8088().edit().putBoolean("first_run_lvl_emulation_new", false).commit();
                    }
                    if (C3069.m8088().getBoolean("first_run_ads_2026", true)) {
                        C3069.m8088().edit().putBoolean("remove_ads", true).commit();
                        C3069.m8088().edit().putBoolean("first_run_ads_2026", false).commit();
                    }
                    C3069.this.m8139(C3069.f9244.getIntent());
                    if (C3069.f9315) {
                        return;
                    }
                    try {
                        Timer timer = new Timer("UnusedOdexTimer");
                        C3477 c3477 = C3069.this.new C3477();
                        C3069.f9300 = c3477;
                        timer.schedule(c3477, 5000L);
                        Timer timer2 = new Timer("FirstRunTimer");
                        C3475 c3475 = C3069.this.new C3475();
                        C3069.f9301 = c3475;
                        timer2.schedule(c3475, 15000L);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    C3069.this.m8217();
                    if (C3069.f9268) {
                        C3069.this.m8245();
                    }
                    C3069.this.m8221();
                    if (C3069.f9268) {
                        C3069.this.m8222(true);
                    } else {
                        C3069.this.m8222(false);
                    }
                    if (!C3069.m8089().getPackageName().contains("installer") || C3069.f9330.booleanValue()) {
                        C3069.m8114(new RunnableC3238());
                    }
                    C3069.this.m8230();
                }
            }

            RunnableC3233() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Thread thread = new Thread(new RunnableC3234());
                thread.setPriority(10);
                thread.start();
            }
        }

        RunnableC3232() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8114(new RunnableC3233());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽﹳ, reason: contains not printable characters */
    class RunnableC3239 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9619;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ SpannableStringBuilder f9620;

        RunnableC3239(String str, SpannableStringBuilder spannableStringBuilder) {
            this.f9619 = str;
            this.f9620 = spannableStringBuilder;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3006 c3006 = new C3006(C3069.f9230.mo1909());
            c3006.m8021(this.f9619);
            c3006.m8037(this.f9620);
            c3006.m8011(R.string.ok, null);
            try {
                C2604.m7268(c3006.m8006());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽﹶ, reason: contains not printable characters */
    class RunnableC3240 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽﹶ$ʻ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3241 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3241() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (i != -2) {
                    if (i != -1) {
                        return;
                    }
                    C3069.this.new AsyncTaskC3464().execute("Gruzimssite");
                } else if (C3069.this.f9406 != 999) {
                    SharedPreferences.Editor editorEdit = C3069.m8088().edit();
                    editorEdit.putBoolean("Update" + C3069.this.f9406, true);
                    editorEdit.commit();
                }
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽﹶ$ʼ, reason: contains not printable characters */
        class RunnableC3242 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ DialogInterface.OnClickListener f9623;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽﹶ$ʼ$ʻ, reason: contains not printable characters */
            class RunnableC3243 implements Runnable {
                RunnableC3243() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    String strM7144 = C2604.m7144(R.string.update_found_title);
                    String str = C2604.m7144(R.string.new_version) + " " + C2604.m7144(R.string.update_lp_note) + "\n\n" + C2604.m7144(R.string.begin_changelog) + " " + C3069.f9258 + "\n\nChangeLog:\n\n" + C3069.this.f9411;
                    String strM71442 = C2604.m7144(R.string.update);
                    DialogInterface.OnClickListener onClickListener = RunnableC3242.this.f9623;
                    C2604.m7269(strM7144, str, strM71442, onClickListener, onClickListener, null, false, null, 20000L);
                }
            }

            RunnableC3242(DialogInterface.OnClickListener onClickListener) {
                this.f9623 = onClickListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!C3069.m8088().getBoolean("remove_ads", false)) {
                    C3069.m8114(new RunnableC3243());
                    return;
                }
                C3069.m8111(11);
                String strM7144 = C2604.m7144(R.string.update_found_title);
                String str = C2604.m7144(R.string.new_version) + " " + C2604.m7144(R.string.update_lp_note) + "\n\n" + C2604.m7144(R.string.begin_changelog) + " " + C3069.f9258 + "\n\nChangeLog:\n\n" + C3069.this.f9411;
                String strM71442 = C2604.m7144(R.string.update);
                DialogInterface.OnClickListener onClickListener = this.f9623;
                C2604.m7272(strM7144, str, strM71442, onClickListener, onClickListener, null, true);
            }
        }

        RunnableC3240() {
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00b5  */
        /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 290
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p085.C3069.RunnableC3240.run():void");
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽﾞ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3244 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽﾞ$ʻ, reason: contains not printable characters */
        class RunnableC3245 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽﾞ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3246 implements Runnable {
                RunnableC3246() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(11);
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.odexed_not_all_apps));
                    C3069.f9267 = "";
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽﾞ$ʻ$ʼ, reason: contains not printable characters */
            class RunnableC3247 implements Runnable {
                RunnableC3247() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(11);
                    C3069.f9267 = "";
                }
            }

            RunnableC3245() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
                String strM7366 = new C2604("").m7366(C3069.f9269 + C1635.class.getName() + " " + C3069.f9235);
                C3069.f9233 = strM7366;
                if (strM7366.contains("Not enought space!") || C3069.f9233.contains("IO Exception!")) {
                    C3069.m8114(new RunnableC3246());
                } else {
                    C3069.m8114(new RunnableC3247());
                }
                C2604.m7220();
            }
        }

        DialogInterfaceOnClickListenerC3244() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != -1) {
                return;
            }
            try {
                C3069.m8116(new RunnableC3245());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾ, reason: contains not printable characters */
    class RunnableC3248 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9630;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾ$ʻ, reason: contains not printable characters */
        class CallableC3249 implements Callable<Boolean> {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ C3841 f9632;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3250 implements Runnable {
                RunnableC3250() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    ArrayAdapter<C3841> arrayAdapter;
                    C3841 c3841 = CallableC3249.this.f9632;
                    if (c3841 == null || (arrayAdapter = c3841.f10543) == null) {
                        return;
                    }
                    arrayAdapter.notifyDataSetChanged();
                }
            }

            CallableC3249(C3841 c3841) {
                this.f9632 = c3841;
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                boolean z = false;
                String[] strArr = {"com.android.vending.licensing.ServerManagedPolicy.xml", "com.google.android.vending.licensing.ServerManagedPolicy.xml"};
                String strM7059 = C2604.m7059(C3069.f9238.f10070);
                for (int i = 0; i < 2; i++) {
                    String str = strArr[i];
                    if (C2604.m7015(strM7059 + InternalZipConstants.ZIP_FILE_SEPARATOR + "shared_prefs" + InternalZipConstants.ZIP_FILE_SEPARATOR + str)) {
                        C3069.f9357 = new File(strM7059 + InternalZipConstants.ZIP_FILE_SEPARATOR + "shared_prefs" + InternalZipConstants.ZIP_FILE_SEPARATOR + str);
                    } else {
                        if (C2604.m7015("/dbdata/databases/" + RunnableC3248.this.f9630.f10070 + InternalZipConstants.ZIP_FILE_SEPARATOR + "shared_prefs" + InternalZipConstants.ZIP_FILE_SEPARATOR + str)) {
                            C3069.f9357 = new File("/dbdata/databases/" + RunnableC3248.this.f9630.f10070 + InternalZipConstants.ZIP_FILE_SEPARATOR + "shared_prefs" + InternalZipConstants.ZIP_FILE_SEPARATOR + str);
                        }
                    }
                    z = true;
                    break;
                }
                C3069.m8114(new RunnableC3250());
                return Boolean.valueOf(z);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾ$ʼ, reason: contains not printable characters */
        class RunnableC3251 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ ArrayList f9635;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾ$ʼ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3252 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3252() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (i != -1) {
                        return;
                    }
                    C3651.m8321(RunnableC3251.this.f9635, false);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾ$ʼ$ʼ, reason: contains not printable characters */
            class C3253 implements CompoundButton.OnCheckedChangeListener {
                C3253() {
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (z) {
                        C3069.m8088().edit().putBoolean("warning_system_apps", false).commit();
                    } else {
                        C3069.m8088().edit().putBoolean("warning_system_apps", true).commit();
                    }
                }
            }

            RunnableC3251(ArrayList arrayList) {
                this.f9635 = arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
                if (!RunnableC3248.this.f9630.f10085) {
                    C3651.m8321(this.f9635, false);
                    return;
                }
                DialogInterfaceOnClickListenerC3252 dialogInterfaceOnClickListenerC3252 = new DialogInterfaceOnClickListenerC3252();
                if (C3069.m8088().getBoolean("warning_system_apps", true)) {
                    C2604.m7277(C2604.m7144(R.string.warning), C2604.m7144(R.string.dialog_system), C2604.m7144(R.string.warning_superSu_mount_name_space_separation_3), new C3253(), false, dialogInterfaceOnClickListenerC3252, null, null, false);
                } else if (C3069.f9230 != null) {
                    C3651.m8321(this.f9635, false);
                }
            }
        }

        RunnableC3248(C3591 c3591) {
            this.f9630 = c3591;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            ArrayList arrayList = new ArrayList();
            if (C3069.f9268) {
                arrayList.add(new C3841(R.string.contextmultipatch, 0, "#9999cc", R.drawable.context_deodex));
                if (this.f9630.f10080) {
                    arrayList.add(new C3841(R.string.contextcustompatch, 0, "#ffff99", R.drawable.context_custom_patch));
                }
                C3841 c3841 = new C3841(R.string.new_method_lvl, 0, "#66cc66", R.drawable.context_lvl);
                c3841.m8379(new CallableC3249(c3841));
                arrayList.add(c3841);
                arrayList.add(new C3841(R.string.contextignore, 0, "#66cc66", R.drawable.context_lvl));
                arrayList.add(new C3841(R.string.contextads, 0, "#99cccc", R.drawable.context_ads));
                arrayList.add(new C3841(R.string.context_support_patch, 0, "#66cc66", R.drawable.context_lvl));
                arrayList.add(new C3841(R.string.context_change_components_menu, 0, "#cc99cc", R.drawable.context_permissions));
            }
            arrayList.add(new C3841(R.string.createapk, 0, "#ffcc66", R.drawable.context_create_apk));
            if (!this.f9630.f10085) {
                arrayList.add(new C3841(R.string.cloneApplication, 0, "#ffcc66", R.mipmap.clone));
            }
            C3591 c3591 = this.f9630;
            boolean z2 = c3591.f10085;
            if ((!z2 && C3069.f9268) || (z2 && c3591.f10091.startsWith("/data/app/"))) {
                arrayList.add(new C3841(R.string.contextreinstall, 0, "#9999cc", R.drawable.context_deodex));
            }
            if (this.f9630.f10086 && C3069.f9268) {
                arrayList.add(new C3841(R.string.contextdeodex, 0, "#9999cc", R.drawable.context_deodex));
            }
            try {
                C2732 c2732 = new C2732(C3069.m8089(), this.f9630.f10070, false);
                if (this.f9630.f10083 && c2732.m7440()) {
                    arrayList.add(new C3841(R.string.context_purchases_sorter, 0, "#66cc66", R.drawable.context_permissions));
                } else {
                    arrayList.add(new C3841(R.string.context_purchases_sorter, 0, "#aaaaaa", R.drawable.context_permissions));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (this.f9630.f10083) {
                arrayList.add(new C3841(R.string.context_remove_saved_purchaces, 0, "#66cc66", R.drawable.context_lvl));
            }
            if (Zygisk.isZygiskModuleInappEnabled()) {
                if (C2604.m7181(this.f9630.f10070)) {
                    arrayList.add(new C3841(R.string.context_ignor_app_for_zygisk_purchaces, 0, "#fe6c00", R.drawable.context_lvl));
                } else {
                    arrayList.add(new C3841(R.string.context_add_app_for_zygisk_purchaces, 0, "#66cc66", R.drawable.context_lvl));
                }
            }
            try {
                for (File file : new File(C3069.f9236 + "/Backup").listFiles()) {
                    if (!file.getName().startsWith(this.f9630.f10070 + ".ver")) {
                        if (!file.getName().startsWith(C2604.m6984(this.f9630.f10071) + ".ver")) {
                            if (!file.getName().equals(this.f9630.f10070 + ".apk")) {
                            }
                        }
                    }
                    z = true;
                    break;
                }
            } catch (Exception unused) {
                C3069.m8102("LuckyPatcher error: backup files or directory not found!");
            }
            z = false;
            boolean zM7349 = new C2604().m7349(new File(C3069.f9236 + "/Backup/Data/" + this.f9630.f10070), ".lpbkp");
            if (z || zM7349) {
                if (z) {
                    arrayList.add(new C3841(R.string.contextrestore, 0, "#cccccc", R.drawable.context_restore));
                } else if (C3069.f9268 && zM7349) {
                    arrayList.add(new C3841(R.string.contextrestore, 0, "#cccccc", R.drawable.context_restore));
                }
            }
            arrayList.add(new C3841(R.string.contextbackup, 0, "#cccccc", R.drawable.context_backup));
            if (C3069.f9268) {
                try {
                    for (File file2 : C3069.this.mo1909().getDir("bootlist", 0).listFiles()) {
                        if (file2.getName().equals(this.f9630.f10070)) {
                            arrayList.add(new C3841(R.string.context_remove_patch_boot, 0, "#8f8f8f", R.drawable.context_patch_reboot));
                        }
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                C3591 c35912 = this.f9630;
                if (!c35912.f10085 && c35912.f10080) {
                    arrayList.add(new C3841(R.string.contextboot, 0, "#8f8f8f", R.drawable.context_patch_reboot));
                }
            }
            if (C3069.f9268) {
                arrayList.add(new C3841(R.string.context_dexopt_app, 0, "#ffffbb", R.drawable.context_odex));
                if (this.f9630.f10088) {
                    arrayList.add(new C3841(R.string.context_disable_package, 0, "#fe6c00", R.drawable.context_lvl));
                } else {
                    arrayList.add(new C3841(R.string.context_enable_package, 0, "#c2f055", R.drawable.context_patch_reboot));
                }
            }
            if (C3069.f9268) {
                if (!this.f9630.f10085) {
                    arrayList.add(new C3841(R.string.make_app_a_sys, 0, "#cccccc", R.drawable.move_to));
                    arrayList.add(new C3841(R.string.move_to_sys, 0, "#cccccc", R.drawable.move_to));
                }
                try {
                    String str = C3069.m8092().getPackageInfo(this.f9630.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                    if (this.f9630.f10085 && (str.startsWith("/data/app") || str.startsWith("/mnt/") || str.startsWith("/data/priv-app"))) {
                        arrayList.add(new C3841(R.string.integrate_updates_to_system, 0, "#cccccc", R.drawable.move_to));
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
            }
            arrayList.add(new C3841(R.string.open_to_GP, 0, "#cccccc", R.drawable.run));
            arrayList.add(new C3841(R.string.share_this_app, 0, "#cccccc", R.drawable.context_share));
            C3069.m8114(new RunnableC3251(arrayList));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾʻ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3254 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾʻ$ʻ, reason: contains not printable characters */
        class RunnableC3255 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾʻ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3256 implements Runnable {
                RunnableC3256() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(11);
                    C3069.f9267 = "";
                }
            }

            RunnableC3255() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8089().deleteDatabase("BillingRestoreTransactions");
                C3069.m8114(new RunnableC3256());
            }
        }

        DialogInterfaceOnClickListenerC3254() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != -1) {
                return;
            }
            try {
                C3069.m8116(new RunnableC3255());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾʼ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3257 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾʼ$ʻ, reason: contains not printable characters */
        class RunnableC3258 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾʼ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3259 implements Runnable {
                RunnableC3259() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(11);
                    C3069.f9267 = "";
                }
            }

            RunnableC3258() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
                C3069.f9233 = new C2604("").m7366(C3069.f9269 + C1684.class.getName() + " " + C3069.f9235);
                C3069.m8109(false);
                C2604.m7226("/system", "ro");
                C3069.m8114(new RunnableC3259());
                C2604.m7220();
            }
        }

        DialogInterfaceOnClickListenerC3257() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != -1) {
                return;
            }
            try {
                C3069.m8116(new RunnableC3258());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾʽ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3260 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾʽ$ʻ, reason: contains not printable characters */
        class RunnableC3261 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾʽ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3262 implements Runnable {
                RunnableC3262() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(11);
                    C3069.f9267 = "";
                }
            }

            RunnableC3261() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7179();
                C2604.m7220();
                C3069.m8114(new RunnableC3262());
                C2604.m7220();
            }
        }

        DialogInterfaceOnClickListenerC3260() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != -1) {
                return;
            }
            try {
                C3069.m8116(new RunnableC3261());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾʾ, reason: contains not printable characters */
    class RunnableC3263 implements Runnable {
        RunnableC3263() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(C3069.this.mo1909(), C2604.m7144(R.string.not_detect), 0).show();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾʿ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3264 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Integer f9649;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾʿ$ʻ, reason: contains not printable characters */
        class RunnableC3265 implements Runnable {
            RunnableC3265() {
            }

            @Override // java.lang.Runnable
            public void run() {
                switch (DialogInterfaceOnClickListenerC3264.this.f9649.intValue()) {
                    case R.string.reboot /* 2131821590 */:
                        C2604.m7220();
                        break;
                    case R.string.reboot_to_bootloader /* 2131821593 */:
                        C2604.m7221();
                        break;
                    case R.string.reboot_to_recovery /* 2131821594 */:
                        C2604.m7223();
                        break;
                }
            }
        }

        DialogInterfaceOnClickListenerC3264(Integer num) {
            this.f9649 = num;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != -1) {
                return;
            }
            try {
                C3069.m8116(new RunnableC3265());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˆ, reason: contains not printable characters */
    class RunnableC3266 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˆ$ʻ, reason: contains not printable characters */
        class RunnableC3267 implements Runnable {
            RunnableC3267() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8120(11);
                C3069.f9261.m8396(false);
                C3069.f9261.m8397(C2604.m7144(R.string.wait));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˆ$ʼ, reason: contains not printable characters */
        class RunnableC3268 implements Runnable {
            RunnableC3268() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
                C3651.m8348();
                C3069.m8102("try rename file after patch");
                File file = C1695.f5305;
                if (file == null || !file.exists()) {
                    if (C1695.f5114) {
                        return;
                    }
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.unknown_error));
                    return;
                }
                C3069.m8122(C2604.m7144(R.string.warning), new File(C3069.f9267).getName() + " " + C2604.m7144(R.string.framework_file_patched) + " " + C1695.f5305.getName());
            }
        }

        RunnableC3266() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8114(new RunnableC3267());
            try {
                C3069.f9233 = "";
                String str = C3069.f9267;
                C1695.main(new String[]{"all", str, str, "framework"});
                if (C1695.f5114) {
                    C3069.m8122(C2604.m7144(R.string.information), C2604.m7144(R.string.framework_patch_not_result));
                }
                C3069.m8102(C3069.f9233);
            } catch (Exception e) {
                e.printStackTrace();
            }
            C3069.m8114(new RunnableC3268());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˈ, reason: contains not printable characters */
    class RunnableC3269 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Intent f9655;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˈ$ʻ, reason: contains not printable characters */
        class C3270 implements CompoundButton.OnCheckedChangeListener {
            C3270() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    C3069.m8088().edit().putBoolean("warning_play_protect", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("warning_play_protect", true).commit();
                }
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˈ$ʼ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3271 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3271() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                try {
                    MainActivity mainActivity = C3069.f9244;
                    if (mainActivity != null) {
                        mainActivity.startActivity(RunnableC3269.this.f9655);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        RunnableC3269(Intent intent) {
            this.f9655 = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2604.m7278(C2604.m7144(R.string.warning), C2604.m7144(R.string.play_protect_warning) + "\n" + C2604.m7144(R.string.play_protect_warning2) + "\n" + C2604.m7144(R.string.play_protect_warning_question_1), C2604.m7144(R.string.warning_superSu_mount_name_space_separation_3), new C3270(), false, new DialogInterfaceOnClickListenerC3271(), null, null, true);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˉ, reason: contains not printable characters */
    class RunnableC3272 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9659;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˉ$ʻ, reason: contains not printable characters */
        class RunnableC3273 implements Runnable {
            RunnableC3273() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8120(11);
                C3069.f9261.m8396(false);
                C3069.f9261.m8397(C2604.m7144(R.string.wait));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˉ$ʼ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3274 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3274() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C2604.m7220();
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˉ$ʽ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3275 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3275() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C2604.m7220();
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˉ$ʾ, reason: contains not printable characters */
        class RunnableC3276 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˉ$ʾ$ʻ, reason: contains not printable characters */
            class RunnableC3277 implements Runnable {
                RunnableC3277() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(11);
                }
            }

            RunnableC3276() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.f9351 = RunnableC3272.this.f9659;
                C3069.m8114(new RunnableC3277());
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˉ$ʿ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3278 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3278() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C2604.m7220();
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˉ$ˆ, reason: contains not printable characters */
        class RunnableC3279 implements Runnable {
            RunnableC3279() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˉ$ˈ, reason: contains not printable characters */
        class RunnableC3280 implements Runnable {
            RunnableC3280() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069 c3069 = C3069.this;
                c3069.m8123(c3069.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.no_space_in_system_all));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˉ$ˉ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3281 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3281() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C2604.m7220();
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˉ$ˊ, reason: contains not printable characters */
        class RunnableC3282 implements Runnable {
            RunnableC3282() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
                C3069.m8130();
            }
        }

        RunnableC3272(String str) {
            this.f9659 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2604.m7188("/system/framework/core.jar");
            C2604.m7188("/system/framework/services.jar");
            C3069.m8114(new RunnableC3273());
            try {
                if (C3069.f9305) {
                    File file = new File(C3069.f9235 + "/packages");
                    C2604.m7002(file, null, new String[]{"android", PkgName.getPkgName(), "com.android.externalstorage", "com.android.documentsui", "com.google.android.documentsui"}, new String[0]);
                    File file2 = new File(C3069.f9235 + "/inapp_zygisk_exclude/packages");
                    File file3 = new File(C3069.f9235 + "/inapp_zygisk_exclude/packages_selected");
                    C2604.m7002(file2, file3, new String[]{PkgName.getPkgName()}, new String[0]);
                    if (!C2604.m7167()) {
                        file2 = file3;
                    }
                    File file4 = new File(C3069.f9235 + "/PMPatchLP.zip");
                    File file5 = new File(C3069.f9235 + "/PMPatchInappLP.zip");
                    C2604.m7120(R.raw.pmpatchlp, file4);
                    C2604.m7120(R.raw.pmpatchinapplp, file5);
                    if (file4.exists()) {
                        C3069.m8102("PMPatchLP.zip found and saved. Size:" + file4.length());
                    }
                    File fileM7085 = C2604.m7085();
                    C2604.m7000(fileM7085, this.f9659.contains("_patch1"), this.f9659.contains("_patch2"), this.f9659.contains("_patch3") || this.f9659.contains("_patch4"), "" + C3069.f9258);
                    new C2604("");
                    String strM7241 = C2604.m7241(C1695.class, this.f9659, file4.getAbsolutePath(), file.getAbsolutePath(), "magiskZygiskPatch", fileM7085.getAbsolutePath(), file2.getAbsolutePath(), "" + C3069.f9258);
                    C3069.f9233 = strM7241;
                    C3069.m8102(strM7241);
                    C2604.m7276(C2604.m7144(R.string.information), C2604.m7144(R.string.message_for_reboot_after_android_patches), new DialogInterfaceOnClickListenerC3274(), null, null);
                } else if (C3069.f9304) {
                    new C2604("");
                    String strM72412 = C2604.m7241(C1695.class, this.f9659, "empty", "empty", "magiskPatch", "" + C2604.m7023());
                    C3069.f9233 = strM72412;
                    C3069.m8102(strM72412);
                    C2604.m7276(C2604.m7144(R.string.information), C2604.m7144(R.string.message_for_reboot_after_android_patches), new DialogInterfaceOnClickListenerC3275(), null, null);
                } else if (C3069.f9303) {
                    C3069.m8102("patch only dalvik cache mode");
                    C3069.f9351 = "";
                    new C2604("");
                    String strM72413 = C2604.m7241(C1695.class, this.f9659, "empty", "empty", "OnlyDalvik", "" + C2604.m7023());
                    C3069.f9233 = strM72413;
                    C3069.m8102(strM72413);
                    C3069.m8114(new RunnableC3276());
                    C2604.m7276(C2604.m7144(R.string.information), C2604.m7144(R.string.message_for_reboot_after_android_patches), new DialogInterfaceOnClickListenerC3278(), null, null);
                } else {
                    C2604.m7302();
                    C3069.m8102("start odex framework");
                    C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
                    C2604.m7242("chattr -ai " + C2604.m7108("/system/framework/core.jar", false));
                    C2604.m7242("chattr -ai " + C2604.m7108("/system/framework/services.jar", false));
                    C2604.m7242("chattr -ai /system/framework/core.jar");
                    C2604.m7242("chattr -ai /system/framework/services.jar");
                    C2604.m7242("chattr -ai /system/framework/core-libart.jar");
                    C2604.m7242("chattr -ai /system/framework/core-oj.jar");
                    C2604.m7242("chattr -ai /system/framework/conscrypt.jar");
                    C3069.f9233 = "";
                    C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
                    new C2604("");
                    String strM72414 = C2604.m7241(C1695.class, this.f9659, "empty", "empty", "empty", "" + C2604.m7023());
                    C3069.f9233 = strM72414;
                    C3069.m8102(strM72414);
                    C3069.m8114(new RunnableC3279());
                    if (C3069.f9233.contains("LuckyPatcher: odex not equal lenght patched! Not enougth space in /system/!")) {
                        C3069.m8114(new RunnableC3280());
                    } else {
                        C2604.m7276(C2604.m7144(R.string.information), C2604.m7144(R.string.message_for_reboot_after_android_patches), new DialogInterfaceOnClickListenerC3281(), null, null);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            C3069.m8114(new RunnableC3282());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˊ, reason: contains not printable characters */
    class RunnableC3283 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9671;

        RunnableC3283(C3591 c3591) {
            this.f9671 = c3591;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                C2604.m7164(C3069.m8092().getPackageInfo(this.f9671.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir, "com.android.vending", false, false);
                if (C3069.f9230 != null) {
                    C3069.f9237.m8278(this.f9671.f10070).f10084 = false;
                }
                C3069.m8088().edit().putBoolean(this.f9671.f10070, false).commit();
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˋ, reason: contains not printable characters */
    class RunnableC3284 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9673;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˋ$ʻ, reason: contains not printable characters */
        class RunnableC3285 implements Runnable {
            RunnableC3285() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.f9266 = false;
                C3069.m8109(false);
                C3069.f9267 = "";
                C3069.m8111(11);
                C3069.m8122(C2604.m7144(R.string.well_done), C2604.m7144(R.string.app_install_success));
            }
        }

        RunnableC3284(C3591 c3591) {
            this.f9673 = c3591;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ArrayList<File> arrayListM7136 = C2604.m7136(this.f9673.f10070);
                arrayListM7136.add(new File(C3069.m8092().getPackageInfo(this.f9673.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir));
                if (!C2604.m7165(null, arrayListM7136, "com.android.vending", false, false).toLowerCase().contains("success") && !C3069.f9283.contains("Success")) {
                    return;
                }
                C3069.m8114(new RunnableC3285());
                if (C3069.f9230 != null) {
                    C3069.f9237.m8278(this.f9673.f10070).f10084 = false;
                }
                C3069.m8088().edit().putBoolean(this.f9673.f10070, false).commit();
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˎ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3286 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9676;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˎ$ʻ, reason: contains not printable characters */
        class RunnableC3287 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˎ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3288 implements Runnable {
                RunnableC3288() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(C3069.this.mo1909(), C2604.m7144(R.string.remodex), 1).show();
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˎ$ʻ$ʼ, reason: contains not printable characters */
            class RunnableC3289 implements Runnable {
                RunnableC3289() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(C3069.this.mo1909(), C2604.m7144(R.string.remodexerror), 1).show();
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˎ$ʻ$ʽ, reason: contains not printable characters */
            class RunnableC3290 implements Runnable {
                RunnableC3290() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(C3069.this.mo1909(), C2604.m7144(R.string.remodex), 1).show();
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˎ$ʻ$ʾ, reason: contains not printable characters */
            class RunnableC3291 implements Runnable {
                RunnableC3291() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(C3069.this.mo1909(), C2604.m7144(R.string.remodexerror), 1).show();
                }
            }

            RunnableC3287() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String strM7007 = "";
                try {
                    C3069.f9233 = "";
                    String str = C3069.m8092().getPackageInfo(DialogInterfaceOnClickListenerC3286.this.f9676.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                    if (C2604.m7055().equals("ART")) {
                        try {
                            strM7007 = C2604.m7007(DialogInterfaceOnClickListenerC3286.this.f9676);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        if (!strM7007.contains("odex file created")) {
                            C3069.m8114(new RunnableC3289());
                            return;
                        }
                        C3069.m8088().edit().putBoolean(DialogInterfaceOnClickListenerC3286.this.f9676.f10070, false).commit();
                        C3069.f9237.m8286(DialogInterfaceOnClickListenerC3286.this.f9676.f10070);
                        C3069.m8114(new RunnableC3288());
                        return;
                    }
                    C3069.f9233 = new C2604("").m7366(C3069.f9269 + C1726.class.getName() + " " + DialogInterfaceOnClickListenerC3286.this.f9676.f10070 + " " + str);
                    if (C2604.m7015(C2604.m7108(C3069.m8092().getPackageInfo(DialogInterfaceOnClickListenerC3286.this.f9676.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir, false))) {
                        C3069.m8114(new RunnableC3291());
                        return;
                    }
                    C3069.m8088().edit().putBoolean(DialogInterfaceOnClickListenerC3286.this.f9676.f10070, false).commit();
                    C3069.f9237.m8286(DialogInterfaceOnClickListenerC3286.this.f9676.f10070);
                    C3069.m8114(new RunnableC3290());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        DialogInterfaceOnClickListenerC3286(C3591 c3591) {
            this.f9676 = c3591;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != -1) {
                return;
            }
            try {
                C3069.m8116(new RunnableC3287());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ, reason: contains not printable characters */
    class RunnableC3292 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C2692 f9683;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3591[] f9684;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ʻ, reason: contains not printable characters */
        class RunnableC3293 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ʻ$ʻ, reason: contains not printable characters */
            class C3294 implements CompoundButton.OnCheckedChangeListener {
                C3294() {
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (z) {
                        C3069.m8088().edit().putBoolean("warning_new_support_patch_dex", false).commit();
                    } else {
                        C3069.m8088().edit().putBoolean("warning_new_support_patch_dex", true).commit();
                    }
                }
            }

            RunnableC3293() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7281(C2604.m7144(R.string.warning), C2604.m7144(R.string.support_patch_billing_rebuild_dex_warning), C2604.m7144(R.string.warning_superSu_mount_name_space_separation_3), new C3294(), false, null, false);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ʼ, reason: contains not printable characters */
        class RunnableC3295 implements Runnable {
            RunnableC3295() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.file_not_found));
                C3069.f9267 = "";
                C3069.m8111(23);
                C3069.m8130();
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ʽ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3296 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3296() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C2604.m7220();
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ʾ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3297 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3297() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C2604.m7220();
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ʿ, reason: contains not printable characters */
        class RunnableC3298 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ʿ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3299 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3299() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    try {
                        C3069.f9237.m8281();
                        C3069.f9238 = null;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    C3651.m8363(C2604.m7063(RunnableC3292.this.f9683.f7270).getAbsolutePath());
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ʿ$ʼ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3300 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3300() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    C3651.m8347(RunnableC3292.this.f9683.f7270);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ʿ$ʽ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3301 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3301() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    try {
                        C3069.m8128(new C3033(C3069.m8089(), RunnableC3292.this.f9683.f7270, false), false);
                    } catch (Exception e) {
                        e.printStackTrace();
                        C3069.m8122(C2604.m7144(R.string.error), C2604.m7144(R.string.unknown_error));
                    }
                }
            }

            RunnableC3298() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3651.m8348();
                C3069.m8111(23);
                LinearLayout linearLayout = (LinearLayout) View.inflate(C3069.f9230.mo1909(), R.layout.patchdialog, null);
                TextView textView = (TextView) ((LinearLayout) linearLayout.findViewById(R.id.patchbodyscroll).findViewById(R.id.dialogbodypatch)).findViewById(R.id.patchdesc);
                try {
                    C2692 c2692 = RunnableC3292.this.f9683;
                    C3069.m8106(textView, c2692.f7337, c2692);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                C3006 c3006 = new C3006(C3069.f9230.mo1909());
                c3006.m8036(R.drawable.ic_angel);
                C2692 c26922 = RunnableC3292.this.f9683;
                if (c26922.f7307) {
                    c3006.m8021(C2604.m7144(R.string.PatchResult));
                } else {
                    c3006.m8021(c26922.f7341);
                }
                C3069.m8102(RunnableC3292.this.f9683.f7270.getAbsolutePath());
                c3006.m8026(true).m8009(C2604.m7144(R.string.ok), null).m8040(C2604.m7144(R.string.go_to_file_path), new DialogInterfaceOnClickListenerC3300()).m8042(C2604.m7144(R.string.browse_to_file), new DialogInterfaceOnClickListenerC3299()).m8019(linearLayout);
                if (RunnableC3292.this.f9683.f7307) {
                    c3006.m8009(C2604.m7144(R.string.install_cloned_app), new DialogInterfaceOnClickListenerC3301());
                }
                c3006.m8006().show();
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ˆ, reason: contains not printable characters */
        class RunnableC3302 implements Runnable {
            RunnableC3302() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(23);
                C3069.m8122(C2604.m7144(R.string.error), C2604.m7144(R.string.not_detect));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ˈ, reason: contains not printable characters */
        class RunnableC3303 implements Runnable {
            RunnableC3303() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(23);
                C3069.m8122(C2604.m7144(R.string.error), C2604.m7144(R.string.warning_for_no_free_space_on_device_to_patch));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ˉ, reason: contains not printable characters */
        class RunnableC3304 implements Runnable {
            RunnableC3304() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(23);
                C3069.m8122(C2604.m7144(R.string.error), C2604.m7144(R.string.error_get_classes_files_for_patch));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ˊ, reason: contains not printable characters */
        class C3305 extends ArrayList<String> {
            C3305() {
                add(C3069.f9222);
                add("com.android.vending.billing.InAppBillingService.BIND");
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ˋ, reason: contains not printable characters */
        class RunnableC3306 implements Runnable {
            RunnableC3306() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.no_freespace_patch));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ˎ, reason: contains not printable characters */
        class RunnableC3307 implements Runnable {
            RunnableC3307() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_create_oat));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ˏ, reason: contains not printable characters */
        class RunnableC3308 implements Runnable {
            RunnableC3308() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.no_space_in_data_all));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ˑ, reason: contains not printable characters */
        class RunnableC3309 implements Runnable {
            RunnableC3309() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.unknown_error));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$י, reason: contains not printable characters */
        class RunnableC3310 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$י$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3311 implements DialogInterface.OnClickListener {

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$י$ʻ$ʻ, reason: contains not printable characters */
                class RunnableC3312 implements Runnable {
                    RunnableC3312() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            C2604.m7198(C3069.m8089().getPackageManager().getPackageInfo(RunnableC3292.this.f9683.f7339, ItemType.CLASS_DATA_ITEM).applicationInfo.processName);
                        } catch (PackageManager.NameNotFoundException e) {
                            e.printStackTrace();
                        }
                        C2604.m7289(RunnableC3292.this.f9683.f7339);
                    }
                }

                DialogInterfaceOnClickListenerC3311() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    try {
                        Intent launchIntentForPackage = C3069.m8092().getLaunchIntentForPackage(RunnableC3292.this.f9683.f7339);
                        if (C3069.f9268) {
                            new Thread(new RunnableC3312()).start();
                        } else {
                            MainActivity mainActivity = C3069.f9244;
                            if (mainActivity != null) {
                                mainActivity.startActivity(launchIntentForPackage);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            RunnableC3310() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(23);
                LinearLayout linearLayout = (LinearLayout) View.inflate(C3069.f9230.mo1909(), R.layout.patchdialog, null);
                TextView textView = (TextView) ((LinearLayout) linearLayout.findViewById(R.id.patchbodyscroll).findViewById(R.id.dialogbodypatch)).findViewById(R.id.patchdesc);
                try {
                    C3069.m8102("LP test cp log:\n" + RunnableC3292.this.f9683.f7312);
                    C2692 c2692 = RunnableC3292.this.f9683;
                    C3069.m8106(textView, c2692.f7337, c2692);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                C3006 c3006 = new C3006(C3069.f9230.mo1909());
                c3006.m8036(R.drawable.ic_angel);
                c3006.m8021(C2604.m7144(R.string.PatchResult));
                c3006.m8026(true).m8009(C2604.m7144(R.string.ok), null).m8041(R.string.launchbutton, new DialogInterfaceOnClickListenerC3311()).m8019(linearLayout).m8006().show();
                if (RunnableC3292.this.f9683.f7337.contains("not enought free space for copy dalvik cache to odex.")) {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.no_freespace_patch));
                }
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ـ, reason: contains not printable characters */
        class RunnableC3313 implements Runnable {
            RunnableC3313() {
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

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˏ$ٴ, reason: contains not printable characters */
        class RunnableC3314 implements Runnable {
            RunnableC3314() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3857 c3857 = C3069.f9262;
                if (c3857 == null || !c3857.m8401()) {
                    return;
                }
                C3069.f9262.m8406(C2604.m7144(R.string.patch_step7));
                C3069.f9262.m8407(6);
            }
        }

        RunnableC3292(C2692 c2692, C3591[] c3591Arr) {
            this.f9683 = c2692;
            this.f9684 = c3591Arr;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(12:190|(6:1120|192|193|1116|194|(3:1106|196|(2:208|(15:212|213|1092|214|(2:216|(1:218)(1:221))|1091|230|(1:232)|1087|233|238|1111|239|242|243))(14:202|(0)(1:205)|216|(0)(0)|1091|230|(0)|1087|233|238|1111|239|242|243))(0))(1:228)|229|230|(0)|1087|233|238|1111|239|242|243) */
        /* JADX WARN: Can't wrap try/catch for region: R(8:(6:1120|192|193|1116|194|(3:1106|196|(2:208|(15:212|213|1092|214|(2:216|(1:218)(1:221))|1091|230|(1:232)|1087|233|238|1111|239|242|243))(14:202|(0)(1:205)|216|(0)(0)|1091|230|(0)|1087|233|238|1111|239|242|243))(0))(1:228)|1087|233|238|1111|239|242|243) */
        /* JADX WARN: Code restructure failed: missing block: B:235:0x0627, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:237:0x0629, code lost:
        
            r0.printStackTrace();
            r63.f9683.f7343 = "unknown";
         */
        /* JADX WARN: Code restructure failed: missing block: B:241:0x0673, code lost:
        
            r6 = p037.C2604.m7130(new java.io.File(p085.C3069.m8092().getPackageInfo(r63.f9683.f7339, org.jf.dexlib2.dexbacked.raw.ItemType.CLASS_DATA_ITEM).applicationInfo.publicSourceDir));
            r8 = r63.f9683;
            r8.f7332 = r6.f7509;
            r8.f7330 = r6.f7507;
         */
        /* JADX WARN: Removed duplicated region for block: B:1050:0x2114 A[Catch: Exception -> 0x2118, TryCatch #23 {Exception -> 0x2118, blocks: (B:1048:0x20e9, B:1050:0x2114, B:1053:0x211b, B:1055:0x2121, B:1056:0x2125, B:1058:0x212b, B:1060:0x213e), top: B:1124:0x20e9 }] */
        /* JADX WARN: Removed duplicated region for block: B:1055:0x2121 A[Catch: Exception -> 0x2118, TryCatch #23 {Exception -> 0x2118, blocks: (B:1048:0x20e9, B:1050:0x2114, B:1053:0x211b, B:1055:0x2121, B:1056:0x2125, B:1058:0x212b, B:1060:0x213e), top: B:1124:0x20e9 }] */
        /* JADX WARN: Removed duplicated region for block: B:1067:0x2157  */
        /* JADX WARN: Removed duplicated region for block: B:1070:0x2166  */
        /* JADX WARN: Removed duplicated region for block: B:1072:0x2173  */
        /* JADX WARN: Removed duplicated region for block: B:1073:0x2185  */
        /* JADX WARN: Removed duplicated region for block: B:1075:0x21a2  */
        /* JADX WARN: Removed duplicated region for block: B:1147:0x03ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:1173:? A[LOOP:0: B:45:0x0157->B:1173:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:137:0x037c  */
        /* JADX WARN: Removed duplicated region for block: B:140:0x0388  */
        /* JADX WARN: Removed duplicated region for block: B:188:0x04cd  */
        /* JADX WARN: Removed duplicated region for block: B:208:0x0537 A[Catch: all -> 0x05bf, TRY_ENTER, TryCatch #19 {all -> 0x05bf, blocks: (B:194:0x0501, B:208:0x0537, B:210:0x053d, B:212:0x0546), top: B:1116:0x0501 }] */
        /* JADX WARN: Removed duplicated region for block: B:218:0x05a2 A[Catch: all -> 0x05aa, TryCatch #5 {all -> 0x05aa, blocks: (B:216:0x055f, B:218:0x05a2, B:221:0x05ad, B:214:0x054f), top: B:1092:0x054f }] */
        /* JADX WARN: Removed duplicated region for block: B:221:0x05ad A[Catch: all -> 0x05aa, TRY_LEAVE, TryCatch #5 {all -> 0x05aa, blocks: (B:216:0x055f, B:218:0x05a2, B:221:0x05ad, B:214:0x054f), top: B:1092:0x054f }] */
        /* JADX WARN: Removed duplicated region for block: B:232:0x05e2  */
        /* JADX WARN: Removed duplicated region for block: B:257:0x0741  */
        /* JADX WARN: Removed duplicated region for block: B:259:0x0745  */
        /* JADX WARN: Removed duplicated region for block: B:265:0x0750  */
        /* JADX WARN: Removed duplicated region for block: B:268:0x0755  */
        /* JADX WARN: Removed duplicated region for block: B:272:0x075d  */
        /* JADX WARN: Removed duplicated region for block: B:275:0x0763  */
        /* JADX WARN: Removed duplicated region for block: B:285:0x0782  */
        /* JADX WARN: Removed duplicated region for block: B:288:0x0789  */
        /* JADX WARN: Removed duplicated region for block: B:292:0x079d  */
        /* JADX WARN: Removed duplicated region for block: B:295:0x07a5  */
        /* JADX WARN: Removed duplicated region for block: B:297:0x07a9  */
        /* JADX WARN: Removed duplicated region for block: B:300:0x07b0  */
        /* JADX WARN: Removed duplicated region for block: B:307:0x07be  */
        /* JADX WARN: Removed duplicated region for block: B:309:0x07c6  */
        /* JADX WARN: Removed duplicated region for block: B:319:0x07dc  */
        /* JADX WARN: Removed duplicated region for block: B:322:0x07ff  */
        /* JADX WARN: Removed duplicated region for block: B:372:0x094c  */
        /* JADX WARN: Removed duplicated region for block: B:374:0x0951  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0126  */
        /* JADX WARN: Removed duplicated region for block: B:557:0x0f48  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x018d  */
        /* JADX WARN: Removed duplicated region for block: B:976:0x1e2b  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 8649
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p085.C3069.RunnableC3292.run():void");
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾˑ, reason: contains not printable characters */
    class RunnableC3315 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f9707;

        RunnableC3315(boolean z) {
            this.f9707 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f9707) {
                new C2604("").m7366("pm enable " + C3069.f9238.f10070 + "/android.permission.INTERNET");
                return;
            }
            new C2604("").m7366("pm disable " + C3069.f9238.f10070 + "/android.permission.INTERNET");
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾי, reason: contains not printable characters */
    class RunnableC3316 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾי$ʻ, reason: contains not printable characters */
        class RunnableC3317 implements Runnable {
            RunnableC3317() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8120(11);
                C3069.f9261.m8396(true);
                C3069.f9261.m8397(C2604.m7144(R.string.wait));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾי$ʼ, reason: contains not printable characters */
        class RunnableC3318 implements Runnable {
            RunnableC3318() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.f9249.notifyDataSetChanged();
            }
        }

        RunnableC3316() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long length;
            PackageInfo packageInfoM7106 = C2604.m7106("com.android.vending", 0);
            if (packageInfoM7106 != null) {
                try {
                    length = new File(C2604.m7108(packageInfoM7106.applicationInfo.sourceDir, false)).length();
                } catch (Exception unused) {
                    length = 0;
                }
                if (length > 1048576 || length == 0) {
                    return;
                }
                C3069.m8114(new RunnableC3317());
                try {
                    new C2604("").m7366(C3069.f9269 + C1643.class.getName() + " " + packageInfoM7106.applicationInfo.sourceDir + " " + C3069.f9235 + " " + String.valueOf(packageInfoM7106.applicationInfo.uid) + " recovery");
                    C2604.m7201(true);
                    C2604.m7203(true);
                    C2604.m7198("com.android.vending");
                    C3069.m8114(new RunnableC3318());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾـ, reason: contains not printable characters */
    class RunnableC3319 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾـ$ʻ, reason: contains not printable characters */
        class RunnableC3320 implements Runnable {
            RunnableC3320() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(7);
                C3069.m8120(10);
            }
        }

        RunnableC3319() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            C3069.m8111(10);
            C3069.this.m8182();
            C3069.this.m8157();
            C3069.m8114(new RunnableC3320());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾٴ, reason: contains not printable characters */
    class RunnableC3321 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾٴ$ʻ, reason: contains not printable characters */
        class C3322 implements Comparator<C2710> {
            C3322() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public int compare(C2710 c2710, C2710 c27102) {
                return Long.valueOf(c27102.f7445).compareTo(Long.valueOf(c2710.f7445));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾٴ$ʼ, reason: contains not printable characters */
        class RunnableC3323 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ ArrayList f9716;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾٴ$ʼ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3324 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3324() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) throws Throwable {
                    ArrayList<File> arrayList = C3069.f9324;
                    if (arrayList == null || arrayList.size() <= 0) {
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.need_select_custom_patch));
                        return;
                    }
                    if (C3069.f9324.size() == 1) {
                        C3069.f9240 = C3069.f9324.get(0);
                        C3069.this.m8135(C3069.f9238, "custom");
                        return;
                    }
                    Iterator<File> it = C3069.f9324.iterator();
                    String str = "";
                    while (it.hasNext()) {
                        str = str + C2604.m7219(it.next()) + "\n[NEXT_PATCH]\n";
                    }
                    File file = new File(C2604.m7063(C3069.f9324.get(0)).getAbsolutePath() + "/join_patch.txt");
                    file.delete();
                    if (file.exists()) {
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_delete_join_custom_patch));
                        return;
                    }
                    C2604.m7250(file, str);
                    if (!file.exists()) {
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_create_join_custom_patch));
                    } else {
                        C3069.f9240 = file;
                        C3069.this.m8135(C3069.f9238, "custom");
                    }
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾٴ$ʼ$ʼ, reason: contains not printable characters */
            class C3325 extends ArrayAdapter<C2710> {

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                TextView f9719;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                TextView f9720;

                C3325(Context context, int i, List list) {
                    super(context, i, list);
                }

                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                public View getView(int i, View view, ViewGroup viewGroup) {
                    C2710 c2710 = (C2710) getItem(i);
                    View viewInflate = ((LayoutInflater) C3069.m8089().getSystemService("layout_inflater")).inflate(R.layout.selectpatch, viewGroup, false);
                    this.f9719 = (TextView) viewInflate.findViewById(R.id.txtTitle);
                    this.f9720 = (TextView) viewInflate.findViewById(R.id.txtStatus);
                    this.f9719.setTextAppearance(getContext(), C3069.m8094());
                    this.f9720.setTextAppearance(getContext(), C3069.m8094());
                    CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.CheckBox1);
                    checkBox.setChecked(c2710.f7446);
                    checkBox.setClickable(false);
                    this.f9720.setTextAppearance(getContext(), android.R.style.TextAppearance.Small);
                    this.f9720.setTextColor(-7829368);
                    this.f9719.setTextColor(-1);
                    this.f9719.setText(((C2710) getItem(i)).f7447);
                    this.f9719.setTypeface(null, 1);
                    String str = ((C2710) getItem(i)).f7447;
                    if (c2710.f7446) {
                        this.f9719.setText(C2604.m7054(str, "#FF00FF00", "bold"));
                    } else {
                        this.f9719.setText(C2604.m7054(str, "#ffff0000", "bold"));
                    }
                    this.f9720.setText(C2604.m7054(((C2710) getItem(i)).f7448, "#AAFFFFFF", ""));
                    return viewInflate;
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾٴ$ʼ$ʽ, reason: contains not printable characters */
            class C3326 implements AdapterView.OnItemClickListener {
                C3326() {
                }

                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                    C2710 c2710 = (C2710) adapterView.getAdapter().getItem(i);
                    if (c2710.f7446) {
                        c2710.f7446 = false;
                        C3069.f9324.remove(c2710.f7443);
                    } else {
                        c2710.f7446 = true;
                        C3069.f9324.add(c2710.f7443);
                    }
                }
            }

            RunnableC3323(ArrayList arrayList) {
                this.f9716 = arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f9716.size() == 1 && this.f9716.size() != 0) {
                    C3651.m8337(((C2710) this.f9716.get(0)).f7443, false, null, true, null);
                } else {
                    C3069.f9324 = new ArrayList<>();
                    new C3006(C3069.f9230.mo1909()).m8017(R.string.title_select_custom_patch).m8023(new C3325(C3069.this.mo1909(), R.layout.contextmenu, this.f9716), new C3326()).m8011(R.string.button_add_to_boot_list, new DialogInterfaceOnClickListenerC3324()).m8024(true).m8006().show();
                }
            }
        }

        RunnableC3321() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<C2710> arrayListM7056 = C3069.f9267.equals("") ? C2604.m7056(C3069.f9238.f10070) : C2604.m7056(C2604.m7037(C3069.f9267).packageName);
            if (arrayListM7056 != null) {
                Collections.sort(arrayListM7056, new C3322());
                C3069.m8114(new RunnableC3323(arrayListM7056));
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾᐧ, reason: contains not printable characters */
    class RunnableC3327 implements Runnable {
        RunnableC3327() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            C3069.m8079(C3069.f9238, false);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾᴵ, reason: contains not printable characters */
    class RunnableC3328 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ List f9724;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Intent f9725;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾᴵ$ʻ, reason: contains not printable characters */
        class RunnableC3329 implements Runnable {
            RunnableC3329() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    MainActivity mainActivity = C3069.f9244;
                    if (mainActivity != null) {
                        mainActivity.startActivity(RunnableC3328.this.f9725);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        RunnableC3328(List list, Intent intent) {
            this.f9724 = list;
            this.f9725 = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (ResolveInfo resolveInfo : this.f9724) {
                new C2604("").m7366("pm enable " + resolveInfo.activityInfo.packageName + InternalZipConstants.ZIP_FILE_SEPARATOR + resolveInfo.activityInfo.name);
                C3069.m8114(new RunnableC3329());
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾᵎ, reason: contains not printable characters */
    class RunnableC3330 implements Runnable {
        RunnableC3330() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.this.m8132(C3069.f9238, true);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾᵔ, reason: contains not printable characters */
    class RunnableC3331 implements Runnable {
        RunnableC3331() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2604.m7045(C3069.f9238.f10070);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾᵢ, reason: contains not printable characters */
    class RunnableC3332 implements Runnable {
        RunnableC3332() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2604.m7227(C3069.f9238.f10070);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾⁱ, reason: contains not printable characters */
    class RunnableC3333 implements Runnable {
        RunnableC3333() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (String str : C2604.m7131()) {
                try {
                    C2604.m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾﹳ, reason: contains not printable characters */
    class RunnableC3334 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾﹳ$ʻ, reason: contains not printable characters */
        class RunnableC3335 implements Runnable {
            RunnableC3335() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.f9249.notifyDataSetChanged();
                Intent intent = new Intent(C3069.m8089(), (Class<?>) Widget5.class);
                intent.setPackage(C3069.m8089().getPackageName());
                intent.setAction(Widget5.f4844);
                C3069.m8089().sendBroadcast(intent);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾﹳ$ʼ, reason: contains not printable characters */
        class RunnableC3336 implements Runnable {
            RunnableC3336() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8120(11);
                C3069.f9261.m8396(true);
                C3069.f9261.m8397(C2604.m7144(R.string.wait));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾﹳ$ʽ, reason: contains not printable characters */
        class RunnableC3337 implements Runnable {
            RunnableC3337() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.f9249.notifyDataSetChanged();
                Intent intent = new Intent(C3069.m8089(), (Class<?>) Widget5.class);
                intent.setPackage(C3069.m8089().getPackageName());
                intent.setAction(Widget5.f4844);
                C3069.m8089().sendBroadcast(intent);
            }
        }

        RunnableC3334() {
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0046  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 315
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p085.C3069.RunnableC3334.run():void");
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾﹶ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3338 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾﹶ$ʻ, reason: contains not printable characters */
        class RunnableC3339 implements Runnable {
            RunnableC3339() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if ((C2604.m7069("/system/framework/core.jar") == null || C2604.m7055().equals("ART")) && (!C2604.m7173() || C3069.f9284 < 20)) {
                    return;
                }
                C3069.f9303 = true;
                C3069.f9306 = true;
                C3069.this.m8163("_patch1");
            }
        }

        DialogInterfaceOnClickListenerC3338() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.m8116(new RunnableC3339());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾﾞ, reason: contains not printable characters */
    class RunnableC3340 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9738;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾﾞ$ʻ, reason: contains not printable characters */
        class RunnableC3341 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʾﾞ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3342 implements Runnable {
                RunnableC3342() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ArrayAdapter arrayAdapter = C3069.f9249;
                        if (arrayAdapter != null) {
                            arrayAdapter.notifyDataSetChanged();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            RunnableC3341() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.f9230 != null) {
                    C3069.m8114(new RunnableC3342());
                }
            }
        }

        RunnableC3340(String str) {
            this.f9738 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            new C2604("").m7366("pm disable " + this.f9738);
            C3069.m8114(new RunnableC3341());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿ, reason: contains not printable characters */
    class RunnableC3343 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9742;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿ$ʻ, reason: contains not printable characters */
        class CallableC3344 implements Callable<Boolean> {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ C3841 f9744;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3345 implements Runnable {
                RunnableC3345() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    ArrayAdapter<C3841> arrayAdapter;
                    C3841 c3841 = CallableC3344.this.f9744;
                    if (c3841 == null || (arrayAdapter = c3841.f10543) == null) {
                        return;
                    }
                    arrayAdapter.notifyDataSetChanged();
                }
            }

            CallableC3344(C3841 c3841) {
                this.f9744 = c3841;
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                boolean z = false;
                String[] strArr = {"com.android.vending.licensing.ServerManagedPolicy.xml", "com.google.android.vending.licensing.ServerManagedPolicy.xml"};
                String strM7059 = C2604.m7059(C3069.f9238.f10070);
                for (int i = 0; i < 2; i++) {
                    String str = strArr[i];
                    if (C2604.m7015(strM7059 + InternalZipConstants.ZIP_FILE_SEPARATOR + "shared_prefs" + InternalZipConstants.ZIP_FILE_SEPARATOR + str)) {
                        C3069.f9357 = new File(strM7059 + InternalZipConstants.ZIP_FILE_SEPARATOR + "shared_prefs" + InternalZipConstants.ZIP_FILE_SEPARATOR + str);
                    } else {
                        if (C2604.m7015("/dbdata/databases/" + RunnableC3343.this.f9742.f10070 + InternalZipConstants.ZIP_FILE_SEPARATOR + "shared_prefs" + InternalZipConstants.ZIP_FILE_SEPARATOR + str)) {
                            C3069.f9357 = new File("/dbdata/databases/" + RunnableC3343.this.f9742.f10070 + InternalZipConstants.ZIP_FILE_SEPARATOR + "shared_prefs" + InternalZipConstants.ZIP_FILE_SEPARATOR + str);
                        }
                    }
                    z = true;
                    break;
                }
                C3069.m8114(new RunnableC3345());
                return Boolean.valueOf(z);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿ$ʼ, reason: contains not printable characters */
        class RunnableC3346 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ ArrayList f9747;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿ$ʼ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3347 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3347() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (i != -1) {
                        return;
                    }
                    C3651.m8321(RunnableC3346.this.f9747, false);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿ$ʼ$ʼ, reason: contains not printable characters */
            class C3348 implements CompoundButton.OnCheckedChangeListener {
                C3348() {
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (z) {
                        C3069.m8088().edit().putBoolean("warning_system_apps", false).commit();
                    } else {
                        C3069.m8088().edit().putBoolean("warning_system_apps", true).commit();
                    }
                }
            }

            RunnableC3346(ArrayList arrayList) {
                this.f9747 = arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
                if (!RunnableC3343.this.f9742.f10085) {
                    C3651.m8321(this.f9747, false);
                    return;
                }
                DialogInterfaceOnClickListenerC3347 dialogInterfaceOnClickListenerC3347 = new DialogInterfaceOnClickListenerC3347();
                if (C3069.m8088().getBoolean("warning_system_apps", true)) {
                    C2604.m7277(C2604.m7144(R.string.warning), C2604.m7144(R.string.dialog_system), C2604.m7144(R.string.warning_superSu_mount_name_space_separation_3), new C3348(), false, dialogInterfaceOnClickListenerC3347, null, null, false);
                } else if (C3069.f9230 != null) {
                    C3651.m8321(this.f9747, false);
                }
            }
        }

        RunnableC3343(C3591 c3591) {
            this.f9742 = c3591;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList();
            if (C3069.f9268) {
                arrayList.add(new C3841(R.string.contextmultipatch, 0, "#9999cc", R.drawable.context_deodex));
                if (this.f9742.f10080) {
                    arrayList.add(new C3841(R.string.contextcustompatch, 0, "#ffff99", R.drawable.context_custom_patch));
                }
                C3841 c3841 = new C3841(R.string.new_method_lvl, 0, "#66cc66", R.drawable.context_lvl);
                c3841.m8379(new CallableC3344(c3841));
                arrayList.add(c3841);
                arrayList.add(new C3841(R.string.contextignore, 0, "#66cc66", R.drawable.context_lvl));
                arrayList.add(new C3841(R.string.contextads, 0, "#99cccc", R.drawable.context_ads));
                arrayList.add(new C3841(R.string.context_support_patch, 0, "#66cc66", R.drawable.context_lvl));
                arrayList.add(new C3841(R.string.context_change_components_menu, 0, "#cc99cc", R.drawable.context_permissions));
            }
            if (C3069.f9268) {
                arrayList.add(new C3841(R.string.createapk, 0, "#ffcc66", R.drawable.context_create_apk));
            }
            if (C3069.f9268) {
                C3591 c3591 = this.f9742;
                boolean z = c3591.f10085;
                if (!z || (z && c3591.f10091.startsWith("/data/app/"))) {
                    arrayList.add(new C3841(R.string.contextreinstall, 0, "#9999cc", R.drawable.context_deodex));
                }
                if (this.f9742.f10086) {
                    arrayList.add(new C3841(R.string.contextdeodex, 0, "#9999cc", R.drawable.context_deodex));
                }
                try {
                    for (File file : C3069.this.mo1909().getDir("bootlist", 0).listFiles()) {
                        if (file.getName().equals(this.f9742.f10070)) {
                            arrayList.add(new C3841(R.string.context_remove_patch_boot, 0, "#8f8f8f", R.drawable.context_patch_reboot));
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                C3591 c35912 = this.f9742;
                if (!c35912.f10085 && c35912.f10080) {
                    arrayList.add(new C3841(R.string.contextboot, 0, "#8f8f8f", R.drawable.context_patch_reboot));
                }
            }
            C3069.m8114(new RunnableC3346(arrayList));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʻ, reason: contains not printable characters */
    class RunnableC3349 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9751;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʻ$ʻ, reason: contains not printable characters */
        class RunnableC3350 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʻ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3351 implements Runnable {
                RunnableC3351() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ArrayAdapter arrayAdapter = C3069.f9249;
                        if (arrayAdapter != null) {
                            arrayAdapter.notifyDataSetChanged();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            RunnableC3350() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Context contextM8089 = C3069.m8089();
                String str = C3069.f9222;
                C2604.m7296(contextM8089, str, str);
                if (C3069.f9230 != null) {
                    C3069.m8114(new RunnableC3351());
                }
            }
        }

        RunnableC3349(String str) {
            this.f9751 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            new C2604("").m7366("pm enable " + this.f9751);
            C3069.m8114(new RunnableC3350());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʼ, reason: contains not printable characters */
    class RunnableC3352 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʼ$ʻ, reason: contains not printable characters */
        class RunnableC3353 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʼ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3354 implements Runnable {

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʼ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                class RunnableC3355 implements Runnable {
                    RunnableC3355() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ArrayAdapter arrayAdapter = C3069.f9249;
                            if (arrayAdapter != null) {
                                arrayAdapter.notifyDataSetChanged();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }

                RunnableC3354() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Context contextM8089 = C3069.m8089();
                    String str = C3069.f9222;
                    C2604.m7296(contextM8089, str, str);
                    if (C3069.f9230 != null) {
                        C3069.m8114(new RunnableC3355());
                    }
                }
            }

            RunnableC3353() {
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                C2604.m7164(C3069.f9235 + "/pinapp.apk", "", true, false);
                C3069.m8114(new RunnableC3354());
            }
        }

        RunnableC3352() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            File file = new File(C3069.f9235 + "/pinapp.apk");
            File file2 = new File(C3069.f9236 + "/tmp/pinapp.apk");
            if (C3069.f9268) {
                new Thread(new RunnableC3353()).start();
                return;
            }
            C2604.m6986(file, file2);
            if (file.exists() && file2.exists() && file.length() == file2.length()) {
                C2604.m7163(C3069.f9244, file2, Integer.valueOf(C3069.f9386));
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʽ, reason: contains not printable characters */
    class RunnableC3356 implements Runnable {
        RunnableC3356() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2604.m7003();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʾ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3357 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʾ$ʻ, reason: contains not printable characters */
        class RunnableC3358 implements Runnable {
            RunnableC3358() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String strM7366 = new C2604("").m7366("pm uninstall com.android.vending.billing.InAppBillingService.COIN");
                new C2604("w").m7365(4000L);
                C3069.m8102("uninstall results:" + strM7366);
                C3069.m8102("uninstall results errors:" + C3069.f9283);
                try {
                    C3069.m8092().getPackageInfo("com.android.vending.billing.InAppBillingService.COIN", 0);
                    C2604.m7304(App.MainActivity, "com.android.vending.billing.InAppBillingService.COIN", null);
                } catch (PackageManager.NameNotFoundException unused) {
                    System.exit(0);
                }
            }
        }

        DialogInterfaceOnClickListenerC3357() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (C3069.f9268) {
                new Thread(new RunnableC3358()).start();
            } else {
                C2604.m7304(App.MainActivity, "com.android.vending.billing.InAppBillingService.COIN", null);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʿ, reason: contains not printable characters */
    class RunnableC3359 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9762;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean f9763;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʿ$ʻ, reason: contains not printable characters */
        class RunnableC3360 implements Runnable {
            RunnableC3360() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069 c3069 = C3069.this;
                c3069.m8123(c3069.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.no_space_in_system));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʿ$ʼ, reason: contains not printable characters */
        class RunnableC3361 implements Runnable {
            RunnableC3361() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.unknown_error));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʿ$ʽ, reason: contains not printable characters */
        class RunnableC3362 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿʿ$ʽ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3363 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3363() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    C2604.m7220();
                }
            }

            RunnableC3362() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.f9238 != null) {
                    C3069.m8088().edit().remove(C3069.f9238.f10070).commit();
                    C3069.f9237.m8282(C3069.f9238.f10070);
                    C3069.f9237.notifyDataSetChanged();
                    C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.system_app_change), new DialogInterfaceOnClickListenerC3363(), null, null);
                }
                C3069.m8111(11);
            }
        }

        RunnableC3359(String str, boolean z) {
            this.f9762 = str;
            this.f9763 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C2604.m7198(this.f9762);
                C3069.f9393 = C2604.m7333(C2604.m7105(this.f9762, true));
                C3069.m8102("sys:" + C3069.f9393);
                C3069.f9394 = C2604.m7241(C1762.class, this.f9762).replaceAll("\n", "");
                C3069.m8102("magisk:" + C3069.f9394);
                String strM7366 = new C2604("").m7366(C3069.f9269 + C1631.class.getName() + " " + this.f9762 + " " + C3069.m8092().getPackageInfo(this.f9762, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir + " " + C2604.m7059(this.f9762) + " " + C3069.f9392 + " " + C3069.f9393 + " " + C3069.f9394 + " " + this.f9763 + "\n");
                StringBuilder sb = new StringBuilder();
                sb.append("");
                sb.append(strM7366);
                C3069.m8102(sb.toString());
                if (strM7366.contains("In /system space not found!")) {
                    C3069.m8114(new RunnableC3360());
                } else {
                    C3069.m8114(new RunnableC3362());
                }
            } catch (Exception e) {
                e.printStackTrace();
                C3069.m8114(new RunnableC3361());
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿˆ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3364 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿˆ$ʻ, reason: contains not printable characters */
        class RunnableC3365 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿˆ$ʻ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3366 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3366() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    C2604.m7220();
                }
            }

            RunnableC3365() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (new C2604().m7366("pm uninstall com.google.android.art").toLowerCase().contains("success") || C3069.f9283.toLowerCase().contains("success")) {
                    C2604.m7272(C2604.m7144(R.string.warning), C2604.m7144(R.string.delete_apex_update), C2604.m7144(R.string.reboot), new DialogInterfaceOnClickListenerC3366(), null, null, false);
                } else {
                    C3069.m8122(C2604.m7144(R.string.information), C2604.m7144(R.string.dialog_android_art_update_remove_no_update));
                }
            }
        }

        DialogInterfaceOnClickListenerC3364() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.m8116(new RunnableC3365());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿˈ, reason: contains not printable characters */
    class RunnableC3367 implements Runnable {
        RunnableC3367() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3033 c3033;
            if (C2604.m7168(C3069.f9267) && C2604.m7047(new File(C3069.f9267)) == null) {
                C2604.m7280(C3069.f9230.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.installer_error_bad_apks_file));
                return;
            }
            try {
                c3033 = new C3033(C3069.m8089(), new File(C3069.f9267), false);
            } catch (Throwable th) {
                th.printStackTrace();
                c3033 = null;
            }
            if (c3033 == null) {
                c3033 = new C3033("unknown", "unknown", new File(C3069.f9267));
            }
            C3069.m8111(7);
            C3069.m8128(c3033, false);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿˉ, reason: contains not printable characters */
    class RunnableC3368 implements Runnable {
        RunnableC3368() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3033 c3033 = new C3033(C3069.m8089(), new File(C3069.f9267), false);
            C3069.m8111(7);
            C3069.this.m8237(c3033, false);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿˊ, reason: contains not printable characters */
    class RunnableC3369 implements Runnable {
        RunnableC3369() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2604.m7168(C3069.f9267) && C2604.m7047(new File(C3069.f9267)) == null) {
                C2604.m7280(C3069.f9230.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.installer_error_bad_apks_file));
            } else {
                C3069.this.m8159();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿˋ, reason: contains not printable characters */
    class RunnableC3370 implements Runnable {
        RunnableC3370() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2604.m7168(C3069.f9267) && C2604.m7047(new File(C3069.f9267)) == null) {
                C2604.m7280(C3069.f9230.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.installer_error_bad_apks_file));
                return;
            }
            C3033 c3033 = new C3033(C3069.m8089(), new File(C3069.f9267), false);
            C3069.m8111(7);
            C3069.this.m8238(c3033);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿˎ, reason: contains not printable characters */
    class RunnableC3371 implements Runnable {
        RunnableC3371() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.this.m8236(new C3033(C3069.m8089(), new File(C3069.f9267), false));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿˏ, reason: contains not printable characters */
    class RunnableC3372 implements Runnable {
        RunnableC3372() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2604.m7168(C3069.f9267) && C2604.m7047(new File(C3069.f9267)) == null) {
                C2604.m7280(C3069.f9230.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.installer_error_bad_apks_file));
            } else {
                C3069.this.m8225();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿˑ, reason: contains not printable characters */
    class RunnableC3373 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f9778;

        RunnableC3373(ArrayList arrayList) {
            this.f9778 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8101(this.f9778, true, false, false);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿי, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3374 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC3374() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.this.m8201();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿـ, reason: contains not printable characters */
    class C3375 implements ExpandableListView.OnChildClickListener {
        C3375() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.widget.ExpandableListView.OnChildClickListener
        public boolean onChildClick(ExpandableListView expandableListView, View view, int i, int i2, long j) throws Throwable {
            if (C3069.m8088().getBoolean("vibration", false)) {
                Vibrator vibrator = (Vibrator) C3069.this.mo1909().getSystemService("vibrator");
                C3069.f9332 = vibrator;
                vibrator.vibrate(50L);
            }
            C3069.f9238 = C3069.f9237.m8277(i);
            switch (C3069.f9237.getChild(i, i2).intValue()) {
                case R.string.advanced_menu /* 2131820586 */:
                    C3069.this.m8155();
                    return false;
                case R.string.app_dialog_no_root_app_control /* 2131820604 */:
                    C3069.this.m8231();
                    return false;
                case R.string.app_info /* 2131820606 */:
                    C3651.m8356(null);
                    return false;
                case R.string.cleardata /* 2131820702 */:
                    C3069.this.m8141();
                    return false;
                case R.string.context_add_app_for_zygisk_purchaces /* 2131820711 */:
                    C3069.this.m8210(R.string.context_add_app_for_zygisk_purchaces);
                    return false;
                case R.string.context_ignor_app_for_zygisk_purchaces /* 2131820739 */:
                    C3069.this.m8210(R.string.context_ignor_app_for_zygisk_purchaces);
                    return false;
                case R.string.context_tools /* 2131820764 */:
                    C3069.this.m8156();
                    return false;
                case R.string.contextlaunchapp /* 2131820801 */:
                    C3069.this.m8187();
                    return false;
                case R.string.install_app_for_user /* 2131821219 */:
                    C3069.m8100();
                    return false;
                case R.string.menu_close_application /* 2131821355 */:
                    C3069.this.m8142();
                    return false;
                case R.string.move_to_internal /* 2131821409 */:
                    C3069.this.m8191();
                    return false;
                case R.string.move_to_sdcard /* 2131821411 */:
                    C3069.this.m8192();
                    return false;
                case R.string.uninstallapp /* 2131821754 */:
                    C3069.this.m8229();
                    return false;
                default:
                    return false;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿᐧ, reason: contains not printable characters */
    class C3377 implements ExpandableListView.OnGroupClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿᐧ$ʻ, reason: contains not printable characters */
        class RunnableC3378 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ int f9784;

            RunnableC3378(int i) {
                this.f9784 = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.f9243.setSelection(this.f9784);
            }
        }

        C3377() {
        }

        @Override // android.widget.ExpandableListView.OnGroupClickListener
        public boolean onGroupClick(ExpandableListView expandableListView, View view, int i, long j) {
            C3069.m8102(expandableListView.getItemAtPosition(i));
            C3069.m8102(Integer.valueOf(i));
            C3069.f9238 = C3069.f9237.m8277(i);
            C3069.m8085();
            if (expandableListView.isGroupExpanded(i)) {
                expandableListView.collapseGroup(i);
                return true;
            }
            expandableListView.expandGroup(i);
            if (C3069.f9284 > 7) {
                expandableListView.smoothScrollToPosition(i);
                return true;
            }
            C3069.f9243.clearFocus();
            C3069.f9243.post(new RunnableC3378(i));
            return true;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿᴵ, reason: contains not printable characters */
    class C3379 implements AdapterView.OnItemLongClickListener {
        C3379() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (C3069.m8088().getBoolean("vibration", false)) {
                Vibrator vibrator = (Vibrator) C3069.this.mo1909().getSystemService("vibrator");
                C3069.f9332 = vibrator;
                vibrator.vibrate(50L);
            }
            try {
                C3069.f9238 = (C3591) adapterView.getItemAtPosition(i);
                C3069.this.m8151();
            } catch (Exception e) {
                C3069.m8102("LuckyPatcher (Context menu long click): " + e);
                e.printStackTrace();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿᵎ, reason: contains not printable characters */
    class C3380 implements ExpandableListView.OnGroupClickListener {
        C3380() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.widget.ExpandableListView.OnGroupClickListener
        public boolean onGroupClick(ExpandableListView expandableListView, View view, int i, long j) throws Throwable {
            C3036 c3036M8062 = C3069.f9321.getGroup(i);
            if (c3036M8062.f9155.size() != 0 && c3036M8062.f9157 != 1) {
                return false;
            }
            int i2 = c3036M8062.f9157;
            if (i2 != 1) {
                if (i2 == 2) {
                    switch (c3036M8062.f9153) {
                        case R.string.aboutmenu /* 2131820578 */:
                            C3069.this.m8226();
                            break;
                        case R.string.change_lp_name /* 2131820688 */:
                            C3069.this.m8138();
                            break;
                        case R.string.days_on_up /* 2131820910 */:
                            C3069.this.m8136();
                            break;
                        case R.string.dir_change /* 2131820925 */:
                            C3069.this.m8137();
                            break;
                        case R.string.export_settings /* 2131820987 */:
                            C2604.m7018();
                            break;
                        case R.string.help /* 2131821046 */:
                            C3651.m8315();
                            break;
                        case R.string.import_settings /* 2131821205 */:
                            C2604.m7159();
                            break;
                        case R.string.langmenu /* 2131821308 */:
                            C3069.this.m8214();
                            break;
                        case R.string.reset_dialog_settings /* 2131821603 */:
                            C3651.m8327();
                            break;
                        case R.string.sendlog /* 2131821621 */:
                            C3069.this.m8216();
                            break;
                        case R.string.update_lp /* 2131821763 */:
                            if (C3069.f9230 != null) {
                                C3069.this.m8212();
                            }
                            break;
                    }
                } else if (i2 != 3) {
                    C3069.this.m8210(c3036M8062.f9153);
                } else {
                    C3069.m8114(c3036M8062.f9159);
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿᵔ, reason: contains not printable characters */
    class C3381 implements ExpandableListView.OnChildClickListener {
        C3381() {
        }

        @Override // android.widget.ExpandableListView.OnChildClickListener
        public boolean onChildClick(ExpandableListView expandableListView, View view, int i, int i2, long j) throws Throwable {
            C3069.this.m8210(((Integer) C3069.f9321.getGroup(i).f9155.get(i2)).intValue());
            return false;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿᵢ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC3382 implements DialogInterface.OnCancelListener {
        DialogInterfaceOnCancelListenerC3382() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿⁱ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3383 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC3383() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (!new File(C3069.f9236 + "/Changes/changelog.txt").exists()) {
                C3069.m8122(C2604.m7144(R.string.changelog), C2604.m7144(R.string.not_found_changelog));
                return;
            }
            C3069.m8122(C2604.m7144(R.string.changelog), C2604.m7219(new File(C3069.f9236 + "/Changes/changelog.txt")));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿﹳ, reason: contains not printable characters */
    class AsyncTaskC3384 extends AsyncTask<Void, Void, Boolean> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        ProgressDialog f9791;

        AsyncTaskC3384() {
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            ProgressDialog progressDialog = new ProgressDialog(C3069.f9244);
            this.f9791 = progressDialog;
            progressDialog.setTitle("Progress");
            this.f9791.setMessage(C2604.m7144(R.string.collect_logs));
            this.f9791.setIndeterminate(true);
            this.f9791.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Boolean doInBackground(Void... voidArr) {
            try {
                if (C3069.f9272 == null) {
                    C3069.f9272 = new C3034();
                }
                return Boolean.valueOf(C3069.f9272.m8057(C3069.m8089(), true));
            } catch (Exception e) {
                e.printStackTrace();
                return Boolean.FALSE;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            try {
                ProgressDialog progressDialog = this.f9791;
                if (progressDialog != null && progressDialog.isShowing()) {
                    this.f9791.dismiss();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!bool.booleanValue()) {
                AlertDialog.Builder builder = new AlertDialog.Builder(C3069.f9244);
                builder.setTitle("Error").setMessage(C2604.m7144(R.string.error_collect_logs)).setNegativeButton("OK", (DialogInterface.OnClickListener) null);
                builder.create().show();
                return;
            }
            C3069.m8102(Integer.valueOf(C3069.f9273));
            C3069.m8102(Integer.valueOf(C3069.m8088().getInt("http_versionCode", 0)));
            if (C3069.f9273 < C3069.m8088().getInt("http_versionCode", 0)) {
                AlertDialog.Builder builder2 = new AlertDialog.Builder(C3069.f9244);
                builder2.setTitle(C2604.m7144(R.string.warning)).setMessage(C2604.m7144(R.string.dont_send_log_please_update_lp)).setNegativeButton("OK", (DialogInterface.OnClickListener) null);
                builder2.create().show();
                return;
            }
            if (!C2604.m7209(C3069.f9244)) {
                AlertDialog.Builder builder3 = new AlertDialog.Builder(C3069.f9244);
                builder3.setTitle(C2604.m7144(R.string.warning)).setMessage(C2604.m7144(R.string.dont_send_log_lp_modified)).setNegativeButton("OK", (DialogInterface.OnClickListener) null);
                builder3.create().show();
                return;
            }
            try {
                C3069.f9272.m8058(C3069.m8089(), "lp.chelpus@gmail.com", "Error Log " + C3069.f9258, "Lucky Patcher " + C3069.m8092().getPackageInfo(C3069.f9230.mo1909().getPackageName(), ItemType.CLASS_DATA_ITEM).versionName);
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿﹶ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3385 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ EditTextFix f9793;

        DialogInterfaceOnClickListenerC3385(EditTextFix editTextFix) {
            this.f9793 = editTextFix;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            Editable text = this.f9793.getText();
            if (C3069.this.m8103(text)) {
                C3069.m8088().edit().putInt("days_on_up", Integer.valueOf(text.toString()).intValue()).commit();
                C3069.m8088().edit().putBoolean("settings_change", true).commit();
                C3069.m8088().edit().putBoolean("lang_change", true).commit();
                C3069.f9228 = true;
                C3069.f9285 = Integer.valueOf(text.toString()).intValue();
                C3069.m8117(true);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿﾞ, reason: contains not printable characters */
    class C3386 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f9795;

        C3386(boolean[] zArr) {
            this.f9795 = zArr;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                this.f9795[0] = true;
            } else {
                this.f9795[0] = false;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆ, reason: contains not printable characters */
    class RunnableC3387 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9797;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆ$ʻ, reason: contains not printable characters */
        class RunnableC3388 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ ArrayList f9799;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆ$ʻ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3389 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3389() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (i != -1) {
                        return;
                    }
                    C3651.m8321(RunnableC3388.this.f9799, false);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆ$ʻ$ʼ, reason: contains not printable characters */
            class C3390 implements CompoundButton.OnCheckedChangeListener {
                C3390() {
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (z) {
                        C3069.m8088().edit().putBoolean("warning_system_apps", false).commit();
                    } else {
                        C3069.m8088().edit().putBoolean("warning_system_apps", true).commit();
                    }
                }
            }

            RunnableC3388(ArrayList arrayList) {
                this.f9799 = arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
                if (!RunnableC3387.this.f9797.f10085) {
                    C3651.m8321(this.f9799, false);
                    return;
                }
                DialogInterfaceOnClickListenerC3389 dialogInterfaceOnClickListenerC3389 = new DialogInterfaceOnClickListenerC3389();
                if (C3069.m8088().getBoolean("warning_system_apps", true)) {
                    C2604.m7277(C2604.m7144(R.string.warning), C2604.m7144(R.string.dialog_system), C2604.m7144(R.string.warning_superSu_mount_name_space_separation_3), new C3390(), false, dialogInterfaceOnClickListenerC3389, null, null, false);
                } else if (C3069.f9230 != null) {
                    C3651.m8321(this.f9799, false);
                }
            }
        }

        RunnableC3387(C3591 c3591) {
            this.f9797 = c3591;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            ArrayList arrayList = new ArrayList();
            if (!this.f9797.f10085) {
                arrayList.add(new C3841(R.string.cloneApplication, 0, "#ffcc66", R.mipmap.clone));
            }
            try {
                C2732 c2732 = new C2732(C3069.m8089(), this.f9797.f10070, false);
                if (this.f9797.f10083 && c2732.m7440()) {
                    arrayList.add(new C3841(R.string.context_purchases_sorter, 0, "#66cc66", R.drawable.context_permissions));
                } else {
                    arrayList.add(new C3841(R.string.context_purchases_sorter, 0, "#aaaaaa", R.drawable.context_permissions));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (this.f9797.f10083) {
                arrayList.add(new C3841(R.string.context_remove_saved_purchaces, 0, "#66cc66", R.drawable.context_lvl));
            }
            if (Zygisk.isZygiskModuleInappEnabled()) {
                if (C2604.m7181(this.f9797.f10070)) {
                    arrayList.add(new C3841(R.string.context_ignor_app_for_zygisk_purchaces, 0, "#fe6c00", R.drawable.context_lvl));
                } else {
                    arrayList.add(new C3841(R.string.context_add_app_for_zygisk_purchaces, 0, "#66cc66", R.drawable.context_lvl));
                }
            }
            if (C3069.f9268) {
                if (this.f9797.f10088) {
                    arrayList.add(new C3841(R.string.context_disable_package, 0, "#fe6c00", R.drawable.context_lvl));
                } else {
                    arrayList.add(new C3841(R.string.context_enable_package, 0, "#c2f055", R.drawable.context_patch_reboot));
                }
                if (!this.f9797.f10085) {
                    arrayList.add(new C3841(R.string.make_app_a_sys, 0, "#cccccc", R.drawable.move_to));
                    arrayList.add(new C3841(R.string.move_to_sys, 0, "#cccccc", R.drawable.move_to));
                }
                try {
                    String str = C3069.m8092().getPackageInfo(this.f9797.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                    if (this.f9797.f10085 && (str.startsWith("/data/app") || str.startsWith("/mnt/") || str.startsWith("/data/priv-app"))) {
                        arrayList.add(new C3841(R.string.integrate_updates_to_system, 0, "#cccccc", R.drawable.move_to));
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
            }
            try {
                for (File file : new File(C3069.f9236 + "/Backup").listFiles()) {
                    if (file.getName().startsWith(this.f9797.f10070) || file.getName().startsWith(C2604.m6984(this.f9797.f10071))) {
                        z = true;
                        break;
                    }
                }
            } catch (Exception unused) {
                C3069.m8102("LuckyPatcher error: backup files or directory not found!");
            }
            z = false;
            boolean zM7349 = new C2604().m7349(new File(C3069.f9236 + "/Backup/Data/" + this.f9797.f10070), ".lpbkp");
            if (z || zM7349) {
                if (z) {
                    arrayList.add(new C3841(R.string.contextrestore, 0, "#cccccc", R.drawable.context_restore));
                } else if (C3069.f9268 && zM7349) {
                    arrayList.add(new C3841(R.string.contextrestore, 0, "#cccccc", R.drawable.context_restore));
                }
            }
            arrayList.add(new C3841(R.string.contextbackup, 0, "#cccccc", R.drawable.context_backup));
            if (C3069.f9268) {
                arrayList.add(new C3841(R.string.context_dexopt_app, 0, "#ffffbb", R.drawable.context_odex));
            }
            C3591 c3591 = this.f9797;
            boolean z2 = c3591.f10085;
            if ((!z2 && C3069.f9268) || (z2 && c3591.f10091.startsWith("/data/app/"))) {
                arrayList.add(new C3841(R.string.contextreinstall, 0, "#9999cc", R.drawable.context_deodex));
            }
            if (this.f9797.f10086 && C3069.f9268) {
                arrayList.add(new C3841(R.string.contextdeodex, 0, "#9999cc", R.drawable.context_deodex));
            }
            if (C3069.f9268) {
                arrayList.add(new C3841(R.string.context_files_observer, 0, "#cccccc", R.drawable.context_permissions));
            }
            arrayList.add(new C3841(R.string.open_to_GP, 0, "#cccccc", R.drawable.run));
            arrayList.add(new C3841(R.string.share_this_app, 0, "#cccccc", R.drawable.context_share));
            C3069.m8114(new RunnableC3388(arrayList));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆʻ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3391 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC3391() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.m8088().edit().putBoolean("dont_show_old_package_warning", true).commit();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆʼ, reason: contains not printable characters */
    class RunnableC3392 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Intent f9804;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆʼ$ʻ, reason: contains not printable characters */
        class C3393 implements CompoundButton.OnCheckedChangeListener {
            C3393() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    C3069.m8088().edit().putBoolean("warning_china_muiu_phone", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("warning_china_muiu_phone", true).commit();
                }
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆʼ$ʼ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3394 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3394() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                try {
                    MainActivity mainActivity = C3069.f9244;
                    if (mainActivity != null) {
                        mainActivity.startActivity(RunnableC3392.this.f9804);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    C2604.m7267(PkgName.getPkgName());
                }
            }
        }

        RunnableC3392(Intent intent) {
            this.f9804 = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2604.m7278(C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_china_devices_muiu), C2604.m7144(R.string.warning_superSu_mount_name_space_separation_3), new C3393(), false, new DialogInterfaceOnClickListenerC3394(), null, null, true);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆʽ, reason: contains not printable characters */
    class RunnableC3395 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ File[] f9808;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f9809;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆʽ$ʻ, reason: contains not printable characters */
        class RunnableC3396 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ File f9811;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ File f9812;

            RunnableC3396(File file, File file2) {
                this.f9811 = file;
                this.f9812 = file2;
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x009a A[Catch: Exception -> 0x0097, TryCatch #0 {Exception -> 0x0097, blocks: (B:3:0x0005, B:6:0x0011, B:8:0x0014, B:11:0x0021, B:13:0x0035, B:15:0x0042, B:17:0x0054, B:20:0x009a, B:21:0x00a7, B:22:0x010e, B:24:0x0119, B:26:0x012b, B:27:0x016d, B:28:0x0179), top: B:33:0x0005 }] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x016d A[Catch: Exception -> 0x0097, TryCatch #0 {Exception -> 0x0097, blocks: (B:3:0x0005, B:6:0x0011, B:8:0x0014, B:11:0x0021, B:13:0x0035, B:15:0x0042, B:17:0x0054, B:20:0x009a, B:21:0x00a7, B:22:0x010e, B:24:0x0119, B:26:0x012b, B:27:0x016d, B:28:0x0179), top: B:33:0x0005 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instruction units count: 410
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p085.C3069.RunnableC3395.RunnableC3396.run():void");
            }
        }

        RunnableC3395(File[] fileArr, boolean[] zArr) {
            this.f9808 = fileArr;
            this.f9809 = zArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!C3069.this.m8232(true, this.f9808[0].getAbsolutePath()) || this.f9808[0].getAbsolutePath().startsWith(C3069.m8089().getDir("sdcard", 0).getAbsolutePath())) {
                return;
            }
            C3069.m8088().edit().putString("path", this.f9808[0].getAbsolutePath()).commit();
            C3069.m8088().edit().putBoolean("manual_path", true).commit();
            C3069.m8088().edit().putBoolean("path_changed", true).commit();
            File file = new File(C3069.m8088().getString("basepath", "Noting"));
            File file2 = this.f9808[0];
            if (file.exists() || !this.f9809[0]) {
                C3069.m8116(new RunnableC3396(file2, file));
            } else {
                C3069.m8102("Directory does not exist.");
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆʾ, reason: contains not printable characters */
    class C3397 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f9814;

        C3397(boolean[] zArr) {
            this.f9814 = zArr;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                this.f9814[0] = true;
            } else {
                this.f9814[0] = false;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆʿ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3398 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ EditTextFix f9816;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆʿ$ʻ, reason: contains not printable characters */
        class RunnableC3399 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ Editable f9818;

            RunnableC3399(Editable editable) {
                this.f9818 = editable;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8102(this.f9818.toString());
                C3069.m8082(new File(C3069.m8089().getApplicationInfo().publicSourceDir), false, false, this.f9818.toString(), false, true);
            }
        }

        DialogInterfaceOnClickListenerC3398(EditTextFix editTextFix) {
            this.f9816 = editTextFix;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            Editable text = this.f9816.getText();
            if (text.toString().equals("")) {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.please_enter_new_name_lp));
            } else {
                C3069.m8116(new RunnableC3399(text));
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˆ, reason: contains not printable characters */
    class RunnableC3400 implements Runnable {
        RunnableC3400() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_message_for_share_app));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˈ, reason: contains not printable characters */
    class C3401 extends ArrayAdapter<String> {
        C3401(Context context, int i, List list) {
            super(context, i, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            TextView textView = (TextView) view2.findViewById(R.id.conttext);
            textView.setTextColor(-1);
            String str = (String) getItem(i);
            String[] strArrSplit = str.split("_");
            Locale locale = strArrSplit.length == 1 ? new Locale(strArrSplit[0]) : null;
            if (strArrSplit.length == 2) {
                locale = new Locale(strArrSplit[0], strArrSplit[1]);
            }
            textView.setTextAppearance(C3069.m8089(), C3069.m8094());
            textView.setText(locale.getDisplayName(locale));
            if (str.equals("be")) {
                textView.setText("Беларуская (Bełarusian)");
            }
            if (str.equals("zh_TW")) {
                textView.setText("Chinese (Taiwan)");
            }
            if (str.equals("zh_CN")) {
                textView.setText("Chinese (China)");
            }
            if (str.equals("zh_HK")) {
                textView.setText("Chinese (Hong Kong)");
            }
            if (str.equals("pt_rBR")) {
                textView.setText("Portuguese (Brazil)");
            }
            if (str.equals("pt")) {
                textView.setText("Portuguese (Portugal)");
            }
            if (str.equals("en_US")) {
                textView.setText("English (United States)");
            }
            if (str.equals("km_KH")) {
                textView.setText("Cambodia (Khmer)");
            }
            if (str.equals("ku")) {
                textView.setText(" کوردی ناوەند");
            }
            if (str.equals("lrc")) {
                textView.setText("لۊری بختیاری");
            }
            if (str.equals("tl")) {
                textView.setText("Tagalog(Philipino)");
            }
            if (str.equals("tl_PH")) {
                textView.setText("Tagalog(Philipines)");
            }
            if (str.equals("es_ES")) {
                textView.setText("Español (Latinoamérica)");
            }
            if (str.equals("es_MX")) {
                textView.setText("Español (Méjico)");
            }
            if (str.equals("ar")) {
                textView.setText("العربية(العربية)");
            }
            textView.setTypeface(null, 1);
            textView.setTextColor(-1);
            return view2;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˉ, reason: contains not printable characters */
    class C3402 implements AdapterView.OnItemClickListener {
        C3402() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3069.m8088().edit().putString("force_language", (String) adapterView.getItemAtPosition(i)).commit();
            C3069.m8088().edit().putBoolean("settings_change", true).commit();
            C3069.m8088().edit().putBoolean("lang_change", true).commit();
            C2604.m7257(App.getInstance());
            C3069.this.mo1835();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˊ, reason: contains not printable characters */
    class RunnableC3403 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˊ$ʻ, reason: contains not printable characters */
        class RunnableC3404 implements Runnable {
            RunnableC3404() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7289(C3069.f9238.f10070);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˊ$ʼ, reason: contains not printable characters */
        class RunnableC3405 implements Runnable {
            RunnableC3405() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(C3069.m8089(), C2604.m7144(R.string.error_launch), 1).show();
            }
        }

        RunnableC3403() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C3069.f9268) {
                    C3069.m8116(new RunnableC3404());
                } else {
                    C3069.this.m1887(C3069.m8092().getLaunchIntentForPackage(C3069.f9238.f10070));
                }
            } catch (Exception unused) {
                C3069.m8114(new RunnableC3405());
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˋ, reason: contains not printable characters */
    class RunnableC3406 implements Runnable {
        RunnableC3406() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C3069.f9268) {
                    C2604.m7198(C3069.m8089().getPackageManager().getPackageInfo(C3069.f9238.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.processName);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˎ, reason: contains not printable characters */
    class RunnableC3407 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˎ$ʻ, reason: contains not printable characters */
        class RunnableC3408 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˎ$ʻ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3409 implements DialogInterface.OnClickListener {

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ C3591 f9828;

                DialogInterfaceOnClickListenerC3409(C3591 c3591) {
                    this.f9828 = c3591;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (i != -1) {
                        return;
                    }
                    try {
                        C3068 c3068 = new C3068();
                        C3069.f9265 = c3068;
                        c3068.f9218 = this.f9828;
                        c3068.f9210 = C3069.m8092().getPackageInfo(this.f9828.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                        C3069.m8102("Start uninstall to " + C3069.f9265.f9210);
                    } catch (Exception unused) {
                    }
                    C3069.this.m8190(this.f9828.f10070, true);
                    try {
                        C3069.m8088().edit().remove(this.f9828.f10070).commit();
                        C3069.f9237.m8282(this.f9828.f10070);
                        C3069.f9237.m8286(this.f9828.f10070);
                    } catch (Exception unused2) {
                    }
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˎ$ʻ$ʼ, reason: contains not printable characters */
            class C3410 implements CompoundButton.OnCheckedChangeListener {
                C3410() {
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    C3069.f9392 = z;
                }
            }

            RunnableC3408() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("vibration", false)) {
                    Vibrator vibrator = (Vibrator) C3069.this.mo1909().getSystemService("vibrator");
                    C3069.f9332 = vibrator;
                    vibrator.vibrate(50L);
                }
                C3591 c3591 = C3069.f9238;
                DialogInterfaceOnClickListenerC3409 dialogInterfaceOnClickListenerC3409 = new DialogInterfaceOnClickListenerC3409(c3591);
                if (C2604.m7205()) {
                    C2604.m7277(c3591.f10071, C2604.m7144(R.string.move_to_system), C2604.m7144(R.string.option_magisk_module), new C3410(), C3069.f9392, dialogInterfaceOnClickListenerC3409, dialogInterfaceOnClickListenerC3409, null, false);
                } else {
                    C2604.m7276(c3591.f10071, C2604.m7144(R.string.move_to_system), dialogInterfaceOnClickListenerC3409, dialogInterfaceOnClickListenerC3409, null);
                }
                C2604.m7003();
            }
        }

        RunnableC3407() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.f9392 = C2604.m7187();
            C3069.m8102("useMagiskModule:" + C3069.f9392);
            C3069.m8114(new RunnableC3408());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˏ, reason: contains not printable characters */
    class RunnableC3411 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˏ$ʻ, reason: contains not printable characters */
        class RunnableC3412 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˏ$ʻ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3413 implements DialogInterface.OnClickListener {

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ C3591 f9833;

                DialogInterfaceOnClickListenerC3413(C3591 c3591) {
                    this.f9833 = c3591;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (i != -1) {
                        return;
                    }
                    try {
                        C3068 c3068 = new C3068();
                        C3069.f9265 = c3068;
                        c3068.f9218 = this.f9833;
                        c3068.f9210 = C3069.m8092().getPackageInfo(this.f9833.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                        C3069.m8102("Start uninstall to " + C3069.f9265.f9210);
                    } catch (Exception unused) {
                    }
                    C3069.this.m8190(this.f9833.f10070, false);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˏ$ʻ$ʼ, reason: contains not printable characters */
            class C3414 implements CompoundButton.OnCheckedChangeListener {
                C3414() {
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    C3069.f9392 = z;
                }
            }

            RunnableC3412() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("vibration", false)) {
                    Vibrator vibrator = (Vibrator) C3069.this.mo1909().getSystemService("vibrator");
                    C3069.f9332 = vibrator;
                    vibrator.vibrate(50L);
                }
                C3591 c3591 = C3069.f9238;
                DialogInterfaceOnClickListenerC3413 dialogInterfaceOnClickListenerC3413 = new DialogInterfaceOnClickListenerC3413(c3591);
                if (C2604.m7205()) {
                    C2604.m7277(c3591.f10071, C2604.m7144(R.string.make_app_to_system), C2604.m7144(R.string.option_magisk_module), new C3414(), C3069.f9392, dialogInterfaceOnClickListenerC3413, dialogInterfaceOnClickListenerC3413, null, false);
                } else {
                    C2604.m7276(c3591.f10071, C2604.m7144(R.string.make_app_to_system), dialogInterfaceOnClickListenerC3413, dialogInterfaceOnClickListenerC3413, null);
                }
                C2604.m7003();
            }
        }

        RunnableC3411() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.f9392 = C2604.m7187();
            C3069.m8102("useMagiskModule:" + C3069.f9392);
            C3069.m8114(new RunnableC3412());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˑ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3415 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9836;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˑ$ʻ, reason: contains not printable characters */
        class RunnableC3416 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆˑ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3417 implements Runnable {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ String f9839;

                RunnableC3417(String str) {
                    this.f9839 = str;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (this.f9839.toLowerCase().contains("sucess") || C3069.f9283.toLowerCase().contains("success")) {
                        C3069.m8122(DialogInterfaceOnClickListenerC3415.this.f9836.f10071, C2604.m7144(R.string.message_done_move_to_internal) + " " + this.f9839);
                    } else {
                        String str = C3069.f9283;
                        if (str == null || str.equals("")) {
                            C3069.f9283 = this.f9839;
                        }
                        C3069.m8122(C2604.m7144(R.string.error), C2604.m7144(R.string.message_error_move_to_internal) + C3069.f9283);
                    }
                    new C2604("w").m7365(2000L);
                    C3069.m8111(11);
                }
            }

            RunnableC3416() {
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                String strM7165;
                String str = "";
                try {
                    str = C3069.m8092().getPackageInfo(DialogInterfaceOnClickListenerC3415.this.f9836.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                    C3069.m8102("Start move to internal" + str);
                } catch (Exception unused) {
                }
                if (C2604.m7189(C3069.f9238.f10070)) {
                    ArrayList<File> arrayListM7136 = C2604.m7136(C3069.f9238.f10070);
                    arrayListM7136.add(new File(str));
                    strM7165 = C2604.m7165(null, arrayListM7136, "com.android.vending", true, false);
                } else {
                    strM7165 = C2604.m7164(str, "com.android.vending", true, false);
                }
                C3069.f9237.m8286(DialogInterfaceOnClickListenerC3415.this.f9836.f10070);
                C3069.m8114(new RunnableC3417(strM7165));
            }
        }

        DialogInterfaceOnClickListenerC3415(C3591 c3591) {
            this.f9836 = c3591;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != -1) {
                return;
            }
            C3069.m8116(new RunnableC3416());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆי, reason: contains not printable characters */
    class RunnableC3418 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ List f9841;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆי$ʻ, reason: contains not printable characters */
        class RunnableC3419 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ String f9843;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆי$ʻ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3420 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3420() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    RunnableC3419 runnableC3419 = RunnableC3419.this;
                    C3069.this.m8239(runnableC3419.f9843);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆי$ʻ$ʼ, reason: contains not printable characters */
            class DialogInterfaceOnCancelListenerC3421 implements DialogInterface.OnCancelListener {
                DialogInterfaceOnCancelListenerC3421() {
                }

                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    RunnableC3419 runnableC3419 = RunnableC3419.this;
                    C3069.this.m8239(runnableC3419.f9843);
                }
            }

            RunnableC3419(String str) {
                this.f9843 = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7275(C2604.m7144(R.string.information), C2604.m7144(R.string.message_lp_install_success_uninstall_intsaller), C2604.m7144(R.string.button_for_uninstall_intsaller), new DialogInterfaceOnClickListenerC3420(), "", null, new DialogInterfaceOnCancelListenerC3421());
            }
        }

        RunnableC3418(List list) {
            this.f9841 = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f9841.iterator();
            while (it.hasNext()) {
                String str = ((ResolveInfo) it.next()).serviceInfo.packageName;
                if (str != null && str.contains("installer")) {
                    try {
                        C3069.m8114(new RunnableC3419(str));
                        return;
                    } catch (Throwable unused) {
                        C3069.this.m8239(str);
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆـ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3422 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9847;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆـ$ʻ, reason: contains not printable characters */
        class RunnableC3423 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆـ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3424 implements Runnable {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ String f9850;

                RunnableC3424(String str) {
                    this.f9850 = str;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (this.f9850.toLowerCase().contains("sucess") || C3069.f9283.toLowerCase().contains("success")) {
                        C3069.m8122(DialogInterfaceOnClickListenerC3422.this.f9847.f10071, C2604.m7144(R.string.message_done_move_to_sdcard) + " " + this.f9850);
                    } else {
                        String str = C3069.f9283;
                        if (str == null || str.equals("")) {
                            C3069.f9283 = this.f9850;
                        }
                        C3069.m8122(C2604.m7144(R.string.error), C2604.m7144(R.string.message_error_move_to_sdcard) + C3069.f9283);
                    }
                    new C2604("w").m7365(2000L);
                    C3069.m8111(11);
                }
            }

            RunnableC3423() {
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                String strM7165;
                String str = "";
                try {
                    str = C3069.m8092().getPackageInfo(DialogInterfaceOnClickListenerC3422.this.f9847.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                    C3069.m8102("Start move to sdcard" + str);
                } catch (Exception unused) {
                }
                if (C2604.m7189(C3069.f9238.f10070)) {
                    ArrayList<File> arrayListM7136 = C2604.m7136(C3069.f9238.f10070);
                    arrayListM7136.add(new File(str));
                    strM7165 = C2604.m7165(null, arrayListM7136, "com.android.vending", false, true);
                } else {
                    strM7165 = C2604.m7164(str, "com.android.vending", false, true);
                }
                C3069.f9237.m8286(DialogInterfaceOnClickListenerC3422.this.f9847.f10070);
                C3069.m8114(new RunnableC3424(strM7165));
            }
        }

        DialogInterfaceOnClickListenerC3422(C3591 c3591) {
            this.f9847 = c3591;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != -1) {
                return;
            }
            C3069.m8116(new RunnableC3423());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆٴ, reason: contains not printable characters */
    class C3425 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f9852;

        C3425(boolean[] zArr) {
            this.f9852 = zArr;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            this.f9852[0] = z;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆᐧ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3426 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f9854;

        DialogInterfaceOnClickListenerC3426(boolean[] zArr) {
            this.f9854 = zArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.this.m8241(this.f9854[0]);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆᴵ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3427 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f9856;

        DialogInterfaceOnClickListenerC3427(boolean[] zArr) {
            this.f9856 = zArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.this.m8241(this.f9856[0]);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆᵎ, reason: contains not printable characters */
    class RunnableC3428 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆᵎ$ʻ, reason: contains not printable characters */
        class RunnableC3429 implements Runnable {
            RunnableC3429() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆᵎ$ʼ, reason: contains not printable characters */
        class RunnableC3430 implements Runnable {
            RunnableC3430() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
            }
        }

        RunnableC3428() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            try {
                try {
                    str = C3069.m8092().getPackageInfo(C3069.f9238.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                } catch (Exception e) {
                    C3069.m8102("Move to system " + e);
                    C3069.m8114(new RunnableC3429());
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                str = "";
            }
            new C2604("").m7366("pm uninstall " + C3069.f9238.f10070);
            if (!str.equals("")) {
                C2604.m7242("rm " + C2604.m7108(str, false));
            }
            C3069.m8114(new RunnableC3430());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆᵔ, reason: contains not printable characters */
    class RunnableC3431 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f9861;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆᵔ$ʻ, reason: contains not printable characters */
        class RunnableC3432 implements Runnable {
            RunnableC3432() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.unknown_error));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆᵔ$ʼ, reason: contains not printable characters */
        class RunnableC3433 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆᵔ$ʼ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3434 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3434() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    C2604.m7220();
                }
            }

            RunnableC3433() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
                C2604.m7276(C3069.f9238.f10071, C2604.m7144(R.string.well_done) + " " + C2604.m7144(R.string.integrate_updates_result_message) + " " + C2604.m7144(R.string.message_to_reboot_device), new DialogInterfaceOnClickListenerC3434(), null, null);
            }
        }

        RunnableC3431(boolean z) {
            this.f9861 = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x00b1 A[Catch: Exception -> 0x00d8, TryCatch #2 {Exception -> 0x00d8, blocks: (B:24:0x0070, B:26:0x00b1, B:28:0x00bc, B:30:0x00c4, B:32:0x00cc, B:34:0x00d4, B:37:0x00da, B:38:0x00ee), top: B:50:0x0070 }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0102  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 344
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p085.C3069.RunnableC3431.run():void");
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆᵢ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3435 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆᵢ$ʻ, reason: contains not printable characters */
        class RunnableC3436 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆᵢ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3437 implements Runnable {
                RunnableC3437() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C3069.m8088().edit().remove(C3069.f9238.f10070).commit();
                        C3069.f9237.m8285(C3069.f9238.f10070);
                        C3069.f9237.notifyDataSetChanged();
                    } catch (Exception unused) {
                    }
                }
            }

            RunnableC3436() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!C3069.f9268) {
                    C2604.m7304(C3069.f9244, C3069.f9238.f10070, Integer.valueOf(C3069.f9381));
                    return;
                }
                new C2604("").m7366("pm uninstall " + C3069.f9238.f10070);
                C3069.m8114(new RunnableC3437());
            }
        }

        DialogInterfaceOnClickListenerC3435() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.m8116(new RunnableC3436());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆⁱ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3438 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆⁱ$ʻ, reason: contains not printable characters */
        class RunnableC3439 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆⁱ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3440 implements Runnable {
                RunnableC3440() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C3069.m8088().edit().remove(C3069.f9238.f10070).commit();
                        C3069.f9237.m8285(C3069.f9238.f10070);
                        C3069.f9237.notifyDataSetChanged();
                    } catch (Exception unused) {
                    }
                }
            }

            RunnableC3439() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8102(new C2604("").m7366("cmd package install-existing " + C3069.f9238.f10070));
                try {
                    C3069.m8092().getPackageInfo(C3069.f9238.f10070, 0);
                } catch (PackageManager.NameNotFoundException unused) {
                    new C2604("").m7366("pm install -r --user " + C2604.m7035() + " " + C3069.f9238.f10091);
                    try {
                        C3069.m8092().getPackageInfo(C3069.f9238.f10070, 0);
                    } catch (PackageManager.NameNotFoundException e) {
                        e.printStackTrace();
                    }
                }
                C3069.m8114(new RunnableC3440());
            }
        }

        DialogInterfaceOnClickListenerC3438() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.m8116(new RunnableC3439());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆﹳ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3441 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆﹳ$ʻ, reason: contains not printable characters */
        class RunnableC3442 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆﹳ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3443 implements Runnable {
                RunnableC3443() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C3069.m8088().edit().remove(C3069.f9238.f10070).commit();
                        C3069.f9237.m8285(C3069.f9238.f10070);
                        C3069.f9237.notifyDataSetChanged();
                    } catch (Exception unused) {
                    }
                }
            }

            RunnableC3442() {
            }

            @Override // java.lang.Runnable
            public void run() {
                new C2604("").m7366("pm uninstall -k --user " + C2604.m7035() + " " + C3069.f9238.f10070);
                C3069.m8114(new RunnableC3443());
            }
        }

        DialogInterfaceOnClickListenerC3441() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.m8116(new RunnableC3442());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆﹶ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3444 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3591 f9874;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆﹶ$ʻ, reason: contains not printable characters */
        class RunnableC3445 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆﹶ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3446 implements Runnable {
                RunnableC3446() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(11);
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.unknown_error));
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆﹶ$ʻ$ʼ, reason: contains not printable characters */
            class RunnableC3447 implements Runnable {
                RunnableC3447() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(11);
                }
            }

            RunnableC3445() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C2604.m7198(DialogInterfaceOnClickListenerC3444.this.f9874.f10070);
                    C3069.f9233 = "";
                    C3069.f9233 = new C2604("").m7366(C3069.f9269 + C1621.class.getName() + " " + C2604.m7059(DialogInterfaceOnClickListenerC3444.this.f9874.f10070));
                } catch (Exception e) {
                    C3069.m8102("LuckyPatcher Uninstall: " + e);
                    C3069.m8114(new RunnableC3446());
                }
                C3069.m8114(new RunnableC3447());
            }
        }

        DialogInterfaceOnClickListenerC3444(C3591 c3591) {
            this.f9874 = c3591;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != -1) {
                return;
            }
            if (!C3069.f9268) {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.root_needed));
                return;
            }
            try {
                C3069.m8116(new RunnableC3445());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˆﾞ, reason: contains not printable characters */
    public static class RunnableC3448 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f9879 = false;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean f9880;

        public RunnableC3448(boolean z) {
            this.f9880 = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x00d1 A[Catch: Exception -> 0x00ac, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ac, blocks: (B:8:0x0043, B:10:0x004f, B:12:0x005f, B:14:0x0072, B:16:0x0076, B:18:0x0087, B:20:0x008a, B:27:0x00d1, B:23:0x00ae, B:24:0x00cc), top: B:47:0x0043, outer: #0 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 315
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p085.C3069.RunnableC3448.run():void");
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈ, reason: contains not printable characters */
    class RunnableC3449 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9881;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f9882;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ String f9883;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ boolean f9884;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈ$ʻ, reason: contains not printable characters */
        class RunnableC3450 implements Runnable {
            RunnableC3450() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_odex_app_impossible));
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈ$ʼ, reason: contains not printable characters */
        class RunnableC3451 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ Exception f9887;

            RunnableC3451(Exception exc) {
                this.f9887 = exc;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), this.f9887.toString());
                C3069.m8111(11);
            }
        }

        RunnableC3449(String str, String str2, String str3, boolean z) {
            this.f9881 = str;
            this.f9882 = str2;
            this.f9883 = str3;
            this.f9884 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String strM7058 = C2604.m7058(C3069.this.mo1909());
                String strM7092 = C2604.m7092(this.f9881, this.f9882);
                String strValueOf = !this.f9881.startsWith("/system/") ? String.valueOf(C3069.m8092().getPackageInfo(this.f9883, ItemType.CLASS_DATA_ITEM).applicationInfo.uid) : "0";
                C2604.m7226(this.f9881, InternalZipConstants.WRITE_MODE);
                if (new File(strM7092).exists()) {
                    new File(strM7092).delete();
                    C2604.m7242("rm " + strM7092);
                }
                if (new File(strM7092).exists()) {
                    C3069.m8102("Ne udalos udalit");
                }
                C2604.m7198(this.f9883);
                C2604.m7010();
                C2604.m7242("chown 0.0 " + strM7058 + "/dexopt-wrapper");
                C2604.m7242("chown 0:0 " + strM7058 + "/dexopt-wrapper");
                C2604.m7242("chmod 777 " + strM7058 + "/dexopt-wrapper");
                String str = this.f9884 ? "splitted" : "no_split";
                String strM7366 = new C2604("").m7366(C3069.f9269 + C1637.class.getName() + " " + this.f9881 + " " + strValueOf + " " + C2604.m7055() + " " + str);
                C3069.m8102(strM7366);
                if (strM7366.contains("chelpus_return_1") || strM7366.contains("chelpus_return_4")) {
                    new File(strM7092).delete();
                    C2604.m7242("rm " + strM7092);
                    C3069.m8111(11);
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_odex_app));
                }
                if (strM7366.contains("chelpus_return_10")) {
                    C3069.m8111(11);
                    C3069.m8114(new RunnableC3450());
                }
                if (this.f9881.startsWith("/system/")) {
                    C2604.m7242("chmod 0644 " + strM7092);
                    C2604.m7242("chown 0.0 " + strM7092);
                    C2604.m7242("chown 0:0 " + strM7092);
                } else {
                    C2604.m7242("chmod 0644 " + strM7092);
                    C2604.m7242("chown 1000." + strValueOf + " " + strM7092);
                    C2604.m7242("chown 1000:" + strValueOf + " " + strM7092);
                }
            } catch (Exception e) {
                e.printStackTrace();
                C3069.m8114(new RunnableC3451(e));
            }
            C3069.f9237.m8286(this.f9883);
            C3069.m8111(11);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʻ, reason: contains not printable characters */
    class RunnableC3452 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f9889 = false;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʻ$ʻ, reason: contains not printable characters */
        class RunnableC3453 implements Runnable {
            RunnableC3453() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.this.new AsyncTaskC3472().execute("");
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʻ$ʼ, reason: contains not printable characters */
        class RunnableC3454 implements Runnable {
            RunnableC3454() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(C3069.this.mo1909(), C2604.m7144(R.string.no_site), 0).show();
            }
        }

        RunnableC3452() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            boolean z2;
            C3069.m8102("LuckyPatcher: check new version to Internet.");
            if (C3069.m8088().getBoolean("disable_autoupdate", false) || (System.currentTimeMillis() - C3069.m8088().getLong("lastCheckUpdateTime", 0L)) / 3600000 <= 48) {
                z = false;
            } else {
                try {
                    C3069.this.f9406 = 0;
                    C2574 c2574M7121 = null;
                    try {
                        c2574M7121 = C2604.m7121(false, "Version.vers");
                        if (c2574M7121 != null) {
                            this.f9889 = false;
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            c2574M7121.m6920(byteArrayOutputStream);
                            C3069.this.f9406 = Integer.parseInt(byteArrayOutputStream.toString());
                        } else {
                            C3069.this.f9406 = 0;
                            this.f9889 = true;
                        }
                        if (c2574M7121 != null) {
                            c2574M7121.m6935();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (c2574M7121 != null) {
                            c2574M7121.m6935();
                        }
                        this.f9889 = true;
                    }
                } catch (Exception unused) {
                    C3069.m8102("LuckyPatcher: Internet permission removed from LP.");
                }
                C3069.m8088().edit();
                try {
                    if (!C3069.m8088().getBoolean("Update" + C3069.this.f9406, false)) {
                        C3069.m8088().edit().putLong("lastCheckUpdateTime", System.currentTimeMillis()).commit();
                        if (C3069.this.f9406 >= C3069.m8088().getInt("http_versionCode", 0)) {
                            C3069.m8088().edit().putInt("http_versionCode", C3069.this.f9406).commit();
                        }
                        if (C3069.this.f9406 > C3069.f9273) {
                            try {
                                C3069.m8114(new RunnableC3453());
                                if (this.f9889) {
                                    C3069.m8114(new RunnableC3454());
                                }
                                z = true;
                            } catch (Exception e2) {
                                e = e2;
                                z2 = true;
                                e.printStackTrace();
                                z = z2;
                            }
                        }
                    }
                    z = false;
                } catch (Exception e3) {
                    e = e3;
                    z2 = false;
                }
            }
            if (z || C3069.m8088().getBoolean("disable_autoupdate_custom_patches", false) || (System.currentTimeMillis() - C3069.m8088().getLong("lastCheckCustomPatchesUpdateTime", 0L)) / 3600000 < 48) {
                return;
            }
            Thread thread = new Thread(C3069.this.new RunnableC3455());
            thread.setPriority(1);
            thread.start();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʼ, reason: contains not printable characters */
    class RunnableC3455 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f9893 = false;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean f9894 = true;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʼ$ʻ, reason: contains not printable characters */
        class RunnableC3456 implements Runnable {
            RunnableC3456() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8120(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʼ$ʼ, reason: contains not printable characters */
        class RunnableC3457 implements Runnable {
            RunnableC3457() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!RunnableC3455.this.f9894) {
                    C3069.m8122(C2604.m7144(R.string.information), C2604.m7144(R.string.custom_patches_update_not_found));
                }
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʼ$ʽ, reason: contains not printable characters */
        class RunnableC3458 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ ArrayList f9898;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʼ$ʽ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3459 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3459() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    RunnableC3458 runnableC3458 = RunnableC3458.this;
                    C3069.this.m8171(runnableC3458.f9898);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʼ$ʽ$ʼ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3460 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3460() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    for (C2719 c2719 : RunnableC3458.this.f9898) {
                        C3069.m8088().edit().putInt("skip_custom_patches_update_" + c2719.f7504, c2719.f7505).commit();
                    }
                }
            }

            RunnableC3458(ArrayList arrayList) {
                this.f9898 = arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7269(C2604.m7144(R.string.update_found_title), C2604.m7144(R.string.update_custom_patches_message_1) + "\n\n" + C2604.m7144(R.string.update_custom_patches_message_2), C2604.m7144(R.string.update), new DialogInterfaceOnClickListenerC3459(), new DialogInterfaceOnClickListenerC3460(), null, true, null, 20000L);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʼ$ʾ, reason: contains not printable characters */
        class RunnableC3461 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ ArrayList f9902;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʼ$ʾ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3462 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3462() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    C3069.m8111(1);
                    RunnableC3461 runnableC3461 = RunnableC3461.this;
                    C3069.this.m8171(runnableC3461.f9902);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʼ$ʾ$ʼ, reason: contains not printable characters */
            class RunnableC3463 implements Runnable {
                RunnableC3463() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(11);
                }
            }

            RunnableC3461(ArrayList arrayList) {
                this.f9902 = arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7269(C2604.m7144(R.string.update_found_title), C2604.m7144(R.string.update_custom_patches_message_1) + "\n\n" + C2604.m7144(R.string.update_custom_patches_message_2), C2604.m7144(R.string.update), new DialogInterfaceOnClickListenerC3462(), null, null, true, new RunnableC3463(), 20000L);
            }
        }

        RunnableC3455() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:45:0x011a, code lost:
        
            r13.f9893 = true;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 348
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p085.C3069.RunnableC3455.run():void");
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʾ, reason: contains not printable characters */
    class AsyncTaskC3472 extends AsyncTask<String, Void, Boolean> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f9928 = false;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʾ$ʻ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3473 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3473() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (i != -2) {
                    if (i != -1) {
                        return;
                    }
                    C3069.this.new AsyncTaskC3464().execute("Gruzimssite");
                } else if (C3069.this.f9406 != 999) {
                    SharedPreferences.Editor editorEdit = C3069.m8088().edit();
                    editorEdit.putBoolean("Update" + C3069.this.f9406, true);
                    editorEdit.commit();
                }
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʾ$ʼ, reason: contains not printable characters */
        class RunnableC3474 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ DialogInterface.OnClickListener f9931;

            RunnableC3474(DialogInterface.OnClickListener onClickListener) {
                this.f9931 = onClickListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = C2604.m7144(R.string.new_version) + "\n\n" + C2604.m7144(R.string.begin_changelog) + " " + C3069.f9258 + "\n\nChangeLog:\n\n" + C3069.this.f9411;
                String strM7144 = C2604.m7144(R.string.update);
                DialogInterface.OnClickListener onClickListener = this.f9931;
                C2604.m7269("", str, strM7144, onClickListener, onClickListener, null, false, null, 20000L);
            }
        }

        AsyncTaskC3472() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Boolean doInBackground(String... strArr) {
            C2574 c2574M7121;
            Exception e;
            C3069.m8102("LuckyPatcher: download changelog.");
            C3069 c3069 = C3069.this;
            c3069.f9406 = 0;
            c3069.f9408 = "LuckyPatcherInstaller.apk";
            c3069.f9409 = "Lucky Patcher";
            c3069.f9410 = "package:" + C3069.f9264;
            File file = new File(new File(C3069.f9236 + "/Download/"), C3069.this.f9408);
            if (file.exists()) {
                file.delete();
            }
            C2574 c2574M71212 = null;
            try {
                c2574M7121 = C2604.m7121(false, "Version.vers");
                try {
                    if (c2574M7121 != null) {
                        this.f9928 = false;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        c2574M7121.m6920(byteArrayOutputStream);
                        C3069.this.f9406 = Integer.parseInt(byteArrayOutputStream.toString());
                        c2574M7121.m6935();
                    } else {
                        C3069.this.f9406 = 0;
                        this.f9928 = true;
                    }
                    if (c2574M7121 != null) {
                        c2574M7121.m6935();
                    }
                    if (C3069.this.f9406 >= C3069.m8088().getInt("http_versionCode", 0)) {
                        C3069.m8088().edit().putInt("http_versionCode", C3069.this.f9406).commit();
                    }
                    if (C3069.this.f9406 > C3069.f9273) {
                        try {
                            c2574M71212 = C2604.m7121(false, "Changelogs.vers");
                            if (c2574M71212 != null) {
                                this.f9928 = false;
                                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                c2574M71212.m6920(byteArrayOutputStream2);
                                C3069.this.f9411 = byteArrayOutputStream2.toString();
                                String str = C3069.this.f9411;
                                if (str != null && str.length() > 20) {
                                    C2604.m7250(new File(C3069.f9236 + "/Changes/changelog.txt"), C3069.this.f9411);
                                }
                                c2574M71212.m6935();
                            } else {
                                this.f9928 = true;
                            }
                            if (c2574M71212 != null) {
                                c2574M71212.m6935();
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            if (c2574M71212 != null) {
                                c2574M71212.m6935();
                            }
                            this.f9928 = true;
                        }
                    }
                    if (C3069.this.f9406 == 0) {
                        Thread thread = new Thread(new RunnableC3448(true));
                        thread.setPriority(1);
                        thread.start();
                    }
                    return Boolean.TRUE;
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                    if (c2574M7121 != null) {
                        c2574M7121.m6935();
                    }
                    this.f9928 = true;
                    return Boolean.TRUE;
                }
            } catch (Exception e4) {
                c2574M7121 = null;
                e = e4;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            DialogInterfaceOnClickListenerC3473 dialogInterfaceOnClickListenerC3473 = new DialogInterfaceOnClickListenerC3473();
            if (C3069.f9327) {
                return;
            }
            C3069.f9327 = true;
            if (!C3069.m8088().getBoolean("remove_ads", false)) {
                C3069.m8114(new RunnableC3474(dialogInterfaceOnClickListenerC3473));
                return;
            }
            C2604.m7272("", C2604.m7144(R.string.new_version) + "\n\n" + C2604.m7144(R.string.begin_changelog) + " " + C3069.f9258 + "\n\nChangeLog:\n\n" + C3069.this.f9411, C2604.m7144(R.string.update), dialogInterfaceOnClickListenerC3473, dialogInterfaceOnClickListenerC3473, null, false);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʿ, reason: contains not printable characters */
    public class C3475 extends TimerTask {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f9933 = false;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʿ$ʻ, reason: contains not printable characters */
        class RunnableC3476 implements Runnable {
            RunnableC3476() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.this.m8213();
            }
        }

        public C3475() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C3069.m8114(new RunnableC3476());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈˆ, reason: contains not printable characters */
    public class C3477 extends TimerTask {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f9936 = false;

        public C3477() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (C3069.f9268) {
                C3069.m8080();
                C2604.m7212();
                C3069.this.m8186();
                C3069.this.m8200();
            }
            C2604.m7211(true, false, true);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈˈ, reason: contains not printable characters */
    class RunnableC3478 implements Runnable {
        RunnableC3478() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_message_for_share_app));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈˉ, reason: contains not printable characters */
    class AsyncTaskC3479 extends AsyncTask<String, Void, Boolean> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f9938 = false;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈˉ$ʻ, reason: contains not printable characters */
        class RunnableC3480 implements Runnable {
            RunnableC3480() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(C3069.this.mo1909(), C2604.m7144(R.string.no_site), 0).show();
            }
        }

        AsyncTaskC3479() {
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            C3069.m8120(11);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Boolean doInBackground(String... strArr) {
            C3069.this.f9406 = 0;
            C2574 c2574M7121 = null;
            try {
                c2574M7121 = C2604.m7121(false, "Version.vers");
                if (c2574M7121 != null) {
                    this.f9938 = false;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    c2574M7121.m6920(byteArrayOutputStream);
                    C3069.this.f9406 = Integer.parseInt(byteArrayOutputStream.toString());
                } else {
                    C3069.this.f9406 = 0;
                    this.f9938 = true;
                }
                if (c2574M7121 != null) {
                    c2574M7121.m6935();
                }
                return Boolean.TRUE;
            } catch (Exception e) {
                e.printStackTrace();
                if (c2574M7121 != null) {
                    c2574M7121.m6935();
                }
                this.f9938 = true;
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            C3069.m8111(11);
            try {
                if (C3069.this.f9406 >= C3069.m8088().getInt("http_versionCode", 0)) {
                    C3069.m8088().edit().putInt("http_versionCode", C3069.this.f9406).commit();
                }
                if (C3069.this.f9406 == C3069.f9273) {
                    C3069.m8122(C2604.m7144(R.string.title_upd), C2604.m7144(R.string.equals_version));
                }
                if (C3069.this.f9406 == 0) {
                    C3069.m8122(C2604.m7144(R.string.title_upd), C2604.m7144(R.string.update_site_not_found));
                    Thread thread = new Thread(new RunnableC3448(true));
                    thread.setPriority(1);
                    thread.start();
                }
                C3069 c3069 = C3069.this;
                if (c3069.f9406 > C3069.f9273) {
                    c3069.m8129();
                    if (this.f9938) {
                        C3069.m8114(new RunnableC3480());
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onProgressUpdate(Void... voidArr) {
            super.onProgressUpdate(voidArr);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈˊ, reason: contains not printable characters */
    public static final class C3481 implements Comparator<C2721> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C2721 c2721, C2721 c27212) {
            if (c2721 == null || c27212 == null) {
                throw new ClassCastException();
            }
            if (c2721.f7511.equals("../")) {
                return -1;
            }
            if (c27212.f7511.equals("../")) {
                return 1;
            }
            if (C3069.f9353) {
                if (new File(c2721.f7512).isDirectory() && new File(c27212.f7512).isDirectory()) {
                    return c2721.f7512.compareToIgnoreCase(c27212.f7512);
                }
                if (new File(c2721.f7512).isDirectory() && !new File(c27212.f7512).isDirectory()) {
                    return -1;
                }
                if (!new File(c2721.f7512).isDirectory() && !new File(c27212.f7512).isDirectory()) {
                    return c2721.f7512.compareToIgnoreCase(c27212.f7512);
                }
                if (!new File(c2721.f7512).isDirectory() && new File(c27212.f7512).isDirectory()) {
                    return 1;
                }
            }
            return c2721.f7512.compareToIgnoreCase(c27212.f7512);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈˋ, reason: contains not printable characters */
    class C3482 implements Comparator<C3591> {
        C3482() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C3591 c3591, C3591 c35912) {
            if (c3591 == null || c35912 == null) {
                throw new ClassCastException();
            }
            boolean z = c3591.f10073;
            if (!z && !c35912.f10073) {
                return c3591.toString().compareToIgnoreCase(c35912.toString());
            }
            int iCompareTo = Integer.valueOf(z ? 0 : 200).compareTo(Integer.valueOf(c35912.f10073 ? 0 : 200));
            return (iCompareTo == 0 && iCompareTo == 0) ? c3591.toString().compareToIgnoreCase(c35912.toString()) : iCompareTo;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈˎ, reason: contains not printable characters */
    final class C3483 implements Comparator<C3591> {
        C3483() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C3591 c3591, C3591 c35912) {
            if (c3591 == null || c35912 == null) {
                throw new ClassCastException();
            }
            int i = c3591.f10085 ? 250 : 200;
            int i2 = c35912.f10085 ? 250 : 200;
            if (c3591.f10082) {
                i = 4;
            }
            if (c35912.f10082) {
                i2 = 4;
            }
            if (c3591.f10083) {
                i = 3;
            }
            if (c35912.f10083) {
                i2 = 3;
            }
            if (c3591.f10081) {
                i = 2;
            }
            if (c35912.f10081) {
                i2 = 2;
            }
            if (c3591.f10080) {
                i = 1;
            }
            if (c35912.f10080) {
                i2 = 1;
            }
            if (c3591.f10073) {
                i = 0;
            }
            if (c35912.f10073) {
                i2 = 0;
            }
            if (!c3591.f10088) {
                i = 254;
            }
            if (!c35912.f10088) {
                i2 = 254;
            }
            if (c3591.f10093) {
                i = 255;
            }
            if (c35912.f10093) {
                i2 = 255;
            }
            int iCompareTo = Integer.valueOf(i).compareTo(Integer.valueOf(i2));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            try {
                return c3591.toString().compareToIgnoreCase(c35912.toString());
            } catch (NullPointerException e) {
                e.printStackTrace();
                return 0;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈˏ, reason: contains not printable characters */
    final class C3484 implements Comparator<C3591> {
        C3484() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C3591 c3591, C3591 c35912) {
            if (c3591 == null || c35912 == null) {
                throw new ClassCastException();
            }
            return Integer.valueOf(c35912.f10087).compareTo(Integer.valueOf(c3591.f10087));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈˑ, reason: contains not printable characters */
    public static final class C3485 implements Comparator<C2721> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C2721 c2721, C2721 c27212) {
            long jLastModified;
            long jLastModified2;
            if (c2721 == null || c27212 == null) {
                throw new ClassCastException();
            }
            if (c2721.f7511.equals("../")) {
                return -1;
            }
            if (c27212.f7511.equals("../")) {
                return 1;
            }
            if (!C3069.f9353 || (new File(c2721.f7512).isDirectory() && new File(c27212.f7512).isDirectory())) {
                jLastModified = new File(c27212.f7512).lastModified();
                jLastModified2 = new File(c2721.f7512).lastModified();
            } else {
                if (new File(c2721.f7512).isDirectory() && !new File(c27212.f7512).isDirectory()) {
                    return -1;
                }
                if ((new File(c2721.f7512).isDirectory() || new File(c27212.f7512).isDirectory()) && !new File(c2721.f7512).isDirectory() && new File(c27212.f7512).isDirectory()) {
                    return 1;
                }
                jLastModified = new File(c27212.f7512).lastModified();
                jLastModified2 = new File(c2721.f7512).lastModified();
            }
            return (jLastModified > jLastModified2 ? 1 : (jLastModified == jLastModified2 ? 0 : -1));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˉ, reason: contains not printable characters */
    class RunnableC3486 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f9944;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f9945;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˉ$ʻ, reason: contains not printable characters */
        class RunnableC3487 implements Runnable {
            RunnableC3487() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.unknown_error));
                } catch (Exception unused) {
                }
            }
        }

        RunnableC3486(boolean z, String str) {
            this.f9944 = z;
            this.f9945 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM7366;
            try {
                if (this.f9944) {
                    strM7366 = new C2604("").m7366("pm enable " + this.f9945);
                } else {
                    strM7366 = new C2604("").m7366("pm disable " + this.f9945);
                }
                C3069.m8102(strM7366);
                if (strM7366.contains("failed")) {
                    C3069.m8111(11);
                    C3069.m8114(new RunnableC3487());
                }
            } catch (Exception e) {
                e.printStackTrace();
                C3069.f9237.m8286(C3069.f9238.f10070);
                C3069.m8122(C2604.m7144(R.string.warning), e.toString());
                C3069.m8111(11);
            }
            C3069.f9237.m8286(C3069.f9238.f10070);
            C3069.m8111(11);
            Intent intent = new Intent(C3069.m8089(), (Class<?>) Widget2.class);
            intent.setAction(Widget2.f4815);
            C3069.m8089().sendBroadcast(intent);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˉˉ, reason: contains not printable characters */
    class RunnableC3488 implements Runnable {
        RunnableC3488() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                Toast.makeText(c3069.mo1909(), C2604.m7144(R.string.backup_done) + " " + C3069.f9236 + "/Backup/", 1).show();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˊ, reason: contains not printable characters */
    class C3489 extends ArrayAdapter<C2733> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        ArrayAdapter<C2733> f9948;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˊ$ʻ, reason: contains not printable characters */
        class ViewOnClickListenerC3490 implements View.OnClickListener {
            ViewOnClickListenerC3490() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C3069.m8102(((C2733) view.getTag()).f7642);
                new C2731(C3069.m8089(), C3069.f9238.f10070).m7430((C2733) view.getTag());
                C3489.this.f9948.remove((C2733) view.getTag());
                if (C3489.this.f9948.getCount() == 0) {
                    C3489.this.f9948.add(new C2733(C2604.m7144(R.string.empty), "", "", 0, 0));
                }
                C3489.this.f9948.notifyDataSetChanged();
            }
        }

        C3489(Context context, int i, List list) {
            super(context, i, list);
            this.f9948 = this;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            C2733 c2733 = (C2733) getItem(i);
            if (view == null) {
                view = ((LayoutInflater) C3069.m8089().getSystemService("layout_inflater")).inflate(R.layout.purchases_for_delete, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(R.id.conttext);
            Button button = (Button) view.findViewById(R.id.button_del);
            if (c2733.f7642.equals(C2604.m7144(R.string.empty)) && c2733.f7643.equals("") && c2733.f7644.equals("")) {
                button.setVisibility(8);
            } else {
                button.setTag(c2733);
                button.setOnClickListener(new ViewOnClickListenerC3490());
            }
            textView.setTextAppearance(getContext(), C3069.m8094());
            textView.setCompoundDrawablePadding((int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f));
            textView.setTextColor(-1);
            textView.setText(c2733.f7642);
            int i2 = c2733.f7645;
            if (i2 == 1 || i2 == 2) {
                textView.append(C2604.m7054("\n" + C2604.m7144(R.string.purchase_db_dialog_saved_purchase), "#AAAAAA", ""));
            }
            if (c2733.f7646 == 1) {
                textView.append(C2604.m7054("\n" + C2604.m7144(R.string.purchase_db_dialog_auto_buy), "#AAAAAA", ""));
            }
            textView.setTypeface(null, 1);
            return view;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˊˊ, reason: contains not printable characters */
    class C3491 implements Comparator<C3033> {
        C3491() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C3033 c3033, C3033 c30332) {
            return (c30332.f9145 > c3033.f9145 ? 1 : (c30332.f9145 == c3033.f9145 ? 0 : -1));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˋ, reason: contains not printable characters */
    class RunnableC3492 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˋ$ʻ, reason: contains not printable characters */
        class RunnableC3493 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ File f9953;

            RunnableC3493(File file) {
                this.f9953 = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.information), C2604.m7144(R.string.generate_log_result_message_core_oj_jar) + " " + (this.f9953.length() / 1048576) + " Mb");
            }
        }

        RunnableC3492() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2705 c2705 = new C2705();
            c2705.f7408 = true;
            c2705.f7409 = true;
            String absolutePath = "";
            for (File file : C2604.m7079(c2705)) {
                if (C2604.m7015(file.getAbsolutePath())) {
                    absolutePath = file.getAbsolutePath();
                }
            }
            try {
                C3069.m8102(absolutePath);
                new C2604("1").m7366(new String(("oatdump --oat-file=" + absolutePath + " --output=/sdcard/core-oj.oat.txt").getBytes(), "ISO-8859-1"));
            } catch (Exception e) {
                e.printStackTrace();
            }
            File file2 = new File("/sdcard/core-oj.oat.txt");
            if (file2.exists() && file2.length() > 0) {
                C3069.m8114(new RunnableC3493(file2));
            } else {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.generate_log_error_message));
                file2.delete();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˋˋ, reason: contains not printable characters */
    class RunnableC3494 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ File f9955;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˋˋ$ʻ, reason: contains not printable characters */
        class RunnableC3495 implements Runnable {
            RunnableC3495() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_restore));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˋˋ$ʼ, reason: contains not printable characters */
        class RunnableC3496 implements Runnable {
            RunnableC3496() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.f9237.m8278(C3069.f9238.f10070).f10086 = false;
                C3069.f9237.m8278(C3069.f9238.f10070).f10084 = false;
                C3069.f9237.m8280(C3069.f9238);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˋˋ$ʽ, reason: contains not printable characters */
        class RunnableC3497 implements Runnable {
            RunnableC3497() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_restore));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˋˋ$ʾ, reason: contains not printable characters */
        class RunnableC3498 implements Runnable {
            RunnableC3498() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_restore));
                C3069.m8111(11);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˋˋ$ʿ, reason: contains not printable characters */
        class RunnableC3499 implements Runnable {
            RunnableC3499() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.f9237.m8278(C3069.f9238.f10070).f10086 = false;
                C3069.f9237.m8278(C3069.f9238.f10070).f10084 = false;
                C3069.f9237.m8280(C3069.f9238);
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˋˋ$ˆ, reason: contains not printable characters */
        class RunnableC3500 implements Runnable {
            RunnableC3500() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7163(C3069.f9244, C3069.this.f9418, null);
                C3069.m8111(11);
            }
        }

        RunnableC3494(File file) {
            this.f9955 = file;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            if (C2604.m7168(this.f9955.getName())) {
                if (C3069.f9268) {
                    if (C2604.m7165(this.f9955, null, "com.android.vending", false, false).toLowerCase().contains("success")) {
                        C3069.m8088().edit().putBoolean(C3069.f9238.f10070, false).commit();
                    } else {
                        C3069.m8102("LuckyPatcher restore app: delete package for install.");
                        C2604.m7293(C3069.f9238.f10070);
                        new C2604("").m7366("pm uninstall " + C3069.f9238.f10070);
                        if (C2604.m7165(this.f9955, null, "com.android.vending", false, false).toLowerCase().contains("success")) {
                            C3069.m8088().edit().putBoolean(C3069.f9238.f10070, false).commit();
                        } else {
                            C3069.m8114(new RunnableC3495());
                        }
                        C2604.m7239(C3069.f9238.f10070);
                    }
                    try {
                        if (C3069.f9237.m8278(C3069.f9238.f10070) != null) {
                            C3069.m8114(new RunnableC3496());
                            C3069.f9237.m8286(C3069.f9238.f10070);
                        }
                        C3069.m8088().edit().remove(C3069.f9238.f10070).commit();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    C3069.m8111(11);
                    return;
                }
                return;
            }
            if (!C3069.f9268) {
                C3069.m8114(new RunnableC3500());
                return;
            }
            try {
                String str = C3069.m8092().getPackageInfo(C3069.f9238.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                C2604.m7242("rm " + C2604.m7108(str, false));
                C3069.m8102("put refferer");
                C2604.m7164(C3069.this.f9418.getAbsolutePath(), "com.android.vending", false, false);
                String str2 = C3069.m8092().getPackageInfo(C3069.f9238.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                C3069.m8102(str);
                C3069.m8102(str2);
                if (str.equals(str2)) {
                    C3069.m8102("LuckyPatcher restore app: delete package for install.");
                    C2604.m7293(C3069.f9238.f10070);
                    new C2604("").m7366("pm uninstall " + C3069.f9238.f10070);
                    C2604.m7164(C3069.this.f9418.getAbsolutePath(), "com.android.vending", false, false);
                    C2604.m7239(C3069.f9238.f10070);
                }
                C3069.m8088().edit().putBoolean(C3069.f9238.f10070, false).commit();
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
                C3069.m8114(new RunnableC3497());
            } catch (Exception e3) {
                e3.printStackTrace();
                C3069.m8114(new RunnableC3498());
            }
            try {
                if (C3069.f9237.m8278(C3069.f9238.f10070) != null) {
                    C3069.m8114(new RunnableC3499());
                    C3069.f9237.m8286(C3069.f9238.f10070);
                }
                C3069.m8088().edit().remove(C3069.f9238.f10070).commit();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            C3069.m8111(11);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˎ, reason: contains not printable characters */
    class RunnableC3501 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f9963;

        RunnableC3501(String str) {
            this.f9963 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM7366 = new C2604("").m7366("pm uninstall " + this.f9963);
            new C2604("w").m7365(4000L);
            C3069.m8102("uninstall results:" + strM7366);
            C3069.m8102("uninstall results errors:" + C3069.f9283);
            try {
                C3069.m8092().getPackageInfo(this.f9963, ItemType.CLASS_DATA_ITEM);
                C2604.m7304(App.MainActivity, this.f9963, Integer.valueOf(C3069.f9390));
            } catch (PackageManager.NameNotFoundException unused) {
                C3069 c3069 = C3069.f9230;
                if (c3069 != null) {
                    c3069.m8240();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˎˎ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3502 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3033 f9965;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˎˎ$ʻ, reason: contains not printable characters */
        class RunnableC3503 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ File f9967;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˎˎ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3504 implements Runnable {
                RunnableC3504() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.restore_data_error));
                    C3069.m8111(11);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˎˎ$ʻ$ʼ, reason: contains not printable characters */
            class RunnableC3505 implements Runnable {
                RunnableC3505() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.restore_data_error));
                    C3069.m8111(11);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˎˎ$ʻ$ʽ, reason: contains not printable characters */
            class RunnableC3506 implements Runnable {
                RunnableC3506() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.restore_data_error));
                    C3069.m8111(11);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˎˎ$ʻ$ʾ, reason: contains not printable characters */
            class RunnableC3507 implements Runnable {
                RunnableC3507() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.well_done), C2604.m7144(R.string.restore_data_success));
                    C3069.m8111(11);
                }
            }

            RunnableC3503(File file) {
                this.f9967 = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C2604.m7198(DialogInterfaceOnClickListenerC3502.this.f9965.f9136);
                    String strM7059 = C2604.m7059(DialogInterfaceOnClickListenerC3502.this.f9965.f9136);
                    int i = C3069.m8092().getPackageInfo(DialogInterfaceOnClickListenerC3502.this.f9965.f9136, ItemType.CLASS_DATA_ITEM).applicationInfo.uid;
                    String strReplace = "empty";
                    try {
                        if (C3069.f9284 > 7) {
                            strReplace = C3069.m8089().getExternalFilesDir("").getAbsolutePath().replace("/files", "").replace(C3069.m8089().getPackageName(), DialogInterfaceOnClickListenerC3502.this.f9965.f9136);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    C3069.m8102(strReplace);
                    String strM7366 = new C2604("").m7366(C3069.f9269 + C1656.class.getName() + " " + DialogInterfaceOnClickListenerC3502.this.f9965.f9136 + " " + strM7059 + " '" + this.f9967.getAbsolutePath() + "' " + i + " '" + strReplace + "'");
                    C3069.m8102(strM7366);
                    if (strM7366.contains("error")) {
                        C3069.m8114(new RunnableC3504());
                    } else {
                        C3069.m8114(new RunnableC3507());
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    e2.printStackTrace();
                    C3069.m8114(new RunnableC3505());
                } catch (Exception e3) {
                    e3.printStackTrace();
                    C3069.m8114(new RunnableC3506());
                }
            }
        }

        DialogInterfaceOnClickListenerC3502(C3033 c3033) {
            this.f9965 = c3033;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != -1) {
                return;
            }
            try {
                File file = this.f9965.f9141;
                file.mkdirs();
                C3069.m8116(new RunnableC3503(file));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˏ, reason: contains not printable characters */
    class RunnableC3508 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˏ$ʻ, reason: contains not printable characters */
        class RunnableC3509 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ File f9974;

            RunnableC3509(File file) {
                this.f9974 = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.information), C2604.m7144(R.string.generate_log_result_message_conscrypt_jar) + " " + (this.f9974.length() / 1048576) + " Mb");
            }
        }

        RunnableC3508() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2705 c2705 = new C2705();
            c2705.f7405 = true;
            c2705.f7406 = true;
            String absolutePath = "";
            for (File file : C2604.m7079(c2705)) {
                if (C2604.m7015(file.getAbsolutePath())) {
                    absolutePath = file.getAbsolutePath();
                }
            }
            try {
                C3069.m8102(absolutePath);
                new C2604("1").m7366(new String(("oatdump --oat-file=" + absolutePath + " --output=/sdcard/conscrypt.oat.txt").getBytes(), "ISO-8859-1"));
            } catch (Exception e) {
                e.printStackTrace();
            }
            File file2 = new File("/sdcard/conscrypt.oat.txt");
            if (file2.exists() && file2.length() > 0) {
                C3069.m8114(new RunnableC3509(file2));
            } else {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.generate_log_error_message));
                file2.delete();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˏˏ, reason: contains not printable characters */
    class C3510 extends ArrayAdapter<C3033> {
        C3510(Context context, int i, List list) {
            super(context, i, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            TextView textView = (TextView) view2.findViewById(R.id.conttext);
            textView.setTextAppearance(getContext(), C3069.m8094());
            textView.setCompoundDrawablePadding((int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f));
            textView.setTextColor(-1);
            C3033 c3033 = (C3033) getItem(i);
            textView.setText(C2604.m7054(C2604.m7144(R.string.context_restore_data), "#dada00", ""));
            if (c3033.f9140 > 0) {
                textView.append(C2604.m7054("\n" + C2604.m7144(R.string.restore_version) + ": " + c3033.f9139 + " " + C2604.m7144(R.string.restore_build) + ": " + c3033.f9140, "#a0a0a0", ""));
            }
            textView.append(C2604.m7054("\n" + c3033.f9144, "#a0a0a0", ""));
            textView.setTypeface(null, 1);
            return view2;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˑ, reason: contains not printable characters */
    class RunnableC3511 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˑ$ʻ, reason: contains not printable characters */
        class RunnableC3512 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ File f9978;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˑ$ʻ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3513 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3513() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    String absolutePath = RunnableC3512.this.f9978.getAbsolutePath();
                    C3069.m8102("path_to_file:" + absolutePath);
                    Intent intent = new Intent("android.intent.action.SEND");
                    Uri uriM1547 = Uri.parse("file://" + absolutePath);
                    if (C3069.f9284 >= 24) {
                        uriM1547 = FileProvider.m1547(C3069.f9244, PkgName.getPkgName() + ".provider", new File(absolutePath));
                    }
                    intent.setType("*/*");
                    intent.putExtra("android.intent.extra.STREAM", uriM1547);
                    String name = RunnableC3512.this.f9978.getName();
                    intent.setFlags(131072);
                    intent.addFlags(1);
                    MainActivity mainActivity = C3069.f9244;
                    if (mainActivity != null) {
                        mainActivity.startActivity(Intent.createChooser(intent, C2604.m7144(R.string.share) + " " + name));
                    }
                }
            }

            RunnableC3512(File file) {
                this.f9978 = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7273(C2604.m7144(R.string.information), C2604.m7144(R.string.generate_log_result_message_core_jar_zip) + " " + (this.f9978.length() / 1048576) + " Mb", C2604.m7144(R.string.share), new DialogInterfaceOnClickListenerC3513(), C2604.m7144(R.string.ok), null, null);
            }
        }

        RunnableC3511() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2705 c2705 = new C2705();
            c2705.f7404 = true;
            c2705.f7403 = true;
            String absolutePath = "";
            for (File file : C2604.m7079(c2705)) {
                if (C2604.m7015(file.getAbsolutePath())) {
                    absolutePath = file.getAbsolutePath();
                }
            }
            File file2 = new File("/sdcard/boot.oat.txt");
            File file3 = new File("/sdcard/boot.oat.txt.zip");
            File file4 = new File("/sdcard/maps");
            try {
                C3069.m8102(absolutePath);
                if (C3069.f9284 >= 26) {
                    file4.delete();
                    String strM7087 = C2604.m7087();
                    C2604.m7089();
                    C2604.m7088();
                    if (!strM7087.equals("")) {
                        absolutePath = strM7087;
                    }
                    MapParser.copyMap("self", file4);
                }
                new C2604("").m7366(new String(("oatdump --oat-file=" + absolutePath + " --output=" + file2.getAbsolutePath()).getBytes(), "ISO-8859-1"));
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!file2.exists() || file2.length() == 0) {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.generate_log_error_message));
                file2.delete();
                file4.delete();
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(file2);
            if (file4.exists()) {
                arrayList.add(file4);
            }
            C2604.m7322(arrayList, file3);
            file2.delete();
            file4.delete();
            if (file3.exists() && file3.length() > 0) {
                C3069.m8114(new RunnableC3512(file3));
            } else {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.generate_log_error_message));
                file2.delete();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˑˑ, reason: contains not printable characters */
    class RunnableC3514 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3033 f9981;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f9982;

        RunnableC3514(C3033 c3033, DialogInterface.OnClickListener onClickListener) {
            this.f9981 = c3033;
            this.f9982 = onClickListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2604.m7268(new C3006(C3069.f9230.mo1909()).m8021(C2604.m7144(R.string.warning)).m8038(C2604.m7144(R.string.backup_settings_restore_message) + " " + this.f9981.f9136 + "?").m8009(C2604.m7144(R.string.Yes), this.f9982).m8040(C2604.m7144(R.string.no), this.f9982).m8006());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$י, reason: contains not printable characters */
    class RunnableC3515 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$י$ʻ, reason: contains not printable characters */
        class RunnableC3516 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ File f9985;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$י$ʻ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3517 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3517() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    String absolutePath = RunnableC3516.this.f9985.getAbsolutePath();
                    C3069.m8102("path_to_file:" + absolutePath);
                    Intent intent = new Intent("android.intent.action.SEND");
                    Uri uriM1547 = Uri.parse("file://" + absolutePath);
                    if (C3069.f9284 >= 24) {
                        uriM1547 = FileProvider.m1547(C3069.f9244, PkgName.getPkgName() + ".provider", new File(absolutePath));
                    }
                    intent.setType("*/*");
                    intent.putExtra("android.intent.extra.STREAM", uriM1547);
                    String name = RunnableC3516.this.f9985.getName();
                    intent.setFlags(131072);
                    intent.addFlags(1);
                    MainActivity mainActivity = C3069.f9244;
                    if (mainActivity != null) {
                        mainActivity.startActivity(Intent.createChooser(intent, C2604.m7144(R.string.share) + " " + name));
                    }
                }
            }

            RunnableC3516(File file) {
                this.f9985 = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7273(C2604.m7144(R.string.information), C2604.m7144(R.string.generate_log_result_message_services_odex_zip) + " " + (this.f9985.length() / 1048576) + " Mb", C2604.m7144(R.string.share), new DialogInterfaceOnClickListenerC3517(), C2604.m7144(R.string.ok), null, null);
            }
        }

        RunnableC3515() {
        }

        @Override // java.lang.Runnable
        public void run() {
            File file = new File("/sdcard/services.odex.txt");
            File file2 = new File("/sdcard/services.odex.txt.zip");
            File file3 = new File("/sdcard/maps");
            C2705 c2705 = new C2705();
            c2705.f7411 = true;
            c2705.f7412 = true;
            String absolutePath = "";
            for (File file4 : C2604.m7079(c2705)) {
                if (C2604.m7015(file4.getAbsolutePath())) {
                    absolutePath = file4.getAbsolutePath();
                }
            }
            try {
                C3069.m8102(absolutePath);
                if (C3069.f9284 >= 26) {
                    file3.delete();
                    String strM7089 = C2604.m7089();
                    if (strM7089 != null && !strM7089.equals("") && new File(strM7089).exists()) {
                        absolutePath = strM7089;
                    }
                    C2604.m7088();
                    C2604.m7087();
                    MapParser.copyMap("self", file3);
                    List<MMapEntry> mMap = MapParser.readMMap("/\\S+" + new File(strM7089).getName(), "self");
                    if (mMap != null && mMap.size() > 0) {
                        absolutePath = mMap.get(0).path;
                    }
                }
                new C2604("").m7366(new String(("oatdump --oat-file=" + absolutePath + " --output=/sdcard/services.odex.txt").getBytes(), "ISO-8859-1"));
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!file.exists() || file.length() == 0) {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.generate_log_error_message));
                file.delete();
                file3.delete();
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(file);
            if (file3.exists()) {
                arrayList.add(file3);
            }
            if (new File("/system/framework/services.jar").exists()) {
                arrayList.add(new File("/system/framework/services.jar"));
            }
            C2604.m7322(arrayList, new File("/sdcard/services.odex.txt.zip"));
            file.delete();
            file3.delete();
            if (file2.exists() && file2.length() > 0) {
                C3069.m8114(new RunnableC3516(file2));
            } else {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.generate_log_error_message));
                file.delete();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$יי, reason: contains not printable characters */
    class RunnableC3518 implements Runnable {
        RunnableC3518() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(C3069.this.mo1909(), C2604.m7144(R.string.not_detect), 0).show();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ـ, reason: contains not printable characters */
    class RunnableC3519 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ـ$ʻ, reason: contains not printable characters */
        class RunnableC3520 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ File f9990;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ـ$ʻ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3521 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3521() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    String absolutePath = RunnableC3520.this.f9990.getAbsolutePath();
                    C3069.m8102("path_to_file:" + absolutePath);
                    Intent intent = new Intent("android.intent.action.SEND");
                    Uri uriM1547 = Uri.parse("file://" + absolutePath);
                    if (C3069.f9284 >= 24) {
                        uriM1547 = FileProvider.m1547(C3069.f9244, PkgName.getPkgName() + ".provider", new File(absolutePath));
                    }
                    intent.setType("*/*");
                    intent.putExtra("android.intent.extra.STREAM", uriM1547);
                    String name = RunnableC3520.this.f9990.getName();
                    intent.setFlags(131072);
                    intent.addFlags(1);
                    MainActivity mainActivity = C3069.f9244;
                    if (mainActivity != null) {
                        mainActivity.startActivity(Intent.createChooser(intent, C2604.m7144(R.string.share) + " " + name));
                    }
                }
            }

            RunnableC3520(File file) {
                this.f9990 = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7273(C2604.m7144(R.string.information), C2604.m7144(R.string.generate_log_result_message_framework_zip) + " " + (this.f9990.length() / 1048576) + " Mb", C2604.m7144(R.string.share), new DialogInterfaceOnClickListenerC3521(), C2604.m7144(R.string.ok), null, null);
            }
        }

        RunnableC3519() {
        }

        @Override // java.lang.Runnable
        public void run() {
            File file = new File("/sdcard/framework.txt");
            File file2 = new File("/sdcard/framework.txt.zip");
            File file3 = new File("/sdcard/maps");
            C2705 c2705 = new C2705();
            c2705.f7417 = true;
            c2705.f7418 = true;
            String absolutePath = "";
            for (File file4 : C2604.m7079(c2705)) {
                if (C2604.m7015(file4.getAbsolutePath())) {
                    absolutePath = file4.getAbsolutePath();
                }
            }
            try {
                C3069.m8102(absolutePath);
                if (C3069.f9284 >= 26) {
                    file3.delete();
                    String strM7088 = C2604.m7088();
                    C3069.m8102(strM7088);
                    if (strM7088 != null && !strM7088.equals("") && new File(strM7088).exists()) {
                        absolutePath = strM7088;
                    }
                    C2604.m7089();
                    C2604.m7087();
                    MapParser.copyMap("self", file3);
                    List<MMapEntry> mMap = MapParser.readMMap("/\\S+" + new File(strM7088).getName(), "self");
                    if (mMap != null && mMap.size() > 0) {
                        absolutePath = mMap.get(0).path;
                    }
                }
                new C2604("").m7366(new String(("oatdump --oat-file=" + absolutePath + " --output=/sdcard/framework.txt").getBytes(), "ISO-8859-1"));
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!file.exists() || file.length() == 0) {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.generate_log_error_message));
                file.delete();
                if (file3.exists()) {
                    file3.delete();
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(file);
            arrayList.add(file3);
            C2604.m7322(arrayList, file2);
            file.delete();
            file3.delete();
            if (file2.exists() && file2.length() > 0) {
                C3069.m8114(new RunnableC3520(file2));
            } else {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.generate_log_error_message));
                file.delete();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ــ, reason: contains not printable characters */
    class RunnableC3522 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String[] f9993;

        RunnableC3522(String[] strArr) {
            this.f9993 = strArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                Toast.makeText(c3069.mo1909(), C2604.m7144(R.string.backup_done) + " " + this.f9993[0], 1).show();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ٴ, reason: contains not printable characters */
    class RunnableC3523 implements Runnable {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ٴ$ʻ, reason: contains not printable characters */
        class RunnableC3524 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ٴ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3525 implements Runnable {
                RunnableC3525() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    for (String str : C2604.m7131()) {
                        try {
                            C2604.m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ٴ$ʻ$ʼ, reason: contains not printable characters */
            class C3526 extends ArrayAdapter<C3030> {

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                TextView f9997;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                TextView f9998;

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ٴ$ʻ$ʼ$ʻ, reason: contains not printable characters */
                class ViewOnClickListenerC3527 implements View.OnClickListener {

                    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ٴ$ʻ$ʼ$ʻ$ʻ, reason: contains not printable characters */
                    class RunnableC3528 implements Runnable {
                        RunnableC3528() {
                        }

                        @Override // java.lang.Runnable
                        public void run() throws Throwable {
                            String str;
                            String str2;
                            int i;
                            String str3;
                            String[] strArr;
                            String str4 = "appver2";
                            String[] strArr2 = {"appver1", "appver2", "appnewsig", "apptargetsdk30", "shareduserapp1", "shareduserapp2"};
                            int i2 = 0;
                            for (int i3 = 6; i2 < i3; i3 = 6) {
                                String str5 = strArr2[i2];
                                File file = new File(C3069.f9235 + InternalZipConstants.ZIP_FILE_SEPARATOR + str5 + ".apk");
                                str5.hashCode();
                                byte b = -1;
                                switch (str5.hashCode()) {
                                    case -2035823470:
                                        if (str5.equals("appnewsig")) {
                                            b = 0;
                                        }
                                        break;
                                    case -807645216:
                                        if (str5.equals("shareduserapp1")) {
                                            b = 1;
                                        }
                                        break;
                                    case -807645215:
                                        if (str5.equals("shareduserapp2")) {
                                            b = 2;
                                        }
                                        break;
                                    case -792940913:
                                        if (str5.equals("appver1")) {
                                            b = 3;
                                        }
                                        break;
                                    case -792940912:
                                        if (str5.equals(str4)) {
                                            b = 4;
                                        }
                                        break;
                                    case -790162331:
                                        if (str5.equals("apptargetsdk30")) {
                                            b = 5;
                                        }
                                        break;
                                }
                                switch (b) {
                                    case 0:
                                        i = R.raw.appnewsig;
                                        str3 = str4;
                                        break;
                                    case 1:
                                        i = R.raw.shareduserapp1;
                                        str3 = str4;
                                        break;
                                    case 2:
                                        i = R.raw.shareduserapp2;
                                        str3 = str4;
                                        break;
                                    case 3:
                                        i = R.raw.appver1;
                                        str3 = str4;
                                        break;
                                    case 4:
                                        i = R.raw.appver2;
                                        str3 = str4;
                                        break;
                                    case 5:
                                        i = R.raw.apptargetsdk30;
                                        str3 = str4;
                                        break;
                                    default:
                                        str3 = str4;
                                        i = 0;
                                        break;
                                }
                                long jM7118 = C2604.m7118(i);
                                if (file.exists() && file.length() == jM7118) {
                                    strArr = strArr2;
                                } else {
                                    if (file.length() != jM7118) {
                                        StringBuilder sb = new StringBuilder();
                                        strArr = strArr2;
                                        sb.append(C3069.f9235);
                                        sb.append(InternalZipConstants.ZIP_FILE_SEPARATOR);
                                        sb.append(str5);
                                        sb.append(".apk");
                                        File file2 = new File(sb.toString());
                                        if (file2.exists()) {
                                            file2.delete();
                                        }
                                        C3069.m8102("LuckyPatcher: " + str5 + " version updated. " + jM7118 + " " + file.length());
                                        if (file.exists()) {
                                            file.delete();
                                        }
                                    } else {
                                        strArr = strArr2;
                                    }
                                    try {
                                        C2604.m7120(i, new File(C3069.f9235 + InternalZipConstants.ZIP_FILE_SEPARATOR + str5 + ".apk"));
                                    } catch (Exception unused) {
                                    }
                                    C2604.m7242("chmod 06777 " + file.getAbsolutePath());
                                    C2604.m7242("chown 0.0 " + file.getAbsolutePath());
                                    C2604.m7242("chown 0:0 " + file.getAbsolutePath());
                                }
                                i2++;
                                str4 = str3;
                                strArr2 = strArr;
                            }
                            File file3 = new File(C3069.f9235 + "/appver1.apk");
                            File file4 = new File(C3069.f9235 + "/appver2.apk");
                            File file5 = new File(C3069.f9235 + "/appnewsig.apk");
                            File file6 = new File(C3069.f9235 + "/apptargetsdk30.apk");
                            File file7 = new File(C3069.f9235 + "/shareduserapp1.apk");
                            File file8 = new File(C3069.f9235 + "/shareduserapp2.apk");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (file3.exists() && file4.exists()) {
                                String strM7164 = C2604.m7164(file4.getAbsolutePath(), null, true, false);
                                if (strM7164.length() < 5) {
                                    strM7164 = strM7164 + C3069.f9283;
                                }
                                spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.message_test_pm_utility) + ": ", "#DDDDDD", ""));
                                String str6 = strM7164;
                                if (strM7164.toLowerCase().contains("success")) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("\n");
                                    str = "pm uninstall ru.test.app.lp2";
                                    sb2.append(C2604.m7144(R.string.success));
                                    sb2.append("\n\n");
                                    spannableStringBuilder.append((CharSequence) C2604.m7054(sb2.toString(), "#8BC34A", ""));
                                    spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.message_test_patch_downgrade) + ": ", "#DDDDDD", ""));
                                    String strM71642 = C2604.m7164(file3.getAbsolutePath(), null, true, false);
                                    if (strM71642.length() < 5) {
                                        strM71642 = strM71642 + C3069.f9283;
                                    }
                                    if (strM71642.toLowerCase().contains("success")) {
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.success) + "\n\n", "#8BC34A", ""));
                                    } else {
                                        C3069.f9365 = true;
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.failed) + "\n(" + strM71642.replaceAll("\n", "") + ")\n\n", "#F44336", ""));
                                    }
                                    spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.message_test_patch_signatures) + ": ", "#DDDDDD", ""));
                                    String strM71643 = C2604.m7164(file5.getAbsolutePath(), null, true, false);
                                    if (strM71643.length() < 5) {
                                        strM71643 = strM71643 + C3069.f9283;
                                    }
                                    if (strM71643.toLowerCase().contains("success")) {
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.success) + "\n\n", "#8BC34A", ""));
                                    } else {
                                        C3069.f9365 = true;
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.failed) + "\n(" + strM71643.replaceAll("\n", "") + ")\n\n", "#F44336", ""));
                                    }
                                    new C2604("").m7366("pm uninstall ru.test.app.lp");
                                    spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.message_test_patch_signatures_shareduser) + ": ", "#DDDDDD", ""));
                                    C2604.m7164(file7.getAbsolutePath(), null, true, false);
                                    String strM71644 = C2604.m7164(file8.getAbsolutePath(), null, true, false);
                                    if (strM71644.length() < 5) {
                                        strM71644 = strM71644 + C3069.f9283;
                                    }
                                    if (strM71644.toLowerCase().contains("success")) {
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.success) + "\n", "#8BC34A", ""));
                                        str2 = ")\n";
                                    } else {
                                        C3069.f9365 = true;
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append("\n");
                                        sb3.append(C2604.m7144(R.string.failed));
                                        sb3.append("\n(");
                                        sb3.append(strM71644.replaceAll("\n", ""));
                                        str2 = ")\n";
                                        sb3.append(str2);
                                        spannableStringBuilder.append((CharSequence) C2604.m7054(sb3.toString(), "#F44336", ""));
                                    }
                                    spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.message_test_patch_terget_sdk_30_installing) + ": ", "#DDDDDD", ""));
                                    new C2604("").m7366("pm uninstall ru.test.app.lp");
                                    new C2604("").m7366(str);
                                    String strM71645 = C2604.m7164(file6.getAbsolutePath(), null, true, false);
                                    if (strM71645.length() < 5) {
                                        strM71645 = strM71645 + C3069.f9283;
                                    }
                                    if (strM71645.toLowerCase().contains("success")) {
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.success) + "\n", "#8BC34A", ""));
                                    } else {
                                        C3069.f9365 = true;
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.failed) + "\n(" + strM71645.replaceAll("\n", "") + str2, "#F44336", ""));
                                    }
                                } else {
                                    str = "pm uninstall ru.test.app.lp2";
                                    C3069.f9365 = true;
                                    spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.failed) + "\n(" + str6.replaceAll("\n", "") + ")\n", "#F44336", ""));
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("\n");
                                    sb4.append(C2604.m7144(R.string.message_test_pm_utility_fail));
                                    spannableStringBuilder.append((CharSequence) C2604.m7054(sb4.toString(), "#F44336", ""));
                                }
                                new C2604("").m7366("pm uninstall ru.test.app.lp");
                                new C2604("").m7366(str);
                            }
                            C2604.m7282(C3069.f9230.mo1909(), C2604.m7144(R.string.PatchResult), spannableStringBuilder);
                        }
                    }

                    ViewOnClickListenerC3527() {
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        C3069.m8116(new RunnableC3528());
                    }
                }

                C3526(Context context, int i, List list) {
                    super(context, i, list);
                }

                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                public View getView(int i, View view, ViewGroup viewGroup) {
                    JSONObject jSONObjectM7217;
                    C3030 c3030 = (C3030) getItem(i);
                    View viewInflate = ((LayoutInflater) C3069.m8089().getSystemService("layout_inflater")).inflate(R.layout.xposedpatch, viewGroup, false);
                    this.f9997 = (TextView) viewInflate.findViewById(R.id.txtTitle);
                    this.f9998 = (TextView) viewInflate.findViewById(R.id.txtStatus);
                    this.f9997.setTextAppearance(getContext(), C3069.m8094());
                    this.f9998.setTextAppearance(getContext(), C3069.m8094());
                    CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.CheckBox1);
                    checkBox.setChecked(c3030.f9130);
                    if (XposedUtils.isXposedEnabled()) {
                        checkBox.setEnabled(true);
                    } else {
                        checkBox.setEnabled(false);
                    }
                    checkBox.setClickable(false);
                    this.f9998.setTextAppearance(getContext(), android.R.style.TextAppearance.Small);
                    this.f9998.setTextColor(-7829368);
                    this.f9997.setTextColor(-1);
                    this.f9997.setText(((C3030) getItem(i)).f9129);
                    this.f9997.setTypeface(null, 1);
                    String strM7144 = ((C3030) getItem(i)).f9129;
                    this.f9997.setText(C2604.m7054(strM7144, "#ff00ff00", "bold"));
                    if (i == 0) {
                        strM7144 = C2604.m7144(R.string.contextcorepatch1_descr);
                    }
                    if (i == 1) {
                        strM7144 = C2604.m7144(R.string.contextcorepatch2_descr);
                    }
                    if (i == 2) {
                        strM7144 = C2604.m7144(R.string.contextcorepatch3_descr) + "\n" + C2604.m7144(R.string.contextcorepatch3_descr_plus);
                    }
                    if (i == 3) {
                        strM7144 = C2604.m7144(R.string.contextcorepatch4_descr_xposed);
                    }
                    if (i == 4) {
                        strM7144 = C2604.m7144(R.string.context_hide_lp_descr);
                    }
                    if (XposedUtils.isXposedEnabled() && c3030.f9130) {
                        if (i == 0) {
                            if (C2604.m7341() && C2604.m7343()) {
                                this.f9997.append(C2604.m7054("\n" + C2604.m7144(R.string.test) + ": " + C2604.m7144(R.string.success), "#ff008800", ""));
                            } else {
                                this.f9997.append(C2604.m7054("\n" + C2604.m7144(R.string.test) + ": " + C2604.m7144(R.string.failed), "#ff880000", ""));
                            }
                        }
                        if (i == 1) {
                            if (C2604.m7344()) {
                                this.f9997.append(C2604.m7054("\n" + C2604.m7144(R.string.test) + ": " + C2604.m7144(R.string.success), "#ff008800", ""));
                            } else {
                                this.f9997.append(C2604.m7054("\n" + C2604.m7144(R.string.test) + ": " + C2604.m7144(R.string.failed), "#ff880000", ""));
                            }
                        }
                        if (i == 2) {
                            try {
                                jSONObjectM7217 = C2604.m7217();
                            } catch (JSONException e) {
                                e.printStackTrace();
                                jSONObjectM7217 = null;
                            }
                            if (jSONObjectM7217 != null && jSONObjectM7217.optBoolean("patch3", false)) {
                                Button button = (Button) viewInflate.findViewById(R.id.button_test);
                                button.getBackground().setColorFilter(Color.parseColor("#DCFFEB3B"), PorterDuff.Mode.MULTIPLY);
                                button.setTextAppearance(getContext(), C3069.m8094());
                                button.setVisibility(0);
                                button.setText(" " + C2604.m7144(R.string.option_test_patch));
                                button.setOnClickListener(new ViewOnClickListenerC3527());
                            }
                        }
                        if (i == 3) {
                            if (C2604.m7331()) {
                                this.f9997.append(C2604.m7054("\n" + C2604.m7144(R.string.test) + ": " + C2604.m7144(R.string.success), "#ff008800", ""));
                            } else {
                                this.f9997.append(C2604.m7054("\n" + C2604.m7144(R.string.test) + ": " + C2604.m7144(R.string.failed), "#ff880000", ""));
                            }
                        }
                        if (i == 4) {
                            strM7144 = C2604.m7144(R.string.context_hide_lp_descr);
                        }
                    }
                    this.f9998.append(C2604.m7054(strM7144, "#ff888888", "italic"));
                    return viewInflate;
                }
            }

            RunnableC3524() {
            }

            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectM7217;
                ArrayAdapter arrayAdapter;
                ArrayList arrayList = new ArrayList();
                try {
                    jSONObjectM7217 = C2604.m7217();
                    if (jSONObjectM7217 == null) {
                        try {
                            new Thread(new RunnableC3525()).start();
                        } catch (JSONException e) {
                            e = e;
                            e.printStackTrace();
                            arrayList.add(new C3030(C2604.m7144(R.string.contextcorepatch1), true));
                            arrayList.add(new C3030(C2604.m7144(R.string.contextcorepatch2), true));
                            arrayList.add(new C3030(C2604.m7144(R.string.contextcorepatch3), false));
                            arrayList.add(new C3030(C2604.m7144(R.string.contextcorepatch4), false));
                            arrayList.add(new C3030(C2604.m7144(R.string.context_hide_lp), false));
                        }
                    }
                } catch (JSONException e2) {
                    e = e2;
                    jSONObjectM7217 = null;
                }
                if (jSONObjectM7217 != null) {
                    arrayList.clear();
                    arrayList.add(new C3030(C2604.m7144(R.string.contextcorepatch1), jSONObjectM7217.optBoolean("patch1", true)));
                    arrayList.add(new C3030(C2604.m7144(R.string.contextcorepatch2), jSONObjectM7217.optBoolean("patch2", true)));
                    arrayList.add(new C3030(C2604.m7144(R.string.contextcorepatch3), jSONObjectM7217.optBoolean("patch3", false)));
                    arrayList.add(new C3030(C2604.m7144(R.string.contextcorepatch4), jSONObjectM7217.optBoolean("patch4", false)));
                    arrayList.add(new C3030(C2604.m7144(R.string.context_hide_lp), jSONObjectM7217.optBoolean("hide", false)));
                }
                C3619 c3619 = C3069.f9399;
                if (c3619 != null && (arrayAdapter = c3619.f10163) != null) {
                    arrayAdapter.notifyDataSetChanged();
                }
                C3069.m8110(39);
                C3069.m8119(39, new C3526(C3069.this.mo1909(), R.layout.contextmenu, arrayList));
                C3069.m8111(11);
            }
        }

        RunnableC3523() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3069.m8114(new RunnableC3524());
            } catch (Exception unused) {
                C3069.m8102("LuckyPatcher: handler Null.");
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ٴٴ, reason: contains not printable characters */
    class RunnableC3529 implements Runnable {
        RunnableC3529() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2604.m7210(3000);
            if (C2604.m7168(C3069.f9380.f9141.getName())) {
                new C2604().m7357(C3069.f9380.f9141, 0);
            } else if (C3069.m8088().getBoolean("use_splite_installer_for_apk_files", false)) {
                new C2604("").m7357(C3069.f9380.f9141, 0);
            } else {
                C2604.m7163(C3069.f9244, C3069.f9380.f9141, Integer.valueOf(C3069.f9382));
            }
            C3069.f9380 = null;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᐧ, reason: contains not printable characters */
    class C3530 implements Comparator<C3033> {
        C3530() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C3033 c3033, C3033 c30332) {
            int i = c30332.f9140;
            return i == c3033.f9140 ? Long.valueOf(c30332.f9145).compareTo(Long.valueOf(c3033.f9145)) : Integer.valueOf(i).compareTo(Integer.valueOf(c3033.f9140));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᐧᐧ, reason: contains not printable characters */
    class RunnableC3531 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f10003;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᐧᐧ$ʻ, reason: contains not printable characters */
        class RunnableC3532 implements Runnable {
            RunnableC3532() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8122(C2604.m7144(R.string.information), C2604.m7144(R.string.apps_not_found));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᐧᐧ$ʼ, reason: contains not printable characters */
        class RunnableC3533 implements Runnable {
            RunnableC3533() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C3069.m8111(23);
                } catch (Exception unused) {
                }
                try {
                    C3069.m8111(1);
                } catch (Exception unused2) {
                }
                C3069 c3069 = C3069.f9230;
                if (c3069 != null) {
                    c3069.m8108(C3069.f9318, C3069.f9230.m8095());
                }
            }
        }

        RunnableC3531(boolean z) {
            this.f10003 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3069.f9318 = null;
                C3069.f9318 = new ArrayList<>();
                if (C3069.f9234 == null) {
                    C3069.f9234 = new C3032(C3069.m8089());
                }
                boolean z = C3069.f9276;
                if (!z) {
                    z = C3069.m8088().getBoolean("no_icon", false);
                }
                if (C3069.f9302 == 0) {
                    C3069.f9318 = C3069.f9234.m8053(false, z, false);
                } else {
                    C3069.f9318 = C3069.f9234.m8053(true, z, false);
                }
                if (C3069.f9318.size() == 0 && C3069.f9302 == 0) {
                    C3069.f9318.clear();
                    String[] strArrM8091 = C3069.m8091();
                    int length = strArrM8091.length;
                    if (this.f10003) {
                        try {
                            if (C3069.f9345.size() == 0) {
                                C3651.m8319(C2604.m7144(R.string.loadpkg), C2604.m7144(R.string.wait) + "...", length + 1, true, false);
                            } else {
                                C3069.m8111(23);
                                C3069.m8111(1);
                                C3069.m8111(11);
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                    if (this.f10003) {
                        try {
                            if (C3069.f9345.size() == 0) {
                                C3857 c3857 = C3069.f9262;
                                if (c3857 == null || !c3857.m8401()) {
                                    C3651.m8319(C2604.m7144(R.string.loadpkg), C2604.m7144(R.string.wait) + "...", length + 1, true, false);
                                }
                                C3651.m8361(1);
                            } else {
                                C3069.m8111(23);
                                C3069.m8111(1);
                                C3069.m8111(11);
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    boolean z2 = !C3069.m8088().getBoolean("no_icon", false);
                    int i = 1;
                    for (String str : strArrM8091) {
                        i++;
                        try {
                            C3591 c3591 = new C3591(str, C3069.f9285, z2);
                            c3591.m8271();
                            if (c3591.f10076 || c3591.f10078 || c3591.f10077 || c3591.f10079) {
                                C3069.f9245.add(c3591);
                            }
                        } catch (IllegalArgumentException unused) {
                        }
                        if (this.f10003) {
                            if (C3069.f9345.size() == 0) {
                                C3857 c38572 = C3069.f9262;
                                if (c38572 == null || !c38572.m8401()) {
                                    C3651.m8319(C2604.m7144(R.string.loadpkg), C2604.m7144(R.string.wait) + "...", length + 1, true, false);
                                }
                                C3651.m8361(Integer.valueOf(i));
                            } else {
                                C3069.m8111(23);
                                C3069.m8111(1);
                                C3069.m8111(11);
                            }
                        }
                    }
                    C3069.f9318 = C3069.f9234.m8053(false, false, true);
                }
                if (C3069.f9318.size() == 0 && C3069.f9302 != 0) {
                    C3069.f9302 = 0;
                    if (C3069.f9312) {
                        C3069.m8112();
                    }
                    C3069.f9297.post(new RunnableC3532());
                }
            } catch (Exception e) {
                C3069.m8102("LuckyPatcher (AppScanner): " + e);
                e.printStackTrace();
            }
            C3069.m8114(new RunnableC3533());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᴵ, reason: contains not printable characters */
    class C3534 implements Comparator<C3033> {
        C3534() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C3033 c3033, C3033 c30332) {
            return Long.valueOf(c30332.f9145).compareTo(Long.valueOf(c3033.f9145));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᴵᴵ, reason: contains not printable characters */
    class RunnableC3535 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f10007;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᴵᴵ$ʻ, reason: contains not printable characters */
        class RunnableC3536 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᴵᴵ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3537 implements Runnable {
                RunnableC3537() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(23);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᴵᴵ$ʻ$ʼ, reason: contains not printable characters */
            class RunnableC3538 implements Runnable {
                RunnableC3538() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C2604.m7001();
                    C3069.m8122(C2604.m7144(R.string.information), C2604.m7144(R.string.all_custom_patches_updated));
                }
            }

            RunnableC3536() {
            }

            /* JADX WARN: Removed duplicated region for block: B:74:0x0143 A[Catch: Exception -> 0x01c6, TryCatch #6 {Exception -> 0x01c6, blocks: (B:71:0x0135, B:72:0x013d, B:74:0x0143, B:76:0x0171, B:77:0x017b, B:79:0x0181, B:80:0x01bb, B:82:0x01c2, B:85:0x01c8, B:86:0x01d8, B:88:0x01e2, B:89:0x0222), top: B:117:0x0135 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instruction units count: 586
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p085.C3069.RunnableC3535.RunnableC3536.run():void");
            }
        }

        RunnableC3535(ArrayList arrayList) {
            this.f10007 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8116(new RunnableC3536());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵎ, reason: contains not printable characters */
    class C3539 extends ArrayAdapter<C3033> {
        C3539(Context context, int i, List list) {
            super(context, i, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            TextView textView = (TextView) view2.findViewById(R.id.conttext);
            textView.setTextAppearance(getContext(), C3069.m8094());
            textView.setCompoundDrawablePadding((int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f));
            textView.setTextColor(-1);
            C3033 c3033 = (C3033) getItem(i);
            String str = "" + new SimpleDateFormat("dd-MM-yyyy HH:mm").format(new Date(c3033.f9145));
            textView.setText(C2604.m7144(R.string.restore_version) + ": " + c3033.f9139 + " " + C2604.m7144(R.string.restore_build) + ": " + c3033.f9140);
            textView.setTypeface(null, 1);
            StringBuilder sb = new StringBuilder();
            sb.append("\n");
            sb.append(str);
            SpannableString spannableStringM7054 = C2604.m7054(sb.toString(), "#dFdFdF", "");
            spannableStringM7054.setSpan(new RelativeSizeSpan(0.8f), 0, spannableStringM7054.length(), 0);
            textView.append(spannableStringM7054);
            return view2;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵎᵎ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3540 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3033 f10013;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵎᵎ$ʻ, reason: contains not printable characters */
        class RunnableC3541 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵎᵎ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3542 implements Runnable {
                RunnableC3542() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3857 c3857 = C3069.f9262;
                    if (c3857 == null || !c3857.m8401()) {
                        return;
                    }
                    C3069.f9262.m8406(C2604.m7144(R.string.patch_step2));
                    C3069.f9262.m8408(C2604.m7144(R.string.patch_step_http));
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵎᵎ$ʻ$ʼ, reason: contains not printable characters */
            class RunnableC3543 implements Runnable {
                RunnableC3543() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.no_freespace_patch));
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵎᵎ$ʻ$ʽ, reason: contains not printable characters */
            class RunnableC3544 implements Runnable {
                RunnableC3544() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_create_oat));
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵎᵎ$ʻ$ʾ, reason: contains not printable characters */
            class RunnableC3545 implements Runnable {
                RunnableC3545() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.no_space_in_data_all));
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵎᵎ$ʻ$ʿ, reason: contains not printable characters */
            class RunnableC3546 implements Runnable {
                RunnableC3546() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.unknown_error));
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵎᵎ$ʻ$ˆ, reason: contains not printable characters */
            class RunnableC3547 implements Runnable {
                RunnableC3547() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(23);
                    try {
                        C3069.f9237.m8278(C3069.f9265.f9218.f10070).f10084 = true;
                        C3069.f9237.m8278(C3069.f9265.f9218.f10070).f10086 = true;
                        C3592 c3592 = C3069.f9237;
                        c3592.m8280(c3592.m8278(C3069.f9265.f9218.f10070));
                        C3069.m8088().edit().putBoolean(C3069.f9237.m8278(C3069.f9265.f9218.f10070).f10070, true).commit();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    C3069.m8111(40);
                    C3069.m8120(40);
                    if (C3069.f9233.contains("not enought free space for copy dalvik cache to odex.")) {
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.no_freespace_patch));
                    }
                    C3069.f9237.m8286(C3069.f9265.f9218.f10070);
                    C3069.f9267 = "";
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵎᵎ$ʻ$ˈ, reason: contains not printable characters */
            class RunnableC3548 implements Runnable {
                RunnableC3548() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8111(23);
                    try {
                        C3069.f9237.m8278(C3069.f9265.f9218.f10070).f10084 = true;
                        C3069.f9237.m8278(C3069.f9265.f9218.f10070).f10086 = true;
                        C3592 c3592 = C3069.f9237;
                        c3592.m8280(c3592.m8278(C3069.f9265.f9218.f10070));
                        C3069.m8088().edit().putBoolean(C3069.f9237.m8278(C3069.f9265.f9218.f10070).f10070, true).commit();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    C3069.m8111(40);
                    C3069.m8120(40);
                    if (C3069.f9233.contains("not enought free space for copy dalvik cache to odex.")) {
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.no_freespace_patch));
                    }
                }
            }

            RunnableC3541() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = C3069.f9265.f9215;
                try {
                    C3069.f9233 = "";
                    C3069.m8102(C2604.m7055());
                    C3069.m8114(new RunnableC3542());
                    C3069.f9287 = "";
                    C3069.f9233 = new C2604("").m7366(str);
                    C3069.f9309 = Boolean.FALSE;
                    if (C3069.f9233.contains("chelpus_return_1")) {
                        C3069.m8114(new RunnableC3543());
                    }
                    if (C3069.f9233.contains("chelpus_return_2")) {
                        C3069.m8114(new RunnableC3544());
                    }
                    if (C3069.f9233.contains("chelpus_return_3")) {
                        C3069.m8114(new RunnableC3545());
                    }
                    if (C3069.f9233.contains("chelpus_return_4")) {
                        C3069.m8114(new RunnableC3546());
                    }
                    C3069.m8114(new RunnableC3547());
                } catch (Exception e) {
                    C3069.m8102("LuckyPatcher Error: " + e);
                    e.printStackTrace();
                    try {
                        C3069.m8114(new RunnableC3548());
                    } catch (Exception unused) {
                        C3069.m8102("LuckyPatcher: handler Null.");
                    }
                }
            }
        }

        DialogInterfaceOnClickListenerC3540(C3033 c3033) {
            this.f10013 = c3033;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            try {
                C3069.f9233 = "";
                String str = C3069.f9380.f9136;
                C3591 c3591 = new C3591(str, C3069.f9285, false);
                C3069.f9238 = c3591;
                String str2 = c3591.f10085 ? "system" : "not_system";
                String strValueOf = String.valueOf(C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.uid);
                String str3 = C2604.m7189(this.f10013.f9136) ? "splitted" : "no_split";
                C3033 c3033 = C3069.f9380;
                String str4 = C3069.f9269 + C1773.class.getName() + " " + str + " " + C3069.m8092().getPackageInfo(C3069.f9238.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir + " " + C2604.m7058(C3069.this.mo1909()) + " " + str2 + " " + C2604.m7055() + " " + strValueOf + " " + (c3033.f9142 ? C2604.m7047(c3033.f9141).getAbsolutePath() : c3033.f9141.getAbsolutePath()) + " " + str3 + "\n";
                C3069.m8102(str4);
                C3068 c3068 = new C3068();
                C3069.f9265 = c3068;
                c3068.f9218 = C3069.f9238;
                C3068 c30682 = C3069.f9265;
                c30682.f9209 = "LVL";
                c30682.f9210 = C3069.m8092().getPackageInfo(C3069.f9238.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                C3069.f9265.f9211 = C3069.f9238.f10070;
                C3068 c30683 = C3069.f9265;
                c30683.f9212 = str2;
                c30683.f9213 = C2604.m7058(C3069.this.mo1909());
                C3069.f9265.f9214 = String.valueOf(C3069.m8092().getPackageInfo(C3069.f9238.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.uid);
                C3068 c30684 = C3069.f9265;
                c30684.f9215 = str4;
                c30684.f9216 = C3069.f9269 + C1766.class.getName() + " " + C3069.m8092().getPackageInfo(C3069.f9238.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir + " " + C2604.m7058(C3069.m8089()) + "\n";
                C3069.f9265.f9217 = C3069.f9287;
                if (C3069.this.m1920()) {
                    C3069.f9244 = (MainActivity) C3069.this.m1895();
                }
                C3069.m8116(new RunnableC3541());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵔ, reason: contains not printable characters */
    class ServiceConnectionC3549 implements ServiceConnection {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵔ$ʻ, reason: contains not printable characters */
        class BinderC3550 extends InterfaceC0946.AbstractBinderC0947 {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵔ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3551 implements Runnable {
                RunnableC3551() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.mod_market_check_title), C2604.m7144(R.string.mod_market_check_internet_off));
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵔ$ʻ$ʼ, reason: contains not printable characters */
            class RunnableC3552 implements Runnable {
                RunnableC3552() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.mod_market_check_title), C2604.m7144(R.string.mod_market_check_true));
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵔ$ʻ$ʽ, reason: contains not printable characters */
            class RunnableC3553 implements Runnable {
                RunnableC3553() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.mod_market_check_title), C2604.m7144(R.string.mod_market_check_failed));
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵔ$ʻ$ʾ, reason: contains not printable characters */
            class RunnableC3554 implements Runnable {
                RunnableC3554() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.mod_market_check_title), C2604.m7144(R.string.mod_market_check_failed));
                }
            }

            BinderC3550() {
            }

            @Override // com.android.vending.licensing.InterfaceC0946
            /* JADX INFO: renamed from: ˑ */
            public void mo3566(int i, String str, String str2) throws RemoteException {
                C3069.m8102(Integer.valueOf(i));
                C3069.this.f9414 = i;
                C3069.m8111(11);
                if (i != 0) {
                    if (i != 3) {
                        C3069.f9297.post(new RunnableC3554());
                    } else {
                        C3069.f9297.post(new RunnableC3551());
                    }
                } else if (str == null || str2 == null || !C2604.m7341()) {
                    C3069.f9297.post(new RunnableC3553());
                } else {
                    C3069.f9297.post(new RunnableC3552());
                }
                C3069.m8102("" + str);
                C3069.m8102(str2);
                C3069.this.m8081();
            }
        }

        ServiceConnectionC3549() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C3069.m8102("Licensing service try to connect.");
            C3069 c3069 = C3069.this;
            if (c3069.f9413 == null) {
                c3069.f9413 = ILicensingService.AbstractBinderC0943.m3561(iBinder);
                try {
                    C3069.this.f9413.mo3559(new Random().nextLong(), C3069.m8089().getPackageName(), new BinderC3550());
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C3069.m8102("Licensing service disconnected.");
            C3069.this.f9413 = null;
            C3069.m8111(11);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵔᵔ, reason: contains not printable characters */
    class RunnableC3555 implements Runnable {
        RunnableC3555() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8122(C2604.m7144(R.string.error), C2604.m7144(R.string.backup_settings_error_message));
            C3069.m8111(11);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢ, reason: contains not printable characters */
    class RunnableC3556 implements Runnable {
        RunnableC3556() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8111(11);
            C3069.m8120(11);
            C3854 c3854 = C3069.f9261;
            if (c3854 != null) {
                c3854.m8396(true);
                C3069.f9261.m8397(C2604.m7144(R.string.wait));
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3557 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean f10031;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ, reason: contains not printable characters */
        class RunnableC3558 implements Runnable {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3559 implements Runnable {

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                class DialogInterfaceOnClickListenerC3560 implements DialogInterface.OnClickListener {

                    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                    class RunnableC3561 implements Runnable {
                        RunnableC3561() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(C3069.m8089(), C2604.m7144(R.string.error_launch), 1).show();
                        }
                    }

                    DialogInterfaceOnClickListenerC3560() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        try {
                            C2604.m7289(C3069.f9380.f9136);
                        } catch (Throwable th) {
                            th.printStackTrace();
                            C3069.m8114(new RunnableC3561());
                        }
                    }
                }

                RunnableC3559() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (C3069.f9380 != null) {
                        C2604.m7273(C2604.m7144(R.string.well_done), C2604.m7144(R.string.app_install_success), C2604.m7144(R.string.launchbutton), new DialogInterfaceOnClickListenerC3560(), C2604.m7144(R.string.ok), null, null);
                    } else {
                        C3069.m8122(C2604.m7144(R.string.well_done), C2604.m7144(R.string.app_install_success));
                    }
                    C3069.f9266 = false;
                    C3069.m8109(false);
                    C3069.f9267 = "";
                    C3069.m8111(11);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʼ, reason: contains not printable characters */
            class RunnableC3562 implements Runnable {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ String f10036;

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʼ$ʻ, reason: contains not printable characters */
                class DialogInterfaceOnClickListenerC3563 implements DialogInterface.OnClickListener {

                    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʼ$ʻ$ʻ, reason: contains not printable characters */
                    class RunnableC3564 implements Runnable {

                        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʼ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                        class RunnableC3565 implements Runnable {

                            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʼ$ʻ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                            class DialogInterfaceOnClickListenerC3566 implements DialogInterface.OnClickListener {

                                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʼ$ʻ$ʻ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                                class RunnableC3567 implements Runnable {
                                    RunnableC3567() {
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Toast.makeText(C3069.m8089(), C2604.m7144(R.string.error_launch), 1).show();
                                    }
                                }

                                DialogInterfaceOnClickListenerC3566() {
                                }

                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i) {
                                    try {
                                        C2604.m7289(C3069.f9380.f9136);
                                    } catch (Throwable th) {
                                        th.printStackTrace();
                                        C3069.m8114(new RunnableC3567());
                                    }
                                }
                            }

                            RunnableC3565() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                if (C3069.f9380 != null) {
                                    C2604.m7273(C2604.m7144(R.string.well_done), C2604.m7144(R.string.app_install_success), C2604.m7144(R.string.launchbutton), new DialogInterfaceOnClickListenerC3566(), C2604.m7144(R.string.ok), null, null);
                                } else {
                                    C3069.m8122(C2604.m7144(R.string.well_done), C2604.m7144(R.string.app_install_success));
                                }
                                C3069.f9266 = false;
                                C3069.m8109(false);
                                C3069.f9267 = "";
                                C3069.m8111(11);
                            }
                        }

                        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʼ$ʻ$ʻ$ʼ, reason: contains not printable characters */
                        class RunnableC3568 implements Runnable {
                            RunnableC3568() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_restore));
                                C3069.f9267 = "";
                                C3069.m8111(11);
                            }
                        }

                        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʼ$ʻ$ʻ$ʽ, reason: contains not printable characters */
                        class RunnableC3569 implements Runnable {
                            RunnableC3569() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_restore));
                                C3069.f9267 = "";
                                C3069.m8111(11);
                            }
                        }

                        RunnableC3564() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            C2604.m7293(C3069.f9380.f9136);
                            String strM7366 = new C2604("").m7366("pm uninstall " + C3069.f9380.f9136);
                            C3069.m8102(strM7366);
                            if (!strM7366.contains("Success")) {
                                C3069.m8114(new RunnableC3569());
                                return;
                            }
                            String strM7165 = C2604.m7168(C3069.f9380.f9141.getAbsolutePath()) ? C2604.m7165(C3069.f9380.f9141, null, "com.android.vending", false, false) : C2604.m7164(C3069.f9380.f9141.getAbsolutePath(), "com.android.vending", false, false);
                            C2604.m7239(C3069.f9380.f9136);
                            C3069.m8102(strM7165);
                            if (strM7165.contains("Success")) {
                                C3069.m8114(new RunnableC3565());
                            } else {
                                C3069.m8114(new RunnableC3568());
                            }
                        }
                    }

                    DialogInterfaceOnClickListenerC3563() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        C3069.m8116(new RunnableC3564());
                    }
                }

                RunnableC3562(String str) {
                    this.f10036 = str;
                }

                @Override // java.lang.Runnable
                public void run() {
                    C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.message_delete_package_new) + "\n\nPM Error:" + this.f10036, new DialogInterfaceOnClickListenerC3563(), null, null);
                    C3069.m8111(11);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʽ, reason: contains not printable characters */
            class RunnableC3570 implements Runnable {
                RunnableC3570() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_restore));
                    C3069.f9267 = "";
                    C3069.m8111(11);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʾ, reason: contains not printable characters */
            class RunnableC3571 implements Runnable {
                RunnableC3571() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (C3069.f9380.f9142 || C3069.m8088().getBoolean("use_splite_installer_for_apk_files", false)) {
                        new C2604("").m7357(C3069.f9380.f9141, 0);
                    } else {
                        C2604.m7163(C3069.f9244, C3069.f9380.f9141, null);
                    }
                    C3069.f9266 = false;
                    C3069.m8109(false);
                    C3069.f9267 = "";
                    C3069.m8111(11);
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ᵢᵢ$ʻ$ʿ, reason: contains not printable characters */
            class RunnableC3572 implements Runnable {
                RunnableC3572() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_restore));
                    C3069.f9267 = "";
                    C3069.m8111(11);
                }
            }

            RunnableC3558() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                String str;
                String str2;
                C3033 c3033 = C3069.f9380;
                String str3 = c3033.f9136;
                boolean z2 = C2604.m7168(c3033.f9141.getAbsolutePath()) && !C3069.m8088().getBoolean("use_root_apks_installer", true);
                if (!C3069.f9268 || z2) {
                    try {
                        C3069.m8092().getPackageInfo(C3069.f9380.f9136, ItemType.CLASS_DATA_ITEM);
                    } catch (PackageManager.NameNotFoundException unused) {
                        if (C3069.f9380.f9142) {
                            z = false;
                            new C2604("").m7357(C3069.f9380.f9141, 0);
                        } else {
                            z = false;
                            if (C3069.m8088().getBoolean("use_splite_installer_for_apk_files", false)) {
                                new C2604("").m7357(C3069.f9380.f9141, 0);
                            } else {
                                C2604.m7163(C3069.f9244, C3069.f9380.f9141, null);
                            }
                        }
                        C3069.f9267 = "";
                        C3069.m8111(11);
                        C3069.f9266 = z;
                        C3069.m8109(z);
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        C3069.m8114(new RunnableC3570());
                    }
                    C3069.m8114(new RunnableC3571());
                    return;
                }
                try {
                    try {
                        str = C3069.m8092().getPackageInfo(str3, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                        try {
                            C3069.m8102("LuckyPatcher (restore): app uzhe ustanovleno, restore from selected backup.");
                            C3069.m8102("LuckyPatcher (restore):" + str);
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                    } catch (PackageManager.NameNotFoundException unused3) {
                        str = "";
                    }
                    String str4 = str;
                    if (str4 != null && !str4.equals("")) {
                        C2604.m7226(C2604.m7108(str4, false), "RW");
                        C2604.m7242("rm " + C2604.m7108(str4, false));
                    }
                    C3069.m8102(C3069.f9380.f9141);
                    if (DialogInterfaceOnClickListenerC3557.this.f10031 && C3069.f9268) {
                        try {
                            new C2604("").m7366("pm uninstall com.android.vending");
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                    String strM7165 = C2604.m7168(C3069.f9380.f9141.getAbsolutePath()) ? C2604.m7165(C3069.f9380.f9141, null, "com.android.vending", false, false) : C2604.m7164(C3069.f9380.f9141.getAbsolutePath(), "com.android.vending", false, false);
                    String str5 = C3069.f9283;
                    String str6 = (str5 == null || str5.equals("")) ? strM7165 : C3069.f9283;
                    C3069.m8102("result pm:" + strM7165);
                    new C2604("w").m7365(4000L);
                    try {
                        str2 = C3069.m8092().getPackageInfo(str3, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                        try {
                            C3069.m8102("LuckyPatcher (restore): " + str2);
                        } catch (PackageManager.NameNotFoundException unused4) {
                        }
                    } catch (PackageManager.NameNotFoundException unused5) {
                        str2 = "";
                    }
                    if (!strM7165.contains("Success") && !C3069.f9283.contains("Success") && (str2.equals("") || str4.equals(str2))) {
                        C3069.m8114(new RunnableC3562(str6));
                        return;
                    }
                    if (DialogInterfaceOnClickListenerC3557.this.f10031 && C3069.f9268) {
                        try {
                            C2604.m7198("com.android.vending");
                            new C2604("").m7366(C3069.f9269 + C1621.class.getName() + " " + C2604.m7059("com.android.vending"));
                            if (C3069.f9325) {
                                try {
                                    C2604.m7198("com.google.android.gms");
                                    new C2604("").m7366("pm clear com.google.android.gms");
                                    new C2604("").m7366(C3069.f9269 + C1621.class.getName() + " " + C2604.m7059("com.google.android.gms"));
                                } catch (PackageManager.NameNotFoundException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            C2604.m7202(true);
                            C2604.m7204(true);
                        } catch (Exception e3) {
                            C3069.m8102("LuckyPatcher clear cache: " + e3);
                        }
                    }
                    C3069.m8114(new RunnableC3559());
                } catch (Exception e4) {
                    e4.printStackTrace();
                    C3069.m8114(new RunnableC3572());
                }
            }
        }

        DialogInterfaceOnClickListenerC3557(boolean z) {
            this.f10031 = z;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.m8116(new RunnableC3558());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ⁱ, reason: contains not printable characters */
    class RunnableC3573 implements Runnable {
        RunnableC3573() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(C3069.this.mo1909(), "SDCard mounted:\n" + C3069.f9236.replace("/LuckyPatcher", ""), 0).show();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ⁱⁱ, reason: contains not printable characters */
    class RunnableC3574 implements Runnable {
        RunnableC3574() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3069.m8088().edit().remove(C3069.f9238.f10070).commit();
                C3069.f9237.m8285(C3069.f9238.f10070);
                C3069.f9237.notifyDataSetChanged();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﹳ, reason: contains not printable characters */
    class RunnableC3575 implements Runnable {
        RunnableC3575() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.this.m8143();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﹳﹳ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3576 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﹳﹳ$ʻ, reason: contains not printable characters */
        class RunnableC3577 implements Runnable {
            RunnableC3577() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(C3069.m8089(), C2604.m7144(R.string.error_launch), 1).show();
            }
        }

        DialogInterfaceOnClickListenerC3576() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            try {
                C2604.m7289(C3069.f9380.f9136);
            } catch (Throwable th) {
                th.printStackTrace();
                C3069.m8114(new RunnableC3577());
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﹶ, reason: contains not printable characters */
    class RunnableC3578 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f10051;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C2692 f10052;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﹶ$ʻ, reason: contains not printable characters */
        class C3579 implements Comparator<C2710> {
            C3579() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public int compare(C2710 c2710, C2710 c27102) {
                return Long.valueOf(c27102.f7445).compareTo(Long.valueOf(c2710.f7445));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﹶ$ʼ, reason: contains not printable characters */
        class RunnableC3580 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ ArrayList f10055;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﹶ$ʼ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnCancelListenerC3581 implements DialogInterface.OnCancelListener {
                DialogInterfaceOnCancelListenerC3581() {
                }

                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    C3069.f9267 = "";
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﹶ$ʼ$ʼ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3582 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3582() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    ArrayList<File> arrayList = C3069.f9324;
                    if (arrayList == null || arrayList.size() <= 0) {
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.need_select_custom_patch));
                        return;
                    }
                    if (C3069.f9324.size() == 1) {
                        if (!C3069.f9267.equals("")) {
                            C3651.m8337(C3069.f9324.get(0), RunnableC3578.this.f10051, new File(C3069.f9267), false, RunnableC3578.this.f10052);
                            return;
                        }
                        File file = C3069.f9324.get(0);
                        RunnableC3578 runnableC3578 = RunnableC3578.this;
                        C3651.m8337(file, runnableC3578.f10051, null, false, runnableC3578.f10052);
                        return;
                    }
                    Iterator<File> it = C3069.f9324.iterator();
                    String str = "";
                    while (it.hasNext()) {
                        str = str + C2604.m7219(it.next()) + "\n[NEXT_PATCH]\n";
                    }
                    File file2 = new File(C2604.m7063(C3069.f9324.get(0)).getAbsolutePath() + "/join_patch.txt");
                    file2.delete();
                    if (file2.exists()) {
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_delete_join_custom_patch));
                        return;
                    }
                    C2604.m7250(file2, str);
                    if (!file2.exists()) {
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_create_join_custom_patch));
                    } else if (!C3069.f9267.equals("")) {
                        C3651.m8337(file2, RunnableC3578.this.f10051, new File(C3069.f9267), false, RunnableC3578.this.f10052);
                    } else {
                        RunnableC3578 runnableC35782 = RunnableC3578.this;
                        C3651.m8337(file2, runnableC35782.f10051, null, false, runnableC35782.f10052);
                    }
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﹶ$ʼ$ʽ, reason: contains not printable characters */
            class C3583 extends ArrayAdapter<C2710> {

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                TextView f10059;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                TextView f10060;

                C3583(Context context, int i, List list) {
                    super(context, i, list);
                }

                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                public View getView(int i, View view, ViewGroup viewGroup) {
                    C2710 c2710 = (C2710) getItem(i);
                    View viewInflate = ((LayoutInflater) C3069.m8089().getSystemService("layout_inflater")).inflate(R.layout.selectpatch, viewGroup, false);
                    this.f10059 = (TextView) viewInflate.findViewById(R.id.txtTitle);
                    this.f10060 = (TextView) viewInflate.findViewById(R.id.txtStatus);
                    this.f10059.setTextAppearance(getContext(), C3069.m8094());
                    this.f10060.setTextAppearance(getContext(), C3069.m8094());
                    CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.CheckBox1);
                    checkBox.setChecked(c2710.f7446);
                    checkBox.setClickable(false);
                    this.f10060.setTextAppearance(getContext(), android.R.style.TextAppearance.Small);
                    this.f10060.setTextColor(-7829368);
                    this.f10059.setTextColor(-1);
                    this.f10059.setText(((C2710) getItem(i)).f7447);
                    this.f10059.setTypeface(null, 1);
                    String str = ((C2710) getItem(i)).f7447;
                    if (c2710.f7446) {
                        this.f10059.setText(C2604.m7054(str, "#FF00FF00", "bold"));
                    } else {
                        this.f10059.setText(C2604.m7054(str, "#ffff0000", "bold"));
                    }
                    String str2 = "" + new SimpleDateFormat("dd-MM-yyyy").format(new Date(c2710.f7445));
                    this.f10060.setText(C2604.m7054(C2604.m7144(R.string.date_creation_patch) + ": " + str2 + "\n", "#57a8fb", ""));
                    this.f10060.append(C2604.m7054(((C2710) getItem(i)).f7448, "#AAFFFFFF", ""));
                    return viewInflate;
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﹶ$ʼ$ʾ, reason: contains not printable characters */
            class C3584 implements AdapterView.OnItemClickListener {
                C3584() {
                }

                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                    C2710 c2710 = (C2710) adapterView.getAdapter().getItem(i);
                    if (c2710.f7446) {
                        c2710.f7446 = false;
                        C3069.f9324.remove(c2710.f7443);
                    } else {
                        c2710.f7446 = true;
                        C3069.f9324.add(c2710.f7443);
                    }
                }
            }

            RunnableC3580(ArrayList arrayList) {
                this.f10055 = arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f10055.size() != 1 || this.f10055.size() == 0) {
                    C3069.f9324 = new ArrayList<>();
                    new C3006(C3069.f9230.mo1909()).m8017(R.string.title_select_custom_patch).m8023(new C3583(C3069.this.mo1909(), R.layout.contextmenu, this.f10055), new C3584()).m8011(R.string.patchbutton, new DialogInterfaceOnClickListenerC3582()).m8024(true).m8032(new DialogInterfaceOnCancelListenerC3581()).m8006().show();
                } else {
                    if (!C3069.f9267.equals("")) {
                        C3651.m8337(((C2710) this.f10055.get(0)).f7443, RunnableC3578.this.f10051, new File(C3069.f9267), false, RunnableC3578.this.f10052);
                        return;
                    }
                    File file = ((C2710) this.f10055.get(0)).f7443;
                    RunnableC3578 runnableC3578 = RunnableC3578.this;
                    C3651.m8337(file, runnableC3578.f10051, null, false, runnableC3578.f10052);
                }
            }
        }

        RunnableC3578(boolean z, C2692 c2692) {
            this.f10051 = z;
            this.f10052 = c2692;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<C2710> arrayListM7056;
            if (C3069.f9267.equals("")) {
                arrayListM7056 = C2604.m7056(C3069.f9238.f10070);
            } else {
                arrayListM7056 = C2604.m7056(C2604.m7168(C3069.f9267.toLowerCase()) ? C2604.m7042(new File(C3069.f9267)) : C2604.m7037(C3069.f9267).packageName);
            }
            if (arrayListM7056 != null && arrayListM7056.size() > 0) {
                Collections.sort(arrayListM7056, new C3579());
            }
            if (arrayListM7056 != null) {
                C3069.m8114(new RunnableC3580(arrayListM7056));
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﹶﹶ, reason: contains not printable characters */
    class RunnableC3585 implements Runnable {
        RunnableC3585() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ArrayAdapter arrayAdapter = C3069.f9249;
                if (arrayAdapter != null) {
                    arrayAdapter.notifyDataSetChanged();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﾞ, reason: contains not printable characters */
    class RunnableC3586 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f10063;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﾞ$ʻ, reason: contains not printable characters */
        class C3587 extends C3025<C3590> {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﾞ$ʻ$ʻ, reason: contains not printable characters */
            class C3588 extends Filter {
                C3588() {
                }

                @Override // android.widget.Filter
                protected Filter.FilterResults performFiltering(CharSequence charSequence) {
                    Filter.FilterResults filterResults = new Filter.FilterResults();
                    ArrayList arrayList = new ArrayList();
                    C3587 c3587 = C3587.this;
                    if (c3587.f9109 == null) {
                        c3587.f9109 = c3587.f9107;
                    }
                    if (charSequence != null) {
                        List<Object> list = c3587.f9109;
                        if (list != 0 && list.size() > 0) {
                            for (Object object : C3587.this.f9109) {
                                if (object.f10068.toLowerCase().contains(charSequence.toString().toLowerCase())) {
                                    arrayList.add(object);
                                }
                            }
                        }
                        arrayList.toArray(new C3590[arrayList.size()]);
                        filterResults.values = arrayList;
                    }
                    return filterResults;
                }

                @Override // android.widget.Filter
                protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
                    C3587 c3587 = C3587.this;
                    c3587.f9107 = (List) filterResults.values;
                    c3587.notifyDataSetChanged();
                }
            }

            C3587(Context context, int i, List list) {
                super(context, i, list);
            }

            @Override // p085.C3025, android.widget.ArrayAdapter, android.widget.Filterable
            public Filter getFilter() {
                return new C3588();
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i, view, viewGroup);
                TextView textView = (TextView) view2.findViewById(R.id.conttext);
                textView.setTextAppearance(getContext(), C3069.m8094());
                textView.setCompoundDrawablePadding((int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f));
                String str = getItem(i).f10068.replace("chelpa.disabled.", "").replace("android.permission.", "").replace("com.android.vending.", "") + "\n";
                if (getItem(i).f10069) {
                    textView.setText(C2604.m7054(str, "#ff00ff00", "bold"));
                } else {
                    textView.setText(C2604.m7054(str, "#ffff0000", "bold"));
                }
                PackageManager packageManagerM8092 = C3069.m8092();
                try {
                    String string = packageManagerM8092.getPermissionInfo(getItem(i).f10068.replace("chelpa.disabled.", ""), 0).loadDescription(packageManagerM8092).toString();
                    if (string == null) {
                        textView.append(C2604.m7054(C2604.m7144(R.string.permission_not_descr), "#ff888888", "italic"));
                    } else {
                        textView.append(C2604.m7054(string, "#ff888888", "italic"));
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    textView.append(C2604.m7054(C2604.m7144(R.string.permission_not_descr), "#ff888888", "italic"));
                } catch (NullPointerException unused2) {
                    textView.append(C2604.m7054(C2604.m7144(R.string.permission_not_descr), "#ff888888", "italic"));
                }
                return view2;
            }
        }

        RunnableC3586(ArrayList arrayList) {
            this.f10063 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3025<C3590> c3025 = C3069.f9250;
            if (c3025 != null) {
                c3025.notifyDataSetChanged();
            }
            C3069.f9250 = new C3587(C3069.this.mo1909(), R.layout.contextmenu, this.f10063);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ﾞﾞ, reason: contains not printable characters */
    class RunnableC3589 implements Runnable {
        RunnableC3589() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String[] strArrM8091 = C3069.m8091();
                if (strArrM8091 != null) {
                    if (C3069.f9234 == null) {
                        C3069.f9234 = new C3032(C3069.m8089());
                    }
                    for (String str : strArrM8091) {
                        C3069.f9234.m8054(new C3591(str, C3069.f9285, true));
                    }
                }
                C3069.m8117(false);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʿʼ, reason: contains not printable characters */
    public static String m8079(C3591 c3591, boolean z) throws Throwable {
        String string;
        String str = "";
        if (!m8126(true)) {
            return "";
        }
        String[] strArr = {f9236 + "/Backup/"};
        if (z) {
            strArr[0] = f9236 + "/tmp/";
        }
        if (C2604.m7189(c3591.f10070)) {
            try {
                String strM6993 = C2604.m6993(c3591.f10070);
                if (new File(strM6993).exists()) {
                    m8114(new RunnableC3488());
                    str = strM6993;
                } else {
                    m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_backup_apk));
                }
                return str;
            } catch (Exception e) {
                e.printStackTrace();
                m8114(new RunnableC3478());
                return str;
            }
        }
        new File(strArr[0]).mkdirs();
        try {
            File file = new File(m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir);
            if (m8088().getInt("apkname", 0) != 0) {
                string = strArr[0] + c3591.f10070 + ".ver." + C2604.m6984(C2604.m7107(c3591.f10070)) + ".build." + m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).versionCode + ".apk";
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(strArr[0]);
                sb.append(C2604.m6984(c3591.f10071 + ".ver." + C2604.m7107(c3591.f10070)));
                sb.append(".build.");
                sb.append(m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).versionCode);
                sb.append(".apk");
                string = sb.toString();
            }
            if (new File(string).exists()) {
                new File(string).delete();
            }
            try {
                if (!c3591.f10085 || C2604.m7126(file)) {
                    C2604.m6986(file, new File(string));
                } else {
                    m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error2_backup_apk));
                }
            } catch (Exception e2) {
                C2604.m6988(m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir, string, false, false);
                e2.printStackTrace();
            }
            if (!new File(string).exists()) {
                new C2604("").m7366("dd if=" + m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir + " of=" + string);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("chmod 777 ");
                sb2.append(string);
                C2604.m7242(sb2.toString());
            }
            if (new File(string).exists()) {
                m8114(new RunnableC3522(strArr));
                return string;
            }
            m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_backup_apk));
            return "";
        } catch (PackageManager.NameNotFoundException e3) {
            e3.printStackTrace();
            return "";
        } catch (Exception e4) {
            e4.printStackTrace();
            m8114(new RunnableC3400());
            return "";
        }
    }

    /* JADX INFO: renamed from: ʿˉ, reason: contains not printable characters */
    public static void m8080() {
        int i;
        File file = new File(f9235 + "/busybox");
        if (Build.VERSION.SDK_INT >= 20) {
            String str = Build.CPU_ABI;
            i = str.toLowerCase().trim().equals("x86") ? R.raw.busyboxx86pie : str.toUpperCase().trim().equals("MIPS") ? R.raw.busyboxmipspie : R.raw.busyboxpie;
        } else {
            String str2 = Build.CPU_ABI;
            i = str2.toLowerCase().trim().equals("x86") ? R.raw.busyboxx86 : str2.toUpperCase().trim().equals("MIPS") ? R.raw.busyboxmips : R.raw.busybox;
        }
        boolean z = !Arrays.equals(C2604.m7117(i, 234), C2604.m7068(file, 234));
        if (!file.exists() || z) {
            if (z) {
                m8102("LuckyPatcher: busybox version updated. " + file.length());
                if (file.exists()) {
                    file.delete();
                }
            }
            try {
                C2604.m7120(i, new File(f9235 + "/busybox"));
            } catch (Exception unused) {
            }
            try {
                C2604.m7153(new File(file.getAbsolutePath()), 3583);
            } catch (Exception e) {
                m8102(e);
                e.printStackTrace();
            }
            C2604.m7242("chmod 06777 " + file.getAbsolutePath());
            C2604.m7242("chown 0.0 " + file.getAbsolutePath());
            C2604.m7242("chown 0:0 " + file.getAbsolutePath());
            C2604.m7242("chcon u:object_r:magisk_file:s0 " + file.getAbsolutePath());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʿˑ, reason: contains not printable characters */
    public void m8081() {
        if (this.f9413 != null) {
            try {
                m8089().unbindService(f9378);
            } catch (IllegalArgumentException unused) {
            }
            this.f9413 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x030e A[PHI: r10
  0x030e: PHI (r10v5 java.io.File) = 
  (r10v4 java.io.File)
  (r10v4 java.io.File)
  (r10v4 java.io.File)
  (r10v8 java.io.File)
  (r10v8 java.io.File)
  (r10v8 java.io.File)
 binds: [B:69:0x01b3, B:71:0x01b9, B:73:0x01bf, B:118:0x02fb, B:123:0x0306, B:125:0x030c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03e6 A[Catch: Exception -> 0x0375, TryCatch #5 {Exception -> 0x0375, blocks: (B:130:0x032f, B:132:0x0335, B:133:0x0339, B:135:0x033f, B:137:0x036c, B:141:0x0378, B:143:0x0391, B:144:0x0395, B:145:0x039c, B:147:0x03a5, B:194:0x0480, B:196:0x0489, B:200:0x049c, B:198:0x0496, B:187:0x045a, B:189:0x0463, B:193:0x0476, B:191:0x0470, B:180:0x0434, B:182:0x043d, B:186:0x0450, B:184:0x044a, B:173:0x040d, B:175:0x0416, B:179:0x0429, B:177:0x0423, B:166:0x03e6, B:168:0x03ef, B:172:0x0402, B:170:0x03fc, B:159:0x03bf, B:161:0x03c8, B:165:0x03db, B:163:0x03d5, B:202:0x04ab, B:206:0x04b9, B:207:0x04c0, B:208:0x04c7, B:209:0x04ce, B:210:0x04d5, B:211:0x04dc, B:212:0x04e3, B:213:0x04e7, B:217:0x04f0, B:220:0x04f8, B:223:0x04ff, B:225:0x0519, B:227:0x051e, B:230:0x055f, B:232:0x057d, B:233:0x0580, B:228:0x0544, B:234:0x0599, B:235:0x059e), top: B:292:0x032f }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x040d A[Catch: Exception -> 0x0375, TryCatch #5 {Exception -> 0x0375, blocks: (B:130:0x032f, B:132:0x0335, B:133:0x0339, B:135:0x033f, B:137:0x036c, B:141:0x0378, B:143:0x0391, B:144:0x0395, B:145:0x039c, B:147:0x03a5, B:194:0x0480, B:196:0x0489, B:200:0x049c, B:198:0x0496, B:187:0x045a, B:189:0x0463, B:193:0x0476, B:191:0x0470, B:180:0x0434, B:182:0x043d, B:186:0x0450, B:184:0x044a, B:173:0x040d, B:175:0x0416, B:179:0x0429, B:177:0x0423, B:166:0x03e6, B:168:0x03ef, B:172:0x0402, B:170:0x03fc, B:159:0x03bf, B:161:0x03c8, B:165:0x03db, B:163:0x03d5, B:202:0x04ab, B:206:0x04b9, B:207:0x04c0, B:208:0x04c7, B:209:0x04ce, B:210:0x04d5, B:211:0x04dc, B:212:0x04e3, B:213:0x04e7, B:217:0x04f0, B:220:0x04f8, B:223:0x04ff, B:225:0x0519, B:227:0x051e, B:230:0x055f, B:232:0x057d, B:233:0x0580, B:228:0x0544, B:234:0x0599, B:235:0x059e), top: B:292:0x032f }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0434 A[Catch: Exception -> 0x0375, TryCatch #5 {Exception -> 0x0375, blocks: (B:130:0x032f, B:132:0x0335, B:133:0x0339, B:135:0x033f, B:137:0x036c, B:141:0x0378, B:143:0x0391, B:144:0x0395, B:145:0x039c, B:147:0x03a5, B:194:0x0480, B:196:0x0489, B:200:0x049c, B:198:0x0496, B:187:0x045a, B:189:0x0463, B:193:0x0476, B:191:0x0470, B:180:0x0434, B:182:0x043d, B:186:0x0450, B:184:0x044a, B:173:0x040d, B:175:0x0416, B:179:0x0429, B:177:0x0423, B:166:0x03e6, B:168:0x03ef, B:172:0x0402, B:170:0x03fc, B:159:0x03bf, B:161:0x03c8, B:165:0x03db, B:163:0x03d5, B:202:0x04ab, B:206:0x04b9, B:207:0x04c0, B:208:0x04c7, B:209:0x04ce, B:210:0x04d5, B:211:0x04dc, B:212:0x04e3, B:213:0x04e7, B:217:0x04f0, B:220:0x04f8, B:223:0x04ff, B:225:0x0519, B:227:0x051e, B:230:0x055f, B:232:0x057d, B:233:0x0580, B:228:0x0544, B:234:0x0599, B:235:0x059e), top: B:292:0x032f }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x045a A[Catch: Exception -> 0x0375, TryCatch #5 {Exception -> 0x0375, blocks: (B:130:0x032f, B:132:0x0335, B:133:0x0339, B:135:0x033f, B:137:0x036c, B:141:0x0378, B:143:0x0391, B:144:0x0395, B:145:0x039c, B:147:0x03a5, B:194:0x0480, B:196:0x0489, B:200:0x049c, B:198:0x0496, B:187:0x045a, B:189:0x0463, B:193:0x0476, B:191:0x0470, B:180:0x0434, B:182:0x043d, B:186:0x0450, B:184:0x044a, B:173:0x040d, B:175:0x0416, B:179:0x0429, B:177:0x0423, B:166:0x03e6, B:168:0x03ef, B:172:0x0402, B:170:0x03fc, B:159:0x03bf, B:161:0x03c8, B:165:0x03db, B:163:0x03d5, B:202:0x04ab, B:206:0x04b9, B:207:0x04c0, B:208:0x04c7, B:209:0x04ce, B:210:0x04d5, B:211:0x04dc, B:212:0x04e3, B:213:0x04e7, B:217:0x04f0, B:220:0x04f8, B:223:0x04ff, B:225:0x0519, B:227:0x051e, B:230:0x055f, B:232:0x057d, B:233:0x0580, B:228:0x0544, B:234:0x0599, B:235:0x059e), top: B:292:0x032f }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0480 A[Catch: Exception -> 0x0375, TryCatch #5 {Exception -> 0x0375, blocks: (B:130:0x032f, B:132:0x0335, B:133:0x0339, B:135:0x033f, B:137:0x036c, B:141:0x0378, B:143:0x0391, B:144:0x0395, B:145:0x039c, B:147:0x03a5, B:194:0x0480, B:196:0x0489, B:200:0x049c, B:198:0x0496, B:187:0x045a, B:189:0x0463, B:193:0x0476, B:191:0x0470, B:180:0x0434, B:182:0x043d, B:186:0x0450, B:184:0x044a, B:173:0x040d, B:175:0x0416, B:179:0x0429, B:177:0x0423, B:166:0x03e6, B:168:0x03ef, B:172:0x0402, B:170:0x03fc, B:159:0x03bf, B:161:0x03c8, B:165:0x03db, B:163:0x03d5, B:202:0x04ab, B:206:0x04b9, B:207:0x04c0, B:208:0x04c7, B:209:0x04ce, B:210:0x04d5, B:211:0x04dc, B:212:0x04e3, B:213:0x04e7, B:217:0x04f0, B:220:0x04f8, B:223:0x04ff, B:225:0x0519, B:227:0x051e, B:230:0x055f, B:232:0x057d, B:233:0x0580, B:228:0x0544, B:234:0x0599, B:235:0x059e), top: B:292:0x032f }] */
    /* JADX INFO: renamed from: ʿٴ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m8082(java.io.File r26, boolean r27, boolean r28, java.lang.String r29, boolean r30, boolean r31) {
        /*
            Method dump skipped, instruction units count: 1888
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p085.C3069.m8082(java.io.File, boolean, boolean, java.lang.String, boolean, boolean):void");
    }

    /* JADX INFO: renamed from: ʿᵎ, reason: contains not printable characters */
    public static String[] m8083() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        try {
            Process processExec = Runtime.getRuntime().exec("pm list packages");
            processExec.waitFor();
            DataInputStream dataInputStream = new DataInputStream(processExec.getInputStream());
            byte[] bArr = new byte[dataInputStream.available()];
            dataInputStream.read(bArr);
            String str = new String(bArr);
            processExec.destroy();
            for (String str2 : str.split("\n")) {
                if (str2.startsWith("package:")) {
                    arrayList.add(str2.substring(8));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        } catch (Exception e3) {
            m8102("LuckyPatcher (consolePM):" + e3);
            e3.printStackTrace();
        }
        String[] strArr = new String[arrayList.size()];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            strArr[i] = (String) it.next();
            i++;
        }
        return strArr;
    }

    /* JADX INFO: renamed from: ˆـ, reason: contains not printable characters */
    private boolean m8084(String str, boolean z) {
        if (!new File(str).exists()) {
            new File(str).mkdirs();
        }
        try {
            if (z) {
                if (!new File(str + "/AdsBlockList_user_edit.txt").exists()) {
                    try {
                        C2604.m7046("AdsBlockList_user_edit.txt", str);
                    } catch (FileNotFoundException unused) {
                    } catch (Exception e) {
                        e.printStackTrace();
                        return false;
                    }
                }
                try {
                    C2604.m7046("AdsBlockList.txt", str);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return false;
                }
            } else {
                if (new File(str + "/AdsBlockList.txt").exists()) {
                    return true;
                }
                try {
                    C2604.m7046("AdsBlockList.txt", str);
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return false;
                }
            }
            return true;
        } catch (FileNotFoundException unused2) {
            return true;
        }
    }

    /* JADX INFO: renamed from: ˆᐧ, reason: contains not printable characters */
    public static void m8085() {
        int i;
        if (f9238 != null) {
            String str = null;
            try {
                try {
                    str = m8092().getPackageInfo(f9238.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (!f9268 || str == null || str.startsWith("/system/")) {
                i = 6;
            } else {
                f9237.f10115 = new int[]{R.string.app_info, R.string.contextlaunchapp, R.string.menu_close_application, R.string.advanced_menu, R.string.uninstallapp, R.string.cleardata, 0};
                if (str.startsWith("/mnt/")) {
                    i = 6;
                    f9237.f10115[6] = R.string.move_to_internal;
                } else {
                    i = 6;
                    f9237.f10115[6] = R.string.move_to_sdcard;
                }
            }
            if (f9268 && str != null && str.startsWith("/system/")) {
                int[] iArr = new int[i];
                f9237.f10115 = iArr;
                iArr[0] = R.string.app_info;
                iArr[1] = R.string.contextlaunchapp;
                iArr[2] = R.string.menu_close_application;
                iArr[3] = R.string.advanced_menu;
                iArr[4] = R.string.uninstallapp;
                iArr[5] = R.string.cleardata;
            }
            if (!f9268) {
                f9237.f10115 = new int[]{R.string.app_info, R.string.contextlaunchapp, R.string.advanced_menu, R.string.uninstallapp, R.string.app_dialog_no_root_app_control};
            }
            if (f9334.booleanValue()) {
                f9237.f10115 = new int[]{R.string.app_info, R.string.contextlaunchapp, R.string.advanced_menu};
            }
            if (f9238.f10093) {
                f9237.f10115 = new int[]{R.string.app_info, R.string.install_app_for_user, R.string.uninstallapp};
            }
            if (str == null) {
                f9237.f10115 = new int[]{R.string.apk_not_found_error};
            }
        }
    }

    /* JADX INFO: renamed from: ˈʻ, reason: contains not printable characters */
    public static void m8086() {
        C2604.m7017();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082 A[Catch: Exception -> 0x00ab, TryCatch #1 {Exception -> 0x00ab, blocks: (B:21:0x0059, B:23:0x007c, B:25:0x0082, B:28:0x0091, B:31:0x009d, B:33:0x00a3, B:36:0x00ad), top: B:42:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ad A[SYNTHETIC] */
    /* JADX INFO: renamed from: ˈˋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m8087(java.util.ArrayList<byte[]> r9, java.util.ArrayList<byte[]> r10) {
        /*
            java.lang.String r0 = "UTF-8"
            java.lang.String r1 = ""
            java.lang.String r2 = "[all_strings]"
            java.lang.String r3 = "[http]"
            android.content.res.Resources r4 = m8093()     // Catch: java.lang.Exception -> L50
            android.content.res.AssetManager r4 = r4.getAssets()     // Catch: java.lang.Exception -> L50
            java.lang.String r5 = "AdsBlockList.txt"
            java.io.InputStream r4 = r4.open(r5)     // Catch: java.lang.Exception -> L50
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L50
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L50
            r6.<init>(r4)     // Catch: java.lang.Exception -> L50
            r5.<init>(r6)     // Catch: java.lang.Exception -> L50
        L20:
            r6 = r9
        L21:
            java.lang.String r7 = r5.readLine()     // Catch: java.lang.Exception -> L50
            if (r7 == 0) goto L52
            java.lang.String r7 = r7.trim()     // Catch: java.lang.Exception -> L50
            java.lang.String r8 = r7.toLowerCase()     // Catch: java.lang.Exception -> L50
            boolean r8 = r8.equals(r3)     // Catch: java.lang.Exception -> L50
            if (r8 == 0) goto L36
            goto L20
        L36:
            java.lang.String r8 = r7.toLowerCase()     // Catch: java.lang.Exception -> L50
            boolean r8 = r8.equals(r2)     // Catch: java.lang.Exception -> L50
            if (r8 == 0) goto L42
            r6 = r10
            goto L21
        L42:
            boolean r8 = r7.equals(r1)     // Catch: java.lang.Exception -> L50
            if (r8 != 0) goto L21
            byte[] r7 = r7.getBytes(r0)     // Catch: java.lang.Exception -> L50
            r6.add(r7)     // Catch: java.lang.Exception -> L50
            goto L21
        L50:
            r4 = move-exception
            goto L56
        L52:
            r4.close()     // Catch: java.lang.Exception -> L50
            goto L59
        L56:
            r4.printStackTrace()
        L59:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lab
            r4.<init>()     // Catch: java.lang.Exception -> Lab
            java.lang.String r5 = p085.C3069.f9236     // Catch: java.lang.Exception -> Lab
            r4.append(r5)     // Catch: java.lang.Exception -> Lab
            java.lang.String r5 = "/AdsBlockList_user_edit.txt"
            r4.append(r5)     // Catch: java.lang.Exception -> Lab
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Exception -> Lab
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Exception -> Lab
            r5.<init>(r4)     // Catch: java.lang.Exception -> Lab
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Exception -> Lab
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> Lab
            r6.<init>(r5)     // Catch: java.lang.Exception -> Lab
            r4.<init>(r6)     // Catch: java.lang.Exception -> Lab
        L7b:
            r6 = r9
        L7c:
            java.lang.String r7 = r4.readLine()     // Catch: java.lang.Exception -> Lab
            if (r7 == 0) goto Lad
            java.lang.String r7 = r7.trim()     // Catch: java.lang.Exception -> Lab
            java.lang.String r8 = r7.toLowerCase()     // Catch: java.lang.Exception -> Lab
            boolean r8 = r8.equals(r3)     // Catch: java.lang.Exception -> Lab
            if (r8 == 0) goto L91
            goto L7b
        L91:
            java.lang.String r8 = r7.toLowerCase()     // Catch: java.lang.Exception -> Lab
            boolean r8 = r8.equals(r2)     // Catch: java.lang.Exception -> Lab
            if (r8 == 0) goto L9d
            r6 = r10
            goto L7c
        L9d:
            boolean r8 = r7.equals(r1)     // Catch: java.lang.Exception -> Lab
            if (r8 != 0) goto L7c
            byte[] r7 = r7.getBytes(r0)     // Catch: java.lang.Exception -> Lab
            r6.add(r7)     // Catch: java.lang.Exception -> Lab
            goto L7c
        Lab:
            r9 = move-exception
            goto Lb1
        Lad:
            r5.close()     // Catch: java.lang.Exception -> Lab
            goto Lb4
        Lb1:
            r9.printStackTrace()
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p085.C3069.m8087(java.util.ArrayList, java.util.ArrayList):void");
    }

    /* JADX INFO: renamed from: ˈˎ, reason: contains not printable characters */
    public static SharedPreferences m8088() {
        if (f9289 == null) {
            f9289 = m8089().getSharedPreferences("config", 4);
        }
        return f9289;
    }

    /* JADX INFO: renamed from: ˈˑ, reason: contains not printable characters */
    public static Context m8089() {
        try {
            Context app = App.getInstance();
            f9227 = app;
            if (app == null) {
                PrintStream printStream = System.out;
                printStream.println("LuckyApp Instance == null");
                MainActivity mainActivity = f9244;
                if (mainActivity != null) {
                    Context applicationContext = mainActivity.getApplicationContext();
                    f9227 = applicationContext;
                    if (applicationContext == null) {
                        f9227 = f9244;
                    }
                    if (f9227 == null) {
                        printStream.println("Return Instance from acivity == null");
                    }
                } else if (f9227 == null) {
                    printStream.println("Return Instance == null");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f9227;
    }

    /* JADX INFO: renamed from: ˈـ, reason: contains not printable characters */
    public static Intent m8090() {
        if (f9322 == null) {
            f9322 = m8092().getLaunchIntentForPackage(f9264);
        }
        return f9322;
    }

    /* JADX INFO: renamed from: ˈᐧ, reason: contains not printable characters */
    public static String[] m8091() {
        m8102("LuckyPatcher (getPackageManager install pkgs): start.");
        PackageManager packageManagerM8092 = m8092();
        int i = 0;
        String[] strArr = null;
        try {
            List<PackageInfo> installedPackages = packageManagerM8092.getInstalledPackages(ItemType.CLASS_DATA_ITEM);
            try {
                strArr = new String[installedPackages.size()];
                Iterator<PackageInfo> it = installedPackages.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    strArr[i2] = it.next().packageName;
                    i2++;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            m8102("LuckyPatcher (getPM install pkgs): " + e2);
            e2.printStackTrace();
        }
        if (strArr == null || strArr.length == 0) {
            m8102("LuckyPatcher (Intent PackageManager install pkgs): start.");
            try {
                List<ResolveInfo> listQueryIntentActivities = packageManagerM8092.queryIntentActivities(new Intent("android.intent.action.MAIN"), 8320);
                strArr = new String[listQueryIntentActivities.size()];
                Iterator<ResolveInfo> it2 = listQueryIntentActivities.iterator();
                while (it2.hasNext()) {
                    strArr[i] = it2.next().activityInfo.packageName;
                    i++;
                }
            } catch (Exception unused) {
            }
        }
        if (strArr != null && strArr.length != 0) {
            return strArr;
        }
        m8102("LuckyPatcher (consolePM install pkgs): start.");
        return m8083();
    }

    /* JADX INFO: renamed from: ˈᴵ, reason: contains not printable characters */
    public static PackageManager m8092() {
        if (f9328 == null) {
            f9328 = m8089().getPackageManager();
        }
        return f9328;
    }

    /* JADX INFO: renamed from: ˈᵎ, reason: contains not printable characters */
    public static Resources m8093() {
        if (f9329 == null) {
            C2604.m7257(m8089());
            f9329 = m8089().getResources();
        }
        return f9329;
    }

    /* JADX INFO: renamed from: ˈᵔ, reason: contains not printable characters */
    public static int m8094() {
        int i = f9288;
        if (i != 0) {
            return i;
        }
        int i2 = m8089().getSharedPreferences("config", 4).getInt("viewsize", 0);
        if (i2 == 0) {
            f9288 = android.R.style.TextAppearance.Small;
        } else if (i2 != 1) {
            f9288 = android.R.style.TextAppearance.Large;
        } else {
            f9288 = android.R.style.TextAppearance.Medium;
        }
        return f9288;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˈᵢ, reason: contains not printable characters */
    public Comparator<C3591> m8095() {
        int i = m8088().getInt("sortby", 2);
        return i != 1 ? i != 3 ? new C3483() : new C3484() : new C3482();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|2|(2:60|3)|(14:4|(1:6)(1:64)|12|58|13|17|(4:20|(1:67)(2:28|(2:30|68)(2:31|66))|32|18)|65|33|(2:36|34)|62|37|(6:39|(4:42|(1:76)(3:72|48|77)|73|40)|69|51|(2:54|52)|78)|57)|9|12|58|13|17|(1:18)|65|33|(1:34)|62|37|(0)|57) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:0|2|60|3|(14:4|(1:6)(1:64)|12|58|13|17|(4:20|(1:67)(2:28|(2:30|68)(2:31|66))|32|18)|65|33|(2:36|34)|62|37|(6:39|(4:42|(1:76)(3:72|48|77)|73|40)|69|51|(2:54|52)|78)|57)|9|12|58|13|17|(1:18)|65|33|(1:34)|62|37|(0)|57) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
        r4.printStackTrace();
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0144, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x016b, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6 A[LOOP:2: B:34:0x00d0->B:36:0x00d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7 A[Catch: Exception -> 0x0144, TryCatch #2 {Exception -> 0x0144, blocks: (B:37:0x00f1, B:39:0x00f7, B:40:0x00fe, B:42:0x0104, B:44:0x011c, B:46:0x012a, B:48:0x013c, B:51:0x0146, B:52:0x014a, B:54:0x0150), top: B:62:0x00f1 }] */
    /* JADX INFO: renamed from: ˈⁱ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList<java.io.File> m8096() {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p085.C3069.m8096():java.util.ArrayList");
    }

    /* JADX INFO: renamed from: ˈﹳ, reason: contains not printable characters */
    public static Process m8097() throws IOException {
        if (f9290 == null) {
            f9290 = Runtime.getRuntime().exec("su");
            f9292 = new DataOutputStream(f9290.getOutputStream());
            f9291 = new DataInputStream(f9290.getInputStream());
            f9293 = new DataInputStream(f9290.getErrorStream());
        } else {
            try {
                f9292.writeBytes("echo chelpusstart!\n");
            } catch (Exception unused) {
                m8086();
                f9290 = Runtime.getRuntime().exec("su");
                f9292 = new DataOutputStream(f9290.getOutputStream());
                f9291 = new DataInputStream(f9290.getInputStream());
                f9293 = new DataInputStream(f9290.getErrorStream());
            }
        }
        return f9290;
    }

    /* JADX INFO: renamed from: ˉʻ, reason: contains not printable characters */
    public static void m8098(Context context) {
        String strM7325;
        if (f9314 || f9315) {
            return;
        }
        f9314 = true;
        f9346 = m8088().getString("hosts_for_updates", f9347).split(",");
        if (!C2604.m7182()) {
            int i = m8088().getInt("root_force", 0);
            if (i == 0 && (new File("/system/bin/su").exists() || new File("/system/xbin/su").exists() || new File("/su/bin/su").exists() || new File("/system/xbin/bstk/su").exists() || new File("/sbin/su").exists() || new File("/magisk/.core/bin/su").exists() || new File("/magisk/phh/bin/su").exists() || new File("/product/bin/su").exists())) {
                f9268 = true;
            }
            m8102(C2604.m7058(m8089()));
            if (C2604.m7058(m8089()).contains("io.va.exposed")) {
                f9334 = Boolean.TRUE;
                String strM7058 = C2604.m7058(m8089());
                String strSubstring = strM7058.substring(0, strM7058.lastIndexOf("/virtual/") + 8);
                f9335 = strSubstring;
                m8102(strSubstring);
            } else {
                f9334 = Boolean.FALSE;
            }
            if (i == 1) {
                f9268 = true;
            }
            if (i == 2) {
                f9268 = false;
            }
        }
        f9227 = App.getInstance();
        if (f9275 == null) {
            f9275 = Boolean.TRUE;
        }
        f9264 = App.getInstance().getApplicationInfo().packageName;
        f9309 = Boolean.FALSE;
        f9284 = Build.VERSION.SDK_INT;
        try {
            f9273 = m8092().getPackageInfo(App.getInstance().getPackageName(), 0).versionCode;
            f9258 = m8092().getPackageInfo(App.getInstance().getPackageName(), 0).versionName;
        } catch (Exception e) {
            e.printStackTrace();
        }
        m8102("LuckyPatcher " + f9258 + ": Application Start!");
        if (m8088().getBoolean("fast_start", false)) {
            f9276 = true;
        }
        C2604.m7257(App.getInstance());
        f9245 = new ArrayList<>();
        try {
            f9235 = C2604.m7058(App.getInstance());
        } catch (Exception unused) {
        }
        f9256 = App.getInstance().getPackageCodePath();
        f9277 = Environment.getExternalStorageDirectory().getAbsolutePath();
        f9236 = f9277 + "/LuckyPatcher";
        try {
            if (f9284 > 18) {
                f9236 = App.getInstance().getExternalFilesDir("LuckyPatcher").getAbsolutePath();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            new File(f9277 + "/Android/data/" + f9264 + "/files/LuckyPatcher").mkdirs();
            f9236 = f9277 + "/Android/data/" + f9264 + "/files/LuckyPatcher";
        }
        if (m8088().getBoolean("manual_path", false)) {
            f9236 = m8088().getString("basepath", f9236);
        }
        if (!C2604.m7182()) {
            if (C2604.m7057().equals("") && f9268) {
                File file = new File(C2604.m7058(App.getInstance()) + "/dalvikvm");
                if (file.exists()) {
                    file.getAbsolutePath();
                    C2604.m7242("chmod 777 " + file.getAbsolutePath());
                    C2604.m7242("chown 0.0 " + file.getAbsolutePath());
                    C2604.m7242("chown 0:0 " + file.getAbsolutePath());
                } else if (C2604.m7120(R.raw.dalvikvm_armv7a, file)) {
                    C2604.m7242("chmod 777 " + file.getAbsolutePath());
                    C2604.m7242("chown 0.0 " + file.getAbsolutePath());
                    C2604.m7242("chown 0:0 " + file.getAbsolutePath());
                    file.getAbsolutePath();
                }
            }
            f9269 = C2604.m7125();
            f9270 = C2604.m7127();
            String str = f9231;
            if (str == null || str.equals("")) {
                try {
                    strM7325 = C2604.m7325(m8092().getPackageInfo(m8089().getPackageName(), 0).applicationInfo.sourceDir);
                } catch (PackageManager.NameNotFoundException e3) {
                    e3.printStackTrace();
                    strM7325 = "UNKNOWN";
                }
                m8102("Runtime:" + strM7325);
                f9231 = strM7325;
            }
            for (String str2 : C2604.m7131()) {
                if (new File(str2 + "/lp_utils").exists()) {
                    new File(str2 + "/lp_utils").renameTo(new File(str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + f9343));
                }
                if (f9268) {
                    if (!new File(str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + f9343).exists()) {
                        m8102("Tools not found in /data. Try create.");
                        new File(str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + f9343);
                    }
                }
            }
        }
        f9285 = m8088().getInt("days_on_up", 1);
        m8090();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˉʽ, reason: contains not printable characters */
    public void m8099(String str, String str2, boolean z) {
        m8116(new RunnableC3128(str, z, str2));
    }

    /* JADX INFO: renamed from: ˉʾ, reason: contains not printable characters */
    public static void m8100() {
        C3591 c3591 = f9238;
        if (c3591.f10085) {
            if (!f9268) {
                m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.root_needed));
            } else {
                String str = c3591.f10071;
                C2604.m7276(str, C2604.m7147(R.string.install_app_for_user_message, str), new DialogInterfaceOnClickListenerC3438(), null, null);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:(3:834|84|92)|(22:958|95|(2:97|98)|99|100|952|101|102|103|978|104|(11:882|106|107|832|108|109|822|110|111|858|112)(1:130)|113|910|131|(17:1019|133|942|134|135|950|136|137|(2:140|138)|1023|141|142|982|143|144|(1:146)(1:147)|148)(4:161|986|162|(10:1021|164|(2:167|165)|1022|174|175|956|176|177|(1:179)(1:180))(1:186))|181|245|276|277|(1:991)(3:816|765|993)|93)|1020|207|836|208|209|878|210|211|212|818|213|214|215|964|216|(2:828|219)|(4:230|231|970|232)(1:244)|245|276|277|(1:991)(1:990)) */
    /* JADX WARN: Can't wrap try/catch for region: R(25:834|84|92|(22:958|95|(2:97|98)|99|100|952|101|102|103|978|104|(11:882|106|107|832|108|109|822|110|111|858|112)(1:130)|113|910|131|(17:1019|133|942|134|135|950|136|137|(2:140|138)|1023|141|142|982|143|144|(1:146)(1:147)|148)(4:161|986|162|(10:1021|164|(2:167|165)|1022|174|175|956|176|177|(1:179)(1:180))(1:186))|181|245|276|277|(1:991)(3:816|765|993)|93)|1020|207|836|208|209|878|210|211|212|818|213|214|215|964|216|(2:828|219)|(4:230|231|970|232)(1:244)|245|276|277|(1:991)(1:990)) */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x06d1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x06d2, code lost:
    
        r5 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x06d5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x06d6, code lost:
    
        r5 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x06df, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x06e0, code lost:
    
        r5 = r28;
        r7 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x06e5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x06e6, code lost:
    
        r5 = r28;
        r7 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x06eb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x06ec, code lost:
    
        r5 = r28;
        r7 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x06f3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x06f4, code lost:
    
        r5 = r28;
        r7 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x06fb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x06fc, code lost:
    
        r5 = r28;
        r7 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0701, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0702, code lost:
    
        r5 = r28;
        r7 = r29;
     */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0686 A[Catch: Exception -> 0x06d1, NameNotFoundException -> 0x06d5, TRY_ENTER, TRY_LEAVE, TryCatch #100 {NameNotFoundException -> 0x06d5, Exception -> 0x06d1, blocks: (B:216:0x0646, B:230:0x0686), top: B:964:0x0646 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0a4c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011f A[Catch: Exception -> 0x11db, NameNotFoundException -> 0x11df, TRY_ENTER, TRY_LEAVE, TryCatch #160 {NameNotFoundException -> 0x11df, Exception -> 0x11db, blocks: (B:27:0x00a1, B:42:0x011f), top: B:844:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0b60  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0b6e A[Catch: Exception -> 0x0c67, NameNotFoundException -> 0x0c6b, TryCatch #167 {NameNotFoundException -> 0x0c6b, Exception -> 0x0c67, blocks: (B:432:0x0b68, B:434:0x0b6e, B:435:0x0b72), top: B:830:0x0b68 }] */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0c6f  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0eb4  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0ec7  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x1043 A[Catch: Exception -> 0x1083, NameNotFoundException -> 0x1088, TRY_ENTER, TRY_LEAVE, TryCatch #110 {NameNotFoundException -> 0x1088, Exception -> 0x1083, blocks: (B:657:0x101d, B:667:0x1043), top: B:944:0x101d }] */
    /* JADX WARN: Removed duplicated region for block: B:679:0x108d  */
    /* JADX WARN: Removed duplicated region for block: B:764:0x126d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:874:0x0911 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:906:0x0a66 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:958:0x0315 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:990:0x129a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: ˉˆ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m8101(java.util.ArrayList<p085.C3591> r59, boolean r60, boolean r61, boolean r62) {
        /*
            Method dump skipped, instruction units count: 5161
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p085.C3069.m8101(java.util.ArrayList, boolean, boolean, boolean):void");
    }

    /* JADX INFO: renamed from: ˉˋ, reason: contains not printable characters */
    public static void m8102(Object obj) {
        try {
            if (f9330 == null) {
                f9330 = Boolean.FALSE;
            }
            Boolean bool = f9309;
            if (bool != null && bool.booleanValue()) {
                System.out.println(obj);
                return;
            }
            if (f9227 != null && f9333 == null) {
                f9333 = Boolean.valueOf(m8088().getBoolean("showLog", false));
            }
            f9333 = Boolean.TRUE;
            Boolean bool2 = f9309;
            if (bool2 == null || ((!bool2.booleanValue() && f9333.booleanValue()) || (!f9309.booleanValue() && f9330.booleanValue()))) {
                System.out.println("LP:" + obj);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            System.out.println(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˉᴵ, reason: contains not printable characters */
    public boolean m8103(Object obj) {
        if (obj.toString().equals("") || !obj.toString().matches("\\d*")) {
            m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.is_an_invalid_number));
            return false;
        }
        try {
            Integer.valueOf(obj.toString());
            return true;
        } catch (NumberFormatException unused) {
            m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.is_an_invalid_number));
            return false;
        }
    }

    /* JADX INFO: renamed from: ˉᵢ, reason: contains not printable characters */
    public static void m8104(int i, int i2, Intent intent) {
        C3069 c3069;
        m8102("requestCode:" + i + " resultCode:" + i2);
        try {
            if (i == f9381) {
                m8114(new RunnableC3574());
            }
            if (i == f9382) {
                if (i2 == -1) {
                    if (f9380 != null) {
                        C2604.m7273(C2604.m7144(R.string.well_done), C2604.m7144(R.string.app_install_success), C2604.m7144(R.string.launchbutton), new DialogInterfaceOnClickListenerC3576(), C2604.m7144(R.string.ok), null, null);
                    } else {
                        m8122(C2604.m7144(R.string.well_done), C2604.m7144(R.string.app_install_success));
                    }
                } else if (i2 == 1) {
                    m8122(C2604.m7144(R.string.well_done), C2604.m7144(R.string.installer_error_generic));
                }
            }
            if (i == f9391) {
                m8102("resultCodeLP:" + i2);
                if (f9400.equals("") || !f9400.equals(PkgName.getPkgName())) {
                    C2604.m7289(f9400);
                    if (i2 == -1) {
                        m8122(C2604.m7144(R.string.well_done), C2604.m7144(R.string.app_install_success));
                    } else if (i2 != 1) {
                        if (i2 == 0) {
                            if (f9284 >= 28 && !m8092().canRequestPackageInstalls()) {
                                f9244.startActivityForResult(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + PkgName.getPkgName())), f9391);
                            }
                        } else if (f9284 >= 28 && !m8092().canRequestPackageInstalls()) {
                            f9244.startActivityForResult(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + PkgName.getPkgName())), f9391);
                        }
                    }
                    f9230.mo1909().finish();
                }
            }
            if (i == f9390 && (c3069 = f9230) != null) {
                c3069.m8240();
            }
            if (i == f9389) {
                System.exit(0);
                f9244.finish();
            }
            if (i == f9388) {
                m8116(new RunnableC3529());
            }
            if (i == f9384) {
                C2604.m7210(1000);
                C2604.m7163(f9244, f9380.f9141, Integer.valueOf(f9386));
                f9380 = null;
            }
            if (i == f9383) {
                C2604.m7163(f9244, f9380.f9141, Integer.valueOf(f9385));
                f9380 = null;
            }
            if (i == f9387 && f9230 != null) {
                m8114(new RunnableC3585());
            }
            if (i == f9386) {
                Context contextM8089 = m8089();
                String str = f9222;
                C2604.m7296(contextM8089, str, str);
                if (f9230 != null) {
                    m8114(new RunnableC3076());
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˉﾞ, reason: contains not printable characters */
    public static byte[] m8105(File file, String str, String str2) throws IOException {
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        ArrayList arrayList = new ArrayList(c2517M6653.f6740.m6648());
        c2517M6653.f6740.m6650(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            if (((String) arrayList.get(i)).equals(str)) {
                arrayList.set(i, str2);
            }
        }
        c2517M6653.m6657(arrayList, new FileOutputStream(file));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x087a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x08bb  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x09bf  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x09f9  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0a36  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0a5c  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0b35  */
    /* JADX INFO: renamed from: ˊʻ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m8106(android.widget.TextView r42, java.lang.String r43, p038.C2692 r44) {
        /*
            Method dump skipped, instruction units count: 3444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p085.C3069.m8106(android.widget.TextView, java.lang.String, ʼˏ.ʼ):void");
    }

    /* JADX INFO: renamed from: ˊʼ, reason: contains not printable characters */
    public static void m8107(boolean z) {
        m8116(new RunnableC3191());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˊʽ, reason: contains not printable characters */
    public void m8108(ArrayList<C3591> arrayList, Comparator<C3591> comparator) {
        if (arrayList == null || arrayList.size() == 0) {
            f9243.invalidate();
        } else {
            Collections.sort(arrayList, comparator);
            f9237 = new C3592(mo1909(), m8088().getBoolean("no_icon", false) ? R.layout.pkglistitemview_no_icon : R.layout.pkglistitemview, m8088().getInt("viewsize", 0), arrayList);
            f9252 = new C3028(mo1909(), R.layout.bootlistitemview, m8088().getInt("viewsize", 0), f9245);
            f9237.f10096 = comparator;
            m8111(3);
            f9243.invalidate();
            f9243.setAdapter(f9237);
            f9243.setOnChildClickListener(new C3375());
            f9243.setDividerHeight(2);
            f9243.setGroupIndicator(null);
            f9243.setClickable(true);
            f9243.setLongClickable(true);
            f9243.setOnGroupExpandListener(new C3376());
            f9243.setOnGroupClickListener(new C3377());
            f9243.setOnItemLongClickListener(new C3379());
        }
        if (f9321 == null) {
            f9321 = new C3037(mo1909(), m8088().getInt("viewsize", 0), new ArrayList());
        }
        f9319.invalidate();
        f9319.setGroupIndicator(null);
        f9319.setAdapter(f9321);
        f9319.setOnGroupClickListener(new C3380());
        f9319.setOnChildClickListener(new C3381());
    }

    /* JADX INFO: renamed from: ˊˆ, reason: contains not printable characters */
    public static void m8109(boolean z) {
        if (f9266) {
            m8102("LuckyPatcher: finalize refreshPackages.");
            return;
        }
        m8102("LuckyPatcher: start refreshShowedApps.");
        f9266 = true;
        Thread thread = new Thread(new RunnableC3136(z));
        thread.setPriority(10);
        thread.start();
    }

    /* JADX INFO: renamed from: ˊˋ, reason: contains not printable characters */
    public static void m8110(int i) {
        try {
            C3619 c3619 = f9399;
            if (c3619 != null) {
                if (c3619.f10162 == i) {
                    c3619.m8307();
                }
                f9399 = null;
            }
        } catch (RuntimeException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˊˎ, reason: contains not printable characters */
    public static void m8111(Integer num) {
        if (f9230 != null) {
            m8114(new RunnableC3139(num));
        }
    }

    /* JADX INFO: renamed from: ˊٴ, reason: contains not printable characters */
    public static void m8112() {
        m8114(new RunnableC3185());
    }

    /* JADX INFO: renamed from: ˊᵢ, reason: contains not printable characters */
    public static void m8113(C3591 c3591, C2692 c2692) {
        RunnableC3292 runnableC3292 = new RunnableC3292(c2692, new C3591[]{c3591});
        if (c2692.f7281) {
            runnableC3292.run();
            return;
        }
        Thread thread = new Thread(runnableC3292);
        thread.setPriority(10);
        thread.start();
    }

    /* JADX INFO: renamed from: ˊⁱ, reason: contains not printable characters */
    public static void m8114(Runnable runnable) {
        C3069 c3069 = f9230;
        if (c3069 != null) {
            c3069.mo1909().runOnUiThread(runnable);
            return;
        }
        Handler handler = f9297;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    /* JADX INFO: renamed from: ˊﹳ, reason: contains not printable characters */
    public static void m8115(Runnable runnable) {
        if (f9230 != null) {
            f9244.runOnUiThread(runnable);
            return;
        }
        Handler handler = f9297;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    /* JADX INFO: renamed from: ˋʻ, reason: contains not printable characters */
    public static void m8116(Runnable runnable) {
        Thread thread = new Thread(new RunnableC3146(runnable));
        thread.setPriority(10);
        thread.start();
    }

    /* JADX INFO: renamed from: ˋʼ, reason: contains not printable characters */
    public static void m8117(boolean z) {
        m8116(new RunnableC3531(z));
    }

    /* JADX INFO: renamed from: ˋˏ, reason: contains not printable characters */
    public static void m8118(MainActivity mainActivity) {
        ListView listView;
        NavigationView navigationView = (NavigationView) mainActivity.findViewById(R.id.nav_view);
        if (navigationView == null || (listView = (ListView) navigationView.findViewById(R.id.lst_menu_items)) == null) {
            return;
        }
        listView.setDivider(null);
        listView.setAdapter((ListAdapter) new C3225(mainActivity, R.layout.contextmenu, new C3224()));
        listView.setOnItemClickListener(new C3226(mainActivity));
    }

    /* JADX INFO: renamed from: ˋᴵ, reason: contains not printable characters */
    public static void m8119(int i, ArrayAdapter arrayAdapter) {
        try {
            m8102("dialog " + i);
            C3619 c3619 = f9399;
            if (c3619 != null) {
                if (c3619.m8308()) {
                    f9399.m8307();
                }
                f9399 = null;
            }
            C3619 c36192 = new C3619();
            f9399 = c36192;
            f9229 = i;
            c36192.f10162 = i;
            c36192.f10163 = arrayAdapter;
            c36192.m8310();
        } catch (RuntimeException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˋᵎ, reason: contains not printable characters */
    public static void m8120(Integer num) {
        m8114(new RunnableC3138(num));
    }

    /* JADX INFO: renamed from: ˋᵢ, reason: contains not printable characters */
    public static void m8121(String str, SpannableStringBuilder spannableStringBuilder) {
        if (f9230 != null) {
            m8114(new RunnableC3239(str, spannableStringBuilder));
        }
    }

    /* JADX INFO: renamed from: ˋⁱ, reason: contains not printable characters */
    public static void m8122(String str, String str2) {
        if (f9230 != null) {
            m8114(new RunnableC3230(str, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˋﹳ, reason: contains not printable characters */
    public void m8123(Context context, String str, String str2) {
        C3006 c3006 = new C3006(context);
        StatFs statFs = new StatFs("/system");
        long blockCountLong = (statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 1048576;
        long availableBlocksLong = (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1048576;
        StatFs statFs2 = new StatFs("/data");
        long blockCountLong2 = (statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) / 1048576;
        long availableBlocksLong2 = (statFs2.getAvailableBlocksLong() * statFs2.getBlockSizeLong()) / 1048576;
        c3006.m8026(true);
        c3006.m8021(str);
        c3006.m8009(C2604.m7144(R.string.ok), null);
        LinearLayout linearLayout = (LinearLayout) View.inflate(context, R.layout.freespace, null);
        ((TextView) linearLayout.findViewById(R.id.dialog_message)).setText(str2);
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setGroupingSeparator(' ');
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
        decimalFormat.setGroupingSize(3);
        decimalFormat.setMaximumFractionDigits(2);
        ((TextView) linearLayout.findViewById(R.id.textSystem)).setText("System ROM (/system): " + decimalFormat.format(blockCountLong) + " Mb (" + decimalFormat.format(availableBlocksLong) + " Mb free)");
        ProgressBar progressBar = (ProgressBar) linearLayout.findViewById(R.id.progressBarSystem);
        progressBar.setMax((int) blockCountLong);
        progressBar.incrementProgressBy((int) (blockCountLong - availableBlocksLong));
        ((TextView) linearLayout.findViewById(R.id.textData)).setText("Internal SD (/data): " + decimalFormat.format(blockCountLong2) + " Mb (" + decimalFormat.format(availableBlocksLong2) + " Mb free)");
        ProgressBar progressBar2 = (ProgressBar) linearLayout.findViewById(R.id.progressBarData);
        progressBar2.setMax((int) blockCountLong2);
        progressBar2.incrementProgressBy((int) (blockCountLong2 - availableBlocksLong2));
        c3006.m8019(linearLayout);
        c3006.m8006().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˋﹶ, reason: contains not printable characters */
    public static void m8124(Context context, String str, String str2) {
        C3006 c3006 = new C3006(context);
        StatFs statFs = new StatFs("/system");
        long blockCountLong = (statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 1048576;
        long availableBlocksLong = (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1048576;
        StatFs statFs2 = new StatFs("/data");
        long blockCountLong2 = (statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) / 1048576;
        long availableBlocksLong2 = (statFs2.getAvailableBlocksLong() * statFs2.getBlockSizeLong()) / 1048576;
        c3006.m8026(true);
        c3006.m8021(str);
        c3006.m8009(C2604.m7144(R.string.ok), null);
        LinearLayout linearLayout = (LinearLayout) View.inflate(context, R.layout.freespace, null);
        ((TextView) linearLayout.findViewById(R.id.dialog_message)).setText(str2);
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setGroupingSeparator(' ');
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
        decimalFormat.setGroupingSize(3);
        decimalFormat.setMaximumFractionDigits(2);
        ((TextView) linearLayout.findViewById(R.id.textSystem)).setText("System ROM (/system): " + decimalFormat.format(blockCountLong) + " Mb (" + decimalFormat.format(availableBlocksLong) + " Mb free)");
        ProgressBar progressBar = (ProgressBar) linearLayout.findViewById(R.id.progressBarSystem);
        progressBar.setMax((int) blockCountLong);
        progressBar.incrementProgressBy((int) (blockCountLong - availableBlocksLong));
        ((TextView) linearLayout.findViewById(R.id.textData)).setText("Internal SD (/data): " + decimalFormat.format(blockCountLong2) + " Mb (" + decimalFormat.format(availableBlocksLong2) + " Mb free)");
        ProgressBar progressBar2 = (ProgressBar) linearLayout.findViewById(R.id.progressBarData);
        progressBar2.setMax((int) blockCountLong2);
        progressBar2.incrementProgressBy((int) (blockCountLong2 - availableBlocksLong2));
        c3006.m8019(linearLayout);
        c3006.m8006().show();
    }

    /* JADX INFO: renamed from: ˋﾞ, reason: contains not printable characters */
    public static void m8125(String str, String str2) {
        m8115(new RunnableC3135(str, str2));
    }

    /* JADX INFO: renamed from: ˎˆ, reason: contains not printable characters */
    public static boolean m8126(boolean z) {
        try {
            if (f9236.startsWith(m8089().getDir("sdcard", 0).getAbsolutePath())) {
                m8102("LuckyPatcher (sdcard to internal memory): " + f9236);
                if (z && f9230 != null) {
                    m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.messageSD));
                }
                return false;
            }
            if (!new File(f9236).exists()) {
                new File(f9236).mkdirs();
            }
            if (!new File(f9236).exists()) {
                m8102("LuckyPatcher (sdcard directory not found and not created): " + f9236);
                return false;
            }
            new File(f9236 + "/tmp.txt").delete();
            m8102("LuckyPatcher (sdcard test create file): " + f9236);
            if (!new File(f9236 + "/tmp.txt").createNewFile()) {
                if (z && f9230 != null) {
                    m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.messageSD));
                }
                return false;
            }
            m8102("LuckyPatcher (sdcard test create file true): " + f9236);
            new File(f9236 + "/tmp.txt").delete();
            return true;
        } catch (IOException unused) {
            if (z && f9230 != null) {
                m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.messageSD));
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ˎˈ, reason: contains not printable characters */
    public static void m8127(String str) {
        Handler handler = f9298;
        if (handler != null) {
            handler.post(new RunnableC3229(str));
        }
    }

    /* JADX INFO: renamed from: ˎי, reason: contains not printable characters */
    public static void m8128(C3033 c3033, boolean z) {
        if (m8126(true)) {
            f9380 = c3033;
            new File(f9236 + "/Backup/").mkdirs();
            C2604.m7276(c3033.f9137, C2604.m7144(R.string.restore_message) + " " + f9380.f9137 + " " + C2604.m7144(R.string.restore_version).toLowerCase() + " " + f9380.f9139 + " " + C2604.m7144(R.string.restore_build).toLowerCase() + " " + f9380.f9140 + "?", new DialogInterfaceOnClickListenerC3557(z), null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˎⁱ, reason: contains not printable characters */
    public void m8129() throws PackageManager.NameNotFoundException {
        m8120(11);
        Thread thread = new Thread(new RunnableC3240());
        thread.setPriority(1);
        thread.start();
    }

    /* JADX INFO: renamed from: ˎﹶ, reason: contains not printable characters */
    public static void m8130() {
        if (m8088().getBoolean("vibration", false)) {
            Vibrator vibrator = (Vibrator) m8089().getSystemService("vibrator");
            f9332 = vibrator;
            vibrator.vibrate(2500L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻˆ */
    public void mo1806(Bundle bundle) {
        super.mo1806(bundle);
        m1885(true);
        MainActivity.frag = this;
        m1878(true);
        f9230 = this;
        f9297 = new Handler();
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻˈ */
    public void mo1807(int i, int i2, Intent intent) {
        super.mo1807(i, i2, intent);
        m8104(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻˊ */
    public void mo1809(Context context) {
        super.mo1809(context);
        if (context instanceof MainActivity) {
            f9244 = (MainActivity) context;
        } else {
            m8102("LP Error: activity not attach");
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻˏ */
    public void mo1812(Bundle bundle) {
        super.mo1812(bundle);
        m8102("LuckyPatcher: create fragment.");
        m8102("pkg name check:" + PkgName.getPkgName());
        m1885(true);
        m8098(m8089());
        new Thread(new RunnableC3231()).start();
        f9230 = this;
        f9297 = new Handler();
        if (m1920()) {
            f9244 = (MainActivity) super.m1895();
        }
        f9255 = super.m1895();
        if (!f9278) {
            try {
                ((NotificationManager) mo1909().getSystemService("notification")).cancelAll();
            } catch (SecurityException e) {
                e.printStackTrace();
            }
        }
        if (C2604.m7182()) {
            m8211();
        } else if (!f9330.booleanValue()) {
            m8240();
        }
        if (f9284 >= 23) {
            m8181();
        } else {
            this.f9405.run();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻـ */
    public void mo1815(Menu menu, MenuInflater menuInflater) {
        super.mo1815(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻٴ */
    public View mo1816(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.mo1816(layoutInflater, viewGroup, bundle);
        m8102("View created");
        C2604.m7257(layoutInflater.getContext());
        View viewInflate = f9268 ? layoutInflater.inflate(R.layout.pkglistviewlayout, viewGroup, false) : layoutInflater.inflate(R.layout.pkglistviewlayout_no_root, viewGroup, false);
        f9243 = (ExpandableListView) viewInflate.findViewById(R.id.explistapps);
        f9319 = (ExpandableListView) viewInflate.findViewById(R.id.menu_list);
        LinearLayout linearLayout = (LinearLayout) m1895().findViewById(R.id.toolbar_bottom);
        if (f9330 == null) {
            f9330 = Boolean.FALSE;
        }
        if (linearLayout != null && (!m8089().getPackageName().contains("installer") || f9330.booleanValue())) {
            Button button = (Button) linearLayout.findViewById(R.id.button_switchers);
            if (button != null) {
                button.setText(C2604.m7144(R.string.toolbar_switchers));
            }
            Button button2 = (Button) linearLayout.findViewById(R.id.button_toolbox);
            if (button2 != null) {
                button2.setText(C2604.m7144(R.string.toolbar_system_utils));
            }
            Button button3 = (Button) linearLayout.findViewById(R.id.button_backups);
            if (button3 != null) {
                button3.setText(C2604.m7144(R.string.toolbar_backups));
            }
            Button button4 = (Button) linearLayout.findViewById(R.id.button_rebuild);
            if (button4 != null) {
                button4.setText(C2604.m7144(R.string.toolbar_rebuild));
            }
        }
        if (m8089().getPackageName().contains("installer") && !f9330.booleanValue()) {
            linearLayout.setVisibility(8);
        }
        m8116(new RunnableC3070());
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻᐧ */
    public void mo1817() {
        f9279 = false;
        new Thread(new RunnableC3228()).start();
        super.mo1817();
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻᵎ */
    public void mo1819() {
        super.mo1819();
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼʻ */
    public boolean mo1827(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case R.id.about /* 2131296273 */:
                m8226();
                return true;
            case R.id.context_menu_settings_show_last_added_custom_patches /* 2131296441 */:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("https://patch.chelpus.com/"));
                try {
                    m1887(intent);
                    break;
                } catch (ActivityNotFoundException unused) {
                    m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_message_browser_not_found));
                } catch (IllegalStateException e) {
                    e.printStackTrace();
                }
                return true;
            case R.id.download_custom_patches /* 2131296479 */:
                RunnableC3455 runnableC3455 = new RunnableC3455();
                runnableC3455.f9894 = false;
                Thread thread = new Thread(runnableC3455);
                thread.setPriority(10);
                thread.start();
                return true;
            case R.id.settings /* 2131296810 */:
                if (m1895() != null) {
                    ((MainActivity) m1895()).toolbar_settings_click();
                }
                return true;
            case R.id.toolbar_refresh_apps /* 2131296911 */:
                C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.message_rescan_apps), new DialogInterfaceOnClickListenerC3227(), null, null);
                return true;
            case R.id.truble /* 2131296924 */:
                m8161();
                return true;
            case R.id.xposed_settings /* 2131296946 */:
                m8145();
                return true;
            default:
                return super.mo1827(menuItem);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼʾ */
    public void mo1830() {
        super.mo1830();
        m8102("onPause");
        if (m1920()) {
            f9244 = (MainActivity) m1895();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼˉ */
    public void mo1834(int i, String[] strArr, int[] iArr) {
        Runnable runnable;
        this.f9405.run();
        if (i == 555) {
            boolean z = true;
            for (int i2 = 0; i2 < iArr.length; i2++) {
                if (iArr[i2] != 0) {
                    String[] strArr2 = f9401;
                    int length = strArr2.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            break;
                        }
                        if (strArr[i2].equals(strArr2[i3])) {
                            C2604.m7285(C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_not_all_perms_granded), new DialogInterfaceOnClickListenerC3209(), new DialogInterfaceOnCancelListenerC3210());
                            z = false;
                            break;
                        }
                        i3++;
                    }
                }
                if (iArr[i2] != 0) {
                    String[] strArr3 = f9402;
                    int length2 = strArr3.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length2) {
                            break;
                        }
                        if (strArr[i2].equals(strArr3[i4])) {
                            m8088().edit().putBoolean("LOCATION_PERMISSION_BLOCK", true).commit();
                            break;
                        }
                        i4++;
                    }
                }
                if (iArr[i2] != 0) {
                    String[] strArr4 = f9403;
                    int length3 = strArr4.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 < length3) {
                            if (strArr[i2].equals(strArr4[i5])) {
                                m8088().edit().putBoolean("PHONE_PERMISSION_BLOCK", true).commit();
                                break;
                            }
                            i5++;
                        }
                    }
                }
            }
            if (z && (runnable = this.f9421) != null) {
                runnable.run();
            }
            this.f9421 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼˊ */
    public void mo1835() {
        super.mo1835();
        m8102("onResume()");
        try {
            if (m1920()) {
                f9244 = (MainActivity) m1895();
            }
        } catch (Exception e) {
            m8102("LuckyPatcher (onResume): sdcard not found!");
            e.printStackTrace();
        }
        try {
            C2604.m7257(App.getInstance());
            if (m8088().getBoolean("fast_start", false)) {
                f9276 = true;
            }
            if (m8088().getBoolean("path_changed", false)) {
                m8088().edit().putBoolean("path_changed", false).commit();
                m8088().edit().putString("basepath", f9236).commit();
                if (new File(f9236).mkdirs() || new File(f9236).exists()) {
                    Toast.makeText(m1895(), "" + C2604.m7144(R.string.dirr_chg) + "\n" + f9236, 0).show();
                }
            }
            if (m8088().getBoolean("settings_change", false)) {
                m8109(false);
                m8088().edit().putBoolean("settings_change", false).commit();
                int i = m8088().getInt("viewsize", 0);
                if (i == 0) {
                    f9288 = android.R.style.TextAppearance.Small;
                } else if (i != 1) {
                    f9288 = android.R.style.TextAppearance.Large;
                } else {
                    f9288 = android.R.style.TextAppearance.Medium;
                }
                m8117(false);
                m8118(f9244);
                LinearLayout linearLayout = (LinearLayout) m1895().findViewById(R.id.toolbar_bottom);
                if (linearLayout != null) {
                    Button button = (Button) linearLayout.findViewById(R.id.button_switchers);
                    if (button != null) {
                        button.setText(C2604.m7144(R.string.toolbar_switchers));
                    }
                    Button button2 = (Button) linearLayout.findViewById(R.id.button_toolbox);
                    if (button2 != null) {
                        button2.setText(C2604.m7144(R.string.toolbar_system_utils));
                    }
                    Button button3 = (Button) linearLayout.findViewById(R.id.button_backups);
                    if (button3 != null) {
                        button3.setText(C2604.m7144(R.string.toolbar_backups));
                    }
                    Button button4 = (Button) linearLayout.findViewById(R.id.button_rebuild);
                    if (button4 != null) {
                        button4.setText(C2604.m7144(R.string.toolbar_rebuild));
                    }
                }
                if (m8088().getBoolean("lang_change", false)) {
                    m8088().edit().putBoolean("lang_change", false).commit();
                    m8088().getString("force_language", "default");
                    C2604.m7257(m1895());
                    C2604.m7257(m8089());
                    f9348.clear();
                    m1895().getMenuInflater().inflate(R.menu.mainmenu, f9348);
                    m8117(false);
                    C3592 c3592 = f9237;
                    if (c3592 != null) {
                        c3592.notifyDataSetChanged();
                    }
                }
                if (m8088().getInt("orientstion", 3) == 1) {
                    m1895().setRequestedOrientation(0);
                }
                if (m8088().getInt("orientstion", 3) == 2) {
                    m1895().setRequestedOrientation(1);
                }
                if (m8088().getInt("orientstion", 3) == 3) {
                    m1895().setRequestedOrientation(-1);
                }
                if (f9237 != null) {
                    if (m8088().getInt("sortby", 2) == 1) {
                        f9237.f10096 = new C3482();
                        f9237.m8284();
                    }
                    if (m8088().getInt("sortby", 2) == 2) {
                        f9237.f10096 = new C3483();
                        f9237.m8284();
                    }
                    if (m8088().getInt("sortby", 2) == 3) {
                        f9237.f10096 = new C3484();
                        f9237.m8284();
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ʿʻ, reason: contains not printable characters */
    public void m8131(Context context) {
        if (C4391.m9788(context)) {
            C4391.m9789(context, new C4385.C4386(context, "#1").m9781(new Intent(context, (Class<?>) MainActivity.class).setAction("android.intent.action.MAIN")).m9783("Lucky Patcher").m9780(IconCompat.m1554(context, R.drawable.ic_launcher)).m9779(), null);
        }
    }

    /* JADX INFO: renamed from: ʿʽ, reason: contains not printable characters */
    public boolean m8132(C3591 c3591, boolean z) {
        if (m8126(true)) {
            File file = new File(f9236 + "/Backup/Data/" + c3591.f10070 + InternalZipConstants.ZIP_FILE_SEPARATOR + System.currentTimeMillis());
            file.mkdirs();
            try {
                C2604.m7198(c3591.f10070);
                PackageInfo packageInfo = m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM);
                String strM7059 = C2604.m7059(c3591.f10070);
                String str = packageInfo.versionName;
                String str2 = "" + packageInfo.versionCode;
                String strReplace = "empty";
                try {
                    if (f9284 > 7) {
                        strReplace = m8089().getExternalFilesDir("").getAbsolutePath().replace("/files", "").replace(m8089().getPackageName(), c3591.f10070);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                String str3 = strReplace;
                m8102(str3);
                String strM7366 = new C2604("").m7366(f9269 + C1745.class.getName() + " " + c3591.f10070 + " " + strM7059 + " '" + file.getAbsolutePath() + "' '" + str3 + "' '" + str + "' " + str2);
                m8102(strM7366);
                if (strM7366.contains("errorLP")) {
                    if (z) {
                        m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.backup_data_error));
                        m8111(11);
                    }
                    return false;
                }
                try {
                    Drawable drawableLoadIcon = m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.loadIcon(m8092());
                    File file2 = new File(f9236 + "/Backup/Data/" + c3591.f10070 + "/icon.png");
                    if (!file2.exists()) {
                        C2604.m7246(drawableLoadIcon, file2);
                    }
                    File file3 = new File(f9236 + "/Backup/Data/" + c3591.f10070 + "/info.json");
                    if (!file3.exists()) {
                        C2604.m7244(file3, m8092().getApplicationInfo(c3591.f10070, 0).loadLabel(m8092()).toString());
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (strM7366.contains("empty data...")) {
                    if (z) {
                        m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.backup_data_empty));
                        m8111(11);
                    }
                    return false;
                }
                if (z) {
                    m8122(C2604.m7144(R.string.well_done), C2604.m7144(R.string.backup_data_success));
                    m8111(11);
                }
                return true;
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
                if (z) {
                    m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.backup_data_error));
                    m8111(11);
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                if (z) {
                    m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.backup_data_error));
                    m8111(11);
                }
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: ʿʾ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m8133() {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p085.C3069.m8133():void");
    }

    /* JADX INFO: renamed from: ʿˆ, reason: contains not printable characters */
    public void m8134() {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (File file : new File(f9236 + "/Backup/Data/" + f9238.f10070).listFiles()) {
            if (file.isDirectory() && new C2604().m7349(file, ".lpbkp")) {
                C3033 c3033 = new C3033(f9238.f10070, file);
                C2604.m7255(c3033, file);
                arrayList.add(c3033);
            }
            if (!z && file.getName().endsWith(".lpbkp")) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                long jLastModified = new File(f9236 + "/Backup/Data/" + f9238.f10070 + "/data.lpbkp").lastModified();
                C3033 c30332 = new C3033(f9238.f10070, C2604.m7063(file), simpleDateFormat.format(new Date(jLastModified)), jLastModified);
                C2604.m7255(c30332, C2604.m7063(file));
                arrayList.add(c30332);
                z = true;
            }
        }
        Collections.sort(arrayList, new C3491());
        f9248 = new C3510(mo1909(), R.layout.contextmenu, arrayList);
    }

    /* JADX INFO: renamed from: ʿˈ, reason: contains not printable characters */
    public void m8135(C3591 c3591, String str) throws Throwable {
        File file = new File(mo1909().getDir("bootlist", 0) + "/bootlist");
        if (str.contains("ads")) {
            c3591.f10076 = true;
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (true) {
                C3591[] c3591Arr = f9237.f10103;
                if (i >= c3591Arr.length) {
                    break;
                }
                C3591 c35912 = c3591Arr[i];
                if (c35912.f10076 || c35912.f10078 || c35912.f10077 || c35912.f10079) {
                    sb.append(c35912.f10070);
                    if (f9237.f10103[i].f10076) {
                        sb.append("%ads");
                    }
                    if (f9237.f10103[i].f10077) {
                        sb.append("%lvl");
                    }
                    if (f9237.f10103[i].f10078) {
                        sb.append("%custom");
                    }
                    if (f9237.f10103[i].f10079) {
                        sb.append("%object");
                    }
                    sb.append(",");
                }
                i++;
            }
            sb.append("\n");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                fileOutputStream.write(sb.toString().getBytes());
                fileOutputStream.close();
            } catch (FileNotFoundException unused) {
                Toast.makeText(mo1909(), "Error: bootlist file are not found!", 1).show();
            } catch (Exception e) {
                e.printStackTrace();
            }
            f9237.m8280(c3591);
        }
        if (str.contains("lvl")) {
            c3591.f10077 = true;
            StringBuilder sb2 = new StringBuilder();
            int i2 = 0;
            while (true) {
                C3591[] c3591Arr2 = f9237.f10103;
                if (i2 >= c3591Arr2.length) {
                    break;
                }
                C3591 c35913 = c3591Arr2[i2];
                if (c35913.f10076 || c35913.f10078 || c35913.f10077 || c35913.f10079) {
                    sb2.append(c35913.f10070);
                    if (f9237.f10103[i2].f10076) {
                        sb2.append("%ads");
                    }
                    if (f9237.f10103[i2].f10077) {
                        sb2.append("%lvl");
                    }
                    if (f9237.f10103[i2].f10078) {
                        sb2.append("%custom");
                    }
                    if (f9237.f10103[i2].f10079) {
                        sb2.append("%object");
                    }
                    sb2.append(",");
                }
                i2++;
            }
            sb2.append("\n");
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                fileOutputStream2.write(sb2.toString().getBytes());
                fileOutputStream2.close();
            } catch (FileNotFoundException unused2) {
                Toast.makeText(mo1909(), "Error: bootlist file are not found!", 1).show();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            f9237.m8280(c3591);
        }
        if (str.contains("custom")) {
            c3591.f10078 = true;
            File file2 = f9240;
            if (file2 != null) {
                try {
                    C2604.m6986(file2, new File(mo1909().getDir("bootlist", 0) + InternalZipConstants.ZIP_FILE_SEPARATOR + c3591.f10070));
                } catch (Exception unused3) {
                }
                f9237.m8280(c3591);
            }
        }
        m8111(3);
        m8202();
        C3028 c3028 = new C3028(mo1909(), R.layout.bootlistitemview, m8088().getInt("viewsize", 0), f9245);
        f9252 = c3028;
        c3028.notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: ʿˊ, reason: contains not printable characters */
    public void m8136() {
        C3006 c3006 = new C3006(f9230.mo1909());
        c3006.m8017(R.string.days_on_up);
        LinearLayout linearLayout = (LinearLayout) View.inflate(f9230.mo1909(), R.layout.child_day_on_up_pref_view, null);
        EditTextFix editTextFix = (EditTextFix) linearLayout.findViewById(R.id.editTextDOU);
        editTextFix.setText("" + m8088().getInt("days_on_up", 1));
        c3006.m8019(linearLayout);
        c3006.m8039(R.string.cancel, null).m8011(R.string.ok, new DialogInterfaceOnClickListenerC3385(editTextFix)).m8006().show();
    }

    /* JADX INFO: renamed from: ʿˋ, reason: contains not printable characters */
    public void m8137() {
        C3006 c3006 = new C3006(f9230.mo1909());
        c3006.m8017(R.string.dir_change);
        LinearLayout linearLayout = (LinearLayout) View.inflate(f9230.mo1909(), R.layout.child_change_dir_pref_view, null);
        ((EditTextFix) linearLayout.findViewById(R.id.editTextDir)).setText(m8088().getString("basepath", InternalZipConstants.ZIP_FILE_SEPARATOR));
        boolean[] zArr = {true};
        c3006.m8027(C2604.m7144(R.string.change_folder_checkbox), new C3386(zArr), true);
        c3006.m8019(linearLayout);
        File[] fileArr = new File[1];
        C3651.m8338(fileArr, new RunnableC3395(fileArr, zArr), new C3397(zArr));
    }

    /* JADX INFO: renamed from: ʿˎ, reason: contains not printable characters */
    public void m8138() {
        C3006 c3006 = new C3006(f9230.mo1909());
        c3006.m8017(R.string.please_enter_new_name_lp);
        LinearLayout linearLayout = (LinearLayout) View.inflate(f9230.mo1909(), R.layout.child_change_dir_pref_view, null);
        EditTextFix editTextFix = (EditTextFix) linearLayout.findViewById(R.id.editTextDir);
        editTextFix.setText(m8089().getApplicationInfo().loadLabel(m8092()).toString());
        c3006.m8019(linearLayout);
        c3006.m8039(R.string.cancel, null).m8011(R.string.ok, new DialogInterfaceOnClickListenerC3398(editTextFix)).m8006().show();
    }

    /* JADX INFO: renamed from: ʿˏ, reason: contains not printable characters */
    public void m8139(Intent intent) {
        ArrayList<Uri> parcelableArrayListExtra;
        if (intent != null) {
            try {
                Uri data = intent.getData();
                if (data != null) {
                    f9238 = null;
                    C3592 c3592 = f9237;
                    if (c3592 != null) {
                        c3592.m8281();
                    }
                    m8246(data, intent.getType());
                    return;
                }
                m8102("data intent:" + intent.getData());
                m8102("action intent:" + intent.getAction());
                m8102("type intent" + intent.getType());
                String action = intent.getAction();
                String type = intent.getType();
                if ("android.intent.action.SEND".equals(action) && type != null) {
                    Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM");
                    if (uri != null) {
                        f9238 = null;
                        C3592 c35922 = f9237;
                        if (c35922 != null) {
                            c35922.m8281();
                        }
                        m8246(uri, intent.getType());
                        return;
                    }
                    return;
                }
                if (!"android.intent.action.SEND_MULTIPLE".equals(action) || type == null || (parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.intent.extra.STREAM")) == null) {
                    return;
                }
                for (Uri uri2 : parcelableArrayListExtra) {
                    f9238 = null;
                    C3592 c35923 = f9237;
                    if (c35923 != null) {
                        c35923.m8281();
                    }
                    m8246(uri2, intent.getType());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʿי, reason: contains not printable characters */
    public void m8140() {
        DialogInterfaceOnClickListenerC3260 dialogInterfaceOnClickListenerC3260 = new DialogInterfaceOnClickListenerC3260();
        C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.message_clear_all_dalvik_cache), dialogInterfaceOnClickListenerC3260, dialogInterfaceOnClickListenerC3260, null);
    }

    /* JADX INFO: renamed from: ʿـ, reason: contains not printable characters */
    public void m8141() {
        if (m8088().getBoolean("vibration", false)) {
            Vibrator vibrator = (Vibrator) mo1909().getSystemService("vibrator");
            f9332 = vibrator;
            vibrator.vibrate(50L);
        }
        C3591 c3591 = f9238;
        if (!f9268) {
            C2604.m7267(c3591.f10070);
        } else {
            DialogInterfaceOnClickListenerC3444 dialogInterfaceOnClickListenerC3444 = new DialogInterfaceOnClickListenerC3444(c3591);
            C2604.m7276(c3591.f10071, C2604.m7144(R.string.message_clear_data), dialogInterfaceOnClickListenerC3444, dialogInterfaceOnClickListenerC3444, null);
        }
    }

    /* JADX INFO: renamed from: ʿᐧ, reason: contains not printable characters */
    public void m8142() {
        if (m8088().getBoolean("vibration", false)) {
            Vibrator vibrator = (Vibrator) mo1909().getSystemService("vibrator");
            f9332 = vibrator;
            vibrator.vibrate(50L);
        }
        m8116(new RunnableC3406());
    }

    /* JADX INFO: renamed from: ʿᴵ, reason: contains not printable characters */
    public void m8143() {
        f9378 = new ServiceConnectionC3549();
        if (this.f9413 == null) {
            try {
                Intent intent = new Intent(new String(C2908.m7829("Y29tLmFuZHJvaWQudmVuZGluZy5saWNlbnNpbmcuSUxpY2Vuc2luZ1NlcnZpY2U=")));
                intent.setPackage("com.android.vending");
                intent.putExtra("xexe", "lp");
                boolean zBindService = false;
                try {
                    if (!m8092().queryIntentServices(intent, 0).isEmpty()) {
                        for (ResolveInfo resolveInfo : m8092().queryIntentServices(intent, 0)) {
                            String str = resolveInfo.serviceInfo.packageName;
                            if (str != null && str.equals("com.android.vending")) {
                                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                                ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                                Intent intent2 = new Intent();
                                intent2.setComponent(componentName);
                                intent2.putExtra("xexe", "lp");
                                f9297.post(new RunnableC3556());
                                zBindService = m8089().bindService(intent2, f9378, 1);
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    m8111(11);
                }
                if (zBindService) {
                    return;
                }
                m8081();
                m8111(11);
            } catch (SecurityException e2) {
                e2.printStackTrace();
                m8081();
            } catch (C2909 e3) {
                e3.printStackTrace();
                m8081();
            }
        }
    }

    /* JADX INFO: renamed from: ʿᵔ, reason: contains not printable characters */
    public void m8144() {
        C3651.m8360();
        m8102("LuckyPatcher: Start core.jar test!");
    }

    /* JADX INFO: renamed from: ʿᵢ, reason: contains not printable characters */
    public void m8145() {
        m8116(new RunnableC3523());
        m8102("LuckyPatcher: Start core.jar test!");
    }

    /* JADX INFO: renamed from: ʿⁱ, reason: contains not printable characters */
    public void m8146() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C3841(R.string.context_backup_apk, 0, "#cccccc", R.drawable.context_backup));
        if (f9268) {
            arrayList.add(new C3841(R.string.context_backup_data, 0, "#cccccc", R.drawable.context_backup));
        }
        C3651.m8321(arrayList, false);
    }

    /* JADX INFO: renamed from: ʿﹳ, reason: contains not printable characters */
    public void m8147() {
        ArrayList<C2733> arrayListM7431 = new C2731(mo1909(), f9238.f10070).m7431();
        if (arrayListM7431.size() == 0) {
            arrayListM7431.add(new C2733(C2604.m7144(R.string.empty), "", "", 0, 0));
        }
        f9249 = new C3489(mo1909(), R.layout.contextmenu, arrayListM7431);
    }

    /* JADX INFO: renamed from: ʿﹶ, reason: contains not printable characters */
    public void m8148() {
        boolean z;
        boolean zM7349;
        ArrayList arrayList = new ArrayList();
        try {
            for (File file : new File(f9236 + "/Backup").listFiles()) {
                if (file.getName().startsWith(f9238.f10070) || file.getName().startsWith(C2604.m6984(f9238.f10071))) {
                    z = true;
                    break;
                }
            }
        } catch (Exception unused) {
            m8102("LuckyPatcher error: backup files or directory not found!");
        }
        z = false;
        new File(f9236 + "/Backup/Data/" + f9238.f10070).listFiles();
        try {
            zM7349 = new C2604().m7349(new File(f9236 + "/Backup/Data/" + f9238.f10070), ".lpbkp");
        } catch (Throwable th) {
            th.printStackTrace();
            zM7349 = false;
        }
        if (z) {
            arrayList.add(new C3841(R.string.context_restore_apk, 0, "#cccccc", R.drawable.context_restore));
        }
        if (zM7349 && f9268) {
            arrayList.add(new C3841(R.string.context_restore_data, 0, "#cccccc", R.drawable.context_restore));
        }
        C3651.m8321(arrayList, false);
    }

    /* JADX INFO: renamed from: ʿﾞ, reason: contains not printable characters */
    public void m8149() {
        ArrayList arrayList = new ArrayList();
        List<ResolveInfo> listQueryIntentServices = m8092().queryIntentServices(new Intent("com.google.android.gms.ads.identifier.service.START"), 0);
        if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
            arrayList.add(new C3841(R.string.context_disable_google_ads, 0, "#99cccc", R.drawable.context_ads));
        }
        arrayList.add(new C3841(R.string.context_removeAds, 0, "#99cccc", R.drawable.context_ads));
        arrayList.add(new C3841(R.string.context_disableActivity, 0, "#99cccc", R.drawable.context_ads));
        C3651.m8321(arrayList, false);
    }

    /* JADX INFO: renamed from: ˆʻ, reason: contains not printable characters */
    public void m8150() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C3841(R.string.contextmultipatchrebuild, 0, "#9999cc", R.drawable.context_deodex));
        if (f9238.f10080) {
            arrayList.add(new C3841(R.string.createapkcustom, 0, "#ffff99", R.drawable.context_custom_patch));
        }
        arrayList.add(new C3841(R.string.createapklvl, 0, "#66cc66", R.drawable.context_lvl));
        arrayList.add(new C3841(R.string.createapkads, 0, "#99cccc", R.drawable.context_ads));
        arrayList.add(new C3841(R.string.createapksupport, 0, "#66cc66", R.drawable.context_lvl));
        arrayList.add(new C3841(R.string.context_crt_apk_permission, 0, "#cc99cc", R.drawable.context_permissions));
        arrayList.add(new C3841(R.string.context_resign_app, 0, "#ffcc66", R.mipmap.clone));
        arrayList.add(new C3841(R.string.context_original_resign_app, C2604.m7147(R.string.context_original_resign_app, C2604.m7144(R.string.contextcorepatch2)), 0, "", "#ffcc66", R.mipmap.clone));
        if (f9268) {
            C3651.m8321(arrayList, false);
            return;
        }
        C3651.m8323(C2604.m7144(R.string.createapk) + ":", arrayList, false);
    }

    /* JADX INFO: renamed from: ˆʼ, reason: contains not printable characters */
    public void m8151() {
        m8116(new RunnableC3248(f9238));
    }

    /* JADX INFO: renamed from: ˆʽ, reason: contains not printable characters */
    public void m8152() {
        C3591 c3591 = f9238;
        if (f9268) {
            m8116(new RunnableC3343(c3591));
        } else {
            m8150();
        }
    }

    /* JADX INFO: renamed from: ˆʾ, reason: contains not printable characters */
    public void m8153() {
        m8116(new RunnableC3387(f9238));
    }

    /* JADX INFO: renamed from: ˆʿ, reason: contains not printable characters */
    public void m8154() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C3841(R.string.context_automodeslvl, 0, "#66cc66", R.drawable.context_lvl));
        arrayList.add(new C3841(R.string.contextselpatt, 0, "#66cc66", R.drawable.context_lvl));
        C3651.m8321(arrayList, false);
    }

    /* JADX INFO: renamed from: ˆˈ, reason: contains not printable characters */
    public void m8155() {
        if (m8088().getBoolean("vibration", false)) {
            Vibrator vibrator = (Vibrator) mo1909().getSystemService("vibrator");
            f9332 = vibrator;
            vibrator.vibrate(50L);
        }
        try {
            m8152();
        } catch (Exception e) {
            m8102("LuckyPatcher (Context menu click): " + e);
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˆˉ, reason: contains not printable characters */
    public void m8156() {
        if (m8088().getBoolean("vibration", false)) {
            Vibrator vibrator = (Vibrator) mo1909().getSystemService("vibrator");
            f9332 = vibrator;
            vibrator.vibrate(50L);
        }
        try {
            m8153();
        } catch (Exception e) {
            m8102("LuckyPatcher (Context menu click): " + e);
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:222:0x0621, code lost:
    
        r3 = r9.getChildNodes();
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x062a, code lost:
    
        if (r14 >= r3.getLength()) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x062c, code lost:
    
        r6 = r3.item(r14);
        r9 = new java.lang.StringBuilder();
        r12 = r22;
        r9.append(r12);
        r9.append(r6.getNodeName());
        m8102(r9.toString());
        r13 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0652, code lost:
    
        if (r6.getNodeName().equals(r13) == false) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0654, code lost:
    
        r9 = r6.getChildNodes();
        r16 = r3;
        r22 = r12;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0661, code lost:
    
        if (r3 >= r9.getLength()) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0663, code lost:
    
        r12 = new java.lang.StringBuilder();
        r12.append("perm0:");
        r21 = r13;
        r12.append(r9.item(r3).getNodeName());
        m8102(r12.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x068b, code lost:
    
        if (r9.item(r3).getNodeName().equals("item") == false) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x068d, code lost:
    
        r12 = (org.w3c.dom.Element) r9.item(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x069b, code lost:
    
        if (r12.getAttribute("name").contains("chelpa.disabled.") == false) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x069d, code lost:
    
        r17 = r9;
        r18 = r14;
        r4.add(new p085.C3590(r12.getAttribute("name"), false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x06af, code lost:
    
        r17 = r9;
        r18 = r14;
        r4.add(new p085.C3590(r12.getAttribute("name"), true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x06c0, code lost:
    
        m8102("perm:" + r12.getAttribute("name"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x06d7, code lost:
    
        r17 = r9;
        r18 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x06db, code lost:
    
        r3 = r3 + 1;
        r9 = r17;
        r14 = r18;
        r13 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x06e5, code lost:
    
        r21 = r13;
        r18 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x06ea, code lost:
    
        r16 = r3;
        r22 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x06f7, code lost:
    
        if (r6.getNodeName().equals("disabled-components") == false) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x06f9, code lost:
    
        r3 = r6.getChildNodes();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0702, code lost:
    
        if (r9 >= r3.getLength()) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0704, code lost:
    
        m8102("perm0:" + r3.item(r9).getNodeName());
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x072a, code lost:
    
        if (r3.item(r9).getNodeName().equals("item") == false) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x072c, code lost:
    
        r12 = (org.w3c.dom.Element) r3.item(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x073a, code lost:
    
        if (r12.getAttribute("name").contains("chelpa.disabled.") == false) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x073c, code lost:
    
        r13 = r2.requestedPermissions;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x073e, code lost:
    
        if (r13 == null) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x0741, code lost:
    
        if (r13.length == 0) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0743, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0744, code lost:
    
        r14 = r2.requestedPermissions;
        r17 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0749, code lost:
    
        if (r13 >= r14.length) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0755, code lost:
    
        if (r14[r13].equals(r12.getAttribute("name")) == false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0757, code lost:
    
        r4.add(new p085.C3590(r12.getAttribute("name"), false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0765, code lost:
    
        r13 = r13 + 1;
        r3 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x076a, code lost:
    
        r17 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x076d, code lost:
    
        r17 = r3;
        r3 = r2.requestedPermissions;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0771, code lost:
    
        if (r3 == null) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0774, code lost:
    
        if (r3.length == 0) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0776, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0777, code lost:
    
        r13 = r2.requestedPermissions;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x077a, code lost:
    
        if (r3 >= r13.length) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0786, code lost:
    
        if (r13[r3].equals(r12.getAttribute("name")) == false) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x0788, code lost:
    
        r4.add(new p085.C3590(r12.getAttribute("name"), true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0796, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0799, code lost:
    
        m8102("perm:" + r12.getAttribute("name"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x07b0, code lost:
    
        r17 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x07b2, code lost:
    
        r9 = r9 + 1;
        r3 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x07c0, code lost:
    
        if (r6.getNodeName().equals(r10) == false) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x07c2, code lost:
    
        r3 = r6.getChildNodes();
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x07cb, code lost:
    
        if (r14 >= r3.getLength()) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x07cd, code lost:
    
        m8102("perm0:" + r3.item(r14).getNodeName());
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x07f3, code lost:
    
        if (r3.item(r14).getNodeName().equals("item") == false) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x07f5, code lost:
    
        r6 = (org.w3c.dom.Element) r3.item(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0803, code lost:
    
        if (r6.getAttribute("name").contains("chelpa.disabled.") == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0805, code lost:
    
        r9 = r2.requestedPermissions;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0807, code lost:
    
        if (r9 == null) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x080a, code lost:
    
        if (r9.length == 0) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x080c, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x080d, code lost:
    
        r12 = r2.requestedPermissions;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0810, code lost:
    
        if (r9 >= r12.length) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x081c, code lost:
    
        if (r12[r9].equals(r6.getAttribute("name")) == false) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x081e, code lost:
    
        r4.add(new p085.C3590(r6.getAttribute("name"), false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x082c, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0831, code lost:
    
        r9 = r2.requestedPermissions;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0833, code lost:
    
        if (r9 == null) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0836, code lost:
    
        if (r9.length == 0) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0838, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0839, code lost:
    
        r12 = r2.requestedPermissions;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x083c, code lost:
    
        if (r9 >= r12.length) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0848, code lost:
    
        if (r12[r9].equals(r6.getAttribute("name")) == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x084a, code lost:
    
        r4.add(new p085.C3590(r6.getAttribute("name"), true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0858, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x085c, code lost:
    
        m8102("perm:" + r6.getAttribute("name"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0874, code lost:
    
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0878, code lost:
    
        r14 = r18 + 1;
        r3 = r16;
     */
    /* JADX INFO: renamed from: ˆˊ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m8157() {
        /*
            Method dump skipped, instruction units count: 2229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p085.C3069.m8157():void");
    }

    /* JADX INFO: renamed from: ˆˋ, reason: contains not printable characters */
    public void m8158() {
        ArrayList arrayList = new ArrayList();
        if (f9238.f10085) {
            arrayList.add(new C3841(R.string.context_disableComponents, 0, "#cc99cc", R.drawable.context_permissions));
            arrayList.add(new C3841(R.string.context_safe_sign_apk_permission, 0, "#cc99cc", R.drawable.context_permissions));
        } else {
            arrayList.add(new C3841(R.string.context_disableComponents, 0, "#cc99cc", R.drawable.context_permissions));
            arrayList.add(new C3841(R.string.context_hard_apk_permission, 0, "#cc99cc", R.drawable.context_permissions));
            arrayList.add(new C3841(R.string.context_safe_sign_apk_permission, 0, "#cc99cc", R.drawable.context_permissions));
        }
        C3651.m8321(arrayList, false);
    }

    /* JADX INFO: renamed from: ˆˎ, reason: contains not printable characters */
    public void m8159() {
        ArrayList arrayList = new ArrayList();
        String strM7042 = f9267.toLowerCase().endsWith(".apk") ? C2604.m7039(f9267, 1).packageName : "";
        if (C2604.m7168(f9267)) {
            strM7042 = C2604.m7042(new File(f9267));
        }
        arrayList.add(new C3841(R.string.contextmultipatchrebuild, 0, "#9999cc", R.drawable.context_deodex));
        if (C2604.m7175(strM7042)) {
            arrayList.add(new C3841(R.string.createapkcustom, 0, "#ffff99", R.drawable.context_custom_patch));
        }
        arrayList.add(new C3841(R.string.createapklvl, 0, "#66cc66", R.drawable.context_lvl));
        arrayList.add(new C3841(R.string.createapkads, 0, "#99cccc", R.drawable.context_ads));
        arrayList.add(new C3841(R.string.createapksupport, 0, "#66cc66", R.drawable.context_lvl));
        arrayList.add(new C3841(R.string.context_crt_apk_permission, 0, "#cc99cc", R.drawable.context_permissions));
        arrayList.add(new C3841(R.string.cloneApplication, 0, "#ffcc66", R.mipmap.clone));
        arrayList.add(new C3841(R.string.context_resign_app, 0, "#ffcc66", R.mipmap.clone));
        arrayList.add(new C3841(R.string.context_original_resign_app, C2604.m7147(R.string.context_original_resign_app, C2604.m7144(R.string.contextcorepatch2)), 0, "", "#ffcc66", R.mipmap.clone));
        C3651.m8321(arrayList, false);
    }

    /* JADX INFO: renamed from: ˆˏ, reason: contains not printable characters */
    public void m8160() {
        m8102("LuckyPatcher: Core patch start!");
        Thread thread = new Thread(new RunnableC3266());
        thread.setPriority(10);
        thread.start();
    }

    /* JADX INFO: renamed from: ˆˑ, reason: contains not printable characters */
    public void m8161() {
        ArrayList arrayList = new ArrayList();
        if (f9268 && m8088().getBoolean("supersu_mount_namespace_separation", false)) {
            arrayList.add(new C3841(R.string.troubleshooting_supersu_namespace_separation, 0, "#FFFFFFFF"));
        }
        List<ResolveInfo> listQueryIntentActivities = m8089().getPackageManager().queryIntentActivities(new Intent("com.google.android.gms.settings.VERIFY_APPS_SETTINGS"), 65536);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
            arrayList.add(new C3841(R.string.context_trouble_enable_playprotect, 0, "#FFFFFFFF"));
        } else {
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                arrayList.add(new C3841(R.string.context_trouble_run_playprotect_dialog, 0, "#FFFFFFFF"));
            }
        }
        if (f9284 >= 26 && f9268) {
            C2705 c2705 = new C2705();
            c2705.f7408 = true;
            c2705.f7409 = true;
            if (C2604.m7079(c2705).size() > 0) {
                arrayList.add(new C3841(R.string.generate_log_for_core_oj_jar_fix_android_patches, 0, "#FFFFFFFF"));
            }
        }
        if (f9284 >= 24 && f9268) {
            C2705 c27052 = new C2705();
            c27052.f7406 = true;
            c27052.f7405 = true;
            if (C2604.m7079(c27052).size() > 0) {
                arrayList.add(new C3841(R.string.generate_log_for_conscrypt_jar_fix_android_patches, 0, "#FFFFFFFF"));
            }
        }
        if (f9284 >= 21 && f9268) {
            C2705 c27053 = new C2705();
            c27053.f7404 = true;
            c27053.f7403 = true;
            if (C2604.m7079(c27053).size() > 0) {
                arrayList.add(new C3841(R.string.generate_log_for_core_jar_fix_android_patches, 0, "#FFFFFFFF"));
            }
            C2705 c27054 = new C2705();
            c27054.f7411 = true;
            c27054.f7412 = true;
            if (C2604.m7079(c27054).size() > 0) {
                arrayList.add(new C3841(R.string.generate_log_for_services_odex_fix_android_patches, 0, "#FFFFFFFF"));
            }
        }
        if (f9284 >= 28 && f9268) {
            C2705 c27055 = new C2705();
            c27055.f7417 = true;
            c27055.f7418 = true;
            if (C2604.m7079(c27055).size() > 0) {
                arrayList.add(new C3841(R.string.generate_log_for_framework_fix_android_patches, 0, "#FFFFFFFF"));
            }
        }
        if (f9284 >= 26 && f9268) {
            arrayList.add(new C3841(R.string.remove_android_art_update, R.string.remove_android_art_update_description, "#FFFFFFFF"));
        }
        C3651.m8321(arrayList, false);
    }

    /* JADX INFO: renamed from: ˆי, reason: contains not printable characters */
    void m8162() {
        if (m8088().getBoolean("first_run_copy_custom_patches", false)) {
            return;
        }
        try {
            m8088().edit().putBoolean("first_run_copy_custom_patches", true);
            File file = new File(f9236);
            File file2 = new File(f9236 + "/CustomPatches");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file3 : fileArrListFiles) {
                    String name = file3.getName();
                    if (file3.isFile() && !name.equals("AdsBlockList.txt") && !name.equals("AdsBlockList_user_edit.txt")) {
                        file3.renameTo(new File(file2 + InternalZipConstants.ZIP_FILE_SEPARATOR + name));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˆٴ, reason: contains not printable characters */
    public void m8163(String str) {
        m8102("LuckyPatcher: Core patch start!");
        Thread thread = new Thread(new RunnableC3272(str));
        thread.setPriority(10);
        if (C2604.m7183(m8089().getPackageName())) {
            m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_app_installed_on_sdcard_block));
        } else {
            thread.start();
        }
    }

    /* JADX INFO: renamed from: ˆᴵ, reason: contains not printable characters */
    public void m8164(boolean z, C2692 c2692) {
        m8116(new RunnableC3578(z, c2692));
    }

    /* JADX INFO: renamed from: ˆᵎ, reason: contains not printable characters */
    public void m8165() {
        if (m8126(true)) {
            DialogInterfaceOnClickListenerC3082 dialogInterfaceOnClickListenerC3082 = new DialogInterfaceOnClickListenerC3082();
            C2604.m7276(C2604.m7144(R.string.warning), C2604.m7147(R.string.delete_file_message, new File(f9267).getName()), dialogInterfaceOnClickListenerC3082, dialogInterfaceOnClickListenerC3082, null);
        }
    }

    /* JADX INFO: renamed from: ˆᵔ, reason: contains not printable characters */
    public void m8166(String str, String str2, String str3, boolean z) {
        m8116(new RunnableC3449(str, str3, str2, z));
        m8102("LuckyPatcher: Start core.jar test!");
    }

    /* JADX INFO: renamed from: ˆᵢ, reason: contains not printable characters */
    public void m8167(Integer num) {
        DialogInterfaceOnClickListenerC3264 dialogInterfaceOnClickListenerC3264 = new DialogInterfaceOnClickListenerC3264(num);
        C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.message_reboot), dialogInterfaceOnClickListenerC3264, dialogInterfaceOnClickListenerC3264, null);
    }

    /* JADX INFO: renamed from: ˆⁱ, reason: contains not printable characters */
    public void m8168(String str, boolean z) {
        m8116(new RunnableC3486(z, str));
        m8102("LuckyPatcher: Start core.jar test!");
    }

    /* JADX WARN: Removed duplicated region for block: B:248:0x0919  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0941  */
    /* JADX WARN: Removed duplicated region for block: B:324:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ˆﹳ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m8169(p085.C3591 r28, p085.C3590 r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p085.C3069.m8169(ʾˈ.ᵎ, ʾˈ.ᴵ):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0142 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x020b A[Catch: all -> 0x013c, TryCatch #4 {all -> 0x013c, blocks: (B:34:0x00c7, B:37:0x00ed, B:47:0x0144, B:49:0x0167, B:52:0x016e, B:54:0x0179, B:55:0x017c, B:56:0x018a, B:58:0x0191, B:60:0x0196, B:62:0x019c, B:68:0x01d9, B:63:0x01af, B:65:0x01ba, B:67:0x01c0, B:69:0x01dd, B:72:0x01ed, B:74:0x020b, B:83:0x028c, B:85:0x029b, B:88:0x02aa, B:90:0x02ba, B:95:0x02de, B:103:0x02ec, B:101:0x02e8, B:77:0x0230, B:71:0x01e7, B:78:0x024f, B:81:0x026f), top: B:111:0x00c7, inners: #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x024f A[Catch: all -> 0x013c, TryCatch #4 {all -> 0x013c, blocks: (B:34:0x00c7, B:37:0x00ed, B:47:0x0144, B:49:0x0167, B:52:0x016e, B:54:0x0179, B:55:0x017c, B:56:0x018a, B:58:0x0191, B:60:0x0196, B:62:0x019c, B:68:0x01d9, B:63:0x01af, B:65:0x01ba, B:67:0x01c0, B:69:0x01dd, B:72:0x01ed, B:74:0x020b, B:83:0x028c, B:85:0x029b, B:88:0x02aa, B:90:0x02ba, B:95:0x02de, B:103:0x02ec, B:101:0x02e8, B:77:0x0230, B:71:0x01e7, B:78:0x024f, B:81:0x026f), top: B:111:0x00c7, inners: #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x029b A[Catch: all -> 0x013c, TryCatch #4 {all -> 0x013c, blocks: (B:34:0x00c7, B:37:0x00ed, B:47:0x0144, B:49:0x0167, B:52:0x016e, B:54:0x0179, B:55:0x017c, B:56:0x018a, B:58:0x0191, B:60:0x0196, B:62:0x019c, B:68:0x01d9, B:63:0x01af, B:65:0x01ba, B:67:0x01c0, B:69:0x01dd, B:72:0x01ed, B:74:0x020b, B:83:0x028c, B:85:0x029b, B:88:0x02aa, B:90:0x02ba, B:95:0x02de, B:103:0x02ec, B:101:0x02e8, B:77:0x0230, B:71:0x01e7, B:78:0x024f, B:81:0x026f), top: B:111:0x00c7, inners: #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ba A[Catch: all -> 0x013c, TRY_LEAVE, TryCatch #4 {all -> 0x013c, blocks: (B:34:0x00c7, B:37:0x00ed, B:47:0x0144, B:49:0x0167, B:52:0x016e, B:54:0x0179, B:55:0x017c, B:56:0x018a, B:58:0x0191, B:60:0x0196, B:62:0x019c, B:68:0x01d9, B:63:0x01af, B:65:0x01ba, B:67:0x01c0, B:69:0x01dd, B:72:0x01ed, B:74:0x020b, B:83:0x028c, B:85:0x029b, B:88:0x02aa, B:90:0x02ba, B:95:0x02de, B:103:0x02ec, B:101:0x02e8, B:77:0x0230, B:71:0x01e7, B:78:0x024f, B:81:0x026f), top: B:111:0x00c7, inners: #5, #6 }] */
    /* JADX INFO: renamed from: ˆﹶ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m8170(java.lang.String r17, java.lang.String r18, java.lang.Runnable r19, java.lang.Runnable r20) {
        /*
            Method dump skipped, instruction units count: 767
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p085.C3069.m8170(java.lang.String, java.lang.String, java.lang.Runnable, java.lang.Runnable):boolean");
    }

    /* JADX INFO: renamed from: ˆﾞ, reason: contains not printable characters */
    void m8171(ArrayList<C2719> arrayList) {
        C2604.m7012(arrayList, new RunnableC3535(arrayList), new RunnableC3072(arrayList));
    }

    /* JADX INFO: renamed from: ˈʼ, reason: contains not printable characters */
    public void m8172() throws Throwable {
        C3069 c3069 = this;
        C2906 c2906 = new C2906(f9379, c3069.f9415, Settings.Secure.getString(mo1909().getContentResolver(), "android_id"));
        String string = Long.toString(System.currentTimeMillis() + 62208000000L);
        String string2 = Long.toString(System.currentTimeMillis() + 62208000000L);
        String strM7827 = c2906.m7827(string, "validityTimestamp");
        String strM78272 = c2906.m7827("256", "lastResponse");
        String str = "retryUntil";
        String strM78273 = c2906.m7827(string2, "retryUntil");
        String strM78274 = c2906.m7827("10", "maxRetries");
        String strM78275 = c2906.m7827("0", "retryCount");
        String str2 = strM78272;
        String[] strArr = {"/data/data/", "/dbdata/databases/"};
        String[] strArr2 = c3069.f9417;
        String str3 = "lastResponse";
        int length = strArr2.length;
        String str4 = strM78273;
        int i = 0;
        while (i < length) {
            int i2 = length;
            String str5 = strArr2[i];
            int i3 = i;
            String[] strArr3 = strArr2;
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                String str6 = strArr[i4];
                String[] strArr4 = strArr;
                StringBuilder sb = new StringBuilder();
                sb.append(str6);
                int i6 = i4;
                sb.append(c3069.f9415);
                sb.append(InternalZipConstants.ZIP_FILE_SEPARATOR);
                String str7 = str;
                sb.append(c3069.f9416);
                sb.append(InternalZipConstants.ZIP_FILE_SEPARATOR);
                sb.append(str5);
                if (C2604.m7015(sb.toString())) {
                    StringBuilder sb2 = new StringBuilder();
                    String str8 = strM78274;
                    sb2.append(C2604.m7058(mo1909()));
                    sb2.append(InternalZipConstants.ZIP_FILE_SEPARATOR);
                    sb2.append(str5);
                    File file = new File(sb2.toString());
                    File file2 = new File(str6 + c3069.f9415 + InternalZipConstants.ZIP_FILE_SEPARATOR + c3069.f9416 + InternalZipConstants.ZIP_FILE_SEPARATOR + str5);
                    try {
                        file.createNewFile();
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                        xmlSerializerNewSerializer.setOutput(fileOutputStream, "UTF-8");
                        xmlSerializerNewSerializer.startDocument(null, Boolean.TRUE);
                        xmlSerializerNewSerializer.setFeature("http://xmlpull.org/v1/doc/features.html#indent-output", true);
                        xmlSerializerNewSerializer.startTag(null, PolicyMappingsExtension.MAP);
                        xmlSerializerNewSerializer.startTag(null, "string");
                        xmlSerializerNewSerializer.attribute("", "name", "validityTimestamp");
                        xmlSerializerNewSerializer.text(strM7827);
                        xmlSerializerNewSerializer.endTag(null, "string");
                        xmlSerializerNewSerializer.startTag(null, "string");
                        xmlSerializerNewSerializer.attribute("", "name", "retryCount");
                        xmlSerializerNewSerializer.text(strM78275);
                        xmlSerializerNewSerializer.endTag(null, "string");
                        xmlSerializerNewSerializer.startTag(null, "string");
                        xmlSerializerNewSerializer.attribute("", "name", "maxRetries");
                        strM78274 = str8;
                        try {
                            xmlSerializerNewSerializer.text(strM78274);
                            xmlSerializerNewSerializer.endTag(null, "string");
                            xmlSerializerNewSerializer.startTag(null, "string");
                            try {
                                xmlSerializerNewSerializer.attribute("", "name", str7);
                                str7 = str7;
                                String str9 = str4;
                                try {
                                    xmlSerializerNewSerializer.text(str9);
                                    str4 = str9;
                                    xmlSerializerNewSerializer.endTag(null, "string");
                                    xmlSerializerNewSerializer.startTag(null, "string");
                                    String str10 = str3;
                                    try {
                                        xmlSerializerNewSerializer.attribute("", "name", str10);
                                        str3 = str10;
                                        String str11 = str2;
                                        try {
                                            xmlSerializerNewSerializer.text(str11);
                                            str2 = str11;
                                            xmlSerializerNewSerializer.endTag(null, "string");
                                            xmlSerializerNewSerializer.endTag(null, PolicyMappingsExtension.MAP);
                                            xmlSerializerNewSerializer.endDocument();
                                            xmlSerializerNewSerializer.flush();
                                            fileOutputStream.close();
                                        } catch (Exception unused) {
                                            str2 = str11;
                                        }
                                    } catch (Exception unused2) {
                                        str3 = str10;
                                    }
                                } catch (Exception unused3) {
                                    str4 = str9;
                                }
                            } catch (Exception unused4) {
                                str7 = str7;
                            }
                        } catch (Exception unused5) {
                        }
                    } catch (Exception unused6) {
                        strM78274 = str8;
                    }
                    C2604.m6988(C2604.m7058(mo1909()) + InternalZipConstants.ZIP_FILE_SEPARATOR + str5, file2.getAbsolutePath(), false, false);
                    if (new File(C2604.m7058(mo1909()) + InternalZipConstants.ZIP_FILE_SEPARATOR + str5).exists()) {
                        new File(C2604.m7058(mo1909()) + InternalZipConstants.ZIP_FILE_SEPARATOR + str5).delete();
                    }
                    C2604.m7242("chmod 777 " + file2.getAbsolutePath());
                }
                i4 = i6 + 1;
                c3069 = this;
                strArr = strArr4;
                str = str7;
            }
            i = i3 + 1;
            c3069 = this;
            length = i2;
            strArr2 = strArr3;
        }
    }

    /* JADX INFO: renamed from: ˈʽ, reason: contains not printable characters */
    public void m8173() {
        m8116(new RunnableC3508());
    }

    /* JADX INFO: renamed from: ˈʾ, reason: contains not printable characters */
    public void m8174() {
        m8116(new RunnableC3511());
    }

    /* JADX INFO: renamed from: ˈʿ, reason: contains not printable characters */
    public void m8175() {
        m8116(new RunnableC3492());
    }

    /* JADX INFO: renamed from: ˈˆ, reason: contains not printable characters */
    public void m8176() {
        m8116(new RunnableC3519());
    }

    /* JADX INFO: renamed from: ˈˉ, reason: contains not printable characters */
    public void m8177() {
        m8116(new RunnableC3515());
    }

    /* JADX INFO: renamed from: ˈˊ, reason: contains not printable characters */
    public void m8178() {
        PackageInfo packageInfo;
        ArrayList arrayList = new ArrayList();
        try {
            packageInfo = m8092().getPackageInfo(f9238.f10070, 12815);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        } catch (RuntimeException e2) {
            e2.printStackTrace();
            try {
                packageInfo = m8092().getPackageInfo(f9238.f10070, 12814);
            } catch (PackageManager.NameNotFoundException e3) {
                e3.printStackTrace();
                packageInfo = null;
            }
        }
        ActivityInfo[] activityInfoArr = packageInfo.activities;
        if (activityInfoArr != null && activityInfoArr.length != 0) {
            arrayList.add(new C3029(C2604.m7144(R.string.header_activities), true, false, false, false, false, false, true));
            for (int i = 0; i < packageInfo.activities.length; i++) {
                if (m8092().getComponentEnabledSetting(new ComponentName(f9238.f10070, packageInfo.activities[i].name)) == 2) {
                    arrayList.add(new C3029(packageInfo.activities[i].name, false, false, true, false, false, false, false));
                } else {
                    arrayList.add(new C3029(packageInfo.activities[i].name, true, false, true, false, false, false, false));
                }
            }
        }
        ActivityInfo[] activityInfoArr2 = packageInfo.receivers;
        if (activityInfoArr2 != null && activityInfoArr2.length != 0) {
            arrayList.add(new C3029(C2604.m7144(R.string.header_receivers), true, false, false, false, false, false, true));
            for (int i2 = 0; i2 < packageInfo.receivers.length; i2++) {
                if (m8092().getComponentEnabledSetting(new ComponentName(f9238.f10070, packageInfo.receivers[i2].name)) == 2) {
                    arrayList.add(new C3029(packageInfo.receivers[i2].name, false, false, false, false, false, true, false));
                } else {
                    arrayList.add(new C3029(packageInfo.receivers[i2].name, true, false, false, false, false, true, false));
                }
            }
        }
        ProviderInfo[] providerInfoArr = packageInfo.providers;
        if (providerInfoArr != null && providerInfoArr.length != 0) {
            arrayList.add(new C3029(C2604.m7144(R.string.header_providers), true, false, false, false, false, false, true));
            for (int i3 = 0; i3 < packageInfo.providers.length; i3++) {
                if (m8092().getComponentEnabledSetting(new ComponentName(f9238.f10070, packageInfo.providers[i3].name)) == 2) {
                    arrayList.add(new C3029(packageInfo.providers[i3].name, false, false, false, true, false, false, false));
                } else {
                    arrayList.add(new C3029(packageInfo.providers[i3].name, true, false, false, true, false, false, false));
                }
            }
        }
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null && serviceInfoArr.length != 0) {
            arrayList.add(new C3029(C2604.m7144(R.string.header_services), true, false, false, false, false, false, true));
            for (int i4 = 0; i4 < packageInfo.services.length; i4++) {
                if (m8092().getComponentEnabledSetting(new ComponentName(f9238.f10070, packageInfo.services[i4].name)) == 2) {
                    arrayList.add(new C3029(packageInfo.services[i4].name, false, false, false, false, true, false, false));
                } else {
                    arrayList.add(new C3029(packageInfo.services[i4].name, true, false, false, false, true, false, false));
                }
            }
        }
        if (arrayList.size() <= 0) {
            arrayList.add(new C3029(C2604.m7144(R.string.permission_not_found), true, false, false, false, false, false, true));
        }
        C3025<C3029> c3025 = f9251;
        if (c3025 != null) {
            c3025.notifyDataSetChanged();
        }
        f9251 = new C3133(mo1909(), R.layout.contextmenu, arrayList);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ˈˏ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ActivityC0618 mo1909() {
        if (m1920()) {
            f9244 = (MainActivity) m1895();
        }
        if (f9244 == null) {
            f9244 = (MainActivity) App.getInstance();
        }
        return f9244;
    }

    /* JADX INFO: renamed from: ˈי, reason: contains not printable characters */
    public void m8180() {
        PackageInfo packageInfo;
        ArrayList arrayList = new ArrayList();
        try {
            packageInfo = m8092().getPackageInfo(f9238.f10070, 8705);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        for (int i = 0; i < packageInfo.activities.length; i++) {
            if (m8092().getComponentEnabledSetting(new ComponentName(f9238.f10070, packageInfo.activities[i].name)) == 2) {
                if (!packageInfo.activities[i].name.startsWith("disabled_")) {
                    arrayList.add(new C3590(packageInfo.activities[i].name, false));
                }
            } else if (!packageInfo.activities[i].name.startsWith("disabled_")) {
                arrayList.add(new C3590(packageInfo.activities[i].name, true));
            }
        }
        if (arrayList.size() <= 0) {
            arrayList.add(new C3590(C2604.m7144(R.string.permission_not_found), false));
        }
        C3025<C3590> c3025 = f9250;
        if (c3025 != null) {
            c3025.notifyDataSetChanged();
        }
        C3118 c3118 = new C3118(mo1909(), R.layout.contextmenu, arrayList);
        f9250 = c3118;
        c3118.sort(new C3127());
    }

    /* JADX INFO: renamed from: ˈٴ, reason: contains not printable characters */
    List<String> m8181() {
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList();
        try {
            arrayList2.add("android.permission.WRITE_EXTERNAL_STORAGE");
            try {
                int i = 0;
                if (m8089().getPackageName().contains("installer")) {
                    for (String str : arrayList2) {
                        if (C4362.m9746(mo1909(), str) != 0) {
                            arrayList.add(str);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        m8102((String) it.next());
                    }
                    f9330.booleanValue();
                    if (arrayList.size() > 0) {
                        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                        m1867(strArr, 555);
                        int length = strArr.length;
                        while (i < length) {
                            m8102("ask:" + strArr[i]);
                            i++;
                        }
                    } else {
                        this.f9405.run();
                    }
                } else {
                    PackageInfo packageInfo = m8092().getPackageInfo(m8089().getPackageName(), 12288);
                    for (int i2 = 0; i2 < packageInfo.requestedPermissions.length; i2++) {
                        if (C4362.m9746(mo1909(), packageInfo.requestedPermissions[i2]) != 0) {
                            arrayList.add(packageInfo.requestedPermissions[i2]);
                        }
                    }
                    if (arrayList.size() > 0) {
                        String[] strArr2 = (String[]) arrayList.toArray(new String[arrayList.size()]);
                        if (arrayList.contains("android.permission.WRITE_EXTERNAL_STORAGE") || arrayList.contains("android.permission.READ_EXTERNAL_STORAGE") || ((!m8088().getBoolean("LOCATION_PERMISSION_BLOCK", false) && (arrayList.contains("android.permission.ACCESS_FINE_LOCATION") || arrayList.contains("android.permission.ACCESS_COARSE_LOCATION"))) || (!m8088().getBoolean("PHONE_PERMISSION_BLOCK", false) && arrayList.contains("android.permission.READ_PHONE_STATE")))) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.info_about_permissions_required), "#00FF00", "bold"));
                            spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.info_about_permissions_required_perms), "#FFFFFF", ""));
                            spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.info_about_permissions_required_describe) + "\n", "#AAAAAA", ""));
                            spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.info_about_permissions_optional), "#FFFF00", "bold"));
                            spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.info_about_permissions_optional_perms), "#FFFFFF", ""));
                            spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.info_about_permissions_optional_describe) + "\n", "#AAAAAA", ""));
                            C2604.m7274(C2604.m7144(R.string.information), spannableStringBuilder, C2604.m7144(R.string.provide), new DialogInterfaceOnClickListenerC3211(strArr2), null, null, new DialogInterfaceOnCancelListenerC3212(strArr2));
                        } else {
                            m8207(strArr2, 555);
                            int length2 = strArr2.length;
                            while (i < length2) {
                                m8102("ask:" + strArr2[i]);
                                i++;
                            }
                        }
                    } else {
                        this.f9405.run();
                    }
                }
            } catch (Exception unused) {
                this.f9405.run();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˈﹶ, reason: contains not printable characters */
    public void m8182() throws Throwable {
        File file = new File(mo1909().getDir("packages", 0) + "/packages1.xml");
        if (file.exists()) {
            file.delete();
        }
        File file2 = new File(mo1909().getDir("packages", 0) + "/packages.xml");
        if (file2.exists()) {
            file2.delete();
        }
        try {
            C2604.m7242("chmod 0777 /data/system/packages.xml");
            m8102(new C2604("").m7366(f9269 + C1686.class.getName() + " /data/system/packages.xml " + mo1909().getDir("packages", 0).getAbsolutePath() + "/packages1.xml"));
            m8102(new C2604("").m7366(f9269 + C1686.class.getName() + " /data/system/packages.xml " + mo1909().getDir("packages", 0).getAbsolutePath() + "/packages.xml"));
            StringBuilder sb = new StringBuilder();
            sb.append(mo1909().getDir("packages", 0).getAbsolutePath());
            sb.append("/packages1.xml");
            C2604.m7254(sb.toString());
            C2604.m7254(mo1909().getDir("packages", 0).getAbsolutePath() + "/packages.xml");
        } catch (Exception e) {
            e.printStackTrace();
        }
        String str = mo1909().getDir("packages", 0).getAbsolutePath() + "/packages.xml";
        if (new File(str).exists() || new File(str).length() != 0) {
            return;
        }
        try {
            C2604.m6988("/dbdata/system/packages.xml", mo1909().getDir("packages", 0).getAbsolutePath() + "/packages1.xml", false, true);
            C2604.m6988("/dbdata/system/packages.xml", mo1909().getDir("packages", 0).getAbsolutePath() + "/packages.xml", false, true);
            C2604.m7242("chmod 0777 " + mo1909().getDir("packages", 0).getAbsolutePath() + "/packages1.xml");
            C2604.m7242("chmod 0777 " + mo1909().getDir("packages", 0).getAbsolutePath() + "/packages.xml");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (new File(mo1909().getDir("packages", 0).getAbsolutePath() + "/packages.xml").exists()) {
            return;
        }
        Toast.makeText(mo1909(), "Error: packages.xml not found!", 1).show();
    }

    /* JADX INFO: renamed from: ˈﾞ, reason: contains not printable characters */
    public void m8183() {
        f9320 = false;
        f9321.m8061();
        f9319.setVisibility(8);
        ((LinearLayout) f9244.findViewById(R.id.listapps)).setVisibility(0);
        if (f9228) {
            mo1835();
            f9228 = false;
        }
    }

    /* JADX INFO: renamed from: ˉʼ, reason: contains not printable characters */
    public void m8184(File file, boolean z) {
        m8116(new RunnableC3192(file, z));
    }

    /* JADX INFO: renamed from: ˉʿ, reason: contains not printable characters */
    public void m8185(C3033 c3033, boolean z) {
        if (!m8126(true)) {
            C3854 c3854 = f9261;
            if (c3854 == null || !c3854.m8394()) {
                return;
            }
            f9261.m8393();
            return;
        }
        C3651.m8343();
        f9392 = z;
        this.f9420 = "empty";
        String str = c3033.f9136;
        if (str != null) {
            m8116(new RunnableC3091(str, c3033));
        }
    }

    /* JADX INFO: renamed from: ˉˊ, reason: contains not printable characters */
    public void m8187() {
        if (m8088().getBoolean("vibration", false)) {
            Vibrator vibrator = (Vibrator) mo1909().getSystemService("vibrator");
            f9332 = vibrator;
            vibrator.vibrate(50L);
        }
        new Thread(new RunnableC3403()).start();
    }

    /* JADX INFO: renamed from: ˉˎ, reason: contains not printable characters */
    public void m8188() {
        m8116(new RunnableC3411());
    }

    /* JADX INFO: renamed from: ˉˏ, reason: contains not printable characters */
    public void m8189() {
        new Thread(new RunnableC3575()).start();
    }

    /* JADX INFO: renamed from: ˉˑ, reason: contains not printable characters */
    public void m8190(String str, boolean z) {
        m8116(new RunnableC3359(str, z));
    }

    /* JADX INFO: renamed from: ˉי, reason: contains not printable characters */
    public void m8191() {
        if (m8088().getBoolean("vibration", false)) {
            Vibrator vibrator = (Vibrator) mo1909().getSystemService("vibrator");
            f9332 = vibrator;
            vibrator.vibrate(50L);
        }
        C3591 c3591 = f9238;
        DialogInterfaceOnClickListenerC3415 dialogInterfaceOnClickListenerC3415 = new DialogInterfaceOnClickListenerC3415(c3591);
        C2604.m7276(c3591.f10071, C2604.m7144(R.string.move_to_internal_message), dialogInterfaceOnClickListenerC3415, dialogInterfaceOnClickListenerC3415, null);
    }

    /* JADX INFO: renamed from: ˉـ, reason: contains not printable characters */
    public void m8192() {
        if (m8088().getBoolean("vibration", false)) {
            Vibrator vibrator = (Vibrator) mo1909().getSystemService("vibrator");
            f9332 = vibrator;
            vibrator.vibrate(50L);
        }
        C3591 c3591 = f9238;
        DialogInterfaceOnClickListenerC3422 dialogInterfaceOnClickListenerC3422 = new DialogInterfaceOnClickListenerC3422(c3591);
        C2604.m7276(c3591.f10071, C2604.m7144(R.string.move_to_sdcard_message), dialogInterfaceOnClickListenerC3422, dialogInterfaceOnClickListenerC3422, null);
    }

    /* JADX INFO: renamed from: ˉٴ, reason: contains not printable characters */
    public void m8193() {
        m8116(new RunnableC3407());
    }

    /* JADX INFO: renamed from: ˉᐧ, reason: contains not printable characters */
    public void m8194() {
        m8116(new RunnableC3140());
    }

    /* JADX INFO: renamed from: ˉᵎ, reason: contains not printable characters */
    public void m8195(C3591 c3591) {
        try {
            String str = c3591.f10085 ? "system" : "not_system";
            f9233 = "";
            String strM7366 = new C2604("").m7366(f9269 + C1633.class.getName() + " " + c3591.f10070 + " " + m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir + " " + str + " " + C2604.m7058(m8089()) + " " + m8092().getPackageInfo(c3591.f10070, 0).applicationInfo.uid);
            f9233 = strM7366;
            String[] strArr = new String[strM7366.split("\n").length];
            for (String str2 : f9233.split("\n")) {
                if (str2.contains("Changes Fix to: ")) {
                    str2.replace("Changes Fix to: ", "");
                    f9237.m8278(c3591.f10070).f10086 = true;
                    C3592 c3592 = f9237;
                    c3592.m8280(c3592.m8278(c3591.f10070));
                    Toast.makeText(mo1909(), "Dalvik-cache fixed!", 1).show();
                }
            }
            f9237.m8286(c3591.f10070);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˉᵔ, reason: contains not printable characters */
    public void m8196() {
        DialogInterfaceOnClickListenerC3244 dialogInterfaceOnClickListenerC3244 = new DialogInterfaceOnClickListenerC3244();
        C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.odex_all_system_app_message), dialogInterfaceOnClickListenerC3244, dialogInterfaceOnClickListenerC3244, null);
    }

    /* JADX INFO: renamed from: ˉⁱ, reason: contains not printable characters */
    public void m8197() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C3841(R.string.menu_download_custom_patches, 0, "#cccccc", R.drawable.update));
        arrayList.add(new C3841(R.string.context_menu_settings_show_last_added_custom_patches, 0, "#cccccc", R.drawable.update));
        arrayList.add(new C3841(R.string.toolbar_refresh_apps, 0, "#cccccc", R.drawable.update));
        arrayList.add(new C3841(R.string.settings, 0, "#cccccc", R.drawable.settings));
        if (XposedUtils.isXposedEnabled()) {
            arrayList.add(new C3841(R.string.xposed_settings, 0, "#cccccc", R.drawable.settings));
        }
        if (f9268) {
            arrayList.add(new C3841(R.string.truble, 0, "#cccccc", R.drawable.faq));
        }
        arrayList.add(new C3841(R.string.aboutmenu, 0, "#cccccc", R.drawable.faq));
        C3651.m8321(arrayList, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0189, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x018c, code lost:
    
        r17 = r8;
     */
    /* JADX INFO: renamed from: ˉﹳ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m8198() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 868
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p085.C3069.m8198():void");
    }

    /* JADX INFO: renamed from: ˉﹶ, reason: contains not printable characters */
    public void m8199() {
        new C2604("").m7366(f9269 + C1641.class.getName() + " 1");
    }

    /* JADX INFO: renamed from: ˊʾ, reason: contains not printable characters */
    public void m8200() {
        File file = new File(f9235 + "/reboot");
        String str = Build.CPU_ABI;
        int i = str.toLowerCase().trim().equals("x86") ? R.raw.rebootx86 : str.toUpperCase().trim().equals("MIPS") ? R.raw.rebootmips : R.raw.reboot;
        if (file.exists() && file.length() == C2604.m7118(i)) {
            return;
        }
        try {
            C2604.m7120(i, new File(f9235 + "/reboot"));
        } catch (Exception unused) {
        }
        try {
            C2604.m7153(new File(file.getAbsolutePath()), 511);
        } catch (Exception e) {
            m8102(e);
            e.printStackTrace();
        }
        C2604.m7242("chmod 777 " + file.getAbsolutePath());
        C2604.m7242("chown 0.0 " + file.getAbsolutePath());
        C2604.m7242("chown 0:0 " + file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: ˊʿ, reason: contains not printable characters */
    public void m8201() {
        m8116(new RunnableC3589());
    }

    /* JADX INFO: renamed from: ˊˈ, reason: contains not printable characters */
    public void m8202() {
        f9245 = new ArrayList<>();
        String string = m8088().getString("patch_dalvik_on_boot_patterns", "");
        if (!string.equals("") && (string.contains("patch1") || string.contains("patch1") || string.contains("patch1"))) {
            f9245.add(new C3591(mo1909(), C2604.m7144(R.string.android_patches_for_bootlist), C2604.m7144(R.string.android_patches_for_bootlist), false, 0, "", 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, null, 0, 0, "", false, false, false, 0, 0, false));
        }
        try {
            for (File file : mo1909().getDir("bootlist", 0).listFiles()) {
                if (!file.getName().endsWith("bootlist")) {
                    try {
                        m8092().getPackageInfo(file.getName(), ItemType.CLASS_DATA_ITEM);
                    } catch (PackageManager.NameNotFoundException unused) {
                        f9245.add(new C3591(mo1909(), file.getName(), file.getName(), false, 0, "���������� �������", 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, null, 0, 0, "", false, false, false, 0, 0, false));
                    }
                }
            }
            int i = 0;
            while (true) {
                C3591[] c3591Arr = f9237.f10103;
                if (i >= c3591Arr.length) {
                    return;
                }
                if (c3591Arr[i].f10078) {
                    if (new File(mo1909().getDir("bootlist", 0) + InternalZipConstants.ZIP_FILE_SEPARATOR + f9237.f10103[i].f10070).exists()) {
                        f9245.add(new C3591(mo1909(), f9237.f10103[i]));
                    }
                    i++;
                }
                C3591 c3591 = f9237.f10103[i];
                if (c3591.f10076 || c3591.f10077 || c3591.f10079) {
                    f9245.add(new C3591(mo1909(), f9237.f10103[i]));
                }
                i++;
            }
        } catch (Exception unused2) {
            m8102("LuckyPatcher Error: Refresh BootList");
        }
    }

    /* JADX INFO: renamed from: ˊˉ, reason: contains not printable characters */
    public void m8203(C3591 c3591) {
        if (C2604.m7189(c3591.f10070)) {
            m8116(new RunnableC3284(c3591));
        } else {
            m8116(new RunnableC3283(c3591));
        }
    }

    /* JADX INFO: renamed from: ˊˏ, reason: contains not printable characters */
    public void m8204() {
        DialogInterfaceOnClickListenerC3254 dialogInterfaceOnClickListenerC3254 = new DialogInterfaceOnClickListenerC3254();
        C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.remove_all_saved_purchases_message), dialogInterfaceOnClickListenerC3254, dialogInterfaceOnClickListenerC3254, null);
    }

    /* JADX INFO: renamed from: ˊˑ, reason: contains not printable characters */
    public void m8205() {
        DialogInterfaceOnClickListenerC3257 dialogInterfaceOnClickListenerC3257 = new DialogInterfaceOnClickListenerC3257();
        C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.message_remove_all_odex), dialogInterfaceOnClickListenerC3257, dialogInterfaceOnClickListenerC3257, null);
    }

    /* JADX INFO: renamed from: ˊי, reason: contains not printable characters */
    public void m8206(C3591 c3591) {
        DialogInterfaceOnClickListenerC3286 dialogInterfaceOnClickListenerC3286 = new DialogInterfaceOnClickListenerC3286(c3591);
        C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.message_delete_odex_file), dialogInterfaceOnClickListenerC3286, dialogInterfaceOnClickListenerC3286, null);
    }

    /* JADX INFO: renamed from: ˊـ, reason: contains not printable characters */
    public void m8207(String[] strArr, int i) {
        for (String str : strArr) {
            if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                if (f9284 >= 30) {
                    C2604.m7137();
                } else {
                    m1867(new String[]{str}, 555);
                }
            }
        }
        m1867(strArr, 555);
    }

    /* JADX INFO: renamed from: ˊᐧ, reason: contains not printable characters */
    public void m8208(C3591 c3591, File file) {
        if (m8126(true)) {
            this.f9418 = file;
            new File(f9236 + "/Backup/").mkdirs();
            m8116(new RunnableC3494(file));
        }
    }

    /* JADX INFO: renamed from: ˊᴵ, reason: contains not printable characters */
    public void m8209(C3033 c3033) {
        try {
            m8092().getPackageInfo(c3033.f9136, ItemType.CLASS_DATA_ITEM);
            if (m8126(true)) {
                m8114(new RunnableC3514(c3033, new DialogInterfaceOnClickListenerC3502(c3033)));
            }
        } catch (PackageManager.NameNotFoundException unused) {
            m8114(new RunnableC3555());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:333:0x0acd A[Catch: Exception -> 0x0a4b, TRY_LEAVE, TryCatch #3 {Exception -> 0x0a4b, blocks: (B:314:0x0a44, B:322:0x0a55, B:324:0x0a6b, B:325:0x0a84, B:327:0x0a90, B:329:0x0a9c, B:331:0x0ab2, B:333:0x0acd), top: B:457:0x0a44 }] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0ebd  */
    /* JADX INFO: renamed from: ˊᵎ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m8210(int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 4296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p085.C3069.m8210(int):void");
    }

    /* JADX INFO: renamed from: ˊᵔ, reason: contains not printable characters */
    public void m8211() {
        PackageInfo packageInfo;
        f9315 = true;
        try {
            packageInfo = m8092().getPackageInfo(m8089().getPackageName(), ItemType.CLASS_DATA_ITEM);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        PackageInfo packageInfo2 = packageInfo;
        if (packageInfo2 != null) {
            m8114(new RunnableC3215(packageInfo2, new boolean[]{false}, new String[]{""}, new Boolean[]{Boolean.FALSE}));
        } else {
            f9244.finish();
        }
    }

    /* JADX INFO: renamed from: ˊﹶ, reason: contains not printable characters */
    public void m8212() {
        new AsyncTaskC3479().execute("novajaversia");
    }

    /* JADX INFO: renamed from: ˊﾞ, reason: contains not printable characters */
    public void m8213() {
        Thread thread = new Thread(new RunnableC3448(false));
        thread.setPriority(1);
        thread.start();
        Thread thread2 = new Thread(new RunnableC3452());
        thread2.setPriority(1);
        thread2.start();
    }

    /* JADX INFO: renamed from: ˋʽ, reason: contains not printable characters */
    public void m8214() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("en_CA");
        arrayList.add("en_GB");
        arrayList.add("en_US");
        arrayList.add("af_ZA");
        arrayList.add("ar");
        arrayList.add("ar_EG");
        arrayList.add("ar_IQ");
        arrayList.add("ar_SA");
        arrayList.add("ar_SY");
        arrayList.add("az");
        arrayList.add("be");
        arrayList.add("bg");
        arrayList.add("bn_BD");
        arrayList.add("ca_ES");
        arrayList.add("cs");
        arrayList.add("da_DK");
        arrayList.add("de");
        arrayList.add("el");
        arrayList.add("es");
        arrayList.add("es_CA");
        arrayList.add("es_ES");
        arrayList.add("es_MX");
        arrayList.add("et");
        arrayList.add("fa");
        arrayList.add("fi");
        arrayList.add("fr");
        arrayList.add("gl_ES");
        arrayList.add("gu");
        arrayList.add("he");
        arrayList.add("hi");
        arrayList.add("hy_AM");
        arrayList.add("hr");
        arrayList.add("hu");
        arrayList.add("in");
        arrayList.add("it");
        arrayList.add("iw");
        arrayList.add("ja");
        arrayList.add("km");
        arrayList.add("km_KH");
        arrayList.add("ko");
        arrayList.add("ku");
        arrayList.add("lt");
        arrayList.add("lrc");
        arrayList.add("lv");
        arrayList.add("ml");
        arrayList.add("mr");
        arrayList.add("ms_MY");
        arrayList.add("my_MM");
        arrayList.add("nl");
        arrayList.add("no");
        arrayList.add("pl");
        arrayList.add("pt");
        arrayList.add("pt_rBR");
        arrayList.add("ro");
        arrayList.add("ru");
        arrayList.add("si");
        arrayList.add("sk");
        arrayList.add("sl");
        arrayList.add("sr");
        arrayList.add("sv");
        arrayList.add("ta");
        arrayList.add("th");
        arrayList.add("tl");
        arrayList.add("tl_PH");
        arrayList.add("tr");
        arrayList.add("ug");
        arrayList.add("uk_UA");
        arrayList.add("ur");
        arrayList.add("uz");
        arrayList.add("vi");
        arrayList.add("zh_CN");
        arrayList.add("zh_HK");
        arrayList.add("zh_TW");
        C3006 c3006 = new C3006(f9244);
        c3006.m8023(new C3401(f9244, R.layout.contextmenu, arrayList), new C3402());
        c3006.m8006().show();
    }

    /* JADX INFO: renamed from: ˋʾ, reason: contains not printable characters */
    public void m8215() {
        f9312 = true;
        f9311.clear();
        TextView textView = (TextView) f9244.findViewById(R.id.line_hide_horisontal);
        TextView textView2 = (TextView) f9244.findViewById(R.id.line_hide_vertical);
        textView.setVisibility(0);
        textView2.setVisibility(0);
        TextView textView3 = (TextView) f9244.findViewById(R.id.title_list);
        textView3.setVisibility(0);
        Button button = (Button) f9244.findViewById(R.id.title_button);
        button.setText(C2604.m7144(R.string.button_all));
        m8102(Integer.valueOf(f9313));
        int i = f9313;
        switch (i) {
            case R.string.button_backup_apk_apps /* 2131820661 */:
                textView3.setText(C2604.m7144(R.string.title_for_select_backup_apk_package));
                f9302 = 0;
                button.setOnClickListener(new ViewOnClickListenerC3182());
                break;
            case R.string.button_backup_settings_apps /* 2131820662 */:
                textView3.setText(C2604.m7144(R.string.title_for_select_backup_settings_package));
                f9302 = 0;
                button.setOnClickListener(new ViewOnClickListenerC3179());
                break;
            case R.string.button_block_internet /* 2131820663 */:
                textView3.setText(C2604.m7144(R.string.title_for_block_internet));
                f9302 = 1931;
                button.setOnClickListener(new ViewOnClickListenerC3170());
                break;
            case R.string.button_disable_package /* 2131820664 */:
                m8102("found" + f9313);
                textView3.setText(C2604.m7144(R.string.title_for_select_disable_package));
                f9302 = 333;
                button.setOnClickListener(new ViewOnClickListenerC3161());
                break;
            case R.string.button_enable_package /* 2131820665 */:
                m8102("found" + f9313);
                textView3.setText(C2604.m7144(R.string.title_for_select_enable_package));
                f9302 = R.id.filter10;
                button.setOnClickListener(new ViewOnClickListenerC3164());
                break;
            default:
                switch (i) {
                    case R.string.button_integrate_update_apps /* 2131820668 */:
                        textView3.setText(C2604.m7144(R.string.title_for_select_integrate_update_apps));
                        f9302 = R.id.filter8;
                        button.setOnClickListener(new ViewOnClickListenerC3176());
                        break;
                    case R.string.button_move_to_internal /* 2131820669 */:
                        m8102("found" + f9313);
                        textView3.setText(C2604.m7144(R.string.title_for_select_move_to_internal));
                        f9302 = R.id.filter6;
                        button.setOnClickListener(new ViewOnClickListenerC3157());
                        break;
                    case R.string.button_move_to_sdcard /* 2131820670 */:
                        m8102("found" + f9313);
                        textView3.setText(C2604.m7144(R.string.title_for_select_move_to_sdcard));
                        f9302 = 1929;
                        button.setOnClickListener(new ViewOnClickListenerC3153());
                        break;
                    default:
                        switch (i) {
                            case R.string.button_unblock_internet /* 2131820678 */:
                                textView3.setText(C2604.m7144(R.string.title_for_unblock_internet));
                                f9302 = 1932;
                                button.setOnClickListener(new ViewOnClickListenerC3173());
                                break;
                            case R.string.button_uninstall_apps /* 2131820679 */:
                                textView3.setText(C2604.m7144(R.string.title_for_select_uninstall));
                                f9302 = 1930;
                                button.setOnClickListener(new ViewOnClickListenerC3167());
                                break;
                        }
                        break;
                }
                break;
        }
        button.setVisibility(0);
        if (f9237 != null) {
            m8117(true);
        }
    }

    /* JADX INFO: renamed from: ˋʿ, reason: contains not printable characters */
    public void m8216() {
        new AsyncTaskC3384().execute(new Void[0]);
    }

    /* JADX INFO: renamed from: ˋˆ, reason: contains not printable characters */
    void m8217() {
        if (C2604.m7057().equals("")) {
            File file = new File(C2604.m7058(m8089()) + "/dalvikvm");
            if (file.exists()) {
                file.getAbsolutePath();
            } else if (C2604.m7120(R.raw.dalvikvm_armv7a, file)) {
                C2604.m7242("chmod 777 " + file.getAbsolutePath());
                C2604.m7242("chown 0.0 " + file.getAbsolutePath());
                C2604.m7242("chown 0:0 " + file.getAbsolutePath());
                file.getAbsolutePath();
            }
        }
        if (f9284 >= 29 && !m8088().getBoolean("set_for_android_10_first_run", false)) {
            m8088().edit().putBoolean("set_for_android_10_first_run", true).commit();
            m8088().edit().putBoolean("use_app_process", true).commit();
            m8088().edit().putBoolean("force_use_app_process", true).commit();
        }
        f9269 = C2604.m7125();
        f9270 = C2604.m7127();
    }

    /* JADX INFO: renamed from: ˋˈ, reason: contains not printable characters */
    public void m8218() {
        m8088().edit().putInt("Install_location", 0).commit();
        if (f9268) {
            new C2604("").m7366("pm setInstallLocation 0", "skipOut");
            new C2604("").m7366("pm set-install-location 0", "skipOut");
        } else {
            C2604.m7258("pm setInstallLocation 0", "skipOut");
            C2604.m7258("pm set-install-location 0", "skipOut");
        }
    }

    /* JADX INFO: renamed from: ˋˉ, reason: contains not printable characters */
    public void m8219() {
        m8088().edit().putInt("Install_location", 1).commit();
        if (f9268) {
            new C2604("").m7366("pm setInstallLocation 1", "skipOut");
            new C2604("").m7366("pm set-install-location 1", "skipOut");
        } else {
            C2604.m7258("pm setInstallLocation 1", "skipOut");
            C2604.m7258("pm set-install-location 1", "skipOut");
        }
    }

    /* JADX INFO: renamed from: ˋˊ, reason: contains not printable characters */
    public void m8220() {
        m8088().edit().putInt("Install_location", 2).commit();
        if (f9268) {
            new C2604("").m7366("pm setInstallLocation 2", "skipOut");
            new C2604("").m7366("pm set-install-location 2", "skipOut");
        } else {
            C2604.m7258("pm setInstallLocation 2", "skipOut");
            C2604.m7258("pm set-install-location 2", "skipOut");
        }
    }

    /* JADX INFO: renamed from: ˋˎ, reason: contains not printable characters */
    public void m8221() {
        try {
            if (!f9268 && !f9334.booleanValue()) {
                return;
            }
            for (String str : C2604.m7131()) {
                if (!new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + f9343).exists()) {
                    m8102("Tools not found in /data. Try create.");
                    File file = new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + f9343);
                    if (!file.exists()) {
                        C2604.m7162();
                        if (f9268) {
                            new Thread(new RunnableC3214(str, file)).start();
                        } else {
                            C2604.m7250(file, f9235 + "%chelpus%" + f9284 + "%chelpus%" + f9231 + "%chelpus%" + f9232 + "%chelpus%" + C2604.m7338(f9280));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˋˑ, reason: contains not printable characters */
    public void m8222(boolean z) {
        PackageManager packageManager = m8089().getPackageManager();
        if (packageManager != null) {
            ComponentName componentName = new ComponentName(m8089(), (Class<?>) Widget2.class);
            int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
            ComponentName componentName2 = new ComponentName(m8089(), (Class<?>) Widget3.class);
            int componentEnabledSetting2 = packageManager.getComponentEnabledSetting(componentName2);
            ComponentName componentName3 = new ComponentName(m8089(), (Class<?>) Widget1.class);
            packageManager.getComponentEnabledSetting(componentName3);
            if (z) {
                if (componentEnabledSetting == 2 || componentEnabledSetting2 == 2) {
                    packageManager.setComponentEnabledSetting(componentName, 1, 1);
                    packageManager.setComponentEnabledSetting(componentName2, 1, 1);
                    packageManager.setComponentEnabledSetting(componentName3, 1, 1);
                    return;
                }
                return;
            }
            if (componentEnabledSetting == 1 || componentEnabledSetting2 == 1) {
                packageManager.setComponentEnabledSetting(componentName, 2, 1);
                packageManager.setComponentEnabledSetting(componentName2, 2, 1);
                packageManager.setComponentEnabledSetting(componentName3, 2, 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x027f A[Catch: Exception -> 0x027d, TRY_LEAVE, TryCatch #3 {Exception -> 0x027d, blocks: (B:34:0x019f, B:36:0x01b9, B:38:0x01d5, B:40:0x0219, B:42:0x0235, B:45:0x027f), top: B:149:0x019f }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02c2  */
    /* JADX INFO: renamed from: ˋי, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m8223() {
        /*
            Method dump skipped, instruction units count: 1725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p085.C3069.m8223():void");
    }

    /* JADX INFO: renamed from: ˋـ, reason: contains not printable characters */
    public void m8224(boolean z) {
        new Thread(new RunnableC3315(z)).start();
    }

    /* JADX INFO: renamed from: ˋٴ, reason: contains not printable characters */
    public void m8225() {
        if (m8126(true)) {
            DialogInterfaceOnClickListenerC3079 dialogInterfaceOnClickListenerC3079 = new DialogInterfaceOnClickListenerC3079();
            String strM7144 = C2604.m7144(R.string.share_message);
            C3591 c3591 = f9238;
            if ((c3591 != null && C2604.m7189(c3591.f10070)) || (!f9267.equals("") && C2604.m7168(f9267))) {
                strM7144 = strM7144 + "\n\n" + C2604.m7144(R.string.warning) + ":\n" + C2604.m7147(R.string.warning_shared_apks, C2604.m7144(R.string.share_lucky_patcher));
            }
            C2604.m7276(C2604.m7144(R.string.warning), strM7144, dialogInterfaceOnClickListenerC3079, dialogInterfaceOnClickListenerC3079, null);
        }
    }

    /* JADX INFO: renamed from: ˋᐧ, reason: contains not printable characters */
    public void m8226() {
        LinearLayout linearLayout = (LinearLayout) View.inflate(f9244, R.layout.aboutdialog, null);
        LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(R.id.dialogbodyscroll).findViewById(R.id.dialogbody);
        String str = C2604.m7144(R.string.vers) + " " + f9258 + "\n";
        TextView textView = (TextView) linearLayout2.findViewById(R.id.intonlydesc);
        TextView textView2 = (TextView) linearLayout.findViewById(R.id.copyright);
        textView.setTextAppearance(m8089(), m8094());
        textView2.setTextAppearance(m8089(), m8094());
        textView.append(C2604.m7054(str, "#ffffffff", "bold"));
        textView.append(C2604.m7054("----------------------------------\n\n", "#ffffffff", "bold"));
        textView.append(C2604.m7054(C2604.m7144(R.string.package_name) + ": " + m8089().getPackageName() + "\n\n", "#ffffffff", "bold"));
        textView.append(C2604.m7054(C2604.m7144(R.string.about_working_dir) + " " + f9236 + "\n\n", "#ffffffff", "bold"));
        StringBuilder sb = new StringBuilder();
        sb.append(C2604.m7144(R.string.punkt1));
        sb.append("\n\n");
        textView.append(C2604.m7054(sb.toString(), "#ffff0000", "bold"));
        textView.append(C2604.m7054(C2604.m7144(R.string.aboutlp) + "\n", "#ffffff00", "bold"));
        textView.append(C2604.m7054("\n" + C2604.m7144(R.string.about_thanks_for_this_translation) + "\n\n", "#ffffffff", "bold"));
        textView.append(C2604.m7054("\nThanks to:\nais77@4pda - created and provided an update host for Russia\nvova7878@4pda - provided source code for magisk (Zygisk) module and other utilities\nBin@binmt.cc - provided source code for zipalign on java\nEnyby@4pda - help for get android_id on Android 8\nUsed source code: pyler, Mikanoshi@4pda.ru\nm0rpheus@TeamURET, Site WebIconSet.com - Smile icons\nslycog@XDA - Custom Patch Help translate\nIcons to menu - Sergey Kamashki\nTemplate for ADS - And123\n", "#ffffffff", "bold"));
        textView2.setText(C2604.m7054("Translation project:\nhttps://app.transifex.com/chelpus/lucky-patcher-1 \n\nYoutube:\nhttps://www.youtube.com/c/LuckyPatcherVideo/playlists \n\nTelegram channel: https://t.me/lucky_patcher_chelpus \n\nSupport by email: lp.chelpus@gmail.com \n\nHome site: www.luckypatchers.com \n\nwww.luckypatchers.com/download \n\nSubmit custom patch to LP: https://patch.chelpus.com/submit \n\nLatest added custom patches to LP: https://patch.chelpus.com \n\nGood Luck!\nChelpuS\n\nCopyright ©2011-" + Calendar.getInstance().get(1) + ", ChelpuS", "#ffffffff", "bold"));
        try {
            Linkify.addLinks(textView2, 3);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        Dialog dialogM8006 = new C3006(f9244, true).m8007().m8017(R.string.abouttitle).m8026(true).m8036(android.R.drawable.ic_dialog_info).m8009(C2604.m7144(R.string.ok), null).m8042("Changelog", new DialogInterfaceOnClickListenerC3383()).m8019(linearLayout).m8032(new DialogInterfaceOnCancelListenerC3382()).m8006();
        if (m8088().getBoolean("remove_ads", false)) {
            dialogM8006.show();
            return;
        }
        try {
            C2604.m7021(linearLayout, null, null, null);
            dialogM8006.show();
        } catch (Throwable th2) {
            th2.printStackTrace();
            dialogM8006.show();
        }
    }

    /* JADX INFO: renamed from: ˋᵔ, reason: contains not printable characters */
    public void m8227() {
        f9320 = true;
        f9321.notifyDataSetChanged();
        f9319.setVisibility(0);
        ((LinearLayout) f9244.findViewById(R.id.listapps)).setVisibility(8);
    }

    /* JADX INFO: renamed from: ˎʻ, reason: contains not printable characters */
    public void m8228(C2692 c2692, boolean z) {
        if (!c2692.f7317) {
            m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_multipatch_not_select));
            return;
        }
        if (c2692.f7305 && c2692.f7278 == null) {
            f9230.m8164(z, c2692);
            return;
        }
        if (c2692.f7301 && c2692.f7316.equals("")) {
            C3651.m8335(z, c2692.f7323, c2692);
            return;
        }
        if (c2692.f7295 && c2692.f7310.equals("")) {
            C3651.m8333(z, c2692.f7323, c2692);
            return;
        }
        if (c2692.f7303 && c2692.f7314.equals("")) {
            C3651.m8355(z, c2692.f7323, c2692);
            return;
        }
        if (c2692.f7309 && c2692.f7275.size() == 0 && c2692.f7276.size() == 0) {
            C3651.m8329(R.string.context_crt_apk_permission, z, c2692.f7323, c2692);
        } else {
            c2692.f7338 = z;
            m8113(f9238, c2692);
        }
    }

    /* JADX INFO: renamed from: ˎʼ, reason: contains not printable characters */
    public void m8229() throws Throwable {
        if (m8088().getBoolean("vibration", false)) {
            Vibrator vibrator = (Vibrator) mo1909().getSystemService("vibrator");
            f9332 = vibrator;
            vibrator.vibrate(50L);
        }
        ArrayList arrayList = new ArrayList();
        C3591 c3591 = f9238;
        if (c3591.f10085 && c3591.f10091.startsWith("/data/app")) {
            arrayList.add(new C3841(R.string.uninstall_updates, 0, "", R.drawable.remove));
        }
        if (f9268 && f9284 >= 21) {
            C3591 c35912 = f9238;
            if (c35912.f10085 && !c35912.f10093) {
                arrayList.add(new C3841(R.string.delete_system_app_for_user, 0, "", R.drawable.remove));
            }
        }
        if (f9268 && f9238.f10085) {
            arrayList.add(new C3841(R.string.delete_system_app, 0, "", R.drawable.remove));
        }
        if (arrayList.size() > 1) {
            C3651.m8321(arrayList, false);
            return;
        }
        if (arrayList.size() == 1) {
            m8210(((C3841) arrayList.get(0)).f10523);
        }
        if (arrayList.size() == 0) {
            m8242(false);
        }
    }

    /* JADX INFO: renamed from: ˎʽ, reason: contains not printable characters */
    void m8230() {
        MainActivity mainActivity;
        if (m8088().getBoolean("firmware_changed_magisk_module_deleted", false) && (mainActivity = f9244) != null) {
            C2604.m7283(mainActivity, C2604.m7144(R.string.warning), C2604.m7144(R.string.info_about_deleted_magisk_module_after_change_firmware));
            m8088().edit().putBoolean("firmware_changed_magisk_module_deleted", false).commit();
        }
        if (m8088().getBoolean("warning_play_protect", true)) {
            try {
                Intent intent = new Intent("com.google.android.gms.settings.VERIFY_APPS_SETTINGS");
                List<ResolveInfo> listQueryIntentActivities = m8089().getPackageManager().queryIntentActivities(intent, 66048);
                if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
                    int componentEnabledSetting = m8089().getPackageManager().getComponentEnabledSetting(new ComponentName(listQueryIntentActivities.get(0).activityInfo.packageName, listQueryIntentActivities.get(0).activityInfo.name));
                    if (componentEnabledSetting == 1 || componentEnabledSetting == 0) {
                        m8114(new RunnableC3269(intent));
                    } else if (f9268) {
                        new Thread(new RunnableC3328(listQueryIntentActivities, intent)).start();
                    }
                }
            } catch (Throwable unused) {
                m8102("Security exception occurred");
            }
        }
        if (!m8088().getBoolean("dont_show_old_package_warning", false)) {
            try {
                m8092().getPackageInfo("com.android.vending.billing.InAppBillingService.COIN", 0);
                C2604.m7279(C2604.m7144(R.string.information), C2604.m7144(R.string.message_old_app_version), new DialogInterfaceOnClickListenerC3357(), new DialogInterfaceOnClickListenerC3391(), null);
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        if (m8088().getBoolean("warning_china_muiu_phone", true)) {
            try {
                m8102(Build.MANUFACTURER.toLowerCase());
                Intent intentM7019 = C2604.m7019();
                if (intentM7019 != null) {
                    m8114(new RunnableC3392(intentM7019));
                }
            } catch (Throwable unused3) {
                m8102("Security exception occurred");
            }
        }
    }

    /* JADX INFO: renamed from: ˎʾ, reason: contains not printable characters */
    public void m8231() {
        if (m8088().getBoolean("vibration", false)) {
            Vibrator vibrator = (Vibrator) mo1909().getSystemService("vibrator");
            f9332 = vibrator;
            vibrator.vibrate(50L);
        }
        C2604.m7267(f9238.f10070);
        f9274 = true;
    }

    /* JADX INFO: renamed from: ˎʿ, reason: contains not printable characters */
    public boolean m8232(boolean z, String str) {
        m8102("test path.");
        try {
            if (!new File(str).exists()) {
                new File(str).mkdirs();
            }
            if (!new File(str).exists()) {
                m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.messagePath));
                return false;
            }
            if (!new File(str + "/tmp.txt").createNewFile()) {
                if (z) {
                    m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.messagePath));
                }
                return false;
            }
            new File(str + "/tmp.txt").delete();
            return true;
        } catch (IOException unused) {
            if (z) {
                m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.messagePath));
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ˎˉ, reason: contains not printable characters */
    public void m8233() {
        C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
        C2604.m7242("chattr -ai /system/etc/hosts");
        new C2604("").m7366(f9269 + C1660.class.getName());
        C2604.m7226("/system", "ro");
        Toast.makeText(m8089(), C2604.m7144(R.string.hosts_default), 1).show();
    }

    /* JADX INFO: renamed from: ˎˊ, reason: contains not printable characters */
    public void m8234() {
        m8116(new RunnableC3196());
    }

    /* JADX INFO: renamed from: ˎˋ, reason: contains not printable characters */
    public void m8235() {
        m8116(new RunnableC3120());
    }

    /* JADX INFO: renamed from: ˎˏ, reason: contains not printable characters */
    public void m8236(C3033 c3033) {
        if (m8126(true)) {
            f9392 = C2604.m7187();
            DialogInterfaceOnClickListenerC3086 dialogInterfaceOnClickListenerC3086 = new DialogInterfaceOnClickListenerC3086(c3033);
            if (C2604.m7205()) {
                C2604.m7277(C2604.m7144(R.string.warning), C2604.m7144(R.string.move_to_system), C2604.m7144(R.string.option_magisk_module), new C3090(), f9392, dialogInterfaceOnClickListenerC3086, dialogInterfaceOnClickListenerC3086, null, false);
            } else {
                C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.move_to_system), dialogInterfaceOnClickListenerC3086, dialogInterfaceOnClickListenerC3086, null);
            }
            C2604.m7003();
        }
    }

    /* JADX INFO: renamed from: ˎˑ, reason: contains not printable characters */
    public void m8237(C3033 c3033, boolean z) {
        if (m8126(true)) {
            f9380 = c3033;
            C2604.m7276(c3033.f9137, C2604.m7144(R.string.integrate_dalvik_code_message) + " " + f9380.f9137 + "?", new DialogInterfaceOnClickListenerC3540(c3033), null, null);
        }
    }

    /* JADX INFO: renamed from: ˎـ, reason: contains not printable characters */
    public void m8238(C3033 c3033) {
        if (m8126(true)) {
            if (c3033.f9137.equals("Bad file") || c3033.f9137.equals("")) {
                m8122(C2604.m7144(R.string.error), C2604.m7144(R.string.message_error_file_apk_for_install_corrupt));
            } else {
                this.f9419 = true;
                C2604.m7277(C2604.m7144(R.string.context_uninstall_if_installed), C2604.m7147(R.string.message_for_uninstall_and_install, c3033.f9137), C2604.m7144(R.string.checkbox_uninstall_and_instal_backup_cache), new C3077(), true, new DialogInterfaceOnClickListenerC3078(c3033), null, null, false);
            }
        }
        f9267 = "";
    }

    /* JADX INFO: renamed from: ˎٴ, reason: contains not printable characters */
    void m8239(String str) {
        f9350.add(str);
        if (f9268) {
            m8116(new RunnableC3501(str));
        } else {
            C2604.m7304(App.MainActivity, str, Integer.valueOf(f9390));
        }
    }

    /* JADX INFO: renamed from: ˎᐧ, reason: contains not printable characters */
    void m8240() {
        List<ResolveInfo> listQueryIntentServices = m8092().queryIntentServices(new Intent("com.android.vending.billing.InAppBillingService.INST"), 131584);
        if (listQueryIntentServices == null || listQueryIntentServices.size() <= 1) {
            return;
        }
        m8116(new RunnableC3418(listQueryIntentServices));
    }

    /* JADX INFO: renamed from: ˎᴵ, reason: contains not printable characters */
    public void m8241(boolean z) {
        try {
            m8102("Start uninstall to " + f9265.f9210);
        } catch (Exception unused) {
        }
        try {
            C3591 c3591 = f9238;
            if (c3591.f10085) {
                if (f9268) {
                    m8116(new RunnableC3431(z));
                } else {
                    m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.root_needed));
                }
            } else if (f9268) {
                m8116(new RunnableC3428());
            } else {
                C2604.m7304(f9244, c3591.f10070, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            m8088().edit().remove(f9238.f10070).commit();
            f9237.m8282(f9238.f10070);
            f9237.notifyDataSetChanged();
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: ˎᵎ, reason: contains not printable characters */
    public void m8242(boolean z) {
        if (m8088().getBoolean("vibration", false)) {
            Vibrator vibrator = (Vibrator) mo1909().getSystemService("vibrator");
            f9332 = vibrator;
            vibrator.vibrate(50L);
        }
        boolean z2 = f9238.f10085;
        if (z2 && !f9268) {
            m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.root_needed));
            return;
        }
        boolean[] zArr = {false};
        if (z2 && C2604.m7205() && f9284 >= 23) {
            String str = f9238.f10071;
            C2604.m7277(str, C2604.m7147(R.string.uninstall, str), C2604.m7144(R.string.option_magisk_module), new C3425(zArr), false, new DialogInterfaceOnClickListenerC3426(zArr), null, null, false);
        } else {
            String str2 = f9238.f10071;
            C2604.m7276(str2, C2604.m7147(R.string.uninstall, str2), new DialogInterfaceOnClickListenerC3427(zArr), null, null);
        }
    }

    /* JADX INFO: renamed from: ˎᵔ, reason: contains not printable characters */
    public void m8243() {
        C3591 c3591 = f9238;
        if (c3591.f10085) {
            if (!f9268) {
                m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.root_needed));
            } else {
                String str = c3591.f10071;
                C2604.m7276(str, C2604.m7147(R.string.delete_system_app_for_user_message, str), new DialogInterfaceOnClickListenerC3441(), null, null);
            }
        }
    }

    /* JADX INFO: renamed from: ˎᵢ, reason: contains not printable characters */
    public void m8244() {
        C3591 c3591 = f9238;
        if (c3591.f10085) {
            String str = c3591.f10071;
            C2604.m7276(str, C2604.m7147(R.string.uninstall_updates_message, str), new DialogInterfaceOnClickListenerC3435(), null, null);
        }
    }

    /* JADX INFO: renamed from: ˎﹳ, reason: contains not printable characters */
    void m8245() {
        Handler handler;
        String[] strArrSplit;
        C3069 c3069;
        String strM7059 = "none";
        try {
            try {
                strM7059 = C2604.m7059("eu.chainfire.supersu");
            } catch (PackageManager.NameNotFoundException unused) {
            } catch (Exception e) {
                e.printStackTrace();
            }
            String strM7241 = C2604.m7241(C1775.class, C2604.m7058(m8089()), "" + f9284, f9231, strM7059, m8088().getBoolean("selinux_set_to_permissive", false) ? "set_permissive" : "skip_permissive", "" + C2604.m7023());
            f9309 = Boolean.FALSE;
            m8102(strM7241);
            f9280 = C2604.m7051();
            f9282 = true;
            try {
                if (strM7241.contains("selinux is enforcing!")) {
                    f9232 = "enforce";
                }
                if (strM7241.contains("util not work correct")) {
                    m8088().edit().putBoolean("use_app_process", true).commit();
                    f9269 = C2604.m7125();
                    f9270 = C2604.m7127();
                } else if (m8088().getBoolean("use_app_process", false) && !m8088().getBoolean("force_use_app_process", false)) {
                    m8088().edit().putBoolean("use_app_process", false).commit();
                    f9269 = C2604.m7125();
                    f9270 = C2604.m7127();
                }
                if (!m8088().getBoolean("disable_removing_magisk_module_after_change_firmware", false) && strM7241.contains("firmware updated: need clear magisk module android patches") && (c3069 = f9230) != null) {
                    C2604.m7284(c3069.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.info_about_deleted_magisk_module_after_change_firmware_2), C2604.m7144(R.string.reboot), new DialogInterfaceOnClickListenerC3116());
                }
                if (strM7241.contains("Unused ODEX in /data/app/ removed!") && (strArrSplit = strM7241.split("\n")) != null && strArrSplit.length > 0) {
                    for (String str : strArrSplit) {
                        if (str.startsWith("UnusedOdexList:")) {
                            String strReplaceAll = str.replaceAll("UnusedOdexList:", "").replaceAll("/data/app/", "");
                            m8102(strReplaceAll);
                            String[] strArrSplit2 = strReplaceAll.split("\\|");
                            if (strArrSplit2 != null && strArrSplit2.length > 0) {
                                m8102("files:" + strArrSplit2.length);
                                for (int i = 0; i < strArrSplit2.length; i++) {
                                    m8102("show notify:" + strArrSplit2[i]);
                                    C2604.m7286(i, "Lucky Patcher - " + C2604.m7144(R.string.unused_odex_delete), C2604.m7144(R.string.unused_odex_delete), strArrSplit2[i]);
                                }
                            }
                        }
                    }
                }
                if (strM7241.contains("Mount name space separation in SuperSu detected.")) {
                    m8088().edit().putBoolean("supersu_mount_namespace_separation", true).commit();
                    m8114(new RunnableC3149());
                } else {
                    m8088().edit().putBoolean("supersu_mount_namespace_separation", false).commit();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (m8088().getInt("root_force", 0) == 0) {
                if (strM7241.contains("root found!")) {
                    if (!strM7241.contains("busybox not found!") || (handler = f9297) == null) {
                        return;
                    }
                    handler.post(new RunnableC3213());
                    return;
                }
                f9268 = false;
                Handler handler2 = f9297;
                if (handler2 != null) {
                    handler2.post(new RunnableC3208());
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˎﾞ, reason: contains not printable characters */
    public void m8246(Uri uri, String str) {
        if (uri != null) {
            try {
                m8102("uri:" + uri.toString());
                m8116(new RunnableC3186(uri, str));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽʾ, reason: contains not printable characters */
    class RunnableC3206 implements Runnable {
        RunnableC3206() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: ˉˈ, reason: contains not printable characters */
    public void m8186() {
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʿٴ, reason: contains not printable characters */
    class C3376 implements ExpandableListView.OnGroupExpandListener {
        C3376() {
        }

        @Override // android.widget.ExpandableListView.OnGroupExpandListener
        public void onGroupExpand(int i) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼˆ */
    public void mo1832(Menu menu) {
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʽ, reason: contains not printable characters */
    class AsyncTaskC3464 extends AsyncTask<String, Integer, Boolean> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f9906 = 0;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean f9907 = false;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f9908 = false;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean f9909 = false;

        AsyncTaskC3464() {
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            C3069.m8120(23);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Boolean doInBackground(String... strArr) {
            boolean zEquals;
            String string;
            C2574 c2574M7121 = null;
            try {
                c2574M7121 = C2604.m7121(false, "LuckyPatcherInstaller.apk");
                if (c2574M7121 != null) {
                    this.f9909 = false;
                    int iM6932 = c2574M7121.m6932();
                    this.f9906 = iM6932;
                    C3069.m8102(String.format("%s bytes found, %s Mb", Integer.valueOf(iM6932), Float.valueOf(this.f9906 / 1048576.0f)));
                } else {
                    this.f9906 = 0;
                    this.f9909 = true;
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
            if (this.f9906 != 0) {
                C3857 c3857 = C3069.f9262;
                if (c3857 != null && c3857.m8401()) {
                    C3069.f9262.m8405(this.f9906 / 1024);
                }
                try {
                    new C2586("LuckyPatcherInstaller.apk").m6954();
                } catch (Throwable th) {
                    th.printStackTrace();
                    if (c2574M7121 != null) {
                        c2574M7121.m6935();
                    }
                }
                new Intent("android.intent.action.VIEW", Uri.parse(C3069.this.f9410));
                if (new File(C3069.f9236 + "/Download/LuckyPatcherInstaller.apk").exists()) {
                    if (new File(C3069.f9236 + "/Download/LuckyPatcherInstaller.apk").length() == this.f9906) {
                        String strM7152 = "";
                        if (C3069.m8088().getBoolean("first_show_option_install_apk", false) && C3069.m8088().getBoolean("first_show_option_use_random_name", false)) {
                            try {
                                string = C3069.m8092().getPackageInfo(PkgName.getPkgName(), 8320).applicationInfo.metaData.getString("android.support");
                                zEquals = string.equals("apk");
                            } catch (PackageManager.NameNotFoundException e2) {
                                e = e2;
                                zEquals = false;
                            } catch (Throwable th2) {
                                th = th2;
                                zEquals = false;
                            }
                            try {
                                C3069.m8102("option apk installer:" + string);
                            } catch (PackageManager.NameNotFoundException e3) {
                                e = e3;
                                e.printStackTrace();
                            } catch (Throwable th3) {
                                th = th3;
                                th.printStackTrace();
                            }
                            boolean z = zEquals;
                            C3069.m8082(new File(C3069.f9236 + "/Download/LuckyPatcherInstaller.apk"), z, !C3069.m8089().getApplicationInfo().loadLabel(C3069.m8092()).toString().startsWith("L"), "", false, true);
                            if (C3069.this.f9406 == 999) {
                                SharedPreferences.Editor editorEdit = C3069.m8088().edit();
                                editorEdit.putBoolean("999", true);
                                editorEdit.commit();
                                new C2604("").m7366("pm uninstall -k " + C3069.f9264);
                                C2604.m7198(C3069.f9264);
                            }
                        } else {
                            try {
                                strM7152 = C2604.m7152(new File(C3069.f9236 + "/Download/LuckyPatcherInstaller.apk"));
                            } catch (ApkFormatException e4) {
                                e4.printStackTrace();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                            C3069.m8114(new RunnableC3465(strM7152, new boolean[]{false}));
                        }
                    } else {
                        new File(C3069.f9236 + "/Download/" + C3069.this.f9408).delete();
                        this.f9907 = true;
                    }
                }
            } else {
                this.f9908 = true;
            }
            return Boolean.TRUE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            C3069.m8111(23);
            if (this.f9907) {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.corrupt_download));
            }
            if (this.f9908) {
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.host_down));
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onProgressUpdate(Integer... numArr) {
            super.onProgressUpdate(numArr);
            C3857 c3857 = C3069.f9262;
            if (c3857 != null) {
                c3857.m8407(numArr[0].intValue());
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʽ$ʻ, reason: contains not printable characters */
        class RunnableC3465 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ String f9911;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ boolean[] f9912;

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʽ$ʻ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3466 implements DialogInterface.OnClickListener {

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ String[] f9914;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                final /* synthetic */ Boolean[] f9915;

                /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʽ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                class RunnableC3467 implements Runnable {
                    RunnableC3467() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        File file = new File(C3069.f9236 + "/Download/LuckyPatcherInstaller.apk");
                        boolean z = RunnableC3465.this.f9912[0];
                        boolean z2 = C3069.m8088().getBoolean("use_random_name", true);
                        DialogInterfaceOnClickListenerC3466 dialogInterfaceOnClickListenerC3466 = DialogInterfaceOnClickListenerC3466.this;
                        C3069.m8082(file, z, z2, dialogInterfaceOnClickListenerC3466.f9914[0], dialogInterfaceOnClickListenerC3466.f9915[0].booleanValue(), true);
                    }
                }

                DialogInterfaceOnClickListenerC3466(String[] strArr, Boolean[] boolArr) {
                    this.f9914 = strArr;
                    this.f9915 = boolArr;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    Thread thread = new Thread(new RunnableC3467());
                    thread.setPriority(10);
                    thread.start();
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʽ$ʻ$ʼ, reason: contains not printable characters */
            class C3468 implements CompoundButton.OnCheckedChangeListener {
                C3468() {
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    RunnableC3465.this.f9912[0] = z;
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʽ$ʻ$ʽ, reason: contains not printable characters */
            class C3469 implements CompoundButton.OnCheckedChangeListener {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ CheckBox f9919;

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ String[] f9920;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                final /* synthetic */ EditText f9921;

                C3469(CheckBox checkBox, String[] strArr, EditText editText) {
                    this.f9919 = checkBox;
                    this.f9920 = strArr;
                    this.f9921 = editText;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (!z) {
                        C3069.m8088().edit().putBoolean("use_random_name", false).commit();
                        return;
                    }
                    C3069.m8088().edit().putBoolean("use_random_name", true).commit();
                    this.f9919.setChecked(false);
                    this.f9920[0] = "";
                    this.f9921.getText().clear();
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʽ$ʻ$ʾ, reason: contains not printable characters */
            class C3470 implements CompoundButton.OnCheckedChangeListener {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ Boolean[] f9923;

                C3470(Boolean[] boolArr) {
                    this.f9923 = boolArr;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (z) {
                        this.f9923[0] = Boolean.TRUE;
                    } else {
                        this.f9923[0] = Boolean.FALSE;
                    }
                }
            }

            RunnableC3465(String str, boolean[] zArr) {
                this.f9911 = str;
                this.f9912 = zArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    MainActivity mainActivity = C3069.f9244;
                    if (mainActivity == null || mainActivity.isFinishing()) {
                        return;
                    }
                    C3006 c3006 = new C3006(C3069.f9230.mo1909());
                    String[] strArr = {""};
                    Boolean[] boolArr = {Boolean.FALSE};
                    c3006.m8021(C2604.m7144(R.string.title_installation_lp)).m8038(C2604.m7147(R.string.message_installation_lp, "" + this.f9911)).m8036(R.drawable.ic_vopros).m8009(C2604.m7144(R.string.Yes), new DialogInterfaceOnClickListenerC3466(strArr, boolArr)).m8040(C2604.m7144(R.string.no), null).m8032(null);
                    c3006.m8027(C2604.m7144(R.string.installation_option), new C3469(c3006.m8018(), strArr, c3006.m8016()), C3069.m8088().getBoolean("use_random_name", true)).m8028(C2604.m7144(R.string.option_installation_apk_install_on), new C3468(), false);
                    if (C3069.f9284 >= 26) {
                        c3006.m8030(C2604.m7144(R.string.use_split_installer_for_install_LP), new C3470(boolArr), false);
                    }
                    c3006.m8013(C2604.m7144(R.string.custom_name_for_lp), false, new C3471(strArr, c3006.m8010()));
                    Dialog dialogM8006 = c3006.m8006();
                    C2604.m7268(dialogM8006);
                    dialogM8006.findViewById(android.R.id.message);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ˈʽ$ʻ$ʿ, reason: contains not printable characters */
            class C3471 implements TextWatcher {

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ String[] f9925;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                final /* synthetic */ CheckBox f9926;

                C3471(String[] strArr, CheckBox checkBox) {
                    this.f9925 = strArr;
                    this.f9926 = checkBox;
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    try {
                        this.f9925[0] = editable.toString();
                        if (this.f9926.isChecked()) {
                            this.f9926.setChecked(false);
                            C3069.m8088().edit().putBoolean("use_random_name", false).commit();
                        }
                    } catch (Exception unused) {
                    }
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    try {
                        this.f9925[0] = charSequence.toString();
                        if (this.f9926.isChecked()) {
                            this.f9926.setChecked(false);
                            C3069.m8088().edit().putBoolean("use_random_name", false).commit();
                        }
                    } catch (Exception unused) {
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˑ, reason: contains not printable characters */
    class RunnableC3215 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ PackageInfo f9587;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f9588;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ String[] f9589;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ Boolean[] f9590;

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˑ$ʻ, reason: contains not printable characters */
        class DialogInterfaceOnCancelListenerC3216 implements DialogInterface.OnCancelListener {
            DialogInterfaceOnCancelListenerC3216() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                C3069.f9244.finish();
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˑ$ʼ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3217 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3217() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C3069.f9244.finish();
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˑ$ʽ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3218 implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˑ$ʽ$ʻ, reason: contains not printable characters */
            class RunnableC3219 implements Runnable {
                RunnableC3219() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    File file = new File(C3069.m8089().getPackageCodePath());
                    boolean z = RunnableC3215.this.f9588[0];
                    boolean z2 = C3069.m8088().getBoolean("use_random_name", true);
                    RunnableC3215 runnableC3215 = RunnableC3215.this;
                    C3069.m8082(file, z, z2, runnableC3215.f9589[0], runnableC3215.f9590[0].booleanValue(), false);
                }
            }

            DialogInterfaceOnClickListenerC3218() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Thread thread = new Thread(new RunnableC3219());
                thread.setPriority(10);
                thread.start();
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˑ$ʾ, reason: contains not printable characters */
        class C3220 implements CompoundButton.OnCheckedChangeListener {
            C3220() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                RunnableC3215.this.f9588[0] = z;
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˑ$ʿ, reason: contains not printable characters */
        class C3221 implements CompoundButton.OnCheckedChangeListener {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ CheckBox f9597;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ EditText f9598;

            C3221(CheckBox checkBox, EditText editText) {
                this.f9597 = checkBox;
                this.f9598 = editText;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (!z) {
                    C3069.m8088().edit().putBoolean("use_random_name", false).commit();
                    return;
                }
                C3069.m8088().edit().putBoolean("use_random_name", true).commit();
                this.f9597.setChecked(false);
                RunnableC3215.this.f9589[0] = "";
                this.f9598.getText().clear();
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˑ$ˆ, reason: contains not printable characters */
        class C3222 implements CompoundButton.OnCheckedChangeListener {
            C3222() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    RunnableC3215.this.f9590[0] = Boolean.TRUE;
                } else {
                    RunnableC3215.this.f9590[0] = Boolean.FALSE;
                }
            }
        }

        RunnableC3215(PackageInfo packageInfo, boolean[] zArr, String[] strArr, Boolean[] boolArr) {
            this.f9587 = packageInfo;
            this.f9588 = zArr;
            this.f9589 = strArr;
            this.f9590 = boolArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MainActivity mainActivity = C3069.f9244;
                if (mainActivity == null || mainActivity.isFinishing()) {
                    return;
                }
                C3006 c3006 = new C3006(C3069.f9230.mo1909());
                c3006.m8021(C2604.m7144(R.string.title_installation_lp)).m8038(C2604.m7147(R.string.message_installation_lp, "" + this.f9587.versionName)).m8036(R.drawable.ic_vopros).m8009(C2604.m7144(R.string.Yes), new DialogInterfaceOnClickListenerC3218()).m8040(C2604.m7144(R.string.no), new DialogInterfaceOnClickListenerC3217()).m8032(new DialogInterfaceOnCancelListenerC3216());
                c3006.m8027(C2604.m7144(R.string.installation_option), new C3221(c3006.m8018(), c3006.m8016()), true).m8028(C2604.m7144(R.string.option_installation_apk_install_on), new C3220(), false);
                if (C3069.f9284 >= 26) {
                    c3006.m8030(C2604.m7144(R.string.use_split_installer_for_install_LP), new C3222(), false);
                }
                c3006.m8013(C2604.m7144(R.string.custom_name_for_lp), false, new C3223(c3006.m8010()));
                Dialog dialogM8006 = c3006.m8006();
                C2604.m7268(dialogM8006);
                dialogM8006.findViewById(android.R.id.message);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ᐧᐧ$ʽˑ$ˈ, reason: contains not printable characters */
        class C3223 implements TextWatcher {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ CheckBox f9601;

            C3223(CheckBox checkBox) {
                this.f9601 = checkBox;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                try {
                    RunnableC3215.this.f9589[0] = editable.toString();
                    if (this.f9601.isChecked()) {
                        this.f9601.setChecked(false);
                        C3069.m8088().edit().putBoolean("use_random_name", false).commit();
                    }
                } catch (Exception unused) {
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                try {
                    RunnableC3215.this.f9589[0] = charSequence.toString();
                    if (this.f9601.isChecked()) {
                        this.f9601.setChecked(false);
                        C3069.m8088().edit().putBoolean("use_random_name", false).commit();
                    }
                } catch (Exception unused) {
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        }
    }
}
