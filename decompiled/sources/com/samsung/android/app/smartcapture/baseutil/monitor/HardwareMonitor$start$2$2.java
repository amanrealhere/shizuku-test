package com.samsung.android.app.smartcapture.baseutil.monitor;

import com.samsung.android.ocr.MOCRLang;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.monitor.HardwareMonitor$start$2$2", m18691f = "HardwareMonitor.kt", m18692l = {MOCRLang.CYRILLIC, 51}, m18693m = "invokeSuspend", m18694v = 1)
final class HardwareMonitor$start$2$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f13265e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f13266f;

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        HardwareMonitor$start$2$2 hardwareMonitor$start$2$2 = new HardwareMonitor$start$2$2(2, continuation);
        hardwareMonitor$start$2$2.f13266f = obj;
        return hardwareMonitor$start$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HardwareMonitor$start$2$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x003d -> B:11:0x0020). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f13266f
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r7.f13265e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L1d
            if (r2 == r4) goto L19
            if (r2 != r3) goto L11
            goto L1d
        L11:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L19:
            p522w9.AbstractC11267qe.m20542b(r8)
            goto L33
        L1d:
            p522w9.AbstractC11267qe.m20542b(r8)
        L20:
            boolean r8 = p021ay.AbstractC0878d0.m2384z(r0)
            if (r8 == 0) goto L40
            r7.f13266f = r0
            r7.f13265e = r4
            r5 = 4000(0xfa0, double:1.9763E-320)
            java.lang.Object r8 = p021ay.AbstractC0878d0.m2373o(r5, r7)
            if (r8 != r1) goto L33
            goto L3f
        L33:
            com.samsung.android.app.smartcapture.baseutil.monitor.HardwareMonitor r8 = com.samsung.android.app.smartcapture.baseutil.monitor.HardwareMonitor.f13242a
            r7.f13266f = r0
            r7.f13265e = r3
            java.lang.Object r8 = com.samsung.android.app.smartcapture.baseutil.monitor.HardwareMonitor.m6537a(r8, r7)
            if (r8 != r1) goto L20
        L3f:
            return r1
        L40:
            kotlin.Unit r7 = kotlin.Unit.f28134a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.app.smartcapture.baseutil.monitor.HardwareMonitor$start$2$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
