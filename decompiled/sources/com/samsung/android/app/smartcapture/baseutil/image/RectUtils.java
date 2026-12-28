package com.samsung.android.app.smartcapture.baseutil.image;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p104dv.AbstractC4040a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/image/RectUtils;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RectUtils {

    /* JADX INFO: renamed from: a */
    public static final RectUtils f13146a = new RectUtils();

    private RectUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0095  */
    /* JADX INFO: renamed from: a */
    public static int m6481a(int[][][] iArr, int i11, int i12, int i13, int i14) {
        if (i12 - i11 == 1) {
            int i15 = 0;
            while (i13 < i14) {
                double d11 = 10;
                if (Math.abs(iArr[i11][i13][0] - iArr[i12][i13][0]) > d11 || Math.abs(iArr[i11][i13][1] - iArr[i12][i13][1]) > d11 || Math.abs(iArr[i11][i13][2] - iArr[i12][i13][2]) > d11) {
                    i15++;
                }
                i13++;
            }
            return i15;
        }
        int i16 = 0;
        while (i11 < i12) {
            int[][] iArr2 = iArr[i11];
            double d12 = 10;
            if (Math.abs(iArr2[i13][0] - iArr2[i14][0]) <= d12) {
                int[][] iArr3 = iArr[i11];
                if (Math.abs(iArr3[i13][1] - iArr3[i14][1]) <= d12) {
                    int[][] iArr4 = iArr[i11];
                    if (Math.abs(iArr4[i13][2] - iArr4[i14][2]) > d12) {
                        i16++;
                    }
                } else {
                    i16++;
                }
            } else {
                i16++;
            }
            i11++;
        }
        return i16;
    }

    /* JADX INFO: renamed from: b */
    public static Rect m6482b(List rectList) {
        AbstractC6405j.m14278f(rectList, "rectList");
        if (rectList.isEmpty()) {
            return new Rect(0, 0, 0, 0);
        }
        int iMin = ((Rect) rectList.get(0)).left;
        int iMin2 = ((Rect) rectList.get(0)).top;
        int iMax = ((Rect) rectList.get(0)).right;
        int iMax2 = ((Rect) rectList.get(0)).bottom;
        Iterator it = rectList.iterator();
        while (it.hasNext()) {
            Rect rect = (Rect) it.next();
            iMin = Math.min(iMin, rect.left);
            iMin2 = Math.min(iMin2, rect.top);
            iMax = Math.max(iMax, rect.right);
            iMax2 = Math.max(iMax2, rect.bottom);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    /* JADX INFO: renamed from: c */
    public static RectF m6483c(Bitmap bitmap, Rect inputImageRect) {
        int[][][] iArr;
        int height;
        int width;
        Rect rect;
        int iMax;
        int i11;
        float f11;
        int i12;
        int i13;
        int i14;
        int iMin;
        int i15;
        int i16;
        float f12;
        int i17;
        int iMin2;
        int i18;
        int i19;
        AbstractC6405j.m14278f(inputImageRect, "inputImageRect");
        Rect rect2 = new Rect();
        rect2.left = inputImageRect.left;
        rect2.right = inputImageRect.right;
        rect2.top = inputImageRect.top;
        rect2.bottom = inputImageRect.bottom;
        if ((inputImageRect.bottom - inputImageRect.top) * (inputImageRect.right - inputImageRect.left) > ((double) bitmap.getHeight()) * 0.1d * ((double) bitmap.getWidth())) {
            int width2 = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            int[] iArr2 = new int[width2 * height2];
            try {
                bitmap.getPixels(iArr2, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                while (true) {
                    if (i12 < iMax) {
                        i13 = i11;
                        break;
                    }
                    int i21 = i12 + 1;
                    int i22 = iMax;
                    i13 = i11;
                    if (m6481a(iArr, i12, i21, rect.top, rect.bottom) > f11) {
                        rect.left = i21;
                        break;
                    }
                    i12--;
                    iMax = i22;
                    i11 = i13;
                }
                while (true) {
                    if (i16 < i14) {
                        int i23 = i15 + 1;
                        while (i23 <= iMin) {
                            int i24 = i23 - 1;
                            if (m6481a(iArr, i24, i23, rect.top, rect.bottom) > f11) {
                                rect.right = i24;
                                break;
                            }
                            i23++;
                        }
                        if (i23 != width) {
                            break;
                        }
                        rect.right = i23 - 1;
                        break;
                    }
                    if (m6481a(iArr, i16, i16 + 1, rect.top, rect.bottom) > f11) {
                        rect.right = i16;
                        break;
                    }
                    i16--;
                }
                while (true) {
                    if (i19 < i17) {
                        int i25 = i18 + 1;
                        while (i25 <= iMin2) {
                            int i26 = i25 - 1;
                            if (m6481a(iArr, rect.left, rect.right, i26, i25) > f12 * 0.8f && m6484d(iArr, rect.left, rect.right, i25, i25)) {
                                rect.bottom = i26;
                                break;
                            }
                            i25++;
                        }
                        if (i25 != height) {
                            break;
                        }
                        rect.bottom = i25 - 1;
                        break;
                    }
                    int i27 = i19 + 1;
                    if (m6481a(iArr, rect.left, rect.right, i19, i27) > f12 && m6484d(iArr, rect.left, rect.right, i27, i27)) {
                        rect.bottom = i19;
                        break;
                    }
                    i19--;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            iArr = new int[width2][][];
            for (int i28 = 0; i28 < width2; i28++) {
                int[][] iArr3 = new int[height2][];
                for (int i29 = 0; i29 < height2; i29++) {
                    iArr3[i29] = new int[3];
                }
                iArr[i28] = iArr3;
            }
            for (int i31 = 0; i31 < height2; i31++) {
                for (int i32 = 0; i32 < width2; i32++) {
                    int i33 = iArr2[(i31 * width2) + i32];
                    int[] iArr4 = iArr[i32][i31];
                    iArr4[0] = (i33 >> 16) & ScoverState.TYPE_NFC_SMART_COVER;
                    iArr4[1] = (i33 >> 8) & ScoverState.TYPE_NFC_SMART_COVER;
                    iArr4[2] = i33 & ScoverState.TYPE_NFC_SMART_COVER;
                }
            }
            height = bitmap.getHeight();
            width = bitmap.getWidth();
            rect = new Rect();
            rect.top = (int) Math.max(0.0d, rect2.top);
            rect.left = (int) Math.max(0.0d, rect2.left);
            double d11 = height - 1;
            rect.bottom = (int) Math.min(d11, rect2.bottom);
            double d12 = width - 1;
            rect.right = (int) Math.min(d12, rect2.right);
            int iWidth = rect.width();
            float fHeight = rect.height();
            int iRound = Math.round(fHeight * 0.8f);
            float f13 = iWidth;
            int i34 = (int) (f13 * 0.05f);
            iMax = (int) Math.max(rect.left - i34, 0.0d);
            i11 = rect.left;
            int i35 = i11 + i34;
            f11 = iRound;
            i12 = i11 - 1;
            if (i12 == -1) {
                rect.left = i12 + 1;
            }
            for (int i36 = i13 + 1; i36 <= i35; i36++) {
                if (m6481a(iArr, i36 - 1, i36, rect.top, rect.bottom) > f11) {
                    rect.left = i36;
                    break;
                }
            }
            int i37 = rect.right;
            i14 = i37 - i34;
            iMin = (int) Math.min(i37 + i34, d12);
            i15 = rect.right;
            i16 = i15 - 1;
            int iRound2 = Math.round(f13 * 0.8f);
            int i38 = (int) (fHeight * 0.05f);
            int iMax2 = (int) Math.max(rect.top - i38, 0.0d);
            int i39 = rect.top;
            int i41 = i39 + i38;
            f12 = iRound2;
            int i42 = i39 - 1;
            while (i42 >= iMax2) {
                int i43 = i42 + 1;
                if (m6481a(iArr, rect.left, rect.right, i42, i43) > f12) {
                    rect.top = i43;
                    break;
                }
                i42--;
            }
            if (i42 == -1) {
                rect.top = i42 + 1;
            }
            for (int i44 = i39 + 1; i44 <= i41; i44++) {
                if (m6481a(iArr, rect.left, rect.right, i44 - 1, i44) > f12) {
                    rect.top = i44;
                    break;
                }
            }
            int i45 = rect.bottom;
            i17 = i45 - i38;
            iMin2 = (int) Math.min(i45 + i38, d11);
            i18 = rect.bottom;
            i19 = i18 - 1;
            rect2.top = rect.top;
            rect2.left = rect.left;
            rect2.bottom = rect.bottom + 1;
            rect2.right = rect.right + 1;
        }
        return new RectF(rect2);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6484d(int[][][] iArr, int i11, int i12, int i13, int i14) {
        int i15;
        int[] iArr2 = new int[4];
        int i16 = i12 - i11;
        if (i16 == 0) {
            int i17 = 0;
            int i18 = 0;
            for (int i19 = i13; i19 < i14; i19++) {
                int[] iArr3 = iArr[i11][i19];
                int i21 = (iArr3[2] * 257) + (iArr3[1] * 269) + (iArr3[0] * 263);
                if (i17 == 0) {
                    i18 = i21;
                }
                i17 = m6485e(i18, i21) ? i17 + 1 : i17 - 1;
            }
            i15 = 0;
            for (int i22 = i13; i22 < i14; i22++) {
                int[] iArr4 = iArr[i11][i22];
                if (m6485e(i18, (iArr4[2] * 257) + (iArr4[1] * 269) + (iArr4[0] * 263))) {
                    if (i15 == 0) {
                        for (int i23 = 0; i23 < 3; i23++) {
                            iArr2[i23] = iArr[i11][i22][i23];
                        }
                    }
                    i15++;
                }
            }
        } else {
            int i24 = 0;
            int i25 = 0;
            for (int i26 = i11; i26 < i12; i26++) {
                int[] iArr5 = iArr[i26][i13];
                int i27 = (iArr5[2] * 257) + (iArr5[1] * 269) + (iArr5[0] * 263);
                if (i24 == 0) {
                    i25 = i27;
                }
                i24 = m6485e(i25, i27) ? i24 + 1 : i24 - 1;
            }
            int i28 = 0;
            for (int i29 = i11; i29 < i12; i29++) {
                int[] iArr6 = iArr[i29][i13];
                if (m6485e(i25, (iArr6[2] * 257) + (iArr6[1] * 269) + (iArr6[0] * 263))) {
                    if (i28 == 0) {
                        for (int i31 = 0; i31 < 3; i31++) {
                            iArr2[i31] = iArr[i29][i13][i31];
                        }
                    }
                    i28++;
                }
            }
            i15 = i28;
        }
        iArr2[3] = i15;
        return i15 > AbstractC4040a.m11464a(Math.max((double) (i14 - i13), (double) i16) * ((double) 0.95f));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m6485e(int i11, int i12) {
        return Math.abs((double) (i11 - i12)) / ((double) 263) < 10.0d;
    }
}
