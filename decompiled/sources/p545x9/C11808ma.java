package p545x9;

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
import p474u9.C10087c9;
import p474u9.C10108e8;
import p476uc.C10367b;
import p476uc.InterfaceC10369d;
import p499v8.C10725d;
import sc.C9445l;
import t00.C9699a;

/* JADX INFO: renamed from: x9.ma */
/* JADX INFO: loaded from: classes.dex */
public final class C11808ma implements InterfaceC11772ja {

    /* JADX INFO: renamed from: a */
    public final C9445l f45402a;

    /* JADX INFO: renamed from: b */
    public final C11760ia f45403b;

    public C11808ma(Context context, C11760ia c11760ia) {
        this.f45403b = c11760ia;
        C7833a c7833a = C7833a.f32644e;
        C8548i.m17639b(context);
        C7238b c7238bM17640c = C8548i.m17638a().m17640c(c7833a);
        if (C7833a.f32643d.contains(new C7514b(OCRServiceConstant.KEY_PARAM_JSON))) {
            new C9445l(new C10087c9(4, c7238bM17640c));
        }
        this.f45402a = new C9445l(new C10087c9(5, c7238bM17640c));
    }

    @Override // p545x9.InterfaceC11772ja
    /* JADX INFO: renamed from: a */
    public final void mo21083a(C9699a c9699a) {
        C11760ia c11760ia = this.f45403b;
        c11760ia.getClass();
        C8547h c8547h = (C8547h) this.f45402a.get();
        c11760ia.getClass();
        C11844pa c11844pa = C11844pa.f45425c;
        C10725d c10725d = (C10725d) c9699a.f40026b;
        ((C10108e8) c9699a.f40027c).f41166h = false;
        C10108e8 c10108e8 = (C10108e8) c9699a.f40027c;
        c10108e8.f41164f = Boolean.FALSE;
        c10725d.f42839b = new C11795l9(c10108e8);
        try {
            C11844pa.m21164b();
            C11781k7 c11781k7 = new C11781k7(c10725d);
            C10725d c10725d2 = new C10725d(10);
            c11844pa.m21165a(c10725d2);
            HashMap map = new HashMap((HashMap) c10725d2.f42839b);
            HashMap map2 = new HashMap((HashMap) c10725d2.f42840c);
            C11701e c11701e = (C11701e) c10725d2.f42841d;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                C11713f c11713f = new C11713f(byteArrayOutputStream, map, map2, c11701e);
                InterfaceC10369d interfaceC10369d = (InterfaceC10369d) map.get(C11781k7.class);
                if (interfaceC10369d == null) {
                    throw new C10367b("No encoder for ".concat(String.valueOf(C11781k7.class)));
                }
                interfaceC10369d.mo17302a(c11781k7, c11713f);
                c8547h.m17637a(new C7513a(byteArrayOutputStream.toByteArray(), EnumC7515c.VERY_LOW));
            } catch (IOException unused) {
            }
        } catch (UnsupportedEncodingException e2) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
        }
    }
}
