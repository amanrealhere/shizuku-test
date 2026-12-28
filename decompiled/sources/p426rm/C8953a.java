package p426rm;

import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkObjectRemoverMode;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkImageObjectRemover;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjRemover;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: rm.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8953a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37261a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VexFwkObjectRemoverMode f37262b;

    public /* synthetic */ C8953a(VexFwkObjectRemoverMode vexFwkObjectRemoverMode, int i11) {
        this.f37261a = i11;
        this.f37262b = vexFwkObjectRemoverMode;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f37261a;
        VexFwkObjectRemoverMode vexFwkObjectRemoverMode = this.f37262b;
        switch (i11) {
            case 0:
                return VexFwkImageObjectRemover.configure$lambda$2(vexFwkObjectRemoverMode, (VexFwkImageObjectRemover) obj);
            case 1:
                return VexFwkImageObjectRemover.configure$lambda$2$lambda$1(vexFwkObjectRemoverMode, (VexFwkSessionConfigRequest.Builder) obj);
            case 2:
                return VexFwkImageObjectRemover.configure$lambda$2$lambda$1$lambda$0(vexFwkObjectRemoverMode, (VexFwkMetadataNative) obj);
            case 3:
                return VexFwkObjRemover.configure$lambda$2$lambda$1$lambda$0(vexFwkObjectRemoverMode, (VexFwkMetadataNative) obj);
            case 4:
                return VexFwkObjRemover.configure$lambda$2(vexFwkObjectRemoverMode, (VexFwkObjRemover) obj);
            default:
                return VexFwkObjRemover.configure$lambda$2$lambda$1(vexFwkObjectRemoverMode, (VexFwkSessionConfigRequest.Builder) obj);
        }
    }
}
