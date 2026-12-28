package com.google.mlkit.vision.text.internal;

import com.google.firebase.components.ComponentRegistrar;
import g10.C5031p;
import java.util.List;
import md.C7247b;
import md.C7249d;
import md.C7253h;
import p321nd.C7539a;
import p578y9.AbstractC12546o;
import p578y9.C12510m;
import p611zd.C13127e;
import p611zd.C13128f;
import q00.AbstractC8471a;
import sc.C9434a;
import sc.C9441h;

/* JADX INFO: loaded from: classes.dex */
public class TextRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    /* JADX INFO: renamed from: a */
    public final List mo3816a() {
        C5031p c5031pM18594a = C9434a.m18594a(C13128f.class);
        c5031pM18594a.m12497g(new C9441h(1, 0, C7253h.class));
        c5031pM18594a.f23749e = new C7247b(22);
        C9434a c9434aM12499j = c5031pM18594a.m12499j();
        C5031p c5031pM18594a2 = C9434a.m18594a(C13127e.class);
        c5031pM18594a2.m12497g(new C9441h(1, 0, C13128f.class));
        c5031pM18594a2.m12497g(new C9441h(1, 0, C7249d.class));
        c5031pM18594a2.f23749e = new C7539a(22);
        Object[] objArr = {c9434aM12499j, c5031pM18594a2.m12499j()};
        for (int i11 = 0; i11 < 2; i11++) {
            C12510m c12510m = AbstractC12546o.f46867b;
            if (objArr[i11] == null) {
                throw new NullPointerException(AbstractC8471a.m17545f(i11, "at index "));
            }
        }
        return AbstractC12546o.m22076l(2, objArr);
    }
}
