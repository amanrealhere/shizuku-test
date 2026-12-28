package com.google.mlkit.p053nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import g10.C5031p;
import java.util.List;
import md.C7249d;
import p343od.C7875a;
import p343od.C7877c;
import p374pd.C8221a;
import p500v9.AbstractC10740l;
import p500v9.C10738j;
import p500v9.C10742n;
import q00.AbstractC8471a;
import sc.C9434a;
import sc.C9441h;

/* JADX INFO: loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    /* JADX INFO: renamed from: a */
    public final List mo3816a() {
        C5031p c5031pM18594a = C9434a.m18594a(C7877c.class);
        c5031pM18594a.m12497g(new C9441h(1, 0, Context.class));
        c5031pM18594a.m12497g(new C9441h(2, 0, C8221a.class));
        c5031pM18594a.f23749e = C7875a.f32750b;
        C9434a c9434aM12499j = c5031pM18594a.m12499j();
        C5031p c5031pM18594a2 = C9434a.m18594a(C7875a.class);
        c5031pM18594a2.m12497g(new C9441h(1, 0, C7877c.class));
        c5031pM18594a2.m12497g(new C9441h(1, 0, C7249d.class));
        c5031pM18594a2.f23749e = C7875a.f32751c;
        Object[] objArr = {c9434aM12499j, c5031pM18594a2.m12499j()};
        for (int i11 = 0; i11 < 2; i11++) {
            C10738j c10738j = AbstractC10740l.f42872b;
            if (objArr[i11] == null) {
                throw new NullPointerException(AbstractC8471a.m17545f(i11, "at index "));
            }
        }
        C10738j c10738j2 = AbstractC10740l.f42872b;
        return new C10742n(2, objArr);
    }
}
