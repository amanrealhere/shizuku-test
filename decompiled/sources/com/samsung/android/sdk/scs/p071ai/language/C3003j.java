package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.j */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3003j implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18372a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18373b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18374c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f18375d;

    public /* synthetic */ C3003j(Object obj, Object obj2, Object obj3, int i11) {
        this.f18372a = i11;
        this.f18373b = obj;
        this.f18374c = obj2;
        this.f18375d = obj3;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18372a) {
            case 0:
                SpacClient.lambda$createStreamingChat$2((AtomicReference) this.f18373b, (SpacStreamingTaskImpl) this.f18374c, (AtomicLong) this.f18375d, (Task) obj);
                break;
            case 1:
                ((Configuration) this.f18373b).lambda$getModelInfo$0((AppInfo) this.f18374c, (Map) this.f18375d, (LlmServiceObserver2) obj);
                break;
            default:
                ((SmartReplyer) this.f18373b).lambda$identifyLanguage$2((AppInfo) this.f18374c, (String) this.f18375d, (LlmServiceObserver2) obj);
                break;
        }
    }
}
