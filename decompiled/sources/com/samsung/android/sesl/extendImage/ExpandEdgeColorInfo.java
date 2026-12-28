package com.samsung.android.sesl.extendImage;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ExpandEdgeColorInfo {
    private int mAreaColor = -7829368;
    private int[] mEdgeColors = new int[0];
    private float[] mEdgeColorPositions = new float[0];
    private int[] mConvergentColors = new int[0];
    private float[] mConvergentColorPositions = new float[0];
    private boolean mIsValid = false;
    private boolean mIsSolidColor = false;
    private int mMaxColorDistance = -1;

    private int calculateMaxColorDistance() {
        int[] iArr = this.mEdgeColors;
        if (iArr.length == 0) {
            return 0;
        }
        int i11 = this.mAreaColor;
        int i12 = (i11 >> 16) & ScoverState.TYPE_NFC_SMART_COVER;
        int i13 = (i11 >> 8) & ScoverState.TYPE_NFC_SMART_COVER;
        int i14 = i11 & ScoverState.TYPE_NFC_SMART_COVER;
        int iMax = 0;
        for (int i15 : iArr) {
            iMax = Math.max(iMax, Math.max(Math.max(Math.abs(i12 - ((i15 >> 16) & ScoverState.TYPE_NFC_SMART_COVER)), Math.abs(i13 - ((i15 >> 8) & ScoverState.TYPE_NFC_SMART_COVER))), Math.abs(i14 - (i15 & ScoverState.TYPE_NFC_SMART_COVER))));
        }
        return iMax;
    }

    public void clear() {
        this.mAreaColor = -7829368;
        this.mEdgeColors = new int[0];
        this.mEdgeColorPositions = new float[0];
        this.mConvergentColors = new int[0];
        this.mConvergentColorPositions = new float[0];
        this.mIsValid = false;
        this.mMaxColorDistance = -1;
    }

    public void copyFrom(ExpandEdgeColorInfo expandEdgeColorInfo) {
        this.mAreaColor = expandEdgeColorInfo.mAreaColor;
        this.mEdgeColors = (int[]) expandEdgeColorInfo.mEdgeColors.clone();
        this.mEdgeColorPositions = (float[]) expandEdgeColorInfo.mEdgeColorPositions.clone();
        this.mConvergentColors = (int[]) expandEdgeColorInfo.mConvergentColors.clone();
        this.mConvergentColorPositions = (float[]) expandEdgeColorInfo.mConvergentColorPositions.clone();
        this.mIsSolidColor = expandEdgeColorInfo.mIsSolidColor;
        this.mIsValid = expandEdgeColorInfo.mIsValid;
        this.mMaxColorDistance = -1;
    }

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            ExpandEdgeColorInfo expandEdgeColorInfo = (ExpandEdgeColorInfo) obj;
            if (this.mAreaColor == expandEdgeColorInfo.mAreaColor && this.mIsValid == expandEdgeColorInfo.mIsValid && Arrays.equals(this.mEdgeColors, expandEdgeColorInfo.mEdgeColors) && Arrays.equals(this.mEdgeColorPositions, expandEdgeColorInfo.mEdgeColorPositions)) {
                return true;
            }
        }
        return false;
    }

    public int getAreaColor() {
        return this.mAreaColor;
    }

    public float[] getConvergentColorPositions() {
        float[] fArr = this.mConvergentColorPositions;
        if (fArr == null || 1 >= fArr.length) {
            return null;
        }
        return (float[]) fArr.clone();
    }

    public int[] getConvergentColors() {
        int[] iArr = this.mConvergentColors;
        if (iArr == null || 1 >= iArr.length) {
            return null;
        }
        return (int[]) iArr.clone();
    }

    public float[] getEdgeColorPositions() {
        float[] fArr = this.mEdgeColorPositions;
        return (fArr == null || 1 == fArr.length) ? new float[]{0.0f, 1.0f} : (float[]) fArr.clone();
    }

    public int[] getEdgeColors() {
        int[] iArr = this.mEdgeColors;
        if (iArr != null && 1 != iArr.length) {
            return (int[]) iArr.clone();
        }
        int i11 = this.mAreaColor;
        return new int[]{i11, i11};
    }

    public int getMaxColorDistance() {
        if (this.mMaxColorDistance == -1) {
            this.mMaxColorDistance = calculateMaxColorDistance();
        }
        return this.mMaxColorDistance;
    }

    public float[] getRawConvergentColorPositions() {
        return this.mConvergentColorPositions;
    }

    public int[] getRawConvergentColors() {
        return this.mConvergentColors;
    }

    public float[] getRawEdgeColorPositions() {
        return this.mEdgeColorPositions;
    }

    public int[] getRawEdgeColors() {
        return this.mEdgeColors;
    }

    public int getSize() {
        return this.mEdgeColors.length;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mAreaColor), Integer.valueOf(Arrays.hashCode(this.mEdgeColors)), Integer.valueOf(Arrays.hashCode(this.mEdgeColorPositions)), Boolean.valueOf(this.mIsValid));
    }

    public boolean isSolidColor() {
        return this.mIsSolidColor;
    }

    public boolean isValid() {
        return this.mIsValid;
    }

    public void setValid(boolean z9) {
        this.mIsValid = z9;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ExpandEdgeColorInfo{areaColor=");
        sb2.append(Integer.toHexString(this.mAreaColor));
        sb2.append(", edgeColors=");
        sb2.append(this.mEdgeColors.length);
        sb2.append("/ ");
        sb2.append(ColorConverter.toHexString(this.mEdgeColors));
        sb2.append(", positions=");
        sb2.append(this.mEdgeColorPositions.length);
        sb2.append("/ ");
        sb2.append(Arrays.toString(this.mEdgeColorPositions));
        sb2.append(", ConvColors=");
        sb2.append(this.mConvergentColors.length);
        sb2.append("/ ");
        sb2.append(ColorConverter.toHexString(this.mConvergentColors));
        sb2.append(", ConvPositions=");
        sb2.append(this.mConvergentColorPositions.length);
        sb2.append("/ ");
        sb2.append(Arrays.toString(this.mConvergentColorPositions));
        sb2.append(" isSolid=");
        sb2.append(this.mIsSolidColor);
        sb2.append(", isValid=");
        return AbstractC2834b.m8497n(sb2, this.mIsValid, '}');
    }

    public void updateColorData(int i11, int[] iArr, float[] fArr) {
        this.mAreaColor = i11;
        boolean z9 = false;
        this.mEdgeColors = iArr != null ? (int[]) iArr.clone() : new int[0];
        this.mEdgeColorPositions = fArr != null ? (float[]) fArr.clone() : new float[0];
        this.mConvergentColors = new int[0];
        this.mConvergentColorPositions = new float[0];
        int[] iArr2 = this.mEdgeColors;
        if (1 == iArr2.length && this.mAreaColor == iArr2[0]) {
            z9 = true;
        }
        this.mIsSolidColor = z9;
        this.mIsValid = true;
        this.mMaxColorDistance = -1;
    }

    public void updateConvergentColors(float f11) {
        updateConvergentColors(f11, this.mEdgeColors, this.mEdgeColorPositions);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0074  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
    public void updateConvergentColors(float f11, int[] iArr, float[] fArr) {
        double d11;
        boolean z9;
        int i11;
        int i12;
        float f12 = f11;
        if (this.mIsSolidColor || iArr == null || fArr == null || iArr.length == 1 || f12 < 1.0f) {
            return;
        }
        int length = iArr.length;
        double[] dArr = new double[3];
        int[] iArr2 = new int[length];
        float[] fArr2 = new float[length];
        int i13 = 0;
        float f13 = fArr[0];
        ColorConverter.getLABFastRGB(iArr[0], dArr);
        int i14 = 1;
        int i15 = 0;
        int i16 = 0;
        double d12 = dArr[0];
        float f14 = f13;
        double d13 = d12;
        while (i14 < length) {
            int i17 = iArr[i14];
            ColorConverter.getLABFastRGB(i17, dArr);
            float f15 = f13;
            float f16 = f14;
            double d14 = dArr[0];
            float f17 = fArr[i14];
            double dMax = Math.max(d13, d14) - Math.min(d12, d14);
            if (f17 - f15 < 0.4f) {
                d11 = d14;
                if (dMax <= f12 || f17 - f16 < 0.2f) {
                    z9 = true;
                }
                if (z9) {
                    i11 = i14;
                } else {
                    i11 = i16;
                }
                if (z9 || i14 == length - 1) {
                    if (i15 == i11) {
                        iArr2[i13] = iArr[i15];
                        fArr2[i13] = fArr[i15];
                    } else {
                        int i18 = iArr[i15];
                        int i19 = iArr[i11];
                        iArr2[i13] = (((i18 & ScoverState.TYPE_NFC_SMART_COVER) + (i19 & ScoverState.TYPE_NFC_SMART_COVER)) >>> 1) | (((((i18 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER) + ((i19 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER)) >>> 1) << 16) | (-16777216) | (((((i18 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER) + ((i19 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER)) >>> 1) << 8);
                        fArr2[i13] = (fArr[i15] + fArr[i11]) / 2.0f;
                    }
                    i12 = i13 + 1;
                    if (z9 && i14 == length - 1) {
                        iArr2[i12] = i17;
                        fArr2[i12] = f17;
                        i13 += 2;
                    } else {
                        i13 = i12;
                    }
                    i15 = i14;
                    i16 = i15;
                    f13 = f17;
                    d13 = d11;
                    d12 = d13;
                } else {
                    i16 = i11;
                    f13 = f15;
                }
                i14++;
                f12 = f11;
                f14 = f17;
            } else {
                d11 = d14;
            }
            z9 = false;
            if (z9) {
                i11 = i14;
            } else {
                i11 = i16;
            }
            if (z9) {
                if (i15 == i11) {
                    iArr2[i13] = iArr[i15];
                    fArr2[i13] = fArr[i15];
                } else {
                    int i110 = iArr[i15];
                    int i111 = iArr[i11];
                    iArr2[i13] = (((i110 & ScoverState.TYPE_NFC_SMART_COVER) + (i111 & ScoverState.TYPE_NFC_SMART_COVER)) >>> 1) | (((((i110 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER) + ((i111 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER)) >>> 1) << 16) | (-16777216) | (((((i110 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER) + ((i111 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER)) >>> 1) << 8);
                    fArr2[i13] = (fArr[i15] + fArr[i11]) / 2.0f;
                }
                i12 = i13 + 1;
                if (z9) {
                    i13 = i12;
                } else {
                    i13 = i12;
                }
                i15 = i14;
                i16 = i15;
                f13 = f17;
                d13 = d11;
                d12 = d13;
            } else {
                if (i15 == i11) {
                    iArr2[i13] = iArr[i15];
                    fArr2[i13] = fArr[i15];
                } else {
                    int i112 = iArr[i15];
                    int i113 = iArr[i11];
                    iArr2[i13] = (((i112 & ScoverState.TYPE_NFC_SMART_COVER) + (i113 & ScoverState.TYPE_NFC_SMART_COVER)) >>> 1) | (((((i112 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER) + ((i113 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER)) >>> 1) << 16) | (-16777216) | (((((i112 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER) + ((i113 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER)) >>> 1) << 8);
                    fArr2[i13] = (fArr[i15] + fArr[i11]) / 2.0f;
                }
                i12 = i13 + 1;
                if (z9) {
                    i13 = i12;
                } else {
                    i13 = i12;
                }
                i15 = i14;
                i16 = i15;
                f13 = f17;
                d13 = d11;
                d12 = d13;
            }
            i14++;
            f12 = f11;
            f14 = f17;
        }
        if (1 == i13 && 1 < length) {
            iArr2[1] = iArr2[0];
            fArr2[0] = 0.0f;
            fArr2[1] = 1.0f;
            i13 = 2;
        }
        int[] iArr3 = new int[i13];
        this.mConvergentColors = iArr3;
        this.mConvergentColorPositions = new float[i13];
        System.arraycopy(iArr2, 0, iArr3, 0, i13);
        System.arraycopy(fArr2, 0, this.mConvergentColorPositions, 0, i13);
    }

    public void updateColorData(int i11, int[] iArr, float[] fArr, int[] iArr2, float[] fArr2) {
        this.mAreaColor = i11;
        boolean z9 = false;
        this.mEdgeColors = iArr != null ? (int[]) iArr.clone() : new int[0];
        this.mEdgeColorPositions = fArr != null ? (float[]) fArr.clone() : new float[0];
        this.mConvergentColors = iArr2 != null ? (int[]) iArr2.clone() : new int[0];
        this.mConvergentColorPositions = fArr2 != null ? (float[]) fArr2.clone() : new float[0];
        int[] iArr3 = this.mEdgeColors;
        if (1 == iArr3.length && this.mAreaColor == iArr3[0]) {
            z9 = true;
        }
        this.mIsSolidColor = z9;
        this.mIsValid = true;
        this.mMaxColorDistance = -1;
    }
}
