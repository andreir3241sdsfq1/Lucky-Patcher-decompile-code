package p085;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Filter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.android.Zygisk;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p037.C2604;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˈ.ᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3592 extends BaseExpandableListAdapter {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public Comparator<C3591> f10096;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f10097;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private TextView f10098;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private TextView f10099;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private TextView f10100;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private ImageView f10101;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f10102;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public C3591[] f10103;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public C3591[] f10104;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private Drawable f10106;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Drawable f10107;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private Context f10114;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    boolean f10105 = false;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private Drawable f10108 = null;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private Drawable f10109 = null;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private Drawable f10110 = null;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private Drawable f10111 = null;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private Drawable f10112 = null;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private Drawable f10113 = null;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public int[] f10115 = null;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public int[] f10116 = null;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public int[] f10117 = null;

    /* JADX INFO: renamed from: ʾˈ.ᵔ$ʻ, reason: contains not printable characters */
    class ViewOnClickListenerC3593 implements View.OnClickListener {
        ViewOnClickListenerC3593() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3591 group = C3592.this.getGroup(((Integer) view.getTag()).intValue());
            if (group.f10089) {
                C3592.this.getGroup(((Integer) view.getTag()).intValue()).f10089 = false;
                C3069.m8102(Boolean.valueOf(group.f10089));
                C3069.f9311.remove(group);
                if (C3069.f9311.size() == 0) {
                    ((Button) C3069.f9244.findViewById(R.id.title_button)).setText(C2604.m7144(R.string.button_all));
                }
                C3069.m8102(Integer.valueOf(C3069.f9311.size()));
            } else {
                C3592.this.getGroup(((Integer) view.getTag()).intValue()).f10089 = true;
                C3069.m8102(Boolean.valueOf(group.f10089));
                if (C3069.f9311.size() == 0) {
                    ((Button) C3069.f9244.findViewById(R.id.title_button)).setText(C2604.m7144(C3069.f9313));
                }
                C3069.f9311.add(group);
            }
            C3592.this.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᵔ$ʼ, reason: contains not printable characters */
    class RunnableC3594 implements Runnable {
        RunnableC3594() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3592.this.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᵔ$ʽ, reason: contains not printable characters */
    class RunnableC3595 implements Runnable {
        RunnableC3595() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3592.this.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᵔ$ʾ, reason: contains not printable characters */
    class RunnableC3596 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3591 f10121;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3591 f10122;

        RunnableC3596(C3591 c3591, C3591 c35912) {
            this.f10121 = c3591;
            this.f10122 = c35912;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3591 c3591 = this.f10121;
            C3591 c35912 = this.f10122;
            c3591.f10070 = c35912.f10070;
            c3591.f10071 = c35912.f10071;
            c3591.f10074 = c35912.f10074;
            c3591.f10076 = c35912.f10076;
            c3591.f10077 = c35912.f10077;
            c3591.f10078 = c35912.f10078;
            c3591.f10079 = c35912.f10079;
            c3591.f10080 = c35912.f10080;
            c3591.f10090 = C2604.m7183(c35912.f10070);
            C3591 c35913 = this.f10121;
            C3591 c35914 = this.f10122;
            c35913.f10081 = c35914.f10081;
            c35913.f10082 = c35914.f10082;
            c35913.f10083 = c35914.f10083;
            c35913.f10084 = c35914.f10084;
            c35913.f10085 = c35914.f10085;
            c35913.f10087 = c35914.f10087;
            c35913.f10086 = c35914.f10086;
            c35913.f10088 = c35914.f10088;
            c35913.f10093 = c35914.f10093;
            c35913.f10092 = c35914.f10092;
            c35913.f10091 = c35914.f10091;
            C3592.this.notifyDataSetChanged();
            C3591 c35915 = this.f10122;
            c35915.f10072 = this.f10121.f10072;
            c35915.m8271();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᵔ$ʿ, reason: contains not printable characters */
    class RunnableC3597 implements Runnable {
        RunnableC3597() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3592.this.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᵔ$ˆ, reason: contains not printable characters */
    class C3598 extends Filter {
        C3598() {
        }

        @Override // android.widget.Filter
        protected Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            ArrayList arrayList = new ArrayList();
            C3592 c3592 = C3592.this;
            if (c3592.f10104 == null) {
                c3592.f10104 = c3592.f10103;
            }
            if (charSequence != null) {
                C3591[] c3591Arr = c3592.f10104;
                if (c3591Arr != null && c3591Arr.length > 0) {
                    for (C3591 c3591 : c3591Arr) {
                        String str = c3591.f10071;
                        if (str != null && c3591.f10070 != null && (str.toLowerCase().contains(charSequence.toString().toLowerCase()) || c3591.f10070.toLowerCase().contains(charSequence.toString().toLowerCase()))) {
                            arrayList.add(c3591);
                        }
                    }
                }
                C3591[] c3591Arr2 = new C3591[arrayList.size()];
                arrayList.toArray(c3591Arr2);
                filterResults.values = c3591Arr2;
            }
            return filterResults;
        }

        @Override // android.widget.Filter
        protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            C3592 c3592 = C3592.this;
            c3592.f10103 = (C3591[]) filterResults.values;
            c3592.notifyDataSetChanged();
        }
    }

    public C3592(Context context, int i, int i2, List<C3591> list) {
        this.f10106 = null;
        this.f10107 = null;
        m8279();
        this.f10114 = context;
        this.f10102 = i;
        this.f10097 = i2;
        this.f10103 = (C3591[]) list.toArray(new C3591[list.size()]);
        C3069.f9237 = this;
        Drawable drawable = this.f10107;
        try {
            drawable.setColorFilter(Color.parseColor("#fe6c00"), PorterDuff.Mode.MULTIPLY);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f10107 = drawable;
        Drawable drawable2 = this.f10106;
        try {
            drawable2.setColorFilter(Color.parseColor("#fe6c00"), PorterDuff.Mode.MULTIPLY);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.f10106 = drawable2;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i, int i2) {
        return (i * 10) + i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ((LayoutInflater) this.f10114.getSystemService("layout_inflater")).inflate(R.layout.child_view, (ViewGroup) null);
        }
        TextView textView = (TextView) view.findViewById(R.id.textChild);
        textView.setTextAppearance(this.f10114, C3069.m8094());
        textView.setTextAppearance(this.f10114, C3069.m8094());
        textView.setText(C2604.m7144(getChild(i, i2).intValue()));
        ImageView imageView = (ImageView) view.findViewById(R.id.child_image);
        switch (getChild(i, i2).intValue()) {
            case R.string.advanced_menu /* 2131820586 */:
                imageView.setScaleX(1.0f);
                imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.menu));
                return view;
            case R.string.app_dialog_no_root_app_control /* 2131820604 */:
                imageView.setScaleX(1.0f);
                imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.move_to));
                return view;
            case R.string.app_info /* 2131820606 */:
                imageView.setScaleX(1.0f);
                imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.info_app));
                return view;
            case R.string.cleardata /* 2131820702 */:
                imageView.setScaleX(1.0f);
                imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.clear));
                return view;
            case R.string.context_add_app_for_zygisk_purchaces /* 2131820711 */:
                imageView.setScaleX(1.15f);
                imageView.setScaleY(1.15f);
                imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.baseline_monetization_on_white_36));
                return view;
            case R.string.context_ignor_app_for_zygisk_purchaces /* 2131820739 */:
                imageView.setScaleX(1.15f);
                imageView.setScaleY(1.15f);
                imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.baseline_monetization_on_white_36));
                return view;
            case R.string.context_tools /* 2131820764 */:
                imageView.setScaleX(1.0f);
                imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.menu));
                return view;
            case R.string.contextlaunchapp /* 2131820801 */:
                imageView.setScaleX(1.0f);
                imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.run));
                return view;
            case R.string.install_app_for_user /* 2131821219 */:
                imageView.setScaleX(1.0f);
                imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.move_to));
                return view;
            case R.string.menu_close_application /* 2131821355 */:
                imageView.setScaleX(1.0f);
                imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.clear));
                return view;
            case R.string.move_to_internal /* 2131821409 */:
                imageView.setScaleX(1.0f);
                imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.move_to));
                return view;
            case R.string.move_to_sdcard /* 2131821411 */:
                imageView.setScaleX(1.0f);
                imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.move_to));
                return view;
            case R.string.uninstallapp /* 2131821754 */:
                imageView.setScaleX(1.0f);
                imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.remove));
                return view;
            default:
                return view;
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i) {
        if (getGroup(i) != null) {
            String str = null;
            try {
                try {
                    str = C3069.m8092().getPackageInfo(getGroup(i).f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            ArrayList arrayList = new ArrayList();
            if (C3069.f9268 && str != null && !str.startsWith("/system/")) {
                arrayList.add(Integer.valueOf(R.string.app_info));
                arrayList.add(Integer.valueOf(R.string.contextlaunchapp));
                arrayList.add(Integer.valueOf(R.string.menu_close_application));
                arrayList.add(Integer.valueOf(R.string.advanced_menu));
                arrayList.add(Integer.valueOf(R.string.context_tools));
                arrayList.add(Integer.valueOf(R.string.uninstallapp));
                arrayList.add(Integer.valueOf(R.string.cleardata));
                if (C3069.f9284 >= 26) {
                    if (Zygisk.isZygiskModuleInappEnabled()) {
                        if (C2604.m7181(getGroup(i).f10070)) {
                            arrayList.add(Integer.valueOf(R.string.context_ignor_app_for_zygisk_purchaces));
                        } else {
                            arrayList.add(Integer.valueOf(R.string.context_add_app_for_zygisk_purchaces));
                        }
                    }
                } else if (str.startsWith("/mnt/")) {
                    arrayList.add(Integer.valueOf(R.string.move_to_internal));
                } else {
                    arrayList.add(Integer.valueOf(R.string.move_to_sdcard));
                }
                arrayList.add(Integer.valueOf(R.string.app_dialog_no_root_app_control));
            }
            if (C3069.f9268 && str != null && str.startsWith("/system/")) {
                arrayList.add(Integer.valueOf(R.string.app_info));
                arrayList.add(Integer.valueOf(R.string.contextlaunchapp));
                arrayList.add(Integer.valueOf(R.string.menu_close_application));
                arrayList.add(Integer.valueOf(R.string.advanced_menu));
                arrayList.add(Integer.valueOf(R.string.context_tools));
                arrayList.add(Integer.valueOf(R.string.uninstallapp));
                arrayList.add(Integer.valueOf(R.string.cleardata));
                if (C3069.f9284 >= 26 && Zygisk.isZygiskModuleInappEnabled()) {
                    if (C2604.m7181(getGroup(i).f10070)) {
                        arrayList.add(Integer.valueOf(R.string.context_ignor_app_for_zygisk_purchaces));
                    } else {
                        arrayList.add(Integer.valueOf(R.string.context_add_app_for_zygisk_purchaces));
                    }
                }
                arrayList.add(Integer.valueOf(R.string.app_dialog_no_root_app_control));
            }
            if (!C3069.f9268) {
                arrayList.add(Integer.valueOf(R.string.app_info));
                arrayList.add(Integer.valueOf(R.string.contextlaunchapp));
                arrayList.add(Integer.valueOf(R.string.advanced_menu));
                arrayList.add(Integer.valueOf(R.string.context_tools));
                arrayList.add(Integer.valueOf(R.string.uninstallapp));
                arrayList.add(Integer.valueOf(R.string.app_dialog_no_root_app_control));
            }
            if (C3069.f9334.booleanValue()) {
                arrayList.add(Integer.valueOf(R.string.app_info));
                arrayList.add(Integer.valueOf(R.string.contextlaunchapp));
                arrayList.add(Integer.valueOf(R.string.advanced_menu));
            }
            if (C3069.f9238.f10093) {
                arrayList.add(Integer.valueOf(R.string.app_info));
                arrayList.add(Integer.valueOf(R.string.install_app_for_user));
                arrayList.add(Integer.valueOf(R.string.uninstallapp));
            }
            if (str == null) {
                arrayList.add(Integer.valueOf(R.string.app_not_found_adapter));
            }
            this.f10115 = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                this.f10115[i2] = ((Integer) arrayList.get(i2)).intValue();
            }
        }
        int[] iArr = this.f10115;
        if (iArr == null) {
            return 0;
        }
        return iArr.length;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        C3591[] c3591Arr = this.f10103;
        if (c3591Arr != null) {
            return c3591Arr.length;
        }
        return 0;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v70 */
    /* JADX WARN: Type inference failed for: r3v9, types: [boolean, int] */
    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ?? r3;
        boolean z2;
        boolean z3;
        View viewInflate = view;
        if (this.f10107 == null) {
            try {
                this.f10107 = C3069.m8093().getDrawable(R.drawable.context_lvl);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
            C3591 group = getGroup(i);
            if (group != null && !group.f10074) {
                if (viewInflate == null) {
                    viewInflate = ((LayoutInflater) this.f10114.getSystemService("layout_inflater")).inflate(this.f10102, viewGroup, false);
                    imageView = (ImageView) viewInflate.findViewById(R.id.inappIcon);
                    imageView2 = (ImageView) viewInflate.findViewById(R.id.splitIcon);
                    imageView3 = (ImageView) viewInflate.findViewById(R.id.odexIcon);
                    imageView4 = (ImageView) viewInflate.findViewById(R.id.modifiedIcon);
                    imageView2.setImageDrawable(this.f10109);
                    imageView.setImageDrawable(this.f10108);
                } else {
                    imageView = (ImageView) viewInflate.findViewById(R.id.inappIcon);
                    imageView2 = (ImageView) viewInflate.findViewById(R.id.splitIcon);
                    imageView3 = (ImageView) viewInflate.findViewById(R.id.odexIcon);
                    imageView4 = (ImageView) viewInflate.findViewById(R.id.modifiedIcon);
                    imageView2.setImageDrawable(this.f10109);
                    imageView.setImageDrawable(this.f10108);
                }
                ImageView imageView5 = imageView;
                ImageView imageView6 = imageView2;
                ImageView imageView7 = imageView3;
                ImageView imageView8 = imageView4;
                this.f10098 = (TextView) viewInflate.findViewById(R.id.txtTitle);
                this.f10099 = (TextView) viewInflate.findViewById(R.id.txtStatus);
                this.f10101 = (ImageView) viewInflate.findViewById(R.id.imgIcon);
                this.f10100 = (TextView) viewInflate.findViewById(R.id.move_top);
                TextView textView = (TextView) viewInflate.findViewById(R.id.partition);
                CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.CheckBoxSelect);
                if (C3069.f9312) {
                    checkBox.setVisibility(0);
                    imageView7.setVisibility(8);
                    imageView8.setVisibility(8);
                    textView.setVisibility(8);
                    this.f10100.setVisibility(8);
                    imageView6.setVisibility(8);
                    imageView5.setVisibility(8);
                    checkBox.setTag(Integer.valueOf(i));
                    checkBox.setOnClickListener(new ViewOnClickListenerC3593());
                } else if (checkBox.getVisibility() == 0) {
                    checkBox.setVisibility(8);
                    imageView7.setVisibility(0);
                    imageView8.setVisibility(0);
                    textView.setVisibility(0);
                    this.f10100.setVisibility(0);
                    imageView6.setVisibility(0);
                    if (Zygisk.isZygiskModuleInappEnabled() && C2604.m7181(group.f10070)) {
                        imageView5.setVisibility(0);
                    } else {
                        imageView5.setVisibility(8);
                    }
                }
                if (group.f10089) {
                    checkBox.setChecked(true);
                } else {
                    checkBox.setChecked(false);
                }
                if (Zygisk.isZygiskModuleInappEnabled() && C2604.m7181(group.f10070)) {
                    imageView5.setVisibility(0);
                    imageView5.setColorFilter(Color.parseColor("#FFd2cc34"), PorterDuff.Mode.MULTIPLY);
                } else {
                    imageView5.setVisibility(8);
                }
                if (group.f10084) {
                    imageView8.setVisibility(0);
                    imageView8.setImageDrawable(this.f10112);
                    imageView8.setColorFilter(Color.parseColor("#FFcaff00"), PorterDuff.Mode.MULTIPLY);
                } else {
                    imageView8.setVisibility(0);
                    imageView8.setImageDrawable(this.f10113);
                    imageView8.setColorFilter(Color.parseColor("#FF999999"), PorterDuff.Mode.MULTIPLY);
                }
                if (group.f10085) {
                    if (C2604.m7192(group.f10091)) {
                        textView.setText("SYS");
                        textView.setTextColor(-65281);
                        if (C3069.f9284 >= 23) {
                            imageView7.setVisibility(0);
                        }
                    } else {
                        textView.setText("INT");
                        textView.setTextColor(-16711936);
                        if (C3069.f9284 >= 23) {
                            imageView7.setVisibility(8);
                            r3 = 0;
                            z2 = false;
                        }
                    }
                    r3 = 0;
                    z2 = true;
                } else {
                    if (C3069.f9284 >= 23) {
                        imageView7.setVisibility(8);
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (group.f10090) {
                        textView.setText("SD");
                        textView.setTextColor(-256);
                    } else {
                        textView.setText("INT");
                        textView.setTextColor(-16711936);
                    }
                    z2 = z3;
                    r3 = 0;
                }
                textView.setClickable(r3);
                if (z2) {
                    if (group.f10086) {
                        imageView7.setVisibility(r3);
                        imageView7.setImageDrawable(this.f10110);
                        imageView7.setColorFilter(Color.parseColor("#FFffe200"), PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView7.setVisibility(r3);
                        imageView7.setImageDrawable(this.f10111);
                        imageView7.setColorFilter(Color.parseColor("#FF999999"), PorterDuff.Mode.MULTIPLY);
                    }
                }
                this.f10098.setText(group.f10071);
                try {
                    try {
                        if (!C3069.m8088().getBoolean("no_icon", false)) {
                            if (C3069.f9259) {
                                Bitmap bitmapM7014 = null;
                                this.f10101.setImageDrawable(null);
                                if (group.f10072 == null) {
                                    C3069.m8102("load icon for " + group.f10071);
                                    int i2 = (int) ((C3069.m8093().getDisplayMetrics().density * 35.0f) + 0.5f);
                                    try {
                                        bitmapM7014 = C2604.m7014(C3069.m8092().getApplicationIcon(group.f10070));
                                    } catch (PackageManager.NameNotFoundException e2) {
                                        e2.printStackTrace();
                                    }
                                    Bitmap bitmap = bitmapM7014;
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float f = i2;
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(f / width, f / height);
                                    try {
                                        group.f10072 = new BitmapDrawable(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                    } catch (OutOfMemoryError e3) {
                                        e3.printStackTrace();
                                        C3069.f9259 = false;
                                    }
                                    group.m8271();
                                }
                            } else {
                                Toast.makeText(this.f10114, "Out of memory! Icon not loaded!", 0).show();
                            }
                        }
                    } catch (OutOfMemoryError e4) {
                        e4.printStackTrace();
                        System.gc();
                        C3069.m8088().edit().putBoolean("no_icon", true).commit();
                    }
                } catch (Exception e5) {
                    e5.printStackTrace();
                    String str = group.f10071;
                    if (str == null || str.equals("")) {
                        m8282(group.f10070);
                        notifyDataSetChanged();
                    }
                    C3069.m8102("LuckyPatcher(PackageListItemAdapter): " + e5);
                }
                if (!group.f10088) {
                    this.f10101.setImageDrawable(this.f10107);
                } else if (group.f10093) {
                    this.f10101.setImageDrawable(this.f10106);
                } else {
                    Drawable drawable = group.f10072;
                    if (drawable != null) {
                        this.f10101.setImageDrawable(drawable);
                    }
                }
                this.f10098.setTextAppearance(this.f10114, C3069.m8094());
                this.f10099.setTextAppearance(this.f10114, C3069.m8094());
                this.f10099.setTextAppearance(this.f10114, android.R.style.TextAppearance.Small);
                boolean z4 = group.f10082;
                String str2 = z4 ? "#ff00ffff" : "#ffcc7943";
                boolean z5 = group.f10083;
                if (z5) {
                    str2 = "#c5b5ff";
                }
                boolean z6 = group.f10081;
                if (z6) {
                    str2 = "#ff00ff73";
                }
                if (!z4 && !z6 && !z5 && !group.f10085) {
                    str2 = "#ffff0055";
                }
                if (group.f10085) {
                    str2 = "#fffd8617";
                }
                if (group.f10080) {
                    str2 = "#fff0e442";
                }
                if (group.f10076 || group.f10078 || group.f10077 || group.f10079) {
                    str2 = "#ffff00ff";
                }
                if (!group.f10088 || group.f10093) {
                    str2 = "#ff888888";
                }
                this.f10098.setTextColor(Color.parseColor(str2));
                this.f10099.setTextColor(-7829368);
                String strM7144 = group.f10082 ? C2604.m7144(R.string.statads) : "";
                if (group.f10081) {
                    if (group.f10082) {
                        strM7144 = strM7144 + "\n" + C2604.m7144(R.string.statlvl);
                    } else {
                        strM7144 = C2604.m7144(R.string.statlvl);
                    }
                } else if (!group.f10082 && !group.f10083) {
                    strM7144 = C2604.m7144(R.string.statnotfound);
                }
                if (group.f10080) {
                    strM7144 = C2604.m7144(R.string.statcustom);
                }
                if (group.f10083) {
                    if (strM7144.equals("")) {
                        strM7144 = C2604.m7144(R.string.statbilling);
                    } else {
                        strM7144 = strM7144 + "\n" + C2604.m7144(R.string.statbilling);
                    }
                }
                if (group.f10093) {
                    this.f10099.setText(C2604.m7054(C2604.m7144(R.string.uninstalled_package_for_user) + "\n", "#ffff0055", ""));
                } else {
                    this.f10099.setText("");
                }
                this.f10099.append(strM7144);
                this.f10098.setTypeface(this.f10098.getTypeface(), 0);
                if (group.f10073) {
                    this.f10100.setVisibility(0);
                    this.f10100.setText(C2604.m7144(R.string.on_top_apps_marker));
                } else {
                    this.f10100.setVisibility(4);
                }
                if (group.f10092) {
                    imageView6.setVisibility(0);
                    imageView6.setColorFilter(Color.parseColor("#FF00BCD4"), PorterDuff.Mode.MULTIPLY);
                } else {
                    imageView6.setVisibility(8);
                }
                if (C3069.f9312) {
                    this.f10100.setVisibility(8);
                    imageView5.setVisibility(8);
                    imageView6.setVisibility(8);
                    if (imageView7 != 0) {
                        imageView7.setVisibility(8);
                    }
                    if (imageView8 != null) {
                        imageView8.setVisibility(8);
                    }
                    int i3 = C3069.f9313;
                    if (i3 == R.string.button_move_to_sdcard || i3 == R.string.button_uninstall_apps) {
                        this.f10100.setVisibility(8);
                        imageView6.setVisibility(8);
                        imageView5.setVisibility(8);
                        float length = new File(group.f10091).length() / 1048576.0f;
                        if (group.f10092) {
                            while (C2604.m7136(group.f10070).iterator().hasNext()) {
                                length += r4.next().length() / 1048576.0f;
                            }
                        }
                        this.f10099.setText(C2604.m7144(R.string.apk_size) + " " + String.format("%.3f", Float.valueOf(length)) + " Mb");
                    }
                }
                return viewInflate;
            }
            return new View(this.f10114);
        } catch (Throwable th) {
            th.printStackTrace();
            return new View(this.f10114);
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i, int i2) {
        return true;
    }

    @Override // android.widget.BaseExpandableListAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupCollapsed(int i) {
        super.onGroupCollapsed(i);
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupExpanded(int i) {
        if (i != C3069.f9239) {
            C3069.f9243.collapseGroup(C3069.f9239);
        }
        super.onGroupExpanded(i);
        C3069.f9238 = getGroup(i);
        C3069.f9239 = i;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8272(C3591 c3591) {
        C3069.m8102("add " + c3591.f10070);
        ArrayList arrayList = new ArrayList(Arrays.asList(this.f10103));
        arrayList.add(c3591);
        C3591[] c3591Arr = new C3591[arrayList.size()];
        this.f10103 = c3591Arr;
        arrayList.toArray(c3591Arr);
        m8284();
        C3069.m8114(new RunnableC3595());
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean m8273(String str) {
        try {
            for (C3591 c3591 : this.f10103) {
                if (c3591.f10070.contentEquals(str)) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Integer getChild(int i, int i2) {
        return Integer.valueOf(this.f10115[i2]);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public Filter m8275() {
        return new C3598();
    }

    @Override // android.widget.ExpandableListAdapter
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C3591 getGroup(int i) {
        return this.f10103[i];
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public C3591 m8277(int i) {
        return this.f10103[i];
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public C3591 m8278(String str) {
        for (C3591 c3591 : this.f10103) {
            if (c3591.f10070.contentEquals(str)) {
                return c3591;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m8279() {
        if (this.f10107 == null) {
            try {
                this.f10107 = C3069.m8093().getDrawable(R.drawable.context_lvl);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.f10106 == null) {
            try {
                this.f10106 = C3069.m8093().getDrawable(R.drawable.remove2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (this.f10109 == null) {
            try {
                this.f10109 = C3069.m8093().getDrawable(R.drawable.round_scatter_plot_white_36);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        if (this.f10108 == null) {
            try {
                this.f10108 = C3069.m8093().getDrawable(R.drawable.baseline_monetization_on_white_36);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        if (this.f10110 == null) {
            try {
                this.f10110 = C3069.m8093().getDrawable(R.drawable.star);
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
        if (this.f10111 == null) {
            try {
                this.f10111 = C3069.m8093().getDrawable(R.drawable.star);
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
        if (this.f10112 == null) {
            try {
                this.f10112 = C3069.m8093().getDrawable(R.drawable.klev_down);
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        if (this.f10113 == null) {
            try {
                this.f10113 = C3069.m8093().getDrawable(R.drawable.klev_down);
            } catch (Exception e8) {
                e8.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m8280(C3591 c3591) {
        super.notifyDataSetChanged();
        if (C3069.f9234 == null) {
            C3069.f9234 = new C3032(this.f10114);
        }
        C3069.f9234.m8054(c3591);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m8281() {
        if (this.f10103.length > 0) {
            for (int i = 0; i < this.f10103.length; i++) {
                C3069.f9238 = null;
                C3069.f9243.collapseGroup(i);
            }
            C3069.f9238 = null;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m8282(String str) {
        if (!m8273(str)) {
            return;
        }
        try {
            C3591[] c3591Arr = new C3591[this.f10103.length - 1];
            int i = 0;
            int i2 = 0;
            while (true) {
                C3591[] c3591Arr2 = this.f10103;
                if (i >= c3591Arr2.length) {
                    this.f10103 = c3591Arr;
                    C3069.m8114(new RunnableC3594());
                    return;
                } else {
                    if (c3591Arr2[i].f10070.equals(str)) {
                        C3069.f9243.collapseGroup(i);
                    } else {
                        c3591Arr[i2] = this.f10103[i];
                        i2++;
                    }
                    i++;
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m8283() {
        C3069.m8102(Integer.valueOf(this.f10103.length));
        int length = this.f10103.length;
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                this.f10103[i].f10089 = true;
                if (C3069.f9311.size() == 0) {
                    ((Button) C3069.f9244.findViewById(R.id.title_button)).setText(C2604.m7144(C3069.f9313));
                }
                C3069.f9311.add(this.f10103[i]);
                notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m8284() {
        try {
            Arrays.sort(this.f10103, this.f10096);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m8285(String str) {
        try {
            for (C3591 c3591 : this.f10103) {
                if (c3591.f10070.contentEquals(str)) {
                    C3591 c35912 = new C3591(str, C3069.f9285, true);
                    if (c35912.m8270(c3591)) {
                        return;
                    }
                    c35912.m8271();
                    c3591.f10070 = c35912.f10070;
                    c3591.f10071 = c35912.f10071;
                    c3591.f10074 = c35912.f10074;
                    c3591.f10076 = c35912.f10076;
                    c3591.f10077 = c35912.f10077;
                    c3591.f10078 = c35912.f10078;
                    c3591.f10079 = c35912.f10079;
                    c3591.f10080 = c35912.f10080;
                    c3591.f10090 = C2604.m7183(c35912.f10070);
                    c3591.f10081 = c35912.f10081;
                    c3591.f10082 = c35912.f10082;
                    c3591.f10083 = c35912.f10083;
                    c3591.f10084 = c35912.f10084;
                    c3591.f10085 = c35912.f10085;
                    c3591.f10087 = c35912.f10087;
                    c3591.f10086 = c35912.f10086;
                    c3591.f10088 = c35912.f10088;
                    c3591.f10073 = c35912.f10073;
                    c3591.f10093 = c35912.f10093;
                    c3591.f10092 = c35912.f10092;
                    c3591.f10091 = c35912.f10091;
                    c3591.f10072 = c35912.f10072;
                    return;
                }
            }
        } catch (Exception e) {
            C3069.m8102("LuckyPatcher (updateItem PkgListItemAdapter):" + e);
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void m8286(String str) {
        try {
            C3591[] c3591Arr = this.f10103;
            int length = c3591Arr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                C3591 c3591 = c3591Arr[i];
                if (c3591.f10070.contentEquals(str)) {
                    C3591 c35912 = new C3591(str, C3069.f9285, false);
                    if (!c35912.m8270(c3591)) {
                        C3069.m8114(new RunnableC3596(c3591, c35912));
                    }
                } else {
                    i++;
                }
            }
            C3069.m8114(new RunnableC3597());
        } catch (Exception e) {
            C3069.m8102("LuckyPatcher (updateItem PkgListItemAdapter):" + e);
            e.printStackTrace();
        }
    }
}
