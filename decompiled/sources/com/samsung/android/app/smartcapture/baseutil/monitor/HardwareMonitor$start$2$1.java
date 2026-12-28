package com.samsung.android.app.smartcapture.baseutil.monitor;

import android.os.Debug;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.telemetry.HardwareInfoTelemetryData;
import com.samsung.android.app.smartcapture.baseutil.telemetry.TelemetryRepository;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12172v;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.monitor.HardwareMonitor$start$2$1", m18691f = "HardwareMonitor.kt", m18692l = {45}, m18693m = "invokeSuspend", m18694v = 1)
final class HardwareMonitor$start$2$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f13262e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f13263f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f13264s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HardwareMonitor$start$2$1(int i11, Continuation continuation) {
        super(2, continuation);
        this.f13264s = i11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        HardwareMonitor$start$2$1 hardwareMonitor$start$2$1 = new HardwareMonitor$start$2$1(this.f13264s, continuation);
        hardwareMonitor$start$2$1.f13263f = obj;
        return hardwareMonitor$start$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HardwareMonitor$start$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Integer numM21695p;
        CoroutineScope coroutineScope = (CoroutineScope) this.f13263f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f13262e;
        if (i11 != 0 && i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        while (AbstractC0878d0.m2384z(coroutineScope)) {
            HardwareMonitor.f13242a.getClass();
            HashMap map = DeviceUtils.f12964a;
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            String strValueOf = String.valueOf(this.f13264s);
            String memoryStat = memoryInfo.getMemoryStat("summary.java-heap");
            HardwareInfoTelemetryData hardwareInfoTelemetryData = new HardwareInfoTelemetryData(strValueOf, (memoryStat == null || (numM21695p = AbstractC12172v.m21695p(memoryStat)) == null) ? 0 : numM21695p.intValue(), memoryInfo.nativePss, memoryInfo.getTotalPss(), DeviceUtils.m6276A().floatValue());
            TelemetryRepository.f13428a.getClass();
            TelemetryRepository.m6702a(hardwareInfoTelemetryData);
            HardwareMonitor.f13243b.mo6511c(hardwareInfoTelemetryData.toString(), new Object[0]);
            this.f13263f = coroutineScope;
            this.f13262e = 1;
            if (AbstractC0878d0.m2373o(1000L, this) == enumC9174a) {
                return enumC9174a;
            }
        }
        return Unit.f28134a;
    }
}
