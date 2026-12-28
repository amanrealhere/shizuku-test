package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.base.tasks.OnCompleteListener;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.tasks.TaskCompletionSource;
import com.samsung.android.sdk.scs.p071ai.language.service.SpacServiceRunnable;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.g */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3000g implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18366a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18367b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18368c;

    public /* synthetic */ C3000g(int i11, Object obj, Object obj2) {
        this.f18366a = i11;
        this.f18367b = obj;
        this.f18368c = obj2;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f18366a) {
            case 0:
                SpacClient.lambda$map$5((TaskCompletionSource) this.f18367b, (SpacClient.ResultMapper) this.f18368c, task);
                break;
            default:
                ((SpacClient) this.f18367b).lambda$submit$4((SpacServiceRunnable) this.f18368c, task);
                break;
        }
    }
}
