package p342oc;

import p373pc.C8218c;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: oc.j */
/* JADX INFO: loaded from: classes.dex */
public final class C7862j extends AbstractC7864l {

    /* JADX INFO: renamed from: b */
    public static final C7862j[] f32731b = new C7862j[511];

    /* JADX INFO: renamed from: c */
    public static final C7862j f32732c;

    static {
        m16608i(-1);
        f32732c = m16608i(0);
        m16608i(1);
        m16608i(2);
        m16608i(3);
        m16608i(4);
        m16608i(5);
    }

    /* JADX INFO: renamed from: i */
    public static C7862j m16608i(int i11) {
        C7862j[] c7862jArr = f32731b;
        int length = (Integer.MAX_VALUE & i11) % c7862jArr.length;
        C7862j c7862j = c7862jArr[length];
        if (c7862j != null && c7862j.f32734a == i11) {
            return c7862j;
        }
        C7862j c7862j2 = new C7862j(i11);
        c7862jArr[length] = c7862j2;
        return c7862j2;
    }

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        return Integer.toString(this.f32734a);
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: e */
    public final String mo16606e() {
        return "int";
    }

    @Override // p373pc.InterfaceC8219d
    public final C8218c getType() {
        return C8218c.f34696X;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("int{0x");
        int i11 = this.f32734a;
        sb2.append(AbstractC11828o6.m21130c(i11));
        sb2.append(" / ");
        sb2.append(i11);
        sb2.append('}');
        return sb2.toString();
    }
}
