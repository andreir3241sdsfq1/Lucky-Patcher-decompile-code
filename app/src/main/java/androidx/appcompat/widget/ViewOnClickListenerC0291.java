package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.Opcode;
import p052.C2785;
import p052.C2790;
import p122.AbstractC4172;
import p131.C4362;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC0291 extends AbstractC4172 implements View.OnClickListener {

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private final SearchView f1028;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private final SearchableInfo f1029;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private final Context f1030;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private final WeakHashMap<String, Drawable.ConstantState> f1031;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private final int f1032;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private boolean f1033;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int f1034;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private ColorStateList f1035;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private int f1036;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private int f1037;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private int f1038;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private int f1039;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private int f1040;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private int f1041;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽˑ$ʻ, reason: contains not printable characters */
    private static final class C0292 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public final TextView f1042;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public final TextView f1043;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public final ImageView f1044;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public final ImageView f1045;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public final ImageView f1046;

        public C0292(View view) {
            this.f1042 = (TextView) view.findViewById(R.id.text1);
            this.f1043 = (TextView) view.findViewById(R.id.text2);
            this.f1044 = (ImageView) view.findViewById(R.id.icon1);
            this.f1045 = (ImageView) view.findViewById(R.id.icon2);
            this.f1046 = (ImageView) view.findViewById(C2790.f7839);
        }
    }

    public ViewOnClickListenerC0291(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f1033 = false;
        this.f1034 = 1;
        this.f1036 = -1;
        this.f1037 = -1;
        this.f1038 = -1;
        this.f1039 = -1;
        this.f1040 = -1;
        this.f1041 = -1;
        this.f1028 = searchView;
        this.f1029 = searchableInfo;
        this.f1032 = searchView.getSuggestionCommitIconResId();
        this.f1030 = context;
        this.f1031 = weakHashMap;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private Drawable m982(String str) {
        Drawable.ConstantState constantState = this.f1031.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private CharSequence m983(CharSequence charSequence) {
        if (this.f1035 == null) {
            TypedValue typedValue = new TypedValue();
            this.f1030.getTheme().resolveAttribute(C2785.f7721, typedValue, true);
            this.f1035 = this.f1030.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f1035, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private Drawable m984(ComponentName componentName) {
        PackageManager packageManager = this.f1030.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, Opcode.VOLATILE_FIELD_ACCESSOR);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("SuggestionsAdapter", e.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private Drawable m985(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f1031.containsKey(strFlattenToShortString)) {
            Drawable drawableM984 = m984(componentName);
            this.f1031.put(strFlattenToShortString, drawableM984 != null ? drawableM984.getConstantState() : null);
            return drawableM984;
        }
        Drawable.ConstantState constantState = this.f1031.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f1030.getResources());
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static String m986(Cursor cursor, String str) {
        return m994(cursor, cursor.getColumnIndex(str));
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private Drawable m987() {
        Drawable drawableM985 = m985(this.f1029.getSearchActivity());
        return drawableM985 != null ? drawableM985 : this.f1030.getPackageManager().getDefaultActivityIcon();
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private Drawable m988(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return m1002(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f1030.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                return Drawable.createFromStream(inputStreamOpenInputStream, null);
            } finally {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e);
                }
            }
        } catch (FileNotFoundException e2) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e2.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e2.getMessage());
        return null;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private void m989(String str, Drawable drawable) {
        if (drawable != null) {
            this.f1031.put(str, drawable.getConstantState());
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private void m990(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private Drawable m991(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f1030.getPackageName() + InternalZipConstants.ZIP_FILE_SEPARATOR + i;
            Drawable drawableM982 = m982(str2);
            if (drawableM982 != null) {
                return drawableM982;
            }
            Drawable drawableM9749 = C4362.m9749(this.f1030, i);
            m989(str2, drawableM9749);
            return drawableM9749;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableM9822 = m982(str);
            if (drawableM9822 != null) {
                return drawableM9822;
            }
            Drawable drawableM988 = m988(Uri.parse(str));
            m989(str, drawableM988);
            return drawableM988;
        }
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private Drawable m992(Cursor cursor) {
        int i = this.f1039;
        if (i == -1) {
            return null;
        }
        Drawable drawableM991 = m991(cursor.getString(i));
        return drawableM991 != null ? drawableM991 : m987();
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private Drawable m993(Cursor cursor) {
        int i = this.f1040;
        if (i == -1) {
            return null;
        }
        return m991(cursor.getString(i));
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private static String m994(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private void m995(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private void m996(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    @Override // p122.AbstractC4167, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View viewMo9289 = mo9289(this.f1030, mo9287(), viewGroup);
            if (viewMo9289 != null) {
                ((C0292) viewMo9289.getTag()).f1042.setText(e.toString());
            }
            return viewMo9289;
        }
    }

    @Override // p122.AbstractC4167, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View viewMo1001 = mo1001(this.f1030, mo9287(), viewGroup);
            if (viewMo1001 != null) {
                ((C0292) viewMo1001.getTag()).f1042.setText(e.toString());
            }
            return viewMo1001;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m990(mo9287());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m990(mo9287());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f1028.m630((CharSequence) tag);
        }
    }

    @Override // p122.AbstractC4167, p122.C4170.InterfaceC4171
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public CharSequence mo997(Cursor cursor) {
        String strM986;
        String strM9862;
        if (cursor == null) {
            return null;
        }
        String strM9863 = m986(cursor, "suggest_intent_query");
        if (strM9863 != null) {
            return strM9863;
        }
        if (this.f1029.shouldRewriteQueryFromData() && (strM9862 = m986(cursor, "suggest_intent_data")) != null) {
            return strM9862;
        }
        if (!this.f1029.shouldRewriteQueryFromText() || (strM986 = m986(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strM986;
    }

    @Override // p122.AbstractC4167, p122.C4170.InterfaceC4171
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void mo998(Cursor cursor) {
        if (this.f1033) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.mo998(cursor);
            if (cursor != null) {
                this.f1036 = cursor.getColumnIndex("suggest_text_1");
                this.f1037 = cursor.getColumnIndex("suggest_text_2");
                this.f1038 = cursor.getColumnIndex("suggest_text_2_url");
                this.f1039 = cursor.getColumnIndex("suggest_icon_1");
                this.f1040 = cursor.getColumnIndex("suggest_icon_2");
                this.f1041 = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    @Override // p122.C4170.InterfaceC4171
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public Cursor mo999(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f1028.getVisibility() == 0 && this.f1028.getWindowVisibility() == 0) {
            try {
                Cursor cursorM1003 = m1003(this.f1029, string, 50);
                if (cursorM1003 != null) {
                    cursorM1003.getCount();
                    return cursorM1003;
                }
            } catch (RuntimeException e) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
            }
        }
        return null;
    }

    @Override // p122.AbstractC4167
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void mo1000(View view, Context context, Cursor cursor) {
        C0292 c0292 = (C0292) view.getTag();
        int i = this.f1041;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (c0292.f1042 != null) {
            m996(c0292.f1042, m994(cursor, this.f1036));
        }
        if (c0292.f1043 != null) {
            String strM994 = m994(cursor, this.f1038);
            CharSequence charSequenceM983 = strM994 != null ? m983(strM994) : m994(cursor, this.f1037);
            if (TextUtils.isEmpty(charSequenceM983)) {
                TextView textView = c0292.f1042;
                if (textView != null) {
                    textView.setSingleLine(false);
                    c0292.f1042.setMaxLines(2);
                }
            } else {
                TextView textView2 = c0292.f1042;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    c0292.f1042.setMaxLines(1);
                }
            }
            m996(c0292.f1043, charSequenceM983);
        }
        ImageView imageView = c0292.f1044;
        if (imageView != null) {
            m995(imageView, m992(cursor), 4);
        }
        ImageView imageView2 = c0292.f1045;
        if (imageView2 != null) {
            m995(imageView2, m993(cursor), 8);
        }
        int i3 = this.f1034;
        if (i3 != 2 && (i3 != 1 || (i2 & 1) == 0)) {
            c0292.f1046.setVisibility(8);
            return;
        }
        c0292.f1046.setVisibility(0);
        c0292.f1046.setTag(c0292.f1042.getText());
        c0292.f1046.setOnClickListener(this);
    }

    @Override // p122.AbstractC4172, p122.AbstractC4167
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public View mo1001(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewMo1001 = super.mo1001(context, cursor, viewGroup);
        viewMo1001.setTag(new C0292(viewMo1001));
        ((ImageView) viewMo1001.findViewById(C2790.f7839)).setImageResource(this.f1032);
        return viewMo1001;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    Drawable m1002(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f1030.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    Cursor m1003(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i));
        }
        return this.f1030.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public void m1004(int i) {
        this.f1034 = i;
    }
}
