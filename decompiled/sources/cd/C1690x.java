package cd;

import gd.C5130a;
import java.util.Calendar;
import java.util.GregorianCalendar;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.EnumC13098e0;
import p610zc.InterfaceC13104h0;

/* JADX INFO: renamed from: cd.x */
/* JADX INFO: loaded from: classes.dex */
public final class C1690x implements InterfaceC13104h0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6712a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6713b;

    public /* synthetic */ C1690x(int i11, Object obj) {
        this.f6712a = i11;
        this.f6713b = obj;
    }

    @Override // p610zc.InterfaceC13104h0
    /* JADX INFO: renamed from: a */
    public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
        switch (this.f6712a) {
            case 0:
                if (c5130a.getRawType() == Number.class) {
                    return (C1694z) this.f6713b;
                }
                return null;
            case 1:
                if (c5130a.getRawType() == Object.class) {
                    return new C1630b0(c13107k, (EnumC13098e0) this.f6713b);
                }
                return null;
            default:
                Class rawType = c5130a.getRawType();
                if (rawType == Calendar.class || rawType == GregorianCalendar.class) {
                    return (C1656k) this.f6713b;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f6712a) {
            case 2:
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((C1656k) this.f6713b) + "]";
            default:
                return super.toString();
        }
    }
}
