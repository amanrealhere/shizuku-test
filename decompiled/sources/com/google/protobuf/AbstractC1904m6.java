package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0371k;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.m6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1904m6 extends AbstractC1789d {
    private final AbstractC1940p6 defaultInstance;
    protected AbstractC1940p6 instance;

    public AbstractC1904m6(AbstractC1940p6 abstractC1940p6) {
        this.defaultInstance = abstractC1940p6;
        if (abstractC1940p6.m4462C()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.instance = abstractC1940p6.m4465F();
    }

    /* JADX INFO: renamed from: A */
    public final void m4307A() {
        if (this.instance.m4462C()) {
            return;
        }
        AbstractC1940p6 abstractC1940p6M4465F = this.defaultInstance.m4465F();
        AbstractC1940p6 abstractC1940p6 = this.instance;
        C2062z8 c2062z8 = C2062z8.f8351c;
        c2062z8.getClass();
        c2062z8.m4781a(abstractC1940p6M4465F.getClass()).mo4051a(abstractC1940p6M4465F, abstractC1940p6);
        this.instance = abstractC1940p6M4465F;
    }

    /* JADX INFO: renamed from: B */
    public final void m4308B(AbstractC1940p6 abstractC1940p6) {
        if (this.defaultInstance.equals(abstractC1940p6)) {
            return;
        }
        m4307A();
        AbstractC1940p6 abstractC1940p7 = this.instance;
        C2062z8 c2062z8 = C2062z8.f8351c;
        c2062z8.getClass();
        c2062z8.m4781a(abstractC1940p7.getClass()).mo4051a(abstractC1940p7, abstractC1940p6);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return this.defaultInstance;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return AbstractC1940p6.m4458B(this.instance, false);
    }

    public final Object clone() {
        AbstractC1904m6 abstractC1904m6 = (AbstractC1904m6) this.defaultInstance.mo4467y(EnumC1928o6.NEW_BUILDER);
        abstractC1904m6.instance = mo3894t();
        return abstractC1904m6;
    }

    @Override // com.google.protobuf.AbstractC1789d
    /* JADX INFO: renamed from: m */
    public final AbstractC1789d mo3870m(AbstractC1801e abstractC1801e) {
        m4308B((AbstractC1940p6) abstractC1801e);
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) throws IOException {
        m4307A();
        try {
            C2062z8 c2062z8 = C2062z8.f8351c;
            AbstractC1940p6 abstractC1940p6 = this.instance;
            c2062z8.getClass();
            InterfaceC1835g9 interfaceC1835g9M4781a = c2062z8.m4781a(abstractC1940p6.getClass());
            AbstractC1940p6 abstractC1940p7 = this.instance;
            C0371k c0371k = abstractC1957r.f8023c;
            if (c0371k == null) {
                c0371k = new C0371k(abstractC1957r);
            }
            interfaceC1835g9M4781a.mo4058h(abstractC1940p7, c0371k, c1795d5);
            return this;
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof IOException) {
                throw ((IOException) e2.getCause());
            }
            throw e2;
        }
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final AbstractC1940p6 mo3874z() {
        AbstractC1940p6 abstractC1940p6Mo3894t = mo3894t();
        abstractC1940p6Mo3894t.getClass();
        if (AbstractC1940p6.m4458B(abstractC1940p6Mo3894t, true)) {
            return abstractC1940p6Mo3894t;
        }
        throw new C2015v9();
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final AbstractC1940p6 mo3894t() {
        if (!this.instance.m4462C()) {
            return this.instance;
        }
        this.instance.m4463D();
        return this.instance;
    }
}
