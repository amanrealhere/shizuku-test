package p225iw;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import mu.AbstractC7333p;
import p038bx.AbstractC1226e;
import p201hw.C5480a;
import p201hw.InterfaceC5484e;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9224s0;
import p564xv.C12108c0;
import p564xv.C12122o;

/* JADX INFO: renamed from: iw.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5875g implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26409a;

    /* JADX INFO: renamed from: b */
    public final C5877i f26410b;

    public /* synthetic */ C5875g(C5877i c5877i, int i11) {
        this.f26409a = i11;
        this.f26410b = c5877i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f26409a) {
            case 0:
                C5877i c5877i = this.f26410b;
                if (AbstractC1226e.m2945f(c5877i) == null) {
                    return null;
                }
                ((C5480a) c5877i.f26429s.f3519b).f25252w.getClass();
                return null;
            case 1:
                C5877i c5877i2 = this.f26410b;
                C12122o c12122o = c5877i2.f26414H;
                ArrayList<C12108c0> typeParameters = c12122o.getTypeParameters();
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(typeParameters, 10));
                for (C12108c0 c12108c0 : typeParameters) {
                    InterfaceC9224s0 interfaceC9224s0Mo12495b = ((InterfaceC5484e) c5877i2.f26416M.f3520c).mo12495b(c12108c0);
                    if (interfaceC9224s0Mo12495b == null) {
                        throw new AssertionError("Parameter " + c12108c0 + " surely belongs to class " + c12122o + ", so it must be resolved");
                    }
                    arrayList.add(interfaceC9224s0Mo12495b);
                }
                return arrayList;
            default:
                return AbstractC9231w.m18476c(this.f26410b);
        }
    }
}
