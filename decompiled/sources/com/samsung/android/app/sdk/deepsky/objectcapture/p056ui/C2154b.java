package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.ui.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2154b implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9907a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ObjectCaptureDrawHelperImpl f9908b;

    public /* synthetic */ C2154b(ObjectCaptureDrawHelperImpl objectCaptureDrawHelperImpl, int i11) {
        this.f9907a = i11;
        this.f9908b = objectCaptureDrawHelperImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f9907a;
        ObjectCaptureDrawHelperImpl objectCaptureDrawHelperImpl = this.f9908b;
        switch (i11) {
            case 0:
                return ObjectCaptureDrawHelperImpl.prepareToolbarActionManager$lambda$13(objectCaptureDrawHelperImpl);
            default:
                return objectCaptureDrawHelperImpl.sourceUriForC2pa;
        }
    }
}
