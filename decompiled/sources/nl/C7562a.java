package nl;

import androidx.compose.foundation.layout.AbstractC0289b;
import androidx.compose.foundation.layout.AbstractC0290c;
import com.samsung.android.app.settings.developermenu.ComposableSingletons$DeveloperMenuActivityKt;
import com.samsung.android.app.settings.developermenu.ComposableSingletons$DeveloperMenuComponentKt;
import com.samsung.android.app.settings.developermenu.ComposableSingletons$DeveloperMenuScreenshotHistoryKt;
import com.samsung.android.app.settings.developermenu.DeveloperMenuActivityKt;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.SocialEntityExtractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.InterfaceC0035i0;
import p004a3.AbstractC0073a;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4969m;
import p163g0.C4970m0;
import p163g0.InterfaceC4984t0;
import p382q0.AbstractC8454v2;
import p450t0.C9629d;
import p450t0.C9663o;
import p450t0.InterfaceC9631d1;
import p474u9.AbstractC10128g6;
import p566xx.C12163m;

/* JADX INFO: renamed from: nl.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7562a implements Function3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31661a;

    public /* synthetic */ C7562a(int i11) {
        this.f31661a = i11;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i11 = this.f31661a;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                String id2 = (String) obj;
                String reason = (String) obj3;
                C12163m c12163m = SocialEntityExtractor.f17607b;
                AbstractC6405j.m14278f(id2, "id");
                AbstractC6405j.m14278f(reason, "reason");
                break;
            case 1:
                C4970m0 innerPadding = (C4970m0) obj;
                C9663o c9663o = (C9663o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ComposableSingletons$DeveloperMenuActivityKt composableSingletons$DeveloperMenuActivityKt = ComposableSingletons$DeveloperMenuActivityKt.f10048a;
                AbstractC6405j.m14278f(innerPadding, "innerPadding");
                if ((iIntValue & 6) == 0) {
                    iIntValue |= c9663o.m18861f(innerPadding) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    InterfaceC4519l interfaceC4519lM19371b = AbstractC10128g6.m19371b(AbstractC0289b.m746d(AbstractC0290c.f1290b, innerPadding), AbstractC10128g6.m19370a(c9663o));
                    InterfaceC0035i0 interfaceC0035i0M12398d = AbstractC4969m.m12398d(C4508a.f22151a, false);
                    int i12 = c9663o.f39893P;
                    InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
                    InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM19371b, c9663o);
                    InterfaceC1441k.f5830g.getClass();
                    C1435i c1435i = C1438j.f5799b;
                    c9663o.m18846T();
                    if (c9663o.f39892O) {
                        c9663o.m18867l(c1435i);
                    } else {
                        c9663o.m18858c0();
                    }
                    C9629d.m18755M(interfaceC0035i0M12398d, C1438j.f5803f, c9663o);
                    C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
                    C1432h c1432h = C1438j.f5804g;
                    if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i12))) {
                        AbstractC0073a.m173y(i12, c9663o, i12, c1432h);
                    }
                    C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
                    DeveloperMenuActivityKt.m5509f(c9663o, 0);
                    c9663o.m18871p(true);
                }
                break;
            case 2:
                InterfaceC4984t0 TextButton = (InterfaceC4984t0) obj;
                C9663o c9663o2 = (C9663o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ComposableSingletons$DeveloperMenuActivityKt composableSingletons$DeveloperMenuActivityKt2 = ComposableSingletons$DeveloperMenuActivityKt.f10048a;
                AbstractC6405j.m14278f(TextButton, "$this$TextButton");
                if ((iIntValue2 & 17) == 16 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                } else {
                    AbstractC8454v2.m17528b("Close", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o2, 6, 131070);
                }
                break;
            case 3:
                InterfaceC4984t0 TextButton2 = (InterfaceC4984t0) obj;
                C9663o c9663o3 = (C9663o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ComposableSingletons$DeveloperMenuActivityKt composableSingletons$DeveloperMenuActivityKt3 = ComposableSingletons$DeveloperMenuActivityKt.f10048a;
                AbstractC6405j.m14278f(TextButton2, "$this$TextButton");
                if ((iIntValue3 & 17) == 16 && c9663o3.m18879x()) {
                    c9663o3.m18838L();
                } else {
                    AbstractC8454v2.m17528b("Confirm", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o3, 6, 131070);
                }
                break;
            case 4:
                InterfaceC4984t0 TextButton3 = (InterfaceC4984t0) obj;
                C9663o c9663o4 = (C9663o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ComposableSingletons$DeveloperMenuActivityKt composableSingletons$DeveloperMenuActivityKt4 = ComposableSingletons$DeveloperMenuActivityKt.f10048a;
                AbstractC6405j.m14278f(TextButton3, "$this$TextButton");
                if ((iIntValue4 & 17) == 16 && c9663o4.m18879x()) {
                    c9663o4.m18838L();
                } else {
                    AbstractC8454v2.m17528b("Dismiss", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o4, 6, 131070);
                }
                break;
            case 5:
                InterfaceC4984t0 ElevatedButton = (InterfaceC4984t0) obj;
                C9663o c9663o5 = (C9663o) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ComposableSingletons$DeveloperMenuComponentKt composableSingletons$DeveloperMenuComponentKt = ComposableSingletons$DeveloperMenuComponentKt.f10058a;
                AbstractC6405j.m14278f(ElevatedButton, "$this$ElevatedButton");
                if ((iIntValue5 & 17) == 16 && c9663o5.m18879x()) {
                    c9663o5.m18838L();
                } else {
                    AbstractC8454v2.m17528b("Click", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o5, 6, 131070);
                }
                break;
            default:
                InterfaceC4984t0 TextButton4 = (InterfaceC4984t0) obj;
                C9663o c9663o6 = (C9663o) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ComposableSingletons$DeveloperMenuScreenshotHistoryKt composableSingletons$DeveloperMenuScreenshotHistoryKt = ComposableSingletons$DeveloperMenuScreenshotHistoryKt.f10061a;
                AbstractC6405j.m14278f(TextButton4, "$this$TextButton");
                if ((iIntValue6 & 17) == 16 && c9663o6.m18879x()) {
                    c9663o6.m18838L();
                } else {
                    AbstractC8454v2.m17528b("Close", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o6, 6, 131070);
                }
                break;
        }
        return unit;
    }
}
