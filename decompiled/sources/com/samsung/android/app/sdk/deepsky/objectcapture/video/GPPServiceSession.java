package com.samsung.android.app.sdk.deepsky.objectcapture.video;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.sdk.SsdkUnsupportedException;
import com.samsung.android.sdk.globalpostprocmgr.GPPProcessing;
import com.samsung.android.sdk.globalpostprocmgr.GPPService;
import com.samsung.android.sdk.globalpostprocmgr.GPPServiceSessionFactory;
import com.samsung.android.sdk.globalpostprocmgr.IGPPProcessingListener;
import com.samsung.android.sdk.globalpostprocmgr.IGPPServiceSessionListener;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fJ\u001e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0010J\b\u0010\u001a\u001a\u00020\u0010H\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0016J\b\u0010\u001c\u001a\u00020\u0010H\u0016J\b\u0010\u001d\u001a\u00020\u0010H\u0016J\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0012\u0010!\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u0010H\u0016J\b\u0010%\u001a\u00020\u0010H\u0016J\b\u0010&\u001a\u00020\u0010H\u0016J\u0018\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/GPPServiceSession;", "Lcom/samsung/android/sdk/globalpostprocmgr/IGPPServiceSessionListener;", "Lcom/samsung/android/sdk/globalpostprocmgr/IGPPProcessingListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "session", "Lcom/samsung/android/sdk/globalpostprocmgr/GPPServiceSession;", "internalProcessing", "Lcom/samsung/android/sdk/globalpostprocmgr/GPPProcessing;", "sessionListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/MotionClipperListener;", "supportGPPM", "", "connect", "", "listener", "runPP", "data", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/MotionClipperData;", "videoData", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/VideoData;", "stickerID", "", "disconnect", "releaseSession", "onServiceBound", "onServiceUnbound", "onServiceError", "onTaskSubmitted", "bundle", "Landroid/os/Bundle;", "onTaskCompleted", Contract.MESSAGE, "Landroid/os/Message;", "onTaskRejected", "onTaskStopped", "onTaskError", "onTaskProcessing", "p0", "", "p1", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class GPPServiceSession implements IGPPServiceSessionListener, IGPPProcessingListener {
    public static final String TAG = "GPPServiceSession";
    public static final String TASK_VIDEO_CLIPPER = "VideoClipper";
    private final Context context;
    private GPPProcessing internalProcessing;
    private com.samsung.android.sdk.globalpostprocmgr.GPPServiceSession session;
    private MotionClipperListener sessionListener;

    public GPPServiceSession(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
    }

    private final void releaseSession() {
        com.samsung.android.sdk.globalpostprocmgr.GPPServiceSession gPPServiceSession = this.session;
        this.session = null;
        this.internalProcessing = null;
        this.sessionListener = null;
        if (gPPServiceSession != null) {
            gPPServiceSession.destroy();
        }
    }

    private final boolean supportGPPM() {
        GPPService gPPService = new GPPService();
        try {
            gPPService.initialize(this.context);
            return gPPService.isFeatureEnabled(3);
        } catch (SsdkUnsupportedException unused) {
            LibLogger.m5253w(TAG, "[supportGPPM()] GPPService is not supported.");
            return false;
        }
    }

    public final void connect(MotionClipperListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        if (!Rune.INSTANCE.getSUPPORT_VIDEO_CLIPPER()) {
            LibLogger.m5253w(TAG, "[connect()] Not support native AI feature");
            return;
        }
        if (!supportGPPM()) {
            LibLogger.m5253w(TAG, "[connect()] FEATURE_TASK_VIDEOCLIPPER is not supported.");
            return;
        }
        com.samsung.android.sdk.globalpostprocmgr.GPPServiceSession gPPServiceSessionBuild = new GPPServiceSessionFactory().setContext(this.context).build();
        this.session = gPPServiceSessionBuild;
        this.sessionListener = listener;
        this.internalProcessing = new GPPProcessing(gPPServiceSessionBuild);
        com.samsung.android.sdk.globalpostprocmgr.GPPServiceSession gPPServiceSession = this.session;
        if (gPPServiceSession != null) {
            if (gPPServiceSession.isServiceBound()) {
                LibLogger.m5252i(TAG, "[connect()] session already is connected.");
            } else {
                gPPServiceSession.setSessionListener(this);
                gPPServiceSession.connect();
            }
        }
    }

    public final void disconnect() {
        if (!Rune.INSTANCE.getSUPPORT_VIDEO_CLIPPER()) {
            LibLogger.m5253w(TAG, "[disconnect()] Not support native AI feature");
            releaseSession();
        } else {
            if (!supportGPPM()) {
                LibLogger.m5253w(TAG, "[disconnect()] FEATURE_TASK_VIDEOCLIPPER is not supported.");
                releaseSession();
                return;
            }
            com.samsung.android.sdk.globalpostprocmgr.GPPServiceSession gPPServiceSession = this.session;
            if (gPPServiceSession != null && gPPServiceSession.isServiceBound()) {
                gPPServiceSession.disconnect();
            }
            releaseSession();
        }
    }

    @Override // com.samsung.android.sdk.globalpostprocmgr.IGPPServiceSessionListener
    public void onServiceBound() {
        LibLogger.m5252i(TAG, "onServiceBound");
        MotionClipperListener motionClipperListener = this.sessionListener;
        if (motionClipperListener != null) {
            motionClipperListener.onServiceBound();
        }
    }

    @Override // com.samsung.android.sdk.globalpostprocmgr.IGPPServiceSessionListener
    public void onServiceError() {
        LibLogger.m5252i(TAG, "onServiceError");
    }

    @Override // com.samsung.android.sdk.globalpostprocmgr.IGPPServiceSessionListener
    public void onServiceUnbound() {
        LibLogger.m5252i(TAG, "onServiceUnbound");
        releaseSession();
    }

    @Override // com.samsung.android.sdk.globalpostprocmgr.IGPPProcessingListener
    public void onTaskCompleted(Message message) {
        LibLogger.m5252i(TAG, "onTaskCompleted");
        MotionClipperListener motionClipperListener = this.sessionListener;
        if (motionClipperListener == null || message == null) {
            return;
        }
        LibLogger.m5252i(TAG, "send message : " + message);
        motionClipperListener.onTaskCompleted(message);
    }

    @Override // com.samsung.android.sdk.globalpostprocmgr.IGPPProcessingListener
    public void onTaskError() {
        LibLogger.m5252i(TAG, "onTaskError");
    }

    @Override // com.samsung.android.sdk.globalpostprocmgr.IGPPProcessingListener
    public void onTaskProcessing(int p3, int p11) {
        LibLogger.m5252i(TAG, "onTaskProcessing");
    }

    @Override // com.samsung.android.sdk.globalpostprocmgr.IGPPProcessingListener
    public void onTaskRejected() {
        LibLogger.m5252i(TAG, "onTaskRejected");
    }

    @Override // com.samsung.android.sdk.globalpostprocmgr.IGPPProcessingListener
    public void onTaskStopped() {
        LibLogger.m5252i(TAG, "onTaskStopped");
    }

    @Override // com.samsung.android.sdk.globalpostprocmgr.IGPPProcessingListener
    public void onTaskSubmitted(Bundle bundle) {
        AbstractC6405j.m14278f(bundle, "bundle");
        LibLogger.m5252i(TAG, "onTaskSubmitted");
    }

    public final void runPP(MotionClipperData data, VideoData videoData, String stickerID) {
        GPPProcessing gPPProcessing;
        AbstractC6405j.m14278f(data, "data");
        AbstractC6405j.m14278f(videoData, "videoData");
        AbstractC6405j.m14278f(stickerID, "stickerID");
        if (!Rune.INSTANCE.getSUPPORT_VIDEO_CLIPPER()) {
            LibLogger.m5253w(TAG, "[runPP()] Not support native AI feature");
            return;
        }
        if (!supportGPPM()) {
            LibLogger.m5253w(TAG, "[runPP()] FEATURE_TASK_VIDEOCLIPPER is not supported.");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(IParameterKey.QUICKPANEL_VIEW, data.getPanelString().getViewString());
        bundle.putString(IParameterKey.QUICKPANEL_IN_PROGRESS, data.getPanelString().getInProgressString());
        bundle.putString(IParameterKey.QUICKPANEL_COMPLETED, data.getPanelString().getCompletedString());
        bundle.putString(IParameterKey.QUICKPANEL_CLOSE, data.getPanelString().getCloseString());
        bundle.putString(IParameterKey.QUICKPANEL_CANCEL, data.getPanelString().getCancelString());
        bundle.putInt(IParameterKey.COORDINATE_X, (int) videoData.getPoint().x);
        bundle.putInt(IParameterKey.COORDINATE_Y, (int) videoData.getPoint().y);
        bundle.putInt(IParameterKey.SCREEN_WIDTH, videoData.getBitmap().getWidth());
        bundle.putInt(IParameterKey.SCREEN_HEIGHT, videoData.getBitmap().getHeight());
        bundle.putInt(IParameterKey.PLAYTIME, data.getVideoFrameIndex());
        bundle.putString("mode", "VideoClipper");
        bundle.putString(IParameterKey.DST_PATH, data.getDstPath());
        bundle.putString(IParameterKey.SRC_PATH, data.getImageUri().toString());
        bundle.putString(IParameterKey.STICKER_ID, stickerID);
        GPPProcessing gPPProcessing2 = this.internalProcessing;
        if (gPPProcessing2 != null) {
            gPPProcessing2.setProcessingListener(this);
        }
        com.samsung.android.sdk.globalpostprocmgr.GPPServiceSession gPPServiceSession = this.session;
        if (gPPServiceSession == null || !gPPServiceSession.isServiceBound() || (gPPProcessing = this.internalProcessing) == null) {
            return;
        }
        gPPProcessing.run(bundle);
    }
}
