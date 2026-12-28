package com.samsung.android.vexfwk.sdk.docscan;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3230a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18680a;

    public /* synthetic */ C3230a(int i11) {
        this.f18680a = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zIsAvailable_delegate$lambda$12;
        switch (this.f18680a) {
            case 0:
                zIsAvailable_delegate$lambda$12 = VexFwkDocDetector.isAvailable_delegate$lambda$12();
                break;
            case 1:
                return VexFwkDocDetector.supportedOperationTypes_delegate$lambda$14();
            case 2:
                zIsAvailable_delegate$lambda$12 = VexFwkDocEdgeSnap.isAvailable_delegate$lambda$0();
                break;
            case 3:
                return VexFwkDocRefiner.supportedModes_delegate$lambda$29();
            default:
                return VexFwkDocRefiner.supportedTasks_delegate$lambda$32();
        }
        return Boolean.valueOf(zIsAvailable_delegate$lambda$12);
    }
}
