package p546xa;

import android.view.View;
import java.util.List;
import mu.AbstractC7333p;
import mu.C7339v;

/* JADX INFO: renamed from: xa.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11969c0 implements InterfaceC11989m0 {

    /* JADX INFO: renamed from: b */
    public final AbstractC11977g0 f45524b;

    public C11969c0(AbstractC11977g0 abstractC11977g0) {
        this.f45524b = abstractC11977g0;
    }

    @Override // p546xa.InterfaceC11989m0
    /* JADX INFO: renamed from: a */
    public final List mo21378a() {
        View contentChild$material_release = this.f45524b.getContentChild$material_release();
        return contentChild$material_release == null ? C7339v.f30921a : AbstractC7333p.m15779i(new C11972e(EnumC11966b.START_FIRST.getId(), AbstractC7333p.m15779i(contentChild$material_release), null, 124));
    }
}
