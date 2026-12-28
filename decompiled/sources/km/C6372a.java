package km;

import android.view.Surface;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.frcrunner.VexFwkFrcRunner;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: km.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6372a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28089a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f28090b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f28091c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Surface f28092d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f28093e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f28094f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ float f28095s;

    public /* synthetic */ C6372a(int i11, int i12, Surface surface, int i13, int i14, float f11, int i15) {
        this.f28089a = i15;
        this.f28090b = i11;
        this.f28091c = i12;
        this.f28092d = surface;
        this.f28093e = i13;
        this.f28094f = i14;
        this.f28095s = f11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f28089a) {
            case 0:
                return VexFwkFrcRunner.configure$lambda$3(this.f28090b, this.f28091c, this.f28092d, this.f28093e, this.f28094f, this.f28095s, (VexFwkFrcRunner) obj);
            default:
                return VexFwkFrcRunner.configure$lambda$3$lambda$2(this.f28090b, this.f28091c, this.f28092d, this.f28093e, this.f28094f, this.f28095s, (VexFwkSessionConfigRequest.Builder) obj);
        }
    }
}
