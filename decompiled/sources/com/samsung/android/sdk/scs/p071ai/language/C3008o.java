package com.samsung.android.sdk.scs.p071ai.language;

import com.google.gson.JsonElement;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionContentPart;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.ImageData;
import java.util.function.Consumer;
import p610zc.C13109m;
import p610zc.C13113q;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.o */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3008o implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18385a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ JsonElement f18386b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SpacRequestSerializer.AttachmentCollector f18387c;

    public /* synthetic */ C3008o(JsonElement jsonElement, SpacRequestSerializer.AttachmentCollector attachmentCollector, int i11) {
        this.f18385a = i11;
        this.f18386b = jsonElement;
        this.f18387c = attachmentCollector;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18385a) {
            case 0:
                SpacRequestSerializer.lambda$serialize$15((C13109m) this.f18386b, this.f18387c, (ImageData) obj);
                break;
            case 1:
                SpacRequestSerializer.lambda$serializeTypedMessage$27((C13109m) this.f18386b, this.f18387c, (ChatCompletionContentPart) obj);
                break;
            default:
                SpacRequestSerializer.lambda$serialize$16((C13113q) this.f18386b, this.f18387c, (ImageData) obj);
                break;
        }
    }
}
