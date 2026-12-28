package hm;

import android.graphics.Bitmap;
import com.samsung.android.vexfwk.sdk.bokeheffect.VexFwkPortraitBokehEffect;
import java.util.function.Supplier;

/* JADX INFO: renamed from: hm.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5428a implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25127a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VexFwkPortraitBokehEffect f25128b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bitmap f25129c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ VexFwkPortraitBokehEffect.BokehEffect f25130d;

    public /* synthetic */ C5428a(VexFwkPortraitBokehEffect vexFwkPortraitBokehEffect, Bitmap bitmap, VexFwkPortraitBokehEffect.BokehEffect bokehEffect, int i11) {
        this.f25127a = i11;
        this.f25128b = vexFwkPortraitBokehEffect;
        this.f25129c = bitmap;
        this.f25130d = bokehEffect;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f25127a) {
            case 0:
                return VexFwkPortraitBokehEffect.applyEffect$lambda$2(this.f25128b, this.f25129c, this.f25130d);
            default:
                return VexFwkPortraitBokehEffect.applyEffectWithSegMapOutput$lambda$5(this.f25128b, this.f25129c, this.f25130d);
        }
    }
}
