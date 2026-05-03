package com.widgets;

import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p037.C2604;
import p085.C3069;
import p087.C3865;
import ru.aaaaabai.installer.R;

/* JADX INFO: loaded from: classes.dex */
public class WidgetConfigureActivity2 extends Activity {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Context f4865;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f4864 = 0;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public String[] f4866 = null;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public ListView f4867 = null;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int f4868 = 0;

    /* JADX INFO: renamed from: com.widgets.WidgetConfigureActivity2$ʻ, reason: contains not printable characters */
    class C1588 extends ArrayAdapter<C3865> {
        C1588(Context context, int i, C3865[] c3865Arr) {
            super(context, i, c3865Arr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ((LayoutInflater) C3069.m8089().getSystemService("layout_inflater")).inflate(R.layout.icon_app_disabler_menu, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(R.id.conttext);
            ImageView imageView = (ImageView) view.findViewById(R.id.imgIcon);
            imageView.setImageDrawable(null);
            textView.setTextAppearance(getContext(), C3069.m8094());
            textView.setTextColor(-1);
            C3865 c3865 = (C3865) getItem(i);
            try {
                PackageManager packageManagerM8092 = C3069.m8092();
                int i2 = (int) ((C3069.m8093().getDisplayMetrics().density * 25.0f) + 0.5f);
                try {
                    Bitmap bitmapM7014 = C2604.m7014(packageManagerM8092.getApplicationIcon(c3865.f10581));
                    int width = bitmapM7014.getWidth();
                    int height = bitmapM7014.getHeight();
                    float f = i2;
                    Matrix matrix = new Matrix();
                    matrix.postScale(f / width, f / height);
                    imageView.setImageDrawable(new BitmapDrawable(Bitmap.createBitmap(bitmapM7014, 0, 0, width, height, matrix, true)));
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                } catch (Exception e2) {
                    e2.printStackTrace();
                } catch (OutOfMemoryError unused) {
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            } catch (OutOfMemoryError e4) {
                e4.printStackTrace();
                System.gc();
            }
            textView.setCompoundDrawablePadding((int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f));
            textView.setText(c3865.f10582 + "\n" + c3865.f10581);
            textView.setTypeface(null, 1);
            return view;
        }
    }

    /* JADX INFO: renamed from: com.widgets.WidgetConfigureActivity2$ʼ, reason: contains not printable characters */
    class C1589 implements AdapterView.OnItemClickListener {
        C1589() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3865 c3865 = (C3865) adapterView.getItemAtPosition(i);
            WidgetConfigureActivity2 widgetConfigureActivity2 = WidgetConfigureActivity2.this;
            WidgetConfigureActivity2.m5456(widgetConfigureActivity2, widgetConfigureActivity2.f4864, c3865.f10581);
            Widget2.m5447(widgetConfigureActivity2, AppWidgetManager.getInstance(widgetConfigureActivity2), WidgetConfigureActivity2.this.f4864);
            Intent intent = new Intent();
            intent.putExtra("appWidgetId", WidgetConfigureActivity2.this.f4864);
            WidgetConfigureActivity2.this.setResult(-1, intent);
            WidgetConfigureActivity2.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.widgets.WidgetConfigureActivity2$ʽ, reason: contains not printable characters */
    class C1590 implements CompoundButton.OnCheckedChangeListener {
        C1590() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            WidgetConfigureActivity2 widgetConfigureActivity2 = WidgetConfigureActivity2.this;
            WidgetConfigureActivity2.m5455(widgetConfigureActivity2.f4865, widgetConfigureActivity2.f4864, z);
        }
    }

    /* JADX INFO: renamed from: com.widgets.WidgetConfigureActivity2$ʾ, reason: contains not printable characters */
    class C1591 implements Comparator<C3865> {
        C1591() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C3865 c3865, C3865 c38652) {
            return c3865.f10582.compareToIgnoreCase(c38652.f10582);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m5452(Context context, int i) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.widgets.AppDisablerWidget", 4).edit();
        editorEdit.remove("appwidget_" + i);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static boolean m5453(Context context, int i) {
        return context.getSharedPreferences("com.widgets.AppDisablerWidget", 4).getBoolean("appwidget_" + i + "_run", false);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static String m5454(Context context, int i) {
        String string = context.getSharedPreferences("com.widgets.AppDisablerWidget", 4).getString("appwidget_" + i, null);
        return string != null ? string : "NOT_SAVED_APP_DISABLER";
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static void m5455(Context context, int i, boolean z) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.widgets.AppDisablerWidget", 4).edit();
        editorEdit.putBoolean("appwidget_" + i + "_run", z);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static void m5456(Context context, int i, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.widgets.AppDisablerWidget", 4).edit();
        editorEdit.putString("appwidget_" + i, str);
        editorEdit.commit();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setResult(0);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f4864 = extras.getInt("appWidgetId", 0);
        }
        if (this.f4864 == 0) {
            finish();
            return;
        }
        this.f4865 = this;
        this.f4866 = C3069.m8091();
        ArrayList arrayList = new ArrayList();
        for (String str : this.f4866) {
            if (!str.equals("android") || !str.equals(this.f4865.getPackageName())) {
                try {
                    arrayList.add(new C3865(str, C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.loadLabel(C3069.m8092()).toString()));
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
        C3865[] c3865Arr = new C3865[arrayList.size()];
        arrayList.toArray(c3865Arr);
        try {
            Arrays.sort(c3865Arr, new C1591());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f4867 = new ListView(this.f4865);
        C1588 c1588 = new C1588(this, R.layout.icon_app_disabler_menu, c3865Arr);
        C3069.f9248 = c1588;
        this.f4867.setAdapter((ListAdapter) c1588);
        this.f4867.invalidateViews();
        this.f4867.setBackgroundColor(-16777216);
        this.f4867.setOnItemClickListener(new C1589());
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        CheckBox checkBox = new CheckBox(this);
        checkBox.setOnCheckedChangeListener(new C1590());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = 30;
        layoutParams.topMargin = 20;
        layoutParams.bottomMargin = 20;
        checkBox.setLayoutParams(layoutParams);
        checkBox.setTextAppearance(this, android.R.style.TextAppearance.Medium);
        checkBox.setText(C2604.m7144(R.string.widget_app_disable_checkbox));
        linearLayout.addView(checkBox);
        linearLayout.addView(this.f4867);
        setContentView(linearLayout);
    }
}
