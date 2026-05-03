package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.C0235;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
import p028.C2377;
import p052.C2785;
import p052.C2790;
import p052.C2794;

/* JADX INFO: loaded from: classes.dex */
class AlertController {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Context f64;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private Drawable f65;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final DialogC0108 f66;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private TextView f67;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Window f68;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private ImageView f69;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f70;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private View f71;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private CharSequence f72;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private TextView f73;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private CharSequence f74;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    ListView f76;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private int f77;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private View f78;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private int f79;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f80;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    int f81;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f82;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    int f83;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f84;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    int f85;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f86;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    int f87;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private int f88;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private boolean f89;

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    Handler f91;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    Button f92;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    ListAdapter f93;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private CharSequence f94;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    Message f95;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    NestedScrollView f96;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private Drawable f97;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    Button f99;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private CharSequence f101;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    Message f103;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private Drawable f104;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    Button f105;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private CharSequence f106;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    Message f107;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private Drawable f108;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private boolean f90 = false;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private int f98 = 0;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    int f75 = -1;

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private int f102 = 0;

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private final View.OnClickListener f100 = new ViewOnClickListenerC0025();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final int f109;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final int f110;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2794.f8017);
            this.f110 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C2794.f8019, -1);
            this.f109 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C2794.f8020, -1);
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m73(boolean z, boolean z2) {
            if (z2 && z) {
                return;
            }
            setPadding(getPaddingLeft(), z ? getPaddingTop() : this.f109, getPaddingRight(), z2 ? getPaddingBottom() : this.f110);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$ʻ, reason: contains not printable characters */
    class ViewOnClickListenerC0025 implements View.OnClickListener {
        ViewOnClickListenerC0025() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            Message messageObtain = (view != alertController.f92 || (message3 = alertController.f95) == null) ? (view != alertController.f99 || (message2 = alertController.f103) == null) ? (view != alertController.f105 || (message = alertController.f107) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f91.obtainMessage(1, alertController2.f66).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$ʼ, reason: contains not printable characters */
    class C0026 implements NestedScrollView.InterfaceC0518 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ View f112;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f113;

        C0026(View view, View view2) {
            this.f112 = view;
            this.f113 = view2;
        }

        @Override // androidx.core.widget.NestedScrollView.InterfaceC0518
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo74(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
            AlertController.m49(nestedScrollView, this.f112, this.f113);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$ʽ, reason: contains not printable characters */
    class RunnableC0027 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ View f115;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f116;

        RunnableC0027(View view, View view2) {
            this.f115 = view;
            this.f116 = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.m49(AlertController.this.f96, this.f115, this.f116);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$ʾ, reason: contains not printable characters */
    class C0028 implements AbsListView.OnScrollListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ View f118;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f119;

        C0028(View view, View view2) {
            this.f118 = view;
            this.f119 = view2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            AlertController.m49(absListView, this.f118, this.f119);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$ʿ, reason: contains not printable characters */
    class RunnableC0029 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ View f121;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f122;

        RunnableC0029(View view, View view2) {
            this.f121 = view;
            this.f122 = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.m49(AlertController.this.f76, this.f121, this.f122);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$ˆ, reason: contains not printable characters */
    public static class C0030 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public final Context f124;

        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        public int f125;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public final LayoutInflater f126;

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        public int f129;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public Drawable f130;

        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        public boolean f131;

        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
        public boolean[] f133;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public CharSequence f134;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public View f136;

        /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
        public Cursor f137;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public CharSequence f138;

        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        public DialogInterface.OnMultiChoiceClickListener f139;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public CharSequence f140;

        /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
        public String f141;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public Drawable f142;

        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        public String f143;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public DialogInterface.OnClickListener f144;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public CharSequence f146;

        /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
        public AdapterView.OnItemSelectedListener f147;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public Drawable f148;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public DialogInterface.OnClickListener f149;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public CharSequence f150;

        /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
        public boolean f151;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public Drawable f152;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public DialogInterface.OnClickListener f153;

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        public int f154;

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        public int f156;

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        public DialogInterface.OnCancelListener f157;

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        public DialogInterface.OnDismissListener f158;

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        public DialogInterface.OnKeyListener f159;

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        public CharSequence[] f160;

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        public ListAdapter f161;

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        public DialogInterface.OnClickListener f162;

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        public int f163;

        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        public View f164;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int f128 = 0;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int f132 = 0;

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        public boolean f127 = false;

        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
        public int f135 = -1;

        /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
        public boolean f145 = true;

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        public boolean f155 = true;

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$ˆ$ʻ, reason: contains not printable characters */
        class C0031 extends ArrayAdapter<CharSequence> {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ RecycleListView f165;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0031(Context context, int i, int i2, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i, i2, charSequenceArr);
                this.f165 = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i, view, viewGroup);
                boolean[] zArr = C0030.this.f133;
                if (zArr != null && zArr[i]) {
                    this.f165.setItemChecked(i, true);
                }
                return view2;
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$ˆ$ʼ, reason: contains not printable characters */
        class C0032 extends CursorAdapter {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            private final int f167;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            private final int f168;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            final /* synthetic */ RecycleListView f169;

            /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
            final /* synthetic */ AlertController f170;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0032(Context context, Cursor cursor, boolean z, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z);
                this.f169 = recycleListView;
                this.f170 = alertController;
                Cursor cursor2 = getCursor();
                this.f167 = cursor2.getColumnIndexOrThrow(C0030.this.f143);
                this.f168 = cursor2.getColumnIndexOrThrow(C0030.this.f141);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f167));
                this.f169.setItemChecked(cursor.getPosition(), cursor.getInt(this.f168) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return C0030.this.f126.inflate(this.f170.f81, viewGroup, false);
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$ˆ$ʽ, reason: contains not printable characters */
        class C0033 implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ AlertController f172;

            C0033(AlertController alertController) {
                this.f172 = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                C0030.this.f162.onClick(this.f172.f66, i);
                if (C0030.this.f151) {
                    return;
                }
                this.f172.f66.dismiss();
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$ˆ$ʾ, reason: contains not printable characters */
        class C0034 implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ RecycleListView f174;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            final /* synthetic */ AlertController f175;

            C0034(RecycleListView recycleListView, AlertController alertController) {
                this.f174 = recycleListView;
                this.f175 = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                boolean[] zArr = C0030.this.f133;
                if (zArr != null) {
                    zArr[i] = this.f174.isItemChecked(i);
                }
                C0030.this.f139.onClick(this.f175.f66, i, this.f174.isItemChecked(i));
            }
        }

        public C0030(Context context) {
            this.f124 = context;
            this.f126 = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private void m75(AlertController alertController) {
            ListAdapter c0036;
            RecycleListView recycleListView = (RecycleListView) this.f126.inflate(alertController.f83, (ViewGroup) null);
            if (this.f131) {
                c0036 = this.f137 == null ? new C0031(this.f124, alertController.f81, R.id.text1, this.f160, recycleListView) : new C0032(this.f124, this.f137, false, recycleListView, alertController);
            } else {
                int i = this.f151 ? alertController.f87 : alertController.f85;
                if (this.f137 != null) {
                    c0036 = new SimpleCursorAdapter(this.f124, i, this.f137, new String[]{this.f143}, new int[]{R.id.text1});
                } else {
                    c0036 = this.f161;
                    if (c0036 == null) {
                        c0036 = new C0036(this.f124, i, R.id.text1, this.f160);
                    }
                }
            }
            alertController.f93 = c0036;
            alertController.f75 = this.f135;
            if (this.f162 != null) {
                recycleListView.setOnItemClickListener(new C0033(alertController));
            } else if (this.f139 != null) {
                recycleListView.setOnItemClickListener(new C0034(recycleListView, alertController));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f147;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.f151) {
                recycleListView.setChoiceMode(1);
            } else if (this.f131) {
                recycleListView.setChoiceMode(2);
            }
            alertController.f76 = recycleListView;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m76(AlertController alertController) {
            View view = this.f136;
            if (view != null) {
                alertController.m65(view);
            } else {
                CharSequence charSequence = this.f134;
                if (charSequence != null) {
                    alertController.m69(charSequence);
                }
                Drawable drawable = this.f130;
                if (drawable != null) {
                    alertController.m67(drawable);
                }
                int i = this.f128;
                if (i != 0) {
                    alertController.m66(i);
                }
                int i2 = this.f132;
                if (i2 != 0) {
                    alertController.m66(alertController.m59(i2));
                }
            }
            CharSequence charSequence2 = this.f138;
            if (charSequence2 != null) {
                alertController.m68(charSequence2);
            }
            CharSequence charSequence3 = this.f140;
            if (charSequence3 != null || this.f142 != null) {
                alertController.m64(-1, charSequence3, this.f144, null, this.f142);
            }
            CharSequence charSequence4 = this.f146;
            if (charSequence4 != null || this.f148 != null) {
                alertController.m64(-2, charSequence4, this.f149, null, this.f148);
            }
            CharSequence charSequence5 = this.f150;
            if (charSequence5 != null || this.f152 != null) {
                alertController.m64(-3, charSequence5, this.f153, null, this.f152);
            }
            if (this.f160 != null || this.f137 != null || this.f161 != null) {
                m75(alertController);
            }
            View view2 = this.f164;
            if (view2 != null) {
                if (this.f127) {
                    alertController.m72(view2, this.f154, this.f156, this.f125, this.f129);
                    return;
                } else {
                    alertController.m71(view2);
                    return;
                }
            }
            int i3 = this.f163;
            if (i3 != 0) {
                alertController.m70(i3);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$ˈ, reason: contains not printable characters */
    private static final class HandlerC0035 extends Handler {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private WeakReference<DialogInterface> f177;

        public HandlerC0035(DialogInterface dialogInterface) {
            this.f177 = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == -3 || i == -2 || i == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f177.get(), message.what);
            } else {
                if (i != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$ˉ, reason: contains not printable characters */
    private static class C0036 extends ArrayAdapter<CharSequence> {
        public C0036(Context context, int i, int i2, CharSequence[] charSequenceArr) {
            super(context, i, i2, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, DialogC0108 dialogC0108, Window window) {
        this.f64 = context;
        this.f66 = dialogC0108;
        this.f68 = window;
        this.f91 = new HandlerC0035(dialogC0108);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C2794.f7997, C2785.f7724, 0);
        this.f79 = typedArrayObtainStyledAttributes.getResourceId(C2794.f7970, 0);
        this.f77 = typedArrayObtainStyledAttributes.getResourceId(C2794.f8024, 0);
        this.f83 = typedArrayObtainStyledAttributes.getResourceId(C2794.f8051, 0);
        this.f81 = typedArrayObtainStyledAttributes.getResourceId(C2794.f8110, 0);
        this.f87 = typedArrayObtainStyledAttributes.getResourceId(C2794.f8114, 0);
        this.f85 = typedArrayObtainStyledAttributes.getResourceId(C2794.f8078, 0);
        this.f89 = typedArrayObtainStyledAttributes.getBoolean(C2794.f8105, true);
        this.f70 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C2794.f8120, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogC0108.m316(1);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static boolean m47(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m47(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m48(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static void m49(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private ViewGroup m50(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int m51() {
        int i = this.f77;
        return i == 0 ? this.f79 : this.f102 == 1 ? i : this.f79;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m52(ViewGroup viewGroup, View view, int i, int i2) {
        View viewFindViewById = this.f68.findViewById(C2790.f7846);
        View viewFindViewById2 = this.f68.findViewById(C2790.f7845);
        if (Build.VERSION.SDK_INT >= 23) {
            C2377.m6330(view, i, i2);
            if (viewFindViewById != null) {
                viewGroup.removeView(viewFindViewById);
            }
            if (viewFindViewById2 != null) {
                viewGroup.removeView(viewFindViewById2);
                return;
            }
            return;
        }
        if (viewFindViewById != null && (i & 1) == 0) {
            viewGroup.removeView(viewFindViewById);
            viewFindViewById = null;
        }
        if (viewFindViewById2 != null && (i & 2) == 0) {
            viewGroup.removeView(viewFindViewById2);
            viewFindViewById2 = null;
        }
        if (viewFindViewById == null && viewFindViewById2 == null) {
            return;
        }
        if (this.f74 != null) {
            this.f96.setOnScrollChangeListener(new C0026(viewFindViewById, viewFindViewById2));
            this.f96.post(new RunnableC0027(viewFindViewById, viewFindViewById2));
            return;
        }
        ListView listView = this.f76;
        if (listView != null) {
            listView.setOnScrollListener(new C0028(viewFindViewById, viewFindViewById2));
            this.f76.post(new RunnableC0029(viewFindViewById, viewFindViewById2));
            return;
        }
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private void m53(ViewGroup viewGroup) {
        int i;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f92 = button;
        button.setOnClickListener(this.f100);
        if (TextUtils.isEmpty(this.f94) && this.f97 == null) {
            this.f92.setVisibility(8);
            i = 0;
        } else {
            this.f92.setText(this.f94);
            Drawable drawable = this.f97;
            if (drawable != null) {
                int i2 = this.f70;
                drawable.setBounds(0, 0, i2, i2);
                this.f92.setCompoundDrawables(this.f97, null, null, null);
            }
            this.f92.setVisibility(0);
            i = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f99 = button2;
        button2.setOnClickListener(this.f100);
        if (TextUtils.isEmpty(this.f101) && this.f104 == null) {
            this.f99.setVisibility(8);
        } else {
            this.f99.setText(this.f101);
            Drawable drawable2 = this.f104;
            if (drawable2 != null) {
                int i3 = this.f70;
                drawable2.setBounds(0, 0, i3, i3);
                this.f99.setCompoundDrawables(this.f104, null, null, null);
            }
            this.f99.setVisibility(0);
            i |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f105 = button3;
        button3.setOnClickListener(this.f100);
        if (TextUtils.isEmpty(this.f106) && this.f108 == null) {
            this.f105.setVisibility(8);
        } else {
            this.f105.setText(this.f106);
            Drawable drawable3 = this.f108;
            if (drawable3 != null) {
                int i4 = this.f70;
                drawable3.setBounds(0, 0, i4, i4);
                this.f105.setCompoundDrawables(this.f108, null, null, null);
            }
            this.f105.setVisibility(0);
            i |= 4;
        }
        if (m58(this.f64)) {
            if (i == 1) {
                m48(this.f92);
            } else if (i == 2) {
                m48(this.f99);
            } else if (i == 4) {
                m48(this.f105);
            }
        }
        if (i != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private void m54(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f68.findViewById(C2790.f7847);
        this.f96 = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f96.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f73 = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f74;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f96.removeView(this.f73);
        if (this.f76 == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f96.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f96);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f76, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private void m55(ViewGroup viewGroup) {
        View viewInflate = this.f78;
        if (viewInflate == null) {
            viewInflate = this.f80 != 0 ? LayoutInflater.from(this.f64).inflate(this.f80, viewGroup, false) : null;
        }
        boolean z = viewInflate != null;
        if (!z || !m47(viewInflate)) {
            this.f68.setFlags(131072, 131072);
        }
        if (!z) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f68.findViewById(C2790.f7835);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f90) {
            frameLayout.setPadding(this.f82, this.f84, this.f86, this.f88);
        }
        if (this.f76 != null) {
            ((LinearLayout.LayoutParams) ((C0235.C0236) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private void m56(ViewGroup viewGroup) {
        if (this.f71 != null) {
            viewGroup.addView(this.f71, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f68.findViewById(C2790.f7830).setVisibility(8);
            return;
        }
        this.f69 = (ImageView) this.f68.findViewById(R.id.icon);
        if (!(!TextUtils.isEmpty(this.f72)) || !this.f89) {
            this.f68.findViewById(C2790.f7830).setVisibility(8);
            this.f69.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f68.findViewById(C2790.f7827);
        this.f67 = textView;
        textView.setText(this.f72);
        int i = this.f98;
        if (i != 0) {
            this.f69.setImageResource(i);
            return;
        }
        Drawable drawable = this.f65;
        if (drawable != null) {
            this.f69.setImageDrawable(drawable);
        } else {
            this.f67.setPadding(this.f69.getPaddingLeft(), this.f69.getPaddingTop(), this.f69.getPaddingRight(), this.f69.getPaddingBottom());
            this.f69.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private void m57() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f68.findViewById(C2790.f7844);
        int i = C2790.f7834;
        View viewFindViewById4 = viewFindViewById3.findViewById(i);
        int i2 = C2790.f7833;
        View viewFindViewById5 = viewFindViewById3.findViewById(i2);
        int i3 = C2790.f7829;
        View viewFindViewById6 = viewFindViewById3.findViewById(i3);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(C2790.f7836);
        m55(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(i);
        View viewFindViewById8 = viewGroup.findViewById(i2);
        View viewFindViewById9 = viewGroup.findViewById(i3);
        ViewGroup viewGroupM50 = m50(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupM502 = m50(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupM503 = m50(viewFindViewById9, viewFindViewById6);
        m54(viewGroupM502);
        m53(viewGroupM503);
        m56(viewGroupM50);
        boolean z = viewGroup.getVisibility() != 8;
        boolean z2 = (viewGroupM50 == null || viewGroupM50.getVisibility() == 8) ? 0 : 1;
        boolean z3 = (viewGroupM503 == null || viewGroupM503.getVisibility() == 8) ? false : true;
        if (!z3 && viewGroupM502 != null && (viewFindViewById2 = viewGroupM502.findViewById(C2790.f7822)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z2 != 0) {
            NestedScrollView nestedScrollView = this.f96;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f74 == null && this.f76 == null) ? null : viewGroupM50.findViewById(C2790.f7832);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupM502 != null && (viewFindViewById = viewGroupM502.findViewById(C2790.f7828)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f76;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).m73(z2, z3);
        }
        if (!z) {
            View view = this.f76;
            if (view == null) {
                view = this.f96;
            }
            if (view != null) {
                m52(viewGroupM502, view, z2 | (z3 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f76;
        if (listView2 == null || (listAdapter = this.f93) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i4 = this.f75;
        if (i4 > -1) {
            listView2.setItemChecked(i4, true);
            listView2.setSelection(i4);
        }
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private static boolean m58(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C2785.f7722, typedValue, true);
        return typedValue.data != 0;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m59(int i) {
        TypedValue typedValue = new TypedValue();
        this.f64.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public ListView m60() {
        return this.f76;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m61() {
        this.f66.setContentView(m51());
        m57();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean m62(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f96;
        return nestedScrollView != null && nestedScrollView.m1603(keyEvent);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public boolean m63(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f96;
        return nestedScrollView != null && nestedScrollView.m1603(keyEvent);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m64(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f91.obtainMessage(i, onClickListener);
        }
        if (i == -3) {
            this.f106 = charSequence;
            this.f107 = message;
            this.f108 = drawable;
        } else if (i == -2) {
            this.f101 = charSequence;
            this.f103 = message;
            this.f104 = drawable;
        } else {
            if (i != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f94 = charSequence;
            this.f95 = message;
            this.f97 = drawable;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m65(View view) {
        this.f71 = view;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m66(int i) {
        this.f65 = null;
        this.f98 = i;
        ImageView imageView = this.f69;
        if (imageView != null) {
            if (i == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f69.setImageResource(this.f98);
            }
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m67(Drawable drawable) {
        this.f65 = drawable;
        this.f98 = 0;
        ImageView imageView = this.f69;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f69.setImageDrawable(drawable);
            }
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void m68(CharSequence charSequence) {
        this.f74 = charSequence;
        TextView textView = this.f73;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public void m69(CharSequence charSequence) {
        this.f72 = charSequence;
        TextView textView = this.f67;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public void m70(int i) {
        this.f78 = null;
        this.f80 = i;
        this.f90 = false;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public void m71(View view) {
        this.f78 = view;
        this.f80 = 0;
        this.f90 = false;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public void m72(View view, int i, int i2, int i3, int i4) {
        this.f78 = view;
        this.f80 = 0;
        this.f90 = true;
        this.f82 = i;
        this.f84 = i2;
        this.f86 = i3;
        this.f88 = i4;
    }
}
