package com.samsung.android.qrengine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Log;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.qrengine.tflite.Classifier;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class QRBarcodeDecoder {
    private static final String ALIPAY_QR_LINK_1 = "://qr.alipay.com/";
    private static final String ALIPAY_QR_LINK_2 = "://m.taobao.com/";
    private static final boolean MAINTAIN_ASPECT = false;
    private static final int MAX_TYPE_LEN = 50;
    private static final String TAG = "SRCB/QRBarcodeDecoder";
    private static final int TF_OD_API_INPUT_SIZE = 400;
    private static final boolean TF_OD_API_IS_QUANTIZED = true;
    private static final String WEIXIN_MP_LINK = "://mp.weixin.qq.com/";
    private static final String WEIXIN_QR_LINK_1 = "://weixin.qq.com/";
    private static final String WEIXIN_QR_LINK_2 = "://u.wechat.com/";
    private static final String WEIXIN_QR_LINK_3 = "://wx.tenpay.com";
    private static final String WEIXIN_QR_LINK_4 = "wxp://";
    public static int saveTime;
    private char[] barCodeType;
    private Bitmap cropCopyBitmap;
    private Matrix cropToFrameTransform;
    private Bitmap croppedBitmap;
    private Matrix frameToCanvasMatrix;
    private Matrix frameToCropTransform;
    private ImageCaptureMode mCaptureMode;
    private String[] mCodeType;
    private Context mContext;
    private int mCount;
    private Classifier mDPDetector;
    private int[] mDetectRoi;
    private int mEngineId;
    private int mImageHeight;
    private int mImageWidth;
    private boolean mIsEngineInited;
    private boolean mIsProcessAborted;
    private int mMinDetectedWidth;
    private int mRGBDataHeight;
    private int mRGBDataWidth;
    private RecognitionTarget mRecognitionTarget;
    private String[] mResult;
    private int[][] mResultRoi;
    private int[] mRgbBytes;
    private byte[] mSavedData;
    int[] mSavedIndex;
    private boolean mSavedRGBdata;
    private int mStrideHeight;
    private int mStrideWidth;
    private int m_nFailDetectCount;
    private boolean m_testFlag;
    private List<String> resultLabel;
    private Bitmap rgbFrameBitmap;
    private Integer sensorOrientation;

    public enum DetectedType {
        Backgroud,
        Barcode,
        DM,
        MPCode,
        QR;

        public static DetectedType fromInteger(int i11) {
            if (i11 == 1) {
                return Barcode;
            }
            if (i11 == 2) {
                return DM;
            }
            if (i11 == 3) {
                return MPCode;
            }
            if (i11 != 4) {
                return null;
            }
            return QR;
        }
    }

    public enum ImageCaptureMode {
        StillPhoto,
        ContiniousVideo,
        ContiniousVideoMulti,
        StillPhotoMulti
    }

    public enum RecognitionTarget {
        All,
        Linear,
        QR,
        DMC,
        Linear_QR,
        QR_DMC,
        Barcode_QR_WECHAT,
        Barcode_QR_DMC
    }

    public enum ThreadingMode {
        MULTI_THREAD_MODE,
        SINGLE_THREAD_MODE
    }

    static {
        System.loadLibrary("QREngine.camera.samsung");
    }

    public QRBarcodeDecoder(ImageCaptureMode imageCaptureMode, RecognitionTarget recognitionTarget) {
        this.mDetectRoi = new int[5];
        this.mResultRoi = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 5, 8);
        this.barCodeType = new char[51];
        this.rgbFrameBitmap = null;
        this.croppedBitmap = null;
        this.cropCopyBitmap = null;
        this.mSavedIndex = new int[10];
        this.m_testFlag = false;
        this.mIsProcessAborted = false;
        this.mIsEngineInited = false;
        this.resultLabel = new ArrayList();
        init(imageCaptureMode, recognitionTarget, "");
    }

    public static float[][] TwoArry(float[] fArr) {
        int length = fArr.length;
        int length2 = fArr.length / 6;
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, length2, 6);
        int i11 = 0;
        for (int i12 = 0; i12 < length2; i12++) {
            for (int i13 = 0; i13 < 6; i13++) {
                fArr2[i12][i13] = fArr[i11];
                i11++;
            }
        }
        return fArr2;
    }

    private static native void abortProcessJni();

    public static native String barcodeRecognize(byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int[] iArr, char[] cArr, int i17, int i18, int i19);

    public static native String barcodeRecognizeRGB(byte[] bArr, int i11, int i12, int[] iArr, char[] cArr, int i13);

    private String checkCodeType(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return "";
        }
        String lowerCase = str.toLowerCase();
        if (str2.contains("QR")) {
            if (lowerCase.contains(WEIXIN_MP_LINK)) {
                return "WECHAT_MP";
            }
            if (lowerCase.contains(WEIXIN_QR_LINK_1) || lowerCase.contains(WEIXIN_QR_LINK_2) || lowerCase.contains(WEIXIN_QR_LINK_3) || lowerCase.contains(WEIXIN_QR_LINK_4)) {
                return "WECHAT_QR";
            }
            if (lowerCase.contains(ALIPAY_QR_LINK_1) || lowerCase.contains(ALIPAY_QR_LINK_2)) {
                return "ALIPAY_QR";
            }
        }
        return str2;
    }

    private boolean checkRectIntersect(RectF[] rectFArr, RectF rectF) {
        for (int i11 = 0; i11 < this.mCount; i11++) {
            if (rectF.intersect(rectFArr[this.mSavedIndex[i11]])) {
                return true;
            }
        }
        return false;
    }

    private void copyModelFile(Context context) {
        Log.d(TAG, "begin to copy model file...");
        try {
            String[] strArr = {"qr_detect_model.tflite", "sr.prototxt", "sr.caffemodel"};
            for (int i11 = 0; i11 < 3; i11++) {
                String str = strArr[i11];
                File file = new File(context.getFilesDir().getAbsolutePath(), str);
                Log.d(TAG, "file path---->" + context.getFilesDir().getAbsolutePath());
                if (file.exists()) {
                    Log.d(TAG, "model file already exists");
                } else {
                    InputStream inputStreamOpen = context.getAssets().open(str);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_FORMULA];
                    while (true) {
                        int i12 = inputStreamOpen.read(bArr);
                        if (i12 == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i12);
                        }
                    }
                    fileOutputStream.close();
                    inputStreamOpen.close();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        Log.d(TAG, "End to copy model file...");
    }

    private static native Bitmap cropWarpImage(int i11, byte[] bArr, int i12, int i13, int[] iArr, int[] iArr2, int i14, int i15);

    private static native void disableBarcodeTypesJNI(int i11, int[] iArr, int i12);

    private static native void enableBarcodeTypesJNI(int i11, int[] iArr, int i12);

    private static native Bitmap getBitmap(int i11);

    private static native int getHammingDistance(byte[] bArr, int i11, int i12, int i13, int i14);

    private static native int getRecogObjectCount(int i11);

    private static native boolean getRecogObjectPoint(int i11, int i12, int[] iArr);

    private static native String getRecogObjectText(int i11, int i12);

    private static native String getRecogObjectType(int i11, int i12);

    public static native List<BarcodeData> getResult(int i11, long j11, int i12);

    private void initData(int i11, int i12) {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.rgbFrameBitmap = Bitmap.createBitmap(i11, i12, config);
        this.croppedBitmap = Bitmap.createBitmap(400, 400, config);
        Integer num = 90;
        this.sensorOrientation = num;
        this.frameToCropTransform = ImageUtil.getTransformationMatrix(i11, i12, 400, 400, num.intValue(), false);
        Matrix matrix = new Matrix();
        this.cropToFrameTransform = matrix;
        this.frameToCropTransform.invert(matrix);
        boolean z9 = this.sensorOrientation.intValue() % 180 == 90;
        Log.d(TAG, "initData width = " + i11 + ", height: " + i12);
        int i13 = this.mImageHeight;
        float f11 = i13 / (z9 ? this.mImageWidth : i13);
        int i14 = this.mImageWidth;
        float f12 = i14;
        if (!z9) {
            i13 = i14;
        }
        float fMin = Math.min(f11, f12 / i13);
        int i15 = this.mImageWidth;
        int i16 = this.mImageHeight;
        this.frameToCanvasMatrix = ImageUtil.getTransformationMatrix(i15, i16, (int) ((z9 ? i16 : i15) * fMin), (int) (fMin * (z9 ? i15 : i16)), this.sensorOrientation.intValue(), false);
    }

    private static native int initEngine(int i11, int i12);

    private static native int initEngineWithModelPath(int i11, int i12, String str);

    private boolean isTypeEnabled(DetectedType detectedType) {
        RecognitionTarget recognitionTarget = this.mRecognitionTarget;
        if (recognitionTarget == RecognitionTarget.All) {
            return true;
        }
        if (recognitionTarget == RecognitionTarget.Linear) {
            return detectedType == DetectedType.Barcode;
        }
        if (recognitionTarget == RecognitionTarget.Linear_QR) {
            return detectedType == DetectedType.Barcode || detectedType == DetectedType.QR;
        }
        if (recognitionTarget == RecognitionTarget.QR) {
            return detectedType == DetectedType.QR;
        }
        if (recognitionTarget == RecognitionTarget.DMC) {
            return detectedType == DetectedType.DM;
        }
        if (recognitionTarget == RecognitionTarget.QR_DMC) {
            return detectedType == DetectedType.DM || detectedType == DetectedType.QR;
        }
        return false;
    }

    private boolean isValidRect(RectF rectF) {
        float f11 = rectF.top;
        if (f11 >= 0.0f) {
            float f12 = rectF.bottom;
            if (f11 < f12) {
                float f13 = rectF.left;
                if (f13 >= 0.0f) {
                    float f14 = rectF.right;
                    if (f14 > f13 && f14 < this.mImageWidth && f12 < this.mImageHeight) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void readCacheLabelFromLocalFile() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.mContext.getAssets().open("words.txt")));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return;
                }
                this.resultLabel.add(line);
            }
        } catch (Exception e2) {
            Log.e("labelCache", "error " + e2);
        }
    }

    public static native String recognizeCode(long j11, int i11, byte[] bArr, int[] iArr, char[] cArr, int i12, int i13, int i14, int i15, int i16, int[] iArr2);

    private static native void releaseEngine(int i11);

    private static native void resumeProcessJni();

    public static void saveGrayBitmap() {
        Bitmap bitmap = getBitmap(0);
        if (bitmap != null) {
            ImageUtil.save(bitmap, "qr_" + System.currentTimeMillis());
        }
    }

    private static native void setImageSizeJni(int i11, int i12, int i13, int i14, int i15);

    private static native void setRoiJni(int i11, int i12, int i13, int i14, int i15);

    private static Bitmap yuvToBitmap(byte[] bArr, int i11, int i12) {
        int i13 = i11 * i12;
        int[] iArr = new int[i13];
        for (int i14 = 0; i14 < i12; i14++) {
            for (int i15 = 0; i15 < i11; i15++) {
                int i16 = (i14 * i11) + i15;
                byte b9 = bArr[i16];
                int i17 = ScoverState.TYPE_NFC_SMART_COVER;
                int i18 = b9 & 255;
                int i19 = ((i14 >> 1) * i11) + i13 + (i15 & (-2));
                int i21 = bArr[i19] & 255;
                int i22 = bArr[i19 + 1] & 255;
                if (i18 < 16) {
                    i18 = 16;
                }
                float f11 = (i18 - 16) * 1.164f;
                float f12 = i22 - 128;
                int iRound = Math.round((1.596f * f12) + f11);
                float f13 = i21 - 128;
                int iRound2 = Math.round((f11 - (f12 * 0.813f)) - (0.391f * f13));
                int iRound3 = Math.round((f13 * 2.018f) + f11);
                if (iRound < 0) {
                    iRound = 0;
                } else if (iRound > 255) {
                    iRound = 255;
                }
                if (iRound2 < 0) {
                    iRound2 = 0;
                } else if (iRound2 > 255) {
                    iRound2 = 255;
                }
                if (iRound3 < 0) {
                    i17 = 0;
                } else if (iRound3 <= 255) {
                    i17 = iRound3;
                }
                iArr[i16] = ((i17 << 16) - 16777216) + (iRound2 << 8) + iRound;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, i11, 0, 0, i11, i12);
        return bitmapCreateBitmap;
    }

    public static byte[] yuvToRGB(byte[] bArr, int i11, int i12) {
        int i13 = i11 * i12;
        byte[] bArr2 = new byte[(i13 * 3) + 4];
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            for (int i16 = 0; i16 < i11; i16++) {
                byte b9 = bArr[(i15 * i11) + i16];
                int i17 = ScoverState.TYPE_NFC_SMART_COVER;
                int i18 = b9 & 255;
                int i19 = ((i15 >> 1) * i11) + i13 + (i16 & (-2));
                int i21 = bArr[i19] & 255;
                int i22 = bArr[i19 + 1] & 255;
                if (i18 < 16) {
                    i18 = 16;
                }
                float f11 = (i18 - 16) * 1.164f;
                float f12 = i22 - 128;
                int iRound = Math.round((1.596f * f12) + f11);
                float f13 = i21 - 128;
                int iRound2 = Math.round((f11 - (f12 * 0.813f)) - (0.391f * f13));
                int iRound3 = Math.round((f13 * 2.018f) + f11);
                if (iRound < 0) {
                    iRound = 0;
                } else if (iRound > 255) {
                    iRound = 255;
                }
                if (iRound2 < 0) {
                    iRound2 = 0;
                } else if (iRound2 > 255) {
                    iRound2 = 255;
                }
                if (iRound3 < 0) {
                    i17 = 0;
                } else if (iRound3 <= 255) {
                    i17 = iRound3;
                }
                bArr2[i14] = (byte) iRound;
                int i23 = i14 + 2;
                bArr2[i14 + 1] = (byte) iRound2;
                i14 += 3;
                bArr2[i23] = (byte) i17;
            }
        }
        return bArr2;
    }

    public void abortProcess() {
        abortProcessJni();
        this.mIsProcessAborted = true;
    }

    public Bitmap cropImage(Context context, byte[] bArr, int i11, int i12, int[] iArr, int i13, int i14) {
        byte[] bArrYuvToRGB;
        try {
            if (this.mSavedRGBdata) {
                bArrYuvToRGB = bArr;
            } else {
                Log.i(TAG, "cropImage mStrideWidth: " + this.mStrideWidth);
                int i15 = this.mStrideWidth;
                if (i15 > 0) {
                    byte[] bArr2 = new byte[((i11 * i12) * 3) / 2];
                    int i16 = i15 + i11;
                    if (i15 < i11) {
                        i15 = i16;
                    }
                    for (int i17 = 0; i17 < (i12 / 2) + i12; i17++) {
                        System.arraycopy(bArr, i17 * i15, bArr2, i17 * i11, i11);
                    }
                    bArrYuvToRGB = yuvToRGB(bArr2, i11, i12);
                } else {
                    bArrYuvToRGB = yuvToRGB(bArr, i11, i12);
                }
            }
            int[] iArr2 = new int[4];
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(cropWarpImage(this.mEngineId, bArrYuvToRGB, i11, i12, iArr, iArr2, i13, i14), Math.max(iArr2[0] - 2, 0), Math.max(iArr2[1] - 2, 0), iArr2[2] + 4, iArr2[3] + 4, (Matrix) null, false);
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), (Matrix) null, false);
            Log.i(TAG, "cropImage Bitmap: " + bitmapCreateBitmap2);
            return bitmapCreateBitmap2;
        } catch (Exception e2) {
            Log.i(TAG, "cropImage exception: " + e2.toString());
            return null;
        }
    }

    public String detectType(byte[] bArr) {
        process(bArr);
        RecognitionTarget recognitionTarget = this.mRecognitionTarget;
        if (recognitionTarget == RecognitionTarget.Barcode_QR_WECHAT || recognitionTarget == RecognitionTarget.All) {
            String[] strArr = this.mCodeType;
            strArr[0] = checkCodeType(this.mResult[0], strArr[0]);
        }
        return this.mCodeType[0];
    }

    public void disableBarcodeTypes(List<Symbology> list) {
        int i11 = 0;
        int size = list != null ? list.size() : 0;
        if (size <= 0) {
            return;
        }
        Log.d(TAG, "disableBarcodeTypes: " + list.toString());
        int[] iArr = new int[size];
        Iterator<Symbology> it = list.iterator();
        while (it.hasNext()) {
            iArr[i11] = it.next().ordinal();
            i11++;
        }
        disableBarcodeTypesJNI(this.mEngineId, iArr, size);
    }

    public void enableBarcodeTypes(List<Symbology> list) {
        int i11 = 0;
        int size = list != null ? list.size() : 0;
        if (size <= 0) {
            return;
        }
        Log.d(TAG, "enableBarcodeTypes: " + list.toString());
        int[] iArr = new int[size];
        Iterator<Symbology> it = list.iterator();
        while (it.hasNext()) {
            iArr[i11] = it.next().ordinal();
            i11++;
        }
        enableBarcodeTypesJNI(this.mEngineId, iArr, size);
    }

    public int getRecognizedObjectCount() {
        Log.d(TAG, "getRecognizedObjectCount mEngineId : " + this.mEngineId);
        if (this.m_testFlag) {
            return this.mCount;
        }
        if (TextUtils.isEmpty(this.mResult[0])) {
            return 0;
        }
        int i11 = 1;
        for (int i12 = 1; i12 < 10 && !TextUtils.isEmpty(this.mResult[i12]); i12++) {
            i11++;
        }
        return i11;
    }

    public Bitmap getRecognizedObjectImage(int i11) {
        AbstractC10177l0.m19454t(i11, "getRecognizedObjectImage: ", TAG);
        int[] iArr = new int[8];
        if (this.mSavedData == null || !getRecognizedObjectPoint(i11, iArr)) {
            Log.e(TAG, "getRecognizedObjectImage failed");
            return null;
        }
        StringBuilder sb2 = new StringBuilder("getRecognizedObjectPoint (");
        sb2.append(iArr[0]);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(iArr[1]);
        sb2.append("), (");
        sb2.append(iArr[2]);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(iArr[3]);
        sb2.append("), (");
        sb2.append(iArr[4]);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(iArr[5]);
        sb2.append("), (");
        sb2.append(iArr[6]);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(iArr[7]);
        sb2.append(")");
        Log.d(TAG, sb2.toString());
        int i12 = this.mImageWidth;
        int i13 = this.mImageHeight;
        if (this.mSavedRGBdata) {
            i12 = this.mRGBDataWidth;
            i13 = this.mRGBDataHeight;
            int i14 = iArr[6];
            int i15 = iArr[7];
            for (int i16 = 7; i16 >= 2; i16--) {
                iArr[i16] = iArr[i16 - 2];
            }
            iArr[0] = i14;
            iArr[1] = i15;
        }
        return cropImage(this.mContext, this.mSavedData, i12, i13, iArr, i11, 0);
    }

    public boolean getRecognizedObjectPoint(int i11, int[] iArr) {
        if (this.m_testFlag && i11 < 8) {
            for (int i12 = 0; i12 < 8; i12++) {
                iArr[i12] = this.mResultRoi[0][i12];
            }
            return true;
        }
        if (TextUtils.isEmpty(this.mResult[0])) {
            return false;
        }
        if (i11 != 0) {
            return getRecogObjectPoint(this.mEngineId, i11, iArr);
        }
        System.arraycopy(this.mResultRoi[0], 0, iArr, 0, iArr.length);
        return true;
    }

    public String getRecognizedObjectText(int i11) {
        if (!this.m_testFlag) {
            return i11 == 0 ? this.mResult[0] : getRecogObjectText(this.mEngineId, i11);
        }
        return "The type is " + this.mCodeType[0];
    }

    public String getRecognizedObjectType(int i11) {
        if (!this.m_testFlag && i11 != 0) {
            return getRecogObjectType(this.mEngineId, i11);
        }
        return this.mCodeType[0];
    }

    public List<BarcodeData> getResultList(long j11, int i11) {
        Log.d(TAG, "getResultList mEngineId: " + this.mEngineId + "type: " + i11);
        List<BarcodeData> result = getResult(this.mEngineId, j11, i11);
        return result == null ? new ArrayList() : result;
    }

    public native String getSoVersion();

    public void init(ImageCaptureMode imageCaptureMode, RecognitionTarget recognitionTarget, String str) {
        this.mCaptureMode = imageCaptureMode;
        this.mRecognitionTarget = recognitionTarget;
        this.mResult = new String[10];
        this.mCodeType = new String[10];
        this.mResultRoi = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 10, 8);
        this.mCount = 0;
        this.mStrideWidth = 0;
        this.mStrideHeight = 0;
        this.m_nFailDetectCount = 0;
        if (this.mIsEngineInited) {
            if (this.mIsProcessAborted) {
                resumeProcessJni();
                this.mIsProcessAborted = false;
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.mEngineId = initEngine(imageCaptureMode.ordinal(), recognitionTarget.ordinal());
        } else {
            this.mEngineId = initEngineWithModelPath(imageCaptureMode.ordinal(), recognitionTarget.ordinal(), str);
        }
        this.mIsEngineInited = true;
        Log.d(TAG, "init end mEngineId = " + this.mEngineId);
    }

    public int process(byte[] bArr) {
        long jCurrentTimeMillis;
        int[] iArr = this.mDetectRoi;
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2] - i11;
        int i14 = iArr[3] - i12;
        Arrays.fill(this.barCodeType, (char) 0);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.mSavedData = (byte[]) bArr.clone();
        this.mSavedRGBdata = false;
        String strBarcodeRecognize = barcodeRecognize(bArr, this.mImageWidth, this.mImageHeight, i11, i12, i13, i14, this.mResultRoi[0], this.barCodeType, this.mStrideWidth, this.mStrideHeight, this.mEngineId);
        AbstractC0073a.m145A("zhf barcodeRecognize result: ", strBarcodeRecognize, TAG);
        if (this.mCaptureMode == ImageCaptureMode.ContiniousVideo && "track".equals(strBarcodeRecognize)) {
            Log.d(TAG, "barcodeRecognize ContiniousVideo mode");
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            this.mResult[0] = "";
            this.mCodeType[0] = "";
            this.mCount = 0;
            if (TextUtils.isEmpty(strBarcodeRecognize)) {
                return -1;
            }
            int i15 = 0;
            while (i15 < 50 && this.barCodeType[i15] != 0) {
                i15++;
            }
            char[] cArr = this.barCodeType;
            if (cArr[0] != 0 && i15 < 50 && i15 > 0) {
                this.mCodeType[0] = String.copyValueOf(cArr, 0, i15);
            }
            if (TextUtils.isEmpty(this.mCodeType[0])) {
                this.mCodeType[0] = "None";
                this.mCount = 0;
                return -1;
            }
            this.mResult[0] = strBarcodeRecognize;
            this.mCount++;
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        return (int) (jCurrentTimeMillis - jCurrentTimeMillis2);
    }

    public String recognizeBitmap(Bitmap bitmap, int[] iArr, char[] cArr) {
        return barcodeRecognizeRGB(ImageUtil.bitmapToRGBbytes(bitmap), bitmap.getWidth(), bitmap.getHeight(), iArr, cArr, this.mEngineId);
    }

    public String recognizeFile(String str, int[] iArr, char[] cArr) {
        return recognizeBitmap(BitmapFactory.decodeFile(str), iArr, cArr);
    }

    public void release() {
        releaseEngine(this.mEngineId);
    }

    public boolean setImageSize(int i11, int i12) {
        this.mImageHeight = i12;
        this.mImageWidth = i11;
        this.mStrideWidth = i11;
        this.mStrideHeight = i12;
        initData(i11, i12);
        return true;
    }

    public boolean setMinDetectedWidth(int i11) {
        this.mMinDetectedWidth = i11;
        return true;
    }

    public boolean setROI(int[] iArr) {
        for (int i11 = 0; i11 < 4; i11++) {
            this.mDetectRoi[i11] = iArr[i11];
        }
        return true;
    }

    public void setThreadingMode(ThreadingMode threadingMode) {
    }

    public boolean setImageSize(int i11, int i12, int i13, int i14) {
        this.mImageHeight = i12;
        this.mImageWidth = i11;
        this.mStrideWidth = i13;
        this.mStrideHeight = i14;
        initData(i11, i12);
        return true;
    }

    public QRBarcodeDecoder(Context context, ImageCaptureMode imageCaptureMode, RecognitionTarget recognitionTarget) {
        this.mDetectRoi = new int[5];
        this.mResultRoi = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 5, 8);
        this.barCodeType = new char[51];
        this.rgbFrameBitmap = null;
        this.croppedBitmap = null;
        this.cropCopyBitmap = null;
        this.mSavedIndex = new int[10];
        this.m_testFlag = false;
        this.mIsProcessAborted = false;
        this.mIsEngineInited = false;
        this.resultLabel = new ArrayList();
        this.mContext = context;
        if (context == null) {
            Log.e(TAG, "init failed, context is null");
            return;
        }
        copyModelFile(context);
        init(imageCaptureMode, recognitionTarget, context.getFilesDir().getAbsolutePath() + "/qr_detect_model.tflite");
    }

    public Bitmap getRecognizedObjectImage(int i11, int i12) {
        AbstractC10177l0.m19454t(i11, "getRecognizedObjectImage: ", TAG);
        int[] iArr = new int[8];
        if (this.mSavedData == null || !getRecognizedObjectPoint(i11, iArr)) {
            Log.e(TAG, "getRecognizedObjectImage failed");
            return null;
        }
        Log.d(TAG, "getRecognizedObjectPoint (" + iArr[0] + ArcCommonLog.TAG_COMMA + iArr[1] + "), (" + iArr[2] + ArcCommonLog.TAG_COMMA + iArr[3] + "), (" + iArr[4] + ArcCommonLog.TAG_COMMA + iArr[5] + "), (" + iArr[6] + ArcCommonLog.TAG_COMMA + iArr[7] + ")");
        return cropImage(this.mContext, this.mSavedData, this.mImageWidth, this.mImageHeight, iArr, i11, i12);
    }

    public int process(long j11, byte[] bArr, int i11) {
        long jCurrentTimeMillis;
        Log.d(TAG, "zhf process mEngineId: " + this.mEngineId);
        Arrays.fill(this.barCodeType, (char) 0);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.mSavedData = (byte[]) bArr.clone();
        this.mSavedRGBdata = i11 != 1;
        String strRecognizeCode = recognizeCode(j11, this.mEngineId, bArr, this.mResultRoi[0], this.barCodeType, i11, this.mImageWidth, this.mImageHeight, this.mStrideWidth, this.mStrideHeight, this.mDetectRoi);
        AbstractC0073a.m145A("zhf barcodeRecognize result: ", strRecognizeCode, TAG);
        if (this.mCaptureMode == ImageCaptureMode.ContiniousVideo && "track".equals(strRecognizeCode)) {
            Log.d(TAG, "barcodeRecognize ContiniousVideo mode");
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            this.mResult[0] = "";
            this.mCodeType[0] = "";
            this.mCount = 0;
            if (TextUtils.isEmpty(strRecognizeCode)) {
                return -1;
            }
            int i12 = 0;
            while (i12 < 50 && this.barCodeType[i12] != 0) {
                i12++;
            }
            char[] cArr = this.barCodeType;
            if (cArr[0] != 0 && i12 < 50 && i12 > 0) {
                this.mCodeType[0] = String.copyValueOf(cArr, 0, i12);
            }
            if (TextUtils.isEmpty(this.mCodeType[0])) {
                this.mCodeType[0] = "None";
                this.mCount = 0;
                return -1;
            }
            this.mResult[0] = strRecognizeCode;
            this.mCount++;
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        return (int) (jCurrentTimeMillis - jCurrentTimeMillis2);
    }

    public int process(Bitmap bitmap) {
        if (bitmap == null) {
            Log.e(TAG, "Bitmap is null");
            return -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Arrays.fill(this.barCodeType, (char) 0);
        byte[] bArrBitmapToRGBbytes = ImageUtil.bitmapToRGBbytes(bitmap);
        this.mSavedData = (byte[]) bArrBitmapToRGBbytes.clone();
        this.mSavedRGBdata = true;
        this.mRGBDataWidth = width;
        this.mRGBDataHeight = height;
        String strBarcodeRecognizeRGB = barcodeRecognizeRGB(bArrBitmapToRGBbytes, width, height, this.mResultRoi[0], this.barCodeType, this.mEngineId);
        Log.i(TAG, "barcodeRecognizeRGB mResultRoi: " + this.mResultRoi[0][0] + ArcCommonLog.TAG_COMMA + this.mResultRoi[0][1] + ArcCommonLog.TAG_COMMA + this.mResultRoi[0][2] + ArcCommonLog.TAG_COMMA + this.mResultRoi[0][3] + ArcCommonLog.TAG_COMMA + this.mResultRoi[0][4] + ArcCommonLog.TAG_COMMA + this.mResultRoi[0][5] + ArcCommonLog.TAG_COMMA + this.mResultRoi[0][6] + ArcCommonLog.TAG_COMMA + this.mResultRoi[0][7]);
        this.mResult[0] = "";
        this.mCodeType[0] = "";
        this.mCount = 0;
        if (TextUtils.isEmpty(strBarcodeRecognizeRGB)) {
            return -1;
        }
        int i11 = 0;
        while (i11 < 50 && this.barCodeType[i11] != 0) {
            i11++;
        }
        char[] cArr = this.barCodeType;
        if (cArr[0] != 0 && i11 < 50 && i11 > 0) {
            this.mCodeType[0] = String.copyValueOf(cArr, 0, i11);
        }
        if (TextUtils.isEmpty(this.mCodeType[0])) {
            this.mCodeType[0] = "None";
            this.mCount = 0;
            return -1;
        }
        this.mResult[0] = strBarcodeRecognizeRGB;
        return (int) (System.currentTimeMillis() - jCurrentTimeMillis);
    }
}
