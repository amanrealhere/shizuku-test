package com.samsung.android.aicraft.support;

import android.graphics.Bitmap;
import android.os.Bundle;
import java.util.function.BiConsumer;

/* JADX INFO: renamed from: com.samsung.android.aicraft.support.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2067a implements BiConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8362a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f8363b;

    public /* synthetic */ C2067a(int i11, Bundle bundle) {
        this.f8362a = i11;
        this.f8363b = bundle;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        String str = (String) obj;
        switch (this.f8362a) {
            case 0:
                this.f8363b.putString(str, (String) obj2);
                break;
            default:
                this.f8363b.putParcelable(str, (Bitmap) obj2);
                break;
        }
    }
}
