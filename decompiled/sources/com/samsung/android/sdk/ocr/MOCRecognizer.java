package com.samsung.android.sdk.ocr;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.util.Log;
import com.samsung.android.ocr.MOCR;
import com.samsung.android.ocr.MOCROptions;
import com.samsung.android.ocr.MOCRResult;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
class MOCRecognizer implements IOCRecognizer {
    private static final String TAG = "MOCRecgonzier";
    private static HashMap<OCRLanguage, Integer> mMapID_MOCR;
    private int mLanguageID;
    private MOCR mocr;

    static {
        HashMap<OCRLanguage, Integer> map = new HashMap<>();
        mMapID_MOCR = map;
        map.put(OCRLanguage.AUTO, 1001);
        mMapID_MOCR.put(OCRLanguage.ENGLISH, 1);
        mMapID_MOCR.put(OCRLanguage.FRENCH, 11);
        mMapID_MOCR.put(OCRLanguage.GERMAN, 13);
        mMapID_MOCR.put(OCRLanguage.ITALIAN, 18);
        mMapID_MOCR.put(OCRLanguage.SPANISH, 26);
        mMapID_MOCR.put(OCRLanguage.KOREAN, 40);
        mMapID_MOCR.put(OCRLanguage.PORTUGUESE, 24);
        mMapID_MOCR.put(OCRLanguage.CHINESE, 60);
    }

    public MOCRecognizer(OCRLanguage oCRLanguage, boolean z9) {
        this.mocr = null;
        this.mLanguageID = getMOCRLanguageID(oCRLanguage);
        MOCR mocr = MOCR.getInstance(new MOCROptions.Builder().setGetCharResult(true).build());
        this.mocr = mocr;
        mocr.initialize(this.mLanguageID, z9);
    }

    private static int getMOCRLanguageID(OCRLanguage oCRLanguage) {
        return mMapID_MOCR.get(oCRLanguage).intValue();
    }

    public static boolean isSupported() {
        if (MOCR.isOCRSupport()) {
            return true;
        }
        Log.e(TAG, "MOCR does not supported!");
        return false;
    }

    public static boolean isSupportedLanguage(OCRLanguage oCRLanguage) {
        return mMapID_MOCR.containsKey(oCRLanguage);
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public void cancel() {
        Log.i(TAG, "MOCRecognizer::cancel");
        this.mocr.cancel();
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public OCRResult decode(String str, int i11, int i12) {
        MOCRResult.Page pageDecode;
        try {
            pageDecode = MOCR.decode(str, i11, i12);
        } catch (JSONException e2) {
            Log.e(TAG, "MOCRecognizer::decode() throw exception:", e2);
            pageDecode = null;
        }
        OCRResult oCRResult = new OCRResult();
        if (pageDecode != null) {
            MOCRConverter.convertPage(pageDecode, oCRResult);
            return oCRResult;
        }
        Log.e(TAG, "MOCRecognizer::decode() is Failed! mocrResult is null!");
        return oCRResult;
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public void destroy() {
        this.mocr.deinitialize();
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public boolean detect(Bitmap bitmap, OCRResult oCRResult) {
        Log.i(TAG, "MOCRecognizer::detect_ARGB_bmp() Used to MOCR library");
        MOCRResult.Page page = new MOCRResult.Page();
        int iDetect_ARGB_bmp = this.mocr.detect_ARGB_bmp(bitmap, page);
        boolean z9 = false;
        if (iDetect_ARGB_bmp != 0) {
            Log.e(TAG, "MOCRecognizer::detect_ARGB_bmp() MOCR(detect_ARGB_bmp) is Failed! ErrorCode : " + iDetect_ARGB_bmp);
        } else {
            MOCRResult.Block[] blockArr = page.blocks;
            if (blockArr != null && blockArr.length > 0) {
                z9 = true;
            }
            if (z9) {
                MOCRConverter.convertPage(page, oCRResult);
            } else {
                Log.e(TAG, "MOCRecognizer::detect_ARGB_bmp() MOCR(detect_ARGB_bmp) is Failed! There is no detected text block");
            }
        }
        oCRResult.getProcessInfo().setHasText(z9);
        return z9;
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public boolean detectBlock(Bitmap bitmap, Point[] pointArr) {
        return detectBlock(bitmap, new Point(bitmap.getWidth() / 2, bitmap.getHeight() / 2), pointArr);
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public boolean detectText(Bitmap bitmap) {
        Log.i(TAG, "MOCRecognizer::detectText_ARGB_bmp() Used to MOCR library");
        return this.mocr.detectText_ARGB_bmp(bitmap);
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public String encode(String[] strArr, OCRResult oCRResult, int i11, int i12) {
        String strM19442h = "";
        if (oCRResult == null) {
            Log.e(TAG, "MOCRecognizer::encode() is Failed! ocrResult is null!");
            return "";
        }
        for (String str : strArr) {
            strM19442h = AbstractC10177l0.m19442h(strM19442h, str, ";");
        }
        return MOCR.encode(strArr, MOCRConverter.convertOCRResult(oCRResult), i11, i12);
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public String getVersion() {
        MOCR mocr = this.mocr;
        String version = mocr != null ? mocr.getVersion() : "";
        Log.i(TAG, "Version(MOCR) = " + version);
        return version;
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public boolean hasText(Bitmap bitmap) {
        Log.i(TAG, "Deprecated: MOCRecognizer::detectText_ARGB_bmp() Used to MOCR library");
        return this.mocr.detectText_ARGB_bmp(bitmap);
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public boolean recognize(Bitmap bitmap, OCRResult oCRResult) {
        return recognize(bitmap, new HashMap(), oCRResult);
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public boolean recognizeBlockAt(Bitmap bitmap, Point point, boolean z9, OCRResult oCRResult) {
        Log.i(TAG, "MOCRecognizer::recognizeBlock_ARGB() Used to MOCR library");
        return false;
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public boolean recognizeDetectedLines(Bitmap bitmap, OCRResult oCRResult) {
        return recognize(bitmap, oCRResult);
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public boolean detectBlock(Bitmap bitmap, Point point, Point[] pointArr) {
        Log.i(TAG, "Use MOCR::detectBlock_ARGB_bmp");
        return false;
    }

    @Override // com.samsung.android.sdk.ocr.IOCRecognizer
    public boolean recognize(Bitmap bitmap, Map<String, Object> map, OCRResult oCRResult) {
        Log.i(TAG, "MOCRecognizer::process_ARGB_bmp() Used to MOCR library");
        Log.i(TAG, "MOCRecognizer::process_ARGB_bmp() ID: " + this.mLanguageID);
        MOCRResult.Page page = new MOCRResult.Page();
        int iProcess_ARGB_bmp = this.mocr.process_ARGB_bmp(bitmap, page, map);
        if (iProcess_ARGB_bmp == 0) {
            MOCRConverter.convertPage(page, oCRResult);
            return true;
        }
        Log.e(TAG, "MOCRecognizer::recognize() MOCR(process_ARGB_bmp) is Failed! ErrorCode : " + iProcess_ARGB_bmp);
        return false;
    }
}
