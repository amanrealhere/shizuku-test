package com.samsung.android.app.smartcapture.baseutil.monitor;

import kotlin.Metadata;
import my.C7414b;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.monitor.HardwareMonitor", m18691f = "HardwareMonitor.kt", m18692l = {109}, m18693m = "start", m18694v = 1)
final class HardwareMonitor$start$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f13256H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ HardwareMonitor f13257L;

    /* JADX INFO: renamed from: M */
    public int f13258M;

    /* JADX INFO: renamed from: e */
    public int f13259e;

    /* JADX INFO: renamed from: f */
    public long f13260f;

    /* JADX INFO: renamed from: s */
    public C7414b f13261s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HardwareMonitor$start$1(HardwareMonitor hardwareMonitor, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f13257L = hardwareMonitor;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f13256H = obj;
        this.f13258M |= Integer.MIN_VALUE;
        return this.f13257L.m6539c(0, this);
    }
}
