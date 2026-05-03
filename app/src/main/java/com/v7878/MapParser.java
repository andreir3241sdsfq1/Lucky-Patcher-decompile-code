package com.v7878;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037.C2604;

/* JADX INFO: loaded from: classes.dex */
public class MapParser {
    private static final String PATTERN = "(?<start>[0-9A-Fa-f]+)-(?<end>[0-9A-Fa-f]+)\\s+(?<perms>[rwxsp\\-]{4})\\s+(?<offset>[0-9A-Fa-f]+)\\s+(?<dev>[0-9A-Fa-f]+:[0-9A-Fa-f]+)\\s+(?<inode>[0-9]+)\\s+(?<path>%s)";

    public static boolean copyMap(String str, File file) {
        File file2 = new File(String.format("/proc/%s/maps", str));
        if (!file2.isFile()) {
            throw new IllegalArgumentException("file " + file2 + " does not exist");
        }
        if (file2.isFile()) {
            try {
                C2604.m7317(Files.readAllBytes(file2.toPath()), file);
                return true;
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        throw new IllegalArgumentException("file " + file2 + " does not exist");
    }

    public static long findOffset(List<MMapEntry> list, long j) {
        long j2 = list.get(0).start + j;
        for (MMapEntry mMapEntry : list) {
            long j3 = mMapEntry.start;
            if (j2 >= j3 && j2 < mMapEntry.end) {
                return mMapEntry.offset + (j2 - j3);
            }
        }
        return -1L;
    }

    public static List<MMapEntry> readMMap(String str, String str2) {
        File file = new File(String.format("/proc/%s/maps", str2));
        if (!file.isFile()) {
            throw new IllegalArgumentException("file " + file + " does not exist");
        }
        try {
            String str3 = new String(Files.readAllBytes(file.toPath()));
            ArrayList arrayList = new ArrayList();
            Matcher matcher = Pattern.compile(String.format(PATTERN, str)).matcher(str3);
            while (matcher.find()) {
                long j = Long.parseLong(matcher.group("start"), 16);
                long j2 = Long.parseLong(matcher.group("end"), 16);
                long j3 = Long.parseLong(matcher.group("offset"), 16);
                String strGroup = matcher.group("path");
                System.out.println("start:" + j + " end:" + j2 + " offset:" + j3);
                arrayList.add(new MMapEntry(j, j2, j3, strGroup));
            }
            return arrayList;
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }
}
