package com.samsung.android.vexfwk.sdk.docscan;

import androidx.core.util.Supplier;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.g */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3236g implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18697a;

    public /* synthetic */ C3236g(int i11) {
        this.f18697a = i11;
    }

    @Override // androidx.core.util.Supplier
    public final Object get() {
        switch (this.f18697a) {
            case 0:
                return VexFwkDocEdgeSnap.C32271.AnonymousClass2.invokeSuspend$lambda$1();
            case 1:
                return VexFwkDocEdgeSnap.C32281.AnonymousClass2.invokeSuspend$lambda$1();
            case 2:
                return VexFwkDocDetector.supportedOperationTypes_delegate$lambda$14$lambda$13();
            case 3:
                return VexFwkDocDewarper.dewarpDocumentImpl$lambda$13$lambda$8$lambda$7$lambda$6();
            case 4:
                return VexFwkDocRefiner.supportedModes_delegate$lambda$29$lambda$28();
            case 5:
                return VexFwkDocRefiner.supportedTasks_delegate$lambda$32$lambda$31();
            default:
                return VexFwkDocRefiner.Companion.capabilities$lambda$1$lambda$0();
        }
    }
}
