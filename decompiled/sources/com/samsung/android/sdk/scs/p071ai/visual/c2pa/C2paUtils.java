package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class C2paUtils {
    private static final String TAG = "C2paUtils";

    public static void closePfd(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor != null) {
            try {
                if (parcelFileDescriptor.getFileDescriptor().valid()) {
                    parcelFileDescriptor.close();
                }
            } catch (Exception e2) {
                Log.e(TAG, "Error closing ParcelFileDescriptor", e2);
            }
        }
    }

    public static String getFileExtension(String str) {
        File file = new File(str);
        if (!file.exists() || !file.canRead()) {
            Log.e(TAG, "getFileExtension: File does not exist or cannot be read/written:" + str);
            return null;
        }
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0 && iLastIndexOf < name.length() - 1) {
            return name.substring(iLastIndexOf + 1);
        }
        Log.e(TAG, "getFileExtension: Unable to find extension".concat(name));
        return null;
    }

    public static ParcelFileDescriptor getParcelFileDescriptor(String str, int i11) {
        if (i11 != 268435456 && i11 != 805306368) {
            Log.e(TAG, "Unsupported mode: " + i11);
            return null;
        }
        boolean z9 = (268435456 & i11) != 0;
        boolean z11 = (536870912 & i11) != 0;
        try {
            File file = new File(str);
            if (file.exists() && ((!z9 || file.canRead()) && (!z11 || file.canWrite()))) {
                return ParcelFileDescriptor.open(file, i11);
            }
            Log.e(TAG, "File does not exist or cannot be accessed with mode " + i11 + ": " + str);
            return null;
        } catch (IOException unused) {
            Log.e(TAG, "IOException Occurred in getParcelFileDescriptor: " + str);
            return null;
        } catch (SecurityException unused2) {
            Log.e(TAG, "SecurityException Occurred in getParcelFileDescriptor: " + str);
            return null;
        }
    }
}
