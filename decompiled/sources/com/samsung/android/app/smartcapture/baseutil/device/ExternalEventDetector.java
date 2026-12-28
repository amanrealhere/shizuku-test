package com.samsung.android.app.smartcapture.baseutil.device;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.samsung.android.app.smartcapture.baseutil.log.Assert;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.sdk.SsdkUnsupportedException;
import com.samsung.android.sdk.cover.Scover;
import com.samsung.android.sdk.cover.ScoverManager;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ExternalEventDetector {

    /* JADX INFO: renamed from: a */
    public final Context f12967a;

    /* JADX INFO: renamed from: b */
    public EventListener f12968b;

    /* JADX INFO: renamed from: c */
    public ScoverManager f12969c;

    /* JADX INFO: renamed from: d */
    public final ScoverManager.StateListener f12970d = new ScoverManager.StateListener() { // from class: com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector.1
        @Override // com.samsung.android.sdk.cover.ScoverManager.StateListener
        public final void onCoverStateChanged(ScoverState scoverState) {
            EventListener eventListener = ExternalEventDetector.this.f12968b;
            if (eventListener != null) {
                eventListener.onCoverStateChanged(scoverState);
            }
        }
    };

    /* JADX INFO: renamed from: e */
    public final PhoneStateListener f12971e = new PhoneStateListener() { // from class: com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector.2
        @Override // android.telephony.PhoneStateListener
        public final void onCallStateChanged(int i11, String str) {
            EventListener eventListener = ExternalEventDetector.this.f12968b;
            if (eventListener != null) {
                eventListener.mo5608e(i11);
            }
        }
    };

    /* JADX INFO: renamed from: f */
    public final ContentObserver f12972f = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector.3
        @Override // android.database.ContentObserver
        public final void onChange(boolean z9) {
            super.onChange(z9);
            ExternalEventDetector externalEventDetector = ExternalEventDetector.this;
            boolean zM6323k0 = DeviceUtils.m6323k0(externalEventDetector.f12967a);
            EventListener eventListener = externalEventDetector.f12968b;
            if (eventListener != null) {
                eventListener.mo5610j(zM6323k0);
            }
        }
    };

    public interface EventListener {
        /* JADX INFO: renamed from: e */
        void mo5608e(int i11);

        /* JADX INFO: renamed from: j */
        void mo5610j(boolean z9);

        void onCoverStateChanged(ScoverState scoverState);
    }

    public ExternalEventDetector(Context context) {
        this.f12967a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final void m6363a(EventListener eventListener) {
        Context context = this.f12967a;
        ((TelephonyManager) context.getSystemService(EternalContract.DEVICE_TYPE_PHONE)).listen(this.f12971e, 32);
        try {
            new Scover().initialize(context);
            ScoverManager scoverManager = new ScoverManager(context);
            this.f12969c = scoverManager;
            scoverManager.registerListener(this.f12970d);
        } catch (SsdkUnsupportedException e2) {
            Log.m6502b("ExternalEventDetector", "initCoverManager : e=" + e2);
        } catch (IllegalArgumentException e11) {
            Log.m6502b("ExternalEventDetector", "initCoverManager : e=" + e11);
        }
        context.getContentResolver().registerContentObserver(Settings.System.getUriFor("any_screen_running"), true, this.f12972f);
        Assert.m6494b("Now supports just one listener", this.f12968b == null);
        this.f12968b = eventListener;
    }

    /* JADX INFO: renamed from: b */
    public final void m6364b(EventListener eventListener) {
        Assert.m6494b(null, Objects.equals(this.f12968b, eventListener));
        this.f12968b = null;
        Context context = this.f12967a;
        PhoneStateListener phoneStateListener = this.f12971e;
        if (phoneStateListener != null) {
            ((TelephonyManager) context.getSystemService(EternalContract.DEVICE_TYPE_PHONE)).listen(phoneStateListener, 0);
        }
        ScoverManager scoverManager = this.f12969c;
        if (scoverManager != null) {
            scoverManager.unregisterListener(this.f12970d);
        }
        context.getContentResolver().unregisterContentObserver(this.f12972f);
    }
}
