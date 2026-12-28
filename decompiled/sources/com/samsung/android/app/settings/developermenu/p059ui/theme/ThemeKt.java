package com.samsung.android.app.settings.developermenu.p059ui.theme;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.material3.ColorScheme;
import com.samsung.android.app.settings.developermenu.p059ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p081d2.AbstractC3787q0;
import p382q0.AbstractC8392g0;
import p382q0.AbstractC8444t0;
import p382q0.C8380d0;
import p437s0.AbstractC9362a;
import p450t0.C9620a2;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9663o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, m14256d2 = {"SmartCapture-6.3.51.8_aiRelease"}, m14257k = 2, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class ThemeKt {
    /* JADX INFO: renamed from: a */
    public static final void m5535a(boolean z9, final Function2 content, C9663o c9663o, final int i11) {
        final boolean z11;
        ColorScheme colorSchemeM17498e;
        AbstractC6405j.m14278f(content, "content");
        c9663o.m18844R(-400892910);
        if (((i11 | 2) & 19) == 18 && c9663o.m18879x()) {
            c9663o.m18838L();
            z11 = z9;
        } else {
            c9663o.m18840N();
            if ((i11 & 1) == 0 || c9663o.m18878w()) {
                z11 = (((Configuration) c9663o.m18866k(AbstractC3787q0.f20151a)).uiMode & 48) == 32;
            } else {
                c9663o.m18838L();
                z11 = z9;
            }
            c9663o.m18872q();
            Context context = (Context) c9663o.m18866k(AbstractC3787q0.f20152b);
            C8380d0 c8380d0 = C8380d0.f35503a;
            if (z11) {
                long jM17492a = c8380d0.m17492a(context, R.color.system_primary_dark);
                long jM17492a2 = c8380d0.m17492a(context, R.color.system_on_primary_dark);
                long jM17492a3 = c8380d0.m17492a(context, R.color.system_primary_container_dark);
                long jM17492a4 = c8380d0.m17492a(context, R.color.system_on_primary_container_dark);
                long jM17492a5 = c8380d0.m17492a(context, R.color.system_primary_light);
                long jM17492a6 = c8380d0.m17492a(context, R.color.system_secondary_dark);
                long jM17492a7 = c8380d0.m17492a(context, R.color.system_on_secondary_dark);
                long jM17492a8 = c8380d0.m17492a(context, R.color.system_secondary_container_dark);
                long jM17492a9 = c8380d0.m17492a(context, R.color.system_on_secondary_container_dark);
                long jM17492a10 = c8380d0.m17492a(context, R.color.system_tertiary_dark);
                long jM17492a11 = c8380d0.m17492a(context, R.color.system_on_tertiary_dark);
                long jM17492a12 = c8380d0.m17492a(context, R.color.system_tertiary_container_dark);
                long jM17492a13 = c8380d0.m17492a(context, R.color.system_on_tertiary_container_dark);
                long jM17492a14 = c8380d0.m17492a(context, R.color.system_background_dark);
                long jM17492a15 = c8380d0.m17492a(context, R.color.system_on_background_dark);
                long jM17492a16 = c8380d0.m17492a(context, R.color.system_surface_dark);
                long jM17492a17 = c8380d0.m17492a(context, R.color.system_on_surface_dark);
                long jM17492a18 = c8380d0.m17492a(context, R.color.system_surface_variant_dark);
                long jM17492a19 = c8380d0.m17492a(context, R.color.system_on_surface_variant_dark);
                long jM17492a20 = c8380d0.m17492a(context, R.color.system_surface_light);
                long jM17492a21 = c8380d0.m17492a(context, R.color.system_on_surface_light);
                long jM17492a22 = c8380d0.m17492a(context, R.color.system_outline_dark);
                long jM17492a23 = c8380d0.m17492a(context, R.color.system_outline_variant_dark);
                long jM17492a24 = c8380d0.m17492a(context, R.color.system_surface_bright_dark);
                long jM17492a25 = c8380d0.m17492a(context, R.color.system_surface_dim_dark);
                long jM17492a26 = c8380d0.m17492a(context, R.color.system_surface_container_dark);
                long jM17492a27 = c8380d0.m17492a(context, R.color.system_surface_container_high_dark);
                long jM17492a28 = c8380d0.m17492a(context, R.color.system_surface_container_highest_dark);
                long jM17492a29 = c8380d0.m17492a(context, R.color.system_surface_container_low_dark);
                long jM17492a30 = c8380d0.m17492a(context, R.color.system_surface_container_lowest_dark);
                long jM17492a31 = c8380d0.m17492a(context, R.color.system_primary_dark);
                C9620a2 c9620a2 = AbstractC8392g0.f35582a;
                colorSchemeM17498e = new ColorScheme(jM17492a, jM17492a2, jM17492a3, jM17492a4, jM17492a5, jM17492a6, jM17492a7, jM17492a8, jM17492a9, jM17492a10, jM17492a11, jM17492a12, jM17492a13, jM17492a14, jM17492a15, jM17492a16, jM17492a17, jM17492a18, jM17492a19, jM17492a31, jM17492a20, jM17492a21, AbstractC9362a.f38406a, AbstractC9362a.f38408c, AbstractC9362a.f38407b, AbstractC9362a.f38409d, jM17492a22, jM17492a23, AbstractC9362a.f38410e, jM17492a24, jM17492a25, jM17492a26, jM17492a27, jM17492a28, jM17492a29, jM17492a30);
            } else {
                colorSchemeM17498e = AbstractC8392g0.m17498e(c8380d0.m17492a(context, R.color.system_primary_light), c8380d0.m17492a(context, R.color.system_on_primary_light), c8380d0.m17492a(context, R.color.system_primary_container_light), c8380d0.m17492a(context, R.color.system_on_primary_container_light), c8380d0.m17492a(context, R.color.system_primary_dark), c8380d0.m17492a(context, R.color.system_secondary_light), c8380d0.m17492a(context, R.color.system_on_secondary_light), c8380d0.m17492a(context, R.color.system_secondary_container_light), c8380d0.m17492a(context, R.color.system_on_secondary_container_light), c8380d0.m17492a(context, R.color.system_tertiary_light), c8380d0.m17492a(context, R.color.system_on_tertiary_light), c8380d0.m17492a(context, R.color.system_tertiary_container_light), c8380d0.m17492a(context, R.color.system_on_tertiary_container_light), c8380d0.m17492a(context, R.color.system_background_light), c8380d0.m17492a(context, R.color.system_on_background_light), c8380d0.m17492a(context, R.color.system_surface_light), c8380d0.m17492a(context, R.color.system_on_surface_light), c8380d0.m17492a(context, R.color.system_surface_variant_light), c8380d0.m17492a(context, R.color.system_on_surface_variant_light), c8380d0.m17492a(context, R.color.system_primary_light), c8380d0.m17492a(context, R.color.system_surface_dark), c8380d0.m17492a(context, R.color.system_on_surface_dark), c8380d0.m17492a(context, R.color.system_outline_light), c8380d0.m17492a(context, R.color.system_outline_variant_light), 0L, c8380d0.m17492a(context, R.color.system_surface_bright_light), c8380d0.m17492a(context, R.color.system_surface_container_light), c8380d0.m17492a(context, R.color.system_surface_container_high_light), c8380d0.m17492a(context, R.color.system_surface_container_highest_light), c8380d0.m17492a(context, R.color.system_surface_container_low_light), c8380d0.m17492a(context, R.color.system_surface_container_lowest_light), c8380d0.m17492a(context, R.color.system_surface_dim_light), 331350016, 0);
            }
            AbstractC8444t0.m17523a(colorSchemeM17498e, null, TypeKt.f10096a, content, c9663o, 3456);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new Function2(z11, content, i11) { // from class: rg.a

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f37255a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ Function2 f37256b;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM18758P = C9629d.m18758P(49);
                    ThemeKt.m5535a(this.f37255a, this.f37256b, (C9663o) obj, iM18758P);
                    return Unit.f28134a;
                }
            };
        }
    }
}
