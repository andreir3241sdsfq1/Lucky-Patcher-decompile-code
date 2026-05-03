package com.google.android.finsky.billing.iab;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.ViewFlipper;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import p037.C2604;
import p041.C2731;
import p041.C2732;
import p041.C2733;
import p085.C3069;
import ru.aaaaabai.installer.R;

/* JADX INFO: loaded from: classes.dex */
public class BuyActivity extends Activity {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public BuyActivity f3247 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    String f3248 = "";

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    String f3249 = "";

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    String f3250 = "";

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    String f3251 = "";

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    boolean f3252 = false;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    Bundle f3253 = null;

    /* JADX INFO: renamed from: com.google.android.finsky.billing.iab.BuyActivity$ʻ, reason: contains not printable characters */
    class RunnableC0953 implements Runnable {

        /* JADX INFO: renamed from: com.google.android.finsky.billing.iab.BuyActivity$ʻ$ʻ, reason: contains not printable characters */
        class C0954 extends ArrayList<String> {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ String f3255;

            C0954(String str) {
                this.f3255 = str;
                add(str);
            }
        }

        /* JADX INFO: renamed from: com.google.android.finsky.billing.iab.BuyActivity$ʻ$ʼ, reason: contains not printable characters */
        class C0955 extends ArrayList<String> {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ String f3257;

            C0955(String str) {
                this.f3257 = str;
                add(str);
            }
        }

        /* JADX INFO: renamed from: com.google.android.finsky.billing.iab.BuyActivity$ʻ$ʽ, reason: contains not printable characters */
        class RunnableC0956 implements Runnable {
            RunnableC0956() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BuyActivity.this.finish();
            }
        }

        RunnableC0953() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("orderId", "GPA." + C2604.m7111(1000L, 9999L) + "-" + C2604.m7111(1000L, 9999L) + "-" + C2604.m7111(1000L, 9999L) + "-" + C2604.m7111(1000L, 9999L) + "-" + C2604.m7111(10000L, 99999L));
                jSONObject.put("packageName", BuyActivity.this.f3248);
                jSONObject.put("productId", BuyActivity.this.f3249);
                jSONObject.put("purchaseTime", new Long(System.currentTimeMillis()));
                jSONObject.put("purchaseState", new Integer(0));
                jSONObject.put("developerPayload", BuyActivity.this.f3250);
                jSONObject.put("purchaseToken", C2604.m7113(24) + ".AO-J1O" + C2604.m7115(41) + "-" + C2604.m7115(7) + "_" + C2604.m7115(63));
                jSONObject.put("quantity", 1);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            String string = jSONObject.toString();
            String strM7265 = C2604.m7265(string);
            new C2731(BuyActivity.this.getApplicationContext(), BuyActivity.this.f3248).m7434(new C2733(BuyActivity.this.f3249, string, strM7265, 1, 1));
            bundle.putInt("RESPONSE_CODE", 0);
            bundle.putString("INAPP_PURCHASE_DATA", string);
            bundle.putStringArrayList("INAPP_PURCHASE_DATA_LIST", new C0954(string));
            bundle.putString("INAPP_DATA_SIGNATURE", strM7265);
            bundle.putStringArrayList("INAPP_DATA_SIGNATURE_LIST", new C0955(strM7265));
            intent.putExtras(bundle);
            BuyActivity.this.setResult(-1, intent);
            BuyActivity.this.runOnUiThread(new RunnableC0956());
        }
    }

    /* JADX INFO: renamed from: com.google.android.finsky.billing.iab.BuyActivity$ʼ, reason: contains not printable characters */
    class ViewOnClickListenerC0957 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ CheckBox f3260;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ CheckBox f3261;

        /* JADX INFO: renamed from: com.google.android.finsky.billing.iab.BuyActivity$ʼ$ʻ, reason: contains not printable characters */
        class RunnableC0958 implements Runnable {

            /* JADX INFO: renamed from: com.google.android.finsky.billing.iab.BuyActivity$ʼ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC0959 implements Runnable {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ Bundle f3264;

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ String f3265;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                final /* synthetic */ String f3266;

                /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
                final /* synthetic */ Intent f3267;

                /* JADX INFO: renamed from: com.google.android.finsky.billing.iab.BuyActivity$ʼ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                class C0960 extends ArrayList<String> {
                    C0960() {
                        add(RunnableC0959.this.f3265);
                    }
                }

                /* JADX INFO: renamed from: com.google.android.finsky.billing.iab.BuyActivity$ʼ$ʻ$ʻ$ʼ, reason: contains not printable characters */
                class C0961 extends ArrayList<String> {
                    C0961() {
                        add(RunnableC0959.this.f3266);
                    }
                }

                RunnableC0959(Bundle bundle, String str, String str2, Intent intent) {
                    this.f3264 = bundle;
                    this.f3265 = str;
                    this.f3266 = str2;
                    this.f3267 = intent;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.f3264.putInt("RESPONSE_CODE", 0);
                    this.f3264.putString("INAPP_PURCHASE_DATA", this.f3265);
                    this.f3264.putStringArrayList("INAPP_PURCHASE_DATA_LIST", new C0960());
                    this.f3264.putStringArrayList("INAPP_DATA_SIGNATURE_LIST", new C0961());
                    this.f3264.putString("INAPP_DATA_SIGNATURE", this.f3266);
                    this.f3267.putExtras(this.f3264);
                    BuyActivity.this.setResult(-1, this.f3267);
                    BuyActivity.this.finish();
                }
            }

            RunnableC0958() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Intent intent = new Intent();
                Bundle bundle = new Bundle();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("orderId", "GPA." + C2604.m7111(1000L, 9999L) + "-" + C2604.m7111(1000L, 9999L) + "-" + C2604.m7111(1000L, 9999L) + "-" + C2604.m7111(1000L, 9999L) + "-" + C2604.m7111(10000L, 99999L));
                    jSONObject.put("packageName", BuyActivity.this.f3248);
                    jSONObject.put("productId", BuyActivity.this.f3249);
                    jSONObject.put("purchaseTime", new Long(System.currentTimeMillis()));
                    jSONObject.put("purchaseState", new Integer(0));
                    jSONObject.put("developerPayload", BuyActivity.this.f3250);
                    if (ViewOnClickListenerC0957.this.f3260.isChecked()) {
                        jSONObject.put("autoRenewing", true);
                        jSONObject.put("acknowledged", false);
                    }
                    jSONObject.put("purchaseToken", C2604.m7113(24) + ".AO-J1O" + C2604.m7115(41) + "-" + C2604.m7115(7) + "_" + C2604.m7115(63));
                    jSONObject.put("quantity", 1);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                String string = jSONObject.toString();
                String strM7265 = C2604.m7265(string);
                new C2731(BuyActivity.this.getApplicationContext(), BuyActivity.this.f3248).m7434(new C2733(BuyActivity.this.f3249, string, strM7265, ViewOnClickListenerC0957.this.f3260.isChecked() ? 2 : 1, ViewOnClickListenerC0957.this.f3261.isChecked() ? 1 : 0));
                C2732 c2732 = new C2732(BuyActivity.this.getApplicationContext(), BuyActivity.this.f3248, false);
                if (c2732.m7440()) {
                    c2732.m7442(BuyActivity.this.f3249, System.currentTimeMillis());
                }
                BuyActivity.this.runOnUiThread(new RunnableC0959(bundle, string, strM7265, intent));
            }
        }

        ViewOnClickListenerC0957(CheckBox checkBox, CheckBox checkBox2) {
            this.f3260 = checkBox;
            this.f3261 = checkBox2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            new Thread(new RunnableC0958()).start();
        }
    }

    /* JADX INFO: renamed from: com.google.android.finsky.billing.iab.BuyActivity$ʽ, reason: contains not printable characters */
    class ViewOnClickListenerC0962 implements View.OnClickListener {
        ViewOnClickListenerC0962() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putInt("RESPONSE_CODE", 1);
            intent.putExtras(bundle);
            BuyActivity.this.setResult(0, intent);
            BuyActivity.this.finish();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        int i = configuration.orientation;
        if (Build.VERSION.SDK_INT != 26) {
            if (i == 2) {
                setRequestedOrientation(0);
            } else {
                setRequestedOrientation(1);
            }
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f3247 = this;
        if ("com.google.android.finsky.billing.iab.BUY".equals(getIntent().getAction()) || bundle != null) {
            Log.d("BillingHack", "Buy intent!");
            C3069.m8102(Integer.valueOf(getRequestedOrientation()));
            if (bundle != null) {
                this.f3248 = bundle.getString("packageName");
                this.f3249 = bundle.getString("product");
                this.f3250 = bundle.getString("payload");
                this.f3251 = bundle.getString("Type");
            } else {
                this.f3248 = getIntent().getExtras().getString("packageName");
                this.f3249 = getIntent().getExtras().getString("product");
                this.f3250 = getIntent().getExtras().getString("payload");
                this.f3251 = getIntent().getExtras().getString("Type");
            }
            C3069.m8102(this.f3251);
            if (getIntent().getExtras().getString("autorepeat") != null) {
                new Thread(new RunnableC0953()).start();
                return;
            }
            setContentView(R.layout.buy_dialog);
            Button button = (Button) findViewById(R.id.button_yes);
            Button button2 = (Button) findViewById(R.id.button_no);
            CheckBox checkBox = (CheckBox) findViewById(R.id.checkBox);
            ((TextView) findViewById(R.id.purchaseId)).setText(C2604.m7144(R.string.purchase_id) + ": " + this.f3249);
            ViewFlipper viewFlipper = (ViewFlipper) findViewById(R.id.flipper);
            TextView textView = (TextView) findViewById(R.id.blink_text1);
            TextView textView2 = (TextView) findViewById(R.id.blink_text2);
            if (new C2732(getApplicationContext(), this.f3248, false).m7440()) {
                viewFlipper.setVisibility(0);
                textView.setText(C2604.m7147(R.string.billing_hack_warning_unity, C2604.m7144(R.string.context_tools), C2604.m7144(R.string.context_purchases_sorter)));
                textView2.setText(C2604.m7147(R.string.billing_hack_warning_unity, C2604.m7144(R.string.context_tools), C2604.m7144(R.string.context_purchases_sorter)));
                viewFlipper.startFlipping();
                viewFlipper.setFlipInterval(2000);
                viewFlipper.setInAnimation(AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_in));
                viewFlipper.setOutAnimation(AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_out));
            } else {
                viewFlipper.setVisibility(8);
            }
            CheckBox checkBox2 = (CheckBox) findViewById(R.id.checkBox2);
            CheckBox checkBox3 = (CheckBox) findViewById(R.id.checkBox3);
            TextView textView3 = (TextView) findViewById(R.id.textView2);
            textView3.setText(C2604.m7144(R.string.billing_hack2_auto_repeat_note));
            textView3.append("\n" + C2604.m7144(R.string.billing_hack2_new));
            checkBox.setVisibility(8);
            checkBox2.setChecked(false);
            button.setOnClickListener(new ViewOnClickListenerC0957(checkBox2, checkBox3));
            button2.setOnClickListener(new ViewOnClickListenerC0962());
        }
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle bundle) {
        C3069.m8102("load instance");
        this.f3248 = bundle.getString("packageName");
        super.onRestoreInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        C3069.m8102("save instance");
        bundle.putString("packageName", this.f3248);
        bundle.putString("product", this.f3249);
        bundle.putString("payload", this.f3250);
        bundle.putString("Type", this.f3251);
        super.onSaveInstanceState(bundle);
    }
}
