package com.samsung.android.app.smartcapture.screenshot;

import android.os.Handler;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.fragment.ServiceFragment;
import mh.RunnableC7272e;
import p615zj.ViewOnLongClickListenerC13143b;
import tj.ViewOnClickListenerC9802g;

/* JADX INFO: loaded from: classes.dex */
public class ServiceFragmentForScreenWrite extends ScrollCaptureBaseServiceFragment {

    /* JADX INFO: renamed from: j */
    public MainUiViewForScreenWrite f14829j;

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureBaseServiceFragment, com.samsung.android.app.smartcapture.screenshot.fragment.ServiceFragment
    /* JADX INFO: renamed from: d */
    public final void mo7344d() {
        Log.m6502b("ServiceFragmentForScreenWrite", "onDestroy : id=" + this.f14896d);
        m7370h();
        super.mo7344d();
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureBaseServiceFragment
    /* JADX INFO: renamed from: i */
    public final ScrollCaptureAbstractMainUiView mo7345i() {
        return this.f14829j;
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureBaseServiceFragment
    /* JADX INFO: renamed from: j */
    public final void mo7346j() {
        Log.m6501a("ServiceFragmentForScreenWrite", "onCreate : id=" + this.f14896d);
        this.f14897e = ServiceFragment.State.ACTIVE;
        MainUiViewForScreenWrite mainUiViewForScreenWrite = new MainUiViewForScreenWrite(this.f14893a, this, this.f14899g);
        mainUiViewForScreenWrite.f14711L2 = null;
        mainUiViewForScreenWrite.f14712M2 = false;
        mainUiViewForScreenWrite.f14713N2 = new ViewOnClickListenerC9802g(mainUiViewForScreenWrite, 0);
        mainUiViewForScreenWrite.f14714O2 = new ViewOnLongClickListenerC13143b(2, mainUiViewForScreenWrite);
        this.f14829j = mainUiViewForScreenWrite;
        new Handler().post(new RunnableC7272e(24, this));
    }
}
