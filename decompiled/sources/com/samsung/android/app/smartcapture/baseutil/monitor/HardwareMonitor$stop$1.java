package com.samsung.android.app.smartcapture.baseutil.monitor;

import kotlin.Metadata;
import my.C7414b;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.monitor.HardwareMonitor", m18691f = "HardwareMonitor.kt", m18692l = {109}, m18693m = "stop", m18694v = 1)
final class HardwareMonitor$stop$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ HardwareMonitor f13267H;

    /* JADX INFO: renamed from: L */
    public int f13268L;

    /* JADX INFO: renamed from: e */
    public int f13269e;

    /* JADX INFO: renamed from: f */
    public C7414b f13270f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f13271s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HardwareMonitor$stop$1(HardwareMonitor hardwareMonitor, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f13267H = hardwareMonitor;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f13271s = obj;
        this.f13268L |= Integer.MIN_VALUE;
        return this.f13267H.m6540d(0, this);
    }
}
