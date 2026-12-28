package com.samsung.android.imagetranslation.task;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Size;
import com.samsung.android.imagetranslation.common.Dump;
import com.samsung.android.imagetranslation.common.LTTLogger;
import com.samsung.android.imagetranslation.data.LttEngineException;
import com.samsung.android.imagetranslation.jni.KeyFrameParam;
import com.samsung.android.imagetranslation.jni.SceneText;
import com.samsung.android.imagetranslation.util.SceneTextUtil;
import com.samsung.android.imagetranslation.util.TextAlignment;
import com.samsung.android.imagetranslation.util.Util;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class ProcessTRL {
    private static int ALIGN_MODE = 0;
    private static final float BASE_RATIO_Y = 0.2f;
    private static final int FONT_SIZE = 35;
    private static final float MARGIN_RATIO_X = 0.02f;
    private static final float MARGIN_RATIO_Y = 0.02f;
    private static double MAX_EXTENSION_RATIO = 0.2d;
    private static final int MAX_LINE_HEIGHT = 65536;
    private static final int MAX_MASK_SIZE = 16384;
    private static final int MIN_FONT_THRESHOLD = 3;
    private static final int MIPMAP_NUM = 16;
    private static final boolean SCALE_TEXT_ON = false;
    private static boolean SCALE_X_ON = false;
    private static final String TAG = "ProcessTRL";
    private static String destinationLangCode;
    private KeyFrameParam keyFrameParam;
    private int mMaskHeight;
    private int mMaskWidth;
    private final int[] MIPMAP_SIZE = {2, 4, 8, 16, 32, 64, 128, 256, 512, SpenSettingSelectionInfo.FIND_TYPE_FORMULA, SpenSettingSelectionInfo.FIND_TYPE_TABLE, SpenSettingSelectionInfo.FIND_TYPE_WEB, SpenSettingSelectionInfo.FIND_TYPE_PAINTING, 16384, SpenSettingSelectionInfo.FIND_TYPE_VIDEO, 65536};
    private boolean[] mIsTextValid = null;
    private int[] mMarginX = null;
    private int[] mLineWidth = null;
    private int[] mLineWidth_m = null;
    private int[] mLineHeight = null;
    private int[] mLineHeight_m = null;
    private int mMinLineHeight = 65536;
    private long totalTimeTakenForUniformFont = 0;

    public ProcessTRL(KeyFrameParam keyFrameParam) {
        this.keyFrameParam = keyFrameParam;
    }

    private void decideFontSizeAndWidthForLine(String[] strArr, int i11, SceneText sceneText, int i12, CopyOnWriteArrayList<SceneText> copyOnWriteArrayList) {
        SceneText sceneText2;
        boolean z9;
        boolean z11;
        boolean z12 = true;
        int i13 = 0;
        if (sceneText.getComponents().isEmpty() || !Util.isRTLLanguage(sceneText.getComponents().get(0).getPoly())) {
            sceneText2 = sceneText;
            z9 = false;
        } else {
            sceneText2 = sceneText;
            sceneText2.setTextAlignment(2);
            z9 = true;
        }
        int textAlignment = sceneText2.getComponents().size() == 1 ? 1 : sceneText2.getTextAlignment();
        int orientation = Util.getOrientation(sceneText2.getPoly());
        CopyOnWriteArrayList<SceneText> components = sceneText2.getComponents();
        int i14 = 0;
        while (i14 < i11) {
            Paint paint = new Paint();
            if (this.mIsTextValid[i14]) {
                String str = strArr[i14];
                Rect rect = new Rect();
                int i15 = this.mLineHeight[i14];
                String str2 = TAG;
                LTTLogger.m8354d(str2, "originalFontSize : " + i15 + " Text : " + str);
                float f11 = (float) i15;
                paint.setTextSize(f11);
                components.get(i14).setFontSize(f11);
                components.get(i14).setPaddedBoxPoly(components.get(i14).getPoly());
                paint.getTextBounds(str, i13, str.length(), rect);
                int iWidth = rect.width();
                LTTLogger.m8354d(str2, "mLineWidth[l] : " + this.mLineWidth[i14] + " requiredWidth : " + iWidth);
                if (iWidth > this.mLineWidth[i14]) {
                    double maxExtendedWidth = getMaxExtendedWidth(sceneText2, components.get(i14), copyOnWriteArrayList, 0, iWidth - this.mLineWidth[i14], textAlignment, orientation, z9);
                    double dCeil = ((double) ((int) Math.ceil(maxExtendedWidth / ((double) this.mLineWidth[i14])))) * 0.5d;
                    MAX_EXTENSION_RATIO = dCeil;
                    z11 = true;
                    int iMin = (int) (textAlignment == 1 ? Math.min(maxExtendedWidth, dCeil * 2.0d * ((double) this.mLineWidth[i14])) : Math.min(maxExtendedWidth, dCeil * ((double) this.mLineWidth[i14])));
                    LTTLogger.m8354d(str2, "Text : " + strArr[i14] + " Extension Ratio : " + MAX_EXTENSION_RATIO + " ExtendedLength : " + iMin + " alignment : " + textAlignment + " orientation : " + orientation + " isRTLLanguage : " + z9);
                    Point[] extendedPolyValues = Util.getExtendedPolyValues(components.get(i14).getPoly(), iMin, textAlignment, orientation, z9);
                    int i16 = this.mLineWidth[i14] + iMin;
                    components.get(i14).setPaddedBoxPoly(extendedPolyValues);
                    this.mLineWidth[i14] = i16;
                } else {
                    components = components;
                    z11 = true;
                }
            } else {
                z11 = z12;
                components = components;
            }
            i14++;
            sceneText2 = sceneText;
            z12 = z11;
            components = components;
            i13 = 0;
        }
    }

    private Bitmap drawTrsTextMask(String[] strArr, int i11, SceneText sceneText) {
        float f11;
        float f12;
        float f13;
        int i12;
        ProcessTRL processTRL = this;
        int i13 = i11;
        Paint textAlignedPaint = SceneTextUtil.getTextAlignedPaint(ALIGN_MODE);
        int[] iArr = new int[i13];
        float[] fArr = new float[i13];
        int[] iArr2 = new int[i13];
        float[] fArr2 = new float[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = processTRL.mMinLineHeight;
            if (i15 < 35) {
                fArr2[i14] = (35.0f / i15) * processTRL.mLineHeight[i14];
            } else {
                fArr2[i14] = processTRL.mLineHeight[i14];
            }
        }
        int iMin = SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        float f14 = 1.0f;
        int i16 = 1024;
        float f15 = 1.0f;
        int i17 = 0;
        int i18 = 0;
        int i19 = 3;
        while (true) {
            f11 = 0.5f;
            f12 = 2.0f;
            int i21 = 1;
            if (i17 != 0) {
                break;
            }
            int i22 = 0;
            int iMax = 0;
            int i23 = 0;
            while (i22 < i13) {
                if (processTRL.mIsTextValid[i22]) {
                    textAlignedPaint.setTextScaleX(f14);
                    int i24 = ALIGN_MODE;
                    if (i24 == 0) {
                        i18 = processTRL.mMarginX[i22];
                    } else if (i24 == i21) {
                        i18 = (int) ((processTRL.mLineWidth_m[i22] / 2.0f) + 0.5f);
                    } else if (i24 == 2) {
                        i18 = (processTRL.mLineWidth_m[i22] - i21) - processTRL.mMarginX[i22];
                    }
                    textAlignedPaint.setTextSize(Math.max((int) (fArr2[i22] * f15), 3));
                    if (((int) (fArr2[i22] * f15)) <= 3) {
                        i17 = i21;
                    }
                    int iMax2 = Math.max(2, i18);
                    int iMax3 = Math.max(SceneTextUtil.getTextWidth(strArr[i22], textAlignedPaint), (int) textAlignedPaint.measureText(strArr[i22]));
                    iArr2[i22] = iMax3;
                    int iMax4 = Math.max(i23, iMax3);
                    int textHeight = SceneTextUtil.getTextHeight(strArr[i22], textAlignedPaint);
                    iArr[i22] = textHeight;
                    processTRL.mMaskHeight += textHeight;
                    fArr[i22] = textAlignedPaint.getTextSize();
                    int iMax5 = Math.max(3, SceneTextUtil.getTextHeight(strArr[i22], textAlignedPaint) / 15);
                    i19 = iMax5;
                    iMax = ((Math.max(5, (int) sceneText.getMarginY()) + iMax5) * 2) + iArr[i22] + iMax;
                    i12 = iMax4;
                    i18 = iMax2;
                } else {
                    i12 = i23;
                }
                i22++;
                i23 = i12;
                i21 = 1;
                f14 = 1.0f;
            }
            int iMax6 = ((Math.max(5, (int) sceneText.getMarginY()) + i19) * 2) + iMax;
            iArr = iArr;
            fArr = fArr;
            int iPow = (int) Math.pow(2.0d, Math.ceil(Math.log((i18 * 2) + i23) / Math.log(2.0d)));
            int iPow2 = (int) Math.pow(2.0d, Math.ceil(Math.log(iMax6) / Math.log(2.0d)));
            if (i17 != 0) {
                iMin = Math.min(iPow, 16384);
                iPow2 = Math.min(iPow2, 16384);
            } else {
                iMin = iPow;
            }
            i16 = iPow2;
            if (iMin > 16384 || i16 > 16384) {
                f15 *= 0.9f;
                f14 = 1.0f;
            } else {
                f14 = 1.0f;
                i17 = 1;
            }
        }
        int[] iArr3 = iArr;
        float[] fArr3 = fArr;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, i16, Bitmap.Config.ALPHA_8);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        int i25 = i18;
        int i26 = 0;
        int i27 = 0;
        while (i26 < i13) {
            if (processTRL.mIsTextValid[i26]) {
                Rect rect = new Rect();
                textAlignedPaint.setTextSize(fArr3[i26]);
                int iMax7 = Math.max(3, SceneTextUtil.getTextHeight(strArr[i26], textAlignedPaint) / 15);
                int iMax8 = ((int) Math.max(5.0d, sceneText.getMarginY())) + iMax7;
                if (Util.isRTLLanguage(destinationLangCode)) {
                    textAlignedPaint.setTextAlign(Paint.Align.RIGHT);
                    i25 = i18 + iArr2[i26];
                }
                String str = strArr[i26];
                textAlignedPaint.getTextBounds(str, 0, str.length(), rect);
                if (iMax7 > 0) {
                    textAlignedPaint.setStyle(Paint.Style.FILL_AND_STROKE);
                    f13 = f11;
                    textAlignedPaint.setColor(Color.argb(f13, 0.0f, 0.0f, 0.0f));
                    textAlignedPaint.setStrokeWidth(iMax7);
                    textAlignedPaint.setStrokeMiter(f12);
                    textAlignedPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.XOR));
                    float f16 = i25;
                    int i28 = i27 + iMax8;
                    canvas.drawText(strArr[i26], f16, i28 - rect.top, textAlignedPaint);
                    textAlignedPaint.setStyle(Paint.Style.FILL);
                    textAlignedPaint.setColor(Color.argb(1.0f, 0.0f, 0.0f, 0.0f));
                    textAlignedPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
                    canvas.drawText(strArr[i26], f16, i28 - rect.top, textAlignedPaint);
                } else {
                    f13 = f11;
                    textAlignedPaint.setStyle(Paint.Style.FILL);
                    textAlignedPaint.setColor(Color.argb(1.0f, 0.0f, 0.0f, 0.0f));
                    canvas.drawText(strArr[i26], i25, (i27 + iMax8) - rect.top, textAlignedPaint);
                }
                int i29 = iMax8 * 2;
                sceneText.getComponents().get(i26).setTrsTextMaskPoly(SceneTextUtil.getTrsTextMaskPoly(0, i27, (i18 * 2) + iArr2[i26], iArr3[i26] + i29));
                i27 = iArr3[i26] + i29 + i27;
            } else {
                f13 = f11;
            }
            i26++;
            processTRL = this;
            i13 = i11;
            f11 = f13;
            f12 = 2.0f;
        }
        if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_MASK_DUMP_ENABLE) {
            Dump.dumpBitmap(bitmapCreateBitmap.copy(Bitmap.Config.ARGB_8888, true), AbstractC10177l0.m19438d(System.currentTimeMillis(), "mask_java_dump_", ".png"), "Mask");
        }
        return bitmapCreateBitmap;
    }

    private Bitmap drawTrsTextOnParagraphMask(SceneText sceneText) {
        String str;
        int[] iArr;
        float f11;
        int textWidth;
        int i11;
        String str2;
        int i12;
        float f12;
        ArrayList<String> splitTRSLines = sceneText.getSplitTRSLines();
        int size = splitTRSLines.size();
        LTTLogger.m8354d(TAG, "drawTrsTextOnParagraphMask: orientation - " + sceneText.getOrient());
        Point[] poly = sceneText.getPoly();
        int length = poly.length;
        int i13 = 0;
        while (true) {
            str = " ";
            if (i13 >= length) {
                break;
            }
            Point point = poly[i13];
            LTTLogger.m8354d(TAG, "drawTrsTextOnParagraphMask: Original - " + point.x + " " + point.y);
            i13++;
        }
        Paint textAlignedPaint = SceneTextUtil.getTextAlignedPaint(ALIGN_MODE);
        float fontSize = sceneText.getFontSize();
        String str3 = TAG;
        LTTLogger.m8354d(str3, "Optimal size for current para is: " + fontSize);
        textAlignedPaint.setTextSize(fontSize);
        int iMin = Math.min((int) (((double) sceneText.getWidth()) * 0.075d), 15);
        float fMax = (float) Math.max(5.0d, sceneText.getMarginY());
        LTTLogger.m8354d(str3, "alignPtY : " + fMax);
        int[] iArr2 = new int[size];
        float[] fArr = new float[size];
        int iMax = Math.max((int) fontSize, 35);
        float f13 = iMax;
        textAlignedPaint.setTextSize(f13);
        int longestLine = SceneTextUtil.getLongestLine(splitTRSLines, textAlignedPaint);
        if (longestLine < splitTRSLines.size()) {
            int textWidth2 = SceneTextUtil.getTextWidth(splitTRSLines.get(longestLine), textAlignedPaint) + iMin;
            iArr = iArr2;
            double d11 = ((double) fMax) * 1.01d;
            double textHeight = ((double) SceneTextUtil.getTextHeight(splitTRSLines.get(longestLine), textAlignedPaint)) + d11;
            double d12 = size;
            float f14 = 16384.0f / (textWidth2 / f13);
            f11 = fMax;
            int iMin2 = Math.min(iMax, (int) Math.min(Math.ceil(f14), Math.ceil(16384.0f / (((int) ((textHeight * d12) + d11)) / f13))));
            textAlignedPaint.setTextSize(iMin2);
            if (iMin2 < iMax) {
                iMax = iMin2;
                while (true) {
                    if (SceneTextUtil.getTextWidth(splitTRSLines.get(longestLine), textAlignedPaint) + iMin <= 16384 && ((int) (((((double) SceneTextUtil.getTextHeight(splitTRSLines.get(longestLine), textAlignedPaint)) + d11) * d12) + d11)) <= 16384) {
                        break;
                    }
                    iMax--;
                    textAlignedPaint.setTextSize(iMax);
                }
            } else {
                iMax = iMin2;
            }
        } else {
            iArr = iArr2;
            f11 = fMax;
        }
        textAlignedPaint.setTextSize(Math.max(iMax, 3));
        float fMin = f11;
        int i14 = 0;
        float f15 = 0.0f;
        int i15 = 0;
        while (i14 < size) {
            String str4 = splitTRSLines.get(i14);
            if (TextUtils.isEmpty(str4) || str4.equals(str)) {
                i11 = i14;
                str2 = str;
                i12 = iMin;
                f12 = f15;
                LTTLogger.m8360w(TAG, "No String present in current trans line");
            } else {
                int textHeight2 = SceneTextUtil.getTextHeight(str4, textAlignedPaint);
                i11 = i14;
                int textWidth3 = SceneTextUtil.getTextWidth(str4, textAlignedPaint);
                str2 = str;
                String str5 = TAG;
                i12 = iMin;
                f12 = f15;
                LTTLogger.m8354d(str5, "Text width: " + textWidth3 + " Height: " + textHeight2);
                if (textWidth3 == 0 || textHeight2 == 0) {
                    LTTLogger.m8360w(str5, "Can't paint current line: ".concat(str4));
                } else {
                    int iMax2 = Math.max(i15, SceneTextUtil.getTextWidth(str4, textAlignedPaint) + i12);
                    if (textAlignedPaint.getTextSize() < f13) {
                        fMin = Math.min((fMin * f13) / textAlignedPaint.getTextSize(), 15.0f);
                        textAlignedPaint.setTextSize(f13);
                        iMax2 = Math.max(iMax2, SceneTextUtil.getTextWidth(str4, textAlignedPaint) + i12);
                    }
                    int textHeight3 = SceneTextUtil.getTextHeight(str4, textAlignedPaint);
                    iArr[i11] = textHeight3;
                    f15 = f12 + textHeight3;
                    this.mMaskHeight += textHeight3;
                    fArr[i11] = textAlignedPaint.getTextSize();
                    LTTLogger.m8354d(str5, "Drawing " + str4 + " at current height of " + f15 + " with width of " + SceneTextUtil.getTextWidth(str4, textAlignedPaint));
                    i15 = iMax2;
                }
                i14 = i11 + 1;
                str = str2;
                iMin = i12;
            }
            f15 = f12;
            i14 = i11 + 1;
            str = str2;
            iMin = i12;
        }
        int i16 = iMin;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.min(16384.0d, Math.pow(2.0d, Math.ceil(Math.log(i15) / Math.log(2.0d)))), (int) Math.min(16384.0d, Math.pow(2.0d, Math.ceil(Math.log(((size + 1) * fMin) + f15) / Math.log(2.0d)))), Bitmap.Config.ALPHA_8);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        int textAlignment = sceneText.getTextAlignment();
        int iMax3 = Math.max(3, SceneTextUtil.getTextHeight(splitTRSLines.get(longestLine), textAlignedPaint) / 15);
        float f16 = fMin;
        int i17 = 0;
        int iMax4 = 0;
        while (i17 < size) {
            String str6 = splitTRSLines.get(i17);
            textAlignedPaint.setTextSize(fArr[i17]);
            Rect rect = new Rect();
            ArrayList<String> arrayList = splitTRSLines;
            float f17 = f16 + iArr[i17];
            if (textAlignment == 1) {
                textWidth = (i15 - SceneTextUtil.getTextWidth(str6, textAlignedPaint)) / 2;
            } else {
                textWidth = textAlignment == 2 ? (i15 - SceneTextUtil.getTextWidth(str6, textAlignedPaint)) - i16 : i16;
            }
            int i18 = textWidth;
            if (Util.isRTLLanguage(destinationLangCode)) {
                textAlignedPaint.setTextAlign(Paint.Align.RIGHT);
                textWidth = SceneTextUtil.getTextWidth(str6, textAlignedPaint) + i18;
            }
            int i19 = size;
            int i21 = textAlignment;
            textAlignedPaint.getTextBounds(str6, 0, str6.length(), rect);
            if (iMax3 > 0) {
                textAlignedPaint.setStyle(Paint.Style.FILL_AND_STROKE);
                textAlignedPaint.setColor(Color.argb(0.5f, 0.0f, 0.0f, 0.0f));
                textAlignedPaint.setStrokeWidth(iMax3);
                textAlignedPaint.setStrokeMiter(2.0f);
                textAlignedPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.XOR));
                float f18 = textWidth;
                canvas.drawText(str6, f18, f17 - rect.bottom, textAlignedPaint);
                textAlignedPaint.setStyle(Paint.Style.FILL);
                textAlignedPaint.setColor(Color.argb(1.0f, 0.0f, 0.0f, 0.0f));
                textAlignedPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
                canvas.drawText(str6, f18, f17 - rect.bottom, textAlignedPaint);
            } else {
                textAlignedPaint.setStyle(Paint.Style.FILL);
                textAlignedPaint.setColor(Color.argb(1.0f, 0.0f, 0.0f, 0.0f));
                canvas.drawText(str6, textWidth, f17 - rect.bottom, textAlignedPaint);
            }
            iMax4 = Math.max(iMax4, SceneTextUtil.getTextWidth(str6, textAlignedPaint));
            f16 = f17 + fMin;
            i17++;
            splitTRSLines = arrayList;
            size = i19;
            textAlignment = i21;
        }
        sceneText.setTrsTextHeight((int) f16);
        sceneText.setTrsTextwidth((i16 * 2) + iMax4);
        LTTLogger.m8354d(TAG, "drawTrsTextMask:  maskHeight - " + bitmapCreateBitmap.getHeight() + " maskWidth - " + bitmapCreateBitmap.getWidth());
        if (Dump.IS_MASK_DUMP_ENABLE) {
            Dump.dumpBitmap(bitmapCreateBitmap.copy(Bitmap.Config.ARGB_8888, true), AbstractC10177l0.m19438d(System.currentTimeMillis(), "mask_java_dump_", ".png"), "Mask");
        }
        return bitmapCreateBitmap;
    }

    private int getMaxExtendedWidth(SceneText sceneText, SceneText sceneText2, CopyOnWriteArrayList<SceneText> copyOnWriteArrayList, int i11, int i12, int i13, int i14, boolean z9) {
        int i15 = i12;
        int i16 = 0;
        int i17 = i11;
        while (i17 <= i15) {
            int iM19435a = AbstractC10177l0.m19435a(i15, i17, 2, i17);
            if (isPossibleToExtend(sceneText, sceneText2, copyOnWriteArrayList, iM19435a, i13, i14, z9)) {
                i17 = iM19435a + 1;
                i16 = iM19435a;
            } else {
                i15 = iM19435a - 1;
            }
        }
        return i16;
    }

    private int getTextWidth(String str, Paint paint) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }

    private boolean isPossibleToExtend(SceneText sceneText, SceneText sceneText2, CopyOnWriteArrayList<SceneText> copyOnWriteArrayList, int i11, int i12, int i13, boolean z9) {
        int inputImageWidth = this.keyFrameParam.getInputImageWidth();
        int inputImageHeight = this.keyFrameParam.getInputImageHeight();
        Point[] poly = sceneText2.getPoly();
        Point[] extendedPolyValues = Util.getExtendedPolyValues(poly, i11, i12, i13, z9);
        if (Util.isPolyOutOfImageBound(poly, extendedPolyValues, inputImageWidth, inputImageHeight, 10)) {
            return false;
        }
        for (SceneText sceneText3 : copyOnWriteArrayList) {
            if (!sceneText3.isParagraphRendering() || sceneText3.getValue().equals(sceneText.getValue())) {
                for (SceneText sceneText4 : sceneText3.getComponents()) {
                    if (!sceneText4.getValue().equals(sceneText2.getValue())) {
                        boolean zIsLineOnTopOrBottom = Util.isLineOnTopOrBottom(sceneText2.getPoly(), sceneText4.getPoly(), sceneText.getPaddedBoxPoly(), sceneText3.getPaddedBoxPoly());
                        boolean zIsPolyValueIntersecting = Util.isPolyValueIntersecting(extendedPolyValues, sceneText4.getPaddedBoxPoly() == null ? sceneText4.getPoly() : sceneText4.getPaddedBoxPoly());
                        if (!zIsLineOnTopOrBottom && zIsPolyValueIntersecting) {
                            return false;
                        }
                    }
                }
            } else if (Util.isPolyValueIntersecting(extendedPolyValues, sceneText3.getPaddedBoxPoly())) {
                return false;
            }
        }
        return true;
    }

    private void makeParagraphTrsTextMask(SceneText sceneText, String[] strArr, int i11) {
        this.mIsTextValid = new boolean[i11];
        this.mMarginX = new int[i11];
        this.mLineWidth = new int[i11];
        this.mLineWidth_m = new int[i11];
        this.mLineHeight = new int[i11];
        this.mLineHeight_m = new int[i11];
        this.mMaskWidth = 0;
        this.mMaskHeight = 0;
        updateTrsTextMaskPoly(sceneText, strArr, i11);
        if (sceneText.isParagraphRendering() || !(this.mMaskWidth == 0 || this.mMaskHeight == 0)) {
            updateTrsTextMask(sceneText, strArr, i11);
            return;
        }
        sceneText.setTrsTextMask(null);
        for (int i12 = 0; i12 < i11; i12++) {
            sceneText.getComponents().get(i12).setTrsTextMaskPoly(null);
        }
    }

    private static void setDestinationLanguage(KeyFrameParam keyFrameParam) {
        destinationLangCode = keyFrameParam.getDestLanguage();
    }

    public static void setTextScaleX(boolean z9) {
        if (z9) {
            SCALE_X_ON = true;
            ALIGN_MODE = 1;
        } else {
            SCALE_X_ON = false;
            ALIGN_MODE = 0;
        }
    }

    private void setUpdatedPolyforTranslatedLines(SceneText sceneText, Point[] pointArr, int i11) {
        Point point = new Point();
        Point point2 = pointArr[0];
        point.x = point2.x;
        point.y = point2.y;
        Point point3 = new Point();
        point3.x = pointArr[0].x + i11;
        point3.y = pointArr[1].y;
        Point point4 = new Point();
        point4.x = pointArr[0].x + i11;
        point4.y = pointArr[2].y;
        Point point5 = new Point();
        Point point6 = pointArr[3];
        point5.x = point6.x;
        point5.y = point6.y;
        sceneText.setUpdatedTrsPoly(new Point[]{point, point3, point4, point5});
    }

    private void updateTrsTextMask(SceneText sceneText, String[] strArr, int i11) {
        int i12;
        int i13;
        ProcessTRL processTRL;
        SceneText sceneText2;
        String[] strArr2;
        int i14;
        Bitmap bitmapDrawTrsTextMask;
        if (!sceneText.isParagraphRendering()) {
            int i15 = 0;
            while (true) {
                if (i15 >= 16) {
                    i12 = 0;
                    break;
                }
                int i16 = this.mMaskWidth;
                int i17 = this.MIPMAP_SIZE[i15];
                if (i16 <= i17) {
                    i12 = i17;
                    break;
                }
                i15++;
            }
            int i18 = 0;
            while (true) {
                if (i18 >= 16) {
                    i13 = 0;
                    break;
                }
                int i19 = this.mMaskHeight;
                i13 = this.MIPMAP_SIZE[i18];
                if (i19 <= i13) {
                    break;
                } else {
                    i18++;
                }
            }
        } else {
            int width = sceneText.getWidth();
            int height = sceneText.getHeight();
            LTTLogger.m8357i(TAG, "Block W: " + width + " H: " + height);
            int i21 = 0;
            while (true) {
                if (i21 >= 16) {
                    i12 = 0;
                    break;
                }
                i12 = this.MIPMAP_SIZE[i21];
                if (width <= i12) {
                    break;
                } else {
                    i21++;
                }
            }
            int i22 = 0;
            while (true) {
                if (i22 >= 16) {
                    i13 = 0;
                    break;
                }
                i13 = this.MIPMAP_SIZE[i22];
                if (height <= i13) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        int i23 = i12;
        LTTLogger.m8357i(TAG, "maskWidth_mipmap : " + i23 + ", maskHeight_mipmap : " + i13);
        if (i23 == 0 || i13 == 0) {
            sceneText.setTrsTextMask(null);
            for (int i24 = 0; i24 < i11; i24++) {
                sceneText.getComponents().get(i24).setTrsTextMaskPoly(null);
            }
            return;
        }
        sceneText.setTextAlignment(TextAlignment.getAlignmentOfBlock(sceneText));
        if (sceneText.isParagraphRendering()) {
            bitmapDrawTrsTextMask = sceneText.getFontSize() != 0.0f ? drawTrsTextOnParagraphMask(sceneText) : null;
            sceneText2 = sceneText;
        } else {
            if (Dump.IS_UNIFORM_FONT_ENABLED) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                processTRL = this;
                sceneText2 = sceneText;
                strArr2 = strArr;
                i14 = i11;
                processTRL.decideFontSizeAndWidthForLine(strArr2, i14, sceneText2, i23, this.keyFrameParam.getSceneTexts());
                processTRL.totalTimeTakenForUniformFont = (System.currentTimeMillis() - jCurrentTimeMillis) + processTRL.totalTimeTakenForUniformFont;
            } else {
                processTRL = this;
                sceneText2 = sceneText;
                strArr2 = strArr;
                i14 = i11;
            }
            bitmapDrawTrsTextMask = processTRL.drawTrsTextMask(strArr2, i14, sceneText2);
        }
        sceneText2.setTrsTextMask(bitmapDrawTrsTextMask);
    }

    private void updateTrsTextMaskPoly(SceneText sceneText, String[] strArr, int i11) {
        int height;
        int width;
        if (sceneText.getDeviceOrientation() != 90) {
        }
        CopyOnWriteArrayList<SceneText> components = sceneText.getComponents();
        this.mMaskWidth = -1;
        this.mMaskHeight = 0;
        this.mMinLineHeight = 65536;
        boolean z9 = false;
        boolean z11 = false;
        for (int i12 = 0; i12 < i11; i12++) {
            components.get(i12).getVerticalType();
            String str = strArr[i12];
            Point[] poly = components.get(i12).getPoly();
            if (poly.length == 4) {
                Size optimalLineMaskSize = SceneTextUtil.getOptimalLineMaskSize(poly, str, 0);
                width = optimalLineMaskSize.getWidth();
                height = optimalLineMaskSize.getHeight();
                if (width == -1 || height == -1) {
                    height = 0;
                    width = 0;
                    z9 = true;
                }
            } else {
                height = 0;
                width = 0;
                z11 = true;
            }
            this.mIsTextValid[i12] = !TextUtils.isEmpty(str) && width > 0 && height > 0;
            if (this.mIsTextValid[i12]) {
                int i13 = (int) ((width * 0.02f) + 0.5f);
                int i14 = (i13 * 2) + width;
                int i15 = (((int) ((height * 0.02f) + 0.5f)) * 2) + height;
                this.mLineWidth[i12] = width;
                this.mMarginX[i12] = i13;
                this.mLineWidth_m[i12] = i14;
                this.mLineHeight[i12] = height;
                this.mLineHeight_m[i12] = i15;
                this.mMinLineHeight = Math.min(this.mMinLineHeight, height);
                Point[] pointArr = new Point[4];
                for (int i16 = 0; i16 < 4; i16++) {
                    pointArr[i16] = new Point();
                }
                Point[] trsTextMaskPoly = SceneTextUtil.getTrsTextMaskPoly(0, this.mMaskHeight, i14, i15);
                sceneText.getComponents().get(i12).setTrsTextMaskPoly(trsTextMaskPoly);
                if (i14 > this.mMaskWidth) {
                    this.mMaskWidth = i14;
                }
                this.mMaskHeight += i15;
                String str2 = TAG;
                StringBuilder sbM19444j = AbstractC10177l0.m19444j(i12, "Mask ", " => TrsTextMaskPoly: ");
                sbM19444j.append(Arrays.toString(trsTextMaskPoly));
                LTTLogger.m8354d(str2, sbM19444j.toString());
            } else {
                sceneText.getComponents().get(i12).setTrsTextMaskPoly(null);
            }
        }
        if (z9) {
            LTTLogger.m8355e(TAG, "Device orientation is not correct");
        }
        if (z11) {
            LTTLogger.m8355e(TAG, "Size of poly is not four!!");
        }
    }

    public void detectAndClearSameTranslatedResult() {
        for (SceneText sceneText : this.keyFrameParam.getSceneTexts()) {
            String str = TAG;
            LTTLogger.m8354d(str, "Paragraph type =" + sceneText.getTrlUnit());
            if (sceneText.isParagraphRendering()) {
                LTTLogger.m8354d(str, "Para Original =" + sceneText.getValue());
                LTTLogger.m8354d(str, "Para Translated =" + sceneText.getTrsValue());
                LTTLogger.m8354d(str, "Para Distributed =" + sceneText.getSplitTRSLines());
                if (Util.removeMoreThanOneSpaceBetweenWords(sceneText.getValue()).trim().equalsIgnoreCase(Util.removeMoreThanOneSpaceBetweenWords(sceneText.getTrsValue()).trim())) {
                    sceneText.getSplitTRSLines().clear();
                }
            } else {
                for (SceneText sceneText2 : sceneText.getComponents()) {
                    String str2 = TAG;
                    LTTLogger.m8354d(str2, "Line Original =" + sceneText2.getValue());
                    LTTLogger.m8354d(str2, "Line Translated =" + sceneText2.getTrsValue());
                    if (sceneText2.hasOnlyNumber()) {
                        LTTLogger.m8354d(str2, "Rendering skipped");
                        sceneText2.setTrsValue("");
                    } else if (sceneText2.getTrsValue().isBlank()) {
                        LTTLogger.m8354d(str2, "Empty mask rendering");
                        sceneText2.setTrsValue(" ");
                    } else if (Util.removeMoreThanOneSpaceBetweenWords(sceneText2.getValue()).trim().equalsIgnoreCase(Util.removeMoreThanOneSpaceBetweenWords(sceneText2.getTrsValue()).trim())) {
                        LTTLogger.m8354d(str2, "Rendering skipped");
                        sceneText2.setTrsValue("");
                    }
                }
            }
        }
    }

    public void generateTranslationMask() throws LttEngineException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = TAG;
        LTTLogger.m8354d(str, "--> doSceneTextFormatting");
        int size = this.keyFrameParam.getSceneTexts().size();
        setDestinationLanguage(this.keyFrameParam);
        if (size == 0) {
            LTTLogger.m8354d(str, "Number of paragraph is zero");
            throw new LttEngineException(-16, "Number of paragraph is zero");
        }
        for (int i11 = 0; i11 < size; i11++) {
            SceneText sceneText = this.keyFrameParam.getSceneTexts().get(i11);
            int size2 = sceneText.getComponents().size();
            if ((!sceneText.isParagraphRendering() || !sceneText.getSplitTRSLines().isEmpty()) && (sceneText.isParagraphRendering() || size2 != 0)) {
                CopyOnWriteArrayList<SceneText> components = sceneText.getComponents();
                String[] strArr = new String[size2];
                for (int i12 = 0; i12 < size2; i12++) {
                    strArr[i12] = components.get(i12).getTrsValue();
                }
                makeParagraphTrsTextMask(sceneText, strArr, size2);
                String str2 = TAG;
                StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Block : ", " Alignment : ");
                sbM19444j.append(sceneText.getTextAlignment());
                LTTLogger.m8354d(str2, sbM19444j.toString());
                this.keyFrameParam.getSceneTexts().set(i11, sceneText);
            }
        }
        String str3 = TAG;
        LTTLogger.m8358p(str3, "Uniform Font : " + this.totalTimeTakenForUniformFont + " ms");
        LTTLogger.m8358p(str3, "generateTranslationMask: Total time taken : " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        LTTLogger.m8354d(str3, "<-- doSceneTextFormatting");
    }

    public void getLinesToRestore(List<Path> list) {
        int i11 = 0;
        for (SceneText sceneText : this.keyFrameParam.getSceneTexts()) {
            String str = TAG;
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "getLinesToRestore: Distribution --> Block - ", " type =");
            sbM19444j.append(sceneText.getTrlUnit());
            LTTLogger.m8354d(str, sbM19444j.toString());
            if (sceneText.isParagraphRendering()) {
                LTTLogger.m8354d(str, "getLinesToRestore: Para Original - " + sceneText.getValue());
                LTTLogger.m8354d(str, "getLinesToRestore: Para Translated - " + sceneText.getTrsValue());
                LTTLogger.m8354d(str, "getLinesToRestore: Para Distributed - " + sceneText.getSplitTRSLines());
                if (Util.removeMoreThanOneSpaceBetweenWords(sceneText.getValue()).trim().equalsIgnoreCase(Util.removeMoreThanOneSpaceBetweenWords(sceneText.getTrsValue()).trim())) {
                    LTTLogger.m8354d(str, "getLinesToRestore: Para Restored");
                    list.add(getPath(sceneText.getPoly()));
                    sceneText.getSplitTRSLines().clear();
                }
            } else {
                for (SceneText sceneText2 : sceneText.getComponents()) {
                    String str2 = TAG;
                    LTTLogger.m8354d(str2, "getLinesToRestore: Line Original - " + sceneText2.getValue() + " hasOnlyNumber - " + sceneText2.hasOnlyNumber());
                    StringBuilder sb2 = new StringBuilder("getLinesToRestore: Line Translated - ");
                    sb2.append(sceneText2.getTrsValue());
                    LTTLogger.m8354d(str2, sb2.toString());
                    if (sceneText2.hasOnlyNumber()) {
                        LTTLogger.m8354d(str2, "getLinesToRestore: Rendering skipped");
                        sceneText2.setTrsValue("");
                    } else if (Util.removeMoreThanOneSpaceBetweenWords(sceneText2.getValue()).trim().equalsIgnoreCase(Util.removeMoreThanOneSpaceBetweenWords(sceneText2.getTrsValue()).trim())) {
                        LTTLogger.m8354d(str2, "getLinesToRestore: Line Restored");
                        list.add(getPath(sceneText2.getPoly()));
                        sceneText2.setTrsValue("");
                    }
                }
            }
            i11++;
        }
    }

    public Path getPath(Point[] pointArr) {
        Path path = new Path();
        Point point = pointArr[0];
        path.moveTo(point.x, point.y);
        Point point2 = pointArr[1];
        path.lineTo(point2.x, point2.y);
        Point point3 = pointArr[2];
        path.lineTo(point3.x, point3.y);
        Point point4 = pointArr[3];
        path.lineTo(point4.x, point4.y);
        path.close();
        return path;
    }
}
