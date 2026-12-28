package p310n;

import android.content.Context;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11432zf;
import p545x9.AbstractC11782k8;

/* JADX INFO: renamed from: n.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7428e extends AbstractC11432zf {

    /* JADX INFO: renamed from: a */
    public final Object f31067a;

    /* JADX INFO: renamed from: b */
    public final Object f31068b;

    public AbstractC7428e(Object obj, Object obj2) {
        this.f31067a = obj;
        this.f31068b = obj2;
    }

    /* JADX INFO: renamed from: a */
    public Object mo15950a(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return AbstractC11782k8.m21089a(context) ? this.f31067a : this.f31068b;
    }
}
