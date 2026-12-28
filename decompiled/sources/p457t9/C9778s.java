package p457t9;

import android.content.Context;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import java.util.ArrayList;
import md.AbstractC7250e;
import md.C7253h;
import md.C7256k;
import p319n8.C7514b;
import p321nd.C7539a;
import p339o8.C7833a;
import p389q8.C8548i;
import p474u9.C10076b9;
import p474u9.C10318y8;
import p474u9.C10328z8;
import p500v9.C10733e;
import p500v9.C10734f;
import p500v9.C10736h;
import p522w9.C11269qg;
import p522w9.C11307sg;
import p522w9.C11379wg;
import p545x9.C11760ia;
import p545x9.C11784ka;
import p545x9.C11796la;
import p578y9.C12384eg;
import p578y9.C12420gg;
import p578y9.C12491kg;

/* JADX INFO: renamed from: t9.s */
/* JADX INFO: loaded from: classes.dex */
public final class C9778s extends AbstractC7250e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f40173b;

    public /* synthetic */ C9778s(int i11) {
        this.f40173b = i11;
    }

    @Override // md.AbstractC7250e
    /* JADX INFO: renamed from: b */
    public final Object mo15599b(Object obj) {
        switch (this.f40173b) {
            case 0:
                C7253h c7253hM15604c = C7253h.m15604c();
                Context contextM15607b = C7253h.m15604c().m15607b();
                ArrayList arrayList = new ArrayList();
                ((C9774o) obj).getClass();
                C10736h c10736h = new C10736h(17);
                C7833a c7833a = C7833a.f32644e;
                C8548i.m17639b(contextM15607b);
                C8548i.m17638a().m17640c(c7833a);
                C7833a.f32643d.contains(new C7514b(OCRServiceConstant.KEY_PARAM_JSON));
                arrayList.add(c10736h);
                return new C9777r(c7253hM15604c.m15607b(), (C7256k) c7253hM15604c.m15606a(C7256k.class));
            case 1:
                C7253h c7253hM15604c2 = C7253h.m15604c();
                return new C10076b9(c7253hM15604c2.m15607b(), (C7256k) c7253hM15604c2.m15606a(C7256k.class), new C10328z8(C7253h.m15604c().m15607b(), (C10318y8) obj));
            case 2:
                C7253h c7253hM15604c3 = C7253h.m15604c();
                Context contextM15607b2 = C7253h.m15604c().m15607b();
                ArrayList arrayList2 = new ArrayList();
                ((C10733e) obj).getClass();
                C7539a c7539a = new C7539a(19);
                C7833a c7833a2 = C7833a.f32644e;
                C8548i.m17639b(contextM15607b2);
                C8548i.m17638a().m17640c(c7833a2);
                C7833a.f32643d.contains(new C7514b(OCRServiceConstant.KEY_PARAM_JSON));
                arrayList2.add(c7539a);
                return new C10734f(c7253hM15604c3.m15607b(), (C7256k) c7253hM15604c3.m15606a(C7256k.class));
            case 3:
                C11269qg c11269qg = (C11269qg) obj;
                C7253h c7253hM15604c4 = C7253h.m15604c();
                return new C11379wg(c7253hM15604c4.m15607b(), (C7256k) c7253hM15604c4.m15606a(C7256k.class), new C11307sg(C7253h.m15604c().m15607b(), c11269qg), c11269qg.f44132a);
            case 4:
                C7253h c7253hM15604c5 = C7253h.m15604c();
                return new C11796la(c7253hM15604c5.m15607b(), (C7256k) c7253hM15604c5.m15606a(C7256k.class), new C11784ka(C7253h.m15604c().m15607b(), (C11760ia) obj));
            default:
                C12384eg c12384eg = (C12384eg) obj;
                C7253h c7253hM15604c6 = C7253h.m15604c();
                return new C12491kg(c7253hM15604c6.m15607b(), (C7256k) c7253hM15604c6.m15606a(C7256k.class), new C12420gg(C7253h.m15604c().m15607b(), c12384eg), c12384eg.f46668a);
        }
    }
}
