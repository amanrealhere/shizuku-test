package p295lx;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import mu.C7339v;
import p271kx.C6455o;
import p433rx.AbstractC9250a;
import p433rx.AbstractC9253d;
import p433rx.C9252c;
import p433rx.C9259j;
import p433rx.C9264o;

/* JADX INFO: renamed from: lx.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6993i0 extends AbstractC9253d {

    /* JADX INFO: renamed from: b */
    public static final C6455o f30074b = new C6455o(4);

    /* JADX INFO: renamed from: c */
    public static final C6993i0 f30075c = new C6993i0(C7339v.f30921a);

    public C6993i0(List list) {
        this.f38177a = C9259j.f38195a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C6990h c6990h = (C6990h) it.next();
            c6990h.getClass();
            String strMo14266i = AbstractC6416u.f28156a.mo14287b(C6990h.class).mo14266i();
            AbstractC6405j.m14275c(strMo14266i);
            int iM14362u = f30074b.m14362u(strMo14266i);
            int iMo18492e = this.f38177a.mo18492e();
            if (iMo18492e != 0) {
                if (iMo18492e == 1) {
                    AbstractC9250a abstractC9250a = this.f38177a;
                    try {
                        AbstractC6405j.m14276d(abstractC9250a, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                        C9264o c9264o = (C9264o) abstractC9250a;
                        int i11 = c9264o.f38206b;
                        if (i11 == iM14362u) {
                            this.f38177a = new C9264o(iM14362u, c6990h);
                        } else {
                            C9252c c9252c = new C9252c();
                            c9252c.f38175a = new Object[20];
                            c9252c.f38176b = 0;
                            c9252c.mo18493f(i11, c9264o.f38205a);
                            this.f38177a = c9252c;
                        }
                    } catch (ClassCastException e2) {
                        throw new IllegalStateException(AbstractC9253d.m18494e(abstractC9250a, 1, "OneElementArrayMap"), e2);
                    }
                }
                this.f38177a.mo18493f(iM14362u, c6990h);
            } else {
                AbstractC9250a abstractC9250a2 = this.f38177a;
                if (!(abstractC9250a2 instanceof C9259j)) {
                    throw new IllegalStateException(AbstractC9253d.m18494e(abstractC9250a2, 0, "EmptyArrayMap"));
                }
                this.f38177a = new C9264o(iM14362u, c6990h);
            }
        }
    }
}
