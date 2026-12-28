package p578y9;

import ac.C0222h;
import android.content.Context;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import p306m8.C7238b;
import p319n8.C7513a;
import p319n8.C7514b;
import p319n8.EnumC7515c;
import p339o8.C7833a;
import p389q8.C8547h;
import p389q8.C8548i;
import p474u9.C10087c9;
import sc.C9445l;

/* JADX INFO: renamed from: y9.lg */
/* JADX INFO: loaded from: classes.dex */
public final class C12509lg implements InterfaceC12402fg {

    /* JADX INFO: renamed from: a */
    public final C9445l f46819a;

    /* JADX INFO: renamed from: b */
    public final C12384eg f46820b;

    public C12509lg(Context context, C12384eg c12384eg) {
        this.f46820b = c12384eg;
        C7833a c7833a = C7833a.f32644e;
        C8548i.m17639b(context);
        C7238b c7238bM17640c = C8548i.m17638a().m17640c(c7833a);
        if (C7833a.f32643d.contains(new C7514b(OCRServiceConstant.KEY_PARAM_JSON))) {
            new C9445l(new C10087c9(6, c7238bM17640c));
        }
        this.f46819a = new C9445l(new C10087c9(7, c7238bM17640c));
    }

    @Override // p578y9.InterfaceC12402fg
    /* JADX INFO: renamed from: a */
    public final void mo21918a(C0222h c0222h) {
        this.f46820b.getClass();
        ((C8547h) this.f46819a.get()).m17637a(c0222h.f676b != 0 ? new C7513a(c0222h.m547v(), EnumC7515c.DEFAULT) : new C7513a(c0222h.m547v(), EnumC7515c.VERY_LOW));
    }
}
