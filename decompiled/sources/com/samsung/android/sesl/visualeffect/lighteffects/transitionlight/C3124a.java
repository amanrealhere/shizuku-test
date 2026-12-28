package com.samsung.android.sesl.visualeffect.lighteffects.transitionlight;

import android.graphics.PointF;
import aq.C0731e;
import com.samsung.android.app.settings.developermenu.ComposableSingletons$DeveloperMenuComponentKt;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectControl;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import p008a7.C0130f0;
import p024b1.AbstractC0977g;
import p273l0.C6470b;
import p273l0.C6472d;
import p299m1.AbstractC7044d0;
import p299m1.InterfaceC7052h0;
import p382q0.AbstractC8429p1;
import p382q0.AbstractC8445t1;
import p382q0.C8409k1;
import p382q0.C8449u1;
import p437s0.AbstractC9371j;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.InterfaceC9679t0;
import p545x9.AbstractC11726g0;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3124a implements Function3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18579a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18580b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18581c;

    public /* synthetic */ C3124a(int i11, Object obj, Object obj2) {
        this.f18579a = i11;
        this.f18580b = obj;
        this.f18581c = obj2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC7052h0 interfaceC7052h0M14375b;
        int i11 = this.f18579a;
        Object obj4 = this.f18581c;
        Object obj5 = this.f18580b;
        switch (i11) {
            case 0:
                return TransitionLightConfig.buildAnimationAttribute$lambda$1((TransitionLightConfig) obj5, (PointF) obj4, (VibeEffectControl) obj, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
            default:
                InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) obj5;
                Function1 function1 = (Function1) obj4;
                C8449u1 SingleChoiceSegmentedButtonRow = (C8449u1) obj;
                C9663o c9663o = (C9663o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                AbstractC6405j.m14278f(SingleChoiceSegmentedButtonRow, "$this$SingleChoiceSegmentedButtonRow");
                if ((iIntValue & 6) == 0) {
                    iIntValue |= c9663o.m18861f(SingleChoiceSegmentedButtonRow) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    Set setEntrySet = AbstractC7315c0.m15649c((Map) interfaceC9679t0.getValue(), new Comparator() { // from class: com.samsung.android.app.settings.developermenu.DeveloperMenuComponentKt$SegmentedRow$lambda$3$0$$inlined$compareBy$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj6, Object obj7) {
                            return AbstractC11726g0.m21021b(String.valueOf(obj6), String.valueOf(obj7));
                        }
                    }).entrySet();
                    AbstractC6405j.m14277e(setEntrySet, "<get-entries>(...)");
                    int i12 = 0;
                    for (Object obj6 : setEntrySet) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            AbstractC7333p.m15785o();
                            throw null;
                        }
                        Map.Entry entry = (Map.Entry) obj6;
                        float f11 = C8409k1.f35654a;
                        int size = ((Map) interfaceC9679t0.getValue()).size();
                        InterfaceC7052h0 interfaceC7052h0M17524a = AbstractC8445t1.m17524a(AbstractC9371j.f38490h, c9663o);
                        AbstractC6405j.m14276d(interfaceC7052h0M17524a, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
                        C6472d c6472d = (C6472d) interfaceC7052h0M17524a;
                        InterfaceC7052h0 interfaceC7052h0 = c6472d;
                        if (size != 1) {
                            if (i12 == 0) {
                                float f12 = (float) 0.0d;
                                interfaceC7052h0M14375b = C6472d.m14375b(c6472d, null, new C6470b(f12), new C6470b(f12), null, 9);
                            } else if (i12 == size - 1) {
                                float f13 = (float) 0.0d;
                                interfaceC7052h0M14375b = C6472d.m14375b(c6472d, new C6470b(f13), null, null, new C6470b(f13), 6);
                            } else {
                                interfaceC7052h0M14375b = AbstractC7044d0.f30154a;
                            }
                            interfaceC7052h0 = interfaceC7052h0M14375b;
                        }
                        InterfaceC7052h0 interfaceC7052h1 = interfaceC7052h0;
                        Object value = entry.getValue();
                        AbstractC6405j.m14277e(value, "<get-value>(...)");
                        boolean zBooleanValue = ((Boolean) value).booleanValue();
                        boolean zM18863h = c9663o.m18863h(entry) | c9663o.m18861f(function1);
                        Object objM18834G = c9663o.m18834G();
                        if (zM18863h || objM18834G == C9654l.f39858a) {
                            objM18834G = new C0130f0(entry, function1, interfaceC9679t0, 8);
                            c9663o.m18852Z(objM18834G);
                        }
                        ComposableSingletons$DeveloperMenuComponentKt.f10058a.getClass();
                        AbstractC8429p1.m17517a(SingleChoiceSegmentedButtonRow, zBooleanValue, (Function0) objM18834G, interfaceC7052h1, null, false, null, null, ComposableSingletons$DeveloperMenuComponentKt.f10059b, AbstractC0977g.m2520b(2040869507, new C0731e(10, entry), c9663o), c9663o, (iIntValue & 14) | 805306368);
                        i12 = i13;
                    }
                }
                return Unit.f28134a;
        }
    }
}
