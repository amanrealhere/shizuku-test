package com.google.protobuf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.google.protobuf.b6 */
/* JADX INFO: loaded from: classes.dex */
public final class C1772b6 implements InterfaceC1759a6, InterfaceC1784c6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7448a = 1;

    /* JADX INFO: renamed from: b */
    public final C1878k4 f7449b;

    public C1772b6(C1878k4 c1878k4) {
        this.f7449b = c1878k4;
    }

    /* JADX INFO: renamed from: a */
    public void m3935a(AbstractC1880k6 abstractC1880k6) {
        int i11 = this.f7449b.f7734d.f8154e;
        abstractC1880k6.getClass();
        throw new IllegalArgumentException("No map fields found in ".concat(abstractC1880k6.getClass().getName()));
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: b */
    public C1878k4 mo268b(AbstractC1880k6 abstractC1880k6) {
        C1878k4 c1878k4 = this.f7449b;
        if (abstractC1880k6.mo4224e(c1878k4)) {
            return c1878k4;
        }
        return null;
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: c */
    public boolean mo269c(AbstractC1880k6 abstractC1880k6) {
        switch (this.f7448a) {
            case 0:
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            default:
                return abstractC1880k6.mo4224e(this.f7449b);
        }
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: d */
    public C1878k4 mo270d(AbstractC1987t5 abstractC1987t5) {
        C1878k4 c1878k4 = this.f7449b;
        if (abstractC1987t5.mo4224e(c1878k4)) {
            return c1878k4;
        }
        return null;
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: e */
    public boolean mo271e(AbstractC1987t5 abstractC1987t5) {
        switch (this.f7448a) {
            case 0:
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            default:
                return abstractC1987t5.mo4224e(this.f7449b);
        }
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: f */
    public AbstractC1752a mo272f() {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: g */
    public Object mo273g(AbstractC1880k6 abstractC1880k6) {
        mo268b(abstractC1880k6);
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: i */
    public void mo275i(AbstractC1987t5 abstractC1987t5, Object obj) {
        int i11 = this.f7449b.f7734d.f8154e;
        throw new IllegalArgumentException("No map fields found in ".concat(abstractC1987t5.getClass().getName()));
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: k */
    public void mo277k(AbstractC1987t5 abstractC1987t5, Object obj) {
        int i11 = this.f7449b.f7734d.f8154e;
        throw new IllegalArgumentException("No map fields found in ".concat(abstractC1987t5.getClass().getName()));
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: n */
    public AbstractC1752a mo279n(AbstractC1987t5 abstractC1987t5) {
        throw new UnsupportedOperationException("Nested builder not supported for map fields.");
    }

    public C1772b6(C1757a4 c1757a4, int i11) {
        this.f7449b = (C1878k4) Collections.unmodifiableList(Arrays.asList(((C1926o4) c1757a4.m3907p().get(i11)).f7893L)).get(0);
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: b */
    public Object mo268b(AbstractC1880k6 abstractC1880k6) {
        new ArrayList();
        m3935a(abstractC1880k6);
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: d */
    public Object mo270d(AbstractC1987t5 abstractC1987t5) {
        new ArrayList();
        int i11 = this.f7449b.f7734d.f8154e;
        throw new IllegalArgumentException("No map fields found in ".concat(abstractC1987t5.getClass().getName()));
    }

    public C1772b6(C1878k4 c1878k4, Class cls) {
        this.f7449b = c1878k4;
        m3935a((AbstractC1880k6) AbstractC1880k6.m4216E(null, AbstractC1880k6.m4215D(cls, "getDefaultInstance", new Class[0]), new Object[0]));
        throw null;
    }
}
