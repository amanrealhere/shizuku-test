package srib.vizinsight.dvs;

import android.graphics.Bitmap;
import android.util.Log;
import com.samsung.android.feature.SemFloatingFeature;

/* JADX INFO: loaded from: classes2.dex */
public class UNF_Image_Clipper_Interface {
    private static final String TAG = "UNF_Image_Clipper_Interface";
    public static int UNF_ERR_DE_INIT_FAILED = 2;
    public static int UNF_ERR_INIT_CONFIG_FAILED = 1;
    public static int UNF_ERR_NONE = 0;
    public static int UNF_ERR_NO_OUTPUT = 3;
    private static volatile UNF_Image_Clipper_Interface instance;
    private final Object lock = new Object();
    private volatile DVS segmenter;

    private UNF_Image_Clipper_Interface() {
    }

    public static UNF_Image_Clipper_Interface getInstance() {
        if (instance == null) {
            synchronized (UNF_Image_Clipper_Interface.class) {
                try {
                    if (instance == null) {
                        instance = new UNF_Image_Clipper_Interface();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    public boolean Is_Support_Unified_Image_Clipper() {
        String str;
        String str2;
        SemFloatingFeature semFloatingFeature = SemFloatingFeature.getInstance();
        if (semFloatingFeature == null) {
            return false;
        }
        String string = semFloatingFeature.getString("SEC_FLOATING_FEATURE_VIDEO_CONFIG_VIDEO_CLIPPING_MODE");
        String str3 = TAG;
        Log.d(str3, "sec config mode data :" + string);
        if (string.contains(",")) {
            String[] strArrSplit = string.split(",");
            str = strArrSplit[0];
            str2 = strArrSplit[1];
        } else {
            str = string;
            str2 = "";
        }
        boolean zEquals = str2.equals("unifiedclipper");
        Log.d(str3, "isModeSupported:" + zEquals + " modelType :" + str);
        return zEquals;
    }

    public int Unified_Image_Clipper_DeInit() {
        String str = TAG;
        Log.i(str, "Unified_Image_Clipper_DeInit");
        synchronized (this.lock) {
            try {
                if (this.segmenter == null) {
                    return UNF_ERR_DE_INIT_FAILED;
                }
                Log.i(str, "De-init start:");
                boolean zDVSDeInit = this.segmenter.DVSDeInit();
                DVSegmenter.releaseUnifiedSegmenter();
                Log.i(str, "De-init end : staus:" + zDVSDeInit);
                this.segmenter = null;
                return zDVSDeInit ? 0 : UNF_ERR_DE_INIT_FAILED;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int Unified_Image_Clipper_Execute(Bitmap bitmap, UNF_Object_Segment_Info uNF_Object_Segment_Info) {
        synchronized (this.lock) {
            try {
                if (this.segmenter == null) {
                    Log.e(TAG, "Segmenter not initialized,returning from execute");
                    return UNF_ERR_NO_OUTPUT;
                }
                String str = TAG;
                Log.d(str, "Unified_Image_Clipper_Execute called: inputBitmap W=" + bitmap.getWidth() + " H=" + bitmap.getHeight());
                long jCurrentTimeMillis = System.currentTimeMillis();
                Bitmap downSizedBitmap = Utils.getDownSizedBitmap(bitmap);
                Log.d(str, "Time for downsizing: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                UNF_Object_Segment_Info uNF_Object_Segment_InfoSegmentInfoJNI = this.segmenter.segmentInfoJNI(downSizedBitmap);
                uNF_Object_Segment_Info.solutionInfo = uNF_Object_Segment_InfoSegmentInfoJNI.solutionInfo;
                uNF_Object_Segment_Info.errorCode = uNF_Object_Segment_InfoSegmentInfoJNI.errorCode;
                uNF_Object_Segment_Info.mObjectsBitmap = uNF_Object_Segment_InfoSegmentInfoJNI.mObjectsBitmap;
                uNF_Object_Segment_Info.mSingleBitmap = uNF_Object_Segment_InfoSegmentInfoJNI.mSingleBitmap;
                uNF_Object_Segment_Info.mSalientNum = uNF_Object_Segment_InfoSegmentInfoJNI.mSalientNum;
                uNF_Object_Segment_Info.mSingleRect = uNF_Object_Segment_InfoSegmentInfoJNI.mSingleRect;
                uNF_Object_Segment_Info.mObjectsRect = uNF_Object_Segment_InfoSegmentInfoJNI.mObjectsRect;
                if (uNF_Object_Segment_InfoSegmentInfoJNI.errorCode != 0) {
                    Log.e(str, "Invalid output from library, errorCode:" + uNF_Object_Segment_InfoSegmentInfoJNI.errorCode);
                    return uNF_Object_Segment_Info.errorCode;
                }
                Log.d(str, "mSingleBitmap Width:" + uNF_Object_Segment_Info.mSingleBitmap.getWidth() + " Height:" + uNF_Object_Segment_Info.mSingleBitmap.getHeight());
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                int iPow = (int) Math.pow(2.0d, (double) Utils.getScaleFactor());
                Log.d(str, "Utils.getScaleFactor():" + Utils.getScaleFactor() + " actualScaleFactor:" + iPow);
                if (Utils.getScaleFactor() != 0) {
                    int width = uNF_Object_Segment_Info.mSingleBitmap.getWidth() * iPow;
                    int height = uNF_Object_Segment_Info.mSingleBitmap.getHeight() * iPow;
                    Log.d(str, "SingleRect scaled newWidth :" + width + "scaled newHeight:" + height);
                    UNF_Object_RoI_Info uNF_Object_RoI_Info = uNF_Object_Segment_Info.mSingleRect;
                    UNF_Object_RoI_Info uNF_Object_RoI_Info2 = uNF_Object_Segment_InfoSegmentInfoJNI.mSingleRect;
                    float f11 = (float) iPow;
                    uNF_Object_RoI_Info.f39111x1 = (float) ((int) (uNF_Object_RoI_Info2.f39111x1 * f11));
                    uNF_Object_RoI_Info.f39113y1 = (int) (uNF_Object_RoI_Info2.f39113y1 * f11);
                    uNF_Object_RoI_Info.f39112x2 = (int) (uNF_Object_RoI_Info2.f39112x2 * f11);
                    uNF_Object_RoI_Info.f39114y2 = (int) (uNF_Object_RoI_Info2.f39114y2 * f11);
                    Log.d(str, " clipped_result.mSingleRect values   mSingleRect.x1:" + uNF_Object_Segment_Info.mSingleRect.f39111x1 + "  mSingleRect.y1:" + uNF_Object_Segment_Info.mSingleRect.f39113y1 + "  mSingleRect.x2:" + uNF_Object_Segment_Info.mSingleRect.f39112x2 + "  mSingleRect.y2:" + uNF_Object_Segment_Info.mSingleRect.f39114y2);
                    uNF_Object_Segment_Info.mSingleBitmap = Bitmap.createScaledBitmap(uNF_Object_Segment_Info.mSingleBitmap, width, height, true);
                    StringBuilder sb2 = new StringBuilder("Utils newWidth:");
                    sb2.append(width);
                    sb2.append(" newHeight:");
                    sb2.append(height);
                    Log.d(str, sb2.toString());
                    Log.d(str, "Utils mObjectsBitmap.length:" + uNF_Object_Segment_Info.mObjectsBitmap.length);
                    if (uNF_Object_Segment_Info.mObjectsBitmap.length > 1) {
                        int i11 = 0;
                        while (true) {
                            Bitmap[] bitmapArr = uNF_Object_Segment_Info.mObjectsBitmap;
                            if (i11 >= bitmapArr.length) {
                                break;
                            }
                            int width2 = bitmapArr[i11].getWidth() * iPow;
                            int height2 = uNF_Object_Segment_Info.mObjectsBitmap[i11].getHeight() * iPow;
                            UNF_Object_RoI_Info uNF_Object_RoI_Info3 = uNF_Object_Segment_Info.mObjectsRect[i11];
                            UNF_Object_RoI_Info uNF_Object_RoI_Info4 = uNF_Object_Segment_InfoSegmentInfoJNI.mObjectsRect[i11];
                            uNF_Object_RoI_Info3.f39111x1 = (int) (uNF_Object_RoI_Info4.f39111x1 * f11);
                            uNF_Object_RoI_Info3.f39113y1 = (int) (uNF_Object_RoI_Info4.f39113y1 * f11);
                            uNF_Object_RoI_Info3.f39112x2 = (int) (uNF_Object_RoI_Info4.f39112x2 * f11);
                            uNF_Object_RoI_Info3.f39114y2 = (int) (uNF_Object_RoI_Info4.f39114y2 * f11);
                            Bitmap[] bitmapArr2 = uNF_Object_Segment_Info.mObjectsBitmap;
                            bitmapArr2[i11] = Bitmap.createScaledBitmap(bitmapArr2[i11], width2, height2, true);
                            String str2 = TAG;
                            Log.d(str2, "ObjectsRect newWidth: " + width2 + " newHeight:" + height2 + " object->" + i11);
                            Log.d(str2, "clipped_result.mObjectsRect[i] values   mObjectsRect[i].x1:" + uNF_Object_Segment_Info.mObjectsRect[i11].f39111x1 + "  mObjectsRect[i].y1:" + uNF_Object_Segment_Info.mObjectsRect[i11].f39113y1 + "  mObjectsRect[i].x2" + uNF_Object_Segment_Info.mObjectsRect[i11].f39112x2 + "  mObjectsRect[i].y2:" + uNF_Object_Segment_Info.mObjectsRect[i11].f39114y2);
                            i11++;
                        }
                    }
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                String str3 = TAG;
                Log.d(str3, "Time for upsizing: " + (jCurrentTimeMillis3 - jCurrentTimeMillis2));
                Log.i(str3, "errorCode:" + uNF_Object_Segment_Info.errorCode + " solutionInfo:" + uNF_Object_Segment_Info.solutionInfo + " mSalientNum:" + uNF_Object_Segment_Info.mSalientNum);
                return uNF_Object_Segment_Info.errorCode;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String Unified_Image_Clipper_Get_Version() {
        Log.i(TAG, "Unified_Image_Clipper_Get_Version :VideoClipperInterface_v2.0_Beta13.1");
        return "VideoClipperInterface_v2.0_Beta13.1";
    }

    public int Unified_Image_Clipper_Init() {
        String str = TAG;
        Log.i(str, "Unified_Image_Clipper_Init");
        synchronized (this.lock) {
            try {
                if (this.segmenter != null) {
                    Log.i(str, "Already initialized, skipping duplicate init");
                    return UNF_ERR_NONE;
                }
                Log.i(str, "init start");
                DVSConfig dVSConfig = new DVSConfig();
                this.segmenter = new DVS();
                boolean zDVSCheckConfig = this.segmenter.DVSCheckConfig(dVSConfig);
                Log.i(str, "Unified_Image_Clipper_Init configStatus:" + zDVSCheckConfig);
                this.segmenter = DVSegmenter.getSegmenter(dVSConfig);
                Log.i(str, "init end");
                return zDVSCheckConfig ? 0 : UNF_ERR_INIT_CONFIG_FAILED;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
