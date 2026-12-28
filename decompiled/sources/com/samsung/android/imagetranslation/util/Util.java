package com.samsung.android.imagetranslation.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.samsung.android.imagetranslation.common.LTTLogger;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.imagetranslation.geometry.SmallestSurroundingRectangle;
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
        LTTLogger.m8354d(str, "convertBitmapToNV21: E" + bitmap.getConfig());
        if (bitmap.isRecycled()) {
            bArr = null;
        } else {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            LTTLogger.m8354d(str, "[convertBitmapToNV21] size: " + width + " x " + height);
            int i11 = width * height;
            int[] iArr = new int[i11];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            bArr = new byte[(i11 * 3) / 2];
            encodeYUV420SP(bArr, iArr, width, height);
        }
        LTTLogger.m8354d(str, "convertBitmapToNV21: X");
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
        LTTLogger.m8354d(TAG, "Device Width - " + iArr[0] + " Height - " + iArr[1]);
        return iArr;
    }

    public static float getDpToPxFactor(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public static Point[] getExtendedPolyValues(Point[] pointArr, int i11, int i12, int i13, boolean z9) {
        int i14;
        int i15 = i12;
        Point[] pointArr2 = new Point[4];
        if (z9) {
            if (i15 == 0) {
                i15 = 2;
            } else if (i15 == 2) {
                i15 = 0;
            }
        }
        int i16 = -1;
        if (i15 == 0) {
            double dSqrt = Math.sqrt(Math.pow(pointArr[0].y - pointArr[1].y, 2.0d) + Math.pow(pointArr[0].x - pointArr[1].x, 2.0d));
            double dSqrt2 = Math.sqrt(Math.pow(pointArr[2].y - pointArr[3].y, 2.0d) + Math.pow(pointArr[2].x - pointArr[3].x, 2.0d));
            if (i13 == 0 || i13 == 90) {
                i16 = 1;
            } else if (i13 != 180 && i13 != 270) {
                i16 = 0;
            }
            Point point = pointArr[0];
            pointArr2[0] = new Point(point.x, point.y);
            Point point2 = new Point();
            pointArr2[1] = point2;
            Point point3 = pointArr[1];
            int i17 = point3.x;
            Point point4 = pointArr[0];
            double d11 = i11;
            point2.x = (int) (((((double) ((i17 - point4.x) * i16)) / dSqrt) * d11) + ((double) i17));
            int i18 = point3.y;
            point2.y = (int) (((((double) ((i18 - point4.y) * i16)) / dSqrt) * d11) + ((double) i18));
            Point point5 = new Point();
            pointArr2[2] = point5;
            Point point6 = pointArr[2];
            int i19 = point6.x;
            Point point7 = pointArr[3];
            point5.x = (int) (((((double) ((i19 - point7.x) * i16)) / dSqrt2) * d11) + ((double) i19));
            int i21 = point6.y;
            point5.y = (int) (((((double) ((i21 - point7.y) * i16)) / dSqrt2) * d11) + ((double) i21));
            Point point8 = pointArr[3];
            pointArr2[3] = new Point(point8.x, point8.y);
            return pointArr2;
        }
        if (i15 == 2) {
            double dSqrt3 = Math.sqrt(Math.pow(pointArr[0].y - pointArr[1].y, 2.0d) + Math.pow(pointArr[0].x - pointArr[1].x, 2.0d));
            double dSqrt4 = Math.sqrt(Math.pow(pointArr[2].y - pointArr[3].y, 2.0d) + Math.pow(pointArr[2].x - pointArr[3].x, 2.0d));
            if (i13 != 0 && i13 != 90) {
                i16 = (i13 == 180 || i13 == 270) ? 1 : 0;
            }
            Point point9 = pointArr[1];
            pointArr2[1] = new Point(point9.x, point9.y);
            Point point10 = pointArr[2];
            pointArr2[2] = new Point(point10.x, point10.y);
            Point point11 = new Point();
            pointArr2[0] = point11;
            Point point12 = pointArr[0];
            int i22 = point12.x;
            Point point13 = pointArr[1];
            double d12 = i11;
            point11.x = (int) (((((double) ((point13.x - i22) * i16)) / dSqrt3) * d12) + ((double) i22));
            int i23 = point12.y;
            point11.y = (int) (((((double) ((point13.y - i23) * i16)) / dSqrt3) * d12) + ((double) i23));
            Point point14 = new Point();
            pointArr2[3] = point14;
            Point point15 = pointArr[3];
            int i24 = point15.x;
            Point point16 = pointArr[2];
            point14.x = (int) (((((double) ((point16.x - i24) * i16)) / dSqrt4) * d12) + ((double) i24));
            int i25 = point15.y;
            point14.y = (int) (((((double) ((point16.y - i25) * i16)) / dSqrt4) * d12) + ((double) i25));
            return pointArr2;
        }
        int i26 = i11 / 2;
        double dSqrt5 = Math.sqrt(Math.pow(pointArr[0].y - pointArr[1].y, 2.0d) + Math.pow(pointArr[0].x - pointArr[1].x, 2.0d));
        double dSqrt6 = Math.sqrt(Math.pow(pointArr[2].y - pointArr[3].y, 2.0d) + Math.pow(pointArr[2].x - pointArr[3].x, 2.0d));
        if (i13 == 0 || i13 == 90) {
            i14 = 1;
        } else {
            i14 = (i13 == 180 || i13 == 270) ? -1 : 0;
        }
        if (i13 != 0 && i13 != 90) {
            i16 = (i13 == 180 || i13 == 270) ? 1 : 0;
        }
        Point point17 = new Point();
        pointArr2[0] = point17;
        Point point18 = pointArr[0];
        int i27 = point18.x;
        Point point19 = pointArr[1];
        int i28 = i14;
        double d13 = i26;
        point17.x = (int) (((((double) ((point19.x - i27) * i16)) / dSqrt5) * d13) + ((double) i27));
        int i29 = point18.y;
        point17.y = (int) (((((double) ((point19.y - i29) * i16)) / dSqrt5) * d13) + ((double) i29));
        Point point20 = new Point();
        pointArr2[1] = point20;
        Point point21 = pointArr[1];
        int i31 = point21.x;
        Point point22 = pointArr[0];
        point20.x = (int) (((((double) ((i31 - point22.x) * i28)) / dSqrt5) * d13) + ((double) i31));
        int i32 = point21.y;
        point20.y = (int) (((((double) ((i32 - point22.y) * i28)) / dSqrt5) * d13) + ((double) i32));
        Point point23 = new Point();
        pointArr2[2] = point23;
        Point point24 = pointArr[2];
        int i33 = point24.x;
        Point point25 = pointArr[3];
        point23.x = (int) (((((double) ((i33 - point25.x) * i28)) / dSqrt6) * d13) + ((double) i33));
        int i34 = point24.y;
        point23.y = (int) (((((double) ((i34 - point25.y) * i28)) / dSqrt6) * d13) + ((double) i34));
        Point point26 = new Point();
        pointArr2[3] = point26;
        Point point27 = pointArr[3];
        int i35 = point27.x;
        Point point28 = pointArr[2];
        point26.x = (int) (((((double) ((point28.x - i35) * i16)) / dSqrt6) * d13) + ((double) i35));
        int i36 = point27.y;
        point26.y = (int) (((((double) ((point28.y - i36) * i16)) / dSqrt6) * d13) + ((double) i36));
        return pointArr2;
    }

    public static int getOrientation(Point[] pointArr) {
        ArrayList arrayList = new ArrayList();
        for (Point point : pointArr) {
            arrayList.add(new PointF(point.x, point.y));
        }
        Point[] pointArrSortPoint = SmallestSurroundingRectangle.sortPoint(arrayList);
        int i11 = 0;
        while (true) {
            if (i11 >= 4) {
                i11 = 0;
                break;
            }
            Point point2 = pointArrSortPoint[0];
            int i12 = point2.x;
            Point point3 = pointArr[i11];
            if (i12 == point3.x && point2.y == point3.y) {
                break;
            }
            i11++;
        }
        if (i11 == 0) {
            return 0;
        }
        if (i11 != 1) {
            return i11 != 2 ? 90 : 180;
        }
        return 270;
    }

    public static boolean isJarAndNativeVersionCompatible(String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null) {
            return false;
        }
        return str.split("\\.")[0].equals(str2.split("\\.")[0]);
    }

    public static boolean isLineOnTopOrBottom(Point[] pointArr, Point[] pointArr2, Point[] pointArr3, Point[] pointArr4) {
        for (int i11 = 0; i11 < 4; i11++) {
            Point point = pointArr3[i11];
            int i12 = point.x;
            Point point2 = pointArr4[i11];
            if (i12 != point2.x || point.y != point2.y) {
                return false;
            }
        }
        return isPolyValueIntersecting(pointArr, pointArr2);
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

    private static boolean isPolyAntiClockwise(Point[] pointArr) {
        int length = pointArr.length;
        long j11 = 0;
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            Point point = pointArr[i12 % length];
            int i13 = point.x;
            Point point2 = pointArr[i11];
            j11 += ((long) (i13 - point2.x)) * ((long) (point.y + point2.y));
            i11 = i12;
        }
        return j11 > 0;
    }

    public static boolean isPolyOutOfImageBound(Point[] pointArr, Point[] pointArr2, int i11, int i12, int i13) {
        int i14 = (i12 * i13) / 100;
        int i15 = 100 - i13;
        int i16 = (i12 * i15) / 100;
        int i17 = (i13 * i11) / 100;
        int i18 = (i11 * i15) / 100;
        for (int i19 = 0; i19 < 4; i19++) {
            Point point = pointArr[i19];
            Point point2 = pointArr2[i19];
            int i21 = point.x;
            int i22 = point2.x;
            if (i21 != i22 && (i22 < i17 || i22 > i18)) {
                return true;
            }
            int i23 = point.y;
            int i24 = point2.y;
            if (i23 != i24 && (i24 < i14 || i24 > i16)) {
                return true;
            }
        }
        return false;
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

    public static boolean isRTLLanguage(Point[] pointArr) {
        return isPolyAntiClockwise(pointArr);
    }

    public static String removeMoreThanOneSpaceBetweenWords(String str) {
        return Pattern.compile("\\s+").matcher(str).replaceAll(" ");
    }

    public static boolean isRTLLanguage(String str) {
        return rtlLanguages.contains(str);
    }
}
