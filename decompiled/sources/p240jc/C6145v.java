package p240jc;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.MOCRLang;
import nc.C7532l;
import nc.C7536p;

/* JADX INFO: renamed from: jc.v */
/* JADX INFO: loaded from: classes.dex */
public final class C6145v extends AbstractC6134k {

    /* JADX INFO: renamed from: f */
    public final C6128e f27436f;

    public C6145v(C6132i c6132i, C7536p c7536p, C7532l c7532l, C6128e c6128e) {
        super(c6132i, c7536p, c7532l);
        if (c6128e == null) {
            throw new NullPointerException("target == null");
        }
        this.f27436f = c6128e;
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: a */
    public final String mo13900a() {
        C6128e c6128e = this.f27436f;
        return c6128e == null ? "????" : c6128e.m13910d();
    }

    @Override // p240jc.AbstractC6134k, p240jc.AbstractC6130g
    /* JADX INFO: renamed from: g */
    public final AbstractC6130g mo13903g(C6132i c6132i) {
        return new C6145v(c6132i, this.f27251c, this.f27252d, this.f27436f);
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: i */
    public final AbstractC6130g mo13902i(C7532l c7532l) {
        return new C6145v(this.f27250b, this.f27251c, c7532l, this.f27436f);
    }

    /* JADX INFO: renamed from: l */
    public final int m13921l() {
        return this.f27436f.m13909c() - m13909c();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m13922m() {
        return this.f27249a >= 0 && this.f27436f.f27249a >= 0;
    }

    /* JADX INFO: renamed from: n */
    public final C6145v m13923n(C6128e c6128e) {
        C6132i c6132i;
        C6132i c6132i2 = this.f27250b;
        switch (c6132i2.f27254a) {
            case MOCRLang.CYRILLIC /* 50 */:
                c6132i = AbstractC6133j.f27307Q;
                break;
            case 51:
                c6132i = AbstractC6133j.f27304P;
                break;
            case 52:
                c6132i = AbstractC6133j.f27313S;
                break;
            case MOCRLang.RUSSIAN /* 53 */:
                c6132i = AbstractC6133j.f27310R;
                break;
            case MOCRLang.SERBIAN /* 54 */:
                c6132i = AbstractC6133j.f27319U;
                break;
            case MOCRLang.UKRAINIAN /* 55 */:
                c6132i = AbstractC6133j.f27316T;
                break;
            case 56:
                c6132i = AbstractC6133j.f27325W;
                break;
            case 57:
                c6132i = AbstractC6133j.f27322V;
                break;
            case 58:
                c6132i = AbstractC6133j.f27331Y;
                break;
            case 59:
                c6132i = AbstractC6133j.f27328X;
                break;
            case 60:
                c6132i = AbstractC6133j.f27338a0;
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                c6132i = AbstractC6133j.f27334Z;
                break;
            default:
                throw new IllegalArgumentException("bogus opcode: " + c6132i2);
        }
        return new C6145v(c6132i, this.f27251c, this.f27252d, c6128e);
    }
}
