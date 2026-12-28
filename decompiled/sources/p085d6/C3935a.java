package p085d6;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import p228j.AbstractActivityC5956p;

/* JADX INFO: renamed from: d6.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3935a implements InterfaceC3938d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20537a;

    /* JADX INFO: renamed from: b */
    public final Object f20538b;

    public C3935a(C3939e c3939e) {
        this.f20537a = 0;
        this.f20538b = new LinkedHashSet();
        c3939e.m11372c("androidx.savedstate.Restarter", this);
    }

    @Override // p085d6.InterfaceC3938d
    /* JADX INFO: renamed from: a */
    public final Bundle mo1335a() {
        switch (this.f20537a) {
            case 0:
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) this.f20538b));
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                ((AbstractActivityC5956p) this.f20538b).m13646y().getClass();
                return bundle2;
        }
    }

    public C3935a(AbstractActivityC5956p abstractActivityC5956p) {
        this.f20537a = 1;
        this.f20538b = abstractActivityC5956p;
    }
}
