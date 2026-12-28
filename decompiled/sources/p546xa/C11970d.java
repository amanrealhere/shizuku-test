package p546xa;

import android.view.View;
import com.samsung.android.ocr.MOCRLang;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: xa.d */
/* JADX INFO: loaded from: classes.dex */
public final class C11970d implements InterfaceC11989m0 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC11968c f45525b;

    public C11970d(InterfaceC11968c floatingAware) {
        AbstractC6405j.m14278f(floatingAware, "floatingAware");
        this.f45525b = floatingAware;
    }

    @Override // p546xa.InterfaceC11989m0
    /* JADX INFO: renamed from: a */
    public final List mo21378a() {
        EnumEntries<EnumC11966b> enumEntriesM21375a = EnumC11966b.m21375a();
        ArrayList arrayList = new ArrayList();
        for (EnumC11966b type : enumEntriesM21375a) {
            InterfaceC11968c interfaceC11968c = this.f45525b;
            interfaceC11968c.getClass();
            AbstractC6405j.m14278f(type, "type");
            View viewMo17157d = interfaceC11968c.mo17157d(type);
            C11972e c11972e = null;
            List listM15779i = viewMo17157d != null ? AbstractC7333p.m15779i(viewMo17157d) : null;
            if (listM15779i != null && !listM15779i.isEmpty()) {
                c11972e = new C11972e(type.getId(), listM15779i, interfaceC11968c.mo21377c(type), MOCRLang.KANNADA);
            }
            if (c11972e != null) {
                arrayList.add(c11972e);
            }
        }
        return arrayList;
    }

    @Override // p546xa.InterfaceC11989m0
    /* JADX INFO: renamed from: b */
    public final void mo21379b() {
        this.f45525b.getClass();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C11970d) && ((C11970d) obj).f45525b == this.f45525b;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f45525b);
    }
}
