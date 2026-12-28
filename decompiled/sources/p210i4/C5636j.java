package p210i4;

import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.InterfaceC0539h0;
import androidx.lifecycle.InterfaceC0569w;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: i4.j */
/* JADX INFO: loaded from: classes.dex */
public final class C5636j implements InterfaceC0569w {

    /* JADX INFO: renamed from: a */
    public final WeakReference f25702a;

    public C5636j(AbstractC5638l abstractC5638l) {
        this.f25702a = new WeakReference(abstractC5638l);
    }

    @InterfaceC0539h0(EnumC0553o.ON_START)
    public void onStart() {
        AbstractC5638l abstractC5638l = (AbstractC5638l) this.f25702a.get();
        if (abstractC5638l != null) {
            abstractC5638l.m13164f();
        }
    }
}
