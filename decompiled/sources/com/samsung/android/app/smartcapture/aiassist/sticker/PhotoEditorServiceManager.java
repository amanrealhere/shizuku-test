package com.samsung.android.app.smartcapture.aiassist.sticker;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import androidx.room.C0624a0;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/sticker/PhotoEditorServiceManager;", "", "ClientIncomingHandler", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PhotoEditorServiceManager {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f12237i = 0;

    /* JADX INFO: renamed from: a */
    public final Context f12238a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f12239b;

    /* JADX INFO: renamed from: c */
    public final Handler f12240c;

    /* JADX INFO: renamed from: d */
    public boolean f12241d;

    /* JADX INFO: renamed from: e */
    public Messenger f12242e;

    /* JADX INFO: renamed from: f */
    public final String f12243f;

    /* JADX INFO: renamed from: g */
    public final PhotoEditorServiceManager$connection$1 f12244g;

    /* JADX INFO: renamed from: h */
    public final Messenger f12245h;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/sticker/PhotoEditorServiceManager$ClientIncomingHandler;", "Landroid/os/Handler;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class ClientIncomingHandler extends Handler {

        /* JADX INFO: renamed from: a */
        public final C0624a0 f12246a;

        public ClientIncomingHandler(C0624a0 c0624a0) {
            super(Looper.getMainLooper());
            this.f12246a = c0624a0;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message msg) {
            AbstractC6405j.m14278f(msg, "msg");
            this.f12246a.invoke(msg);
        }
    }

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/sticker/PhotoEditorServiceManager$Companion;", "", "<init>", "()V", "MAX_STICKER_SIZE", "", "TAG", "", "PHOTO_EDIT_PACKAGE_NAME", "PHOTO_EDIT_SERVICE_CLASS_NAME", "MSG_CLIPPED_IMAGE_DB_INSERTION_REPLY", "MSG_INSERT_CLIPPED_IMAGE_TO_DB", "MSG_TIMEOUT_DURATION", "", "KEY_RESPONSE_DATA", "KEY_IS_STICKER_LIMIT_EXCEEDED", "KEY_CLIPPED_IMAGE_FILE_PATH", "TEMPORARY_FILE_TO_SEND", "TEMPORARY_DIR_PATH_TO_SEND", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [com.samsung.android.app.smartcapture.aiassist.sticker.PhotoEditorServiceManager$connection$1] */
    public PhotoEditorServiceManager(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f12238a = context;
        Logger.f13199a.getClass();
        this.f12239b = Logger.Companion.m6513b("PhotoEditorServiceManager");
        this.f12240c = new Handler(Looper.getMainLooper());
        this.f12243f = "com.samsung.android.app.smartcapture.fileprovider";
        this.f12244g = new ServiceConnection() { // from class: com.samsung.android.app.smartcapture.aiassist.sticker.PhotoEditorServiceManager$connection$1
            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                PhotoEditorServiceManager photoEditorServiceManager = this.f12247a;
                photoEditorServiceManager.f12239b.m6514d("PhotoEditor service is connected.", new Object[0]);
                photoEditorServiceManager.f12241d = true;
                photoEditorServiceManager.f12242e = new Messenger(iBinder);
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                PhotoEditorServiceManager photoEditorServiceManager = this.f12247a;
                photoEditorServiceManager.f12239b.m6514d("PhotoEditor service is disconnected.", new Object[0]);
                photoEditorServiceManager.f12241d = false;
                photoEditorServiceManager.f12242e = null;
            }
        };
        this.f12245h = new Messenger(new ClientIncomingHandler(new C0624a0(7, this)));
    }

    /* JADX INFO: renamed from: a */
    public final void m6047a() {
        Object objM20541a;
        LoggerBase loggerBase = this.f12239b;
        if (this.f12241d) {
            try {
                loggerBase.mo6511c("PhotoEditor service binding is unbound.", new Object[0]);
                this.f12238a.unbindService(this.f12244g);
                objM20541a = Unit.f28134a;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                loggerBase.mo6510b("unbindService", thM14262a);
            }
            this.f12241d = false;
        }
    }
}
