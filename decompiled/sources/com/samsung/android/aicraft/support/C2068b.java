package com.samsung.android.aicraft.support;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.imagetranslation.inpainting.InpainterHelper;
import com.samsung.android.imagetranslation.inpainting.InpainterParam;
import java.util.function.BiConsumer;

/* JADX INFO: renamed from: com.samsung.android.aicraft.support.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2068b implements BiConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8364a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8365b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8366c;

    public /* synthetic */ C2068b(int i11, Object obj, Object obj2) {
        this.f8364a = i11;
        this.f8365b = obj;
        this.f8366c = obj2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f8364a) {
            case 0:
                ((IntelligentAnalyticsHelper) this.f8365b).lambda$buildBundle$0((Bundle) this.f8366c, (String) obj, (Uri) obj2);
                break;
            case 1:
                ((IntelligentAnalyticsHelper) this.f8365b).lambda$buildBundle$1((Bundle) this.f8366c, (String) obj, (Uri) obj2);
                break;
            default:
                ((InpainterHelper) this.f8365b).lambda$getInpaintedFrame$0((InpainterParam) this.f8366c, (Bitmap) obj, (Throwable) obj2);
                break;
        }
    }
}
