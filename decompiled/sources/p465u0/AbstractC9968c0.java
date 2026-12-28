package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import kotlin.jvm.internal.AbstractC6416u;
import p004a3.C0076d;
import p008a7.C0138j0;
import p450t0.C9674r1;

/* JADX INFO: renamed from: u0.c0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9968c0 {

    /* JADX INFO: renamed from: a */
    public final int f40835a;

    /* JADX INFO: renamed from: b */
    public final int f40836b;

    public AbstractC9968c0(int i11, int i12) {
        this.f40835a = i11;
        this.f40836b = i12;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0);

    /* JADX INFO: renamed from: b */
    public String mo19250b(int i11) {
        return "IntParameter(" + i11 + ')';
    }

    /* JADX INFO: renamed from: c */
    public String mo19256c(int i11) {
        return "ObjectParameter(" + i11 + ')';
    }

    public final String toString() {
        String strMo14268k = AbstractC6416u.f28156a.mo14287b(getClass()).mo14268k();
        return strMo14268k == null ? "" : strMo14268k;
    }

    public /* synthetic */ AbstractC9968c0(int i11, int i12, int i13) {
        this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 0 : i12);
    }
}
