package p040c0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.Channel;
import p450t0.C9629d;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.InterfaceC9679t0;
import p450t0.InterfaceC9698z1;
import p474u9.AbstractC10326z6;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11304sd;

/* JADX INFO: renamed from: c0.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1279h {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f5305a = 0;

    static {
        Object obj = AbstractC1314y0.f5423a;
        AbstractC11304sd.m20561a(0.5f, 0.5f);
        AbstractC11247pd.m20526a(0.5f, 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC9698z1 m3013a(Object obj, C1304t0 c1304t0, InterfaceC1289m interfaceC1289m, String str, C9663o c9663o, int i11) {
        Object objM18834G = c9663o.m18834G();
        Object obj2 = C9654l.f39858a;
        if (objM18834G == obj2) {
            objM18834G = C9629d.m18748F(null, C9664o0.f39924f);
            c9663o.m18852Z(objM18834G);
        }
        InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) objM18834G;
        Object objM18834G2 = c9663o.m18834G();
        if (objM18834G2 == obj2) {
            objM18834G2 = new C1271d(obj, c1304t0, null);
            c9663o.m18852Z(objM18834G2);
        }
        C1271d c1271d = (C1271d) objM18834G2;
        InterfaceC9679t0 interfaceC9679t0M18751I = C9629d.m18751I(null, c9663o);
        InterfaceC9679t0 interfaceC9679t0M18751I2 = C9629d.m18751I(interfaceC1289m, c9663o);
        Object objM18834G3 = c9663o.m18834G();
        if (objM18834G3 == obj2) {
            objM18834G3 = AbstractC10326z6.m19579a(-1, 6, null);
            c9663o.m18852Z(objM18834G3);
        }
        Channel channel = (Channel) objM18834G3;
        boolean zM18863h = c9663o.m18863h(channel) | c9663o.m18863h(obj);
        Object objM18834G4 = c9663o.m18834G();
        if (zM18863h || objM18834G4 == obj2) {
            objM18834G4 = new C1275f(0, channel, obj);
            c9663o.m18852Z(objM18834G4);
        }
        C9629d.m18764e((Function0) objM18834G4, c9663o);
        boolean zM18863h2 = c9663o.m18863h(channel) | c9663o.m18863h(c1271d) | c9663o.m18861f(interfaceC9679t0M18751I2) | c9663o.m18861f(interfaceC9679t0M18751I);
        Object objM18834G5 = c9663o.m18834G();
        if (zM18863h2 || objM18834G5 == obj2) {
            Object c1277g = new C1277g(channel, c1271d, interfaceC9679t0M18751I2, interfaceC9679t0M18751I, null);
            c9663o.m18852Z(c1277g);
            objM18834G5 = c1277g;
        }
        C9629d.m18763d(channel, (Function2) objM18834G5, c9663o);
        InterfaceC9698z1 interfaceC9698z1 = (InterfaceC9698z1) interfaceC9679t0.getValue();
        return interfaceC9698z1 == null ? c1271d.f5271c : interfaceC9698z1;
    }
}
