package p522w9;

import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import p225iw.C5874f0;
import p250jw.C6199a;
import p295lx.EnumC7023x0;

/* JADX INFO: renamed from: w9.nc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11208nc {
    /* JADX INFO: renamed from: a */
    public static C6199a m20503a(EnumC7023x0 enumC7023x0, boolean z9, C5874f0 c5874f0, int i11) {
        boolean z11 = (i11 & 1) != 0 ? false : z9;
        boolean z12 = (i11 & 2) == 0;
        if ((i11 & 4) != 0) {
            c5874f0 = null;
        }
        AbstractC6405j.m14278f(enumC7023x0, "<this>");
        return new C6199a(enumC7023x0, z12, z11, c5874f0 != null ? AbstractC7325h0.m15659g(c5874f0) : null, 34);
    }
}
