package com.samsung.android.sdk.scs.p071ai.language;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2999f implements SpacClient.ResultMapper {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18365a;

    public /* synthetic */ C2999f(int i11) {
        this.f18365a = i11;
    }

    @Override // com.samsung.android.sdk.scs.ai.language.SpacClient.ResultMapper
    public final Object map(SpacResult spacResult) {
        switch (this.f18365a) {
            case 0:
                return SpacResponseParser.images(spacResult);
            default:
                return SpacResponseParser.chat(spacResult);
        }
    }
}
