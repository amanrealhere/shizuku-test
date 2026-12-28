package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p108e0.C4100c0;
import p108e0.C4105e;
import p108e0.C4109f0;
import p108e0.EnumC4118i0;
import p134f0.C4462i;
import p135f1.AbstractC4518k;
import p382q0.C8418m2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/gestures/DraggableElement;", "Lc2/b1;", "Le0/f0;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class DraggableElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final C8418m2 f1249a;

    /* JADX INFO: renamed from: b */
    public final EnumC4118i0 f1250b;

    /* JADX INFO: renamed from: c */
    public final boolean f1251c;

    /* JADX INFO: renamed from: d */
    public final C4462i f1252d;

    /* JADX INFO: renamed from: e */
    public final boolean f1253e;

    /* JADX INFO: renamed from: f */
    public final Function3 f1254f;

    /* JADX INFO: renamed from: g */
    public final Function3 f1255g;

    /* JADX INFO: renamed from: h */
    public final boolean f1256h;

    public DraggableElement(C8418m2 c8418m2, EnumC4118i0 enumC4118i0, boolean z9, C4462i c4462i, boolean z11, C4100c0 c4100c0, Function3 function3, boolean z12) {
        this.f1249a = c8418m2;
        this.f1250b = enumC4118i0;
        this.f1251c = z9;
        this.f1252d = c4462i;
        this.f1253e = z11;
        this.f1254f = c4100c0;
        this.f1255g = function3;
        this.f1256h = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DraggableElement.class != obj.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) obj;
        return AbstractC6405j.m14274b(this.f1249a, draggableElement.f1249a) && this.f1250b == draggableElement.f1250b && this.f1251c == draggableElement.f1251c && AbstractC6405j.m14274b(this.f1252d, draggableElement.f1252d) && this.f1253e == draggableElement.f1253e && AbstractC6405j.m14274b(this.f1254f, draggableElement.f1254f) && AbstractC6405j.m14274b(this.f1255g, draggableElement.f1255g) && this.f1256h == draggableElement.f1256h;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C4105e c4105e = C4105e.f21036d;
        boolean z9 = this.f1251c;
        C4462i c4462i = this.f1252d;
        EnumC4118i0 enumC4118i0 = this.f1250b;
        C4109f0 c4109f0 = new C4109f0(c4105e, z9, c4462i, enumC4118i0);
        c4109f0.f21050p2 = this.f1249a;
        c4109f0.f21051q2 = enumC4118i0;
        c4109f0.f21052r2 = this.f1253e;
        c4109f0.f21053s2 = this.f1254f;
        c4109f0.f21054t2 = this.f1255g;
        c4109f0.f21055u2 = this.f1256h;
        return c4109f0;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        boolean z9;
        boolean z11;
        C4109f0 c4109f0 = (C4109f0) abstractC4518k;
        C4105e c4105e = C4105e.f21036d;
        C8418m2 c8418m2 = c4109f0.f21050p2;
        C8418m2 c8418m3 = this.f1249a;
        if (AbstractC6405j.m14274b(c8418m2, c8418m3)) {
            z9 = false;
        } else {
            c4109f0.f21050p2 = c8418m3;
            z9 = true;
        }
        EnumC4118i0 enumC4118i0 = c4109f0.f21051q2;
        EnumC4118i0 enumC4118i1 = this.f1250b;
        if (enumC4118i0 != enumC4118i1) {
            c4109f0.f21051q2 = enumC4118i1;
            z9 = true;
        }
        boolean z12 = c4109f0.f21055u2;
        boolean z13 = this.f1256h;
        if (z12 != z13) {
            c4109f0.f21055u2 = z13;
            z11 = true;
        } else {
            z11 = z9;
        }
        c4109f0.f21053s2 = this.f1254f;
        c4109f0.f21054t2 = this.f1255g;
        c4109f0.f21052r2 = this.f1253e;
        c4109f0.m11541G0(c4105e, this.f1251c, this.f1252d, enumC4118i1, z11);
    }

    public final int hashCode() {
        int iM151c = AbstractC0073a.m151c((this.f1250b.hashCode() + (this.f1249a.hashCode() * 31)) * 31, 31, this.f1251c);
        C4462i c4462i = this.f1252d;
        return Boolean.hashCode(this.f1256h) + ((this.f1255g.hashCode() + ((this.f1254f.hashCode() + AbstractC0073a.m151c((iM151c + (c4462i != null ? c4462i.hashCode() : 0)) * 31, 31, this.f1253e)) * 31)) * 31);
    }
}
