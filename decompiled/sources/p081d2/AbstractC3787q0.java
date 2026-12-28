package p081d2;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.C0562s0;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.C0020d0;
import p023b0.C0960d;
import p024b1.AbstractC0977g;
import p041c1.AbstractC1327l;
import p041c1.C1326k;
import p041c1.InterfaceC1325j;
import p077ct.C3542c;
import p085d6.C3939e;
import p085d6.InterfaceC3941g;
import p165g2.C5032a;
import p165g2.C5033b;
import p450t0.AbstractC9635e1;
import p450t0.C9620a2;
import p450t0.C9629d;
import p450t0.C9638f1;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.C9687w;
import p450t0.InterfaceC9679t0;
import p519w4.AbstractC10929b;

/* JADX INFO: renamed from: d2.q0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3787q0 {

    /* JADX INFO: renamed from: a */
    public static final C9687w f20151a = new C9687w(C3767l0.f20085c);

    /* JADX INFO: renamed from: b */
    public static final C9620a2 f20152b = new C9620a2(C3767l0.f20086d);

    /* JADX INFO: renamed from: c */
    public static final C9620a2 f20153c = new C9620a2(C3767l0.f20087e);

    /* JADX INFO: renamed from: d */
    public static final C9620a2 f20154d = new C9620a2(C3767l0.f20088f);

    /* JADX INFO: renamed from: e */
    public static final C9620a2 f20155e = new C9620a2(C3767l0.f20100s);

    /* JADX INFO: renamed from: f */
    public static final C9620a2 f20156f = new C9620a2(C3767l0.f20077H);

    /* JADX INFO: renamed from: a */
    public static final void m11118a(C3790r c3790r, Function2 function2, C9663o c9663o, int i11) {
        InterfaceC9679t0 interfaceC9679t0;
        boolean z9;
        c9663o.m18844R(1396852028);
        if ((((c9663o.m18863h(c3790r) ? 4 : 2) | i11 | (c9663o.m18863h(function2) ? 32 : 16)) & 19) == 18 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            Context context = c3790r.getContext();
            Object objM18834G = c9663o.m18834G();
            Object obj = C9654l.f39858a;
            if (objM18834G == obj) {
                objM18834G = C9629d.m18748F(new Configuration(context.getResources().getConfiguration()), C9664o0.f39924f);
                c9663o.m18852Z(objM18834G);
            }
            InterfaceC9679t0 interfaceC9679t1 = (InterfaceC9679t0) objM18834G;
            Object objM18834G2 = c9663o.m18834G();
            if (objM18834G2 == obj) {
                objM18834G2 = new C0960d(10, interfaceC9679t1);
                c9663o.m18852Z(objM18834G2);
            }
            c3790r.setConfigurationChangeObserver((Function1) objM18834G2);
            Object objM18834G3 = c9663o.m18834G();
            if (objM18834G3 == obj) {
                objM18834G3 = new C3810w0();
                c9663o.m18852Z(objM18834G3);
            }
            C3810w0 c3810w0 = (C3810w0) objM18834G3;
            C3762k viewTreeOwners = c3790r.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            InterfaceC3941g interfaceC3941g = viewTreeOwners.f20049b;
            Object objM18834G4 = c9663o.m18834G();
            if (objM18834G4 == obj) {
                Object parent = c3790r.getParent();
                AbstractC6405j.m14276d(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                LinkedHashMap linkedHashMap = null;
                String strValueOf = tag instanceof String ? (String) tag : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                String str = InterfaceC1325j.class.getSimpleName() + ':' + strValueOf;
                C3939e savedStateRegistry = interfaceC3941g.getSavedStateRegistry();
                Bundle bundleM11370a = savedStateRegistry.m11370a(str);
                if (bundleM11370a != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundleM11370a.keySet()) {
                        ArrayList parcelableArrayList = bundleM11370a.getParcelableArrayList(str2);
                        AbstractC6405j.m14276d(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                        linkedHashMap.put(str2, parcelableArrayList);
                        interfaceC9679t1 = interfaceC9679t1;
                    }
                }
                interfaceC9679t0 = interfaceC9679t1;
                C3770m c3770m = C3770m.f20111f;
                C9620a2 c9620a2 = AbstractC1327l.f5462a;
                C1326k c1326k = new C1326k(linkedHashMap, c3770m);
                try {
                    savedStateRegistry.m11372c(str, new C0562s0(2, c1326k));
                    z9 = true;
                } catch (IllegalArgumentException unused) {
                    z9 = false;
                }
                Object c3744f1 = new C3744f1(c1326k, new C3748g1(z9, savedStateRegistry, str));
                c9663o.m18852Z(c3744f1);
                objM18834G4 = c3744f1;
            } else {
                interfaceC9679t0 = interfaceC9679t1;
            }
            Object obj2 = (C3744f1) objM18834G4;
            boolean zM18863h = c9663o.m18863h(obj2);
            Object objM18834G5 = c9663o.m18834G();
            if (zM18863h || objM18834G5 == obj) {
                objM18834G5 = new C0960d(11, obj2);
                c9663o.m18852Z(objM18834G5);
            }
            C9629d.m18762c(Unit.f28134a, (Function1) objM18834G5, c9663o);
            Configuration configuration = (Configuration) interfaceC9679t0.getValue();
            Object objM18834G6 = c9663o.m18834G();
            if (objM18834G6 == obj) {
                objM18834G6 = new C5032a();
                c9663o.m18852Z(objM18834G6);
            }
            C5032a c5032a = (C5032a) objM18834G6;
            Object objM18834G7 = c9663o.m18834G();
            Object obj3 = objM18834G7;
            if (objM18834G7 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                c9663o.m18852Z(configuration2);
                obj3 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj3;
            Object objM18834G8 = c9663o.m18834G();
            if (objM18834G8 == obj) {
                objM18834G8 = new ComponentCallbacks2C3779o0(configuration3, c5032a);
                c9663o.m18852Z(objM18834G8);
            }
            ComponentCallbacks2C3779o0 componentCallbacks2C3779o0 = (ComponentCallbacks2C3779o0) objM18834G8;
            boolean zM18863h2 = c9663o.m18863h(context);
            Object objM18834G9 = c9663o.m18834G();
            if (zM18863h2 || objM18834G9 == obj) {
                objM18834G9 = new C3542c(5, context, componentCallbacks2C3779o0);
                c9663o.m18852Z(objM18834G9);
            }
            C9629d.m18762c(c5032a, (Function1) objM18834G9, c9663o);
            Object objM18834G10 = c9663o.m18834G();
            if (objM18834G10 == obj) {
                objM18834G10 = new C5033b();
                c9663o.m18852Z(objM18834G10);
            }
            C5033b c5033b = (C5033b) objM18834G10;
            Object objM18834G11 = c9663o.m18834G();
            if (objM18834G11 == obj) {
                objM18834G11 = new ComponentCallbacks2C3783p0(c5033b);
                c9663o.m18852Z(objM18834G11);
            }
            ComponentCallbacks2C3783p0 componentCallbacks2C3783p0 = (ComponentCallbacks2C3783p0) objM18834G11;
            boolean zM18863h3 = c9663o.m18863h(context);
            Object objM18834G12 = c9663o.m18834G();
            if (zM18863h3 || objM18834G12 == obj) {
                objM18834G12 = new C3542c(6, context, componentCallbacks2C3783p0);
                c9663o.m18852Z(objM18834G12);
            }
            C9629d.m18762c(c5033b, (Function1) objM18834G12, c9663o);
            AbstractC9635e1 abstractC9635e1 = AbstractC3740e1.f20022t;
            C9629d.m18761b(new C9638f1[]{f20151a.mo18739a((Configuration) interfaceC9679t0.getValue()), f20152b.mo18739a(context), AbstractC10929b.f43552a.mo18739a(viewTreeOwners.f20048a), f20155e.mo18739a(interfaceC3941g), AbstractC1327l.f5462a.mo18739a(obj2), f20156f.mo18739a(c3790r.getView()), f20153c.mo18739a(c5032a), f20154d.mo18739a(c5033b), abstractC9635e1.mo18739a(Boolean.valueOf(((Boolean) c9663o.m18866k(abstractC9635e1)).booleanValue() | c3790r.getScrollCaptureInProgress$ui_release()))}, AbstractC0977g.m2520b(1471621628, new C3771m0((Object) c3790r, (Object) c3810w0, (Object) function2, 0), c9663o), c9663o, 56);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0020d0(c3790r, function2, i11, 3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m11119b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
