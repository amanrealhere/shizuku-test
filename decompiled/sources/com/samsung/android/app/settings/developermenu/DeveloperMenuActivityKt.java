package com.samsung.android.app.settings.developermenu;

import ai.C0260c;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageInfo;
import androidx.compose.foundation.layout.AbstractC0289b;
import androidx.compose.foundation.layout.AbstractC0290c;
import androidx.fragment.app.C0421a1;
import aq.C0731e;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindPolicy;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindPolicyManager;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import ng.C7548a;
import p004a3.AbstractC0073a;
import p021ay.C0934w;
import p024b1.AbstractC0977g;
import p024b1.C0972b;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p078d.AbstractC3623f;
import p078d.C3618a;
import p078d.C3620c;
import p078d.C3621d;
import p078d.C3624g;
import p081d2.AbstractC3787q0;
import p133f.InterfaceC4452i;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.C4509b;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4961i;
import p163g0.AbstractC4977q;
import p163g0.C4949d;
import p163g0.C4981s;
import p302m4.C7152d;
import p382q0.AbstractC8454v2;
import p382q0.AbstractC8468z0;
import p395qg.C8572a;
import p395qg.C8575d;
import p395qg.C8578g;
import p395qg.C8581j;
import p395qg.C8582k;
import p395qg.C8583l;
import p395qg.C8586o;
import p450t0.AbstractC9635e1;
import p450t0.C9622b0;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.InterfaceC9631d1;
import p450t0.InterfaceC9679t0;
import p462tu.C9887a;
import p474u9.AbstractC10289w;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\t²\u0006\u000e\u0010\u0001\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0002\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0004\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\n@\nX\u008a\u008e\u0002"}, m14256d2 = {"", "restartDialog", "screenshotHistoryDialog", "Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindPolicyManager;", "rewindPolicyManager", "Lkotlin/Pair;", "", "Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindPolicy;", "shownPolicy", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 2, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class DeveloperMenuActivityKt {

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class EntriesMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ C9887a f10064a = AbstractC11664aa.m20951a(Configuration.RuneDefined.values());

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ C9887a f10065b = AbstractC11664aa.m20951a(Configuration.OcrSolution.values());

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ C9887a f10066c = AbstractC11664aa.m20951a(Configuration.TableSolution.values());

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ C9887a f10067d = AbstractC11664aa.m20951a(Configuration.ObjectExtractionSolution.values());

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ C9887a f10068e = AbstractC11664aa.m20951a(Configuration.SmallVisionLanguageModel.values());

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ C9887a f10069f = AbstractC11664aa.m20951a(Configuration.MultimodalInferenceSolution.values());
    }

    /* JADX INFO: renamed from: a */
    public static final void m5504a(Function0 function0, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(-1633499468);
        if ((i11 & 1) == 0 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            ConfigurationRepository.f12930a.getClass();
            Configuration.AiSelectVIConfiguration aiSelectVIConfigurationM6775P = ConfigurationRepository.m6266d().m6775P();
            Configuration.AiSelectConfiguration aiSelectConfigurationM6774O = ConfigurationRepository.m6266d().m6774O();
            DeveloperMenuComponentKt.m5522d("AI SELECT", c9663o, 6);
            DeveloperMenuComponentKt.m5520b(AbstractC0977g.m2520b(-1546259154, new C0260c(1, aiSelectVIConfigurationM6775P, aiSelectConfigurationM6774O), c9663o), c9663o, 6);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8575d(function0, i11, 2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5505b(Function0 function0, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(1048436550);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            ConfigurationRepository.f12930a.getClass();
            Configuration.AiSelectConfiguration aiSelectConfigurationM6774O = ConfigurationRepository.m6266d().m6774O();
            Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q = ConfigurationRepository.m6266d().m6776Q();
            DeveloperMenuComponentKt.m5522d("AUTO_HIGHLIGHT", c9663o, 6);
            DeveloperMenuComponentKt.m5520b(AbstractC0977g.m2520b(1569416844, new C8578g(screenAiEngineConfigurationM6776Q, function0, aiSelectConfigurationM6774O, 2), c9663o), c9663o, 6);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8575d(function0, i11, 4);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5506c(Function0 function0, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(-931166718);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            ConfigurationRepository.f12930a.getClass();
            Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q = ConfigurationRepository.m6266d().m6776Q();
            DeveloperMenuComponentKt.m5522d("BARCODE_DETECTION", c9663o, 6);
            DeveloperMenuComponentKt.m5520b(AbstractC0977g.m2520b(1875931388, new C8583l(screenAiEngineConfigurationM6776Q, function0, 0), c9663o), c9663o, 6);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8575d(function0, i11, 6);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m5507d(Function0 function0, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(-1935605508);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            ConfigurationRepository.f12930a.getClass();
            Configuration.AiSelectConfiguration aiSelectConfigurationM6774O = ConfigurationRepository.m6266d().m6774O();
            Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q = ConfigurationRepository.m6266d().m6776Q();
            DeveloperMenuComponentKt.m5522d("BOUNDARY_DETECTION", c9663o, 6);
            DeveloperMenuComponentKt.m5520b(AbstractC0977g.m2520b(-814910142, new C8578g(screenAiEngineConfigurationM6776Q, function0, aiSelectConfigurationM6774O, 4), c9663o), c9663o, 6);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8575d(function0, i11, 8);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m5508e(Function0 function0, C9663o c9663o, int i11) throws Throwable {
        Object obj;
        Object obj2;
        Object obj3;
        c9663o.m18844R(-1111686008);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            AbstractC9635e1 abstractC9635e1 = AbstractC3787q0.f20152b;
            Context context = (Context) c9663o.m18866k(abstractC9635e1);
            ConfigurationRepository.f12930a.getClass();
            Configuration.AiSelectConfiguration aiSelectConfigurationM6774O = ConfigurationRepository.m6266d().m6774O();
            Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q = ConfigurationRepository.m6266d().m6776Q();
            Intent intent = new Intent("com.sec.android.app.myfiles.CREATE_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("application/zip");
            intent.putExtra("android.intent.extra.TITLE", "capture.zip");
            intent.addFlags(1);
            Object c0421a1 = new C0421a1(2);
            boolean zM18863h = c9663o.m18863h(context);
            Object objM18834G = c9663o.m18834G();
            Object obj4 = C9654l.f39858a;
            if (zM18863h || objM18834G == obj4) {
                objM18834G = new C8581j(context, 0);
                c9663o.m18852Z(objM18834G);
            }
            C9629d.m18751I(c0421a1, c9663o);
            Object objM18751I = C9629d.m18751I((Function1) objM18834G, c9663o);
            Object obj5 = (String) AbstractC10289w.m19553b(new Object[0], null, C3621d.f19566c, c9663o, 3072, 6);
            InterfaceC4452i interfaceC4452i = (InterfaceC4452i) c9663o.m18866k(AbstractC3623f.f19570a);
            if (interfaceC4452i == null) {
                c9663o.m18843Q(1006590171);
                Object baseContext = (Context) c9663o.m18866k(abstractC9635e1);
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        baseContext = null;
                        break;
                    } else if (baseContext instanceof InterfaceC4452i) {
                        break;
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
                interfaceC4452i = (InterfaceC4452i) baseContext;
            } else {
                c9663o.m18843Q(1006589303);
            }
            c9663o.m18871p(false);
            if (interfaceC4452i == null) {
                throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
            }
            Object objMo1349c = interfaceC4452i.mo1349c();
            Object objM18834G2 = c9663o.m18834G();
            if (objM18834G2 == obj4) {
                objM18834G2 = new C3618a();
                c9663o.m18852Z(objM18834G2);
            }
            C3618a c3618a = (C3618a) objM18834G2;
            Object objM18834G3 = c9663o.m18834G();
            if (objM18834G3 == obj4) {
                objM18834G3 = new C3624g(c3618a);
                c9663o.m18852Z(objM18834G3);
            }
            C3624g c3624g = (C3624g) objM18834G3;
            boolean zM18863h2 = c9663o.m18863h(c3618a) | c9663o.m18863h(objMo1349c) | c9663o.m18861f(obj5) | c9663o.m18863h(c0421a1) | c9663o.m18861f(objM18751I);
            Object objM18834G4 = c9663o.m18834G();
            if (zM18863h2 || objM18834G4 == obj4) {
                Object c3620c = new C3620c(c3618a, objMo1349c, obj5, c0421a1, objM18751I, 0);
                obj = objMo1349c;
                obj2 = obj5;
                obj3 = c0421a1;
                c9663o.m18852Z(c3620c);
                objM18834G4 = c3620c;
            } else {
                obj = objMo1349c;
                obj2 = obj5;
                obj3 = c0421a1;
            }
            Function1 function1 = (Function1) objM18834G4;
            boolean zM18861f = c9663o.m18861f(obj3) | c9663o.m18861f(obj2) | c9663o.m18861f(obj);
            Object objM18834G5 = c9663o.m18834G();
            if (zM18861f || objM18834G5 == obj4) {
                objM18834G5 = new C9622b0(function1);
                c9663o.m18852Z(objM18834G5);
            }
            DeveloperMenuComponentKt.m5522d("Common", c9663o, 6);
            DeveloperMenuComponentKt.m5520b(AbstractC0977g.m2520b(929988610, new C8582k(aiSelectConfigurationM6774O, function0, screenAiEngineConfigurationM6776Q, context, c3624g, intent), c9663o), c9663o, 6);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8575d(function0, i11, 5);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m5509f(C9663o c9663o, int i11) {
        c9663o.m18844R(1811017018);
        if (i11 == 0 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            Object objM18834G = c9663o.m18834G();
            C9664o0 c9664o0 = C9654l.f39858a;
            if (objM18834G == c9664o0) {
                objM18834G = C9629d.m18748F(Boolean.FALSE, C9664o0.f39924f);
                c9663o.m18852Z(objM18834G);
            }
            InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) objM18834G;
            Object objM18834G2 = c9663o.m18834G();
            if (objM18834G2 == c9664o0) {
                objM18834G2 = new C8572a(interfaceC9679t0, 0);
                c9663o.m18852Z(objM18834G2);
            }
            Function0 function0 = (Function0) objM18834G2;
            Object objM18834G3 = c9663o.m18834G();
            if (objM18834G3 == c9664o0) {
                objM18834G3 = new C8572a(interfaceC9679t0, 3);
                c9663o.m18852Z(objM18834G3);
            }
            Function0 function1 = (Function0) objM18834G3;
            InterfaceC4519l interfaceC4519lM749g = AbstractC0289b.m749g(C4516i.f22167a, 8, 0.0f, 2);
            C4949d c4949d = AbstractC4961i.f23486a;
            C4981s c4981sM12408a = AbstractC4977q.m12408a(C4508a.f22148X, c9663o, 0);
            int i12 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM749g, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(c4981sM12408a, C1438j.f5803f, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i12))) {
                AbstractC0073a.m173y(i12, c9663o, i12, c1432h);
            }
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            m5506c(function0, c9663o, 6);
            m5507d(function0, c9663o, 6);
            m5511h(function0, c9663o, 6);
            m5518o(function0, c9663o, 6);
            m5517n(function0, c9663o, 6);
            m5513j(function0, c9663o, 6);
            m5505b(function0, c9663o, 6);
            m5512i(function0, c9663o, 6);
            m5504a(function0, c9663o, 6);
            m5516m(function0, c9663o, 6);
            m5508e(function0, c9663o, 6);
            m5515l(c9663o, 0);
            m5510g(c9663o, 0);
            c9663o.m18871p(true);
            if (((Boolean) interfaceC9679t0.getValue()).booleanValue()) {
                c9663o.m18843Q(-1370367240);
                m5514k(function1, c9663o, 6);
            } else {
                c9663o.m18843Q(-1374460728);
            }
            c9663o.m18871p(false);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0934w(i11, 21);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m5510g(C9663o c9663o, int i11) {
        C9663o c9663o2 = c9663o;
        c9663o2.m18844R(1105124846);
        if (i11 == 0 && c9663o2.m18879x()) {
            c9663o2.m18838L();
        } else {
            PackageInfo packageInfoM6308d = DeviceUtils.m6308d((Context) c9663o2.m18866k(AbstractC3787q0.f20152b));
            float f11 = 10;
            InterfaceC4519l interfaceC4519lM748f = AbstractC0289b.m748f(AbstractC0290c.f1289a, f11, f11);
            C4509b c4509b = C4508a.f22149Y;
            C4949d c4949d = AbstractC4961i.f23486a;
            C4981s c4981sM12408a = AbstractC4977q.m12408a(c4509b, c9663o2, 48);
            int i12 = c9663o2.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o2.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM748f, c9663o2);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o2.m18846T();
            if (c9663o2.f39892O) {
                c9663o2.m18867l(c1435i);
            } else {
                c9663o2.m18858c0();
            }
            C9629d.m18755M(c4981sM12408a, C1438j.f5803f, c9663o2);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o2);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o2.f39892O || !AbstractC6405j.m14274b(c9663o2.m18834G(), Integer.valueOf(i12))) {
                AbstractC0073a.m173y(i12, c9663o2, i12, c1432h);
            }
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o2);
            AbstractC8454v2.m17528b(String.valueOf(packageInfoM6308d != null ? packageInfoM6308d.packageName : null), null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o2, 0, 131070);
            c9663o2 = c9663o;
            AbstractC8454v2.m17528b(AbstractC2834b.m8492i("v", packageInfoM6308d != null ? packageInfoM6308d.versionName : null), null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o2, 0, 131070);
            c9663o2.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o2.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0934w(i11, 20);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m5511h(Function0 function0, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(-713457986);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            ConfigurationRepository.f12930a.getClass();
            Configuration.AiSelectConfiguration aiSelectConfigurationM6774O = ConfigurationRepository.m6266d().m6774O();
            Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q = ConfigurationRepository.m6266d().m6776Q();
            DeveloperMenuComponentKt.m5522d("IMAGE_CLIPPING", c9663o, 6);
            DeveloperMenuComponentKt.m5520b(AbstractC0977g.m2520b(-192477692, new C8578g(screenAiEngineConfigurationM6776Q, function0, aiSelectConfigurationM6774O, 5), c9663o), c9663o, 6);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8575d(function0, i11, 0);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m5512i(Function0 function0, C9663o c9663o, int i11) throws Throwable {
        Function0 function1;
        c9663o.m18844R(708917094);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
            function1 = function0;
        } else {
            ConfigurationRepository.f12930a.getClass();
            Configuration.AiSelectConfiguration aiSelectConfigurationM6774O = ConfigurationRepository.m6266d().m6774O();
            Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q = ConfigurationRepository.m6266d().m6776Q();
            Object objM18834G = c9663o.m18834G();
            C9664o0 c9664o0 = C9654l.f39858a;
            if (objM18834G == c9664o0) {
                objM18834G = C9629d.m18748F(Boolean.FALSE, C9664o0.f39924f);
                c9663o.m18852Z(objM18834G);
            }
            InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) objM18834G;
            Object objM18834G2 = c9663o.m18834G();
            if (objM18834G2 == c9664o0) {
                objM18834G2 = new C8572a(interfaceC9679t0, 4);
                c9663o.m18852Z(objM18834G2);
            }
            Function0 function2 = (Function0) objM18834G2;
            Object objM18834G3 = c9663o.m18834G();
            if (objM18834G3 == c9664o0) {
                objM18834G3 = new C8572a(interfaceC9679t0, 5);
                c9663o.m18852Z(objM18834G3);
            }
            DeveloperMenuComponentKt.m5522d("MULTIMODAL_INFERENCE", c9663o, 6);
            function1 = function0;
            DeveloperMenuComponentKt.m5520b(AbstractC0977g.m2520b(-339627476, new C8582k(screenAiEngineConfigurationM6776Q, function1, aiSelectConfigurationM6774O, (Function0) objM18834G3, function2, interfaceC9679t0), c9663o), c9663o, 6);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8575d(function1, i11, 9);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m5513j(Function0 function0, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(1442007175);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            ConfigurationRepository.f12930a.getClass();
            Configuration.AiSelectConfiguration aiSelectConfigurationM6774O = ConfigurationRepository.m6266d().m6774O();
            Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q = ConfigurationRepository.m6266d().m6776Q();
            DeveloperMenuComponentKt.m5522d("OBJECT_DETECTION", c9663o, 6);
            DeveloperMenuComponentKt.m5520b(AbstractC0977g.m2520b(-407103923, new C8578g(screenAiEngineConfigurationM6776Q, function0, aiSelectConfigurationM6774O, 0), c9663o), c9663o, 6);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8575d(function0, i11, 1);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m5514k(Function0 function0, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(1044043784);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            Context context = (Context) c9663o.m18866k(AbstractC3787q0.f20152b);
            Object objM18834G = c9663o.m18834G();
            if (objM18834G == C9654l.f39858a) {
                objM18834G = new C7152d(1, function0);
                c9663o.m18852Z(objM18834G);
            }
            C0972b c0972bM2520b = AbstractC0977g.m2520b(-1970002752, new C0260c(3, function0, context), c9663o);
            C0972b c0972bM2520b2 = AbstractC0977g.m2520b(-1681183362, new C8575d(function0), c9663o);
            ComposableSingletons$DeveloperMenuActivityKt.f10048a.getClass();
            AbstractC8468z0.m17530a((Function0) objM18834G, c0972bM2520b, null, c0972bM2520b2, ComposableSingletons$DeveloperMenuActivityKt.f10056i, ComposableSingletons$DeveloperMenuActivityKt.f10057j, null, 0L, 0L, 0L, 0L, 0.0f, null, c9663o, 1772592, 16276);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8575d(function0, i11, 11);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m5515l(C9663o c9663o, int i11) {
        C9663o c9663o2 = c9663o;
        C9664o0 c9664o0 = C9664o0.f39924f;
        c9663o2.m18844R(-1687564212);
        if (i11 == 0 && c9663o2.m18879x()) {
            c9663o2.m18838L();
        } else {
            Context context = (Context) c9663o2.m18866k(AbstractC3787q0.f20152b);
            Object objM18834G = c9663o2.m18834G();
            C9664o0 c9664o1 = C9654l.f39858a;
            if (objM18834G == c9664o1) {
                objM18834G = C9629d.m18748F(new RewindPolicyManager(context), c9664o0);
                c9663o2.m18852Z(objM18834G);
            }
            InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) objM18834G;
            RewindPolicy rewindPolicy = ((RewindPolicyManager) interfaceC9679t0.getValue()).f12203c;
            RewindPolicy rewindPolicy2 = ((RewindPolicyManager) interfaceC9679t0.getValue()).f12204d;
            Object objM18834G2 = c9663o2.m18834G();
            if (objM18834G2 == c9664o1) {
                objM18834G2 = C9629d.m18748F(null, c9664o0);
                c9663o2.m18852Z(objM18834G2);
            }
            InterfaceC9679t0 interfaceC9679t1 = (InterfaceC9679t0) objM18834G2;
            boolean zM18863h = c9663o2.m18863h(context);
            Object objM18834G3 = c9663o2.m18834G();
            if (zM18863h || objM18834G3 == c9664o1) {
                objM18834G3 = new C7548a(3, context, interfaceC9679t0);
                c9663o2.m18852Z(objM18834G3);
            }
            C9629d.m18762c(context, (Function1) objM18834G3, c9663o2);
            DeveloperMenuComponentKt.m5522d("Rewind policy", c9663o2, 6);
            DeveloperMenuComponentKt.m5520b(AbstractC0977g.m2520b(-1412131054, new C8586o(rewindPolicy, rewindPolicy2, interfaceC9679t1), c9663o2), c9663o2, 6);
            Pair pair = (Pair) interfaceC9679t1.getValue();
            if (pair == null) {
                c9663o2.m18843Q(-1631783941);
                c9663o2.m18871p(false);
            } else {
                c9663o2.m18843Q(-1631783940);
                String str = (String) pair.f28131a;
                RewindPolicy rewindPolicy3 = (RewindPolicy) pair.f28132b;
                Object objM18834G4 = c9663o2.m18834G();
                if (objM18834G4 == c9664o1) {
                    objM18834G4 = new C8572a(interfaceC9679t1, 2);
                    c9663o2.m18852Z(objM18834G4);
                }
                AbstractC8468z0.m17530a((Function0) objM18834G4, AbstractC0977g.m2520b(654192479, new C0731e(8, interfaceC9679t1), c9663o2), null, null, AbstractC0977g.m2520b(-442476701, new C0260c(2, str, rewindPolicy3), c9663o2), AbstractC0977g.m2520b(357097828, new C0731e(9, rewindPolicy3), c9663o2), null, 0L, 0L, 0L, 0L, 0.0f, null, c9663o, 1769526, 16284);
                c9663o2 = c9663o;
                c9663o2.m18871p(false);
            }
        }
        C9641g1 c9641g1M18873r = c9663o2.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0934w(i11, 19);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m5516m(Function0 function0, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(-998186045);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            ConfigurationRepository.f12930a.getClass();
            Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q = ConfigurationRepository.m6266d().m6776Q();
            DeveloperMenuComponentKt.m5522d("RUNE OVERRIDE", c9663o, 6);
            DeveloperMenuComponentKt.m5520b(AbstractC0977g.m2520b(1235377085, new C8583l(screenAiEngineConfigurationM6776Q, function0, 1), c9663o), c9663o, 6);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8575d(function0, i11, 12);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m5517n(Function0 function0, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(2068823284);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            ConfigurationRepository.f12930a.getClass();
            Configuration.AiSelectConfiguration aiSelectConfigurationM6774O = ConfigurationRepository.m6266d().m6774O();
            Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q = ConfigurationRepository.m6266d().m6776Q();
            DeveloperMenuComponentKt.m5522d("TABLE_DETECTION", c9663o, 6);
            DeveloperMenuComponentKt.m5520b(AbstractC0977g.m2520b(1039343214, new C8578g(screenAiEngineConfigurationM6776Q, function0, aiSelectConfigurationM6774O, 3), c9663o), c9663o, 6);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8575d(function0, i11, 7);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m5518o(Function0 function0, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(-193322735);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            ConfigurationRepository.f12930a.getClass();
            Configuration.AiSelectConfiguration aiSelectConfigurationM6774O = ConfigurationRepository.m6266d().m6774O();
            Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q = ConfigurationRepository.m6266d().m6776Q();
            DeveloperMenuComponentKt.m5522d("TEXT_EXTRACTION", c9663o, 6);
            DeveloperMenuComponentKt.m5520b(AbstractC0977g.m2520b(-1222802805, new C8578g(screenAiEngineConfigurationM6776Q, function0, aiSelectConfigurationM6774O, 1), c9663o), c9663o, 6);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8575d(function0, i11, 3);
        }
    }
}
