package com.samsung.android.app.smartcapture.baseutil.monitor;

import kotlin.Metadata;
import my.C7414b;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.monitor.HardwareMonitor", m18691f = "HardwareMonitor.kt", m18692l = {109}, m18693m = "checkTimeouts", m18694v = 1)
final class HardwareMonitor$checkTimeouts$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ HardwareMonitor f13251H;

    /* JADX INFO: renamed from: L */
    public int f13252L;

    /* JADX INFO: renamed from: e */
    public long f13253e;

    /* JADX INFO: renamed from: f */
    public C7414b f13254f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f13255s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HardwareMonitor$checkTimeouts$1(HardwareMonitor hardwareMonitor, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f13251H = hardwareMonitor;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f13255s = obj;
        this.f13252L |= Integer.MIN_VALUE;
        return HardwareMonitor.m6537a(this.f13251H, this);
    }
}
