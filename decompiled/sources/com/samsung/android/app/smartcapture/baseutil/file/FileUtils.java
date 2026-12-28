package com.samsung.android.app.smartcapture.baseutil.file;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.StatFs;
import android.os.storage.StorageManager;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public abstract class FileUtils {
    /* JADX INFO: renamed from: a */
    public static boolean m6399a() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().toString());
        return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong() > ((long) 20971520);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6400b(String str, String str2) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(str2);
                try {
                    byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_FORMULA];
                    while (true) {
                        int i11 = fileInputStream.read(bArr, 0, SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
                        if (i11 == -1) {
                            fileOutputStream.close();
                            fileInputStream.close();
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i11);
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                fileInputStream.close();
                throw th5;
            }
        } catch (Exception e2) {
            Log.m6502b("FileUtils", e2.toString());
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6401c(String str) {
        File file = new File(str);
        if (file.exists()) {
            return true;
        }
        Log.m6504d("FileUtils", "Create folder path " + str);
        return file.mkdirs();
    }

    /* JADX INFO: renamed from: d */
    public static String m6402d(Context context, String str, long j11, String str2, String str3) {
        String strM6422e = MediaSaveUtil.m6422e(context);
        return AbstractC0073a.m167s(AbstractC0073a.m170v(strM6422e), File.separator, AbstractC10177l0.m19442h(m6412n(j11, str, str2), ".", str3));
    }

    /* JADX INFO: renamed from: e */
    public static String m6403e(Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir == null) {
            Log.m6502b("FileUtils", "Failed to get internal files directory. Cannot create folder '.SmartSelectFolder'.");
            return null;
        }
        File file = new File(filesDir.getAbsolutePath() + File.separator + Environment.DIRECTORY_PICTURES, ".SmartSelectFolder");
        m6406h(file);
        if (!file.exists() && !file.mkdirs()) {
            Log.m6502b("FileUtils", "Failed to create folder");
        }
        return file.getAbsolutePath();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m6404f(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        boolean zDelete = file.delete();
        if (zDelete) {
            Log.m6504d("FileUtils", "deleteFile : " + str + " deleted");
            return zDelete;
        }
        Log.m6502b("FileUtils", "deleteFile : " + str + " failed");
        return zDelete;
    }

    /* JADX INFO: renamed from: g */
    public static void m6405g(File[] fileArr, long j11) {
        if (fileArr == null) {
            return;
        }
        for (File file : fileArr) {
            if (file != null && file.isFile() && file.lastModified() < j11) {
                m6404f(file.getAbsolutePath());
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m6406h(File file) {
        if (file.isDirectory()) {
            String[] list = file.list();
            if (list != null) {
                for (String str : list) {
                    File file2 = new File(file, str);
                    if (!file2.delete()) {
                        Log.m6502b("FileUtils", "deleteFolder() : " + file2.getAbsolutePath() + " failed to delete file");
                    }
                }
            }
            if (file.delete()) {
                return;
            }
            Log.m6502b("FileUtils", "deleteFolder() : failed to delete folder");
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m6407i(Context context, String str) {
        Log.m6504d("FileUtils", "deleteImageFile : Deleting " + str + ", RemoveFromProvider=true");
        Uri uriM6432b = MediaUtils.m6432b(context, str);
        if (uriM6432b != null) {
            Log.m6501a("FileUtils", "deleteImageFile : URI exists");
            try {
                if (context.getContentResolver().delete(uriM6432b, null, null) <= 0) {
                    Log.m6502b("FileUtils", "deleteImageFile : No records are removed from media provider");
                }
            } catch (SecurityException e2) {
                Log.m6502b("FileUtils", e2.toString());
            }
        } else {
            Log.m6502b("FileUtils", "deleteImageFile : Could not find content uri of " + str);
        }
        if (!new File(str).exists()) {
            return true;
        }
        Log.m6502b("FileUtils", "deleteImageFile : Target image file exists");
        return m6404f(str);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m6408j(String str) {
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            return true;
        }
        Log.m6502b("FileUtils", "ensureDir : Failed to create dir : " + str);
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static String m6409k(String str) {
        String name = new File(str).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return (iLastIndexOf < 0 || name.endsWith(".")) ? "" : name.substring(iLastIndexOf + 1).toLowerCase();
    }

    /* JADX INFO: renamed from: l */
    public static long m6410l(Context context, Uri uri) {
        long statSize = 0;
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                try {
                    statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                } catch (Throwable th2) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                parcelFileDescriptorOpenFileDescriptor.close();
            }
            return statSize;
        } catch (IOException e2) {
            Log.m6503c("FileUtils", "getFileSize()", e2);
            return statSize;
        }
    }

    /* JADX INFO: renamed from: m */
    public static String m6411m(Context context, Uri uri) {
        String str;
        long jM6410l = m6410l(context, uri);
        if (jM6410l > 1000000) {
            str = String.format("%.2f MB", Float.valueOf(jM6410l / 1000000.0f));
        } else if (jM6410l > 1000) {
            str = String.format("%d KB", Long.valueOf(Math.ceilDiv(jM6410l, 1000L)));
        } else {
            str = jM6410l + " B";
        }
        Log.m6504d("FileUtils", "File size in bytes: " + jM6410l + ", File size with unit: " + str);
        return str;
    }

    /* JADX INFO: renamed from: n */
    public static String m6412n(long j11, String str, String str2) {
        String str3 = String.format(str, new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date(j11)), str2);
        return (str2 == null || str2.length() != 0) ? str3 : AbstractC6317a.m14162f(1, 0, str3);
    }

    /* JADX INFO: renamed from: o */
    public static String m6413o(long j11, String str, String str2) {
        return AbstractC10177l0.m19442h(m6412n(j11, "Screenshot_%s_%s", str), ".", str2);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m6414p(String str) {
        if (new File(str).exists()) {
            return true;
        }
        Log.m6501a("FileUtils", "isFileExist() file is not exist : " + str);
        return false;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m6415q(File file, String str) {
        try {
            return new File(str).getCanonicalPath().startsWith(file.getCanonicalPath() + File.separator);
        } catch (IOException e2) {
            Log.m6502b("FileUtils", "isPathUnderDirectory : " + e2);
            return false;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m6416r(Context context, String str, String str2) {
        try {
            ((StorageManager) context.getApplicationContext().getSystemService("storage")).semMoveFileAtData(str, str2);
        } catch (Error | Exception e2) {
            Log.m6502b("FileUtils", String.valueOf(e2));
        }
    }

    /* JADX INFO: renamed from: s */
    public static String m6417s(String str) {
        if (str == null) {
            return "";
        }
        Log.m6501a("FileUtils", "parsingTopApplication() filePath = ".concat(str));
        String name = new File(str).getName();
        String strSubstring = name.substring(0, name.lastIndexOf(46));
        Log.m6501a("FileUtils", "parsingTopApplication() fileName = " + strSubstring);
        String[] strArrSplit = strSubstring.split("_");
        if (strArrSplit.length <= 3) {
            return "";
        }
        if (!strArrSplit[0].equals("Screenshot")) {
            if (!strArrSplit[0].equals(Rune.f13062g0 ? "AISelect" : "SmartSelect")) {
                return "";
            }
        }
        return strArrSplit[3];
    }
}
