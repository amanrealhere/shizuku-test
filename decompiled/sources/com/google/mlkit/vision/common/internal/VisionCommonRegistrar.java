package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import g10.C5031p;
import java.util.List;
import p502vd.AbstractC10752c;
import p502vd.C10753d;
import p545x9.AbstractC11880sa;
import p545x9.C11856qa;
import p545x9.C11904ua;
import q00.AbstractC8471a;
import sc.C9434a;
import sc.C9441h;

/* JADX INFO: loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    /* JADX INFO: renamed from: a */
    public final List mo3816a() {
        C5031p c5031pM18594a = C9434a.m18594a(C10753d.class);
        c5031pM18594a.m12497g(new C9441h(2, 0, AbstractC10752c.class));
        c5031pM18594a.f23749e = C10753d.f42903b;
        Object[] objArr = {c5031pM18594a.m12499j()};
        for (int i11 = 0; i11 < 1; i11++) {
            C11856qa c11856qa = AbstractC11880sa.f45453b;
            if (objArr[i11] == null) {
                throw new NullPointerException(AbstractC8471a.m17545f(i11, "at index "));
            }
        }
        C11856qa c11856qa2 = AbstractC11880sa.f45453b;
        return new C11904ua(1, objArr);
    }
}
