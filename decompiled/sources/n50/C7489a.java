package n50;

import l50.InterfaceC6619b;
import org.tensorflow.lite.EnumC7962a;
import p522w9.AbstractC11135jf;
import q50.AbstractC8519b;

/* JADX INFO: renamed from: n50.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7489a implements InterfaceC6619b {

    /* JADX INFO: renamed from: a */
    public final EnumC7962a f31332a;

    public C7489a(EnumC7962a enumC7962a) {
        AbstractC11135jf.m20432a("Destination type " + enumC7962a + " is not supported.", enumC7962a == EnumC7962a.UINT8 || enumC7962a == EnumC7962a.FLOAT32);
        this.f31332a = enumC7962a;
    }

    @Override // l50.InterfaceC6618a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AbstractC8519b apply(AbstractC8519b abstractC8519b) {
        EnumC7962a enumC7962aMo17624h = abstractC8519b.mo17624h();
        EnumC7962a enumC7962a = this.f31332a;
        return enumC7962aMo17624h == enumC7962a ? abstractC8519b : AbstractC8519b.m17620g(abstractC8519b, enumC7962a);
    }
}
