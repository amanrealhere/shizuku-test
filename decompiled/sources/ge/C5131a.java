package ge;

import ee.AbstractC4251r;
import ee.AbstractC4254u;
import ee.C4258y;
import ee.C4259z;
import ee.EnumC4252s;
import p004a3.C0080h;

/* JADX INFO: renamed from: ge.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5131a extends AbstractC4251r {

    /* JADX INFO: renamed from: e */
    public static final AbstractC4254u[] f24060e = {new C4258y(), new C4259z()};

    /* JADX INFO: renamed from: b */
    public final String f24061b;

    /* JADX INFO: renamed from: c */
    public final EnumC5134d f24062c;

    /* JADX INFO: renamed from: d */
    public final C0080h f24063d;

    public C5131a(C0080h c0080h, EnumC5134d enumC5134d) {
        super(EnumC4252s.PAYMENT);
        this.f24062c = enumC5134d;
        this.f24063d = c0080h;
        this.f24061b = (String) c0080h.f202b;
    }

    @Override // ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public final String mo11723a() {
        return this.f24061b;
    }

    /* JADX INFO: renamed from: d */
    public final EnumC5133c m12602d() {
        EnumC5133c enumC5133c = EnumC5133c.SAMSUNG_PAY_INDONESIA;
        EnumC5134d enumC5134d = this.f24062c;
        if (enumC5133c.m12606a(enumC5134d)) {
            return enumC5133c;
        }
        EnumC5133c enumC5133c2 = EnumC5133c.SAMSUNG_PAY_INDIA;
        if (enumC5133c2.m12606a(enumC5134d)) {
            return enumC5133c2;
        }
        EnumC5133c enumC5133c3 = EnumC5133c.PIX;
        return enumC5133c3.m12606a(enumC5134d) ? enumC5133c3 : EnumC5133c.OTHER;
    }
}
