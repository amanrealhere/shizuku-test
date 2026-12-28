package j20;

import java.math.BigInteger;

/* JADX INFO: renamed from: j20.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5998b0 implements InterfaceC6018u {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6011n f26871a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ byte f26872b;

    public C5998b0(C6011n c6011n, byte b9) {
        this.f26871a = c6011n;
        this.f26872b = b9;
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
    @Override // j20.InterfaceC6018u
    /* JADX INFO: renamed from: k */
    public final InterfaceC6019v mo538k(InterfaceC6019v interfaceC6019v) {
        if (interfaceC6019v instanceof C6000c0) {
            return interfaceC6019v;
        }
        C6000c0 c6000c0 = new C6000c0();
        c6000c0.f26874a = null;
        BigInteger bigInteger = AbstractC6021x.f26926a;
        C6011n c6011n = this.f26871a;
        AbstractC6013p abstractC6013pMo13787o = c6011n.mo13787o();
        AbstractC6005h abstractC6005h = c6011n.f26911a;
        C6011n c6011n2 = (C6011n) abstractC6013pMo13787o;
        byte[][] bArr = this.f26872b == 0 ? AbstractC6021x.f26929d : AbstractC6021x.f26931f;
        int length = (bArr.length + 1) >>> 1;
        C6011n[] c6011nArr = new C6011n[length];
        c6011nArr[0] = c6011n;
        int length2 = bArr.length;
        for (int i11 = 3; i11 < length2; i11 += 2) {
            int i12 = i11 >>> 1;
            byte[] bArr2 = bArr[i11];
            C6011n c6011nM13782F = (C6011n) abstractC6005h.mo13762m();
            int i13 = 0;
            for (int length3 = bArr2.length - 1; length3 >= 0; length3--) {
                i13++;
                byte b9 = bArr2[length3];
                if (b9 != 0) {
                    c6011nM13782F = (C6011n) c6011nM13782F.m13782F(i13).mo13783a(b9 > 0 ? c6011n : c6011n2);
                    i13 = 0;
                }
            }
            if (i13 > 0) {
                c6011nM13782F = c6011nM13782F.m13782F(i13);
            }
            c6011nArr[i12] = c6011nM13782F;
        }
        abstractC6005h.getClass();
        abstractC6005h.m13768p(c6011nArr, 0, length, null);
        c6000c0.f26874a = c6011nArr;
        return c6000c0;
    }
}
