package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.protobuf.u7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2001u7 implements InterfaceC1765b, InterfaceC1942p8 {

    /* JADX INFO: renamed from: c */
    public static final C1892l6 f8137c = new C1892l6(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8138a;

    /* JADX INFO: renamed from: b */
    public final Object f8139b;

    public /* synthetic */ C2001u7(int i11, Object obj) {
        this.f8138a = i11;
        this.f8139b = obj;
    }

    @Override // com.google.protobuf.InterfaceC1765b
    /* JADX INFO: renamed from: a */
    public void mo3924a() {
        switch (this.f8138a) {
            case 2:
                ((AbstractC1987t5) this.f8139b).m4634Z();
                break;
            case 3:
                ((InterfaceC1765b) this.f8139b).mo3924a();
                break;
            default:
                ((AbstractC1952q6) this.f8139b).m4634Z();
                break;
        }
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: b */
    public InterfaceC1942p8 mo2548b(C1878k4 c1878k4, Object obj) {
        ((C1891l5) this.f8139b).m4279m(c1878k4, obj);
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: c */
    public void mo2549c(AbstractC1957r abstractC1957r, C1795d5 c1795d5, C1878k4 c1878k4, AbstractC1777c abstractC1777c) {
        InterfaceC1858i8 interfaceC1858i8Mo3883d;
        C1891l5 c1891l5 = (C1891l5) this.f8139b;
        if (c1878k4.m4213y()) {
            AbstractC1752a abstractC1752aMo3875A = abstractC1777c.mo3886q();
            abstractC1957r.mo4385v(abstractC1752aMo3875A, c1795d5);
            mo2554i(c1878k4, abstractC1752aMo3875A.mo3894t());
        } else if (!c1891l5.m4275g(c1878k4)) {
            AbstractC1752a abstractC1752aMo3875A2 = abstractC1777c.mo3886q();
            abstractC1957r.mo4385v(abstractC1752aMo3875A2, c1795d5);
            mo2548b(c1878k4, abstractC1752aMo3875A2);
        } else {
            Object objM4274f = c1891l5.m4274f(c1878k4);
            if (objM4274f instanceof InterfaceC1858i8) {
                interfaceC1858i8Mo3883d = (InterfaceC1858i8) objM4274f;
            } else {
                interfaceC1858i8Mo3883d = ((InterfaceC1870j8) objM4274f).mo3883d();
                c1891l5.m4279m(c1878k4, interfaceC1858i8Mo3883d);
            }
            abstractC1957r.mo4385v(interfaceC1858i8Mo3883d, c1795d5);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m4669d(ByteString byteString) {
        if (!byteString.mo3844t()) {
            if (!(byteString instanceof C1799d9)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
            }
            C1799d9 c1799d9 = (C1799d9) byteString;
            m4669d(c1799d9.f7522e);
            m4669d(c1799d9.f7523f);
            return;
        }
        int iBinarySearch = Arrays.binarySearch(C1799d9.f7519L, byteString.size());
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int iM3992G = C1799d9.m3992G(iBinarySearch + 1);
        ArrayDeque arrayDeque = (ArrayDeque) this.f8139b;
        if (arrayDeque.isEmpty() || ((ByteString) arrayDeque.peek()).size() >= iM3992G) {
            arrayDeque.push(byteString);
            return;
        }
        int iM3992G2 = C1799d9.m3992G(iBinarySearch);
        ByteString c1799d10 = (ByteString) arrayDeque.pop();
        while (!arrayDeque.isEmpty() && ((ByteString) arrayDeque.peek()).size() < iM3992G2) {
            c1799d10 = new C1799d9((ByteString) arrayDeque.pop(), c1799d10);
        }
        C1799d9 c1799d11 = new C1799d9(c1799d10, byteString);
        while (!arrayDeque.isEmpty()) {
            int iBinarySearch2 = Arrays.binarySearch(C1799d9.f7519L, c1799d11.f7521d);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((ByteString) arrayDeque.peek()).size() >= C1799d9.m3992G(iBinarySearch2 + 1)) {
                break;
            } else {
                c1799d11 = new C1799d9((ByteString) arrayDeque.pop(), c1799d11);
            }
        }
        arrayDeque.push(c1799d11);
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: e */
    public boolean mo2550e(C1878k4 c1878k4) {
        return ((C1891l5) this.f8139b).m4275g(c1878k4);
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: f */
    public void mo2551f(AbstractC1957r abstractC1957r, C1795d5 c1795d5, C1878k4 c1878k4, AbstractC1777c abstractC1777c) {
        InterfaceC1858i8 interfaceC1858i8Mo3883d;
        C1891l5 c1891l5 = (C1891l5) this.f8139b;
        boolean zM4213y = c1878k4.m4213y();
        C2007v1 c2007v1 = c1878k4.f7734d;
        if (zM4213y) {
            AbstractC1752a abstractC1752aMo3875A = abstractC1777c.mo3886q();
            abstractC1957r.mo4381r(c2007v1.f8154e, abstractC1752aMo3875A, c1795d5);
            mo2554i(c1878k4, abstractC1752aMo3875A.mo3894t());
        } else if (!c1891l5.m4275g(c1878k4)) {
            AbstractC1752a abstractC1752aMo3875A2 = abstractC1777c.mo3886q();
            abstractC1957r.mo4381r(c2007v1.f8154e, abstractC1752aMo3875A2, c1795d5);
            mo2548b(c1878k4, abstractC1752aMo3875A2);
        } else {
            Object objM4274f = c1891l5.m4274f(c1878k4);
            if (objM4274f instanceof InterfaceC1858i8) {
                interfaceC1858i8Mo3883d = (InterfaceC1858i8) objM4274f;
            } else {
                interfaceC1858i8Mo3883d = ((InterfaceC1870j8) objM4274f).mo3883d();
                c1891l5.m4279m(c1878k4, interfaceC1858i8Mo3883d);
            }
            abstractC1957r.mo4381r(c2007v1.f8154e, interfaceC1858i8Mo3883d, c1795d5);
        }
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: g */
    public C2058z4 mo2552g(C1758a5 c1758a5, C1757a4 c1757a4, int i11) {
        return (C2058z4) c1758a5.f7418f.get(new C2046y4(c1757a4, i11));
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: h */
    public EnumC1930o8 mo2553h() {
        return EnumC1930o8.EXTENSION_SET;
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: i */
    public InterfaceC1942p8 mo2554i(C1878k4 c1878k4, Object obj) {
        ((C1891l5) this.f8139b).m4269a(c1878k4, obj);
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: j */
    public EnumC2064za mo2555j(C1878k4 c1878k4) {
        return c1878k4.m4196B() ? EnumC2064za.STRICT : EnumC2064za.LOOSE;
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: k */
    public AbstractC1777c mo2556k(ByteString byteString, C1795d5 c1795d5, C1878k4 c1878k4, AbstractC1777c abstractC1777c) {
        AbstractC1777c abstractC1777c2;
        AbstractC1752a abstractC1752aMo3875A = abstractC1777c.mo3886q();
        if (!c1878k4.m4213y() && (abstractC1777c2 = (AbstractC1777c) C1891l5.m4266k(c1878k4, ((C1891l5) this.f8139b).m4274f(c1878k4), true)) != null) {
            abstractC1752aMo3875A.mo3863J(abstractC1777c2);
        }
        abstractC1752aMo3875A.m3864K(byteString, c1795d5);
        return abstractC1752aMo3875A.mo3894t();
    }

    /* JADX INFO: renamed from: l */
    public int m4670l() {
        switch (this.f8138a) {
            case 7:
                return ((ByteString) this.f8139b).size();
            default:
                return ((byte[]) this.f8139b).length;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m4671m(int i11, ByteString byteString) {
        ((AbstractC1993u) this.f8139b).mo4589t(i11, byteString);
    }

    /* JADX INFO: renamed from: n */
    public void m4672n(int i11, int i12) {
        ((AbstractC1993u) this.f8139b).mo4591v(i11, i12);
    }

    /* JADX INFO: renamed from: o */
    public void m4673o(int i11, long j11) {
        ((AbstractC1993u) this.f8139b).mo4593x(i11, j11);
    }

    /* JADX INFO: renamed from: p */
    public void m4674p(int i11, Object obj, InterfaceC1835g9 interfaceC1835g9) {
        AbstractC1993u abstractC1993u = (AbstractC1993u) this.f8139b;
        abstractC1993u.mo4578I(i11, 3);
        interfaceC1835g9.mo4055e((InterfaceC1870j8) obj, abstractC1993u.f8114a);
        abstractC1993u.mo4578I(i11, 4);
    }

    /* JADX INFO: renamed from: q */
    public void m4675q(int i11, int i12) {
        ((AbstractC1993u) this.f8139b).mo4595z(i11, i12);
    }

    /* JADX INFO: renamed from: r */
    public void m4676r(int i11, long j11) {
        ((AbstractC1993u) this.f8139b).mo4581L(i11, j11);
    }

    /* JADX INFO: renamed from: s */
    public void m4677s(int i11, Object obj) {
        AbstractC1993u abstractC1993u = (AbstractC1993u) this.f8139b;
        if (obj instanceof ByteString) {
            abstractC1993u.mo4575F(i11, (ByteString) obj);
        } else {
            abstractC1993u.mo4574E(i11, (InterfaceC1870j8) obj);
        }
    }

    public C2001u7(AbstractC1993u abstractC1993u) {
        this.f8138a = 1;
        AbstractC2048y6.m4760a(abstractC1993u, "output");
        this.f8139b = abstractC1993u;
        abstractC1993u.f8114a = this;
    }

    public C2001u7(int i11) {
        InterfaceC1846h8 interfaceC1846h8;
        this.f8138a = i11;
        switch (i11) {
            case 6:
                this.f8139b = new ArrayDeque();
                break;
            default:
                C2062z8 c2062z8 = C2062z8.f8351c;
                try {
                    int i12 = AbstractC2005v.f8141a;
                    interfaceC1846h8 = (InterfaceC1846h8) AbstractC2005v.class.getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    interfaceC1846h8 = f8137c;
                }
                InterfaceC1846h8[] interfaceC1846h8Arr = {C1892l6.f7798b, interfaceC1846h8};
                C1989t7 c1989t7 = new C1989t7();
                c1989t7.f8110a = interfaceC1846h8Arr;
                Charset charset = AbstractC2048y6.f8318a;
                this.f8139b = c1989t7;
                break;
        }
    }
}
