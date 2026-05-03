package p085;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Comparator;
import java.util.List;
import p037.C2604;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˈ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3028 extends ArrayAdapter<C3591> {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Context f9114;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Comparator<C3591> f9115;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int f9116;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    TextView f9117;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    TextView f9118;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    ImageView f9119;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    int f9120;

    public C3028(Context context, int i, int i2, List<C3591> list) {
        super(context, i, list);
        this.f9114 = context;
        this.f9120 = i;
        this.f9116 = i2;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C3591 c3591 = (C3591) getItem(i);
        viewGroup.setBackgroundColor(-16777216);
        if (c3591.f10071 != null && !c3591.f10076 && !c3591.f10078 && !c3591.f10077 && !c3591.f10079) {
            return new View(this.f9114);
        }
        View viewInflate = ((Activity) this.f9114).getLayoutInflater().inflate(this.f9120, viewGroup, false);
        viewInflate.setBackgroundColor(-16777216);
        this.f9117 = (TextView) viewInflate.findViewById(R.id.txtTitle);
        this.f9118 = (TextView) viewInflate.findViewById(R.id.txtStatus);
        this.f9119 = (ImageView) viewInflate.findViewById(R.id.imgIcon);
        this.f9117.setText(c3591.f10071);
        this.f9119.setMaxHeight(1);
        this.f9119.setMaxWidth(1);
        try {
            this.f9119.setImageDrawable(C3069.m8092().getApplicationIcon(c3591.f10070));
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        this.f9117.setTextAppearance(this.f9114, C3069.m8094());
        this.f9118.setTextAppearance(this.f9114, C3069.m8094());
        this.f9117.setTextColor(-7829368);
        String str = "";
        if (c3591.f10076) {
            str = "" + C2604.m7144(R.string.stat_boot_ads) + "; ";
            this.f9117.setTextColor(-16711681);
        }
        if (c3591.f10077) {
            str = str + C2604.m7144(R.string.stat_boot_lvl) + "; ";
            this.f9117.setTextColor(-16711936);
        }
        if (c3591.f10078) {
            str = str + C2604.m7144(R.string.stat_boot_custom) + "; ";
            this.f9117.setTextColor(-256);
        }
        this.f9118.setText(str);
        if (c3591.f10070.equals(C2604.m7144(R.string.android_patches_for_bootlist))) {
            this.f9119.setImageResource(R.drawable.ic_launcher);
            this.f9118.setText(C2604.m7144(R.string.android_patches_for_bootlist_status));
        }
        this.f9118.setTextAppearance(this.f9114, android.R.style.TextAppearance.Small);
        this.f9118.setTextColor(-7829368);
        this.f9117.setBackgroundColor(-16777216);
        this.f9118.setBackgroundColor(-16777216);
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }
}
