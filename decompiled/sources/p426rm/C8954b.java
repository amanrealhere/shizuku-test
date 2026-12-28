package p426rm;

import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$Build$VERSION;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkImageObjectRemover;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjRemover;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjectExtractor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0921r1;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p263kd.C6359a;
import p457t9.C9781v;
import p545x9.AbstractC11960z6;
import p593yq.C12832l;
import p618zq.C13172c;

/* JADX INFO: renamed from: rm.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8954b implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37263a;

    public /* synthetic */ C8954b(int i11) {
        this.f37263a = i11;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x022e  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Configuration.RuneDefined runeDefinedM6901s0;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q;
        boolean z9;
        Configuration.RuneDefined runeDefinedM6908z0;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q2;
        Configuration.RuneDefined runeDefinedM6801g0;
        Configuration.AiSelectConfiguration aiSelectConfigurationM6774O;
        Configuration.RuneDefined runeDefinedM6802h0;
        Configuration.AiSelectConfiguration aiSelectConfigurationM6774O2;
        Configuration.RuneDefined runeDefinedM6906x0;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q3;
        Configuration.RuneDefined runeDefinedM6902t0;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q4;
        Configuration.RuneDefined runeDefinedM6886D0;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q5;
        Configuration.RuneDefined runeDefinedM6891I0;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q6;
        Configuration.RuneDefined runeDefinedM6890H0;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q7;
        Configuration.RuneDefined runeDefinedM6889G0;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q8;
        Configuration.RuneDefined runeDefinedM6903u0;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q9;
        Configuration.RuneDefined runeDefinedM6898p0;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q10;
        Configuration.RuneDefined runeDefinedM6900r0;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q11;
        switch (this.f37263a) {
            case 0:
                return VexFwkImageObjectRemover.supportedModes_delegate$lambda$13();
            case 1:
                return Boolean.valueOf(VexFwkObjRemover.isAvailable_delegate$lambda$9());
            case 2:
                return VexFwkObjRemover.supportedModes_delegate$lambda$11();
            case 3:
                return Boolean.valueOf(VexFwkObjectExtractor.isContourSupported_delegate$lambda$16());
            case 4:
                C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
                C6237f c6237f = AbstractC0899k0.f3948a;
                AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(ExecutorC6236e.f27668c, c0921r1M2363e));
                C12832l c12832l = C12832l.f47463a;
                if (C12832l.f47478p == null) {
                    AbstractC6405j.m14283k("attestationRepository");
                    throw null;
                }
                if (C12832l.f47477o != null) {
                    return new C13172c(new C6359a(17));
                }
                AbstractC6405j.m14283k("authRepository");
                throw null;
            case 5:
                return new C9781v();
            case 6:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6386e() && Rune.f12999E);
            case 7:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6383b());
            case 8:
                Rune rune = Rune.f13043a;
                boolean z11 = Rune.f13046b;
                Configuration configuration = Rune.f13011K;
                if (configuration == null || (screenAiEngineConfigurationM6776Q = configuration.m6776Q()) == null || (runeDefinedM6901s0 = screenAiEngineConfigurationM6776Q.m6901s0()) == null) {
                    runeDefinedM6901s0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune.getClass();
                return Boolean.valueOf(Rune.m6382a(z11, runeDefinedM6901s0));
            case 9:
                Rune.f13043a.getClass();
                if (!Rune.m6396o()) {
                    Configuration configuration2 = Rune.f13011K;
                    if (configuration2 == null || (screenAiEngineConfigurationM6776Q2 = configuration2.m6776Q()) == null || (runeDefinedM6908z0 = screenAiEngineConfigurationM6776Q2.m6908z0()) == null) {
                        runeDefinedM6908z0 = Configuration.RuneDefined.UNRECOGNIZED;
                    }
                    z9 = Rune.m6382a(true, runeDefinedM6908z0);
                }
                return Boolean.valueOf(z9);
            case 10:
                Rune rune2 = Rune.f13043a;
                return Boolean.FALSE;
            case 11:
                Rune rune3 = Rune.f13043a;
                Configuration configuration3 = Rune.f13011K;
                if (configuration3 == null || (aiSelectConfigurationM6774O = configuration3.m6774O()) == null || (runeDefinedM6801g0 = aiSelectConfigurationM6774O.m6801g0()) == null) {
                    runeDefinedM6801g0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune3.getClass();
                return Boolean.valueOf(Rune.m6382a(false, runeDefinedM6801g0));
            case 12:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6386e());
            case 13:
                Rune rune4 = Rune.f13043a;
                Configuration configuration4 = Rune.f13011K;
                if (configuration4 == null || (aiSelectConfigurationM6774O2 = configuration4.m6774O()) == null || (runeDefinedM6802h0 = aiSelectConfigurationM6774O2.m6802h0()) == null) {
                    runeDefinedM6802h0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune4.getClass();
                return Boolean.valueOf(Rune.m6382a(false, runeDefinedM6802h0));
            case 14:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6383b());
            case 15:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6386e());
            case 16:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6383b());
            case 17:
                Rune rune5 = Rune.f13043a;
                Configuration configuration5 = Rune.f13011K;
                if (configuration5 == null || (screenAiEngineConfigurationM6776Q3 = configuration5.m6776Q()) == null || (runeDefinedM6906x0 = screenAiEngineConfigurationM6776Q3.m6906x0()) == null) {
                    runeDefinedM6906x0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune5.getClass();
                return Boolean.valueOf(Rune.m6382a(true, runeDefinedM6906x0));
            case 18:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6386e());
            case 19:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6386e());
            case 20:
                Rune rune6 = Rune.f13043a;
                Configuration configuration6 = Rune.f13011K;
                if (configuration6 == null || (screenAiEngineConfigurationM6776Q4 = configuration6.m6776Q()) == null || (runeDefinedM6902t0 = screenAiEngineConfigurationM6776Q4.m6902t0()) == null) {
                    runeDefinedM6902t0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune6.getClass();
                return Boolean.valueOf(Rune.m6382a(true, runeDefinedM6902t0));
            case 21:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6383b());
            case 22:
                Rune.f13043a.getClass();
                return Boolean.valueOf(Rune.m6383b());
            case 23:
                Rune rune7 = Rune.f13043a;
                Configuration configuration7 = Rune.f13011K;
                if (configuration7 == null || (screenAiEngineConfigurationM6776Q5 = configuration7.m6776Q()) == null || (runeDefinedM6886D0 = screenAiEngineConfigurationM6776Q5.m6886D0()) == null) {
                    runeDefinedM6886D0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune7.getClass();
                return Boolean.valueOf(Rune.m6382a(false, runeDefinedM6886D0) && Rune.m6383b());
            case 24:
                Rune rune8 = Rune.f13043a;
                String str = Rune.f13009J;
                z9 = (str == null || str.length() == 0 || Integer.parseInt(str) < 20271) ? false : true;
                Configuration configuration8 = Rune.f13011K;
                if (configuration8 == null || (screenAiEngineConfigurationM6776Q6 = configuration8.m6776Q()) == null || (runeDefinedM6891I0 = screenAiEngineConfigurationM6776Q6.m6891I0()) == null) {
                    runeDefinedM6891I0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune8.getClass();
                return Boolean.valueOf(Rune.m6382a(z9, runeDefinedM6891I0));
            case 25:
                Rune rune9 = Rune.f13043a;
                z9 = SepWrapper$Build$VERSION.m6645a() >= 180500;
                Configuration configuration9 = Rune.f13011K;
                if (configuration9 == null || (screenAiEngineConfigurationM6776Q7 = configuration9.m6776Q()) == null || (runeDefinedM6890H0 = screenAiEngineConfigurationM6776Q7.m6890H0()) == null) {
                    runeDefinedM6890H0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune9.getClass();
                return Boolean.valueOf(Rune.m6382a(z9, runeDefinedM6890H0));
            case 26:
                Rune rune10 = Rune.f13043a;
                Configuration configuration10 = Rune.f13011K;
                if (configuration10 == null || (screenAiEngineConfigurationM6776Q8 = configuration10.m6776Q()) == null || (runeDefinedM6889G0 = screenAiEngineConfigurationM6776Q8.m6889G0()) == null) {
                    runeDefinedM6889G0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune10.getClass();
                return Boolean.valueOf(Rune.m6382a(true, runeDefinedM6889G0));
            case 27:
                Rune rune11 = Rune.f13043a;
                Configuration configuration11 = Rune.f13011K;
                if (configuration11 == null || (screenAiEngineConfigurationM6776Q9 = configuration11.m6776Q()) == null || (runeDefinedM6903u0 = screenAiEngineConfigurationM6776Q9.m6903u0()) == null) {
                    runeDefinedM6903u0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune11.getClass();
                return Boolean.valueOf(Rune.m6382a(false, runeDefinedM6903u0));
            case 28:
                Rune rune12 = Rune.f13043a;
                boolean z12 = Rune.f13052d;
                Configuration configuration12 = Rune.f13011K;
                if (configuration12 == null || (screenAiEngineConfigurationM6776Q10 = configuration12.m6776Q()) == null || (runeDefinedM6898p0 = screenAiEngineConfigurationM6776Q10.m6898p0()) == null) {
                    runeDefinedM6898p0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune12.getClass();
                return Boolean.valueOf(Rune.m6382a(z12, runeDefinedM6898p0));
            default:
                Rune rune13 = Rune.f13043a;
                boolean z13 = Rune.f13049c;
                Configuration configuration13 = Rune.f13011K;
                if (configuration13 == null || (screenAiEngineConfigurationM6776Q11 = configuration13.m6776Q()) == null || (runeDefinedM6900r0 = screenAiEngineConfigurationM6776Q11.m6900r0()) == null) {
                    runeDefinedM6900r0 = Configuration.RuneDefined.UNRECOGNIZED;
                }
                rune13.getClass();
                return Boolean.valueOf(Rune.m6382a(z13, runeDefinedM6900r0));
        }
    }
}
