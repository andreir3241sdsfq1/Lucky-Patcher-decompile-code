package p039;

import java.util.ArrayList;
import p037.C2604;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʼˑ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2698 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String f7378 = "for_insert_string_id_";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static ArrayList<C2700> f7379;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final ArrayList<C2700> f7380 = new C2699();

    /* JADX INFO: renamed from: ʼˑ.ʻ$ʻ, reason: contains not printable characters */
    class C2699 extends ArrayList<C2700> {
        C2699() {
            add(C2698.this.new C2700("Run next custom patch", 100));
            add(C2698.this.new C2700("Bytes by serach", 101));
            add(C2698.this.new C2700("Bytes not found!", 102));
            add(C2698.this.new C2700("Patch on Reboot added!", 103));
            add(C2698.this.new C2700("Skip patch for build", 104));
            add(C2698.this.new C2700("Pattern", 105));
            add(C2698.this.new C2700("Patch done!", 106));
            add(C2698.this.new C2700("Offset", 107));
            add(C2698.this.new C2700("Pattern not found!", 108));
            add(C2698.this.new C2700("or patch is already applied?!", 109));
            add(C2698.this.new C2700("Patch for", 110));
            add(C2698.this.new C2700("Patch for libraries", R.styleable.AppCompatTheme_textColorSearchUrl));
            add(C2698.this.new C2700("Patch for files from directory", 112));
            add(C2698.this.new C2700("Blocking internet hosts", R.styleable.AppCompatTheme_toolbarStyle));
            add(C2698.this.new C2700("Method patch", R.styleable.AppCompatTheme_tooltipForegroundColor));
        }
    }

    /* JADX INFO: renamed from: ʼˑ.ʻ$ʼ, reason: contains not printable characters */
    public class C2700 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public String f7382;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int f7383;

        public C2700(String str, int i) {
            this.f7382 = str;
            this.f7383 = i;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String m7414(String str) {
        if (f7379 == null) {
            f7379 = new C2698().f7380;
        }
        for (C2700 c2700 : f7379) {
            if (c2700.f7382.equals(str)) {
                return f7378 + c2700.f7383;
            }
        }
        return "bad_string_id:" + str;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String m7415(String str) {
        return str.replaceAll(m7414("Run next custom patch"), C2604.m7144(R.string.custom_patch_log_next_custom_patch)).replaceAll(m7414("Bytes by serach"), C2604.m7144(R.string.custom_patch_log_search_bytes)).replaceAll(m7414("Bytes not found!"), C2604.m7144(R.string.custom_patch_log_search_bytes_error)).replaceAll(m7414("Patch on Reboot added!"), C2604.m7144(R.string.custom_patch_log_patch_on_reboot_added)).replaceAll(m7414("Skip patch for build"), C2604.m7144(R.string.custom_patch_log_skip_patch_for_build)).replaceAll(m7414("Pattern"), C2604.m7144(R.string.custom_patch_log_pattern)).replaceAll(m7414("Patch done!"), C2604.m7144(R.string.custom_patch_log_patch_done)).replaceAll(m7414("Offset"), C2604.m7144(R.string.custom_patch_log_offset)).replaceAll(m7414("Pattern not found!"), C2604.m7144(R.string.custom_patch_log_pattern_not_found)).replaceAll(m7414("or patch is already applied?!"), C2604.m7144(R.string.custom_patch_log_or_patch_is_already_applied)).replaceAll(m7414("Patch for"), C2604.m7144(R.string.custom_patch_log_patch_for)).replaceAll(m7414("Patch for libraries"), C2604.m7144(R.string.custom_patch_log_patch_for_libraries)).replaceAll(m7414("Patch for files from directory"), C2604.m7144(R.string.custom_patch_log_patch_all_files)).replaceAll(m7414("Blocking internet hosts"), C2604.m7144(R.string.custom_patch_log_block_internet_hosts)).replaceAll(m7414("Method patch"), C2604.m7144(R.string.custom_patch_log_method_patch));
    }
}
