package com.samsung.android.livetranslation.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import p474u9.AbstractC10177l0;
import p610zc.C13107k;

/* JADX INFO: loaded from: classes.dex */
public class Util {
    private static final String TAG = "Util";
    private static final List<String> rtlLanguages = new ArrayList(List.of("ar"));

    public static byte[] convertBitmapToNV21(Bitmap bitmap) {
        byte[] bArr;
        String str = TAG;
        LTTLogger.m8426d(str, "convertBitmapToNV21: E" + bitmap.getConfig());
        if (bitmap.isRecycled()) {
            bArr = null;
        } else {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            LTTLogger.m8426d(str, "[convertBitmapToNV21] size: " + width + " x " + height);
            int i11 = width * height;
            int[] iArr = new int[i11];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            bArr = new byte[(i11 * 3) / 2];
            encodeYUV420SP(bArr, iArr, width, height);
        }
        LTTLogger.m8428i(str, "convertBitmapToNV21: X");
        return bArr;
    }

    public static String convertToJson(LttOcrResult lttOcrResult) {
        return new C13107k().m22577j(lttOcrResult);
    }

    private static void encodeYUV420SP(byte[] bArr, int[] iArr, int i11, int i12) {
        int i13 = i11 * i12;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            while (i17 < i11) {
                int i18 = iArr[i15];
                int i19 = (16711680 & i18) >> 16;
                int i21 = (65280 & i18) >> 8;
                int i22 = ScoverState.TYPE_NFC_SMART_COVER;
                int i23 = i18 & ScoverState.TYPE_NFC_SMART_COVER;
                int iM19434B = (AbstractC10177l0.m19434B(i23, 25, (i21 * 129) + (i19 * 66), 128) >> 8) + 16;
                int iM19434B2 = (AbstractC10177l0.m19434B(i23, 112, (i19 * (-38)) - (i21 * 74), 128) >> 8) + 128;
                int i24 = (((((i19 * 112) - (i21 * 94)) - (i23 * 18)) + 128) >> 8) + 128;
                int i25 = i14 + 1;
                if (iM19434B < 0) {
                    iM19434B = 0;
                } else if (iM19434B > 255) {
                    iM19434B = 255;
                }
                bArr[i14] = (byte) iM19434B;
                if (i16 % 2 == 0 && i15 % 2 == 0) {
                    int i26 = i13 + 1;
                    if (i24 < 0) {
                        i24 = 0;
                    } else if (i24 > 255) {
                        i24 = 255;
                    }
                    bArr[i13] = (byte) i24;
                    i13 += 2;
                    if (iM19434B2 < 0) {
                        i22 = 0;
                    } else if (iM19434B2 <= 255) {
                        i22 = iM19434B2;
                    }
                    bArr[i26] = (byte) i22;
                }
                i15++;
                i17++;
                i14 = i25;
            }
        }
    }

    public static int[] getDeviceResolution(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        int[] iArr = {displayMetrics.widthPixels, displayMetrics.heightPixels};
        LTTLogger.m8426d(TAG, "Device Width - " + iArr[0] + " Height - " + iArr[1]);
        return iArr;
    }

    public static float getDpToPxFactor(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public static long getTimeInMilliSecond() {
        return System.currentTimeMillis();
    }

    public static boolean isJarAndNativeVersionCompatible(String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null) {
            return false;
        }
        return str.split("\\.")[0].equals(str2.split("\\.")[0]);
    }

    public static boolean isPointInsidePolygon(Point point, Point[] pointArr) {
        int length = pointArr.length;
        double d11 = point.x;
        double d12 = point.y;
        boolean z9 = false;
        Point point2 = pointArr[0];
        int i11 = 1;
        while (i11 <= length) {
            Point point3 = pointArr[i11 % length];
            if (d12 > Math.min(point2.y, point3.y) && d12 <= Math.max(point2.y, point3.y) && d11 <= Math.max(point2.x, point3.x)) {
                int i12 = point2.y;
                int i13 = point3.x;
                int i14 = point2.x;
                double d13 = (((d12 - ((double) i12)) * ((double) (i13 - i14))) / ((double) (point3.y - i12))) + ((double) i14);
                if (i14 == i13 || d11 <= d13) {
                    z9 = !z9;
                }
            }
            i11++;
            point2 = point3;
        }
        return z9;
    }

    public static boolean isPolyValueIntersecting(Point[] pointArr, Point[] pointArr2) {
        for (Point point : pointArr) {
            if (isPointInsidePolygon(point, pointArr2)) {
                return true;
            }
        }
        for (Point point2 : pointArr2) {
            if (isPointInsidePolygon(point2, pointArr)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isRTLLanguage(String str) {
        return rtlLanguages.contains(str);
    }

    public static String removeMoreThanOneSpaceBetweenWords(String str) {
        return Pattern.compile("\\s+").matcher(str).replaceAll(" ");
    }
}
