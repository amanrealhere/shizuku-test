package p275l2;

import android.text.StaticLayout;

/* JADX INFO: renamed from: l2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C6535l implements InterfaceC6540q {
    @Override // p275l2.InterfaceC6540q
    /* JADX INFO: renamed from: a */
    public StaticLayout mo14573a(C6541r c6541r) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(c6541r.f28635a, 0, c6541r.f28636b, c6541r.f28637c, c6541r.f28638d);
        builderObtain.setTextDirection(c6541r.f28639e);
        builderObtain.setAlignment(c6541r.f28640f);
        builderObtain.setMaxLines(c6541r.f28641g);
        builderObtain.setEllipsize(c6541r.f28642h);
        builderObtain.setEllipsizedWidth(c6541r.f28643i);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        builderObtain.setIncludePad(c6541r.f28645k);
        builderObtain.setBreakStrategy(c6541r.f28646l);
        builderObtain.setHyphenationFrequency(c6541r.f28649o);
        builderObtain.setIndents(null, null);
        AbstractC6536m.m14574a(builderObtain, c6541r.f28644j);
        AbstractC6537n.m14575a(builderObtain, true);
        AbstractC6538o.m14577b(builderObtain, c6541r.f28647m, c6541r.f28648n);
        return builderObtain.build();
    }
}
