package p172g9;

import java.util.Arrays;
import p116e9.InterfaceC4210b;

/* JADX INFO: renamed from: g9.k */
/* JADX INFO: loaded from: classes.dex */
public final class C5108k implements InterfaceC4210b {

    /* JADX INFO: renamed from: c */
    public static final C5108k f24012c = new C5108k(null);

    /* JADX INFO: renamed from: b */
    public final String f24013b;

    public /* synthetic */ C5108k(String str) {
        this.f24013b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5108k) {
            return AbstractC5116s.m12598h(this.f24013b, ((C5108k) obj).f24013b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f24013b});
    }
}
