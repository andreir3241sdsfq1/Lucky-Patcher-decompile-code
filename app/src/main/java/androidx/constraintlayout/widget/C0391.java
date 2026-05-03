package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C0397;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;
import p117.C4145;
import p119.C4147;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0391 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final int[] f1351 = {0, 4, 8};

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static SparseIntArray f1352;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private HashMap<String, C0371> f1353 = new HashMap<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f1354 = true;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private HashMap<Integer, C0392> f1355 = new HashMap<>();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ᐧ$ʻ, reason: contains not printable characters */
    public static class C0392 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f1356;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public final C0395 f1357 = new C0395();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public final C0394 f1358 = new C0394();

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public final C0393 f1359 = new C0393();

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public final C0396 f1360 = new C0396();

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public HashMap<String, C0371> f1361 = new HashMap<>();

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public void m1260(int i, ConstraintLayout.C0368 c0368) {
            this.f1356 = i;
            C0393 c0393 = this.f1359;
            c0393.f1389 = c0368.f1259;
            c0393.f1391 = c0368.f1261;
            c0393.f1393 = c0368.f1263;
            c0393.f1395 = c0368.f1265;
            c0393.f1397 = c0368.f1267;
            c0393.f1399 = c0368.f1269;
            c0393.f1401 = c0368.f1271;
            c0393.f1403 = c0368.f1273;
            c0393.f1405 = c0368.f1275;
            c0393.f1407 = c0368.f1283;
            c0393.f1409 = c0368.f1285;
            c0393.f1411 = c0368.f1287;
            c0393.f1413 = c0368.f1289;
            c0393.f1415 = c0368.f1302;
            c0393.f1417 = c0368.f1286;
            c0393.f1419 = c0368.f1288;
            c0393.f1421 = c0368.f1277;
            c0393.f1423 = c0368.f1279;
            c0393.f1424 = c0368.f1281;
            c0393.f1408 = c0368.f1292;
            c0393.f1410 = c0368.f1280;
            c0393.f1364 = c0368.f1290;
            c0393.f1387 = c0368.f1257;
            c0393.f1383 = c0368.f1236;
            c0393.f1385 = c0368.f1255;
            c0393.f1379 = ((ViewGroup.MarginLayoutParams) c0368).width;
            c0393.f1381 = ((ViewGroup.MarginLayoutParams) c0368).height;
            c0393.f1380 = ((ViewGroup.MarginLayoutParams) c0368).leftMargin;
            c0393.f1378 = ((ViewGroup.MarginLayoutParams) c0368).rightMargin;
            c0393.f1384 = ((ViewGroup.MarginLayoutParams) c0368).topMargin;
            c0393.f1382 = ((ViewGroup.MarginLayoutParams) c0368).bottomMargin;
            c0393.f1400 = c0368.f1262;
            c0393.f1414 = c0368.f1256;
            c0393.f1412 = c0368.f1282;
            c0393.f1402 = c0368.f1260;
            c0393.f1374 = c0368.f1294;
            c0393.f1375 = c0368.f1296;
            c0393.f1416 = c0368.f1264;
            c0393.f1418 = c0368.f1268;
            c0393.f1420 = c0368.f1270;
            c0393.f1406 = c0368.f1276;
            c0393.f1422 = c0368.f1266;
            c0393.f1365 = c0368.f1272;
            c0393.f1366 = c0368.f1274;
            c0393.f1367 = c0368.f1278;
            c0393.f1373 = c0368.f1298;
            c0393.f1388 = c0368.f1293;
            c0393.f1392 = c0368.f1297;
            c0393.f1390 = c0368.f1291;
            c0393.f1394 = c0368.f1295;
            c0393.f1396 = c0368.f1299;
            c0393.f1398 = c0368.f1301;
            if (Build.VERSION.SDK_INT >= 17) {
                c0393.f1404 = c0368.getMarginEnd();
                this.f1359.f1386 = c0368.getMarginStart();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public void m1261(int i, C0397.C0398 c0398) {
            m1260(i, c0398);
            this.f1357.f1436 = c0398.f1453;
            C0396 c0396 = this.f1360;
            c0396.f1440 = c0398.f1456;
            c0396.f1441 = c0398.f1457;
            c0396.f1442 = c0398.f1458;
            c0396.f1443 = c0398.f1459;
            c0396.f1444 = c0398.f1460;
            c0396.f1445 = c0398.f1461;
            c0396.f1446 = c0398.f1462;
            c0396.f1447 = c0398.f1463;
            c0396.f1448 = c0398.f1464;
            c0396.f1449 = c0398.f1465;
            c0396.f1451 = c0398.f1455;
            c0396.f1450 = c0398.f1454;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public void m1262(AbstractC0377 abstractC0377, int i, C0397.C0398 c0398) {
            m1261(i, c0398);
            if (abstractC0377 instanceof Barrier) {
                C0393 c0393 = this.f1359;
                c0393.f1370 = 1;
                Barrier barrier = (Barrier) abstractC0377;
                c0393.f1368 = barrier.getType();
                this.f1359.f1371 = barrier.getReferencedIds();
                this.f1359.f1369 = barrier.getMargin();
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void m1263(ConstraintLayout.C0368 c0368) {
            C0393 c0393 = this.f1359;
            c0368.f1259 = c0393.f1389;
            c0368.f1261 = c0393.f1391;
            c0368.f1263 = c0393.f1393;
            c0368.f1265 = c0393.f1395;
            c0368.f1267 = c0393.f1397;
            c0368.f1269 = c0393.f1399;
            c0368.f1271 = c0393.f1401;
            c0368.f1273 = c0393.f1403;
            c0368.f1275 = c0393.f1405;
            c0368.f1283 = c0393.f1407;
            c0368.f1285 = c0393.f1409;
            c0368.f1287 = c0393.f1411;
            c0368.f1289 = c0393.f1413;
            ((ViewGroup.MarginLayoutParams) c0368).leftMargin = c0393.f1380;
            ((ViewGroup.MarginLayoutParams) c0368).rightMargin = c0393.f1378;
            ((ViewGroup.MarginLayoutParams) c0368).topMargin = c0393.f1384;
            ((ViewGroup.MarginLayoutParams) c0368).bottomMargin = c0393.f1382;
            c0368.f1299 = c0393.f1396;
            c0368.f1301 = c0393.f1398;
            c0368.f1293 = c0393.f1388;
            c0368.f1297 = c0393.f1392;
            c0368.f1302 = c0393.f1415;
            c0368.f1286 = c0393.f1417;
            c0368.f1277 = c0393.f1421;
            c0368.f1279 = c0393.f1423;
            c0368.f1281 = c0393.f1424;
            c0368.f1288 = c0393.f1419;
            c0368.f1292 = c0393.f1408;
            c0368.f1280 = c0393.f1410;
            c0368.f1262 = c0393.f1400;
            c0368.f1256 = c0393.f1414;
            c0368.f1282 = c0393.f1412;
            c0368.f1260 = c0393.f1402;
            c0368.f1294 = c0393.f1374;
            c0368.f1296 = c0393.f1375;
            c0368.f1264 = c0393.f1416;
            c0368.f1268 = c0393.f1418;
            c0368.f1270 = c0393.f1420;
            c0368.f1276 = c0393.f1406;
            c0368.f1266 = c0393.f1422;
            c0368.f1272 = c0393.f1365;
            c0368.f1274 = c0393.f1366;
            c0368.f1278 = c0393.f1367;
            c0368.f1290 = c0393.f1364;
            c0368.f1257 = c0393.f1387;
            c0368.f1236 = c0393.f1383;
            c0368.f1255 = c0393.f1385;
            ((ViewGroup.MarginLayoutParams) c0368).width = c0393.f1379;
            ((ViewGroup.MarginLayoutParams) c0368).height = c0393.f1381;
            String str = c0393.f1373;
            if (str != null) {
                c0368.f1298 = str;
            }
            if (Build.VERSION.SDK_INT >= 17) {
                c0368.setMarginStart(c0393.f1386);
                c0368.setMarginEnd(this.f1359.f1404);
            }
            c0368.m1205();
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0392 clone() {
            C0392 c0392 = new C0392();
            c0392.f1359.m1265(this.f1359);
            c0392.f1358.m1267(this.f1358);
            c0392.f1357.m1269(this.f1357);
            c0392.f1360.m1271(this.f1360);
            c0392.f1356 = this.f1356;
            return c0392;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ᐧ$ʼ, reason: contains not printable characters */
    public static class C0393 {

        /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
        private static SparseIntArray f1362;

        /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
        public int[] f1371;

        /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
        public String f1372;

        /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
        public String f1373;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int f1379;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public int f1381;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean f1363 = false;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean f1377 = false;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int f1383 = -1;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public int f1385 = -1;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public float f1387 = -1.0f;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public int f1389 = -1;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public int f1391 = -1;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public int f1393 = -1;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public int f1395 = -1;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public int f1397 = -1;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public int f1399 = -1;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public int f1401 = -1;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public int f1403 = -1;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public int f1405 = -1;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public int f1407 = -1;

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        public int f1409 = -1;

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        public int f1411 = -1;

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        public int f1413 = -1;

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        public float f1415 = 0.5f;

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        public float f1417 = 0.5f;

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        public String f1419 = null;

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        public int f1421 = -1;

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        public int f1423 = 0;

        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        public float f1424 = 0.0f;

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        public int f1408 = -1;

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        public int f1410 = -1;

        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        public int f1364 = -1;

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        public int f1380 = -1;

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        public int f1378 = -1;

        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
        public int f1384 = -1;

        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        public int f1382 = -1;

        /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
        public int f1404 = -1;

        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
        public int f1386 = -1;

        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        public int f1390 = -1;

        /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
        public int f1388 = -1;

        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        public int f1394 = -1;

        /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
        public int f1392 = -1;

        /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
        public int f1398 = -1;

        /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
        public int f1396 = -1;

        /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
        public float f1400 = -1.0f;

        /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
        public float f1414 = -1.0f;

        /* JADX INFO: renamed from: יי, reason: contains not printable characters */
        public int f1402 = 0;

        /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
        public int f1412 = 0;

        /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
        public int f1416 = 0;

        /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
        public int f1418 = 0;

        /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
        public int f1420 = -1;

        /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
        public int f1406 = -1;

        /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
        public int f1422 = -1;

        /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
        public int f1365 = -1;

        /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
        public float f1366 = 1.0f;

        /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
        public float f1367 = 1.0f;

        /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
        public int f1368 = -1;

        /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
        public int f1369 = 0;

        /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
        public int f1370 = -1;

        /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
        public boolean f1374 = false;

        /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
        public boolean f1375 = false;

        /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
        public boolean f1376 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1362 = sparseIntArray;
            sparseIntArray.append(C0402.f1673, 24);
            f1362.append(C0402.f1674, 25);
            f1362.append(C0402.f1676, 28);
            f1362.append(C0402.f1678, 29);
            f1362.append(C0402.f1683, 35);
            f1362.append(C0402.f1682, 34);
            f1362.append(C0402.f1657, 4);
            f1362.append(C0402.f1656, 3);
            f1362.append(C0402.f1654, 1);
            f1362.append(C0402.f1689, 6);
            f1362.append(C0402.f1690, 7);
            f1362.append(C0402.f1665, 17);
            f1362.append(C0402.f1666, 18);
            f1362.append(C0402.f1667, 19);
            f1362.append(C0402.f1638, 26);
            f1362.append(C0402.f1679, 31);
            f1362.append(C0402.f1680, 32);
            f1362.append(C0402.f1664, 10);
            f1362.append(C0402.f1663, 9);
            f1362.append(C0402.f1693, 13);
            f1362.append(C0402.f1696, 16);
            f1362.append(C0402.f1694, 14);
            f1362.append(C0402.f1691, 11);
            f1362.append(C0402.f1695, 15);
            f1362.append(C0402.f1692, 12);
            f1362.append(C0402.f1687, 38);
            f1362.append(C0402.f1671, 37);
            f1362.append(C0402.f1670, 39);
            f1362.append(C0402.f1685, 40);
            f1362.append(C0402.f1669, 20);
            f1362.append(C0402.f1684, 36);
            f1362.append(C0402.f1662, 5);
            f1362.append(C0402.f1672, 76);
            f1362.append(C0402.f1681, 76);
            f1362.append(C0402.f1675, 76);
            f1362.append(C0402.f1655, 76);
            f1362.append(C0402.f1653, 76);
            f1362.append(C0402.f1641, 23);
            f1362.append(C0402.f1643, 27);
            f1362.append(C0402.f1645, 30);
            f1362.append(C0402.f1646, 8);
            f1362.append(C0402.f1642, 33);
            f1362.append(C0402.f1644, 2);
            f1362.append(C0402.f1639, 22);
            f1362.append(C0402.f1640, 21);
            f1362.append(C0402.f1658, 61);
            f1362.append(C0402.f1661, 62);
            f1362.append(C0402.f1660, 63);
            f1362.append(C0402.f1688, 69);
            f1362.append(C0402.f1668, 70);
            f1362.append(C0402.f1650, 71);
            f1362.append(C0402.f1648, 72);
            f1362.append(C0402.f1649, 73);
            f1362.append(C0402.f1652, 74);
            f1362.append(C0402.f1647, 75);
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m1265(C0393 c0393) {
            this.f1363 = c0393.f1363;
            this.f1379 = c0393.f1379;
            this.f1377 = c0393.f1377;
            this.f1381 = c0393.f1381;
            this.f1383 = c0393.f1383;
            this.f1385 = c0393.f1385;
            this.f1387 = c0393.f1387;
            this.f1389 = c0393.f1389;
            this.f1391 = c0393.f1391;
            this.f1393 = c0393.f1393;
            this.f1395 = c0393.f1395;
            this.f1397 = c0393.f1397;
            this.f1399 = c0393.f1399;
            this.f1401 = c0393.f1401;
            this.f1403 = c0393.f1403;
            this.f1405 = c0393.f1405;
            this.f1407 = c0393.f1407;
            this.f1409 = c0393.f1409;
            this.f1411 = c0393.f1411;
            this.f1413 = c0393.f1413;
            this.f1415 = c0393.f1415;
            this.f1417 = c0393.f1417;
            this.f1419 = c0393.f1419;
            this.f1421 = c0393.f1421;
            this.f1423 = c0393.f1423;
            this.f1424 = c0393.f1424;
            this.f1408 = c0393.f1408;
            this.f1410 = c0393.f1410;
            this.f1364 = c0393.f1364;
            this.f1380 = c0393.f1380;
            this.f1378 = c0393.f1378;
            this.f1384 = c0393.f1384;
            this.f1382 = c0393.f1382;
            this.f1404 = c0393.f1404;
            this.f1386 = c0393.f1386;
            this.f1390 = c0393.f1390;
            this.f1388 = c0393.f1388;
            this.f1394 = c0393.f1394;
            this.f1392 = c0393.f1392;
            this.f1398 = c0393.f1398;
            this.f1396 = c0393.f1396;
            this.f1400 = c0393.f1400;
            this.f1414 = c0393.f1414;
            this.f1402 = c0393.f1402;
            this.f1412 = c0393.f1412;
            this.f1416 = c0393.f1416;
            this.f1418 = c0393.f1418;
            this.f1420 = c0393.f1420;
            this.f1406 = c0393.f1406;
            this.f1422 = c0393.f1422;
            this.f1365 = c0393.f1365;
            this.f1366 = c0393.f1366;
            this.f1367 = c0393.f1367;
            this.f1368 = c0393.f1368;
            this.f1369 = c0393.f1369;
            this.f1370 = c0393.f1370;
            this.f1373 = c0393.f1373;
            int[] iArr = c0393.f1371;
            if (iArr != null) {
                this.f1371 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f1371 = null;
            }
            this.f1372 = c0393.f1372;
            this.f1374 = c0393.f1374;
            this.f1375 = c0393.f1375;
            this.f1376 = c0393.f1376;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m1266(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0402.f1637);
            this.f1377 = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                int i2 = f1362.get(index);
                if (i2 == 80) {
                    this.f1374 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1374);
                } else if (i2 != 81) {
                    switch (i2) {
                        case 1:
                            this.f1405 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1405);
                            break;
                        case 2:
                            this.f1382 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1382);
                            break;
                        case 3:
                            this.f1403 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1403);
                            break;
                        case 4:
                            this.f1401 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1401);
                            break;
                        case 5:
                            this.f1419 = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.f1408 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1408);
                            break;
                        case 7:
                            this.f1410 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1410);
                            break;
                        case 8:
                            if (Build.VERSION.SDK_INT >= 17) {
                                this.f1404 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1404);
                            }
                            break;
                        case 9:
                            this.f1413 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1413);
                            break;
                        case 10:
                            this.f1411 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1411);
                            break;
                        case 11:
                            this.f1392 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1392);
                            break;
                        case 12:
                            this.f1398 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1398);
                            break;
                        case 13:
                            this.f1390 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1390);
                            break;
                        case 14:
                            this.f1394 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1394);
                            break;
                        case 15:
                            this.f1396 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1396);
                            break;
                        case 16:
                            this.f1388 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1388);
                            break;
                        case 17:
                            this.f1383 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1383);
                            break;
                        case 18:
                            this.f1385 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1385);
                            break;
                        case 19:
                            this.f1387 = typedArrayObtainStyledAttributes.getFloat(index, this.f1387);
                            break;
                        case 20:
                            this.f1415 = typedArrayObtainStyledAttributes.getFloat(index, this.f1415);
                            break;
                        case 21:
                            this.f1381 = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1381);
                            break;
                        case 22:
                            this.f1379 = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1379);
                            break;
                        case 23:
                            this.f1380 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1380);
                            break;
                        case 24:
                            this.f1389 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1389);
                            break;
                        case 25:
                            this.f1391 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1391);
                            break;
                        case 26:
                            this.f1364 = typedArrayObtainStyledAttributes.getInt(index, this.f1364);
                            break;
                        case 27:
                            this.f1378 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1378);
                            break;
                        case 28:
                            this.f1393 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1393);
                            break;
                        case 29:
                            this.f1395 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1395);
                            break;
                        case 30:
                            if (Build.VERSION.SDK_INT >= 17) {
                                this.f1386 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1386);
                            }
                            break;
                        case 31:
                            this.f1407 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1407);
                            break;
                        case 32:
                            this.f1409 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1409);
                            break;
                        case 33:
                            this.f1384 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1384);
                            break;
                        case 34:
                            this.f1399 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1399);
                            break;
                        case 35:
                            this.f1397 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1397);
                            break;
                        case 36:
                            this.f1417 = typedArrayObtainStyledAttributes.getFloat(index, this.f1417);
                            break;
                        case 37:
                            this.f1414 = typedArrayObtainStyledAttributes.getFloat(index, this.f1414);
                            break;
                        case 38:
                            this.f1400 = typedArrayObtainStyledAttributes.getFloat(index, this.f1400);
                            break;
                        case 39:
                            this.f1402 = typedArrayObtainStyledAttributes.getInt(index, this.f1402);
                            break;
                        case 40:
                            this.f1412 = typedArrayObtainStyledAttributes.getInt(index, this.f1412);
                            break;
                        default:
                            switch (i2) {
                                case 54:
                                    this.f1416 = typedArrayObtainStyledAttributes.getInt(index, this.f1416);
                                    break;
                                case 55:
                                    this.f1418 = typedArrayObtainStyledAttributes.getInt(index, this.f1418);
                                    break;
                                case 56:
                                    this.f1420 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1420);
                                    break;
                                case 57:
                                    this.f1406 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1406);
                                    break;
                                case 58:
                                    this.f1422 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1422);
                                    break;
                                case 59:
                                    this.f1365 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1365);
                                    break;
                                default:
                                    switch (i2) {
                                        case 61:
                                            this.f1421 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1421);
                                            break;
                                        case 62:
                                            this.f1423 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1423);
                                            break;
                                        case 63:
                                            this.f1424 = typedArrayObtainStyledAttributes.getFloat(index, this.f1424);
                                            break;
                                        default:
                                            switch (i2) {
                                                case 69:
                                                    this.f1366 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 70:
                                                    this.f1367 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case 72:
                                                    this.f1368 = typedArrayObtainStyledAttributes.getInt(index, this.f1368);
                                                    break;
                                                case 73:
                                                    this.f1369 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1369);
                                                    break;
                                                case 74:
                                                    this.f1372 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                case 75:
                                                    this.f1376 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1376);
                                                    break;
                                                case 76:
                                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1362.get(index));
                                                    break;
                                                case 77:
                                                    this.f1373 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f1362.get(index));
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.f1375 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1375);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ᐧ$ʽ, reason: contains not printable characters */
    public static class C0394 {

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private static SparseIntArray f1425;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean f1426 = false;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int f1427 = -1;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public String f1428 = null;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public int f1429 = -1;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int f1430 = 0;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public float f1431 = Float.NaN;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public float f1432 = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1425 = sparseIntArray;
            sparseIntArray.append(C0402.f1708, 1);
            f1425.append(C0402.f1710, 2);
            f1425.append(C0402.f1711, 3);
            f1425.append(C0402.f1707, 4);
            f1425.append(C0402.f1706, 5);
            f1425.append(C0402.f1709, 6);
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m1267(C0394 c0394) {
            this.f1426 = c0394.f1426;
            this.f1427 = c0394.f1427;
            this.f1428 = c0394.f1428;
            this.f1429 = c0394.f1429;
            this.f1430 = c0394.f1430;
            this.f1432 = c0394.f1432;
            this.f1431 = c0394.f1431;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m1268(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0402.f1705);
            this.f1426 = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (f1425.get(index)) {
                    case 1:
                        this.f1432 = typedArrayObtainStyledAttributes.getFloat(index, this.f1432);
                        break;
                    case 2:
                        this.f1429 = typedArrayObtainStyledAttributes.getInt(index, this.f1429);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f1428 = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f1428 = C4145.f11185[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f1430 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f1427 = C0391.m1246(typedArrayObtainStyledAttributes, index, this.f1427);
                        break;
                    case 6:
                        this.f1431 = typedArrayObtainStyledAttributes.getFloat(index, this.f1431);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ᐧ$ʾ, reason: contains not printable characters */
    public static class C0395 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean f1433 = false;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int f1434 = 0;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int f1435 = 0;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public float f1436 = 1.0f;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public float f1437 = Float.NaN;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m1269(C0395 c0395) {
            this.f1433 = c0395.f1433;
            this.f1434 = c0395.f1434;
            this.f1436 = c0395.f1436;
            this.f1437 = c0395.f1437;
            this.f1435 = c0395.f1435;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m1270(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0402.f1721);
            this.f1433 = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == C0402.f1723) {
                    this.f1436 = typedArrayObtainStyledAttributes.getFloat(index, this.f1436);
                } else if (index == C0402.f1722) {
                    this.f1434 = typedArrayObtainStyledAttributes.getInt(index, this.f1434);
                    this.f1434 = C0391.f1351[this.f1434];
                } else if (index == C0402.f1725) {
                    this.f1435 = typedArrayObtainStyledAttributes.getInt(index, this.f1435);
                } else if (index == C0402.f1724) {
                    this.f1437 = typedArrayObtainStyledAttributes.getFloat(index, this.f1437);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ᐧ$ʿ, reason: contains not printable characters */
    public static class C0396 {

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        private static SparseIntArray f1438;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean f1439 = false;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public float f1440 = 0.0f;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public float f1441 = 0.0f;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public float f1442 = 0.0f;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public float f1443 = 1.0f;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public float f1444 = 1.0f;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public float f1445 = Float.NaN;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public float f1446 = Float.NaN;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public float f1447 = 0.0f;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public float f1448 = 0.0f;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public float f1449 = 0.0f;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public boolean f1450 = false;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public float f1451 = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1438 = sparseIntArray;
            sparseIntArray.append(C0402.f1747, 1);
            f1438.append(C0402.f1748, 2);
            f1438.append(C0402.f1749, 3);
            f1438.append(C0402.f1745, 4);
            f1438.append(C0402.f1746, 5);
            f1438.append(C0402.f1741, 6);
            f1438.append(C0402.f1742, 7);
            f1438.append(C0402.f1743, 8);
            f1438.append(C0402.f1744, 9);
            f1438.append(C0402.f1750, 10);
            f1438.append(C0402.f1751, 11);
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m1271(C0396 c0396) {
            this.f1439 = c0396.f1439;
            this.f1440 = c0396.f1440;
            this.f1441 = c0396.f1441;
            this.f1442 = c0396.f1442;
            this.f1443 = c0396.f1443;
            this.f1444 = c0396.f1444;
            this.f1445 = c0396.f1445;
            this.f1446 = c0396.f1446;
            this.f1447 = c0396.f1447;
            this.f1448 = c0396.f1448;
            this.f1449 = c0396.f1449;
            this.f1450 = c0396.f1450;
            this.f1451 = c0396.f1451;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m1272(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0402.f1739);
            this.f1439 = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (f1438.get(index)) {
                    case 1:
                        this.f1440 = typedArrayObtainStyledAttributes.getFloat(index, this.f1440);
                        break;
                    case 2:
                        this.f1441 = typedArrayObtainStyledAttributes.getFloat(index, this.f1441);
                        break;
                    case 3:
                        this.f1442 = typedArrayObtainStyledAttributes.getFloat(index, this.f1442);
                        break;
                    case 4:
                        this.f1443 = typedArrayObtainStyledAttributes.getFloat(index, this.f1443);
                        break;
                    case 5:
                        this.f1444 = typedArrayObtainStyledAttributes.getFloat(index, this.f1444);
                        break;
                    case 6:
                        this.f1445 = typedArrayObtainStyledAttributes.getDimension(index, this.f1445);
                        break;
                    case 7:
                        this.f1446 = typedArrayObtainStyledAttributes.getDimension(index, this.f1446);
                        break;
                    case 8:
                        this.f1447 = typedArrayObtainStyledAttributes.getDimension(index, this.f1447);
                        break;
                    case 9:
                        this.f1448 = typedArrayObtainStyledAttributes.getDimension(index, this.f1448);
                        break;
                    case 10:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.f1449 = typedArrayObtainStyledAttributes.getDimension(index, this.f1449);
                        }
                        break;
                    case 11:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.f1450 = true;
                            this.f1451 = typedArrayObtainStyledAttributes.getDimension(index, this.f1451);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1352 = sparseIntArray;
        sparseIntArray.append(C0402.f1493, 25);
        f1352.append(C0402.f1494, 26);
        f1352.append(C0402.f1498, 29);
        f1352.append(C0402.f1499, 30);
        f1352.append(C0402.f1505, 36);
        f1352.append(C0402.f1504, 35);
        f1352.append(C0402.f1475, 4);
        f1352.append(C0402.f1474, 3);
        f1352.append(C0402.f1472, 1);
        f1352.append(C0402.f1513, 6);
        f1352.append(C0402.f1514, 7);
        f1352.append(C0402.f1482, 17);
        f1352.append(C0402.f1483, 18);
        f1352.append(C0402.f1484, 19);
        f1352.append(C0402.f1776, 27);
        f1352.append(C0402.f1500, 32);
        f1352.append(C0402.f1501, 33);
        f1352.append(C0402.f1481, 10);
        f1352.append(C0402.f1480, 9);
        f1352.append(C0402.f1517, 13);
        f1352.append(C0402.f1520, 16);
        f1352.append(C0402.f1518, 14);
        f1352.append(C0402.f1515, 11);
        f1352.append(C0402.f1519, 15);
        f1352.append(C0402.f1516, 12);
        f1352.append(C0402.f1508, 40);
        f1352.append(C0402.f1491, 39);
        f1352.append(C0402.f1490, 41);
        f1352.append(C0402.f1507, 42);
        f1352.append(C0402.f1489, 20);
        f1352.append(C0402.f1506, 37);
        f1352.append(C0402.f1479, 5);
        f1352.append(C0402.f1492, 82);
        f1352.append(C0402.f1503, 82);
        f1352.append(C0402.f1496, 82);
        f1352.append(C0402.f1473, 82);
        f1352.append(C0402.f1471, 82);
        f1352.append(C0402.f1786, 24);
        f1352.append(C0402.f1789, 28);
        f1352.append(C0402.f1713, 31);
        f1352.append(C0402.f1686, 8);
        f1352.append(C0402.f1788, 34);
        f1352.append(C0402.f1773, 2);
        f1352.append(C0402.f1782, 23);
        f1352.append(C0402.f1784, 21);
        f1352.append(C0402.f1780, 22);
        f1352.append(C0402.f1775, 43);
        f1352.append(C0402.f1740, 44);
        f1352.append(C0402.f1659, 45);
        f1352.append(C0402.f1632, 46);
        f1352.append(C0402.f1605, 60);
        f1352.append(C0402.f1551, 47);
        f1352.append(C0402.f1769, 48);
        f1352.append(C0402.f1470, 49);
        f1352.append(C0402.f1524, 50);
        f1352.append(C0402.f1497, 51);
        f1352.append(C0402.f1578, 52);
        f1352.append(C0402.f1763, 53);
        f1352.append(C0402.f1509, 54);
        f1352.append(C0402.f1485, 55);
        f1352.append(C0402.f1510, 56);
        f1352.append(C0402.f1486, 57);
        f1352.append(C0402.f1511, 58);
        f1352.append(C0402.f1487, 59);
        f1352.append(C0402.f1476, 61);
        f1352.append(C0402.f1478, 62);
        f1352.append(C0402.f1477, 63);
        f1352.append(C0402.f1765, 64);
        f1352.append(C0402.f1526, 65);
        f1352.append(C0402.f1785, 66);
        f1352.append(C0402.f1527, 67);
        f1352.append(C0402.f1523, 79);
        f1352.append(C0402.f1778, 38);
        f1352.append(C0402.f1522, 68);
        f1352.append(C0402.f1512, 69);
        f1352.append(C0402.f1488, 70);
        f1352.append(C0402.f1781, 71);
        f1352.append(C0402.f1767, 72);
        f1352.append(C0402.f1777, 73);
        f1352.append(C0402.f1783, 74);
        f1352.append(C0402.f1779, 75);
        f1352.append(C0402.f1525, 76);
        f1352.append(C0402.f1502, 77);
        f1352.append(C0402.f1528, 78);
        f1352.append(C0402.f1787, 80);
        f1352.append(C0402.f1771, 81);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int[] m1243(View view, String str) {
        int iIntValue;
        Object objM1196;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            try {
                iIntValue = C0401.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objM1196 = ((ConstraintLayout) view.getParent()).m1196(0, strTrim)) != null && (objM1196 instanceof Integer)) {
                iIntValue = ((Integer) objM1196).intValue();
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private C0392 m1244(Context context, AttributeSet attributeSet) {
        C0392 c0392 = new C0392();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0402.f1774);
        m1247(context, c0392, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return c0392;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private C0392 m1245(int i) {
        if (!this.f1355.containsKey(Integer.valueOf(i))) {
            this.f1355.put(Integer.valueOf(i), new C0392());
        }
        return this.f1355.get(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static int m1246(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m1247(Context context, C0392 c0392, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (index != C0402.f1778 && C0402.f1713 != index && C0402.f1686 != index) {
                c0392.f1358.f1426 = true;
                c0392.f1359.f1377 = true;
                c0392.f1357.f1433 = true;
                c0392.f1360.f1439 = true;
            }
            switch (f1352.get(index)) {
                case 1:
                    C0393 c0393 = c0392.f1359;
                    c0393.f1405 = m1246(typedArray, index, c0393.f1405);
                    break;
                case 2:
                    C0393 c03932 = c0392.f1359;
                    c03932.f1382 = typedArray.getDimensionPixelSize(index, c03932.f1382);
                    break;
                case 3:
                    C0393 c03933 = c0392.f1359;
                    c03933.f1403 = m1246(typedArray, index, c03933.f1403);
                    break;
                case 4:
                    C0393 c03934 = c0392.f1359;
                    c03934.f1401 = m1246(typedArray, index, c03934.f1401);
                    break;
                case 5:
                    c0392.f1359.f1419 = typedArray.getString(index);
                    break;
                case 6:
                    C0393 c03935 = c0392.f1359;
                    c03935.f1408 = typedArray.getDimensionPixelOffset(index, c03935.f1408);
                    break;
                case 7:
                    C0393 c03936 = c0392.f1359;
                    c03936.f1410 = typedArray.getDimensionPixelOffset(index, c03936.f1410);
                    break;
                case 8:
                    if (Build.VERSION.SDK_INT >= 17) {
                        C0393 c03937 = c0392.f1359;
                        c03937.f1404 = typedArray.getDimensionPixelSize(index, c03937.f1404);
                    }
                    break;
                case 9:
                    C0393 c03938 = c0392.f1359;
                    c03938.f1413 = m1246(typedArray, index, c03938.f1413);
                    break;
                case 10:
                    C0393 c03939 = c0392.f1359;
                    c03939.f1411 = m1246(typedArray, index, c03939.f1411);
                    break;
                case 11:
                    C0393 c039310 = c0392.f1359;
                    c039310.f1392 = typedArray.getDimensionPixelSize(index, c039310.f1392);
                    break;
                case 12:
                    C0393 c039311 = c0392.f1359;
                    c039311.f1398 = typedArray.getDimensionPixelSize(index, c039311.f1398);
                    break;
                case 13:
                    C0393 c039312 = c0392.f1359;
                    c039312.f1390 = typedArray.getDimensionPixelSize(index, c039312.f1390);
                    break;
                case 14:
                    C0393 c039313 = c0392.f1359;
                    c039313.f1394 = typedArray.getDimensionPixelSize(index, c039313.f1394);
                    break;
                case 15:
                    C0393 c039314 = c0392.f1359;
                    c039314.f1396 = typedArray.getDimensionPixelSize(index, c039314.f1396);
                    break;
                case 16:
                    C0393 c039315 = c0392.f1359;
                    c039315.f1388 = typedArray.getDimensionPixelSize(index, c039315.f1388);
                    break;
                case 17:
                    C0393 c039316 = c0392.f1359;
                    c039316.f1383 = typedArray.getDimensionPixelOffset(index, c039316.f1383);
                    break;
                case 18:
                    C0393 c039317 = c0392.f1359;
                    c039317.f1385 = typedArray.getDimensionPixelOffset(index, c039317.f1385);
                    break;
                case 19:
                    C0393 c039318 = c0392.f1359;
                    c039318.f1387 = typedArray.getFloat(index, c039318.f1387);
                    break;
                case 20:
                    C0393 c039319 = c0392.f1359;
                    c039319.f1415 = typedArray.getFloat(index, c039319.f1415);
                    break;
                case 21:
                    C0393 c039320 = c0392.f1359;
                    c039320.f1381 = typedArray.getLayoutDimension(index, c039320.f1381);
                    break;
                case 22:
                    C0395 c0395 = c0392.f1357;
                    c0395.f1434 = typedArray.getInt(index, c0395.f1434);
                    C0395 c03952 = c0392.f1357;
                    c03952.f1434 = f1351[c03952.f1434];
                    break;
                case 23:
                    C0393 c039321 = c0392.f1359;
                    c039321.f1379 = typedArray.getLayoutDimension(index, c039321.f1379);
                    break;
                case 24:
                    C0393 c039322 = c0392.f1359;
                    c039322.f1380 = typedArray.getDimensionPixelSize(index, c039322.f1380);
                    break;
                case 25:
                    C0393 c039323 = c0392.f1359;
                    c039323.f1389 = m1246(typedArray, index, c039323.f1389);
                    break;
                case 26:
                    C0393 c039324 = c0392.f1359;
                    c039324.f1391 = m1246(typedArray, index, c039324.f1391);
                    break;
                case 27:
                    C0393 c039325 = c0392.f1359;
                    c039325.f1364 = typedArray.getInt(index, c039325.f1364);
                    break;
                case 28:
                    C0393 c039326 = c0392.f1359;
                    c039326.f1378 = typedArray.getDimensionPixelSize(index, c039326.f1378);
                    break;
                case 29:
                    C0393 c039327 = c0392.f1359;
                    c039327.f1393 = m1246(typedArray, index, c039327.f1393);
                    break;
                case 30:
                    C0393 c039328 = c0392.f1359;
                    c039328.f1395 = m1246(typedArray, index, c039328.f1395);
                    break;
                case 31:
                    if (Build.VERSION.SDK_INT >= 17) {
                        C0393 c039329 = c0392.f1359;
                        c039329.f1386 = typedArray.getDimensionPixelSize(index, c039329.f1386);
                    }
                    break;
                case 32:
                    C0393 c039330 = c0392.f1359;
                    c039330.f1407 = m1246(typedArray, index, c039330.f1407);
                    break;
                case 33:
                    C0393 c039331 = c0392.f1359;
                    c039331.f1409 = m1246(typedArray, index, c039331.f1409);
                    break;
                case 34:
                    C0393 c039332 = c0392.f1359;
                    c039332.f1384 = typedArray.getDimensionPixelSize(index, c039332.f1384);
                    break;
                case 35:
                    C0393 c039333 = c0392.f1359;
                    c039333.f1399 = m1246(typedArray, index, c039333.f1399);
                    break;
                case 36:
                    C0393 c039334 = c0392.f1359;
                    c039334.f1397 = m1246(typedArray, index, c039334.f1397);
                    break;
                case 37:
                    C0393 c039335 = c0392.f1359;
                    c039335.f1417 = typedArray.getFloat(index, c039335.f1417);
                    break;
                case 38:
                    c0392.f1356 = typedArray.getResourceId(index, c0392.f1356);
                    break;
                case 39:
                    C0393 c039336 = c0392.f1359;
                    c039336.f1414 = typedArray.getFloat(index, c039336.f1414);
                    break;
                case 40:
                    C0393 c039337 = c0392.f1359;
                    c039337.f1400 = typedArray.getFloat(index, c039337.f1400);
                    break;
                case 41:
                    C0393 c039338 = c0392.f1359;
                    c039338.f1402 = typedArray.getInt(index, c039338.f1402);
                    break;
                case 42:
                    C0393 c039339 = c0392.f1359;
                    c039339.f1412 = typedArray.getInt(index, c039339.f1412);
                    break;
                case 43:
                    C0395 c03953 = c0392.f1357;
                    c03953.f1436 = typedArray.getFloat(index, c03953.f1436);
                    break;
                case 44:
                    if (Build.VERSION.SDK_INT >= 21) {
                        C0396 c0396 = c0392.f1360;
                        c0396.f1450 = true;
                        c0396.f1451 = typedArray.getDimension(index, c0396.f1451);
                    }
                    break;
                case 45:
                    C0396 c03962 = c0392.f1360;
                    c03962.f1441 = typedArray.getFloat(index, c03962.f1441);
                    break;
                case 46:
                    C0396 c03963 = c0392.f1360;
                    c03963.f1442 = typedArray.getFloat(index, c03963.f1442);
                    break;
                case 47:
                    C0396 c03964 = c0392.f1360;
                    c03964.f1443 = typedArray.getFloat(index, c03964.f1443);
                    break;
                case 48:
                    C0396 c03965 = c0392.f1360;
                    c03965.f1444 = typedArray.getFloat(index, c03965.f1444);
                    break;
                case 49:
                    C0396 c03966 = c0392.f1360;
                    c03966.f1445 = typedArray.getDimension(index, c03966.f1445);
                    break;
                case 50:
                    C0396 c03967 = c0392.f1360;
                    c03967.f1446 = typedArray.getDimension(index, c03967.f1446);
                    break;
                case 51:
                    C0396 c03968 = c0392.f1360;
                    c03968.f1447 = typedArray.getDimension(index, c03968.f1447);
                    break;
                case 52:
                    C0396 c03969 = c0392.f1360;
                    c03969.f1448 = typedArray.getDimension(index, c03969.f1448);
                    break;
                case 53:
                    if (Build.VERSION.SDK_INT >= 21) {
                        C0396 c039610 = c0392.f1360;
                        c039610.f1449 = typedArray.getDimension(index, c039610.f1449);
                    }
                    break;
                case 54:
                    C0393 c039340 = c0392.f1359;
                    c039340.f1416 = typedArray.getInt(index, c039340.f1416);
                    break;
                case 55:
                    C0393 c039341 = c0392.f1359;
                    c039341.f1418 = typedArray.getInt(index, c039341.f1418);
                    break;
                case 56:
                    C0393 c039342 = c0392.f1359;
                    c039342.f1420 = typedArray.getDimensionPixelSize(index, c039342.f1420);
                    break;
                case 57:
                    C0393 c039343 = c0392.f1359;
                    c039343.f1406 = typedArray.getDimensionPixelSize(index, c039343.f1406);
                    break;
                case 58:
                    C0393 c039344 = c0392.f1359;
                    c039344.f1422 = typedArray.getDimensionPixelSize(index, c039344.f1422);
                    break;
                case 59:
                    C0393 c039345 = c0392.f1359;
                    c039345.f1365 = typedArray.getDimensionPixelSize(index, c039345.f1365);
                    break;
                case 60:
                    C0396 c039611 = c0392.f1360;
                    c039611.f1440 = typedArray.getFloat(index, c039611.f1440);
                    break;
                case 61:
                    C0393 c039346 = c0392.f1359;
                    c039346.f1421 = m1246(typedArray, index, c039346.f1421);
                    break;
                case 62:
                    C0393 c039347 = c0392.f1359;
                    c039347.f1423 = typedArray.getDimensionPixelSize(index, c039347.f1423);
                    break;
                case 63:
                    C0393 c039348 = c0392.f1359;
                    c039348.f1424 = typedArray.getFloat(index, c039348.f1424);
                    break;
                case 64:
                    C0394 c0394 = c0392.f1358;
                    c0394.f1427 = m1246(typedArray, index, c0394.f1427);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0392.f1358.f1428 = typedArray.getString(index);
                    } else {
                        c0392.f1358.f1428 = C4145.f11185[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    c0392.f1358.f1430 = typedArray.getInt(index, 0);
                    break;
                case 67:
                    C0394 c03942 = c0392.f1358;
                    c03942.f1432 = typedArray.getFloat(index, c03942.f1432);
                    break;
                case 68:
                    C0395 c03954 = c0392.f1357;
                    c03954.f1437 = typedArray.getFloat(index, c03954.f1437);
                    break;
                case 69:
                    c0392.f1359.f1366 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    c0392.f1359.f1367 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    C0393 c039349 = c0392.f1359;
                    c039349.f1368 = typedArray.getInt(index, c039349.f1368);
                    break;
                case 73:
                    C0393 c039350 = c0392.f1359;
                    c039350.f1369 = typedArray.getDimensionPixelSize(index, c039350.f1369);
                    break;
                case 74:
                    c0392.f1359.f1372 = typedArray.getString(index);
                    break;
                case 75:
                    C0393 c039351 = c0392.f1359;
                    c039351.f1376 = typedArray.getBoolean(index, c039351.f1376);
                    break;
                case 76:
                    C0394 c03943 = c0392.f1358;
                    c03943.f1429 = typedArray.getInt(index, c03943.f1429);
                    break;
                case 77:
                    c0392.f1359.f1373 = typedArray.getString(index);
                    break;
                case 78:
                    C0395 c03955 = c0392.f1357;
                    c03955.f1435 = typedArray.getInt(index, c03955.f1435);
                    break;
                case 79:
                    C0394 c03944 = c0392.f1358;
                    c03944.f1431 = typedArray.getFloat(index, c03944.f1431);
                    break;
                case 80:
                    C0393 c039352 = c0392.f1359;
                    c039352.f1374 = typedArray.getBoolean(index, c039352.f1374);
                    break;
                case 81:
                    C0393 c039353 = c0392.f1359;
                    c039353.f1375 = typedArray.getBoolean(index, c039353.f1375);
                    break;
                case 82:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1352.get(index));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f1352.get(index));
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m1248(ConstraintLayout constraintLayout) {
        m1249(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    void m1249(ConstraintLayout constraintLayout, boolean z) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f1355.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.f1355.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + C4147.m9181(childAt));
            } else {
                if (this.f1354 && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f1355.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        C0392 c0392 = this.f1355.get(Integer.valueOf(id));
                        if (childAt instanceof Barrier) {
                            c0392.f1359.f1370 = 1;
                        }
                        int i2 = c0392.f1359.f1370;
                        if (i2 != -1 && i2 == 1) {
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(c0392.f1359.f1368);
                            barrier.setMargin(c0392.f1359.f1369);
                            barrier.setAllowsGoneWidget(c0392.f1359.f1376);
                            C0393 c0393 = c0392.f1359;
                            int[] iArr = c0393.f1371;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = c0393.f1372;
                                if (str != null) {
                                    c0393.f1371 = m1243(barrier, str);
                                    barrier.setReferencedIds(c0392.f1359.f1371);
                                }
                            }
                        }
                        ConstraintLayout.C0368 c0368 = (ConstraintLayout.C0368) childAt.getLayoutParams();
                        c0368.m1205();
                        c0392.m1263(c0368);
                        if (z) {
                            C0371.m1211(childAt, c0392.f1361);
                        }
                        childAt.setLayoutParams(c0368);
                        C0395 c0395 = c0392.f1357;
                        if (c0395.f1435 == 0) {
                            childAt.setVisibility(c0395.f1434);
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 >= 17) {
                            childAt.setAlpha(c0392.f1357.f1436);
                            childAt.setRotation(c0392.f1360.f1440);
                            childAt.setRotationX(c0392.f1360.f1441);
                            childAt.setRotationY(c0392.f1360.f1442);
                            childAt.setScaleX(c0392.f1360.f1443);
                            childAt.setScaleY(c0392.f1360.f1444);
                            if (!Float.isNaN(c0392.f1360.f1445)) {
                                childAt.setPivotX(c0392.f1360.f1445);
                            }
                            if (!Float.isNaN(c0392.f1360.f1446)) {
                                childAt.setPivotY(c0392.f1360.f1446);
                            }
                            childAt.setTranslationX(c0392.f1360.f1447);
                            childAt.setTranslationY(c0392.f1360.f1448);
                            if (i3 >= 21) {
                                childAt.setTranslationZ(c0392.f1360.f1449);
                                C0396 c0396 = c0392.f1360;
                                if (c0396.f1450) {
                                    childAt.setElevation(c0396.f1451);
                                }
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            C0392 c03922 = this.f1355.get(num);
            int i4 = c03922.f1359.f1370;
            if (i4 != -1 && i4 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                C0393 c03932 = c03922.f1359;
                int[] iArr2 = c03932.f1371;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = c03932.f1372;
                    if (str2 != null) {
                        c03932.f1371 = m1243(barrier2, str2);
                        barrier2.setReferencedIds(c03922.f1359.f1371);
                    }
                }
                barrier2.setType(c03922.f1359.f1368);
                barrier2.setMargin(c03922.f1359.f1369);
                ConstraintLayout.C0368 c0368GenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.m1226();
                c03922.m1263(c0368GenerateDefaultLayoutParams);
                constraintLayout.addView(barrier2, c0368GenerateDefaultLayoutParams);
            }
            if (c03922.f1359.f1363) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.C0368 c0368GenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                c03922.m1263(c0368GenerateDefaultLayoutParams2);
                constraintLayout.addView(guideline, c0368GenerateDefaultLayoutParams2);
            }
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m1250(int i, int i2) {
        if (this.f1355.containsKey(Integer.valueOf(i))) {
            C0392 c0392 = this.f1355.get(Integer.valueOf(i));
            switch (i2) {
                case 1:
                    C0393 c0393 = c0392.f1359;
                    c0393.f1391 = -1;
                    c0393.f1389 = -1;
                    c0393.f1380 = -1;
                    c0393.f1390 = -1;
                    return;
                case 2:
                    C0393 c03932 = c0392.f1359;
                    c03932.f1395 = -1;
                    c03932.f1393 = -1;
                    c03932.f1378 = -1;
                    c03932.f1394 = -1;
                    return;
                case 3:
                    C0393 c03933 = c0392.f1359;
                    c03933.f1399 = -1;
                    c03933.f1397 = -1;
                    c03933.f1384 = -1;
                    c03933.f1388 = -1;
                    return;
                case 4:
                    C0393 c03934 = c0392.f1359;
                    c03934.f1401 = -1;
                    c03934.f1403 = -1;
                    c03934.f1382 = -1;
                    c03934.f1392 = -1;
                    return;
                case 5:
                    c0392.f1359.f1405 = -1;
                    return;
                case 6:
                    C0393 c03935 = c0392.f1359;
                    c03935.f1407 = -1;
                    c03935.f1409 = -1;
                    c03935.f1386 = -1;
                    c03935.f1396 = -1;
                    return;
                case 7:
                    C0393 c03936 = c0392.f1359;
                    c03936.f1411 = -1;
                    c03936.f1413 = -1;
                    c03936.f1404 = -1;
                    c03936.f1398 = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m1251(Context context, int i) {
        m1252((ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null));
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m1252(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f1355.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.C0368 c0368 = (ConstraintLayout.C0368) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f1354 && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f1355.containsKey(Integer.valueOf(id))) {
                this.f1355.put(Integer.valueOf(id), new C0392());
            }
            C0392 c0392 = this.f1355.get(Integer.valueOf(id));
            c0392.f1361 = C0371.m1209(this.f1353, childAt);
            c0392.m1260(id, c0368);
            c0392.f1357.f1434 = childAt.getVisibility();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 17) {
                c0392.f1357.f1436 = childAt.getAlpha();
                c0392.f1360.f1440 = childAt.getRotation();
                c0392.f1360.f1441 = childAt.getRotationX();
                c0392.f1360.f1442 = childAt.getRotationY();
                c0392.f1360.f1443 = childAt.getScaleX();
                c0392.f1360.f1444 = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    C0396 c0396 = c0392.f1360;
                    c0396.f1445 = pivotX;
                    c0396.f1446 = pivotY;
                }
                c0392.f1360.f1447 = childAt.getTranslationX();
                c0392.f1360.f1448 = childAt.getTranslationY();
                if (i2 >= 21) {
                    c0392.f1360.f1449 = childAt.getTranslationZ();
                    C0396 c03962 = c0392.f1360;
                    if (c03962.f1450) {
                        c03962.f1451 = childAt.getElevation();
                    }
                }
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                c0392.f1359.f1376 = barrier.m1186();
                c0392.f1359.f1371 = barrier.getReferencedIds();
                c0392.f1359.f1368 = barrier.getType();
                c0392.f1359.f1369 = barrier.getMargin();
            }
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m1253(C0397 c0397) {
        int childCount = c0397.getChildCount();
        this.f1355.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = c0397.getChildAt(i);
            C0397.C0398 c0398 = (C0397.C0398) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f1354 && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f1355.containsKey(Integer.valueOf(id))) {
                this.f1355.put(Integer.valueOf(id), new C0392());
            }
            C0392 c0392 = this.f1355.get(Integer.valueOf(id));
            if (childAt instanceof AbstractC0377) {
                c0392.m1262((AbstractC0377) childAt, id, c0398);
            }
            c0392.m1261(id, c0398);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m1254(int i, int i2, int i3, float f) {
        C0393 c0393 = m1245(i).f1359;
        c0393.f1421 = i2;
        c0393.f1423 = i3;
        c0393.f1424 = f;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m1255(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    C0392 c0392M1244 = m1244(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        c0392M1244.f1359.f1363 = true;
                    }
                    this.f1355.put(Integer.valueOf(c0392M1244.f1356), c0392M1244);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x017d, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0095  */
    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1256(android.content.Context r9, org.xmlpull.v1.XmlPullParser r10) {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.C0391.m1256(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }
}
