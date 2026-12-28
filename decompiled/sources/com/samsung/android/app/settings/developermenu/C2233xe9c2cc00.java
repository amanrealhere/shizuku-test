package com.samsung.android.app.settings.developermenu;

import android.net.Uri;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.AbstractC0289b;
import androidx.compose.foundation.layout.AbstractC0290c;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p020av.InterfaceC0796l;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p079d0.C3665q;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4961i;
import p163g0.AbstractC4977q;
import p163g0.AbstractC4978q0;
import p163g0.C4981s;
import p163g0.C4982s0;
import p180h0.C5203c;
import p273l0.AbstractC6473e;
import p299m1.AbstractC7044d0;
import p299m1.C7056j0;
import p299m1.C7064p;
import p382q0.AbstractC8454v2;
import p382q0.AbstractC8468z0;
import p450t0.C9629d;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.InterfaceC9631d1;
import p502vd.AbstractC10752c;
import p522w9.AbstractC11131jb;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: com.samsung.android.app.settings.developermenu.DeveloperMenuScreenshotHistoryKt$ScreenshotHistoryDialog$lambda$5$0$0$$inlined$items$default$4 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m14256d2 = {"T", "Lh0/c;", "", "it", "", "invoke", "(Lh0/c;ILt0/o;I)V", "<anonymous>"}, m14257k = 3, m14258mv = {2, 2, 0})
public final class C2233xe9c2cc00 extends AbstractC6406k implements InterfaceC0796l {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f10088b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function1 f10089c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2233xe9c2cc00(List list, Function1 function1) {
        super(4);
        this.f10088b = list;
        this.f10089c = function1;
    }

    @Override // p020av.InterfaceC0796l
    /* JADX INFO: renamed from: f */
    public final Object mo373f(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        int i11;
        C9663o c9663o;
        C5203c c5203c = (C5203c) obj;
        int iIntValue = ((Number) obj2).intValue();
        C9663o c9663o2 = (C9663o) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i11 = (c9663o2.m18861f(c5203c) ? 4 : 2) | iIntValue2;
        } else {
            i11 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i11 |= c9663o2.m18859d(iIntValue) ? 32 : 16;
        }
        if ((i11 & 147) == 146 && c9663o2.m18879x()) {
            c9663o2.m18838L();
        } else {
            final ScreenshotItem screenshotItem = (ScreenshotItem) this.f10088b.get(iIntValue);
            c9663o2.m18843Q(-1457731924);
            InterfaceC4519l interfaceC4519lM754b = AbstractC0290c.m754b(AbstractC0290c.f1289a, 60);
            final Function1 function1 = this.f10089c;
            boolean zM18861f = c9663o2.m18861f(function1) | c9663o2.m18863h(screenshotItem);
            Object objM18834G = c9663o2.m18834G();
            C9664o0 c9664o0 = C9654l.f39858a;
            if (zM18861f || objM18834G == c9664o0) {
                objM18834G = new Function0() { // from class: com.samsung.android.app.settings.developermenu.DeveloperMenuScreenshotHistoryKt$ScreenshotHistoryDialog$3$1$1$1$1$1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        function1.invoke(Uri.parse("content://secmedia/media/" + screenshotItem.f10092a));
                        return Unit.f28134a;
                    }
                };
                c9663o2.m18852Z(objM18834G);
            }
            InterfaceC4519l interfaceC4519lM11934a = AbstractC4520m.m11934a(interfaceC4519lM754b, new C3665q(0, (Function0) objM18834G));
            float f11 = 8;
            InterfaceC4519l interfaceC4519lM749g = AbstractC0289b.m749g(interfaceC4519lM11934a, f11, 0.0f, 2);
            C4982s0 c4982s0M12409a = AbstractC4978q0.m12409a(AbstractC4961i.f23486a, c9663o2, 48);
            int i12 = c9663o2.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o2.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM749g, c9663o2);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o2.m18846T();
            if (c9663o2.f39892O) {
                c9663o2.m18867l(c1435i);
            } else {
                c9663o2.m18858c0();
            }
            C1432h c1432h = C1438j.f5803f;
            C9629d.m18755M(c4982s0M12409a, c1432h, c9663o2);
            C1432h c1432h2 = C1438j.f5802e;
            C9629d.m18755M(interfaceC9631d1M18868m, c1432h2, c9663o2);
            C1432h c1432h3 = C1438j.f5804g;
            if (c9663o2.f39892O || !AbstractC6405j.m14274b(c9663o2.m18834G(), Integer.valueOf(i12))) {
                AbstractC0073a.m173y(i12, c9663o2, i12, c1432h3);
            }
            C1432h c1432h4 = C1438j.f5801d;
            C9629d.m18755M(interfaceC4519lM11936c, c1432h4, c9663o2);
            long j11 = screenshotItem.f10093b;
            InterfaceC4519l interfaceC4519lM20427a = AbstractC11131jb.m20427a(AbstractC0290c.m759g(40), AbstractC6473e.m14376a(f11));
            long j12 = C7064p.f30206c;
            DeveloperMenuScreenshotHistoryKt.m5533a(j11, interfaceC4519lM20427a.mo11932d(new BorderModifierNodeElement(1, new C7056j0(j12), AbstractC7044d0.f30154a)), c9663o2, 0);
            AbstractC10752c.m20083a(AbstractC0290c.m762j(16), c9663o2);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            C4981s c4981sM12408a = AbstractC4977q.m12408a(C4508a.f22148X, c9663o2, 0);
            int i13 = c9663o2.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m2 = c9663o2.m18868m();
            InterfaceC4519l interfaceC4519lM11936c2 = AbstractC4520m.m11936c(layoutWeightElement, c9663o2);
            c9663o2.m18846T();
            if (c9663o2.f39892O) {
                c9663o2.m18867l(c1435i);
            } else {
                c9663o2.m18858c0();
            }
            C9629d.m18755M(c4981sM12408a, c1432h, c9663o2);
            C9629d.m18755M(interfaceC9631d1M18868m2, c1432h2, c9663o2);
            if (c9663o2.f39892O || !AbstractC6405j.m14274b(c9663o2.m18834G(), Integer.valueOf(i13))) {
                AbstractC0073a.m173y(i13, c9663o2, i13, c1432h3);
            }
            C9629d.m18755M(interfaceC4519lM11936c2, c1432h4, c9663o2);
            AbstractC8454v2.m17528b(screenshotItem.f10094c, null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o2, 0, 131070);
            List list = screenshotItem.f10095d;
            Object objM18834G2 = c9663o2.m18834G();
            if (objM18834G2 == c9664o0) {
                objM18834G2 = new Function1() { // from class: com.samsung.android.app.settings.developermenu.DeveloperMenuScreenshotHistoryKt$ScreenshotHistoryDialog$3$1$1$1$2$1$sceneNames$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        String it = (String) obj5;
                        AbstractC6405j.m14278f(it, "it");
                        return AbstractC2834b.m8493j("(", AbstractC12165o.m21655J(it, "cap_"), ")");
                    }
                };
                c9663o2.m18852Z(objM18834G2);
            }
            String strM15727O = AbstractC7332o.m15727O(list, null, null, null, (Function1) objM18834G2, 31);
            if (strM15727O.length() > 0) {
                c9663o2.m18843Q(695694299);
                AbstractC8454v2.m17528b(strM15727O, null, C7064p.f30208e, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o2, 384, 131066);
                c9663o = c9663o2;
                c9663o.m18871p(false);
            } else {
                c9663o2.m18843Q(695806395);
                AbstractC8454v2.m17528b("(unknown)", null, C7064p.f30207d, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o2, 390, 131066);
                c9663o = c9663o2;
                c9663o.m18871p(false);
            }
            c9663o.m18871p(true);
            c9663o.m18871p(true);
            AbstractC8468z0.m17534e(AbstractC0289b.m749g(C4516i.f22167a, f11, 0.0f, 2), (float) 0.5d, C7064p.m15306b(j12, 0.3f), c9663o, 438, 0);
            c9663o.m18871p(false);
        }
        return Unit.f28134a;
    }
}
