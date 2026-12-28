package np;

import com.sec.spac.core.data.local.C3298b;
import com.sec.spac.core.domain.model.tuf.TufMetadataRole;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: np.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7614o0 implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31908a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7608l1 f31909b;

    public /* synthetic */ C7614o0(C7608l1 c7608l1, int i11) {
        this.f31908a = i11;
        this.f31909b = c7608l1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f31908a;
        Integer num = (Integer) obj;
        num.intValue();
        switch (i11) {
            case 0:
                C3298b c3298b = this.f31909b.f31863c;
                c3298b.getClass();
                TufMetadataRole tufMetadataRole = TufMetadataRole.ROOT;
                return c3298b.m10054b(tufMetadataRole, tufMetadataRole.m10359a(num));
            default:
                C3298b c3298b2 = this.f31909b.f31863c;
                c3298b2.getClass();
                TufMetadataRole tufMetadataRole2 = TufMetadataRole.ROOT;
                return c3298b2.m10054b(tufMetadataRole2, tufMetadataRole2.m10359a(num));
        }
    }
}
