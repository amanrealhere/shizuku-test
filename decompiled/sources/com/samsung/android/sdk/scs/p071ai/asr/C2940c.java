package com.samsung.android.sdk.scs.p071ai.asr;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.sdk.scs.p071ai.asr_6_0.Environment;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2940c implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18286a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Uri f18287b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18288c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f18289d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Bundle f18290e;

    public /* synthetic */ C2940c(Uri uri, String str, String str2, Bundle bundle, int i11) {
        this.f18286a = i11;
        this.f18287b = uri;
        this.f18288c = str;
        this.f18289d = str2;
        this.f18290e = bundle;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f18286a) {
            case 0:
                return Environment.lambda$callContentProvider$27(this.f18287b, this.f18288c, this.f18289d, this.f18290e, (ContentResolver) obj);
            default:
                return Environment.lambda$callContentProvider$21(this.f18287b, this.f18288c, this.f18289d, this.f18290e, (ContentResolver) obj);
        }
    }
}
