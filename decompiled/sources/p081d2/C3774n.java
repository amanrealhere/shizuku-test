package p081d2;

import android.content.res.Resources;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6403h;
import p207i1.C5593a;
import p274l1.C6521f;
import p494v2.C10642c;

/* JADX INFO: renamed from: d2.n */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3774n extends AbstractC6403h implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        if (obj != null) {
            throw new ClassCastException();
        }
        C3790r c3790r = (C3790r) this.receiver;
        Resources resources = c3790r.getContext().getResources();
        return Boolean.valueOf(C3747g0.f20029a.m11083a(c3790r, null, new C5593a(new C10642c(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), ((C6521f) obj2).f28610a, (Function1) obj3)));
    }
}
