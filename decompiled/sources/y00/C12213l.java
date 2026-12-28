package y00;

import b50.AbstractC1064d;
import c10.C1344e1;
import c10.C1347f1;
import c10.C1350g1;
import c10.C1388t0;
import h00.AbstractC5251m0;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;

/* JADX INFO: renamed from: y00.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C12213l extends AbstractC5251m0 {

    /* JADX INFO: renamed from: s */
    public static final byte[] f46266s = {105, 0, 114, 34, 100, -55, 4, 35, -115, 58, -37, -106, 70, -23, 42, -60, 24, -2, -84, -108, 0, -19, 7, 18, -64, -122, -36, -62, -17, 76, -87, 43};

    /* JADX INFO: renamed from: b */
    public final C12206e f46267b;

    /* JADX INFO: renamed from: c */
    public C1344e1 f46268c;

    /* JADX INFO: renamed from: d */
    public C1388t0 f46269d;

    /* JADX INFO: renamed from: e */
    public long f46270e;

    /* JADX INFO: renamed from: f */
    public boolean f46271f;

    public C12213l(InterfaceC5232d interfaceC5232d) {
        super(interfaceC5232d);
        this.f46270e = 0L;
        this.f46267b = new C12206e(interfaceC5232d, interfaceC5232d.mo11673p() * 8);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        byte[] bArr;
        C1344e1 c1344e1;
        C1344e1 c1344e2;
        this.f46270e = 0L;
        C12206e c12206e = this.f46267b;
        c12206e.mo11668a(z9, interfaceC5238g);
        this.f46271f = z9;
        if (interfaceC5238g instanceof C1344e1) {
            C1344e1 c1344e3 = (C1344e1) interfaceC5238g;
            InterfaceC5238g interfaceC5238g2 = c1344e3.f5516b;
            byte[] bArr2 = c1344e3.f5515a;
            interfaceC5238g = interfaceC5238g2;
            bArr = bArr2;
        } else {
            bArr = null;
        }
        if (interfaceC5238g instanceof C1347f1) {
            interfaceC5238g = ((C1347f1) interfaceC5238g).f5522b;
        }
        if (interfaceC5238g instanceof C1350g1) {
            interfaceC5238g = ((C1350g1) interfaceC5238g).f5525a;
        }
        C1388t0 c1388t0 = (C1388t0) interfaceC5238g;
        this.f46269d = c1388t0;
        if (c1388t0 == null && (c1344e2 = this.f46268c) != null) {
            this.f46269d = (C1388t0) c1344e2.f5516b;
        }
        this.f46268c = new C1344e1(this.f46269d, (bArr != null || (c1344e1 = this.f46268c) == null) ? AbstractC1064d.m2647h(c12206e.f46207c) : c1344e1.f5515a);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        String strMo11669b = this.f46267b.mo11669b();
        return strMo11669b.substring(0, strMo11669b.indexOf(47)) + "/G" + strMo11669b.substring(strMo11669b.indexOf(47) + 1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // h00.AbstractC5251m0
    /* JADX INFO: renamed from: e */
    public final byte mo12718e(byte b9) {
        long j11 = this.f46270e;
        C12206e c12206e = this.f46267b;
        if (j11 > 0 && (j11 & 1023) == 0) {
            InterfaceC5232d interfaceC5232d = c12206e.f24430a;
            interfaceC5232d.mo11668a(false, this.f46269d);
            byte[] bArr = new byte[32];
            int iMo11673p = interfaceC5232d.mo11673p();
            for (int i11 = 0; i11 < 32; i11 += iMo11673p) {
                interfaceC5232d.mo11674q(f46266s, bArr, i11, i11);
            }
            C1388t0 c1388t0 = new C1388t0(0, 32, bArr);
            this.f46269d = c1388t0;
            interfaceC5232d.mo11668a(true, c1388t0);
            byte[] bArrM2647h = AbstractC1064d.m2647h(c12206e.f46207c);
            interfaceC5232d.mo11674q(bArrM2647h, bArrM2647h, 0, 0);
            c12206e.mo11668a(this.f46271f, new C1344e1(this.f46269d, bArrM2647h));
        }
        this.f46270e++;
        return c12206e.mo12718e(b9);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return this.f46267b.f46210f;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        C12206e c12206e = this.f46267b;
        mo12717d(bArr, i11, c12206e.f46210f, bArr2, i12);
        return c12206e.f46210f;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
        this.f46270e = 0L;
        C1344e1 c1344e1 = this.f46268c;
        C12206e c12206e = this.f46267b;
        if (c1344e1 == null) {
            c12206e.reset();
        } else {
            this.f46269d = (C1388t0) c1344e1.f5516b;
            c12206e.mo11668a(this.f46271f, c1344e1);
        }
    }
}
