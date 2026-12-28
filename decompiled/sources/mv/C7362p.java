package mv;

import java.lang.reflect.Field;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: mv.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C7362p extends AbstractC7363q {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f30957g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7362p(Field field, boolean z9, boolean z11, int i11) {
        super(field, z9, z11);
        this.f30957g = i11;
    }

    @Override // mv.AbstractC7363q, mv.AbstractC7369w
    /* JADX INFO: renamed from: d */
    public void mo15795d(Object[] args) {
        switch (this.f30957g) {
            case 1:
                AbstractC6405j.m14278f(args, "args");
                super.mo15795d(args);
                m15797e(AbstractC7329l.m15706w(args));
                break;
            default:
                super.mo15795d(args);
                break;
        }
    }
}
