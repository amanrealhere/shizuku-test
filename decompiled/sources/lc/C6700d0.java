package lc;

import j10.C5990f;
import p342oc.C7872t;
import p392qc.C8561b;
import p545x9.AbstractC11828o6;
import p545x9.AbstractC11840p6;

/* JADX INFO: renamed from: lc.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6700d0 extends AbstractC6727z {

    /* JADX INFO: renamed from: e */
    public final C7872t f29265e;

    public C6700d0(C7872t c7872t) {
        super(1, AbstractC11840p6.m21151a(c7872t.f32744a.length()) + c7872t.f32745b.f26838a + 1);
        this.f29265e = c7872t;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return EnumC6718q.TYPE_STRING_DATA_ITEM;
    }

    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: e */
    public final int mo14820e(AbstractC6727z abstractC6727z) {
        return this.f29265e.compareTo(((C6700d0) abstractC6727z).f29265e);
    }

    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: k */
    public final void mo14822k(C6703f c6703f, C8561b c8561b) {
        C7872t c7872t = this.f29265e;
        C5990f c5990f = c7872t.f32745b;
        int length = c7872t.f32744a.length();
        if (c8561b.m17661d()) {
            c8561b.m17659b(AbstractC11840p6.m21151a(length), "utf16_size: ".concat(AbstractC11828o6.m21130c(length)));
            c8561b.m17659b(c5990f.f26838a + 1, c7872t.m16613f());
        }
        c8561b.m17669m(length);
        int i11 = c5990f.f26838a;
        int i12 = c8561b.f36180c;
        int i13 = i11 + i12;
        if (c8561b.f36178a) {
            c8561b.m17663f(i13);
        } else if (i13 > c8561b.f36179b.length) {
            C8561b.m17657g();
            throw null;
        }
        byte[] bArr = c8561b.f36179b;
        int length2 = bArr.length - i12;
        int i14 = c5990f.f26838a;
        if (length2 < i14) {
            throw new IndexOutOfBoundsException("(out.length - offset) < size()");
        }
        System.arraycopy(c5990f.f26839b, 0, bArr, i12, i14);
        c8561b.f36180c = i13;
        c8561b.m17665i(0);
    }
}
