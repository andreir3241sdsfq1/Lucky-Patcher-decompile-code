package com.widgets;

import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p037.C2604;
import p085.C3027;
import p085.C3069;
import ru.aaaaabai.installer.BinderActivity;
import ru.aaaaabai.installer.R;

/* JADX INFO: loaded from: classes.dex */
public class WidgetConfigureActivity1 extends Activity {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Context f4858;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f4857 = 0;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public ArrayList<C3027> f4859 = null;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public ListView f4860 = null;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int f4861 = 0;

    /* JADX INFO: renamed from: com.widgets.WidgetConfigureActivity1$ʻ, reason: contains not printable characters */
    class C1586 extends ArrayAdapter<C3027> {
        C1586(Context context, int i, List list) {
            super(context, i, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            TextView textView = (TextView) view2.findViewById(R.id.conttext);
            textView.setTextAppearance(getContext(), C3069.m8094());
            WidgetConfigureActivity1 widgetConfigureActivity1 = WidgetConfigureActivity1.this;
            textView.setTextAppearance(widgetConfigureActivity1.f4858, widgetConfigureActivity1.f4861);
            C3027 c3027 = (C3027) getItem(i);
            if (c3027.f9112.equals("empty") && c3027.f9113.equals("empty")) {
                textView.setText(C2604.m7144(R.string.empty) + "\n" + C2604.m7144(R.string.empty_binders));
                view2.setEnabled(false);
                view2.setClickable(false);
            } else {
                textView.setText(C2604.m7054(C2604.m7144(R.string.bind_source) + "\n", "#ff00ff00", "bold"));
                textView.append(C2604.m7054(c3027.f9112, "#ffffffff", "italic"));
                textView.append(C2604.m7054("\n" + C2604.m7144(R.string.bind_target) + "\n", "#ffffff00", "bold"));
                textView.append(C2604.m7054(c3027.f9113.replace("~chelpus_disabled~", ""), "#ffffffff", "italic"));
            }
            return view2;
        }
    }

    /* JADX INFO: renamed from: com.widgets.WidgetConfigureActivity1$ʼ, reason: contains not printable characters */
    class C1587 implements AdapterView.OnItemClickListener {
        C1587() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3027 c3027 = (C3027) adapterView.getItemAtPosition(i);
            WidgetConfigureActivity1 widgetConfigureActivity1 = WidgetConfigureActivity1.this;
            WidgetConfigureActivity1.m5451(widgetConfigureActivity1, widgetConfigureActivity1.f4857, c3027.toString());
            Widget3.m5448(widgetConfigureActivity1, AppWidgetManager.getInstance(widgetConfigureActivity1), WidgetConfigureActivity1.this.f4857);
            Intent intent = new Intent();
            intent.putExtra("appWidgetId", WidgetConfigureActivity1.this.f4857);
            WidgetConfigureActivity1.this.setResult(-1, intent);
            WidgetConfigureActivity1.this.finish();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m5449(Context context, int i) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.widgets.BinderWidget", 4).edit();
        editorEdit.remove("appwidget_" + i);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static String m5450(Context context, int i) {
        String string = context.getSharedPreferences("com.widgets.BinderWidget", 4).getString("appwidget_" + i, null);
        return string != null ? string : "NOT_SAVED_BIND";
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static void m5451(Context context, int i, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.widgets.BinderWidget", 4).edit();
        editorEdit.putString("appwidget_" + i, str);
        editorEdit.commit();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setResult(0);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f4857 = extras.getInt("appWidgetId", 0);
        }
        if (this.f4857 == 0) {
            finish();
            return;
        }
        this.f4858 = this;
        File file = new File(getDir("binder", 0) + "/bind.txt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        this.f4859 = BinderActivity.getBindes(this.f4858);
        this.f4860 = new ListView(this.f4858);
        if (this.f4859.size() == 0) {
            this.f4859.add(new C3027("empty", "empty"));
        }
        C1586 c1586 = new C1586(this, R.layout.contextmenu, this.f4859);
        C3069.f9286 = c1586;
        this.f4860.setAdapter((ListAdapter) c1586);
        this.f4860.invalidateViews();
        this.f4860.setBackgroundColor(-16777216);
        if (this.f4859.size() != 1 || !this.f4859.get(0).f9113.equals("empty") || !this.f4859.get(0).f9112.equals("empty")) {
            this.f4860.setOnItemClickListener(new C1587());
        }
        setContentView(this.f4860);
    }
}
