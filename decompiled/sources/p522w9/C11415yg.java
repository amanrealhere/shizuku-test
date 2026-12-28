package p522w9;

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

/* JADX INFO: renamed from: w9.yg */
/* JADX INFO: loaded from: classes.dex */
public final class C11415yg implements InterfaceC11288rg {

    /* JADX INFO: renamed from: a */
    public final C9445l f44308a;

    /* JADX INFO: renamed from: b */
    public final C9445l f44309b;

    /* JADX INFO: renamed from: c */
    public final C11269qg f44310c;

    public C11415yg(Context context, C11269qg c11269qg) {
        this.f44310c = c11269qg;
        C7833a c7833a = C7833a.f32644e;
        C8548i.m17639b(context);
        C7238b c7238bM17640c = C8548i.m17638a().m17640c(c7833a);
        if (C7833a.f32643d.contains(new C7514b(OCRServiceConstant.KEY_PARAM_JSON))) {
            this.f44308a = new C9445l(new C10087c9(2, c7238bM17640c));
        }
        this.f44309b = new C9445l(new C10087c9(3, c7238bM17640c));
    }

    @Override // p522w9.InterfaceC11288rg
    /* JADX INFO: renamed from: a */
    public final void mo20552a(C0222h c0222h) {
        C11269qg c11269qg = this.f44310c;
        int i11 = c11269qg.f44133b;
        int i12 = c11269qg.f44133b;
        if (i11 != 0) {
            ((C8547h) this.f44309b.get()).m17637a(c0222h.f676b != 0 ? new C7513a(c0222h.m548w(i12), EnumC7515c.DEFAULT) : new C7513a(c0222h.m548w(i12), EnumC7515c.VERY_LOW));
            return;
        }
        C9445l c9445l = this.f44308a;
        if (c9445l != null) {
            ((C8547h) c9445l.get()).m17637a(c0222h.f676b != 0 ? new C7513a(c0222h.m548w(i12), EnumC7515c.DEFAULT) : new C7513a(c0222h.m548w(i12), EnumC7515c.VERY_LOW));
        }
    }
}
