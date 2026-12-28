package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.EnumC0555p;
import p085d6.InterfaceC3938d;

/* JADX INFO: renamed from: androidx.fragment.app.h0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0448h0 implements InterfaceC3938d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1906a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1907b;

    public /* synthetic */ C0448h0(int i11, Object obj) {
        this.f1906a = i11;
        this.f1907b = obj;
    }

    @Override // p085d6.InterfaceC3938d
    /* JADX INFO: renamed from: a */
    public final Bundle mo1335a() {
        int i11 = this.f1906a;
        Object obj = this.f1907b;
        switch (i11) {
            case 0:
                AbstractActivityC0464l0 abstractActivityC0464l0 = (AbstractActivityC0464l0) obj;
                while (AbstractActivityC0464l0.m1359x(abstractActivityC0464l0.m1360w(), EnumC0555p.CREATED)) {
                }
                abstractActivityC0464l0.f1955n2.m1531e(EnumC0553o.ON_STOP);
                return new Bundle();
            default:
                return ((AbstractC0441f1) obj).m1297V();
        }
    }
}
