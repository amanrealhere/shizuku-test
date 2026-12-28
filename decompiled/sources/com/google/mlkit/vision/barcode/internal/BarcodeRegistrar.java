package com.google.mlkit.vision.barcode.internal;

import com.google.firebase.components.ComponentRegistrar;
import g10.C5031p;
import java.util.List;
import md.C7249d;
import md.C7253h;
import p088d9.C3977g;
import p509vt.C10806c;
import p522w9.AbstractC10988c0;
import p522w9.C10950a0;
import p522w9.C11045f0;
import q00.AbstractC8471a;
import sc.C9434a;
import sc.C9441h;
import td.C9787b;
import td.C9789d;

/* JADX INFO: loaded from: classes.dex */
public class BarcodeRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    /* JADX INFO: renamed from: a */
    public final List mo3816a() {
        C5031p c5031pM18594a = C9434a.m18594a(C9789d.class);
        c5031pM18594a.m12497g(new C9441h(1, 0, C7253h.class));
        c5031pM18594a.f23749e = new C10806c((byte) 0, 17);
        C9434a c9434aM12499j = c5031pM18594a.m12499j();
        C5031p c5031pM18594a2 = C9434a.m18594a(C9787b.class);
        c5031pM18594a2.m12497g(new C9441h(1, 0, C9789d.class));
        c5031pM18594a2.m12497g(new C9441h(1, 0, C7249d.class));
        c5031pM18594a2.m12497g(new C9441h(1, 0, C7253h.class));
        c5031pM18594a2.f23749e = new C3977g(18);
        C9434a c9434aM12499j2 = c5031pM18594a2.m12499j();
        C10950a0 c10950a0 = AbstractC10988c0.f43761b;
        Object[] objArr = {c9434aM12499j, c9434aM12499j2};
        for (int i11 = 0; i11 < 2; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(AbstractC8471a.m17545f(i11, "at index "));
            }
        }
        return new C11045f0(2, objArr);
    }
}
