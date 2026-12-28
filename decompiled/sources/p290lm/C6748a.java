package p290lm;

import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.imageeffect.VexFwkImageEffectProcessor;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkImageObjectRemover;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkVideoObjectRemover;
import java.util.function.Supplier;

/* JADX INFO: renamed from: lm.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6748a implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29362a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f29363b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f29364c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f29365d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f29366e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f29367f;

    public /* synthetic */ C6748a(Object obj, VexFwkImageEffectProcessor.SegMask segMask, VexFwkImageEffectProcessor vexFwkImageEffectProcessor, VexFwkImageEffectProcessor.ImageEffect imageEffect, boolean z9) {
        this.f29362a = 0;
        this.f29364c = obj;
        this.f29365d = segMask;
        this.f29366e = vexFwkImageEffectProcessor;
        this.f29367f = imageEffect;
        this.f29363b = z9;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f29362a) {
            case 0:
                return VexFwkImageEffectProcessor.applyEffectImpl$lambda$9(this.f29364c, (VexFwkImageEffectProcessor.SegMask) this.f29365d, (VexFwkImageEffectProcessor) this.f29366e, (VexFwkImageEffectProcessor.ImageEffect) this.f29367f, this.f29363b);
            case 1:
                return VexFwkImageObjectRemover.removeObject$lambda$10(this.f29363b, (VexFwkImageObjectRemover.ObjectMask) this.f29364c, (String) this.f29365d, (String) this.f29366e, (VexFwkImageObjectRemover) this.f29367f);
            default:
                return VexFwkVideoObjectRemover.removeObject$lambda$9(this.f29363b, (VexFwkVideoObjectRemover.ObjectMask) this.f29364c, (String) this.f29365d, (String) this.f29366e, (VexFwkVideoObjectRemover) this.f29367f);
        }
    }

    public /* synthetic */ C6748a(boolean z9, Object obj, String str, String str2, VexFwkSdkBase vexFwkSdkBase, int i11) {
        this.f29362a = i11;
        this.f29363b = z9;
        this.f29364c = obj;
        this.f29365d = str;
        this.f29366e = str2;
        this.f29367f = vexFwkSdkBase;
    }
}
