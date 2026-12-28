package com.samsung.android.app.smartcapture.baseutil.scrollcapture.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.baseutil.log.Assert;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class SettingManager {

    /* JADX INFO: renamed from: e */
    public static SettingManager f13379e;

    /* JADX INFO: renamed from: a */
    public Context f13380a;

    /* JADX INFO: renamed from: b */
    public HashMap f13381b = new HashMap();

    /* JADX INFO: renamed from: c */
    public String f13382c;

    /* JADX INFO: renamed from: d */
    public long f13383d;

    private SettingManager() {
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    /* JADX WARN: Code duplicated, block: B:24:0x0086  */
    /* JADX WARN: Code duplicated, block: B:25:0x0093  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9 A[LOOP:1: B:28:0x00be->B:37:0x00e9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x012e  */
    /* JADX WARN: Code duplicated, block: B:52:0x014a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0153  */
    /* JADX WARN: Code duplicated, block: B:55:0x0156  */
    /* JADX WARN: Code duplicated, block: B:58:0x015b  */
    /* JADX WARN: Code duplicated, block: B:59:0x015e  */
    /* JADX WARN: Code duplicated, block: B:67:0x018e  */
    /* JADX WARN: Code duplicated, block: B:79:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00c4 A[EDGE_INSN: B:83:0x00c4->B:30:0x00c4 BREAK  A[LOOP:1: B:28:0x00be->B:37:0x00e9], SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0093, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public static SettingManager m6622b(Context context) {
        SettingManager settingManager;
        String strM6623a;
        File file;
        File file2;
        int length;
        FileInputStream fileInputStream;
        byte[] bArr;
        byte[] bArr2;
        int i11;
        int i12;
        boolean z9;
        int i13;
        String strReplace;
        String[] strArrSplit;
        String str;
        String str2;
        if (f13379e == null) {
            f13379e = new SettingManager();
        }
        f13379e.f13380a = context.getApplicationContext();
        SettingManager settingManager2 = f13379e;
        if (!TextUtils.equals(settingManager2.m6623a(), settingManager2.f13382c)) {
            Log.m6501a("SettingManager", "getInstance : Setting file modified");
            settingManager = f13379e;
            strM6623a = settingManager.m6623a();
            HashMap map = new HashMap();
            if (strM6623a != null) {
                Log.m6501a("SettingManager", "load : ".concat(strM6623a));
                settingManager.f13383d = 0L;
                settingManager.f13382c = null;
                file = new File(strM6623a);
                if (file.exists()) {
                    ArrayList arrayList = ScrollCaptureUtils.f13371a;
                    file2 = new File(strM6623a);
                    if (file2.exists()) {
                        length = (int) file2.length();
                        Log.m6501a("ScrollCaptureUtils", "readBinaryFile : " + strM6623a + ArcCommonLog.TAG_COMMA + length + "Bytes");
                        fileInputStream = new FileInputStream(strM6623a);
                        bArr2 = new byte[length];
                        i11 = 0;
                        while (true) {
                            i12 = fileInputStream.read(bArr2);
                            if (i12 <= 0) {
                                break;
                                break;
                            }
                            i11 += i12;
                        }
                        fileInputStream.close();
                        if (i11 == length) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        Assert.m6494b("ReadLen=" + i11 + ", FileLen=" + length, z9);
                        bArr = bArr2;
                    } else {
                        Log.m6502b("ScrollCaptureUtils", "readBinaryFile : File not exists - ".concat(strM6623a));
                        bArr = new byte[0];
                    }
                    settingManager.f13383d = file.lastModified();
                    settingManager.f13382c = strM6623a;
                    for (String str3 : new String(bArr, StandardCharsets.UTF_8).split("\n")) {
                        strReplace = str3.replace("\r", "").replace(" ", "").replace("\t", "");
                        if (!TextUtils.isEmpty(strReplace)) {
                            strArrSplit = strReplace.split("=");
                            if (strArrSplit.length >= 1) {
                                str = strArrSplit[0];
                            } else {
                                str = null;
                            }
                            if (strArrSplit.length >= 2) {
                                str2 = strArrSplit[1];
                            } else {
                                str2 = null;
                            }
                            if (str == null) {
                            }
                        }
                    }
                } else {
                    Log.m6501a("SettingManager", "load : Setting file not exists.");
                }
            }
            settingManager.f13381b = map;
        } else if (settingManager2.f13382c != null) {
            File file3 = new File(settingManager2.f13382c);
            if (!file3.exists() ? settingManager2.f13383d != 0 : settingManager2.f13383d != file3.lastModified()) {
                Log.m6501a("SettingManager", "getInstance : Setting file modified");
                settingManager = f13379e;
                strM6623a = settingManager.m6623a();
                HashMap map2 = new HashMap();
                if (strM6623a != null) {
                    Log.m6501a("SettingManager", "load : ".concat(strM6623a));
                    settingManager.f13383d = 0L;
                    settingManager.f13382c = null;
                    file = new File(strM6623a);
                    if (file.exists()) {
                        ArrayList arrayList2 = ScrollCaptureUtils.f13371a;
                        file2 = new File(strM6623a);
                        if (file2.exists()) {
                            Log.m6502b("ScrollCaptureUtils", "readBinaryFile : File not exists - ".concat(strM6623a));
                            bArr = new byte[0];
                        } else {
                            length = (int) file2.length();
                            Log.m6501a("ScrollCaptureUtils", "readBinaryFile : " + strM6623a + ArcCommonLog.TAG_COMMA + length + "Bytes");
                            try {
                                fileInputStream = new FileInputStream(strM6623a);
                                try {
                                    bArr2 = new byte[length];
                                    i11 = 0;
                                    while (true) {
                                        i12 = fileInputStream.read(bArr2);
                                        if (i12 <= 0) {
                                            break;
                                        }
                                        i11 += i12;
                                    }
                                    fileInputStream.close();
                                    if (i11 == length) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    Assert.m6494b("ReadLen=" + i11 + ", FileLen=" + length, z9);
                                    bArr = bArr2;
                                } catch (IOException e2) {
                                    e = e2;
                                    Log.m6502b("ScrollCaptureUtils", "readBinaryFile : e = " + e);
                                    Log.m6502b("ScrollCaptureUtils", e.toString());
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                        } catch (IOException e11) {
                                            Log.m6502b("ScrollCaptureUtils", e11.toString());
                                        }
                                    }
                                    bArr = new byte[0];
                                }
                            } catch (IOException e12) {
                                e = e12;
                                fileInputStream = null;
                            }
                        }
                        settingManager.f13383d = file.lastModified();
                        settingManager.f13382c = strM6623a;
                        while (i13 < r2.length) {
                            strReplace = str3.replace("\r", "").replace(" ", "").replace("\t", "");
                            if (!TextUtils.isEmpty(strReplace)) {
                                strArrSplit = strReplace.split("=");
                                if (strArrSplit.length >= 1) {
                                    str = strArrSplit[0];
                                } else {
                                    str = null;
                                }
                                if (strArrSplit.length >= 2) {
                                    str2 = strArrSplit[1];
                                } else {
                                    str2 = null;
                                }
                                if (str == null && !str.startsWith(";") && !str.startsWith("//")) {
                                    Log.m6501a("SettingManager", "load : " + str + " = " + str2);
                                    map2.put(str, str2);
                                }
                            }
                        }
                    } else {
                        Log.m6501a("SettingManager", "load : Setting file not exists.");
                    }
                }
                settingManager.f13381b = map2;
            }
        }
        return f13379e;
    }

    /* JADX INFO: renamed from: a */
    public final String m6623a() {
        String string = this.f13380a.getSharedPreferences("custom_settings", 0).getString("customSettingFilePathName", null);
        if (TextUtils.isEmpty(string)) {
            string = null;
        }
        if (!TextUtils.isEmpty(string) && !new File(string).exists()) {
            SharedPreferences.Editor editorEdit = this.f13380a.getSharedPreferences("custom_settings", 0).edit();
            if (TextUtils.isEmpty(null)) {
                editorEdit.remove("customSettingFilePathName");
            } else {
                editorEdit.putString("customSettingFilePathName", null);
            }
            editorEdit.apply();
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            string = new File("/data/local/tmp").getAbsolutePath() + "/scroll_capture_settings.txt";
            if (!new File(string).exists()) {
                string = null;
            }
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }
}
