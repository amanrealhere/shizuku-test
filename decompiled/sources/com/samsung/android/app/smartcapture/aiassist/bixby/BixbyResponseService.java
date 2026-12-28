package com.samsung.android.app.smartcapture.aiassist.bixby;

import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/bixby/BixbyResponseService;", "Landroid/app/Service;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BixbyResponseService extends Service {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f10207a;

    /* JADX INFO: renamed from: b */
    public WeakReference f10208b;

    /* JADX INFO: renamed from: c */
    public WeakReference f10209c;

    /* JADX INFO: renamed from: d */
    public final Messenger f10210d;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/bixby/BixbyResponseService$Companion;", "", "<init>", "()V", "TAG", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public BixbyResponseService() {
        Logger.f13199a.getClass();
        this.f10207a = Logger.Companion.m6513b("BixbyResponseService");
        final Looper mainLooper = Looper.getMainLooper();
        this.f10210d = new Messenger(new Handler(mainLooper) { // from class: com.samsung.android.app.smartcapture.aiassist.bixby.BixbyResponseService$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message msg) throws RemoteException {
                Messenger messenger;
                Messenger messenger2;
                BixbyResponseService bixbyResponseService = this.f10211a;
                LoggerBase loggerBase = bixbyResponseService.f10207a;
                AbstractC6405j.m14278f(msg, "msg");
                int i11 = msg.what;
                if (i11 == 1) {
                    loggerBase.m6514d("BixbyResponseService", "MSG_SMARTSELECT_SET_RESPONSE");
                    bixbyResponseService.f10208b = new WeakReference(msg.replyTo);
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 7;
                    Object obj = msg.obj;
                    AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type android.os.Bundle");
                    Serializable serializable = ((Bundle) obj).getSerializable(ActionHandler.PARAMS, HashMap.class);
                    AbstractC6405j.m14276d(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.collections.List<kotlin.String>>");
                    List list = (List) ((HashMap) serializable).get(ScpmApiContract.Key.PACKAGE_NAME);
                    messageObtain.obj = list != null ? (String) list.get(0) : null;
                    WeakReference weakReference = bixbyResponseService.f10209c;
                    if (weakReference == null || (messenger = (Messenger) weakReference.get()) == null) {
                        return;
                    }
                    messenger.send(messageObtain);
                    return;
                }
                if (i11 != 4) {
                    if (i11 == 5) {
                        loggerBase.m6514d("BixbyResponseService", "MSG_SMARTSELECT_CONNECT");
                        bixbyResponseService.f10209c = new WeakReference(msg.replyTo);
                        return;
                    } else {
                        if (i11 != 6) {
                            return;
                        }
                        loggerBase.m6514d("BixbyResponseService", "MSG_SMARTSELECT_DISCONNECT");
                        bixbyResponseService.f10209c = null;
                        return;
                    }
                }
                loggerBase.m6514d("BixbyResponseService", "MSG_SMARTSELECT_SET_URI");
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 3;
                Object obj2 = msg.obj;
                messageObtain2.obj = obj2 != null ? (Uri) obj2 : null;
                WeakReference weakReference2 = bixbyResponseService.f10208b;
                if (weakReference2 == null || (messenger2 = (Messenger) weakReference2.get()) == null) {
                    return;
                }
                messenger2.send(messageObtain2);
            }
        });
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        this.f10207a.m6514d("BixbyResponseService", "BixbyResponseService onBind");
        return this.f10210d.getBinder();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f10207a.m6514d("BixbyResponseService", "BixbyResponseService onDestroy");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.f10207a.m6514d("BixbyResponseService", "BixbyResponseService onUnbind");
        return super.onUnbind(intent);
    }
}
