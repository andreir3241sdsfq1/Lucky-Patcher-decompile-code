package javaroot.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.analysis.RegisterType;
import p037.C2604;
import p038.C2692;
import p040.C2725;
import p040.C2726;
import p040.C2730;
import p085.C3005;
import p085.C3069;
import p091.C3875;
import p091.C3877;

/* JADX INFO: renamed from: javaroot.utils.ˆˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1695 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final byte[] f4984 = {100, 101, 121, 10, 48, 51, 53, 0};

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static ArrayList<C2726> f5010 = new ArrayList<>();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static boolean f5036 = false;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean f5062 = false;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static boolean f5088 = false;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static boolean f5114 = false;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static MappedByteBuffer f5140 = null;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static byte[] f5166 = null;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static byte[] f5192 = null;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static byte[] f5218 = null;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static byte[] f5244 = null;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static byte[] f5270 = null;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static byte[] f5296 = null;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static byte[] f5310 = null;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static byte[] f5312 = null;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static byte[] f5314 = null;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static byte[] f5316 = null;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public static byte[] f5318 = null;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public static byte[] f5320 = null;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public static byte[] f5322 = null;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public static byte[] f5324 = null;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public static byte[] f5326 = null;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public static byte[] f5328 = null;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public static byte[] f5330 = null;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public static byte[] f5332 = null;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public static byte[] f5333 = null;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public static byte[] f5317 = null;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public static byte[] f5319 = null;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public static byte[] f4985 = null;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public static byte[] f5039 = null;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public static byte[] f5012 = null;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public static byte[] f5093 = null;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public static byte[] f5066 = null;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public static byte[] f5313 = null;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public static byte[] f5120 = null;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public static byte[] f5174 = null;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public static byte[] f5147 = null;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public static byte[] f5228 = null;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public static byte[] f5201 = null;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public static byte[] f5282 = null;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public static byte[] f5255 = null;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public static byte[] f5309 = null;

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    public static byte[] f5323 = null;

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    public static byte[] f5311 = null;

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    public static byte[] f5321 = null;

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    public static byte[] f5325 = null;

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public static byte[] f5327 = null;

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    public static byte[] f5329 = null;

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public static byte[] f5315 = null;

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    public static byte[] f5331 = null;

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    public static byte[] f4986 = null;

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    public static byte[] f4987 = null;

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    public static byte[] f4988 = null;

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    public static byte[] f4989 = null;

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    public static byte[] f4990 = null;

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    public static byte[] f4991 = null;

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public static byte[] f4992 = null;

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    public static byte[] f4993 = null;

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    public static byte[] f4994 = null;

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    public static byte[] f4995 = null;

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    public static byte[] f4996 = null;

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    public static byte[] f4997 = null;

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    public static byte[] f4998 = null;

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    public static byte[] f4999 = null;

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    public static byte[] f5000 = null;

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    public static byte[] f5001 = null;

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    public static byte[] f5002 = null;

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    public static byte[] f5003 = null;

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    public static byte[] f5004 = null;

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    public static byte[] f5005 = null;

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    public static byte[] f5006 = null;

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    public static byte[] f5007 = null;

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    public static byte[] f5008 = null;

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    public static byte[] f5009 = null;

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    public static byte[] f5011 = null;

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    public static byte[] f5013 = null;

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    public static byte[] f5014 = null;

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    public static byte[] f5015 = null;

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    public static byte[] f5016 = null;

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    public static byte[] f5017 = null;

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    public static byte[] f5018 = null;

    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    public static byte[] f5019 = null;

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    public static byte[] f5020 = null;

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    public static byte[] f5021 = null;

    /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
    public static byte[] f5022 = null;

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    public static byte[] f5023 = null;

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    public static byte[] f5024 = null;

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    public static byte[] f5025 = null;

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    public static byte[] f5026 = null;

    /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
    public static byte[] f5027 = null;

    /* JADX INFO: renamed from: ʼᴵ, reason: contains not printable characters */
    public static byte[] f5028 = null;

    /* JADX INFO: renamed from: ʼᵎ, reason: contains not printable characters */
    public static byte[] f5029 = null;

    /* JADX INFO: renamed from: ʼᵔ, reason: contains not printable characters */
    public static byte[] f5030 = null;

    /* JADX INFO: renamed from: ʼᵢ, reason: contains not printable characters */
    public static byte[] f5031 = null;

    /* JADX INFO: renamed from: ʼⁱ, reason: contains not printable characters */
    public static byte[] f5032 = null;

    /* JADX INFO: renamed from: ʼﹳ, reason: contains not printable characters */
    public static byte[] f5033 = null;

    /* JADX INFO: renamed from: ʼﹶ, reason: contains not printable characters */
    public static byte[] f5034 = null;

    /* JADX INFO: renamed from: ʼﾞ, reason: contains not printable characters */
    public static byte[] f5035 = null;

    /* JADX INFO: renamed from: ʽʻ, reason: contains not printable characters */
    public static byte[] f5037 = null;

    /* JADX INFO: renamed from: ʽʼ, reason: contains not printable characters */
    public static byte[] f5038 = null;

    /* JADX INFO: renamed from: ʽʾ, reason: contains not printable characters */
    public static byte[] f5040 = null;

    /* JADX INFO: renamed from: ʽʿ, reason: contains not printable characters */
    public static byte[] f5041 = null;

    /* JADX INFO: renamed from: ʽˆ, reason: contains not printable characters */
    public static byte[] f5042 = null;

    /* JADX INFO: renamed from: ʽˈ, reason: contains not printable characters */
    public static byte[] f5043 = null;

    /* JADX INFO: renamed from: ʽˉ, reason: contains not printable characters */
    public static byte[] f5044 = null;

    /* JADX INFO: renamed from: ʽˊ, reason: contains not printable characters */
    public static byte[] f5045 = null;

    /* JADX INFO: renamed from: ʽˋ, reason: contains not printable characters */
    public static byte[] f5046 = null;

    /* JADX INFO: renamed from: ʽˎ, reason: contains not printable characters */
    public static byte[] f5047 = null;

    /* JADX INFO: renamed from: ʽˏ, reason: contains not printable characters */
    public static byte[] f5048 = null;

    /* JADX INFO: renamed from: ʽˑ, reason: contains not printable characters */
    public static byte[] f5049 = null;

    /* JADX INFO: renamed from: ʽי, reason: contains not printable characters */
    public static byte[] f5050 = null;

    /* JADX INFO: renamed from: ʽـ, reason: contains not printable characters */
    public static byte[] f5051 = null;

    /* JADX INFO: renamed from: ʽٴ, reason: contains not printable characters */
    public static byte[] f5052 = null;

    /* JADX INFO: renamed from: ʽᐧ, reason: contains not printable characters */
    public static byte[] f5053 = null;

    /* JADX INFO: renamed from: ʽᴵ, reason: contains not printable characters */
    public static byte[] f5054 = null;

    /* JADX INFO: renamed from: ʽᵎ, reason: contains not printable characters */
    public static byte[] f5055 = null;

    /* JADX INFO: renamed from: ʽᵔ, reason: contains not printable characters */
    public static byte[] f5056 = null;

    /* JADX INFO: renamed from: ʽᵢ, reason: contains not printable characters */
    public static byte[] f5057 = null;

    /* JADX INFO: renamed from: ʽⁱ, reason: contains not printable characters */
    public static byte[] f5058 = null;

    /* JADX INFO: renamed from: ʽﹳ, reason: contains not printable characters */
    public static byte[] f5059 = null;

    /* JADX INFO: renamed from: ʽﹶ, reason: contains not printable characters */
    public static byte[] f5060 = null;

    /* JADX INFO: renamed from: ʽﾞ, reason: contains not printable characters */
    public static byte[] f5061 = null;

    /* JADX INFO: renamed from: ʾʻ, reason: contains not printable characters */
    public static byte[] f5063 = null;

    /* JADX INFO: renamed from: ʾʼ, reason: contains not printable characters */
    public static byte[] f5064 = null;

    /* JADX INFO: renamed from: ʾʽ, reason: contains not printable characters */
    public static byte[] f5065 = null;

    /* JADX INFO: renamed from: ʾʿ, reason: contains not printable characters */
    public static byte[] f5067 = null;

    /* JADX INFO: renamed from: ʾˆ, reason: contains not printable characters */
    public static byte[] f5068 = null;

    /* JADX INFO: renamed from: ʾˈ, reason: contains not printable characters */
    public static byte[] f5069 = null;

    /* JADX INFO: renamed from: ʾˉ, reason: contains not printable characters */
    public static byte[] f5070 = null;

    /* JADX INFO: renamed from: ʾˊ, reason: contains not printable characters */
    public static byte[] f5071 = null;

    /* JADX INFO: renamed from: ʾˋ, reason: contains not printable characters */
    public static byte[] f5072 = null;

    /* JADX INFO: renamed from: ʾˎ, reason: contains not printable characters */
    public static byte[] f5073 = null;

    /* JADX INFO: renamed from: ʾˏ, reason: contains not printable characters */
    public static byte[] f5074 = null;

    /* JADX INFO: renamed from: ʾˑ, reason: contains not printable characters */
    public static byte[] f5075 = null;

    /* JADX INFO: renamed from: ʾי, reason: contains not printable characters */
    public static byte[] f5076 = null;

    /* JADX INFO: renamed from: ʾـ, reason: contains not printable characters */
    public static byte[] f5077 = null;

    /* JADX INFO: renamed from: ʾٴ, reason: contains not printable characters */
    public static byte[] f5078 = null;

    /* JADX INFO: renamed from: ʾᐧ, reason: contains not printable characters */
    public static byte[] f5079 = null;

    /* JADX INFO: renamed from: ʾᴵ, reason: contains not printable characters */
    public static byte[] f5080 = null;

    /* JADX INFO: renamed from: ʾᵎ, reason: contains not printable characters */
    public static byte[] f5081 = null;

    /* JADX INFO: renamed from: ʾᵔ, reason: contains not printable characters */
    public static byte[] f5082 = null;

    /* JADX INFO: renamed from: ʾᵢ, reason: contains not printable characters */
    public static byte[] f5083 = null;

    /* JADX INFO: renamed from: ʾⁱ, reason: contains not printable characters */
    public static byte[] f5084 = null;

    /* JADX INFO: renamed from: ʾﹳ, reason: contains not printable characters */
    public static byte[] f5085 = null;

    /* JADX INFO: renamed from: ʾﹶ, reason: contains not printable characters */
    public static byte[] f5086 = null;

    /* JADX INFO: renamed from: ʾﾞ, reason: contains not printable characters */
    public static byte[] f5087 = null;

    /* JADX INFO: renamed from: ʿʻ, reason: contains not printable characters */
    public static byte[] f5089 = null;

    /* JADX INFO: renamed from: ʿʼ, reason: contains not printable characters */
    public static byte[] f5090 = null;

    /* JADX INFO: renamed from: ʿʽ, reason: contains not printable characters */
    public static byte[] f5091 = null;

    /* JADX INFO: renamed from: ʿʾ, reason: contains not printable characters */
    public static byte[] f5092 = null;

    /* JADX INFO: renamed from: ʿˆ, reason: contains not printable characters */
    public static byte[] f5094 = null;

    /* JADX INFO: renamed from: ʿˈ, reason: contains not printable characters */
    public static byte[] f5095 = null;

    /* JADX INFO: renamed from: ʿˉ, reason: contains not printable characters */
    public static byte[] f5096 = null;

    /* JADX INFO: renamed from: ʿˊ, reason: contains not printable characters */
    public static byte[] f5097 = null;

    /* JADX INFO: renamed from: ʿˋ, reason: contains not printable characters */
    public static byte[] f5098 = null;

    /* JADX INFO: renamed from: ʿˎ, reason: contains not printable characters */
    public static byte[] f5099 = null;

    /* JADX INFO: renamed from: ʿˏ, reason: contains not printable characters */
    public static byte[] f5100 = null;

    /* JADX INFO: renamed from: ʿˑ, reason: contains not printable characters */
    public static byte[] f5101 = null;

    /* JADX INFO: renamed from: ʿי, reason: contains not printable characters */
    public static byte[] f5102 = null;

    /* JADX INFO: renamed from: ʿـ, reason: contains not printable characters */
    public static byte[] f5103 = null;

    /* JADX INFO: renamed from: ʿٴ, reason: contains not printable characters */
    public static byte[] f5104 = null;

    /* JADX INFO: renamed from: ʿᐧ, reason: contains not printable characters */
    public static byte[] f5105 = null;

    /* JADX INFO: renamed from: ʿᴵ, reason: contains not printable characters */
    public static byte[] f5106 = null;

    /* JADX INFO: renamed from: ʿᵎ, reason: contains not printable characters */
    public static byte[] f5107 = null;

    /* JADX INFO: renamed from: ʿᵔ, reason: contains not printable characters */
    public static byte[] f5108 = null;

    /* JADX INFO: renamed from: ʿᵢ, reason: contains not printable characters */
    public static byte[] f5109 = null;

    /* JADX INFO: renamed from: ʿⁱ, reason: contains not printable characters */
    public static byte[] f5110 = null;

    /* JADX INFO: renamed from: ʿﹳ, reason: contains not printable characters */
    public static byte[] f5111 = null;

    /* JADX INFO: renamed from: ʿﹶ, reason: contains not printable characters */
    public static byte[] f5112 = null;

    /* JADX INFO: renamed from: ʿﾞ, reason: contains not printable characters */
    public static byte[] f5113 = null;

    /* JADX INFO: renamed from: ˆʻ, reason: contains not printable characters */
    public static byte[] f5115 = null;

    /* JADX INFO: renamed from: ˆʼ, reason: contains not printable characters */
    public static byte[] f5116 = null;

    /* JADX INFO: renamed from: ˆʽ, reason: contains not printable characters */
    public static byte[] f5117 = null;

    /* JADX INFO: renamed from: ˆʾ, reason: contains not printable characters */
    public static byte[] f5118 = null;

    /* JADX INFO: renamed from: ˆʿ, reason: contains not printable characters */
    public static byte[] f5119 = null;

    /* JADX INFO: renamed from: ˆˈ, reason: contains not printable characters */
    public static byte[] f5121 = null;

    /* JADX INFO: renamed from: ˆˉ, reason: contains not printable characters */
    public static byte[] f5122 = null;

    /* JADX INFO: renamed from: ˆˊ, reason: contains not printable characters */
    public static byte[] f5123 = null;

    /* JADX INFO: renamed from: ˆˋ, reason: contains not printable characters */
    public static byte[] f5124 = null;

    /* JADX INFO: renamed from: ˆˎ, reason: contains not printable characters */
    public static byte[] f5125 = null;

    /* JADX INFO: renamed from: ˆˏ, reason: contains not printable characters */
    public static byte[] f5126 = null;

    /* JADX INFO: renamed from: ˆˑ, reason: contains not printable characters */
    public static byte[] f5127 = null;

    /* JADX INFO: renamed from: ˆי, reason: contains not printable characters */
    public static byte[] f5128 = null;

    /* JADX INFO: renamed from: ˆـ, reason: contains not printable characters */
    public static byte[] f5129 = null;

    /* JADX INFO: renamed from: ˆٴ, reason: contains not printable characters */
    public static byte[] f5130 = null;

    /* JADX INFO: renamed from: ˆᐧ, reason: contains not printable characters */
    public static byte[] f5131 = null;

    /* JADX INFO: renamed from: ˆᴵ, reason: contains not printable characters */
    public static byte[] f5132 = null;

    /* JADX INFO: renamed from: ˆᵎ, reason: contains not printable characters */
    public static byte[] f5133 = null;

    /* JADX INFO: renamed from: ˆᵔ, reason: contains not printable characters */
    public static byte[] f5134 = null;

    /* JADX INFO: renamed from: ˆᵢ, reason: contains not printable characters */
    public static byte[] f5135 = null;

    /* JADX INFO: renamed from: ˆⁱ, reason: contains not printable characters */
    public static byte[] f5136 = null;

    /* JADX INFO: renamed from: ˆﹳ, reason: contains not printable characters */
    public static byte[] f5137 = null;

    /* JADX INFO: renamed from: ˆﹶ, reason: contains not printable characters */
    public static byte[] f5138 = null;

    /* JADX INFO: renamed from: ˆﾞ, reason: contains not printable characters */
    public static byte[] f5139 = null;

    /* JADX INFO: renamed from: ˈʻ, reason: contains not printable characters */
    public static byte[] f5141 = null;

    /* JADX INFO: renamed from: ˈʼ, reason: contains not printable characters */
    public static byte[] f5142 = null;

    /* JADX INFO: renamed from: ˈʽ, reason: contains not printable characters */
    public static byte[] f5143 = null;

    /* JADX INFO: renamed from: ˈʾ, reason: contains not printable characters */
    public static byte[] f5144 = null;

    /* JADX INFO: renamed from: ˈʿ, reason: contains not printable characters */
    public static byte[] f5145 = null;

    /* JADX INFO: renamed from: ˈˆ, reason: contains not printable characters */
    public static byte[] f5146 = null;

    /* JADX INFO: renamed from: ˈˉ, reason: contains not printable characters */
    public static byte[] f5148 = null;

    /* JADX INFO: renamed from: ˈˊ, reason: contains not printable characters */
    public static byte[] f5149 = null;

    /* JADX INFO: renamed from: ˈˋ, reason: contains not printable characters */
    public static byte[] f5150 = null;

    /* JADX INFO: renamed from: ˈˎ, reason: contains not printable characters */
    public static byte[] f5151 = null;

    /* JADX INFO: renamed from: ˈˏ, reason: contains not printable characters */
    public static byte[] f5152 = null;

    /* JADX INFO: renamed from: ˈˑ, reason: contains not printable characters */
    public static byte[] f5153 = null;

    /* JADX INFO: renamed from: ˈי, reason: contains not printable characters */
    public static byte[] f5154 = null;

    /* JADX INFO: renamed from: ˈـ, reason: contains not printable characters */
    public static byte[] f5155 = null;

    /* JADX INFO: renamed from: ˈٴ, reason: contains not printable characters */
    public static byte[] f5156 = null;

    /* JADX INFO: renamed from: ˈᐧ, reason: contains not printable characters */
    public static byte[] f5157 = null;

    /* JADX INFO: renamed from: ˈᴵ, reason: contains not printable characters */
    public static byte[] f5158 = null;

    /* JADX INFO: renamed from: ˈᵎ, reason: contains not printable characters */
    public static byte[] f5159 = null;

    /* JADX INFO: renamed from: ˈᵔ, reason: contains not printable characters */
    public static byte[] f5160 = null;

    /* JADX INFO: renamed from: ˈᵢ, reason: contains not printable characters */
    public static byte[] f5161 = null;

    /* JADX INFO: renamed from: ˈⁱ, reason: contains not printable characters */
    public static byte[] f5162 = null;

    /* JADX INFO: renamed from: ˈﹳ, reason: contains not printable characters */
    public static byte[] f5163 = null;

    /* JADX INFO: renamed from: ˈﹶ, reason: contains not printable characters */
    public static byte[] f5164 = null;

    /* JADX INFO: renamed from: ˈﾞ, reason: contains not printable characters */
    public static byte[] f5165 = null;

    /* JADX INFO: renamed from: ˉʻ, reason: contains not printable characters */
    public static byte[] f5167 = null;

    /* JADX INFO: renamed from: ˉʼ, reason: contains not printable characters */
    public static byte[] f5168 = null;

    /* JADX INFO: renamed from: ˉʽ, reason: contains not printable characters */
    public static byte[] f5169 = null;

    /* JADX INFO: renamed from: ˉʾ, reason: contains not printable characters */
    public static byte[] f5170 = null;

    /* JADX INFO: renamed from: ˉʿ, reason: contains not printable characters */
    public static byte[] f5171 = null;

    /* JADX INFO: renamed from: ˉˆ, reason: contains not printable characters */
    public static byte[] f5172 = null;

    /* JADX INFO: renamed from: ˉˈ, reason: contains not printable characters */
    public static byte[] f5173 = null;

    /* JADX INFO: renamed from: ˉˊ, reason: contains not printable characters */
    public static byte[] f5175 = null;

    /* JADX INFO: renamed from: ˉˋ, reason: contains not printable characters */
    public static byte[] f5176 = null;

    /* JADX INFO: renamed from: ˉˎ, reason: contains not printable characters */
    public static byte[] f5177 = null;

    /* JADX INFO: renamed from: ˉˏ, reason: contains not printable characters */
    public static byte[] f5178 = null;

    /* JADX INFO: renamed from: ˉˑ, reason: contains not printable characters */
    public static byte[] f5179 = null;

    /* JADX INFO: renamed from: ˉי, reason: contains not printable characters */
    public static byte[] f5180 = null;

    /* JADX INFO: renamed from: ˉـ, reason: contains not printable characters */
    public static byte[] f5181 = null;

    /* JADX INFO: renamed from: ˉٴ, reason: contains not printable characters */
    public static byte[] f5182 = null;

    /* JADX INFO: renamed from: ˉᐧ, reason: contains not printable characters */
    public static byte[] f5183 = null;

    /* JADX INFO: renamed from: ˉᴵ, reason: contains not printable characters */
    public static byte[] f5184 = null;

    /* JADX INFO: renamed from: ˉᵎ, reason: contains not printable characters */
    public static byte[] f5185 = null;

    /* JADX INFO: renamed from: ˉᵔ, reason: contains not printable characters */
    public static byte[] f5186 = null;

    /* JADX INFO: renamed from: ˉᵢ, reason: contains not printable characters */
    public static byte[] f5187 = null;

    /* JADX INFO: renamed from: ˉⁱ, reason: contains not printable characters */
    public static byte[] f5188 = null;

    /* JADX INFO: renamed from: ˉﹳ, reason: contains not printable characters */
    public static byte[] f5189 = null;

    /* JADX INFO: renamed from: ˉﹶ, reason: contains not printable characters */
    public static byte[] f5190 = null;

    /* JADX INFO: renamed from: ˉﾞ, reason: contains not printable characters */
    public static byte[] f5191 = null;

    /* JADX INFO: renamed from: ˊʻ, reason: contains not printable characters */
    public static byte[] f5193 = null;

    /* JADX INFO: renamed from: ˊʼ, reason: contains not printable characters */
    public static byte[] f5194 = null;

    /* JADX INFO: renamed from: ˊʽ, reason: contains not printable characters */
    public static byte[] f5195 = null;

    /* JADX INFO: renamed from: ˊʾ, reason: contains not printable characters */
    public static byte[] f5196 = null;

    /* JADX INFO: renamed from: ˊʿ, reason: contains not printable characters */
    public static byte[] f5197 = null;

    /* JADX INFO: renamed from: ˊˆ, reason: contains not printable characters */
    public static byte[] f5198 = null;

    /* JADX INFO: renamed from: ˊˈ, reason: contains not printable characters */
    public static byte[] f5199 = null;

    /* JADX INFO: renamed from: ˊˉ, reason: contains not printable characters */
    public static byte[] f5200 = null;

    /* JADX INFO: renamed from: ˊˋ, reason: contains not printable characters */
    public static byte[] f5202 = null;

    /* JADX INFO: renamed from: ˊˎ, reason: contains not printable characters */
    public static byte[] f5203 = null;

    /* JADX INFO: renamed from: ˊˏ, reason: contains not printable characters */
    public static byte[] f5204 = null;

    /* JADX INFO: renamed from: ˊˑ, reason: contains not printable characters */
    public static byte[] f5205 = null;

    /* JADX INFO: renamed from: ˊי, reason: contains not printable characters */
    public static byte[] f5206 = null;

    /* JADX INFO: renamed from: ˊـ, reason: contains not printable characters */
    public static byte[] f5207 = null;

    /* JADX INFO: renamed from: ˊٴ, reason: contains not printable characters */
    public static byte[] f5208 = null;

    /* JADX INFO: renamed from: ˊᐧ, reason: contains not printable characters */
    public static byte[] f5209 = null;

    /* JADX INFO: renamed from: ˊᴵ, reason: contains not printable characters */
    public static byte[] f5210 = null;

    /* JADX INFO: renamed from: ˊᵎ, reason: contains not printable characters */
    public static byte[] f5211 = null;

    /* JADX INFO: renamed from: ˊᵔ, reason: contains not printable characters */
    public static byte[] f5212 = null;

    /* JADX INFO: renamed from: ˊᵢ, reason: contains not printable characters */
    public static byte[] f5213 = null;

    /* JADX INFO: renamed from: ˊⁱ, reason: contains not printable characters */
    public static byte[] f5214 = null;

    /* JADX INFO: renamed from: ˊﹳ, reason: contains not printable characters */
    public static byte[] f5215 = null;

    /* JADX INFO: renamed from: ˊﹶ, reason: contains not printable characters */
    public static byte[] f5216 = null;

    /* JADX INFO: renamed from: ˊﾞ, reason: contains not printable characters */
    public static byte[] f5217 = null;

    /* JADX INFO: renamed from: ˋʻ, reason: contains not printable characters */
    public static byte[] f5219 = null;

    /* JADX INFO: renamed from: ˋʼ, reason: contains not printable characters */
    public static byte[] f5220 = null;

    /* JADX INFO: renamed from: ˋʽ, reason: contains not printable characters */
    public static byte[] f5221 = null;

    /* JADX INFO: renamed from: ˋʾ, reason: contains not printable characters */
    public static byte[] f5222 = null;

    /* JADX INFO: renamed from: ˋʿ, reason: contains not printable characters */
    public static byte[] f5223 = null;

    /* JADX INFO: renamed from: ˋˆ, reason: contains not printable characters */
    public static byte[] f5224 = null;

    /* JADX INFO: renamed from: ˋˈ, reason: contains not printable characters */
    public static byte[] f5225 = null;

    /* JADX INFO: renamed from: ˋˉ, reason: contains not printable characters */
    public static byte[] f5226 = null;

    /* JADX INFO: renamed from: ˋˊ, reason: contains not printable characters */
    public static byte[] f5227 = null;

    /* JADX INFO: renamed from: ˋˎ, reason: contains not printable characters */
    public static byte[] f5229 = null;

    /* JADX INFO: renamed from: ˋˏ, reason: contains not printable characters */
    public static byte[] f5230 = null;

    /* JADX INFO: renamed from: ˋˑ, reason: contains not printable characters */
    public static byte[] f5231 = null;

    /* JADX INFO: renamed from: ˋי, reason: contains not printable characters */
    public static byte[] f5232 = null;

    /* JADX INFO: renamed from: ˋـ, reason: contains not printable characters */
    public static byte[] f5233 = null;

    /* JADX INFO: renamed from: ˋٴ, reason: contains not printable characters */
    public static byte[] f5234 = null;

    /* JADX INFO: renamed from: ˋᐧ, reason: contains not printable characters */
    public static byte[] f5235 = null;

    /* JADX INFO: renamed from: ˋᴵ, reason: contains not printable characters */
    public static byte[] f5236 = null;

    /* JADX INFO: renamed from: ˋᵎ, reason: contains not printable characters */
    public static byte[] f5237 = null;

    /* JADX INFO: renamed from: ˋᵔ, reason: contains not printable characters */
    public static byte[] f5238 = null;

    /* JADX INFO: renamed from: ˋᵢ, reason: contains not printable characters */
    public static byte[] f5239 = null;

    /* JADX INFO: renamed from: ˋⁱ, reason: contains not printable characters */
    public static byte[] f5240 = null;

    /* JADX INFO: renamed from: ˋﹳ, reason: contains not printable characters */
    public static byte[] f5241 = null;

    /* JADX INFO: renamed from: ˋﹶ, reason: contains not printable characters */
    public static byte[] f5242 = null;

    /* JADX INFO: renamed from: ˋﾞ, reason: contains not printable characters */
    public static byte[] f5243 = null;

    /* JADX INFO: renamed from: ˎʻ, reason: contains not printable characters */
    public static byte[] f5245 = null;

    /* JADX INFO: renamed from: ˎʼ, reason: contains not printable characters */
    public static byte[] f5246 = null;

    /* JADX INFO: renamed from: ˎʽ, reason: contains not printable characters */
    public static byte[] f5247 = null;

    /* JADX INFO: renamed from: ˎʾ, reason: contains not printable characters */
    public static byte[] f5248 = null;

    /* JADX INFO: renamed from: ˎʿ, reason: contains not printable characters */
    public static byte[] f5249 = null;

    /* JADX INFO: renamed from: ˎˆ, reason: contains not printable characters */
    public static byte[] f5250 = null;

    /* JADX INFO: renamed from: ˎˈ, reason: contains not printable characters */
    public static byte[] f5251 = null;

    /* JADX INFO: renamed from: ˎˉ, reason: contains not printable characters */
    public static byte[] f5252 = null;

    /* JADX INFO: renamed from: ˎˊ, reason: contains not printable characters */
    public static byte[] f5253 = null;

    /* JADX INFO: renamed from: ˎˋ, reason: contains not printable characters */
    public static byte[] f5254 = null;

    /* JADX INFO: renamed from: ˎˏ, reason: contains not printable characters */
    public static byte[] f5256 = null;

    /* JADX INFO: renamed from: ˎˑ, reason: contains not printable characters */
    public static byte[] f5257 = null;

    /* JADX INFO: renamed from: ˎי, reason: contains not printable characters */
    public static byte[] f5258 = null;

    /* JADX INFO: renamed from: ˎـ, reason: contains not printable characters */
    public static byte[] f5259 = null;

    /* JADX INFO: renamed from: ˎٴ, reason: contains not printable characters */
    public static byte[] f5260 = null;

    /* JADX INFO: renamed from: ˎᐧ, reason: contains not printable characters */
    public static byte[] f5261 = null;

    /* JADX INFO: renamed from: ˎᴵ, reason: contains not printable characters */
    public static byte[] f5262 = null;

    /* JADX INFO: renamed from: ˎᵎ, reason: contains not printable characters */
    public static byte[] f5263 = null;

    /* JADX INFO: renamed from: ˎᵔ, reason: contains not printable characters */
    public static byte[] f5264 = null;

    /* JADX INFO: renamed from: ˎᵢ, reason: contains not printable characters */
    public static byte[] f5265 = null;

    /* JADX INFO: renamed from: ˎⁱ, reason: contains not printable characters */
    public static byte[] f5266 = null;

    /* JADX INFO: renamed from: ˎﹳ, reason: contains not printable characters */
    public static byte[] f5267 = null;

    /* JADX INFO: renamed from: ˎﹶ, reason: contains not printable characters */
    public static byte[] f5268 = null;

    /* JADX INFO: renamed from: ˎﾞ, reason: contains not printable characters */
    public static byte[] f5269 = null;

    /* JADX INFO: renamed from: ˏʻ, reason: contains not printable characters */
    public static byte[] f5271 = null;

    /* JADX INFO: renamed from: ˏʼ, reason: contains not printable characters */
    public static byte[] f5272 = null;

    /* JADX INFO: renamed from: ˏʽ, reason: contains not printable characters */
    public static byte[] f5273 = null;

    /* JADX INFO: renamed from: ˏʾ, reason: contains not printable characters */
    public static byte[] f5274 = null;

    /* JADX INFO: renamed from: ˏʿ, reason: contains not printable characters */
    public static byte[] f5275 = null;

    /* JADX INFO: renamed from: ˏˆ, reason: contains not printable characters */
    public static byte[] f5276 = null;

    /* JADX INFO: renamed from: ˏˈ, reason: contains not printable characters */
    public static byte[] f5277 = null;

    /* JADX INFO: renamed from: ˏˉ, reason: contains not printable characters */
    public static byte[] f5278 = null;

    /* JADX INFO: renamed from: ˏˊ, reason: contains not printable characters */
    public static byte[] f5279 = null;

    /* JADX INFO: renamed from: ˏˋ, reason: contains not printable characters */
    public static byte[] f5280 = null;

    /* JADX INFO: renamed from: ˏˎ, reason: contains not printable characters */
    public static byte[] f5281 = null;

    /* JADX INFO: renamed from: ˏˑ, reason: contains not printable characters */
    public static byte[] f5283 = null;

    /* JADX INFO: renamed from: ˏי, reason: contains not printable characters */
    public static byte[] f5284 = null;

    /* JADX INFO: renamed from: ˏـ, reason: contains not printable characters */
    public static byte[] f5285 = null;

    /* JADX INFO: renamed from: ˏٴ, reason: contains not printable characters */
    public static byte[] f5286 = null;

    /* JADX INFO: renamed from: ˏᐧ, reason: contains not printable characters */
    public static byte[] f5287 = null;

    /* JADX INFO: renamed from: ˏᴵ, reason: contains not printable characters */
    public static byte[] f5288 = null;

    /* JADX INFO: renamed from: ˏᵎ, reason: contains not printable characters */
    public static byte[] f5289 = null;

    /* JADX INFO: renamed from: ˏᵔ, reason: contains not printable characters */
    public static byte[] f5290 = null;

    /* JADX INFO: renamed from: ˏᵢ, reason: contains not printable characters */
    public static byte[] f5291 = null;

    /* JADX INFO: renamed from: ˏⁱ, reason: contains not printable characters */
    public static byte[] f5292 = null;

    /* JADX INFO: renamed from: ˏﹳ, reason: contains not printable characters */
    public static byte[] f5293 = null;

    /* JADX INFO: renamed from: ˏﹶ, reason: contains not printable characters */
    public static byte[] f5294 = null;

    /* JADX INFO: renamed from: ˏﾞ, reason: contains not printable characters */
    public static byte[] f5295 = null;

    /* JADX INFO: renamed from: ˑʻ, reason: contains not printable characters */
    public static byte[] f5297 = null;

    /* JADX INFO: renamed from: ˑʼ, reason: contains not printable characters */
    public static boolean f5298 = false;

    /* JADX INFO: renamed from: ˑʽ, reason: contains not printable characters */
    public static boolean f5299 = false;

    /* JADX INFO: renamed from: ˑʾ, reason: contains not printable characters */
    public static boolean f5300 = false;

    /* JADX INFO: renamed from: ˑʿ, reason: contains not printable characters */
    public static boolean f5301 = false;

    /* JADX INFO: renamed from: ˑˆ, reason: contains not printable characters */
    public static boolean f5302 = false;

    /* JADX INFO: renamed from: ˑˈ, reason: contains not printable characters */
    public static boolean f5303 = false;

    /* JADX INFO: renamed from: ˑˉ, reason: contains not printable characters */
    public static C2725[] f5304 = null;

    /* JADX INFO: renamed from: ˑˊ, reason: contains not printable characters */
    public static File f5305 = null;

    /* JADX INFO: renamed from: ˑˋ, reason: contains not printable characters */
    public static boolean f5306 = false;

    /* JADX INFO: renamed from: ˑˎ, reason: contains not printable characters */
    public static boolean f5307 = false;

    /* JADX INFO: renamed from: ˑˏ, reason: contains not printable characters */
    public static boolean f5308 = false;

    /* JADX INFO: renamed from: javaroot.utils.ˆˆ$ʻ, reason: contains not printable characters */
    class C1696 extends ArrayList<String> {
        C1696() {
            add("boolean android.content.pm.PackageParser$SigningDetails.checkCapability(android.content.pm.PackageParser$SigningDetails, int)");
            add("boolean android.content.pm.SigningDetails.checkCapability(android.content.pm.SigningDetails, int)");
            add("int android.util.apk.ApkSignatureVerifier.getMinimumSignatureSchemeVersionForTargetSdk(int)");
        }
    }

    /* JADX INFO: renamed from: javaroot.utils.ˆˆ$ʼ, reason: contains not printable characters */
    class C1697 extends ArrayList<C1691> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f5334;

        C1697(ArrayList arrayList) {
            this.f5334 = arrayList;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2604.C2608 c2608 = (C2604.C2608) it.next();
                if (c2608.f7086.equals("boolean android.content.pm.SigningDetails.checkCapability(android.content.pm.SigningDetails, int)")) {
                    add(new C1691("Landroid/content/pm/SigningDetails;", "checkCapability", "Landroid/content/pm/SigningDetails;, I", "Z", "12 10 0F 00"));
                }
                if (c2608.f7086.equals("int android.util.apk.ApkSignatureVerifier.getMinimumSignatureSchemeVersionForTargetSdk(int)")) {
                    add(new C1691("int android.util.apk.ApkSignatureVerifier.getMinimumSignatureSchemeVersionForTargetSdk(int)", "12 10 0F 00"));
                }
            }
        }
    }

    /* JADX INFO: renamed from: javaroot.utils.ˆˆ$ʽ, reason: contains not printable characters */
    class C1698 extends ArrayList<String> {
        C1698() {
            add("boolean java.security.Signature.verify(byte[])");
            add("boolean java.security.Signature.verify(byte[], int, int)");
        }
    }

    /* JADX INFO: renamed from: javaroot.utils.ˆˆ$ʾ, reason: contains not printable characters */
    class C1699 {
        C1699() {
        }
    }

    /* JADX INFO: renamed from: javaroot.utils.ˆˆ$ʿ, reason: contains not printable characters */
    class C1700 extends ArrayList<File> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ File f5335;

        C1700(File file) {
            this.f5335 = file;
            add(file);
        }
    }

    /* JADX INFO: renamed from: javaroot.utils.ˆˆ$ˆ, reason: contains not printable characters */
    class C1701 extends ArrayList<File> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ File f5336;

        C1701(File file) {
            this.f5336 = file;
            add(file);
        }
    }

    /* JADX INFO: renamed from: javaroot.utils.ˆˆ$ˈ, reason: contains not printable characters */
    class C1702 extends ArrayList<File> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ File f5337;

        C1702(File file) {
            this.f5337 = file;
            add(file);
        }
    }

    /* JADX INFO: renamed from: javaroot.utils.ˆˆ$ˉ, reason: contains not printable characters */
    class C1703 extends ArrayList<String> {
        C1703() {
            add("boolean com.android.org.conscrypt.OpenSSLSignature.engineVerify(byte[])");
        }
    }

    /* JADX INFO: renamed from: javaroot.utils.ˆˆ$ˊ, reason: contains not printable characters */
    class C1704 extends ArrayList<String> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f5338;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean f5339;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean f5340;

        C1704(boolean z, boolean z2, boolean z3) {
            this.f5338 = z;
            this.f5339 = z2;
            this.f5340 = z3;
            if (z) {
                add("boolean java.security.MessageDigest.isEqual(byte[], byte[])");
            }
            if (z2 || !z3) {
                return;
            }
            add("boolean com.android.org.conscrypt.OpenSSLSignature.engineVerify(byte[])");
        }
    }

    /* JADX INFO: renamed from: javaroot.utils.ˆˆ$ˋ, reason: contains not printable characters */
    class C1705 extends ArrayList<String> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f5341;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean f5342;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean f5343;

        C1705(boolean z, boolean z2, boolean z3) {
            this.f5341 = z;
            this.f5342 = z2;
            this.f5343 = z3;
            if (z) {
                add("boolean java.security.MessageDigest.isEqual(byte[], byte[])");
            }
            if (z2 || !z3) {
                return;
            }
            add("boolean com.android.org.conscrypt.OpenSSLSignature.engineVerify(byte[])");
        }
    }

    /* JADX INFO: renamed from: javaroot.utils.ˆˆ$ˎ, reason: contains not printable characters */
    class C1706 extends ArrayList<String> {
        C1706() {
            if (C3069.f9284 < 33 || C1695.f5307) {
                add("int com.android.server.pm.PackageManagerServiceUtils.compareSignatures(android.content.pm.Signature[], android.content.pm.Signature[])");
                add("int com.android.server.pm.PackageManagerService.compareSignatures(android.content.pm.Signature[], android.content.pm.Signature[])");
            }
            add("boolean com.android.server.pm.PackageManagerServiceUtils.verifySignatures(com.android.server.pm.PackageSetting, com.android.server.pm.SharedUserSetting, com.android.server.pm.PackageSetting, android.content.pm.SigningDetails, boolean, boolean, boolean)");
            add("boolean com.android.server.pm.PackageManagerServiceUtils.verifySignatures(com.android.server.pm.PackageSetting, com.android.server.pm.PackageSetting, android.content.pm.PackageParser$SigningDetails, boolean, boolean, boolean)");
            add("void com.android.server.pm.PackageManagerServiceUtils.checkDowngrade(com.android.server.pm.parsing.pkg.AndroidPackage, android.content.pm.PackageInfoLite)");
            add("void com.android.server.pm.PackageManagerServiceUtils.checkDowngrade(com.android.server.pm.pkg.AndroidPackage, android.content.pm.PackageInfoLite)");
            add("boolean com.android.server.pm.InstallPackageHelper.doesSignatureMatchForPermissions(java.lang.String, com.android.server.pm.parsing.pkg.ParsedPackage, int)");
            add("boolean com.android.server.pm.PackageManagerServiceUtils.isDowngradePermitted(int, boolean)");
            add("void com.android.server.pm.PackageManagerService.checkDowngrade(android.content.pm.PackageParser$Package, android.content.pm.PackageInfoLite)");
            add("void com.android.server.pm.PackageManagerService.checkDowngrade(com.android.server.pm.parsing.pkg.AndroidPackage, android.content.pm.PackageInfoLite)");
            add("void com.android.server.pm.ScanPackageUtils.assertMinSignatureSchemeIsValid(com.android.server.pm.parsing.pkg.AndroidPackage, int)");
            add("void com.android.server.pm.ScanPackageUtils.assertMinSignatureSchemeIsValid(com.android.server.pm.pkg.AndroidPackage, int)");
            add("android.content.pm.PackageParser$Package com.android.server.pm.PackageManagerService.scanPackageDirtyLI(android.content.pm.PackageParser$Package, int, int, long, android.os.UserHandle)");
        }
    }

    /* JADX INFO: renamed from: javaroot.utils.ˆˆ$ˏ, reason: contains not printable characters */
    class C1707 extends ArrayList<C1691> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f5344;

        C1707(ArrayList arrayList) {
            this.f5344 = arrayList;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2604.C2608 c2608 = (C2604.C2608) it.next();
                C3069.m8102("check:" + c2608.f7086);
                if (c2608.f7086.equals("boolean com.android.server.pm.PackageManagerServiceUtils.verifySignatures(com.android.server.pm.PackageSetting, com.android.server.pm.SharedUserSetting, com.android.server.pm.PackageSetting, android.content.pm.SigningDetails, boolean, boolean, boolean)")) {
                    C3069.m8102("add func for calsses dex patch:" + c2608.f7086);
                    add(new C1691("boolean com.android.server.pm.PackageManagerServiceUtils.verifySignatures(com.android.server.pm.PackageSetting, com.android.server.pm.SharedUserSetting, com.android.server.pm.PackageSetting, android.content.pm.SigningDetails, boolean, boolean, boolean)", "12 00 0F 00"));
                }
                if (c2608.f7086.equals("boolean com.android.server.pm.PackageManagerServiceUtils.verifySignatures(com.android.server.pm.PackageSetting, com.android.server.pm.PackageSetting, android.content.pm.PackageParser$SigningDetails, boolean, boolean, boolean)")) {
                    C3069.m8102("add func for calsses dex patch:" + c2608.f7086);
                    add(new C1691("boolean com.android.server.pm.PackageManagerServiceUtils.verifySignatures(com.android.server.pm.PackageSetting, com.android.server.pm.PackageSetting, android.content.pm.PackageParser$SigningDetails, boolean, boolean, boolean)", "12 00 0F 00"));
                }
                if (c2608.f7086.equals("void com.android.server.pm.ScanPackageUtils.assertMinSignatureSchemeIsValid(com.android.server.pm.parsing.pkg.AndroidPackage, int)")) {
                    C3069.m8102("add func for calsses dex patch:" + c2608.f7086);
                    add(new C1691("void com.android.server.pm.ScanPackageUtils.assertMinSignatureSchemeIsValid(com.android.server.pm.parsing.pkg.AndroidPackage, int)", "00 00 0E 00"));
                }
                if (c2608.f7086.equals("void com.android.server.pm.ScanPackageUtils.assertMinSignatureSchemeIsValid(com.android.server.pm.pkg.AndroidPackage, int)")) {
                    C3069.m8102("add func for calsses dex patch:" + c2608.f7086);
                    add(new C1691("void com.android.server.pm.ScanPackageUtils.assertMinSignatureSchemeIsValid(com.android.server.pm.pkg.AndroidPackage, int)", "00 00 0E 00"));
                }
                if (c2608.f7086.equals("boolean com.android.server.pm.InstallPackageHelper.doesSignatureMatchForPermissions(java.lang.String, com.android.server.pm.parsing.pkg.ParsedPackage, int)")) {
                    C3069.m8102("add func for calsses dex patch:" + c2608.f7086);
                    add(new C1691("boolean com.android.server.pm.InstallPackageHelper.doesSignatureMatchForPermissions(java.lang.String, com.android.server.pm.parsing.pkg.ParsedPackage, int)", "12 10 0F 00"));
                }
                if (c2608.f7086.equals("boolean com.android.server.pm.InstallPackageHelper.doesSignatureMatchForPermissions(java.lang.String, com.android.internal.pm.parsing.pkg.ParsedPackage, int)")) {
                    C3069.m8102("add func for calsses dex patch:" + c2608.f7086);
                    add(new C1691("boolean com.android.server.pm.InstallPackageHelper.doesSignatureMatchForPermissions(java.lang.String, com.android.internal.pm.parsing.pkg.ParsedPackage, int)", "12 10 0F 00"));
                }
                if (c2608.f7086.equals("void com.android.server.pm.PackageManagerServiceUtils.checkDowngrade(com.android.server.pm.pkg.AndroidPackage, android.content.pm.PackageInfoLite)")) {
                    C3069.m8102("add func for calsses dex patch:" + c2608.f7086);
                    add(new C1691("Lcom/android/server/pm/PackageManagerServiceUtils;", "checkDowngrade", "Lcom/android/server/pm/pkg/AndroidPackage;, Landroid/content/pm/PackageInfoLite;", "V", "12 10 0F 00"));
                }
                if (c2608.f7086.equals("void com.android.server.pm.PackageManagerServiceUtils.checkDowngrade(com.android.server.pm.parsing.pkg.AndroidPackage, android.content.pm.PackageInfoLite)")) {
                    C3069.m8102("add func for calsses dex patch:" + c2608.f7086);
                    add(new C1691("Lcom/android/server/pm/PackageManagerServiceUtils;", "checkDowngrade", "Lcom/android/server/pm/parsing/pkg/AndroidPackage;, Landroid/content/pm/PackageInfoLite;", "V", "12 10 0F 00"));
                }
                if (c2608.f7086.equals("void com.android.server.pm.PackageManagerService.checkDowngrade(com.android.server.pm.parsing.pkg.AndroidPackage, android.content.pm.PackageInfoLite)")) {
                    C3069.m8102("add func for calsses dex patch:" + c2608.f7086);
                    add(new C1691("Lcom/android/server/pm/PackageManagerService;", "checkDowngrade", "Lcom/android/server/pm/parsing/pkg/AndroidPackage;, Landroid/content/pm/PackageInfoLite;", "V", "12 10 0F 00"));
                }
                if (c2608.f7086.equals("void com.android.server.pm.PackageManagerService.checkDowngrade(android.content.pm.PackageParser$Package, android.content.pm.PackageInfoLite)")) {
                    C3069.m8102("add func for calsses dex patch:" + c2608.f7086);
                    add(new C1691("Lcom/android/server/pm/PackageManagerService;", "checkDowngrade", "Landroid/content/pm/PackageParser$Package;, Landroid/content/pm/PackageInfoLite;", "V", "12 10 0F 00"));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c0 A[PHI: r2 r3 r5 r25 r26 r27
  0x01c0: PHI (r2v104 java.lang.CharSequence) = (r2v3 java.lang.CharSequence), (r2v111 java.lang.CharSequence) binds: [B:107:0x01e0, B:98:0x01bd] A[DONT_GENERATE, DONT_INLINE]
  0x01c0: PHI (r3v211 java.lang.CharSequence) = (r3v7 java.lang.CharSequence), (r3v212 java.lang.CharSequence) binds: [B:107:0x01e0, B:98:0x01bd] A[DONT_GENERATE, DONT_INLINE]
  0x01c0: PHI (r5v176 java.lang.CharSequence) = (r5v6 java.lang.CharSequence), (r5v197 java.lang.CharSequence) binds: [B:107:0x01e0, B:98:0x01bd] A[DONT_GENERATE, DONT_INLINE]
  0x01c0: PHI (r25v14 java.lang.CharSequence) = (r25v6 java.lang.CharSequence), (r25v15 java.lang.CharSequence) binds: [B:107:0x01e0, B:98:0x01bd] A[DONT_GENERATE, DONT_INLINE]
  0x01c0: PHI (r26v23 java.lang.Object) = (r26v7 java.lang.Object), (r26v25 java.lang.Object) binds: [B:107:0x01e0, B:98:0x01bd] A[DONT_GENERATE, DONT_INLINE]
  0x01c0: PHI (r27v38 java.lang.String) = (r27v6 java.lang.String), (r27v39 java.lang.String) binds: [B:107:0x01e0, B:98:0x01bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:1149:0x1556 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0277 A[PHI: r5
  0x0277: PHI (r5v173 java.lang.CharSequence) = (r5v9 java.lang.CharSequence), (r5v175 java.lang.CharSequence) binds: [B:150:0x027d, B:145:0x0274] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x07cf A[PHI: r2 r3 r4
  0x07cf: PHI (r2v95 boolean) = (r2v29 boolean), (r2v99 boolean), (r2v99 boolean) binds: [B:303:0x071d, B:344:0x07c6, B:342:0x07ba] A[DONT_GENERATE, DONT_INLINE]
  0x07cf: PHI (r3v138 boolean) = (r3v137 boolean), (r3v154 boolean), (r3v154 boolean) binds: [B:303:0x071d, B:344:0x07c6, B:342:0x07ba] A[DONT_GENERATE, DONT_INLINE]
  0x07cf: PHI (r4v114 boolean) = (r4v10 boolean), (r4v118 boolean), (r4v118 boolean) binds: [B:303:0x071d, B:344:0x07c6, B:342:0x07ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x081a  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0853  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x091a  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0972  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0998  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x09f8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x0f7a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:747:0x1076 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:748:0x1078  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x1080  */
    /* JADX WARN: Removed duplicated region for block: B:753:0x1091  */
    /* JADX WARN: Removed duplicated region for block: B:756:0x10a6  */
    /* JADX WARN: Removed duplicated region for block: B:843:0x11e9  */
    /* JADX WARN: Removed duplicated region for block: B:944:0x1541 A[Catch: Exception -> 0x1216, TryCatch #26 {Exception -> 0x1216, blocks: (B:844:0x11ec, B:846:0x11f0, B:848:0x120a, B:850:0x1212, B:853:0x121a, B:855:0x1220, B:857:0x1235, B:859:0x123d, B:861:0x1243, B:862:0x1246, B:863:0x124b, B:865:0x1251, B:867:0x1266, B:869:0x1280, B:871:0x12cb, B:873:0x12cf, B:874:0x12e8, B:876:0x12f0, B:879:0x12fb, B:881:0x1319, B:909:0x13cf, B:942:0x1531, B:944:0x1541, B:946:0x1549, B:911:0x13e9, B:913:0x1409, B:914:0x1424, B:916:0x142a, B:917:0x143d, B:933:0x14e2, B:934:0x14f3, B:935:0x14ff, B:937:0x1505, B:938:0x150f, B:950:0x156a, B:951:0x156e, B:953:0x1574, B:955:0x158a, B:957:0x159d, B:959:0x15b3, B:960:0x15b6, B:962:0x15d1, B:963:0x15d9, B:966:0x1618, B:967:0x162c, B:969:0x1632, B:970:0x163c, B:971:0x1640, B:973:0x1646, B:975:0x1656, B:977:0x166c, B:979:0x1672, B:980:0x167d, B:982:0x169a, B:985:0x16a4, B:987:0x16aa, B:989:0x16ba, B:991:0x16c0, B:918:0x1458, B:920:0x146f, B:921:0x1483, B:923:0x1489, B:926:0x1496, B:927:0x149b, B:928:0x14a7, B:930:0x14ad, B:931:0x14b7), top: B:1052:0x11ec, inners: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:964:0x1613  */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v204 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void main(java.lang.String[] r50) {
        /*
            Method dump skipped, instruction units count: 5865
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javaroot.utils.C1695.main(java.lang.String[]):void");
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static boolean m5478(int i, byte b, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, boolean z) {
        if (bArr != null && b == bArr[0] && z) {
            try {
                f5140.position((bArr.length - 1) + i);
                if (!f5140.hasRemaining()) {
                    f5140.position(i);
                } else if (f5140.get() == bArr[bArr.length - 1] || bArr2[bArr.length - 1] == 1) {
                    if (bArr4[0] == 0) {
                        bArr3[0] = b;
                    }
                    f5140.position(i + 1);
                    byte b2 = f5140.get();
                    int i2 = 1;
                    while (true) {
                        if (b2 != bArr[i2] && bArr2[i2] != 1) {
                            f5140.position(i);
                            break;
                        }
                        if (bArr4[i2] == 0) {
                            bArr3[i2] = b2;
                        }
                        if (bArr4[i2] == 3) {
                            bArr3[i2] = (byte) (b2 & RegisterType.DOUBLE_HI);
                        }
                        if (bArr4[i2] == 2) {
                            int i3 = b2 & RegisterType.DOUBLE_HI;
                            bArr3[i2] = (byte) (i3 + (i3 * 16));
                        }
                        if (bArr4[i2] == 20) {
                            bArr3[i2] = (byte) (b2 & RegisterType.DOUBLE_HI);
                        }
                        if (bArr4[i2] == 21) {
                            bArr3[i2] = (byte) ((b2 & RegisterType.DOUBLE_HI) + 16);
                        }
                        i2++;
                        if (i2 == bArr.length) {
                            f5140.position(i);
                            f5140.put(bArr3);
                            f5140.force();
                            return true;
                        }
                        b2 = f5140.get();
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02e5 A[Catch: all -> 0x0137, Exception -> 0x013b, TRY_ENTER, TryCatch #3 {Exception -> 0x013b, blocks: (B:30:0x011b, B:32:0x011f, B:37:0x013e, B:39:0x0142, B:40:0x0147, B:45:0x0164, B:47:0x0168, B:48:0x017f, B:50:0x0183, B:51:0x0188, B:55:0x01a6, B:57:0x01aa, B:58:0x01c1, B:60:0x01c5, B:61:0x01ca, B:65:0x01e5, B:67:0x01e9, B:68:0x0200, B:70:0x0204, B:71:0x0209, B:75:0x0224, B:77:0x0228, B:78:0x023f, B:80:0x0243, B:81:0x0248, B:85:0x0263, B:87:0x0267, B:88:0x027e, B:90:0x0282, B:91:0x0287, B:96:0x02a4, B:98:0x02a8, B:99:0x02bf, B:101:0x02c3, B:102:0x02c8, B:108:0x02e5, B:110:0x02e9, B:111:0x0300, B:113:0x0304, B:114:0x0309, B:118:0x0320, B:120:0x0324, B:121:0x033b, B:123:0x033f, B:124:0x0344, B:130:0x0361, B:132:0x0365, B:133:0x037c, B:135:0x0380, B:136:0x0385), top: B:239:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0320 A[Catch: all -> 0x0137, Exception -> 0x013b, TRY_ENTER, TryCatch #3 {Exception -> 0x013b, blocks: (B:30:0x011b, B:32:0x011f, B:37:0x013e, B:39:0x0142, B:40:0x0147, B:45:0x0164, B:47:0x0168, B:48:0x017f, B:50:0x0183, B:51:0x0188, B:55:0x01a6, B:57:0x01aa, B:58:0x01c1, B:60:0x01c5, B:61:0x01ca, B:65:0x01e5, B:67:0x01e9, B:68:0x0200, B:70:0x0204, B:71:0x0209, B:75:0x0224, B:77:0x0228, B:78:0x023f, B:80:0x0243, B:81:0x0248, B:85:0x0263, B:87:0x0267, B:88:0x027e, B:90:0x0282, B:91:0x0287, B:96:0x02a4, B:98:0x02a8, B:99:0x02bf, B:101:0x02c3, B:102:0x02c8, B:108:0x02e5, B:110:0x02e9, B:111:0x0300, B:113:0x0304, B:114:0x0309, B:118:0x0320, B:120:0x0324, B:121:0x033b, B:123:0x033f, B:124:0x0344, B:130:0x0361, B:132:0x0365, B:133:0x037c, B:135:0x0380, B:136:0x0385), top: B:239:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0361 A[Catch: all -> 0x0137, Exception -> 0x013b, TRY_ENTER, TryCatch #3 {Exception -> 0x013b, blocks: (B:30:0x011b, B:32:0x011f, B:37:0x013e, B:39:0x0142, B:40:0x0147, B:45:0x0164, B:47:0x0168, B:48:0x017f, B:50:0x0183, B:51:0x0188, B:55:0x01a6, B:57:0x01aa, B:58:0x01c1, B:60:0x01c5, B:61:0x01ca, B:65:0x01e5, B:67:0x01e9, B:68:0x0200, B:70:0x0204, B:71:0x0209, B:75:0x0224, B:77:0x0228, B:78:0x023f, B:80:0x0243, B:81:0x0248, B:85:0x0263, B:87:0x0267, B:88:0x027e, B:90:0x0282, B:91:0x0287, B:96:0x02a4, B:98:0x02a8, B:99:0x02bf, B:101:0x02c3, B:102:0x02c8, B:108:0x02e5, B:110:0x02e9, B:111:0x0300, B:113:0x0304, B:114:0x0309, B:118:0x0320, B:120:0x0324, B:121:0x033b, B:123:0x033f, B:124:0x0344, B:130:0x0361, B:132:0x0365, B:133:0x037c, B:135:0x0380, B:136:0x0385), top: B:239:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x039f A[Catch: all -> 0x0137, Exception -> 0x03bb, TryCatch #2 {Exception -> 0x03bb, blocks: (B:140:0x0399, B:142:0x039f, B:144:0x03a3, B:147:0x03bf, B:149:0x03c3, B:150:0x03c8, B:151:0x03cc, B:153:0x03df, B:155:0x03e3, B:156:0x03fa, B:158:0x03fe, B:159:0x0403, B:160:0x0407, B:162:0x041a, B:164:0x041e, B:165:0x0435, B:167:0x0439, B:168:0x043e, B:169:0x0442, B:171:0x0455, B:173:0x0459, B:174:0x0470, B:176:0x0474, B:177:0x0479, B:178:0x047d, B:180:0x0490, B:182:0x0494, B:183:0x04ab, B:185:0x04af, B:186:0x04b4, B:187:0x04b8, B:189:0x04cb, B:191:0x04cf, B:192:0x04e6, B:194:0x04ea, B:195:0x04ef, B:218:0x051e), top: B:237:0x0399 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03df A[Catch: all -> 0x0137, Exception -> 0x03bb, TryCatch #2 {Exception -> 0x03bb, blocks: (B:140:0x0399, B:142:0x039f, B:144:0x03a3, B:147:0x03bf, B:149:0x03c3, B:150:0x03c8, B:151:0x03cc, B:153:0x03df, B:155:0x03e3, B:156:0x03fa, B:158:0x03fe, B:159:0x0403, B:160:0x0407, B:162:0x041a, B:164:0x041e, B:165:0x0435, B:167:0x0439, B:168:0x043e, B:169:0x0442, B:171:0x0455, B:173:0x0459, B:174:0x0470, B:176:0x0474, B:177:0x0479, B:178:0x047d, B:180:0x0490, B:182:0x0494, B:183:0x04ab, B:185:0x04af, B:186:0x04b4, B:187:0x04b8, B:189:0x04cb, B:191:0x04cf, B:192:0x04e6, B:194:0x04ea, B:195:0x04ef, B:218:0x051e), top: B:237:0x0399 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x041a A[Catch: all -> 0x0137, Exception -> 0x03bb, TryCatch #2 {Exception -> 0x03bb, blocks: (B:140:0x0399, B:142:0x039f, B:144:0x03a3, B:147:0x03bf, B:149:0x03c3, B:150:0x03c8, B:151:0x03cc, B:153:0x03df, B:155:0x03e3, B:156:0x03fa, B:158:0x03fe, B:159:0x0403, B:160:0x0407, B:162:0x041a, B:164:0x041e, B:165:0x0435, B:167:0x0439, B:168:0x043e, B:169:0x0442, B:171:0x0455, B:173:0x0459, B:174:0x0470, B:176:0x0474, B:177:0x0479, B:178:0x047d, B:180:0x0490, B:182:0x0494, B:183:0x04ab, B:185:0x04af, B:186:0x04b4, B:187:0x04b8, B:189:0x04cb, B:191:0x04cf, B:192:0x04e6, B:194:0x04ea, B:195:0x04ef, B:218:0x051e), top: B:237:0x0399 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0455 A[Catch: all -> 0x0137, Exception -> 0x03bb, TryCatch #2 {Exception -> 0x03bb, blocks: (B:140:0x0399, B:142:0x039f, B:144:0x03a3, B:147:0x03bf, B:149:0x03c3, B:150:0x03c8, B:151:0x03cc, B:153:0x03df, B:155:0x03e3, B:156:0x03fa, B:158:0x03fe, B:159:0x0403, B:160:0x0407, B:162:0x041a, B:164:0x041e, B:165:0x0435, B:167:0x0439, B:168:0x043e, B:169:0x0442, B:171:0x0455, B:173:0x0459, B:174:0x0470, B:176:0x0474, B:177:0x0479, B:178:0x047d, B:180:0x0490, B:182:0x0494, B:183:0x04ab, B:185:0x04af, B:186:0x04b4, B:187:0x04b8, B:189:0x04cb, B:191:0x04cf, B:192:0x04e6, B:194:0x04ea, B:195:0x04ef, B:218:0x051e), top: B:237:0x0399 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0490 A[Catch: all -> 0x0137, Exception -> 0x03bb, TryCatch #2 {Exception -> 0x03bb, blocks: (B:140:0x0399, B:142:0x039f, B:144:0x03a3, B:147:0x03bf, B:149:0x03c3, B:150:0x03c8, B:151:0x03cc, B:153:0x03df, B:155:0x03e3, B:156:0x03fa, B:158:0x03fe, B:159:0x0403, B:160:0x0407, B:162:0x041a, B:164:0x041e, B:165:0x0435, B:167:0x0439, B:168:0x043e, B:169:0x0442, B:171:0x0455, B:173:0x0459, B:174:0x0470, B:176:0x0474, B:177:0x0479, B:178:0x047d, B:180:0x0490, B:182:0x0494, B:183:0x04ab, B:185:0x04af, B:186:0x04b4, B:187:0x04b8, B:189:0x04cb, B:191:0x04cf, B:192:0x04e6, B:194:0x04ea, B:195:0x04ef, B:218:0x051e), top: B:237:0x0399 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04cb A[Catch: all -> 0x0137, Exception -> 0x03bb, TryCatch #2 {Exception -> 0x03bb, blocks: (B:140:0x0399, B:142:0x039f, B:144:0x03a3, B:147:0x03bf, B:149:0x03c3, B:150:0x03c8, B:151:0x03cc, B:153:0x03df, B:155:0x03e3, B:156:0x03fa, B:158:0x03fe, B:159:0x0403, B:160:0x0407, B:162:0x041a, B:164:0x041e, B:165:0x0435, B:167:0x0439, B:168:0x043e, B:169:0x0442, B:171:0x0455, B:173:0x0459, B:174:0x0470, B:176:0x0474, B:177:0x0479, B:178:0x047d, B:180:0x0490, B:182:0x0494, B:183:0x04ab, B:185:0x04af, B:186:0x04b4, B:187:0x04b8, B:189:0x04cb, B:191:0x04cf, B:192:0x04e6, B:194:0x04ea, B:195:0x04ef, B:218:0x051e), top: B:237:0x0399 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0164 A[Catch: all -> 0x0137, Exception -> 0x013b, TRY_ENTER, TryCatch #3 {Exception -> 0x013b, blocks: (B:30:0x011b, B:32:0x011f, B:37:0x013e, B:39:0x0142, B:40:0x0147, B:45:0x0164, B:47:0x0168, B:48:0x017f, B:50:0x0183, B:51:0x0188, B:55:0x01a6, B:57:0x01aa, B:58:0x01c1, B:60:0x01c5, B:61:0x01ca, B:65:0x01e5, B:67:0x01e9, B:68:0x0200, B:70:0x0204, B:71:0x0209, B:75:0x0224, B:77:0x0228, B:78:0x023f, B:80:0x0243, B:81:0x0248, B:85:0x0263, B:87:0x0267, B:88:0x027e, B:90:0x0282, B:91:0x0287, B:96:0x02a4, B:98:0x02a8, B:99:0x02bf, B:101:0x02c3, B:102:0x02c8, B:108:0x02e5, B:110:0x02e9, B:111:0x0300, B:113:0x0304, B:114:0x0309, B:118:0x0320, B:120:0x0324, B:121:0x033b, B:123:0x033f, B:124:0x0344, B:130:0x0361, B:132:0x0365, B:133:0x037c, B:135:0x0380, B:136:0x0385), top: B:239:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a6 A[Catch: all -> 0x0137, Exception -> 0x013b, TRY_ENTER, TryCatch #3 {Exception -> 0x013b, blocks: (B:30:0x011b, B:32:0x011f, B:37:0x013e, B:39:0x0142, B:40:0x0147, B:45:0x0164, B:47:0x0168, B:48:0x017f, B:50:0x0183, B:51:0x0188, B:55:0x01a6, B:57:0x01aa, B:58:0x01c1, B:60:0x01c5, B:61:0x01ca, B:65:0x01e5, B:67:0x01e9, B:68:0x0200, B:70:0x0204, B:71:0x0209, B:75:0x0224, B:77:0x0228, B:78:0x023f, B:80:0x0243, B:81:0x0248, B:85:0x0263, B:87:0x0267, B:88:0x027e, B:90:0x0282, B:91:0x0287, B:96:0x02a4, B:98:0x02a8, B:99:0x02bf, B:101:0x02c3, B:102:0x02c8, B:108:0x02e5, B:110:0x02e9, B:111:0x0300, B:113:0x0304, B:114:0x0309, B:118:0x0320, B:120:0x0324, B:121:0x033b, B:123:0x033f, B:124:0x0344, B:130:0x0361, B:132:0x0365, B:133:0x037c, B:135:0x0380, B:136:0x0385), top: B:239:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e5 A[Catch: all -> 0x0137, Exception -> 0x013b, TRY_ENTER, TryCatch #3 {Exception -> 0x013b, blocks: (B:30:0x011b, B:32:0x011f, B:37:0x013e, B:39:0x0142, B:40:0x0147, B:45:0x0164, B:47:0x0168, B:48:0x017f, B:50:0x0183, B:51:0x0188, B:55:0x01a6, B:57:0x01aa, B:58:0x01c1, B:60:0x01c5, B:61:0x01ca, B:65:0x01e5, B:67:0x01e9, B:68:0x0200, B:70:0x0204, B:71:0x0209, B:75:0x0224, B:77:0x0228, B:78:0x023f, B:80:0x0243, B:81:0x0248, B:85:0x0263, B:87:0x0267, B:88:0x027e, B:90:0x0282, B:91:0x0287, B:96:0x02a4, B:98:0x02a8, B:99:0x02bf, B:101:0x02c3, B:102:0x02c8, B:108:0x02e5, B:110:0x02e9, B:111:0x0300, B:113:0x0304, B:114:0x0309, B:118:0x0320, B:120:0x0324, B:121:0x033b, B:123:0x033f, B:124:0x0344, B:130:0x0361, B:132:0x0365, B:133:0x037c, B:135:0x0380, B:136:0x0385), top: B:239:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0224 A[Catch: all -> 0x0137, Exception -> 0x013b, TRY_ENTER, TryCatch #3 {Exception -> 0x013b, blocks: (B:30:0x011b, B:32:0x011f, B:37:0x013e, B:39:0x0142, B:40:0x0147, B:45:0x0164, B:47:0x0168, B:48:0x017f, B:50:0x0183, B:51:0x0188, B:55:0x01a6, B:57:0x01aa, B:58:0x01c1, B:60:0x01c5, B:61:0x01ca, B:65:0x01e5, B:67:0x01e9, B:68:0x0200, B:70:0x0204, B:71:0x0209, B:75:0x0224, B:77:0x0228, B:78:0x023f, B:80:0x0243, B:81:0x0248, B:85:0x0263, B:87:0x0267, B:88:0x027e, B:90:0x0282, B:91:0x0287, B:96:0x02a4, B:98:0x02a8, B:99:0x02bf, B:101:0x02c3, B:102:0x02c8, B:108:0x02e5, B:110:0x02e9, B:111:0x0300, B:113:0x0304, B:114:0x0309, B:118:0x0320, B:120:0x0324, B:121:0x033b, B:123:0x033f, B:124:0x0344, B:130:0x0361, B:132:0x0365, B:133:0x037c, B:135:0x0380, B:136:0x0385), top: B:239:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0263 A[Catch: all -> 0x0137, Exception -> 0x013b, TRY_ENTER, TryCatch #3 {Exception -> 0x013b, blocks: (B:30:0x011b, B:32:0x011f, B:37:0x013e, B:39:0x0142, B:40:0x0147, B:45:0x0164, B:47:0x0168, B:48:0x017f, B:50:0x0183, B:51:0x0188, B:55:0x01a6, B:57:0x01aa, B:58:0x01c1, B:60:0x01c5, B:61:0x01ca, B:65:0x01e5, B:67:0x01e9, B:68:0x0200, B:70:0x0204, B:71:0x0209, B:75:0x0224, B:77:0x0228, B:78:0x023f, B:80:0x0243, B:81:0x0248, B:85:0x0263, B:87:0x0267, B:88:0x027e, B:90:0x0282, B:91:0x0287, B:96:0x02a4, B:98:0x02a8, B:99:0x02bf, B:101:0x02c3, B:102:0x02c8, B:108:0x02e5, B:110:0x02e9, B:111:0x0300, B:113:0x0304, B:114:0x0309, B:118:0x0320, B:120:0x0324, B:121:0x033b, B:123:0x033f, B:124:0x0344, B:130:0x0361, B:132:0x0365, B:133:0x037c, B:135:0x0380, B:136:0x0385), top: B:239:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02a4 A[Catch: all -> 0x0137, Exception -> 0x013b, TRY_ENTER, TryCatch #3 {Exception -> 0x013b, blocks: (B:30:0x011b, B:32:0x011f, B:37:0x013e, B:39:0x0142, B:40:0x0147, B:45:0x0164, B:47:0x0168, B:48:0x017f, B:50:0x0183, B:51:0x0188, B:55:0x01a6, B:57:0x01aa, B:58:0x01c1, B:60:0x01c5, B:61:0x01ca, B:65:0x01e5, B:67:0x01e9, B:68:0x0200, B:70:0x0204, B:71:0x0209, B:75:0x0224, B:77:0x0228, B:78:0x023f, B:80:0x0243, B:81:0x0248, B:85:0x0263, B:87:0x0267, B:88:0x027e, B:90:0x0282, B:91:0x0287, B:96:0x02a4, B:98:0x02a8, B:99:0x02bf, B:101:0x02c3, B:102:0x02c8, B:108:0x02e5, B:110:0x02e9, B:111:0x0300, B:113:0x0304, B:114:0x0309, B:118:0x0320, B:120:0x0324, B:121:0x033b, B:123:0x033f, B:124:0x0344, B:130:0x0361, B:132:0x0365, B:133:0x037c, B:135:0x0380, B:136:0x0385), top: B:239:0x011b }] */
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static int m5479(java.util.ArrayList<java.io.File> r24, java.lang.String[] r25, boolean r26, boolean r27) {
        /*
            Method dump skipped, instruction units count: 1414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javaroot.utils.C1695.m5479(java.util.ArrayList, java.lang.String[], boolean, boolean):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:279:0x04f1, code lost:
    
        if (javaroot.utils.C1695.f5036 != false) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x04f3, code lost:
    
        new java.io.File("/data/dalvik-cache/arm/system@framework@services.jar@classes.dex").delete();
        new java.io.File("/data/dalvik-cache/arm/system@framework@services.jar@classes.art").delete();
        new java.io.File("/data/dalvik-cache/arm64/system@framework@services.jar@classes.dex").delete();
        new java.io.File("/data/dalvik-cache/arm64/system@framework@services.jar@classes.art").delete();
        new java.io.File("/data/dalvik-cache/x86/system@framework@services.jar@classes.dex").delete();
        new java.io.File("/data/dalvik-cache/x86/system@framework@services.jar@classes.art").delete();
        new java.io.File("/data/dalvik-cache/x86_64/system@framework@services.jar@classes.dex").delete();
        new java.io.File("/data/dalvik-cache/x86_64/system@framework@services.jar@classes.art").delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0543, code lost:
    
        p037.C2604.m7016();
     */
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void m5480(java.io.File r16, java.lang.String[] r17, boolean r18) {
        /*
            Method dump skipped, instruction units count: 1372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javaroot.utils.C1695.m5480(java.io.File, java.lang.String[], boolean):void");
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static boolean m5481(File file, String[] strArr, boolean z, boolean z2) {
        boolean z3;
        System.out.println("file for patch: " + file.getAbsolutePath() + " size:" + file.length());
        boolean z4 = false;
        FileChannel channel = null;
        try {
            try {
                channel = new RandomAccessFile(file, InternalZipConstants.WRITE_MODE).getChannel();
                FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                f5140 = channel.map(mapMode, 0L, (int) channel.size());
                f5140 = channel.map(mapMode, 0L, (int) channel.size());
                while (f5140.hasRemaining()) {
                    int iPosition = f5140.position();
                    byte b = f5140.get();
                    if (m5478(iPosition, b, f5322, f5324, f5326, f5328, z)) {
                        if (f5308) {
                            System.out.println("Core patched!\n");
                        }
                        if (f5307) {
                            System.out.println("Core restored!\n");
                        }
                        z4 = true;
                    }
                    if (m5478(iPosition, b, f5198, f5199, f5200, f5202, z)) {
                        if (f5308) {
                            System.out.println("Core patched!\n");
                        }
                        if (f5307) {
                            System.out.println("Core restored!\n");
                        }
                        z4 = true;
                    }
                    if (m5478(iPosition, b, f5203, f5204, f5205, f5206, z2)) {
                        if (f5308) {
                            System.out.println("Core unsigned install patched!\n");
                        }
                        if (f5307) {
                            System.out.println("Core unsigned install restored!\n");
                        }
                        z4 = true;
                    }
                    if (m5478(iPosition, b, f5207, f5208, f5209, f5210, z2)) {
                        if (f5308) {
                            System.out.println("Core unsigned install patched!\n");
                        }
                        if (f5307) {
                            System.out.println("Core unsigned install restored!\n");
                        }
                        z4 = true;
                    }
                    if (m5478(iPosition, b, f5211, f5212, f5213, f5214, z)) {
                        if (f5308) {
                            System.out.println("Core patched!\n");
                        }
                        if (f5307) {
                            System.out.println("Core restored!\n");
                        }
                        z4 = true;
                    }
                    if (m5478(iPosition, b, f5215, f5216, f5217, f5219, z)) {
                        if (f5308) {
                            System.out.println("Core 2 patched!\n");
                        }
                        if (f5307) {
                            System.out.println("Core 2 restored!\n");
                        }
                        z4 = true;
                    }
                    try {
                        boolean z5 = z4;
                        try {
                            if (m5478(iPosition, b, f5220, f5221, f5222, f5223, z)) {
                                if (f5308) {
                                    System.out.println("Core 2 patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core 2 restored!\n");
                                }
                                z3 = true;
                            } else {
                                z3 = z5;
                            }
                        } catch (Throwable th) {
                            th = th;
                            z4 = z5;
                        }
                        try {
                            if (m5478(iPosition, b, f5224, f5225, f5226, f5227, z)) {
                                if (f5308) {
                                    System.out.println("Core 2 patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core 2 restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5229, f5230, f5231, f5232, z)) {
                                if (f5308) {
                                    System.out.println("Core patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5233, f5234, f5235, f5236, z)) {
                                if (f5308) {
                                    System.out.println("Core patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5237, f5238, f5239, f5240, z)) {
                                if (f5308) {
                                    System.out.println("Core patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5241, f5242, f5243, f5245, z2)) {
                                if (f5308) {
                                    System.out.println("Core unsigned install patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core unsigned install restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5246, f5247, f5248, f5249, z2)) {
                                if (f5308) {
                                    System.out.println("Core unsigned install patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core unsigned install restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5250, f5251, f5252, f5253, z2)) {
                                if (f5308) {
                                    System.out.println("Core unsigned install patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core unsigned install restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5280, f5281, f5283, f5284, z2)) {
                                if (f5308) {
                                    System.out.println("Core unsigned install patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core unsigned install restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5285, f5286, f5287, f5288, z)) {
                                if (f5308) {
                                    System.out.println("Core patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5289, f5290, f5291, f5292, z)) {
                                if (f5308) {
                                    System.out.println("Core patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5254, f5256, f5257, f5258, z)) {
                                if (f5308) {
                                    System.out.println("Core patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5259, f5260, f5261, f5262, z)) {
                                if (f5308) {
                                    System.out.println("Core 2 patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core 2 restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5263, f5264, f5265, f5266, z)) {
                                if (f5308) {
                                    System.out.println("Core 2 patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core 2 restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5267, f5268, f5269, f5271, z)) {
                                if (f5308) {
                                    System.out.println("Core 2 patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core 2 restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5272, f5273, f5274, f5275, z)) {
                                if (f5308) {
                                    System.out.println("Core 2 patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core 2 restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5276, f5277, f5278, f5279, z)) {
                                if (f5308) {
                                    System.out.println("Core 2 patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core 2 restored!\n");
                                }
                                z3 = true;
                            }
                            if (m5478(iPosition, b, f5293, f5294, f5295, f5297, z)) {
                                if (f5308) {
                                    System.out.println("Core 2 patched!\n");
                                }
                                if (f5307) {
                                    System.out.println("Core 2 restored!\n");
                                }
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            f5140.position(iPosition + 1);
                        } catch (Throwable th2) {
                            th = th2;
                            z4 = z3;
                            try {
                                th.printStackTrace();
                                if (channel != null) {
                                    channel.close();
                                }
                                return z4;
                            } finally {
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                channel.close();
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return z4;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static boolean m5482(File file, String[] strArr, boolean z) {
        System.out.println("file for patch: " + file.getAbsolutePath() + " size:" + file.length());
        boolean z2 = false;
        FileChannel channel = null;
        try {
            try {
                channel = new RandomAccessFile(file, InternalZipConstants.WRITE_MODE).getChannel();
                f5140 = channel.map(FileChannel.MapMode.READ_WRITE, 0L, (int) channel.size());
                while (f5140.hasRemaining()) {
                    try {
                        int iPosition = f5140.position();
                        byte b = f5140.get();
                        if (m5478(iPosition, b, f5155, f5156, f5157, f5158, z)) {
                            if (f5308) {
                                System.out.println("Core4 patched!\n");
                            }
                            if (f5307) {
                                System.out.println("Core4 restored!\n");
                            }
                            z2 = true;
                        }
                        if (m5478(iPosition, b, f5168, f5169, f5170, f5171, z)) {
                            if (f5308) {
                                System.out.println("Core4 patched!\n");
                            }
                            if (f5307) {
                                System.out.println("Core4 restored!\n");
                            }
                            z2 = true;
                        }
                        if (m5478(iPosition, b, f5194, f5195, f5196, f5197, z)) {
                            if (f5308) {
                                System.out.println("Core4 patched!\n");
                            }
                            if (f5307) {
                                System.out.println("Core4 restored!\n");
                            }
                            z2 = true;
                        }
                        if (m5478(iPosition, b, f5172, f5173, f5175, f5176, z)) {
                            if (f5308) {
                                System.out.println("Core4 patched!checkUpgradeKeySetLP\n");
                            }
                            if (f5307) {
                                System.out.println("Core4 restored!checkUpgradeKeySetLP\n");
                            }
                            z2 = true;
                        }
                        if (m5478(iPosition, b, f5177, f5178, f5179, f5180, z)) {
                            if (f5308) {
                                System.out.println("Core4 patched!\nCM12");
                            }
                            if (f5307) {
                                System.out.println("Core4 restored!\nCM12");
                            }
                            z2 = true;
                        }
                        if (m5478(iPosition, b, f5181, f5182, f5183, f5184, z)) {
                            if (f5308) {
                                System.out.println("Core4 patched!\nCM12");
                            }
                            if (f5307) {
                                System.out.println("Core4 restored!\nCM12");
                            }
                            z2 = true;
                        }
                        if (m5478(iPosition, b, f5159, f5160, f5161, f5162, z)) {
                            if (f5308) {
                                System.out.println("Core4 patched!\nCM11");
                            }
                            if (f5307) {
                                System.out.println("Core4 restored!\nCM11");
                            }
                            z2 = true;
                        }
                        if (m5478(iPosition, b, f5163, f5164, f5165, f5167, z)) {
                            if (f5308) {
                                System.out.println("Core4 policy patched!\n");
                            }
                            if (f5307) {
                                System.out.println("Core4 policy restored!\n");
                            }
                            z2 = true;
                        }
                        if (m5478(iPosition, b, f5185, f5186, f5187, f5188, z)) {
                            if (f5308) {
                                System.out.println("Core4 policy patched!\n");
                            }
                            if (f5307) {
                                System.out.println("Core4 policy restored!\n");
                            }
                            z2 = true;
                        }
                        if (m5478(iPosition, b, f5189, f5190, f5191, f5193, z)) {
                            if (f5308) {
                                System.out.println("Core4 policy patched!\n");
                            }
                            if (f5307) {
                                System.out.println("Core4 policy restored!\n");
                            }
                            z2 = true;
                        }
                        f5140.position(iPosition + 1);
                    } catch (Exception e) {
                        e.printStackTrace();
                        System.out.println("" + e);
                    }
                }
                channel.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                if (channel != null) {
                    channel.close();
                }
            } catch (Throwable th2) {
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                throw th2;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static boolean m5483(File file, ArrayList<C1691> arrayList, C2730 c2730, boolean z, boolean z2) {
        ArrayList<File> arrayListM5489;
        boolean z3 = true;
        if (!file.exists()) {
            return false;
        }
        if (z2) {
            m5488(file);
            String absolutePath = file.getAbsolutePath();
            if (!f5062) {
                return false;
            }
            absolutePath.replace(C2604.m7097(), "");
            return false;
        }
        m5488(file);
        C2692 c2692 = new C2692();
        C3069.m8102("try patch " + file.getAbsolutePath());
        if (C2604.m7126(file)) {
            arrayListM5489 = m5489(file, "/data/app");
            File[] fileArr = new File[arrayListM5489.size()];
            c2692.f7325 = fileArr;
            arrayListM5489.toArray(fileArr);
            C3069.m8102("add files for patch " + file.getAbsolutePath());
        } else {
            arrayListM5489 = null;
        }
        ArrayList arrayList2 = new ArrayList();
        try {
            C2730 c2730M5498 = new C1728(arrayList).m5498(z);
            if (c2730 != null) {
                c2730M5498.m7427(c2730);
            }
            c2692.m7404(c2730M5498, null);
            C3069.m8102(c2692.f7337);
            if (c2692.f7335.size() > 0) {
                try {
                    c2692.m7391(true);
                    for (File file2 : c2692.f7335) {
                        System.out.println("add files");
                        arrayList2.add(new C3005(file2.getAbsolutePath(), C2604.m7063(file2).getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR));
                    }
                    String strReplace = file.getAbsolutePath().replace(".jar", "_patched.jar");
                    String str = "/data/app/" + file.getName();
                    String absolutePath2 = file.getAbsolutePath();
                    try {
                        if (absolutePath2.startsWith("/data/")) {
                            C2604.m7145(absolutePath2, strReplace, arrayList2, f5010);
                            C2604.m7324(new File(strReplace));
                        } else {
                            C2604.m7145(absolutePath2, str, arrayList2, f5010);
                            C2604.m7324(new File(str));
                            if (!C2604.m6988(str, strReplace, true, false)) {
                                new File(strReplace).delete();
                                new File(str).delete();
                                for (File file3 : c2692.f7325) {
                                    file3.delete();
                                }
                            }
                        }
                        if (new File(strReplace).exists()) {
                            System.out.println("add files finish");
                            File file4 = new File(absolutePath2.replace(".jar", "_original_" + Long.toHexString(C2604.m7307(strReplace)) + ".jar"));
                            if (file4.exists()) {
                                file4.delete();
                            }
                            new File(absolutePath2).renameTo(file4);
                            if (new File(absolutePath2).exists()) {
                                C3069.m8102("try force delete " + absolutePath2);
                                C2604.m7243("rm", absolutePath2);
                                if (new File(absolutePath2).exists()) {
                                    C3069.m8102("failed to delete " + absolutePath2);
                                }
                                C2604.m7264(file4);
                            }
                            new File(strReplace).renameTo(file);
                            if (file.exists()) {
                                C3069.m8102("file " + strReplace + " renamed to " + file.getName());
                                C2604.m7264(file);
                            }
                            for (File file5 : c2692.f7325) {
                                file5.delete();
                            }
                            String absolutePath3 = file.getAbsolutePath();
                            if (f5062) {
                                absolutePath3.replace(C2604.m7097(), "");
                            }
                            System.out.println("original framework.jar replaced to patched");
                        } else {
                            System.out.println("LuckyPatcher: odex not equal lenght patched! Not enougth space in /system/!");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        System.out.println("LuckyPatcher: odex not equal lenght patched! Not enougth space in /system/!");
                        new File(strReplace).delete();
                    }
                    Iterator<File> it = arrayListM5489.iterator();
                    while (it.hasNext()) {
                        it.next().delete();
                    }
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } else {
                z3 = false;
            }
        } catch (Exception e3) {
            e = e3;
            z3 = false;
        }
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0274 A[Catch: Exception -> 0x038b, TryCatch #4 {Exception -> 0x038b, blocks: (B:119:0x0268, B:120:0x026e, B:122:0x0274, B:124:0x028a), top: B:281:0x0268 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03aa A[Catch: Exception -> 0x0388, TryCatch #20 {Exception -> 0x0388, blocks: (B:176:0x0384, B:182:0x03a0, B:184:0x03aa, B:186:0x03ba, B:188:0x03c0, B:190:0x03e3, B:192:0x03ef, B:194:0x0407, B:198:0x041a, B:200:0x0422, B:202:0x043a, B:203:0x043f, B:205:0x0443, B:206:0x0448, B:210:0x045d, B:208:0x044d, B:211:0x0464), top: B:313:0x0384 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0482 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x05a6 A[PHI: r27
  0x05a6: PHI (r27v20 boolean) = (r27v19 boolean), (r27v19 boolean), (r27v19 boolean), (r27v25 boolean) binds: [B:215:0x0480, B:216:0x0482, B:217:0x0484, B:265:0x05a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0467 A[SYNTHETIC] */
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static int m5484(java.util.ArrayList<java.io.File> r36, java.lang.String[] r37, boolean r38, boolean r39) {
        /*
            Method dump skipped, instruction units count: 1574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javaroot.utils.C1695.m5484(java.util.ArrayList, java.lang.String[], boolean, boolean):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013c A[Catch: Exception -> 0x0127, TryCatch #7 {Exception -> 0x0127, blocks: (B:49:0x0123, B:55:0x0132, B:57:0x013c, B:59:0x014c), top: B:129:0x0123 }] */
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean m5485(java.lang.String[] r25, boolean r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javaroot.utils.C1695.m5485(java.lang.String[], boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b1 A[Catch: Exception -> 0x012b, TryCatch #2 {Exception -> 0x012b, blocks: (B:61:0x0180, B:64:0x018e, B:66:0x0198, B:68:0x01a2, B:105:0x029a, B:107:0x02a4, B:138:0x0372, B:141:0x037c, B:143:0x0384, B:147:0x0393, B:149:0x03a7, B:156:0x03ba, B:158:0x03be, B:160:0x03c4, B:162:0x03ee, B:164:0x03fa, B:151:0x03af, B:153:0x03b3, B:155:0x03b7, B:109:0x02ae, B:111:0x02be, B:113:0x02c4, B:115:0x02ee, B:117:0x02fa, B:119:0x0310, B:123:0x0323, B:126:0x032d, B:128:0x0345, B:129:0x034a, B:131:0x034e, B:132:0x0353, B:136:0x0368, B:134:0x0358, B:137:0x036f, B:72:0x01b1, B:74:0x01c1, B:76:0x01c5, B:77:0x01dc, B:79:0x01e0, B:81:0x01e6, B:83:0x0210, B:85:0x021c, B:87:0x0234, B:91:0x0247, B:93:0x024f, B:95:0x0267, B:96:0x026c, B:98:0x0270, B:99:0x0275, B:103:0x028c, B:101:0x027a, B:104:0x0295, B:37:0x0101, B:39:0x0112, B:43:0x0125, B:47:0x0132, B:49:0x014b, B:50:0x0152, B:52:0x0156, B:53:0x015d, B:59:0x0172, B:55:0x0162, B:60:0x017b), top: B:300:0x018e }] */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void m5486(java.util.ArrayList<java.io.File> r26, java.lang.String[] r27, boolean r28) {
        /*
            Method dump skipped, instruction units count: 1782
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javaroot.utils.C1695.m5486(java.util.ArrayList, java.lang.String[], boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ad  */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean m5487(java.io.File r26, java.lang.String[] r27, boolean r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 790
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javaroot.utils.C1695.m5487(java.io.File, java.lang.String[], boolean):boolean");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static boolean m5488(File file) {
        File file2;
        try {
            file2 = new File(file.getAbsolutePath().replace(".jar", "_original_" + Long.toHexString(C2604.m7307(file.getAbsolutePath())) + ".jar"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (file2.exists()) {
            file.delete();
            file2.renameTo(file);
            System.out.println("original framework.jar restored");
            return true;
        }
        File[] fileArrListFiles = C2604.m7063(file).listFiles();
        String strReplace = file.getName().replace(".jar", "");
        if (fileArrListFiles != null) {
            for (File file3 : fileArrListFiles) {
                if (file3.isFile()) {
                    if (file3.getName().startsWith(strReplace + "_original_") && file3.getName().endsWith(".jar")) {
                        file3.delete();
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static ArrayList<File> m5489(File file, String str) {
        String str2;
        String str3;
        Iterator<C3875> it;
        String str4;
        byte[] bArr;
        File file2;
        File file3;
        File file4;
        File file5;
        File file6;
        File file7;
        String str5 = ".dex";
        String str6 = "classes";
        f5010.clear();
        ArrayList<File> arrayList = new ArrayList<>();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                String name = nextEntry.getName();
                if (name.toLowerCase().startsWith(str6) && name.toLowerCase().endsWith(str5)) {
                    f5010.add(new C2726(name, nextEntry.getCrc(), nextEntry.getTime()));
                    FileOutputStream fileOutputStream = new FileOutputStream(str + InternalZipConstants.ZIP_FILE_SEPARATOR + name);
                    byte[] bArr2 = new byte[InternalZipConstants.UFT8_NAMES_FLAG];
                    str2 = str5;
                    while (true) {
                        try {
                            int i = zipInputStream.read(bArr2);
                            str3 = str6;
                            if (i == -1) {
                                break;
                            }
                            try {
                                fileOutputStream.write(bArr2, 0, i);
                                str6 = str3;
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                th2.printStackTrace();
                                try {
                                    arrayList.clear();
                                    ZipFile zipFile = new ZipFile(file);
                                    zipFile.extractFile("classes.dex", str);
                                    file2 = new File(str + "/classes.dex");
                                    if (file2.exists() && file2.length() > 0) {
                                        arrayList.add(file2);
                                    }
                                    try {
                                        zipFile.extractFile("classes2.dex", str);
                                        file7 = new File(str + "/classes2.dex");
                                        if (file7.exists() && file7.length() > 0) {
                                            arrayList.add(file7);
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    try {
                                        zipFile.extractFile("classes3.dex", str);
                                        file6 = new File(str + "/classes3.dex");
                                        if (file6.exists() && file6.length() > 0) {
                                            arrayList.add(file6);
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                    try {
                                        zipFile.extractFile("classes4.dex", str);
                                        file5 = new File(str + "/classes4.dex");
                                        if (file5.exists() && file5.length() > 0) {
                                            arrayList.add(file5);
                                        }
                                    } catch (Throwable unused3) {
                                    }
                                    try {
                                        zipFile.extractFile("classes5.dex", str);
                                        file4 = new File(str + "/classes5.dex");
                                        if (file4.exists() && file4.length() > 0) {
                                            arrayList.add(file4);
                                        }
                                    } catch (Throwable unused4) {
                                    }
                                    try {
                                        zipFile.extractFile("classes6.dex", str);
                                        file3 = new File(str + "/classes6.dex");
                                        if (file3.exists() && file3.length() > 0) {
                                            arrayList.add(file3);
                                        }
                                    } catch (Throwable unused5) {
                                    }
                                } catch (Throwable th3) {
                                    th3.printStackTrace();
                                    PrintStream printStream = System.out;
                                    printStream.println("Error classes.dex decompress! " + th3);
                                    printStream.println("Exception e1" + th2.toString());
                                    arrayList.clear();
                                    byte[] bArr3 = new byte[4096];
                                    try {
                                        Iterator<C3875> it2 = C3877.m8446(file.getAbsolutePath()).m8448().values().iterator();
                                        while (it2.hasNext()) {
                                            C3875 next = it2.next();
                                            String strM8435 = next.m8435();
                                            String str7 = str3;
                                            if (strM8435.toLowerCase().startsWith(str7)) {
                                                str4 = str2;
                                                if (!strM8435.endsWith(str4) || strM8435.contains(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                                                    bArr = bArr3;
                                                    it = it2;
                                                } else {
                                                    InputStream inputStreamM8433 = next.m8433();
                                                    it = it2;
                                                    FileOutputStream fileOutputStream2 = new FileOutputStream(str + InternalZipConstants.ZIP_FILE_SEPARATOR + strM8435);
                                                    while (true) {
                                                        int i2 = inputStreamM8433.read(bArr3);
                                                        InputStream inputStream = inputStreamM8433;
                                                        if (i2 == -1) {
                                                            break;
                                                        }
                                                        fileOutputStream2.write(bArr3, 0, i2);
                                                        inputStreamM8433 = inputStream;
                                                    }
                                                    bArr = bArr3;
                                                    C2604.m7243("chmod", "777", str + InternalZipConstants.ZIP_FILE_SEPARATOR + strM8435);
                                                    C2604.m7243("chown", "0.0", str + InternalZipConstants.ZIP_FILE_SEPARATOR + strM8435);
                                                    C2604.m7243("chown", "0:0", str + InternalZipConstants.ZIP_FILE_SEPARATOR + strM8435);
                                                    File file8 = new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + strM8435);
                                                    if (file8.exists() && file8.length() > 0) {
                                                        arrayList.add(file8);
                                                    }
                                                    fileOutputStream2.close();
                                                }
                                            } else {
                                                it = it2;
                                                str4 = str2;
                                                bArr = bArr3;
                                            }
                                            it2 = it;
                                            str3 = str7;
                                            bArr3 = bArr;
                                            str2 = str4;
                                        }
                                    } catch (Throwable unused6) {
                                        th2.printStackTrace();
                                    }
                                }
                                System.out.println("Exception e" + th2.toString());
                                return arrayList;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            str3 = str6;
                            Throwable th22 = th;
                            th22.printStackTrace();
                            arrayList.clear();
                            ZipFile zipFile2 = new ZipFile(file);
                            zipFile2.extractFile("classes.dex", str);
                            file2 = new File(str + "/classes.dex");
                            if (file2.exists()) {
                                arrayList.add(file2);
                            }
                            zipFile2.extractFile("classes2.dex", str);
                            file7 = new File(str + "/classes2.dex");
                            if (file7.exists()) {
                                arrayList.add(file7);
                            }
                            zipFile2.extractFile("classes3.dex", str);
                            file6 = new File(str + "/classes3.dex");
                            if (file6.exists()) {
                                arrayList.add(file6);
                            }
                            zipFile2.extractFile("classes4.dex", str);
                            file5 = new File(str + "/classes4.dex");
                            if (file5.exists()) {
                                arrayList.add(file5);
                            }
                            zipFile2.extractFile("classes5.dex", str);
                            file4 = new File(str + "/classes5.dex");
                            if (file4.exists()) {
                                arrayList.add(file4);
                            }
                            zipFile2.extractFile("classes6.dex", str);
                            file3 = new File(str + "/classes6.dex");
                            if (file3.exists()) {
                                arrayList.add(file3);
                            }
                            System.out.println("Exception e" + th22.toString());
                            return arrayList;
                        }
                    }
                    C2604.m7243("chmod", "777", str + InternalZipConstants.ZIP_FILE_SEPARATOR + name);
                    C2604.m7243("chown", "0.0", str + InternalZipConstants.ZIP_FILE_SEPARATOR + name);
                    C2604.m7243("chown", "0:0", str + InternalZipConstants.ZIP_FILE_SEPARATOR + name);
                    File file9 = new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + name);
                    if (file9.exists() && file9.length() > 0) {
                        arrayList.add(file9);
                    }
                    fileOutputStream.close();
                } else {
                    str2 = str5;
                    str3 = str6;
                }
                str5 = str2;
                str6 = str3;
            }
            str2 = str5;
            str3 = str6;
            zipInputStream.close();
            fileInputStream.close();
        } catch (Throwable th5) {
            th = th5;
            str2 = str5;
        }
        return arrayList;
    }
}
