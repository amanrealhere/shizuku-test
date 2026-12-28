package srib.vizinsight.dvs;

import android.util.Log;
import com.samsung.android.feature.SemFloatingFeature;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
public class DVSegmenter {
    private static final String TAG = "DVSegmenter";
    public static CountDownLatch cancellationFinished = null;
    public static boolean needTOchangeModel = false;
    private static DVS segmenter = null;
    protected static final String versionString = "VideoClipperInterface_v2.0_Beta13.1";

    public static void abortSegmenter() {
        DVS dvs = segmenter;
        if (dvs != null) {
            if (dvs.DVSTaskStatus()) {
                Log.d(TAG, "Cancelling task.");
                segmenter.DVSAbort();
                try {
                    cancellationFinished.await();
                } catch (InterruptedException e2) {
                    Log.d(TAG, e2.getMessage());
                }
                Log.d(TAG, "Done cancelling task.");
            }
            releaseSegmenter();
        }
    }

    private static String getConfigMode() {
        SemFloatingFeature semFloatingFeature = SemFloatingFeature.getInstance();
        if (semFloatingFeature == null) {
            Log.e(TAG, "SemFloatingFeature null");
            return "";
        }
        String string = semFloatingFeature.getString("SEC_FLOATING_FEATURE_VIDEO_CONFIG_VIDEO_CLIPPING_MODE");
        Log.d(TAG, "Model type from floating feature SEC_FLOATING_FEATURE_VIDEO_CONFIG_VIDEO_CLIPPING_MODE: " + string);
        return string.contains(",") ? string.split(",")[1] : "";
    }

    public static DVS getSegmenter(DVSConfig dVSConfig) {
        if (segmenter == null) {
            Log.d(TAG, "Need to change the Model");
            segmenter = new DVS();
            Log.d(TAG, TAG);
            Log.d(TAG, "odModelPath : " + dVSConfig.odModelPath);
            Log.d(TAG, "segmenterModelPath : " + dVSConfig.segmenterModelPath);
            Log.d(TAG, "refinerModelPath : " + dVSConfig.refinerModelPath);
            Log.d(TAG, "detectThreshold : " + dVSConfig.detectThreshold + " qualityThreshold : " + dVSConfig.qualityThreshold + " segmentThreshold : " + dVSConfig.segmentThreshold + "maxPass : " + dVSConfig.maxPass);
            Log.d("DVS", "Initialize Video Clipper Interface version : VideoClipperInterface_v2.0_Beta13.1");
            String configMode = getConfigMode();
            StringBuilder sb2 = new StringBuilder("configMode : ");
            sb2.append(configMode);
            Log.d("DVS", sb2.toString());
            if (configMode.equals("unifiedclipper")) {
                segmenter.DVSInit(dVSConfig.getSegmenterModelPath(), dVSConfig.getOdModelPath(), dVSConfig.getRefinerModelPath(), dVSConfig.getDetectThreshold(), dVSConfig.getQualityThreshold(), dVSConfig.getSegmentThreshold(), dVSConfig.getMaxPass());
            } else {
                segmenter.DVSInit(dVSConfig.getSegmenterModelPath(), dVSConfig.getOdModelPath(), dVSConfig.getDetectThreshold(), dVSConfig.getQualityThreshold(), dVSConfig.getSegmentThreshold(), dVSConfig.getMaxPass());
            }
            if (dVSConfig.isPamir.booleanValue()) {
                segmenter.isPamir = Boolean.TRUE;
            }
            cancellationFinished = new CountDownLatch(1);
        }
        return segmenter;
    }

    public static boolean getSegmenterState() {
        boolean z9 = segmenter != null;
        Log.d(TAG, "getSegmenterState - " + z9);
        return z9;
    }

    public static void releaseSegmenter() {
        DVS dvs = segmenter;
        if (dvs != null) {
            dvs.release();
            segmenter = null;
        }
    }

    public static void releaseUnifiedSegmenter() {
        if (segmenter != null) {
            segmenter = null;
        }
    }
}
