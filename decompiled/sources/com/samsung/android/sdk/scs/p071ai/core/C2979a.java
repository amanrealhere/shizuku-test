package com.samsung.android.sdk.scs.p071ai.core;

import com.samsung.android.sdk.scs.base.tasks.OnCompleteListener;
import com.samsung.android.sdk.scs.base.tasks.Task;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.core.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2979a implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18337a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GenericInference f18338b;

    public /* synthetic */ C2979a(GenericInference genericInference, int i11) {
        this.f18337a = i11;
        this.f18338b = genericInference;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i11 = this.f18337a;
        GenericInference genericInference = this.f18338b;
        switch (i11) {
            case 0:
                genericInference.lambda$inference$0(task);
                break;
            default:
                genericInference.lambda$getFeature$1(task);
                break;
        }
    }
}
