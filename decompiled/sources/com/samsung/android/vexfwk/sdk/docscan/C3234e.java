package com.samsung.android.vexfwk.sdk.docscan;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.vexfwk.docscan.VexFwkDocDewarpModes;
import com.samsung.android.vexfwk.docscan.VexFwkDocRefineModes;
import com.samsung.android.vexfwk.param.VexFwkDocumentCorners;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjRemover;
import java.io.Serializable;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3234e implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18688a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18689b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Serializable f18690c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f18691d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f18692e;

    public /* synthetic */ C3234e(VexFwkDocRefineModes.Companion.EnhancementMode enhancementMode, VexFwkDocRefineModes.Companion.ColorFilterType colorFilterType, Object obj, VexFwkDocRefiner vexFwkDocRefiner) {
        this.f18688a = 1;
        this.f18690c = enhancementMode;
        this.f18691d = colorFilterType;
        this.f18689b = obj;
        this.f18692e = vexFwkDocRefiner;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18688a) {
            case 0:
                return VexFwkDocDewarper.dewarpDocumentImpl$lambda$13(this.f18689b, (VexFwkDocumentCorners) this.f18690c, (VexFwkDocDewarpModes.Companion.DewarpMode) this.f18691d, (VexFwkDocDewarper) this.f18692e);
            case 1:
                return VexFwkDocRefiner.refineDocumentImpl$lambda$10((VexFwkDocRefineModes.Companion.EnhancementMode) this.f18690c, (VexFwkDocRefineModes.Companion.ColorFilterType) this.f18691d, this.f18689b, (VexFwkDocRefiner) this.f18692e);
            default:
                return VexFwkObjRemover.removeObject$lambda$8((Rect) this.f18689b, (int[]) this.f18690c, (VexFwkObjRemover) this.f18691d, (Bitmap) this.f18692e);
        }
    }

    public /* synthetic */ C3234e(Object obj, Object obj2, Object obj3, Object obj4, int i11) {
        this.f18688a = i11;
        this.f18689b = obj;
        this.f18690c = (Serializable) obj2;
        this.f18691d = obj3;
        this.f18692e = obj4;
    }
}
