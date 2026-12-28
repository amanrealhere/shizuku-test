package com.samsung.android.sdk.ocr.service;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Parcelable;
import com.samsung.android.sdk.ocr.DataConverter;
import com.samsung.android.sdk.ocr.OCRResult;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class OCRServiceBundleUtils {
    public static Bundle getBitmapBundle(int i11, String str, String str2, Bitmap bitmap) {
        Bundle defaultBundle = getDefaultBundle(i11, str, str2);
        defaultBundle.putParcelable("bmp", bitmap);
        return defaultBundle;
    }

    public static Bundle getBundleForHasTextSpecialCase(int i11, String str, String str2, Bitmap bitmap, boolean z9) {
        Bundle defaultBundle = getDefaultBundle(i11, str, str2);
        defaultBundle.putParcelable("bmp", bitmap);
        defaultBundle.putBoolean(OCRServiceConstant.KEY_PARAM_CHECK_PRINTED_FIRST, z9);
        return defaultBundle;
    }

    public static Bundle getDefaultBundle(int i11, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", i11);
        bundle.putString("language", str);
        bundle.putString(OCRServiceConstant.KEY_PARAM_UUID, str2);
        return bundle;
    }

    public static Bundle getJSONBundle(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(OCRServiceConstant.KEY_PARAM_JSON, str);
        return bundle;
    }

    public static Bundle getOCRResultBundle(OCRResult oCRResult) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(OCRServiceConstant.KEY_RESULT_OCRRESULT, oCRResult);
        return bundle;
    }

    public static OCRResult getOCRResultFromBundle(Bundle bundle, OCRResult oCRResult) {
        bundle.setClassLoader(OCRResult.class.getClassLoader());
        return bundle.getInt("resultCode") == 1 ? (OCRResult) bundle.getParcelable(OCRServiceConstant.KEY_RESULT_OCRRESULT) : oCRResult;
    }

    public static Bundle getResizedBitmapBundle(int i11, String str, String str2, Bitmap bitmap, int i12) {
        return getBitmapBundle(i11, str, str2, new DataConverter(i12).resizeBitmap(bitmap));
    }

    public static boolean getResultFromBundle(Bundle bundle, OCRResult oCRResult) {
        bundle.setClassLoader(OCRResult.class.getClassLoader());
        if (bundle.getInt("resultCode") != 1) {
            return false;
        }
        OCRResult oCRResult2 = (OCRResult) bundle.getParcelable(OCRServiceConstant.KEY_RESULT_OCRRESULT);
        if (oCRResult2 != null) {
            oCRResult.clear();
            oCRResult.getProcessInfo().setHasText(oCRResult2.getProcessInfo().hasText());
            oCRResult.getProcessInfo().setEngineVersion(oCRResult2.getProcessInfo().getEngineVersion(true), true);
            oCRResult.getProcessInfo().setEngineVersion(oCRResult2.getProcessInfo().getEngineVersion(false), false);
            Iterator<OCRResult.BlockData> it = oCRResult2.getBlockDataList().iterator();
            while (it.hasNext()) {
                oCRResult.add(it.next());
            }
        }
        return true;
    }

    public static void putForceToSelectBundle(Bundle bundle, boolean z9) {
        bundle.putBoolean(OCRServiceConstant.KEY_PARAM_FORCE_TO_SELECT, z9);
    }

    public static void putImageSizeInBundle(Bundle bundle, int i11, int i12) {
        bundle.putInt("imageWidth", i11);
        bundle.putInt("imageHeight", i12);
    }

    public static void putInputPointInBundle(Bundle bundle, Point point) {
        bundle.putParcelable(OCRServiceConstant.KEY_PARAM_INPUT_POINT, point);
    }

    public static void putOCRTagsInBundle(Bundle bundle, String[] strArr) {
        bundle.putStringArray(OCRServiceConstant.KEY_PARAM_OCR_TAGS, strArr);
    }

    public static void putRunOptionsInBundle(Bundle bundle, Map<String, Object> map) {
        Bundle bundle2 = new Bundle();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Integer) {
                bundle2.putInt(entry.getKey(), ((Integer) value).intValue());
            } else if (value instanceof Boolean) {
                bundle2.putBoolean(entry.getKey(), ((Boolean) value).booleanValue());
            } else if (value instanceof String) {
                bundle2.putString(entry.getKey(), (String) value);
            } else if (value instanceof Parcelable) {
                bundle2.putParcelable(entry.getKey(), (Parcelable) value);
            }
        }
        bundle.putBundle(OCRServiceConstant.KEY_PARAM_RUN_OPTIONS, bundle2);
    }

    public static boolean getResultFromBundle(Bundle bundle, Point[] pointArr) {
        bundle.setClassLoader(OCRResult.class.getClassLoader());
        if (bundle.getInt("resultCode") != 1) {
            return false;
        }
        int[] intArray = bundle.getIntArray(OCRServiceConstant.KEY_RESULT_CORNERPOINT);
        Point point = pointArr[0];
        point.x = intArray[0];
        point.y = intArray[1];
        Point point2 = pointArr[1];
        point2.x = intArray[2];
        point2.y = intArray[3];
        Point point3 = pointArr[2];
        point3.x = intArray[4];
        point3.y = intArray[5];
        Point point4 = pointArr[3];
        point4.x = intArray[6];
        point4.y = intArray[7];
        return true;
    }

    public static String getResultFromBundle(Bundle bundle, String str) {
        bundle.setClassLoader(String.class.getClassLoader());
        return bundle.getInt("resultCode") == 1 ? bundle.getString(OCRServiceConstant.KEY_RESULT_ENCODED_STRING) : str;
    }
}
