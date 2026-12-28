package mv;

import java.lang.reflect.Field;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: mv.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C7358l extends AbstractC7359m {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f30955e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7358l(Field field, boolean z9, int i11) {
        super(field, z9);
        this.f30955e = i11;
    }

    @Override // mv.AbstractC7369w
    /* JADX INFO: renamed from: d */
    public void mo15795d(Object[] args) {
        switch (this.f30955e) {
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
