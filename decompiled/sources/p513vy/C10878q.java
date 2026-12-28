package p513vy;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;
import mu.C7339v;

/* JADX INFO: renamed from: vy.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C10878q extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f43314b = 0;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f43315c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10878q(List list) {
        super(0);
        this.f43315c = list;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f43314b) {
            case 0:
                return (List) this.f43315c;
            default:
                try {
                    return (List) ((AbstractC6406k) this.f43315c).invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return C7339v.f30921a;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C10878q(Function0 function0) {
        super(0);
        this.f43315c = (AbstractC6406k) function0;
    }
}
