package com.samsung.android.app.smartcapture.screenrecorder.partial;

import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import cy.C3583d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController$show$1", m18691f = "PartialRecordingController.kt", m18692l = {387, 392, 392, 392}, m18693m = "invokeSuspend", m18694v = 1)
final class PartialRecordingController$show$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public Throwable f14021e;

    /* JADX INFO: renamed from: f */
    public int f14022f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ PartialRecordingController f14023s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController$show$1$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController$show$1$1", m18691f = "PartialRecordingController.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C23961 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PartialRecordingController f14024e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23961(PartialRecordingController partialRecordingController, Continuation continuation) {
            super(2, continuation);
            this.f14024e = partialRecordingController;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return new C23961(this.f14024e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C23961 c23961 = (C23961) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c23961.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            this.f14024e.m7053b().setVisibility(0);
            SmartCaptureSamsungAnalyticsUtils.m6200f("371");
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartialRecordingController$show$1(PartialRecordingController partialRecordingController, Continuation continuation) {
        super(2, continuation);
        this.f14023s = partialRecordingController;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new PartialRecordingController$show$1(this.f14023s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PartialRecordingController$show$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        if (r9 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        if (p021ay.AbstractC0878d0.m2355M(r10, r0, r9) == r1) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController$show$1$1, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController$show$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        String c23961 = "Error in joining extractHero job: ";
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f14022f;
        PartialRecordingController partialRecordingController = this.f14023s;
        try {
            try {
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C0915p1 c0915p1 = partialRecordingController.f14013l;
                    if (c0915p1 != null) {
                        this.f14022f = 1;
                        if (c0915p1.mo2426l(this) != enumC9174a) {
                        }
                    }
                    return enumC9174a;
                }
                if (i11 == 1) {
                    AbstractC11267qe.m20542b(obj);
                } else {
                    if (i11 != 2 && i11 != 3) {
                        if (i11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th2 = this.f14021e;
                        AbstractC11267qe.m20542b(obj);
                        throw th2;
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
                partialRecordingController.f14013l = null;
                C6237f c6237f = AbstractC0899k0.f3948a;
                C3583d c3583d = AbstractC5528m.f25392a;
                c23961 = new C23961(partialRecordingController, null);
                this.f14022f = 2;
                this = AbstractC0878d0.m2355M(c3583d, c23961, this);
            } catch (Exception e2) {
                Log.m7178d("PartialRecordingController", c23961 + e2);
                partialRecordingController.f14013l = null;
                C6237f c6237f2 = AbstractC0899k0.f3948a;
                C3583d c3583d2 = AbstractC5528m.f25392a;
                C23961 c23962 = new C23961(partialRecordingController, null);
                this.f14022f = 3;
            }
        } catch (Throwable th3) {
            partialRecordingController.f14013l = null;
            C6237f c6237f3 = AbstractC0899k0.f3948a;
            C3583d c3583d3 = AbstractC5528m.f25392a;
            C23961 c23963 = new C23961(partialRecordingController, null);
            this.f14021e = th3;
            this.f14022f = 4;
            if (AbstractC0878d0.m2355M(c3583d3, c23963, this) != enumC9174a) {
                throw th3;
            }
        }
    }
}
