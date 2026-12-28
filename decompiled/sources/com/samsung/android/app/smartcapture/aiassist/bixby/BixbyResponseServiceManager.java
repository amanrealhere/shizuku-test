package com.samsung.android.app.smartcapture.aiassist.bixby;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/bixby/BixbyResponseServiceManager;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BixbyResponseServiceManager {

    /* JADX INFO: renamed from: a */
    public final Context f10212a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f10213b;

    /* JADX INFO: renamed from: c */
    public final Messenger f10214c;

    /* JADX INFO: renamed from: d */
    public Messenger f10215d;

    /* JADX INFO: renamed from: e */
    public Bitmap f10216e;

    /* JADX INFO: renamed from: f */
    public final BixbyResponseServiceManager$bixbyResponseServiceConnection$1 f10217f;

    /* JADX WARN: Type inference failed for: r2v6, types: [com.samsung.android.app.smartcapture.aiassist.bixby.BixbyResponseServiceManager$bixbyResponseServiceConnection$1] */
    public BixbyResponseServiceManager(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f10212a = context;
        Logger.f13199a.getClass();
        this.f10213b = Logger.Companion.m6513b("BixbyResponseServiceManager");
        final Looper mainLooper = Looper.getMainLooper();
        this.f10214c = new Messenger(new Handler(mainLooper) { // from class: com.samsung.android.app.smartcapture.aiassist.bixby.BixbyResponseServiceManager$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message msg) throws RemoteException {
                AbstractC6405j.m14278f(msg, "msg");
                if (msg.what == 7) {
                    Object obj = msg.obj;
                    AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj;
                    BixbyResponseServiceManager bixbyResponseServiceManager = this.f10219a;
                    LoggerBase loggerBase = bixbyResponseServiceManager.f10213b;
                    Message messageObtain = Message.obtain((Handler) null, 4);
                    Bitmap bitmap = bixbyResponseServiceManager.f10216e;
                    if (bitmap == null) {
                        loggerBase.mo6511c("Screenshot is null", new Object[0]);
                        return;
                    }
                    CommonUtil commonUtil = CommonUtil.f12429a;
                    RectF rectF = CropBoundaryHolder.f11650c.m5889a().f11653b;
                    commonUtil.getClass();
                    Bitmap bitmapM6082c = CommonUtil.m6082c(bitmap, rectF);
                    if (bitmapM6082c != null) {
                        CommonUtil.m6086g(commonUtil, bixbyResponseServiceManager.f10212a, bitmapM6082c, new C3058g(bixbyResponseServiceManager, str, messageObtain, 7));
                        return;
                    }
                    loggerBase.mo6511c("Skip Add image to note because of null bitmap.", new Object[0]);
                    messageObtain.obj = null;
                    Messenger messenger = bixbyResponseServiceManager.f10215d;
                    if (messenger != null) {
                        messenger.send(messageObtain);
                    }
                }
            }
        });
        this.f10217f = new ServiceConnection() { // from class: com.samsung.android.app.smartcapture.aiassist.bixby.BixbyResponseServiceManager$bixbyResponseServiceConnection$1
            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
                BixbyResponseServiceManager bixbyResponseServiceManager = this.f10218a;
                bixbyResponseServiceManager.f10213b.m6514d("bixbyResponseService connected", new Object[0]);
                bixbyResponseServiceManager.f10215d = new Messenger(iBinder);
                Message messageObtain = Message.obtain((Handler) null, 5);
                messageObtain.replyTo = bixbyResponseServiceManager.f10214c;
                Messenger messenger = bixbyResponseServiceManager.f10215d;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) throws RemoteException {
                BixbyResponseServiceManager bixbyResponseServiceManager = this.f10218a;
                bixbyResponseServiceManager.f10213b.m6514d("bixbyResponseService disconnected", new Object[0]);
                Message messageObtain = Message.obtain((Handler) null, 6);
                Messenger messenger = bixbyResponseServiceManager.f10215d;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final void m5540a(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        aiAssistSmartSelectActivity.semBindServiceAsUser(new Intent(aiAssistSmartSelectActivity, (Class<?>) BixbyResponseService.class), this.f10217f, 1, SepWrapper.UserHandle.m6673b(DeviceUtils.m6330o(this.f10212a)));
    }
}
