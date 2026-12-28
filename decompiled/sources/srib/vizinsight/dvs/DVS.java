package srib.vizinsight.dvs;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class DVS {
    public Boolean isPamir = Boolean.FALSE;
    private SegmentAsyncTask segmentAsyncTask;

    static {
        try {
            System.load("/system/lib64/libdvs.camera.samsung.so");
        } catch (UnsatisfiedLinkError e2) {
            Log.d("DVS", e2.toString());
        }
    }

    private native boolean checkLinkJni();

    private native boolean deInitJni();

    private native boolean detectCheckJni(Bitmap bitmap, int i11, int i12);

    private native ArrayList<BoxInfo> detectJni(Bitmap bitmap);

    private native byte[] detectSegmentJni(Bitmap bitmap, int i11, int i12, int[] iArr, int[] iArr2);

    private native byte[] detectSegmentJni(Bitmap bitmap, int i11, int i12, int[] iArr, int[] iArr2, int i13);

    private native boolean generateGIFJni(String str, int i11);

    private native UNF_Object_Segment_Info getSegmentInfoJni(Bitmap bitmap);

    private native boolean initJni(String str, String str2, int i11, int i12, int i13, int i14);

    private native boolean initJni(String str, String str2, String str3, int i11, int i12, int i13, int i14);

    private native boolean resetFrameCounterJni(boolean z9);

    private native boolean segmentJni(Bitmap bitmap, Bitmap bitmap2, int i11, int i12, boolean z9);

    private native boolean setMaxGIFResolutionJni(int i11);

    private native boolean setThresholdsJni(int i11, int i12, int i13, int i14);

    public Bitmap DVSAPKGetSegment(Bitmap bitmap, int i11, int i12, boolean z9) {
        Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), true);
        if (segmentJni(bitmap, bitmapCopy, i11, i12, z9)) {
            return bitmapCopy;
        }
        return null;
    }

    public void DVSAbort() {
        SegmentAsyncTask segmentAsyncTask = this.segmentAsyncTask;
        if (segmentAsyncTask != null) {
            segmentAsyncTask.cancel(false);
        }
        Log.d("DVS", "DVSAbort: Task cancelled");
    }

    public boolean DVSCheckConfig(DVSConfig dVSConfig) {
        boolean zCheckLinkJni;
        try {
            zCheckLinkJni = checkLinkJni();
        } catch (UnsatisfiedLinkError unused) {
            Log.d("DVS", "DVSCheckConfig UnsatisfiedLinkError, Failed to link library at /system/lib64/libdvs.camera.samsung.so");
            zCheckLinkJni = false;
        }
        if (!Files.isReadable(new File(dVSConfig.odModelPath).toPath())) {
            Log.d("DVS", "DVSCheckConfig OD model not readable at: " + dVSConfig.odModelPath);
            zCheckLinkJni = false;
        }
        if (Files.isReadable(new File(dVSConfig.segmenterModelPath).toPath())) {
            return zCheckLinkJni;
        }
        Log.d("DVS", "DVSCheckConfig Segmenter model not readable at: " + dVSConfig.segmenterModelPath);
        return false;
    }

    public boolean DVSDeInit() {
        return deInitJni();
    }

    public ArrayList<BoxInfo> DVSDetect(Bitmap bitmap) {
        return detectJni(bitmap);
    }

    public boolean DVSDetectCheck(Bitmap bitmap, int i11, int i12, int i13, int i14) {
        int width = (int) ((i11 / i13) * bitmap.getWidth());
        int height = (int) ((i12 / i14) * bitmap.getHeight());
        if (i11 == -1 && i12 == -1) {
            width = -1;
            height = -1;
        }
        return detectCheckJni(bitmap, width, height);
    }

    public int[] DVSDetectSegment(Bitmap bitmap, int i11, int i12, int i13, int i14, int[] iArr) {
        int i15;
        int i16;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int width = (int) ((i11 / i13) * bitmap.getWidth());
        int height = (int) ((i12 / i14) * bitmap.getHeight());
        if (i11 == -1 && i12 == -1) {
            i15 = -1;
            i16 = -1;
        } else {
            i15 = width;
            i16 = height;
        }
        int[] iArr2 = new int[2];
        int height2 = bitmap.getHeight() * bitmap.getWidth();
        int[] iArr3 = new int[height2];
        byte[] bArrDetectSegmentJni = detectSegmentJni(bitmap, i15, i16, iArr2, iArr);
        StringBuilder sb2 = new StringBuilder("DVSDetectSegment Length of byte array = ");
        sb2.append(bArrDetectSegmentJni.length);
        sb2.append(", H, W = ");
        sb2.append(iArr2[1]);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(iArr2[0]);
        Log.d("DVS", sb2.toString());
        if (bArrDetectSegmentJni.length == 0 || iArr2[0] == -1 || iArr2[1] == -1) {
            Log.d("DVS", "DVSDetectSegment No segmentation mask for touch point");
            return iArr3;
        }
        for (int i17 = 0; i17 < height2; i17++) {
            iArr3[i17] = bArrDetectSegmentJni[i17];
        }
        Log.d("DVS", "DVSDetectSegment time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return iArr3;
    }

    public void DVSGenerateGIF(Context context, Uri uri, int i11, int i12, int i13, SegmentResultFileCreared segmentResultFileCreared) {
        Log.d("DVS", "DVSGenerateGIF URL : " + uri + " touchX: " + i11 + " touchY :" + i12 + " currentFrameIndex : " + i13);
        SegmentAsyncTask segmentAsyncTask = new SegmentAsyncTask(context, new DVSGIFConfig(-1, 15, i11, i12, i13, uri), this.isPamir, segmentResultFileCreared);
        this.segmentAsyncTask = segmentAsyncTask;
        segmentAsyncTask.execute(new String[0]);
    }

    public boolean DVSGetSegment(Bitmap bitmap, int i11, int i12, boolean z9) {
        return segmentJni(bitmap, bitmap.copy(bitmap.getConfig(), true), i11, i12, z9);
    }

    public boolean DVSInit(String str, String str2, int i11, int i12, int i13, int i14) {
        Log.d("DVS", "segmentationModelPath : " + str + " detectionModelPath : " + str2);
        return initJni(str, str2, i11, i12, i13, i14);
    }

    public boolean DVSQuramGenerateGIF(String str, int i11) {
        return generateGIFJni(str, i11);
    }

    public void DVSSetMaxResolution(int i11) {
        setMaxGIFResolutionJni(i11);
    }

    public boolean DVSSetThresholds(int i11, int i12, int i13, int i14) {
        return setThresholdsJni(i11, i12, i13, i14);
    }

    public boolean DVSTaskStatus() {
        SegmentAsyncTask segmentAsyncTask = this.segmentAsyncTask;
        return segmentAsyncTask != null && segmentAsyncTask.getStatus() == AsyncTask.Status.RUNNING;
    }

    public void release() {
        deInitJni();
    }

    public boolean reset_frame_counter() {
        return resetFrameCounterJni(true);
    }

    public UNF_Object_Segment_Info segmentInfoJNI(Bitmap bitmap) {
        return getSegmentInfoJni(bitmap);
    }

    public boolean reset_frame_counter(boolean z9) {
        return resetFrameCounterJni(z9);
    }

    public boolean DVSInit(String str, String str2, String str3, int i11, int i12, int i13, int i14) {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("segmentationModelPath : ", str, " detectionModelPath : ", str2, " refinerModelPath : ");
        sbM17555p.append(str3);
        Log.d("DVS", sbM17555p.toString());
        return initJni(str, str2, str3, i11, i12, i13, i14);
    }

    public void DVSGenerateGIF(Context context, DVSGIFConfig dVSGIFConfig, SegmentResultFileCreared segmentResultFileCreared) {
        Log.d("DVS", "DVSGenerateGIF URL : " + dVSGIFConfig.getUrl() + " touchX: " + dVSGIFConfig.getTouchX() + " touchY :" + dVSGIFConfig.getTouchY() + " currentFrameIndex : " + dVSGIFConfig.getCurrentIndex());
        SegmentAsyncTask segmentAsyncTask = new SegmentAsyncTask(context, dVSGIFConfig, this.isPamir, segmentResultFileCreared);
        this.segmentAsyncTask = segmentAsyncTask;
        segmentAsyncTask.execute(new String[0]);
    }

    public byte[] DVSDetectSegment(Bitmap bitmap, int i11, int i12, int i13, int i14, int[] iArr, int i15) {
        int i16;
        int i17;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int width = (int) ((i11 / i13) * bitmap.getWidth());
        int height = (int) ((i12 / i14) * bitmap.getHeight());
        if (i11 == -1 && i12 == -1) {
            i16 = -1;
            i17 = -1;
        } else {
            i16 = width;
            i17 = height;
        }
        int[] iArr2 = new int[2];
        byte[] bArrDetectSegmentJni = detectSegmentJni(bitmap, i16, i17, iArr2, iArr, i15);
        Log.d("DVS", "DVSDetectSegment Length of byte array = " + bArrDetectSegmentJni.length + ", H, W = " + iArr2[1] + ArcCommonLog.TAG_COMMA + iArr2[0] + " mode:" + i15);
        StringBuilder sb2 = new StringBuilder("DVSDetectSegment time : ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        Log.d("DVS", sb2.toString());
        return bArrDetectSegmentJni;
    }
}
