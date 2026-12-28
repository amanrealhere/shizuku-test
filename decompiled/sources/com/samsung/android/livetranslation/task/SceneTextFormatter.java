package com.samsung.android.livetranslation.task;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Size;
import com.samsung.android.livetranslation.common.Dump;
import com.samsung.android.livetranslation.text.KeyFrame;
import com.samsung.android.livetranslation.text.SceneText;
import com.samsung.android.livetranslation.util.LTTLogger;
import com.samsung.android.livetranslation.util.SceneTextUtil;
import com.samsung.android.livetranslation.util.Util;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class SceneTextFormatter {
    private static int ALIGN_MODE = 0;
    private static final float BASE_RATIO_Y = 0.2f;
    private static final float MARGIN_RATIO_X = 0.02f;
    private static final float MARGIN_RATIO_Y = 0.02f;
    private static final int MIPMAP_NUM = 16;
    private static final boolean SCALE_TEXT_ON = true;
    private static boolean SCALE_X_ON = false;
    static final String TAG = "SceneTextFormatter";
    private static String destinationLangCode;
    private int mMaskHeight;
    private int mMaskWidth;
    private final int[] MIPMAP_SIZE = {2, 4, 8, 16, 32, 64, 128, 256, 512, SpenSettingSelectionInfo.FIND_TYPE_FORMULA, SpenSettingSelectionInfo.FIND_TYPE_TABLE, SpenSettingSelectionInfo.FIND_TYPE_WEB, SpenSettingSelectionInfo.FIND_TYPE_PAINTING, 16384, SpenSettingSelectionInfo.FIND_TYPE_VIDEO, SpenSettingSelectionInfo.FIND_TYPE_LINK};
    private boolean[] mIsTextValid = null;
    private int[] mMarginX = null;
    private int[] mLineWidth = null;
    private int[] mLineWidth_m = null;
    private int[] mLineHeight = null;
    private int[] mLineHeight_m = null;

    private void drawTrsTextMask(Bitmap bitmap, String[] strArr, int i11, SceneText sceneText) throws Throwable {
        int i12;
        float f11;
        int i13;
        int i14;
        Canvas canvas = new Canvas(bitmap);
        int i15 = 0;
        canvas.drawColor(0);
        Paint textAlignedPaint = SceneTextUtil.getTextAlignedPaint(ALIGN_MODE);
        CopyOnWriteArrayList<SceneText> components = sceneText.getComponents();
        int i16 = 0;
        int i17 = 0;
        while (i16 < i11) {
            if (this.mIsTextValid[i16]) {
                String str = strArr[i16];
                int i18 = this.mLineHeight[i16];
                float f12 = 0.5f;
                int i19 = (int) ((i18 * 0.2f) + 0.5f);
                textAlignedPaint.setTextSize(i18);
                float fMax = this.mLineWidth[i16] / Math.max(getTextWidth(str, textAlignedPaint), 1);
                if (!SCALE_X_ON && fMax > 1.0f) {
                    fMax = 1.0f;
                }
                textAlignedPaint.setTextScaleX(fMax);
                while (true) {
                    f11 = f12;
                    if (SceneTextUtil.getTextHeight(str, textAlignedPaint) <= this.mLineHeight[i16] - i19) {
                        break;
                    }
                    i18--;
                    textAlignedPaint.setTextSize(i18);
                    f12 = f11;
                }
                if (SceneTextUtil.getTextWidth(str, textAlignedPaint) != this.mLineWidth[i16]) {
                    int i21 = i15;
                    boolean z9 = true;
                    while (z9) {
                        i21++;
                        textAlignedPaint = new Paint(textAlignedPaint);
                        float fMax2 = (this.mLineWidth[i16] / Math.max(getTextWidth(str, textAlignedPaint), 1)) * fMax;
                        fMax = (SCALE_X_ON || fMax2 <= 1.0f) ? fMax2 : 1.0f;
                        textAlignedPaint.setTextScaleX(fMax);
                        int textWidth = SceneTextUtil.getTextWidth(str, textAlignedPaint);
                        int i22 = this.mLineWidth[i16];
                        if ((textWidth <= i22 && (i22 - SceneTextUtil.getTextWidth(str, textAlignedPaint) < 10 || 10 <= i21)) || 100 <= i21) {
                            z9 = false;
                        }
                    }
                }
                int i23 = ALIGN_MODE;
                if (i23 == 0) {
                    i13 = this.mMarginX[i16];
                } else if (i23 != 1) {
                    i13 = i23 != 2 ? 0 : (this.mLineWidth_m[i16] - 1) - this.mMarginX[i16];
                } else {
                    i13 = (int) ((this.mLineWidth_m[i16] / 2.0f) + f11);
                }
                if (Util.isRTLLanguage(destinationLangCode)) {
                    textAlignedPaint.setTextAlign(Paint.Align.RIGHT);
                    i14 = this.mLineWidth[i16] - i13;
                } else {
                    i14 = 0;
                }
                canvas.drawText(strArr[i16], i14, ((this.mLineHeight[i16] - 1) + i17) - i19, textAlignedPaint);
                Rect rect = new Rect();
                String str2 = strArr[i16];
                i12 = 0;
                textAlignedPaint.getTextBounds(str2, 0, str2.length(), rect);
                setUpdatedPolyforTranslatedLines(components.get(i16), components.get(i16).getPoly(), rect.width());
                i17 += this.mLineHeight_m[i16];
            } else {
                i12 = i15;
            }
            i16++;
            i15 = i12;
        }
        if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_MASK_DUMP_ENABLE) {
            Dump.dumpBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, true), AbstractC10177l0.m19438d(Util.getTimeInMilliSecond(), "mask_java_dump_", ".png"), "Mask");
        }
    }

    private void drawTrsTextOnParagraphMask(Bitmap bitmap, SceneText sceneText) throws Throwable {
        ArrayList<String> arrayList;
        int i11;
        boolean z9;
        ArrayList<String> splitTRSLines = sceneText.getSplitTRSLines();
        int size = splitTRSLines.size();
        Canvas canvas = new Canvas(bitmap);
        boolean z11 = false;
        canvas.drawColor(0);
        LTTLogger.m8426d(TAG, "drawTrsTextOnParagraphMask: orientation - " + sceneText.getOrient());
        for (Point point : sceneText.getPoly()) {
            LTTLogger.m8426d(TAG, "drawTrsTextOnParagraphMask: Original - " + point.x + " " + point.y);
        }
        Paint textAlignedPaint = SceneTextUtil.getTextAlignedPaint(ALIGN_MODE);
        float fontSize = sceneText.getFontSize();
        String str = TAG;
        LTTLogger.m8426d(str, "Opti size for current para is: " + fontSize);
        textAlignedPaint.setTextSize(fontSize);
        int width = sceneText.getWidth();
        int iMin = Math.min((int) (((double) width) * 0.075d), 15);
        double marginY = sceneText.getMarginY();
        LTTLogger.m8426d(str, "alignPtY : " + marginY);
        if (Util.isRTLLanguage(destinationLangCode)) {
            textAlignedPaint.setTextAlign(Paint.Align.RIGHT);
            iMin = width - iMin;
        }
        int i12 = 0;
        double d11 = marginY;
        while (i12 < size) {
            String str2 = splitTRSLines.get(i12);
            if (TextUtils.isEmpty(str2) || str2.equals(" ")) {
                arrayList = splitTRSLines;
                i11 = size;
                z9 = z11;
                LTTLogger.m8431w(TAG, "No String present in current trans line");
            } else {
                int textHeight = SceneTextUtil.getTextHeight(str2, textAlignedPaint);
                int textWidth = SceneTextUtil.getTextWidth(str2, textAlignedPaint);
                String str3 = TAG;
                arrayList = splitTRSLines;
                i11 = size;
                LTTLogger.m8426d(str3, "Text width: " + textWidth + " Height: " + textHeight);
                if (textWidth == 0 || textHeight == 0) {
                    z9 = false;
                    LTTLogger.m8431w(str3, "Can't paint current line: ".concat(str2));
                } else {
                    double d12 = d11 + ((double) textHeight);
                    canvas.drawText(str2, iMin, ((float) d12) - SceneTextUtil.getTextBottom(str2, textAlignedPaint), textAlignedPaint);
                    LTTLogger.m8426d(str3, "Drawing " + str2 + " at current height of " + d12 + " with width of " + SceneTextUtil.getTextWidth(str2, textAlignedPaint));
                    z9 = false;
                    textAlignedPaint.getTextBounds(str2, 0, str2.length(), new Rect());
                    d11 = d12 + marginY;
                }
            }
            i12++;
            z11 = z9;
            splitTRSLines = arrayList;
            size = i11;
        }
        LTTLogger.m8426d(TAG, "drawTrsTextMask:  maskHeight - " + bitmap.getHeight() + " maskWidth - " + bitmap.getWidth());
        if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_MASK_DUMP_ENABLE) {
            Dump.dumpBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, true), AbstractC10177l0.m19438d(Util.getTimeInMilliSecond(), "mask_java_dump_", ".png"), "Mask");
        }
    }

    private int getTextWidth(String str, Paint paint) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }

    private void makeParagraphTrsTextMask(SceneText sceneText, String[] strArr, int i11, KeyFrame.TRL_UNIT trl_unit) throws Throwable {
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
            updateTrsTextMask(sceneText, strArr, i11, trl_unit);
            return;
        }
        sceneText.setTrsTextMask(null);
        for (int i12 = 0; i12 < i11; i12++) {
            sceneText.getComponents().get(i12).setTrsTextMaskPoly(null);
        }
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

    private void updateTrsTextMask(SceneText sceneText, String[] strArr, int i11, KeyFrame.TRL_UNIT trl_unit) throws Throwable {
        int i12;
        int i13;
        if (!sceneText.isParagraphRendering()) {
            int i14 = 0;
            while (true) {
                if (i14 >= 16) {
                    i12 = 0;
                    break;
                }
                int i15 = this.mMaskWidth;
                int i16 = this.MIPMAP_SIZE[i14];
                if (i15 <= i16) {
                    i12 = i16;
                    break;
                }
                i14++;
            }
            int i17 = 0;
            while (true) {
                if (i17 >= 16) {
                    i13 = 0;
                    break;
                }
                int i18 = this.mMaskHeight;
                i13 = this.MIPMAP_SIZE[i17];
                if (i18 <= i13) {
                    break;
                } else {
                    i17++;
                }
            }
        } else {
            int width = sceneText.getWidth();
            int height = sceneText.getHeight();
            LTTLogger.m8428i(TAG, "Block W: " + width + " H: " + height);
            int i19 = 0;
            while (true) {
                if (i19 >= 16) {
                    i12 = 0;
                    break;
                }
                i12 = this.MIPMAP_SIZE[i19];
                if (width <= i12) {
                    break;
                } else {
                    i19++;
                }
            }
            int i21 = 0;
            while (true) {
                if (i21 >= 16) {
                    i13 = 0;
                    break;
                }
                i13 = this.MIPMAP_SIZE[i21];
                if (height <= i13) {
                    break;
                } else {
                    i21++;
                }
            }
        }
        LTTLogger.m8428i(TAG, "maskWidth_mipmap : " + i12 + ", maskHeight_mipmap : " + i13);
        if (i12 == 0 || i13 == 0) {
            sceneText.setTrsTextMask(null);
            for (int i22 = 0; i22 < i11; i22++) {
                sceneText.getComponents().get(i22).setTrsTextMaskPoly(null);
            }
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i12, i13, Bitmap.Config.ALPHA_8);
        if (!sceneText.isParagraphRendering()) {
            drawTrsTextMask(bitmapCreateBitmap, strArr, i11, sceneText);
        } else if (sceneText.getFontSize() != 0.0f) {
            drawTrsTextOnParagraphMask(bitmapCreateBitmap, sceneText);
        }
        sceneText.setTrsTextMask(bitmapCreateBitmap);
    }

    private void updateTrsTextMaskPoly(SceneText sceneText, String[] strArr, int i11) {
        int height;
        int width;
        if (sceneText.getDeviceOrientation() != 90) {
        }
        CopyOnWriteArrayList<SceneText> components = sceneText.getComponents();
        this.mMaskWidth = -1;
        this.mMaskHeight = 0;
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
                LTTLogger.m8426d(str2, sbM19444j.toString());
            } else {
                sceneText.getComponents().get(i12).setTrsTextMaskPoly(null);
            }
        }
        if (z9) {
            LTTLogger.m8427e(TAG, "Device orientation is not correct");
        }
        if (z11) {
            LTTLogger.m8427e(TAG, "Size of poly is not four!!");
        }
    }

    public void doSceneTextFormatting(KeyFrame keyFrame) {
        String str = TAG;
        LTTLogger.m8426d(str, "--> doSceneTextFormatting");
        KeyFrame.TRL_UNIT tRLUnit = keyFrame.getTRLUnit();
        int size = keyFrame.getSceneTexts().size();
        destinationLangCode = keyFrame.getTarLang();
        if (size == 0) {
            LTTLogger.m8426d(str, "Number of paragraph is zero");
            return;
        }
        for (int i11 = 0; i11 < size; i11++) {
            SceneText sceneText = keyFrame.getSceneTexts().get(i11);
            int size2 = sceneText.getComponents().size();
            if ((!sceneText.isParagraphRendering() || !sceneText.getSplitTRSLines().isEmpty()) && (sceneText.isParagraphRendering() || size2 != 0)) {
                CopyOnWriteArrayList<SceneText> components = sceneText.getComponents();
                String[] strArr = new String[size2];
                for (int i12 = 0; i12 < size2; i12++) {
                    strArr[i12] = components.get(i12).getTrsValue();
                }
                makeParagraphTrsTextMask(sceneText, strArr, size2, tRLUnit);
                keyFrame.getSceneTexts().set(i11, sceneText);
            }
        }
        LTTLogger.m8426d(TAG, "<-- doSceneTextFormatting");
    }
}
