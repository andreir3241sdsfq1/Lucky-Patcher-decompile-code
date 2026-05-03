package p085;

import android.app.Dialog;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.ui.EditTextFix;
import p037.C2604;
import p086.C3651;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˈ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3006 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public Dialog f9063;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public View f9064;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Context f9065;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean f9066;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean f9067;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean f9068;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public TextView f9069;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public ArrayAdapter f9070;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public C3037 f9071;

    /* JADX INFO: renamed from: ʾˈ.ʼ$ʻ, reason: contains not printable characters */
    class ViewOnClickListenerC3007 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f9072;

        ViewOnClickListenerC3007(DialogInterface.OnClickListener onClickListener) {
            this.f9072 = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogInterface.OnClickListener onClickListener = this.f9072;
            if (onClickListener != null) {
                onClickListener.onClick(C3006.this.f9063, -3);
            }
            C3006.this.m8008();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ʼ, reason: contains not printable characters */
    class ViewOnClickListenerC3008 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f9074;

        ViewOnClickListenerC3008(DialogInterface.OnClickListener onClickListener) {
            this.f9074 = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogInterface.OnClickListener onClickListener = this.f9074;
            if (onClickListener != null) {
                onClickListener.onClick(C3006.this.f9063, -2);
            }
            C3006.this.m8008();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ʽ, reason: contains not printable characters */
    class C3009 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ AdapterView.OnItemClickListener f9076;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f9077;

        C3009(AdapterView.OnItemClickListener onItemClickListener, ArrayAdapter arrayAdapter) {
            this.f9076 = onItemClickListener;
            this.f9077 = arrayAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            this.f9076.onItemClick(adapterView, view, i, j);
            this.f9077.notifyDataSetChanged();
            C3006 c3006 = C3006.this;
            if (c3006.f9066) {
                return;
            }
            c3006.m8008();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ʾ, reason: contains not printable characters */
    class C3010 implements ExpandableListView.OnGroupClickListener {
        C3010() {
        }

        @Override // android.widget.ExpandableListView.OnGroupClickListener
        public boolean onGroupClick(ExpandableListView expandableListView, View view, int i, long j) {
            C3036 group = C3006.this.f9071.getGroup(i);
            if (group.f9155.size() != 0 && group.f9157 != 1) {
                return false;
            }
            int i2 = group.f9157;
            if (i2 == 2) {
                int i3 = group.f9153;
                if (i3 == R.string.help) {
                    C3651.m8315();
                } else if (i3 == R.string.update_lp) {
                    String str = C3069.f9219;
                }
            } else if (i2 == 3) {
                C3069.m8114(group.f9159);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ʿ, reason: contains not printable characters */
    class C3011 implements ExpandableListView.OnChildClickListener {
        C3011() {
        }

        @Override // android.widget.ExpandableListView.OnChildClickListener
        public boolean onChildClick(ExpandableListView expandableListView, View view, int i, int i2, long j) {
            C3036 group = C3006.this.f9071.getGroup(i);
            if (group.f9157 != 4) {
                ((Integer) group.f9155.get(i2)).intValue();
            } else if (group.f9155.get(i2) != null) {
                if (((C3033) group.f9155.get(i2)).f9143) {
                    C3069.f9230.m8209((C3033) group.f9155.get(i2));
                } else {
                    String str = C3069.f9219;
                    C3069.m8128((C3033) group.f9155.get(i2), false);
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ˆ, reason: contains not printable characters */
    class ViewOnClickListenerC3012 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ EditTextFix f9081;

        ViewOnClickListenerC3012(EditTextFix editTextFix) {
            this.f9081 = editTextFix;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                ArrayAdapter arrayAdapter = C3006.this.f9070;
                if (arrayAdapter != null) {
                    arrayAdapter.getFilter().filter("");
                    C3006.this.f9070.notifyDataSetChanged();
                }
                this.f9081.setText("");
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ˉ, reason: contains not printable characters */
    class C3014 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ AdapterView.OnItemClickListener f9084;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ C3025 f9085;

        C3014(AdapterView.OnItemClickListener onItemClickListener, C3025 c3025) {
            this.f9084 = onItemClickListener;
            this.f9085 = c3025;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            this.f9084.onItemClick(adapterView, view, i, j);
            this.f9085.notifyDataSetChanged();
            C3006 c3006 = C3006.this;
            if (c3006.f9066) {
                return;
            }
            c3006.m8008();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ˊ, reason: contains not printable characters */
    class DialogInterfaceOnDismissListenerC3015 implements DialogInterface.OnDismissListener {
        DialogInterfaceOnDismissListenerC3015() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (C3069.f9345.contains(dialogInterface)) {
                C3069.m8102("dialog remove from dlgChain");
                C3069.f9345.remove(dialogInterface);
                if (C3069.f9345.size() > 0) {
                    C3069.m8102("show next dialog");
                    C3069.f9345.get(0).show();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ˋ, reason: contains not printable characters */
    class ViewTreeObserverOnGlobalLayoutListenerC3016 implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f9088 = 0;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f9089 = 0;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f9090 = 255;

        ViewTreeObserverOnGlobalLayoutListenerC3016() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Window window = C3006.this.f9063.getWindow();
            int width = window.getDecorView().getWidth();
            window.getDecorView().getHeight();
            int i = C3069.m8093().getDisplayMetrics().heightPixels;
            int i2 = C3069.m8093().getDisplayMetrics().widthPixels;
            if (i > i2) {
                this.f9090 = 0;
            } else {
                this.f9090 = 1;
            }
            int i3 = this.f9089;
            if (i3 == 0 || i3 != i2) {
                this.f9088 = 0;
                this.f9089 = i2;
            }
            int i4 = this.f9088;
            if (i4 == 0 || width != i4) {
                window.setGravity(17);
                WindowManager.LayoutParams attributes = window.getAttributes();
                float f = i2;
                double dM7013 = C2604.m7013(f);
                Double.isNaN(dM7013);
                int i5 = (int) (dM7013 * 0.98d);
                double dM70132 = C2604.m7013(f);
                Double.isNaN(dM70132);
                int i6 = (int) (dM70132 * 0.75d);
                int i7 = this.f9090;
                if (i7 == 0) {
                    int iM7214 = (int) C2604.m7214(i5);
                    attributes.width = iM7214;
                    this.f9088 = iM7214;
                } else if (i7 == 1) {
                    int iM72142 = (int) C2604.m7214(i6);
                    attributes.width = iM72142;
                    this.f9088 = iM72142;
                }
                int i8 = attributes.width;
                this.f9088 = i8;
                if (C2604.m7013(i8) < 330.0f && C2604.m7013(this.f9089) >= 330.0f) {
                    int iM72143 = (int) C2604.m7214(330.0f);
                    attributes.width = iM72143;
                    this.f9088 = iM72143;
                }
                window.setAttributes(attributes);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ˎ, reason: contains not printable characters */
    class DialogC3017 extends Dialog {
        DialogC3017(Context context, int i) {
            super(context, i);
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            ((LinearLayout) findViewById(R.id.alert_dialog_body)).setBackgroundColor(Color.parseColor("#000000"));
            getWindow().setLayout(-1, -1);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ˏ, reason: contains not printable characters */
    class ViewOnClickListenerC3018 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ TextView f9093;

        ViewOnClickListenerC3018(TextView textView) {
            this.f9093 = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                ((ClipboardManager) C3069.m8089().getSystemService("clipboard")).setText(this.f9093.getText());
                Toast.makeText(C3069.m8089(), C2604.m7144(R.string.clipboard_message), 0).show();
            } catch (NoClassDefFoundError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ˑ, reason: contains not printable characters */
    class C3019 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ EditText f9095;

        C3019(EditText editText) {
            this.f9095 = editText;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                this.f9095.setVisibility(0);
            } else {
                this.f9095.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$י, reason: contains not printable characters */
    class ViewOnClickListenerC3020 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f9097;

        ViewOnClickListenerC3020(DialogInterface.OnClickListener onClickListener) {
            this.f9097 = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogInterface.OnClickListener onClickListener = this.f9097;
            if (onClickListener != null) {
                onClickListener.onClick(C3006.this.f9063, R.id.button_settings);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ـ, reason: contains not printable characters */
    class ViewOnClickListenerC3021 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f9099;

        ViewOnClickListenerC3021(DialogInterface.OnClickListener onClickListener) {
            this.f9099 = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogInterface.OnClickListener onClickListener = this.f9099;
            if (onClickListener != null) {
                onClickListener.onClick(C3006.this.f9063, -1);
            }
            C3006.this.m8008();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ٴ, reason: contains not printable characters */
    class ViewOnClickListenerC3022 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f9101;

        ViewOnClickListenerC3022(DialogInterface.OnClickListener onClickListener) {
            this.f9101 = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogInterface.OnClickListener onClickListener = this.f9101;
            if (onClickListener != null) {
                onClickListener.onClick(C3006.this.f9063, -3);
            }
            C3006.this.m8008();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ᐧ, reason: contains not printable characters */
    class ViewOnClickListenerC3023 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f9103;

        ViewOnClickListenerC3023(DialogInterface.OnClickListener onClickListener) {
            this.f9103 = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogInterface.OnClickListener onClickListener = this.f9103;
            if (onClickListener != null) {
                onClickListener.onClick(C3006.this.f9063, -2);
            }
            C3006.this.m8008();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ᴵ, reason: contains not printable characters */
    class ViewOnClickListenerC3024 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ DialogInterface.OnClickListener f9105;

        ViewOnClickListenerC3024(DialogInterface.OnClickListener onClickListener) {
            this.f9105 = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogInterface.OnClickListener onClickListener = this.f9105;
            if (onClickListener != null) {
                onClickListener.onClick(C3006.this.f9063, -1);
            }
            C3006.this.m8008();
        }
    }

    public C3006(Context context) {
        this.f9063 = null;
        this.f9064 = null;
        this.f9066 = false;
        this.f9067 = false;
        this.f9068 = false;
        this.f9069 = null;
        this.f9070 = null;
        this.f9071 = null;
        this.f9065 = context;
        Dialog dialog = new Dialog(context);
        this.f9063 = dialog;
        dialog.requestWindowFeature(1);
        this.f9063.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.f9063.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC3016());
        this.f9063.setContentView(R.layout.alert_dialog);
        this.f9069 = (TextView) this.f9063.findViewById(R.id.dialog_message);
        this.f9063.setCancelable(true);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public Dialog m8006() {
        if (this.f9068 && !C3069.f9345.contains(this.f9063)) {
            this.f9063.setOnDismissListener(new DialogInterfaceOnDismissListenerC3015());
            C3069.f9345.add(this.f9063);
        }
        return this.f9063;
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public C3006 m8007() {
        ((LinearLayout) this.f9063.findViewById(R.id.alert_dialog_body)).setPadding(0, 0, 0, 0);
        return this;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m8008() {
        Dialog dialog = this.f9063;
        if (dialog == null || this.f9067) {
            return;
        }
        dialog.dismiss();
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public C3006 m8009(String str, DialogInterface.OnClickListener onClickListener) {
        Button button = (Button) this.f9063.findViewById(R.id.button_yes);
        button.setVisibility(0);
        button.setText(str);
        button.setOnClickListener(new ViewOnClickListenerC3021(onClickListener));
        return this;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public CheckBox m8010() {
        return (CheckBox) ((LinearLayout) this.f9063.findViewById(R.id.checkbox1_layout)).findViewById(R.id.checkBox1_alert);
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public C3006 m8011(int i, DialogInterface.OnClickListener onClickListener) {
        Button button = (Button) this.f9063.findViewById(R.id.button_yes);
        button.setVisibility(0);
        button.setText(C2604.m7144(i));
        button.setOnClickListener(new ViewOnClickListenerC3024(onClickListener));
        return this;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public CheckBox m8012() {
        return (CheckBox) ((LinearLayout) this.f9063.findViewById(R.id.checkbox2_layout)).findViewById(R.id.checkBox2_alert);
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public C3006 m8013(String str, boolean z, TextWatcher textWatcher) {
        LinearLayout linearLayout = (LinearLayout) this.f9063.findViewById(R.id.textEditor_layout);
        linearLayout.setVisibility(0);
        CheckBox checkBox = (CheckBox) linearLayout.findViewById(R.id.textEditorCheck_alert);
        checkBox.setText(str);
        EditText editText = (EditText) linearLayout.findViewById(R.id.text_editor_alert);
        checkBox.setOnCheckedChangeListener(new C3019(editText));
        editText.addTextChangedListener(textWatcher);
        checkBox.setChecked(z);
        return this;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public CheckBox m8014() {
        return (CheckBox) ((LinearLayout) this.f9063.findViewById(R.id.checkbox3_layout)).findViewById(R.id.checkBox3_alert);
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public C3006 m8015(String str, DialogInterface.OnClickListener onClickListener) {
        Button button = (Button) this.f9063.findViewById(R.id.button_settings);
        button.setVisibility(0);
        button.setText(str);
        button.setOnClickListener(new ViewOnClickListenerC3020(onClickListener));
        return this;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public EditText m8016() {
        return (EditText) ((LinearLayout) this.f9063.findViewById(R.id.textEditor_layout)).findViewById(R.id.text_editor_alert);
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public C3006 m8017(int i) {
        ((LinearLayout) this.f9063.findViewById(R.id.title_layout)).setVisibility(0);
        ((TextView) this.f9063.findViewById(R.id.title_text)).setText(C2604.m7144(i));
        return this;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public CheckBox m8018() {
        return (CheckBox) ((LinearLayout) this.f9063.findViewById(R.id.textEditor_layout)).findViewById(R.id.textEditorCheck_alert);
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public C3006 m8019(View view) {
        LinearLayout linearLayout = (LinearLayout) this.f9063.findViewById(R.id.message_layout);
        linearLayout.addView(view);
        return this;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public ExpandableListView m8020() {
        return (ExpandableListView) this.f9063.findViewById(R.id.dialog_explistview);
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public C3006 m8021(String str) {
        ((LinearLayout) this.f9063.findViewById(R.id.title_layout)).setVisibility(0);
        ((TextView) this.f9063.findViewById(R.id.title_text)).setText(str);
        ((TextView) this.f9063.findViewById(R.id.line0)).setVisibility(0);
        return this;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public Button m8022() {
        return (Button) this.f9063.findViewById(R.id.button_no);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public C3006 m8023(ArrayAdapter arrayAdapter, AdapterView.OnItemClickListener onItemClickListener) {
        this.f9070 = arrayAdapter;
        ListView listView = (ListView) this.f9063.findViewById(R.id.dialog_listview);
        listView.setVisibility(0);
        listView.setAdapter((ListAdapter) arrayAdapter);
        listView.setOnItemClickListener(new C3009(onItemClickListener, arrayAdapter));
        listView.setDivider(new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{868199252, 868199252, 868199252}));
        listView.setDividerHeight(3);
        return this;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public C3006 m8024(boolean z) {
        this.f9066 = z;
        return this;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public C3006 m8025(C3025 c3025, AdapterView.OnItemClickListener onItemClickListener) {
        this.f9070 = c3025;
        ListView listView = (ListView) this.f9063.findViewById(R.id.dialog_listview);
        EditTextFix editTextFix = (EditTextFix) this.f9063.findViewById(R.id.editTextFilter);
        ((Button) this.f9063.findViewById(R.id.button_clear)).setOnClickListener(new ViewOnClickListenerC3012(editTextFix));
        editTextFix.addTextChangedListener(new C3013());
        listView.setVisibility(0);
        ((LinearLayout) this.f9063.findViewById(R.id.filter_dialog)).setVisibility(0);
        listView.setAdapter((ListAdapter) c3025);
        listView.setOnItemClickListener(new C3014(onItemClickListener, c3025));
        listView.setDivider(new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{868199252, 868199252, 868199252}));
        listView.setDividerHeight(3);
        return this;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public C3006 m8026(boolean z) {
        this.f9063.setCancelable(z);
        return this;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public C3006 m8027(String str, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, boolean z) {
        LinearLayout linearLayout = (LinearLayout) this.f9063.findViewById(R.id.checkbox1_layout);
        linearLayout.setVisibility(0);
        CheckBox checkBox = (CheckBox) linearLayout.findViewById(R.id.checkBox1_alert);
        checkBox.setText(str);
        checkBox.setOnCheckedChangeListener(onCheckedChangeListener);
        checkBox.setChecked(z);
        return this;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public C3006 m8028(String str, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, boolean z) {
        LinearLayout linearLayout = (LinearLayout) this.f9063.findViewById(R.id.checkbox2_layout);
        linearLayout.setVisibility(0);
        CheckBox checkBox = (CheckBox) linearLayout.findViewById(R.id.checkBox2_alert);
        checkBox.setText(str);
        checkBox.setOnCheckedChangeListener(onCheckedChangeListener);
        checkBox.setChecked(z);
        return this;
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public C3006 m8029(int i) {
        ((TextView) this.f9063.findViewById(R.id.dialog_message)).setTextSize(i);
        return this;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public C3006 m8030(String str, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, boolean z) {
        LinearLayout linearLayout = (LinearLayout) this.f9063.findViewById(R.id.checkbox3_layout);
        linearLayout.setVisibility(0);
        CheckBox checkBox = (CheckBox) linearLayout.findViewById(R.id.checkBox3_alert);
        checkBox.setText(str);
        checkBox.setOnCheckedChangeListener(onCheckedChangeListener);
        checkBox.setChecked(z);
        return this;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public C3006 m8031(String str, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, boolean z) {
        LinearLayout linearLayout = (LinearLayout) this.f9063.findViewById(R.id.checkbox4_layout);
        linearLayout.setVisibility(0);
        CheckBox checkBox = (CheckBox) linearLayout.findViewById(R.id.checkBox4_alert);
        checkBox.setText(str);
        checkBox.setOnCheckedChangeListener(onCheckedChangeListener);
        checkBox.setChecked(z);
        return this;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public C3006 m8032(DialogInterface.OnCancelListener onCancelListener) {
        this.f9063.setOnCancelListener(onCancelListener);
        return this;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public C3006 m8033(boolean z) {
        TextView textView = (TextView) this.f9063.findViewById(R.id.dialog_message);
        if (z) {
            textView.setOnClickListener(new ViewOnClickListenerC3018(textView));
        } else {
            textView.setOnClickListener(null);
        }
        return this;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public C3006 m8034(boolean z) {
        this.f9068 = z;
        return this;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public C3006 m8035(C3037 c3037) {
        this.f9071 = c3037;
        ExpandableListView expandableListView = (ExpandableListView) this.f9063.findViewById(R.id.dialog_explistview);
        expandableListView.setVisibility(0);
        expandableListView.invalidate();
        expandableListView.setGroupIndicator(null);
        expandableListView.setAdapter(this.f9071);
        expandableListView.setOnGroupClickListener(new C3010());
        expandableListView.setOnChildClickListener(new C3011());
        return this;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public C3006 m8036(int i) {
        ((LinearLayout) this.f9063.findViewById(R.id.title_layout)).setVisibility(0);
        ImageView imageView = (ImageView) this.f9063.findViewById(R.id.title_icon);
        imageView.setVisibility(0);
        imageView.setImageDrawable(this.f9065.getResources().getDrawable(i));
        ((TextView) this.f9063.findViewById(R.id.line0)).setVisibility(0);
        return this;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public C3006 m8037(SpannableStringBuilder spannableStringBuilder) {
        TextView textView = (TextView) this.f9063.findViewById(R.id.dialog_message);
        ((ScrollView) this.f9063.findViewById(R.id.dialog_message_container)).setVisibility(0);
        textView.setMovementMethod(new ScrollingMovementMethod());
        textView.setText(spannableStringBuilder);
        return this;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public C3006 m8038(String str) {
        TextView textView = (TextView) this.f9063.findViewById(R.id.dialog_message);
        ((ScrollView) this.f9063.findViewById(R.id.dialog_message_container)).setVisibility(0);
        textView.setMovementMethod(new ScrollingMovementMethod());
        textView.setText(str);
        return this;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public C3006 m8039(int i, DialogInterface.OnClickListener onClickListener) {
        Button button = (Button) this.f9063.findViewById(R.id.button_no);
        button.setVisibility(0);
        button.setText(C2604.m7144(i));
        button.setOnClickListener(new ViewOnClickListenerC3008(onClickListener));
        return this;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public C3006 m8040(String str, DialogInterface.OnClickListener onClickListener) {
        Button button = (Button) this.f9063.findViewById(R.id.button_no);
        button.setVisibility(0);
        button.setText(str);
        button.setOnClickListener(new ViewOnClickListenerC3023(onClickListener));
        return this;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public C3006 m8041(int i, DialogInterface.OnClickListener onClickListener) {
        Button button = (Button) this.f9063.findViewById(R.id.button_neutral);
        button.setVisibility(0);
        button.setText(C2604.m7144(i));
        button.setOnClickListener(new ViewOnClickListenerC3007(onClickListener));
        return this;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public C3006 m8042(String str, DialogInterface.OnClickListener onClickListener) {
        Button button = (Button) this.f9063.findViewById(R.id.button_neutral);
        button.setVisibility(0);
        button.setText(str);
        button.setOnClickListener(new ViewOnClickListenerC3022(onClickListener));
        return this;
    }

    public C3006(Context context, boolean z) {
        this.f9063 = null;
        this.f9064 = null;
        this.f9066 = false;
        this.f9067 = false;
        this.f9068 = false;
        this.f9069 = null;
        this.f9070 = null;
        this.f9071 = null;
        this.f9065 = context;
        DialogC3017 dialogC3017 = new DialogC3017(context, R.style.full_screen_dialog);
        this.f9063 = dialogC3017;
        dialogC3017.setCanceledOnTouchOutside(false);
        this.f9063.setContentView(R.layout.alert_dialog);
        this.f9063.setCancelable(true);
    }

    /* JADX INFO: renamed from: ʾˈ.ʼ$ˈ, reason: contains not printable characters */
    class C3013 implements TextWatcher {
        C3013() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                ArrayAdapter arrayAdapter = C3006.this.f9070;
                if (arrayAdapter != null) {
                    arrayAdapter.getFilter().filter(editable.toString());
                    C3006.this.f9070.notifyDataSetChanged();
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
