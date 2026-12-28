package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import java.time.LocalTime;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import lu.InterfaceC6856e;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p613zg.C13137e;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2283b implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10983a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BasicCapsuleCreator f10984b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC6856e f10985c;

    public /* synthetic */ C2283b(BasicCapsuleCreator basicCapsuleCreator, C2284c c2284c) {
        this.f10983a = 1;
        this.f10984b = basicCapsuleCreator;
        this.f10985c = c2284c;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f10983a;
        Unit unit = Unit.f28134a;
        BasicCapsuleCreator basicCapsuleCreator = this.f10984b;
        InterfaceC6856e interfaceC6856e = this.f10985c;
        switch (i11) {
            case 0:
                LocalTime localTime = BasicCapsuleCreator.f10918l;
                C6237f c6237f = AbstractC0899k0.f3948a;
                AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new BasicCapsuleCreator$getCustomActionCapsule$1$1$1((C2284c) interfaceC6856e, basicCapsuleCreator, null), 3);
                break;
            case 1:
                LocalTime localTime2 = BasicCapsuleCreator.f10918l;
                C6237f c6237f2 = AbstractC0899k0.f3948a;
                AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new BasicCapsuleCreator$getCustomActionCapsule$1$2$1((C2284c) interfaceC6856e, basicCapsuleCreator, null), 3);
                break;
            default:
                LocalTime localTime3 = BasicCapsuleCreator.f10918l;
                C6237f c6237f3 = AbstractC0899k0.f3948a;
                AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new BasicCapsuleCreator$getInstagramActionCapsule$capsules$1$1$1$1((C13137e) interfaceC6856e, basicCapsuleCreator, null), 3);
                break;
        }
        return unit;
    }

    public /* synthetic */ C2283b(InterfaceC6856e interfaceC6856e, BasicCapsuleCreator basicCapsuleCreator, int i11) {
        this.f10983a = i11;
        this.f10985c = interfaceC6856e;
        this.f10984b = basicCapsuleCreator;
    }
}
