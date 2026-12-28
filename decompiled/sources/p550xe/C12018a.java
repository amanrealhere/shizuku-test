package p550xe;

import com.samsung.android.aidrawing.imagen.vertex.ImagenService006;
import gs.C5155g;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p154fs.AbstractC4857i;
import p154fs.C4864l0;
import p199hs.C5465j;
import p199hs.C5466k;
import p199hs.EnumC5460e;
import p199hs.InterfaceC5462g;
import p484uq.C10397c;
import p619zr.C13179e;

/* JADX INFO: renamed from: xe.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12018a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45788a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ImagenService006 f45789b;

    public /* synthetic */ C12018a(ImagenService006 imagenService006, int i11) {
        this.f45788a = i11;
        this.f45789b = imagenService006;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f45788a) {
            case 0:
                C13179e HttpClient = (C13179e) obj;
                AbstractC6405j.m14278f(HttpClient, "$this$HttpClient");
                HttpClient.m22664a(C5466k.f25193e, new C12018a(this.f45789b, 1));
                AbstractC4857i.m12333a(HttpClient, new C10397c(17));
                HttpClient.m22664a(C4864l0.f23253d, new C10397c(18));
                HttpClient.m22664a(C5155g.f24133c, new C10397c(19));
                HttpClient.f48417g = true;
                break;
            default:
                C5465j install = (C5465j) obj;
                AbstractC6405j.m14278f(install, "$this$install");
                final ImagenService006 imagenService006 = this.f45789b;
                install.f25191c = new InterfaceC5462g() { // from class: com.samsung.android.aidrawing.imagen.vertex.ImagenService006$client$1$1$1
                    @Override // p199hs.InterfaceC5462g
                    /* JADX INFO: renamed from: m */
                    public final void mo4964m(String message) throws IOException {
                        AbstractC6405j.m14278f(message, "message");
                        imagenService006.f9332a.m4850a("httpLog : ".concat(message), new Object[0]);
                    }
                };
                EnumC5460e enumC5460e = EnumC5460e.INFO;
                AbstractC6405j.m14278f(enumC5460e, "<set-?>");
                install.f25192d = enumC5460e;
                break;
        }
        return Unit.f28134a;
    }
}
