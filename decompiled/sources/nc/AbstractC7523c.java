package nc;

import p342oc.AbstractC7853a;

/* JADX INFO: renamed from: nc.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7523c extends AbstractC7526f {

    /* JADX INFO: renamed from: e */
    public final AbstractC7853a f31418e;

    public AbstractC7523c(C7534n c7534n, C7536p c7536p, C7531k c7531k, C7532l c7532l, AbstractC7853a abstractC7853a) {
        super(c7534n, c7536p, c7531k, c7532l);
        if (abstractC7853a == null) {
            throw new NullPointerException("cst == null");
        }
        this.f31418e = abstractC7853a;
    }

    @Override // nc.AbstractC7526f
    /* JADX INFO: renamed from: e */
    public String mo16052e() {
        return this.f31418e.mo13896a();
    }
}
