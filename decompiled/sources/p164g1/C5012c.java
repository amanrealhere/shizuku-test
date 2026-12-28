package p164g1;

import android.view.ViewStructure;

/* JADX INFO: renamed from: g1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5012c {

    /* JADX INFO: renamed from: a */
    public static final C5012c f23649a = new C5012c();

    /* JADX INFO: renamed from: a */
    public final int m12424a(ViewStructure viewStructure, int i11) {
        return viewStructure.addChildCount(i11);
    }

    /* JADX INFO: renamed from: b */
    public final ViewStructure m12425b(ViewStructure viewStructure, int i11) {
        return viewStructure.newChild(i11);
    }

    /* JADX INFO: renamed from: c */
    public final void m12426c(ViewStructure viewStructure, int i11, int i12, int i13, int i14, int i15, int i16) {
        viewStructure.setDimens(i11, i12, i13, i14, i15, i16);
    }

    /* JADX INFO: renamed from: d */
    public final void m12427d(ViewStructure viewStructure, int i11, String str, String str2, String str3) {
        viewStructure.setId(i11, str, str2, str3);
    }
}
