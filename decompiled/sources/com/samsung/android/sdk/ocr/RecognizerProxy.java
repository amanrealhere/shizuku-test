package com.samsung.android.sdk.ocr;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.samsung.android.sdk.ocr.service.IOCRService;
import com.samsung.android.sdk.ocr.service.OCRServiceBundleUtils;
import com.samsung.android.sdk.ocr.service.OCRServiceCreator;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class RecognizerProxy implements IRecognizer {
    private static final String TAG = "RecognizerProxy";
    private OCRLanguage mOCRLanguage;
    private OCRServiceCreator mOCRServiceCreator;
    private OCRType mOCRType;
    private String mUUID;

    public RecognizerProxy(RecognizerParams recognizerParams) throws OCRException.CallOnMainThreadException, OCRException.UnsupportedRecognizerException {
        this(recognizerParams.context, recognizerParams.ocrType, recognizerParams.language);
    }

    private void checkServiceStatus() {
        if (this.mOCRServiceCreator == null) {
            throw new OCRException.InvalidUsageException("RecognizerProxy is closed or has not been created");
        }
    }

    private static void checkThread() throws OCRException.CallOnMainThreadException {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            return;
        }
        Log.e(TAG, "used in main thread of RecognizerProxy!");
        throw new OCRException.CallOnMainThreadException("Should use RecognizerProxy in worker thread!");
    }

    private IOCRService connectOCRService() {
        checkThread();
        checkServiceStatus();
        return getConnectedService();
    }

    private Bundle getBitmapBundle(Bitmap bitmap) {
        return OCRServiceBundleUtils.getBitmapBundle(this.mOCRType.getValue(), this.mOCRLanguage.toString(), this.mUUID, bitmap);
    }

    private Bundle getBundleForHasTextSpecialCase(Bitmap bitmap, boolean z9) {
        return OCRServiceBundleUtils.getBundleForHasTextSpecialCase(this.mOCRType.getValue(), this.mOCRLanguage.toString(), this.mUUID, bitmap, z9);
    }

    private IOCRService getConnectedService() {
        this.mOCRServiceCreator.connect();
        IOCRService service = this.mOCRServiceCreator.getService();
        if (service != null) {
            return service;
        }
        throw new OCRException.InvalidUsageException("Service is not connected");
    }

    private Bundle getDefaultBundle() {
        return OCRServiceBundleUtils.getDefaultBundle(this.mOCRType.getValue(), this.mOCRLanguage.toString(), this.mUUID);
    }

    public static boolean isSupported(OCRType oCRType) {
        if (oCRType == OCRType.OCR_HANDWRITTEN) {
            return true;
        }
        return MOCRecognizer.isSupported();
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public void cancel() throws OCRException.CallOnMainThreadException {
        Log.i(TAG, "RecognizerProxy cancel()");
        checkThread();
        if (this.mOCRServiceCreator != null) {
            try {
                getConnectedService().cancel(getDefaultBundle());
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public void close() throws OCRException.CallOnMainThreadException {
        Log.i(TAG, "RecognizerProxy close()");
        checkThread();
        if (this.mOCRServiceCreator != null) {
            try {
                getConnectedService().close(getDefaultBundle());
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
            this.mOCRServiceCreator.close();
            this.mOCRServiceCreator = null;
        }
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public OCRResult decode(String str, int i11, int i12) throws OCRException.CallOnMainThreadException {
        if (str == null) {
            return null;
        }
        IOCRService iOCRServiceConnectOCRService = connectOCRService();
        try {
            Bundle jSONBundle = OCRServiceBundleUtils.getJSONBundle(str);
            OCRServiceBundleUtils.putImageSizeInBundle(jSONBundle, i11, i12);
            Bundle bundleDecode = iOCRServiceConnectOCRService.decode(jSONBundle);
            if (bundleDecode != null) {
                return OCRServiceBundleUtils.getOCRResultFromBundle(bundleDecode, null);
            }
            return null;
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public boolean detect(Bitmap bitmap, OCRResult oCRResult) throws OCRException.CallOnMainThreadException {
        if (!RecognizerAPIChecker.isValidParameter(bitmap, oCRResult)) {
            return false;
        }
        try {
            Bundle bundleDetect = connectOCRService().detect(getBitmapBundle(bitmap));
            if (bundleDetect != null) {
                return OCRServiceBundleUtils.getResultFromBundle(bundleDetect, oCRResult);
            }
            return false;
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public boolean detectBlock(Bitmap bitmap, Point[] pointArr) throws OCRException.CallOnMainThreadException {
        return detectBlock(bitmap, new Point(bitmap.getWidth() / 2, bitmap.getHeight() / 2), pointArr);
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public boolean detectText(Bitmap bitmap) throws OCRException.CallOnMainThreadException {
        if (!RecognizerAPIChecker.isValidParameter(bitmap)) {
            return false;
        }
        try {
            return connectOCRService().detectText(getBitmapBundle(bitmap));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public String encode(String[] strArr, OCRResult oCRResult, int i11, int i12) throws OCRException.CallOnMainThreadException {
        if (strArr != null && oCRResult != null) {
            IOCRService iOCRServiceConnectOCRService = connectOCRService();
            try {
                Bundle oCRResultBundle = OCRServiceBundleUtils.getOCRResultBundle(oCRResult);
                OCRServiceBundleUtils.putOCRTagsInBundle(oCRResultBundle, strArr);
                OCRServiceBundleUtils.putImageSizeInBundle(oCRResultBundle, i11, i12);
                Bundle bundleEncode = iOCRServiceConnectOCRService.encode(oCRResultBundle);
                if (bundleEncode != null) {
                    return OCRServiceBundleUtils.getResultFromBundle(bundleEncode, (String) null);
                }
                return null;
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public void finalize() throws OCRException.CallOnMainThreadException {
        close();
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public boolean hasText(Bitmap bitmap) throws OCRException.CallOnMainThreadException {
        if (!RecognizerAPIChecker.isValidParameter(bitmap)) {
            return false;
        }
        try {
            return connectOCRService().hasText(getBitmapBundle(bitmap));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public boolean isHandwritten(Bitmap bitmap) throws OCRException.CallOnMainThreadException {
        if (!RecognizerAPIChecker.isValidParameter(bitmap)) {
            return false;
        }
        try {
            return connectOCRService().isHandwritten(getBitmapBundle(bitmap));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public boolean isPrinted(Bitmap bitmap) throws OCRException.CallOnMainThreadException {
        if (!RecognizerAPIChecker.isValidParameter(bitmap)) {
            return false;
        }
        try {
            return connectOCRService().isPrinted(getBitmapBundle(bitmap));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public boolean recognize(Bitmap bitmap, OCRResult oCRResult) throws OCRException.CallOnMainThreadException {
        if (!RecognizerAPIChecker.isValidParameter(bitmap, oCRResult)) {
            return false;
        }
        try {
            Bundle bundleRecognize = connectOCRService().recognize(getBitmapBundle(bitmap));
            if (bundleRecognize != null) {
                return OCRServiceBundleUtils.getResultFromBundle(bundleRecognize, oCRResult);
            }
            return false;
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public boolean recognizeBlockAt(Bitmap bitmap, Point point, boolean z9, OCRResult oCRResult) throws OCRException.CallOnMainThreadException {
        if (!RecognizerAPIChecker.isValidParameter(bitmap, oCRResult)) {
            return false;
        }
        IOCRService iOCRServiceConnectOCRService = connectOCRService();
        try {
            Bundle bitmapBundle = getBitmapBundle(bitmap);
            OCRServiceBundleUtils.putInputPointInBundle(bitmapBundle, point);
            OCRServiceBundleUtils.putForceToSelectBundle(bitmapBundle, z9);
            Bundle bundleRecognizeBlockAt = iOCRServiceConnectOCRService.recognizeBlockAt(bitmapBundle);
            if (bundleRecognizeBlockAt != null) {
                return OCRServiceBundleUtils.getResultFromBundle(bundleRecognizeBlockAt, oCRResult);
            }
            return false;
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public RecognizerProxy(Context context, OCRType oCRType, OCRLanguage oCRLanguage) throws OCRException.CallOnMainThreadException, OCRException.UnsupportedRecognizerException {
        this.mOCRType = OCRType.OCR_ALL;
        this.mOCRLanguage = OCRLanguage.AUTO;
        this.mUUID = "";
        Log.i(TAG, "OCR RecognizerProxy(Service) is initialized with version: 3.4.260730");
        checkThread();
        this.mOCRType = oCRType;
        this.mOCRLanguage = oCRLanguage;
        this.mUUID = context.getApplicationContext().getApplicationInfo().uid + "_" + UUID.randomUUID().toString();
        StringBuilder sb2 = new StringBuilder("RecognizerProxy : UUID : ");
        sb2.append(this.mUUID);
        Log.i(TAG, sb2.toString());
        this.mOCRServiceCreator = new OCRServiceCreator(context);
        try {
            if (getConnectedService().initialize(getDefaultBundle())) {
                return;
            }
            Log.e(TAG, "cannot initialize service");
            throw new OCRException.UnsupportedRecognizerException("Cannot initialize OCR Service");
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public boolean detectBlock(Bitmap bitmap, Point point, Point[] pointArr) throws OCRException.CallOnMainThreadException {
        if (!RecognizerAPIChecker.isValidParameter(bitmap, pointArr)) {
            return false;
        }
        IOCRService iOCRServiceConnectOCRService = connectOCRService();
        try {
            Bundle bitmapBundle = getBitmapBundle(bitmap);
            OCRServiceBundleUtils.putInputPointInBundle(bitmapBundle, point);
            Bundle bundleDetectBlock = iOCRServiceConnectOCRService.detectBlock(bitmapBundle);
            if (bundleDetectBlock != null) {
                return OCRServiceBundleUtils.getResultFromBundle(bundleDetectBlock, pointArr);
            }
            return false;
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public boolean hasText(Bitmap bitmap, boolean z9) throws OCRException.CallOnMainThreadException {
        if (!RecognizerAPIChecker.isValidParameter(bitmap)) {
            return false;
        }
        try {
            return connectOCRService().hasText(getBundleForHasTextSpecialCase(bitmap, z9));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.samsung.android.sdk.ocr.IRecognizer
    public boolean recognize(Bitmap bitmap, Map<String, Object> map, OCRResult oCRResult) throws OCRException.CallOnMainThreadException {
        if (!RecognizerAPIChecker.isValidParameter(bitmap, oCRResult)) {
            return false;
        }
        IOCRService iOCRServiceConnectOCRService = connectOCRService();
        try {
            Bundle bitmapBundle = getBitmapBundle(bitmap);
            OCRServiceBundleUtils.putRunOptionsInBundle(bitmapBundle, map);
            Bundle bundleRecognize = iOCRServiceConnectOCRService.recognize(bitmapBundle);
            if (bundleRecognize != null) {
                return OCRServiceBundleUtils.getResultFromBundle(bundleRecognize, oCRResult);
            }
            return false;
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }
}
