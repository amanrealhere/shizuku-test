package cd;

import java.io.IOException;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;

/* JADX INFO: renamed from: cd.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1673p1 extends AbstractC13102g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6664a;

    /* JADX INFO: renamed from: b */
    public final boolean f6665b;

    public /* synthetic */ C1673p1(int i11, boolean z9) {
        this.f6664a = i11;
        this.f6665b = z9;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        switch (this.f6664a) {
            case 0:
                if (c5412a.mo3509g0() != EnumC5413b.NULL) {
                    return Double.valueOf(c5412a.mo3501L());
                }
                c5412a.mo3505W();
                return null;
            default:
                if (c5412a.mo3509g0() != EnumC5413b.NULL) {
                    return Float.valueOf((float) c5412a.mo3501L());
                }
                c5412a.mo3505W();
                return null;
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        switch (this.f6664a) {
            case 0:
                Number number = (Number) obj;
                if (number != null) {
                    double dDoubleValue = number.doubleValue();
                    if (this.f6665b) {
                        AbstractC1679r1.m3498a(dDoubleValue);
                    }
                    c5414c.mo3523J(dDoubleValue);
                } else {
                    c5414c.mo3536t();
                }
                break;
            default:
                Number numberValueOf = (Number) obj;
                if (numberValueOf != null) {
                    float fFloatValue = numberValueOf.floatValue();
                    if (this.f6665b) {
                        AbstractC1679r1.m3498a(fFloatValue);
                    }
                    if (!(numberValueOf instanceof Float)) {
                        numberValueOf = Float.valueOf(fFloatValue);
                    }
                    c5414c.mo3526P(numberValueOf);
                } else {
                    c5414c.mo3536t();
                }
                break;
        }
    }
}
