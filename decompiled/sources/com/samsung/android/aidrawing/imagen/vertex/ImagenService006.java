package com.samsung.android.aidrawing.imagen.vertex;

import android.content.Context;
import com.samsung.android.aidrawing.application.DrawingActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p550xe.C12018a;
import p578y9.AbstractC12652tf;
import p619zr.C13177c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/vertex/ImagenService006;", "Lcom/samsung/android/aidrawing/imagen/vertex/AbsImagenService;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ImagenService006 extends AbsImagenService {

    /* JADX INFO: renamed from: b */
    public final Context f9370b;

    /* JADX INFO: renamed from: c */
    public final C13177c f9371c;

    /* JADX INFO: renamed from: d */
    public final String f9372d;

    /* JADX INFO: renamed from: e */
    public final String f9373e;

    public ImagenService006(DrawingActivity context) {
        AbstractC6405j.m14278f(context, "context");
        this.f9370b = context;
        this.f9371c = AbstractC12652tf.m22174a(new C12018a(this, 0));
        this.f9372d = "/v1/projects/gen-lang-test1/locations/us-central1/publishers/google/models/imagegeneration@006:predict";
        this.f9373e = "006";
    }
}
