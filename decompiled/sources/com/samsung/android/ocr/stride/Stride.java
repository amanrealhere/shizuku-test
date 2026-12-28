package com.samsung.android.ocr.stride;

import android.content.res.Resources;
import android.graphics.Point;
import com.samsung.android.ocr.MOCR;
import com.samsung.android.ocr.MOCRConstants;
import com.samsung.android.ocr.MOCRImage;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.ocr.MOCRLog;
import com.samsung.android.ocr.MOCROptions;
import com.samsung.android.ocr.MOCRResult;
import com.samsung.android.ocr.stride.postocr.PostProcessCorrection;
import com.samsung.android.ocr.stride.postocr.entity.DateCorrection;
import com.samsung.android.ocr.stride.postocr.entity.EmailCorrection;
import com.samsung.android.ocr.stride.postocr.entity.PhoneNumberCorrection;
import com.samsung.android.ocr.stride.postocr.entity.TimeCorrection;
import com.samsung.android.ocr.stride.postocr.entity.URLCorrection;
import com.samsung.android.ocr.stride.postocr.entity.UnitCorrection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Stride extends MOCR {
    private static final int NO_LANG = -1;
    private static final String TAG = "Stride";
    private static volatile Stride stride;
    private int lang;

    public static class IconResult {
        public Point[] iconRect;
    }

    private static native void Cancel();

    private static native synchronized void Close();

    private static native synchronized int Detect(MOCRImage mOCRImage, MOCRResult.Page page);

    private static native synchronized boolean DetectDocument(MOCRImage mOCRImage, long[] jArr);

    public static native synchronized IconResult[] DetectIcon(MOCRImage mOCRImage);

    public static native synchronized int DetectOrientation(MOCRImage mOCRImage);

    public static native synchronized int DetectOrientationModel(MOCRImage mOCRImage);

    private static native synchronized int DetectScript(MOCRImage mOCRImage);

    private static native synchronized int DetectScriptAll(MOCRImage mOCRImage, MOCRResult.Page page);

    public static native synchronized int DetectTableCells(MOCRImage mOCRImage, MOCRResult.Page page, boolean z9);

    private static native synchronized boolean DetectText(MOCRImage mOCRImage);

    public static native synchronized int DetectWoLayout(MOCRImage mOCRImage, MOCRResult.Page page);

    private static native synchronized String GetBuildType();

    private static native String GetVersion();

    private static native synchronized int Init(String str, int i11);

    private static native synchronized int Init(String str, int i11, boolean z9);

    public static native synchronized int MakeSmoothPoly(MOCRImage mOCRImage, MOCRResult.Page page);

    private static native synchronized int Recognize(MOCRImage mOCRImage, MOCRResult.Page page);

    public static native synchronized int RecognizeWithLD(MOCRImage mOCRImage, MOCRResult.Page page);

    private static native synchronized int RecognizeWithOptions(MOCRImage mOCRImage, MOCRResult.Page page, Map<String, Object> map);

    public static native synchronized int RecognizeWithReadingOrder(MOCRImage mOCRImage, MOCRResult.Page page);

    public static native synchronized int RecognizeWithTightBounds(MOCRImage mOCRImage, MOCRResult.Page page);

    public static native synchronized int RecognizeWoLD(MOCRImage mOCRImage, MOCRResult.Page page);

    public static native synchronized void SetFileNameForDebug(String str);

    private static native synchronized void SetOptions(MOCROptions mOCROptions);

    private int getDeviceLang() {
        return MOCRLang.getLangFromLocale(Resources.getSystem().getConfiguration().getLocales().get(0));
    }

    public static Stride getInstance() {
        if (stride == null) {
            synchronized (Stride.class) {
                try {
                    if (stride == null) {
                        stride = new Stride();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return stride;
    }

    public static native List<MOCRResult.TreeNode> getPerformanceMonitor();

    private int postProcessRecognition(MOCRResult.Page page, int i11) {
        if (i11 == MOCRConstants.MOCRStatus.MOCRSuccess.getValue() && getBuildType().equalsIgnoreCase("Default")) {
            MOCRLog.m8464d(TAG, "Entity PostProcess start");
            EmailCorrection.validateEmailLine(page);
            URLCorrection.validateURLLine(page);
            PhoneNumberCorrection.validatePhoneLine(page);
            DateCorrection.validateDateFormat(page);
            TimeCorrection.validateTimeFormat(page);
            UnitCorrection.validateUnits(page);
            try {
                PostProcessCorrection.process(page);
            } catch (IndexOutOfBoundsException e2) {
                MOCRLog.m8465e(TAG, "Error in PostProcessCorrection due to bounds");
                e2.printStackTrace();
            }
            MOCRLog.m8464d(TAG, "Entity PostProcess end");
        }
        this.lang = page.ocrLang;
        MOCRLog.m8464d(TAG, "OCR Lang is " + this.lang);
        return i11;
    }

    public static native synchronized int recognizeLayout(MOCRImage mOCRImage, MOCRResult.Page page);

    @Override // com.samsung.android.ocr.MOCR
    public int cvtToLang(int i11) {
        return i11;
    }

    @Override // com.samsung.android.ocr.MOCR
    public void deinit() {
        Close();
    }

    @Override // com.samsung.android.ocr.MOCR
    public int detect(byte[] bArr, int i11, int i12, MOCRConstants.MOCRPxlFmt mOCRPxlFmt, MOCRResult.Page page) {
        return Detect(MOCRImage.fromByteArray(bArr, i12, i11, mOCRPxlFmt.getValue()), page);
    }

    @Override // com.samsung.android.ocr.MOCR
    public int detectOrientation_ARGB(MOCRImage mOCRImage) {
        return DetectOrientation(mOCRImage);
    }

    public int detectScript(MOCRImage mOCRImage) {
        return mOCRImage == null ? MOCRConstants.MOCRStatus.MOCRUnsupportedFormat.getValue() : DetectScript(mOCRImage);
    }

    public int detectScriptAll(MOCRImage mOCRImage, MOCRResult.Page page) {
        return mOCRImage == null ? MOCRConstants.MOCRStatus.MOCRUnsupportedFormat.getValue() : DetectScriptAll(mOCRImage, page);
    }

    @Override // com.samsung.android.ocr.MOCR
    public boolean detectText(byte[] bArr, int i11, int i12, MOCRConstants.MOCRPxlFmt mOCRPxlFmt) {
        return DetectText(MOCRImage.fromByteArray(bArr, i12, i11, mOCRPxlFmt.getValue()));
    }

    @Override // com.samsung.android.ocr.MOCR
    public boolean detectText_ARGB(MOCRImage mOCRImage) {
        if (mOCRImage == null) {
            return false;
        }
        return DetectText(mOCRImage);
    }

    @Override // com.samsung.android.ocr.MOCR
    public int detect_ARGB(MOCRImage mOCRImage, MOCRResult.Page page) {
        return mOCRImage == null ? MOCRConstants.MOCRStatus.MOCRUnsupportedFormat.getValue() : Detect(mOCRImage, page);
    }

    @Override // com.samsung.android.ocr.MOCR
    public String getBuildType() {
        try {
            return GetBuildType();
        } catch (UnsatisfiedLinkError e2) {
            e2.printStackTrace();
            return "Default";
        }
    }

    @Override // com.samsung.android.ocr.MOCR
    public String getVersion() {
        return GetVersion();
    }

    @Override // com.samsung.android.ocr.MOCR
    public int init(String str, int i11, boolean z9) {
        this.lang = i11;
        if (i11 == 1001) {
            this.lang = getDeviceLang();
            MOCRLog.m8466i(TAG, "Auto Device Lang - " + this.lang);
        }
        return Init(str, this.lang, z9);
    }

    public boolean isDocumentImage(MOCRImage mOCRImage, long[] jArr) {
        if (mOCRImage == null) {
            return false;
        }
        return DetectDocument(mOCRImage, jArr);
    }

    @Override // com.samsung.android.ocr.MOCR
    public void requestCancel() {
        Cancel();
    }

    @Override // com.samsung.android.ocr.MOCR
    public int run(byte[] bArr, int i11, int i12, MOCRConstants.MOCRPxlFmt mOCRPxlFmt, MOCRResult.Page page) {
        return postProcessRecognition(page, Recognize(MOCRImage.fromByteArray(bArr, i12, i11, mOCRPxlFmt.getValue()), page));
    }

    @Override // com.samsung.android.ocr.MOCR
    public int run_ARGB(MOCRImage mOCRImage, MOCRResult.Page page) {
        return mOCRImage == null ? MOCRConstants.MOCRStatus.MOCRUnsupportedFormat.getValue() : postProcessRecognition(page, Recognize(mOCRImage, page));
    }

    @Override // com.samsung.android.ocr.MOCR
    public void set_options(MOCROptions mOCROptions) {
        SetOptions(mOCROptions);
    }

    @Override // com.samsung.android.ocr.MOCR
    public int run_ARGB(MOCRImage mOCRImage, MOCRResult.Page page, Map<String, Object> map) {
        if (mOCRImage == null) {
            return MOCRConstants.MOCRStatus.MOCRUnsupportedFormat.getValue();
        }
        return postProcessRecognition(page, RecognizeWithOptions(mOCRImage, page, map));
    }

    @Override // com.samsung.android.ocr.MOCR
    public int init(String str, int i11) {
        this.lang = i11;
        if (i11 == 1001) {
            this.lang = getDeviceLang();
            MOCRLog.m8466i(TAG, "Auto Device Lang - " + this.lang);
        }
        return Init(str, this.lang);
    }
}
