package p478ue;

import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.gemini.GeminiService;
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
import p426rm.C8956d;
import p619zr.C13179e;

/* JADX INFO: renamed from: ue.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C10374a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41548a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Logger f41549b;

    public /* synthetic */ C10374a(Logger logger, int i11) {
        this.f41548a = i11;
        this.f41549b = logger;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f41548a;
        Unit unit = Unit.f28134a;
        final Logger logger = this.f41549b;
        switch (i11) {
            case 0:
                C13179e HttpClient = (C13179e) obj;
                GeminiService.Companion companion = GeminiService.Companion.f9284a;
                AbstractC6405j.m14278f(HttpClient, "$this$HttpClient");
                HttpClient.m22664a(C5466k.f25193e, new C10374a(logger, 1));
                AbstractC4857i.m12333a(HttpClient, new C8956d(17));
                HttpClient.m22664a(C4864l0.f23253d, new C8956d(18));
                HttpClient.m22664a(C5155g.f24133c, new C8956d(19));
                HttpClient.f48417g = true;
                break;
            default:
                C5465j install = (C5465j) obj;
                GeminiService.Companion companion2 = GeminiService.Companion.f9284a;
                AbstractC6405j.m14278f(install, "$this$install");
                install.f25191c = new InterfaceC5462g() { // from class: com.samsung.android.aidrawing.imagen.gemini.GeminiService$Companion$create$1$1$1
                    @Override // p199hs.InterfaceC5462g
                    /* JADX INFO: renamed from: m */
                    public final void mo4964m(String message) throws IOException {
                        AbstractC6405j.m14278f(message, "message");
                        ((LoggerBase) logger).m4850a("httpLog : ".concat(message), new Object[0]);
                    }
                };
                EnumC5460e enumC5460e = EnumC5460e.INFO;
                AbstractC6405j.m14278f(enumC5460e, "<set-?>");
                install.f25192d = enumC5460e;
                break;
        }
        return unit;
    }
}
