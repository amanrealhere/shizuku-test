package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionAllowedTools;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionTool;
import java.util.function.Consumer;
import p610zc.C13109m;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.n */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3007n implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18383a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13109m f18384b;

    public /* synthetic */ C3007n(C13109m c13109m, int i11) {
        this.f18383a = i11;
        this.f18384b = c13109m;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = this.f18383a;
        C13109m c13109m = this.f18384b;
        switch (i11) {
            case 0:
                SpacRequestSerializer.lambda$serializeTypedToolChoice$38(c13109m, (ChatCompletionAllowedTools.Tool) obj);
                break;
            default:
                SpacRequestSerializer.lambda$serialize$9(c13109m, (ChatCompletionTool) obj);
                break;
        }
    }
}
