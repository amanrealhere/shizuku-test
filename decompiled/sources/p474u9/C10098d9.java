package p474u9;

import android.content.Context;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import p306m8.C7238b;
import p319n8.C7513a;
import p319n8.C7514b;
import p319n8.EnumC7515c;
import p339o8.C7833a;
import p389q8.C8547h;
import p389q8.C8548i;
import p476uc.C10367b;
import p476uc.InterfaceC10369d;
import sc.C9445l;
import t00.C9699a;

/* JADX INFO: renamed from: u9.d9 */
/* JADX INFO: loaded from: classes.dex */
public final class C10098d9 implements InterfaceC10065a9 {

    /* JADX INFO: renamed from: a */
    public final C9445l f41149a;

    /* JADX INFO: renamed from: b */
    public final C10318y8 f41150b;

    public C10098d9(Context context, C10318y8 c10318y8) {
        this.f41150b = c10318y8;
        C7833a c7833a = C7833a.f32644e;
        C8548i.m17639b(context);
        C7238b c7238bM17640c = C8548i.m17638a().m17640c(c7833a);
        if (C7833a.f32643d.contains(new C7514b(OCRServiceConstant.KEY_PARAM_JSON))) {
            new C9445l(new C10087c9(0, c7238bM17640c));
        }
        this.f41149a = new C9445l(new C10087c9(1, c7238bM17640c));
    }

    @Override // p474u9.InterfaceC10065a9
    /* JADX INFO: renamed from: a */
    public final void mo19326a(C9699a c9699a) {
        C10318y8 c10318y8 = this.f41150b;
        c10318y8.getClass();
        C8547h c8547h = (C8547h) this.f41149a.get();
        c10318y8.getClass();
        C10120f9 c10120f9 = C10120f9.f41187c;
        C10205n6 c10205n6 = (C10205n6) c9699a.f40026b;
        ((C10108e8) c9699a.f40027c).f41166h = false;
        C10108e8 c10108e8 = (C10108e8) c9699a.f40027c;
        c10108e8.f41164f = Boolean.FALSE;
        c10205n6.f41256a = new C10119f8(c10108e8);
        try {
            C10120f9.m19363b();
            C10216o6 c10216o6 = new C10216o6(c10205n6);
            C7238b c7238b = new C7238b(24);
            c10120f9.m19364a(c7238b);
            HashMap map = new HashMap((HashMap) c7238b.f30697b);
            HashMap map2 = new HashMap((HashMap) c7238b.f30698c);
            C10143i c10143i = (C10143i) c7238b.f30699d;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                C10154j c10154j = new C10154j(byteArrayOutputStream, map, map2, c10143i);
                InterfaceC10369d interfaceC10369d = (InterfaceC10369d) map.get(C10216o6.class);
                if (interfaceC10369d == null) {
                    throw new C10367b("No encoder for ".concat(String.valueOf(C10216o6.class)));
                }
                interfaceC10369d.mo17302a(c10216o6, c10154j);
                c8547h.m17637a(new C7513a(byteArrayOutputStream.toByteArray(), EnumC7515c.VERY_LOW));
            } catch (IOException unused) {
            }
        } catch (UnsupportedEncodingException e2) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
        }
    }
}
