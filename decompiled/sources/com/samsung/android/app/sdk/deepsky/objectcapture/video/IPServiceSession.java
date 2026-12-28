package com.samsung.android.app.sdk.deepsky.objectcapture.video;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0011\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tJ\u001e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u0014J\b\u0010\u001e\u001a\u00020\u0014H\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0002J\u0010\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020%H\u0002J\u0012\u0010&\u001a\u0004\u0018\u00010\u001c2\u0006\u0010'\u001a\u00020(H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010\u001c2\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010*\u001a\u00020\u0014H\u0002J\b\u0010+\u001a\u00020\u0014H\u0002J\u0010\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012¨\u0006/"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/IPServiceSession;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "serviceMessenger", "Landroid/os/Messenger;", "sessionListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/MotionClipperListener;", "isBound", "", "runningTaskCount", "", "disconnectRequested", "clientMessenger", "connection", "com/samsung/android/app/sdk/deepsky/objectcapture/video/IPServiceSession$connection$1", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/IPServiceSession$connection$1;", "connect", "", "listener", "runPP", "data", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/MotionClipperData;", "videoData", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/VideoData;", "stickerID", "", "disconnect", "sendClientConnect", "sendClientDisconnect", "sendAddTask", "bundle", "Landroid/os/Bundle;", "sendMessage", Contract.MESSAGE, "Landroid/os/Message;", "resolveSourcePath", "uri", "Landroid/net/Uri;", "queryDataColumn", "decreaseRunningTaskCount", "releaseBindingIfDisconnectRequested", "releaseBinding", "clearListener", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class IPServiceSession {
    private static final String EXTRA_COORDINATE_X = "coordinate_x";
    private static final String EXTRA_COORDINATE_Y = "coordinate_y";
    private static final String EXTRA_DEST_PATH = "dest_path";
    private static final String EXTRA_PLAYTIME = "playtime";
    private static final String EXTRA_QUICKPANEL_CANCEL = "quickpanel_cancel";
    private static final String EXTRA_QUICKPANEL_CLOSE = "quickpanel_close";
    private static final String EXTRA_QUICKPANEL_COMPLETED = "quickpanel_completed";
    private static final String EXTRA_QUICKPANEL_IN_PROGRESS = "quickpanel_in_progress";
    private static final String EXTRA_QUICKPANEL_VIEW = "quickpanel_view";
    private static final String EXTRA_SCREEN_HEIGHT = "screen_height";
    private static final String EXTRA_SCREEN_WIDTH = "screen_width";
    private static final String EXTRA_SOURCE_PATH = "source_path";
    private static final String EXTRA_STICKER_ID = "sticker_id";
    private static final String EXTRA_TASK_MODE = "mode";
    private static final int MSG_ADD_TASK = 3;
    private static final int MSG_CLIENT_CONNECT = 1;
    private static final int MSG_CLIENT_DISCONNECT = 2;
    private static final int MSG_STOP_TASK_COMPLETED = 7;
    private static final int MSG_TASK_PROCESS = 8;
    private static final int MSG_TASK_RETURN_FAIL = 5;
    private static final int MSG_TASK_RETURN_PASS = 4;
    private static final int MSG_TASK_SUBMITTED = 9;
    private static final String SERVICE_ACTION = "com.samsung.ipservice.EXECUTE";
    private static final String SERVICE_CLASS = "com.samsung.ipservice.OnDemandIPService";
    private static final String SERVICE_PACKAGE = "com.samsung.ipservice";
    public static final String TAG = "IPServiceSession";
    public static final String TASK_VIDEO_CLIPPER = "VideoClipper";
    private final Messenger clientMessenger;
    private final IPServiceSession$connection$1 connection;
    private final Context context;
    private boolean disconnectRequested;
    private boolean isBound;
    private int runningTaskCount;
    private Messenger serviceMessenger;
    private MotionClipperListener sessionListener;

    /* JADX WARN: Type inference failed for: r3v2, types: [com.samsung.android.app.sdk.deepsky.objectcapture.video.IPServiceSession$connection$1] */
    public IPServiceSession(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        final Looper mainLooper = Looper.getMainLooper();
        this.clientMessenger = new Messenger(new Handler(mainLooper) { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.video.IPServiceSession$clientMessenger$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                AbstractC6405j.m14278f(msg, "msg");
                int i11 = msg.what;
                if (i11 == 4) {
                    LibLogger.m5252i(IPServiceSession.TAG, "onTaskCompleted");
                    this.this$0.decreaseRunningTaskCount();
                    MotionClipperListener motionClipperListener = this.this$0.sessionListener;
                    if (motionClipperListener != null) {
                        LibLogger.m5252i(IPServiceSession.TAG, "send message : " + msg);
                        motionClipperListener.onTaskCompleted(msg);
                    }
                    this.this$0.releaseBindingIfDisconnectRequested();
                    return;
                }
                if (i11 == 5) {
                    LibLogger.m5252i(IPServiceSession.TAG, "onTaskRejected");
                    this.this$0.decreaseRunningTaskCount();
                    this.this$0.releaseBindingIfDisconnectRequested();
                } else if (i11 == 7) {
                    LibLogger.m5252i(IPServiceSession.TAG, "onTaskStopped");
                    this.this$0.decreaseRunningTaskCount();
                    this.this$0.releaseBindingIfDisconnectRequested();
                } else if (i11 == 8) {
                    LibLogger.m5252i(IPServiceSession.TAG, "onTaskProcessing");
                } else if (i11 != 9) {
                    super.handleMessage(msg);
                } else {
                    LibLogger.m5252i(IPServiceSession.TAG, "onTaskSubmitted");
                }
            }
        });
        this.connection = new ServiceConnection() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.video.IPServiceSession$connection$1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName name, IBinder service) {
                if (service == null) {
                    LibLogger.m5253w(IPServiceSession.TAG, "[onServiceConnected()] service binder is null.");
                    this.this$0.releaseBinding(true);
                    return;
                }
                this.this$0.serviceMessenger = new Messenger(service);
                this.this$0.isBound = true;
                this.this$0.sendClientConnect();
                LibLogger.m5252i(IPServiceSession.TAG, "onServiceBound");
                MotionClipperListener motionClipperListener = this.this$0.sessionListener;
                if (motionClipperListener != null) {
                    motionClipperListener.onServiceBound();
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName name) {
                LibLogger.m5252i(IPServiceSession.TAG, "onServiceUnbound");
                this.this$0.serviceMessenger = null;
                this.this$0.isBound = false;
                this.this$0.runningTaskCount = 0;
                this.this$0.disconnectRequested = false;
                this.this$0.sessionListener = null;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void decreaseRunningTaskCount() {
        int i11 = this.runningTaskCount;
        if (i11 > 0) {
            this.runningTaskCount = i11 - 1;
        } else {
            LibLogger.m5253w(TAG, "[decreaseRunningTaskCount()] There is no running MotionClipper task.");
        }
    }

    private final String queryDataColumn(Uri uri) throws IOException {
        String string;
        try {
            Cursor cursorQuery = this.context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                int columnIndex = cursorQuery.getColumnIndex("_data");
                if (columnIndex < 0 || !cursorQuery.moveToFirst() || (string = cursorQuery.getString(columnIndex)) == null || AbstractC12165o.m21648C(string)) {
                    string = null;
                }
                cursorQuery.close();
                return string;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(cursorQuery, th2);
                    throw th3;
                }
            }
        } catch (IllegalArgumentException e2) {
            LibLogger.m5253w(TAG, "[queryDataColumn()] Failed to resolve source_path. " + e2);
            return null;
        } catch (SecurityException e11) {
            LibLogger.m5253w(TAG, "[queryDataColumn()] Failed to resolve source_path. " + e11);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseBinding(boolean clearListener) {
        this.serviceMessenger = null;
        this.runningTaskCount = 0;
        this.disconnectRequested = false;
        if (this.isBound) {
            try {
                this.context.unbindService(this.connection);
            } catch (IllegalArgumentException e2) {
                LibLogger.m5253w(TAG, "[releaseBinding()] IPService is already unbound. " + e2);
            }
            this.isBound = false;
        }
        if (clearListener) {
            this.sessionListener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseBindingIfDisconnectRequested() {
        if (this.disconnectRequested) {
            int i11 = this.runningTaskCount;
            if (i11 <= 0) {
                sendClientDisconnect();
                releaseBinding(true);
            } else {
                LibLogger.m5252i(TAG, "[releaseBindingIfDisconnectRequested()] Skip unbind. runningTaskCount=" + i11);
            }
        }
    }

    private final String resolveSourcePath(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme != null) {
            int iHashCode = scheme.hashCode();
            if (iHashCode != 3143036) {
                if (iHashCode == 951530617 && scheme.equals("content")) {
                    return queryDataColumn(uri);
                }
            } else if (scheme.equals("file")) {
                return uri.getPath();
            }
        }
        String path = uri.getPath();
        if (path == null || !AbstractC12172v.m21694o(path, "/", false)) {
            return null;
        }
        return path;
    }

    private final void sendAddTask(Bundle bundle) {
        Message messageObtain = Message.obtain((Handler) null, 3);
        messageObtain.replyTo = this.clientMessenger;
        messageObtain.setData(bundle);
        if (sendMessage(messageObtain)) {
            this.runningTaskCount++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendClientConnect() {
        Message messageObtain = Message.obtain((Handler) null, 1);
        messageObtain.replyTo = this.clientMessenger;
        sendMessage(messageObtain);
    }

    private final void sendClientDisconnect() {
        if (!this.isBound || this.serviceMessenger == null) {
            return;
        }
        Message messageObtain = Message.obtain((Handler) null, 2);
        messageObtain.replyTo = this.clientMessenger;
        sendMessage(messageObtain);
    }

    private final boolean sendMessage(Message message) {
        try {
            Messenger messenger = this.serviceMessenger;
            if (messenger == null) {
                return false;
            }
            messenger.send(message);
            return true;
        } catch (RemoteException e2) {
            LibLogger.m5253w(TAG, "[sendMessage()] IPService is disconnected. " + e2);
            releaseBinding(true);
            return false;
        }
    }

    public final void connect(MotionClipperListener listener) {
        boolean zBindService;
        AbstractC6405j.m14278f(listener, "listener");
        if (!Rune.INSTANCE.getSUPPORT_VIDEO_CLIPPER()) {
            LibLogger.m5253w(TAG, "[connect()] Not support native AI feature");
            return;
        }
        this.sessionListener = listener;
        this.disconnectRequested = false;
        if (this.isBound) {
            LibLogger.m5252i(TAG, "[connect()] session already is connected.");
            listener.onServiceBound();
            return;
        }
        Intent intent = new Intent(SERVICE_ACTION);
        intent.setClassName(SERVICE_PACKAGE, SERVICE_CLASS);
        try {
            zBindService = this.context.bindService(intent, this.connection, 1);
        } catch (SecurityException e2) {
            LibLogger.m5253w(TAG, "[connect()] IPService permission is denied. " + e2);
            zBindService = false;
        }
        if (zBindService) {
            return;
        }
        LibLogger.m5253w(TAG, "[connect()] IPService is not supported.");
        this.disconnectRequested = false;
        this.sessionListener = null;
    }

    public final void disconnect() {
        if (!Rune.INSTANCE.getSUPPORT_VIDEO_CLIPPER()) {
            LibLogger.m5253w(TAG, "[disconnect()] Not support native AI feature");
            return;
        }
        int i11 = this.runningTaskCount;
        if (i11 <= 0) {
            this.disconnectRequested = true;
            releaseBindingIfDisconnectRequested();
        } else {
            this.disconnectRequested = true;
            LibLogger.m5252i(TAG, "[disconnect()] Defer disconnect. runningTaskCount=" + i11);
        }
    }

    public final void runPP(MotionClipperData data, VideoData videoData, String stickerID) {
        AbstractC6405j.m14278f(data, "data");
        AbstractC6405j.m14278f(videoData, "videoData");
        AbstractC6405j.m14278f(stickerID, "stickerID");
        if (!Rune.INSTANCE.getSUPPORT_VIDEO_CLIPPER()) {
            LibLogger.m5253w(TAG, "[runPP()] Not support native AI feature");
            return;
        }
        if (!this.isBound || this.serviceMessenger == null) {
            LibLogger.m5253w(TAG, "[runPP()] IPService is not connected.");
            return;
        }
        String strResolveSourcePath = resolveSourcePath(data.getImageUri());
        if (strResolveSourcePath == null) {
            LibLogger.m5253w(TAG, "[runPP()] source_path cannot be resolved.");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("quickpanel_view", data.getPanelString().getViewString());
        bundle.putString("quickpanel_in_progress", data.getPanelString().getInProgressString());
        bundle.putString("quickpanel_completed", data.getPanelString().getCompletedString());
        bundle.putString("quickpanel_close", data.getPanelString().getCloseString());
        bundle.putString("quickpanel_cancel", data.getPanelString().getCancelString());
        bundle.putInt("coordinate_x", (int) videoData.getPoint().x);
        bundle.putInt("coordinate_y", (int) videoData.getPoint().y);
        bundle.putInt("screen_width", videoData.getBitmap().getWidth());
        bundle.putInt("screen_height", videoData.getBitmap().getHeight());
        bundle.putLong("playtime", data.getVideoFrameIndex());
        bundle.putString("mode", "VideoClipper");
        bundle.putString("dest_path", data.getDstPath());
        bundle.putString("source_path", strResolveSourcePath);
        if (!AbstractC12165o.m21648C(stickerID)) {
            bundle.putString("sticker_id", stickerID);
        }
        sendAddTask(bundle);
    }
}
