package ai;

import al.C0273a;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.C0548l0;
import androidx.room.C0624a0;
import androidx.sqlite.SQLiteConnection;
import aq.C0726b0;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslator;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindContext;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindItemDecoration;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslationOnboardingHelper;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ExtractionSolutionAdapter;
import com.samsung.android.sdk.scs.p071ai.translation.NeuralTranslator;
import com.samsung.android.vexfwk.docscan.VexFwkDocDewarpModes;
import com.samsung.android.vexfwk.docscan.VexFwkDocRefineModes;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkBokehEffectParamsV1;
import com.samsung.android.vexfwk.param.VexFwkDepthMapParams;
import com.samsung.android.vexfwk.param.VexFwkDocumentCorners;
import com.samsung.android.vexfwk.param.VexFwkFocalLengthParams;
import com.samsung.android.vexfwk.sdk.bokeheffect.VexFwkPortraitBokehEffect;
import com.samsung.android.vexfwk.sdk.depthmap.VexFwkDepthMapProcessor;
import com.samsung.android.vexfwk.sdk.docscan.VexFwkDocDewarper;
import com.samsung.android.vexfwk.sdk.docscan.VexFwkDocRefiner;
import com.samsung.android.vexfwk.sdk.focallength.VexFwkFocalLengthProcessor;
import com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslator;
import com.sec.spac.core.data.local.p075db.dao.FPTDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao_Impl;
import com.sec.spac.core.data.local.p075db.model.FPTModel;
import com.sec.spac.core.data.local.p075db.model.SpacTransparencyReportLogModel;
import com.sec.spac.core.data.local.p075db.model.TiledLogTileCacheModel;
import com.sec.spac.core.infra.storage.C3406c;
import com.sec.spac.core.infra.storage.C3410g;
import com.sec.spac.core.infra.storage.C3417n;
import com.sec.spac.core.infra.storage.C3424u;
import cy.C3583d;
import im.C5685a;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import mu.C7339v;
import p005a4.RunnableC0089a;
import p008a7.C0153r;
import p008a7.C0154r0;
import p015ak.C0270e;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p021ay.C0921r1;
import p086d7.AbstractC3945c;
import p099dq.AbstractC4012c;
import p106dy.AbstractC4065n;
import p106dy.C4067p;
import p106dy.C4068q;
import p106dy.InterfaceC4077z;
import p113e6.InterfaceC4197a;
import p187h7.C5332a;
import p187h7.C5334c;
import p187h7.C5335d;
import p187h7.C5336e;
import p187h7.C5339h;
import p187h7.C5341j;
import p187h7.C5343l;
import p187h7.C5344m;
import p187h7.C5345n;
import p187h7.C5346o;
import p187h7.C5348q;
import p187h7.C5354w;
import p187h7.C5355x;
import p187h7.C5356y;
import p233j4.C6043b0;
import p233j4.C6093y;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p271kx.C6455o;
import p376pp.C8246e;
import p405qu.C8703g;
import p474u9.AbstractC10078c0;
import p522w9.AbstractC11121j1;
import p522w9.AbstractC11132jc;
import p545x9.AbstractC11960z6;
import p578y9.AbstractC12365df;
import p600z.C12935e;
import p606z6.C13032e;
import p606z6.C13038h;
import p606z6.EnumC13024a;
import p606z6.EnumC13047l0;
import tm.C9809a;

/* JADX INFO: renamed from: ai.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0261d implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f767a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f768b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f769c;

    public /* synthetic */ C0261d(int i11, Object obj, Object obj2) {
        this.f767a = i11;
        this.f768b = obj;
        this.f769c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        C3424u c3424u;
        int i11 = 21;
        int i12 = 18;
        int i13 = 15;
        int i14 = 7;
        int i15 = 6;
        int i16 = 0;
        int i17 = 10;
        int i18 = 1;
        int i19 = 2;
        Continuation continuation = null;
        switch (this.f767a) {
            case 0:
                RewindItemDecoration rewindItemDecoration = (RewindItemDecoration) this.f768b;
                RewindContext rewindContext = (RewindContext) this.f769c;
                rewindItemDecoration.f12194c = ((Integer) obj).intValue();
                rewindContext.f12162b.f11952s2.m1811e0();
                return Unit.f28134a;
            case 1:
                C0273a c0273a = (C0273a) this.f768b;
                MultimodalEntity multimodalEntity = (MultimodalEntity) this.f769c;
                List partial = (List) obj;
                AbstractC6405j.m14278f(partial, "partial");
                c0273a.invoke(ExtractionSolutionAdapter.m8106e(multimodalEntity, partial));
                return Unit.f28134a;
            case 2:
                return VexFwkDocDewarper.dewarpDocumentImpl$lambda$13$lambda$4((VexFwkDocumentCorners) this.f768b, (VexFwkDocDewarpModes.Companion.DewarpMode) this.f769c, (VexFwkMetadataNative) obj);
            case 3:
                return VexFwkDocRefiner.refineDocumentImpl$lambda$10$lambda$4((VexFwkDocRefineModes.Companion.ColorFilterType) this.f768b, (VexFwkDocRefineModes.Companion.EnhancementMode) this.f769c, (VexFwkMetadataNative) obj);
            case 4:
                return VexFwkImageTranslator.showInstallPopupAsync$lambda$28((List) this.f768b, (Context) this.f769c, (String) obj);
            case 5:
                return ((FPTDao_Impl) this.f768b).lambda$insert$0((FPTModel) this.f769c, (SQLiteConnection) obj);
            case 6:
                return ((SpacTransparencyReportDao_Impl) this.f768b).lambda$insert$0((SpacTransparencyReportLogModel) this.f769c, (SQLiteConnection) obj);
            case 7:
                return ((TiledLogTileCacheDao_Impl) this.f768b).lambda$upsert$1((TiledLogTileCacheModel) this.f769c, (SQLiteConnection) obj);
            case 8:
                Context context = (Context) this.f768b;
                C3410g c3410g = (C3410g) this.f769c;
                AbstractC6405j.m14278f((String) obj, "it");
                C3410g c3410g2 = C3417n.f19118l;
                Context applicationContext = context.getApplicationContext();
                AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
                synchronized (C3417n.f19122p) {
                    c3424u = C3417n.f19123q;
                    if (c3424u == null) {
                        c3424u = new C3424u(applicationContext);
                        C3417n.f19123q = c3424u;
                    }
                    break;
                }
                C3406c c3406c = new C3406c(new C9809a(i14, new C0153r(i13, c3424u)));
                C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
                C6237f c6237f = AbstractC0899k0.f3948a;
                return new C3417n(applicationContext, c3410g.f19086a, c3410g.f19087b, new C6093y(new C6043b0(c3406c, new C5685a(2), new C0270e(i15, applicationContext, c3410g)), AbstractC7333p.m15779i(new C0548l0(C7339v.f30921a, continuation, 24)), new C9809a(21, new C0624a0(18, c3410g)), AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(ExecutorC6236e.f27668c, c0921r1M2363e))), c0921r1M2363e);
            case 9:
                ((C3583d) this.f768b).f19412c.removeCallbacks((RunnableC0089a) this.f769c);
                return Unit.f28134a;
            case 10:
                C0915p1 c0915p1 = (C0915p1) this.f768b;
                Object obj2 = (InterfaceC4077z) this.f769c;
                c0915p1.mo2419e(null);
                ((AbstractC4065n) obj2).mo11473c((AbstractC3945c) obj);
                return Unit.f28134a;
            case 11:
                TranslationOnboardingHelper translationOnboardingHelper = (TranslationOnboardingHelper) this.f768b;
                Function1 function1 = (Function1) this.f769c;
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                translationOnboardingHelper.f12322c = null;
                translationOnboardingHelper.f12323d = false;
                function1.invoke(bool);
                return Unit.f28134a;
            case 12:
                Bitmap bitmap = (Bitmap) this.f768b;
                TextData textData = (TextData) this.f769c;
                ImageOverlayHelper it = (ImageOverlayHelper) obj;
                AbstractC6405j.m14278f(it, "it");
                it.init(bitmap, textData);
                return Unit.f28134a;
            case 13:
                int[] iArr = (int[]) this.f768b;
                float[] fArr = (float[]) this.f769c;
                TextExtractionDrawHelper it2 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it2, "it");
                it2.setSelectionHandleGradientColors(iArr, fArr);
                return Unit.f28134a;
            case 14:
                C5334c c5334c = (C5334c) this.f768b;
                C5332a c5332a = (C5332a) this.f769c;
                SQLiteConnection _connection = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection, "_connection");
                c5334c.f24722b.insert(_connection, c5332a);
                return Unit.f28134a;
            case 15:
                C5336e c5336e = (C5336e) this.f768b;
                C5335d c5335d = (C5335d) this.f769c;
                SQLiteConnection _connection2 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection2, "_connection");
                c5336e.f24726b.insert(_connection2, c5335d);
                return Unit.f28134a;
            case 16:
                C5341j c5341j = (C5341j) this.f768b;
                C5339h c5339h = (C5339h) this.f769c;
                SQLiteConnection _connection3 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection3, "_connection");
                c5341j.f24738b.insert(_connection3, c5339h);
                return Unit.f28134a;
            case 17:
                C5344m c5344m = (C5344m) this.f768b;
                C5343l c5343l = (C5343l) this.f769c;
                SQLiteConnection _connection4 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection4, "_connection");
                c5344m.f24744b.insert(_connection4, c5343l);
                return Unit.f28134a;
            case 18:
                C5346o c5346o = (C5346o) this.f768b;
                C5345n c5345n = (C5345n) this.f769c;
                SQLiteConnection _connection5 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection5, "_connection");
                c5346o.f24748b.insert(_connection5, c5345n);
                return Unit.f28134a;
            case 19:
                EnumC13047l0 enumC13047l0 = (EnumC13047l0) this.f768b;
                String str = (String) this.f769c;
                SQLiteConnection _connection6 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection6, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d0 = _connection6.mo2099d0("UPDATE workspec SET state=? WHERE id=?");
                try {
                    interfaceC4197aMo2099d0.bindLong(1, AbstractC11121j1.m20425k(enumC13047l0));
                    interfaceC4197aMo2099d0.mo2056u(2, str);
                    interfaceC4197aMo2099d0.step();
                    return Integer.valueOf(AbstractC10078c0.m19333b(_connection6));
                } finally {
                    interfaceC4197aMo2099d0.close();
                }
            case 20:
                C13038h c13038h = (C13038h) this.f768b;
                String str2 = (String) this.f769c;
                SQLiteConnection _connection7 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection7, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d1 = _connection7.mo2099d0("UPDATE workspec SET output=? WHERE id=?");
                try {
                    C13038h c13038h2 = C13038h.f48185b;
                    interfaceC4197aMo2099d1.bindBlob(1, AbstractC12365df.m21892c(c13038h));
                    interfaceC4197aMo2099d1.mo2056u(2, str2);
                    interfaceC4197aMo2099d1.step();
                    return Unit.f28134a;
                } finally {
                    interfaceC4197aMo2099d1.close();
                }
            case 21:
                String str3 = (String) this.f768b;
                C5354w c5354w = (C5354w) this.f769c;
                SQLiteConnection _connection8 = (SQLiteConnection) obj;
                String str4 = "getValue(...)";
                AbstractC6405j.m14278f(_connection8, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d2 = _connection8.mo2099d0("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    interfaceC4197aMo2099d2.mo2056u(1, str3);
                    C12935e c12935e = new C12935e(0);
                    C12935e c12935e2 = new C12935e(0);
                    while (interfaceC4197aMo2099d2.step()) {
                        String strMo2055H = interfaceC4197aMo2099d2.mo2055H(0);
                        if (!c12935e.containsKey(strMo2055H)) {
                            c12935e.put(strMo2055H, new ArrayList());
                        }
                        String strMo2055H2 = interfaceC4197aMo2099d2.mo2055H(0);
                        if (!c12935e2.containsKey(strMo2055H2)) {
                            c12935e2.put(strMo2055H2, new ArrayList());
                        }
                    }
                    interfaceC4197aMo2099d2.reset();
                    c5354w.m12825b(_connection8, c12935e);
                    c5354w.m12824a(_connection8, c12935e2);
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC4197aMo2099d2.step()) {
                        String strMo2055H3 = interfaceC4197aMo2099d2.mo2055H(i16);
                        EnumC13047l0 enumC13047l0M20421g = AbstractC11121j1.m20421g((int) interfaceC4197aMo2099d2.getLong(i18));
                        byte[] blob = interfaceC4197aMo2099d2.getBlob(i19);
                        C13038h c13038h3 = C13038h.f48185b;
                        C13038h c13038hM21890a = AbstractC12365df.m21890a(blob);
                        int i21 = (int) interfaceC4197aMo2099d2.getLong(3);
                        int i22 = (int) interfaceC4197aMo2099d2.getLong(4);
                        long j11 = interfaceC4197aMo2099d2.getLong(14);
                        long j12 = interfaceC4197aMo2099d2.getLong(15);
                        long j13 = interfaceC4197aMo2099d2.getLong(16);
                        EnumC13024a enumC13024aM20418d = AbstractC11121j1.m20418d((int) interfaceC4197aMo2099d2.getLong(17));
                        long j14 = interfaceC4197aMo2099d2.getLong(i12);
                        long j15 = interfaceC4197aMo2099d2.getLong(19);
                        int i23 = (int) interfaceC4197aMo2099d2.getLong(20);
                        long j16 = interfaceC4197aMo2099d2.getLong(i11);
                        int i24 = (int) interfaceC4197aMo2099d2.getLong(22);
                        String str5 = str4;
                        C13032e c13032e = new C13032e(AbstractC11121j1.m20426l(interfaceC4197aMo2099d2.getBlob(6)), AbstractC11121j1.m20419e((int) interfaceC4197aMo2099d2.getLong(5)), ((int) interfaceC4197aMo2099d2.getLong(7)) != 0, ((int) interfaceC4197aMo2099d2.getLong(8)) != 0, ((int) interfaceC4197aMo2099d2.getLong(9)) != 0, ((int) interfaceC4197aMo2099d2.getLong(10)) != 0, interfaceC4197aMo2099d2.getLong(11), interfaceC4197aMo2099d2.getLong(12), AbstractC11121j1.m20416b(interfaceC4197aMo2099d2.getBlob(13)));
                        Object objM15637d = AbstractC7313b0.m15637d(interfaceC4197aMo2099d2.mo2055H(0), c12935e);
                        str4 = str5;
                        AbstractC6405j.m14277e(objM15637d, str4);
                        List list = (List) objM15637d;
                        Object objM15637d2 = AbstractC7313b0.m15637d(interfaceC4197aMo2099d2.mo2055H(0), c12935e2);
                        AbstractC6405j.m14277e(objM15637d2, str4);
                        arrayList.add(new C5348q(strMo2055H3, enumC13047l0M20421g, c13038hM21890a, j11, j12, j13, c13032e, i21, enumC13024aM20418d, j14, j15, i23, i22, j16, i24, list, (List) objM15637d2));
                        i11 = 21;
                        i12 = 18;
                        i16 = 0;
                        i18 = 1;
                        i19 = 2;
                        break;
                    }
                    return arrayList;
                } finally {
                    interfaceC4197aMo2099d2.close();
                }
            case 22:
                C5356y c5356y = (C5356y) this.f768b;
                C5355x c5355x = (C5355x) this.f769c;
                SQLiteConnection _connection9 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection9, "_connection");
                c5356y.f24809b.insert(_connection9, c5355x);
                return Unit.f28134a;
            case 23:
                return VexFwkPortraitBokehEffect.applyBokehEffectInternal$lambda$13((VexFwkBokehEffectParamsV1) this.f768b, (String) this.f769c, (VexFwkMetadataNative) obj);
            case 24:
                return VexFwkDepthMapProcessor.getDepthInternal$lambda$5((VexFwkDepthMapParams) this.f768b, (String) this.f769c, (VexFwkMetadataNative) obj);
            case 25:
                File file = (File) this.f768b;
                InterfaceC4077z interfaceC4077z = (InterfaceC4077z) this.f769c;
                Unit unit = Unit.f28134a;
                if (AbstractC6405j.m14274b((String) obj, file.getName())) {
                    Object objMo11473c = interfaceC4077z.mo11473c(unit);
                    if (objMo11473c instanceof C4067p) {
                        Object obj3 = ((C4068q) AbstractC0878d0.m2349G(C8703g.f36530a, new C0154r0(interfaceC4077z, unit, continuation, i17))).f20957a;
                    }
                }
                return unit;
            case 26:
                return VexFwkFocalLengthProcessor.getFocalLengthInternal$lambda$5((VexFwkFocalLengthParams) this.f768b, (String) this.f769c, (VexFwkMetadataNative) obj);
            case 27:
                C0726b0 c0726b0 = (C0726b0) this.f768b;
                C6455o c6455o = (C6455o) this.f769c;
                byte[] frameBytes = (byte[]) obj;
                AbstractC6405j.m14278f(frameBytes, "frameBytes");
                try {
                    c0726b0.m2221E(frameBytes);
                    return Unit.f28134a;
                } catch (Exception e2) {
                    if (AbstractC11132jc.m20429a(e2)) {
                        AbstractC4012c.m11451c("OhttpClient", "Response frame handling ended with HTTP/2 NO_ERROR: " + e2.getMessage());
                    } else {
                        AbstractC6317a.m14176t("Error handling response frame: ", e2.getMessage(), "OhttpClient", e2);
                    }
                    c6455o.m14352g(e2);
                    throw new C8246e(800000, e2, "Frame processing failed");
                }
            case 28:
                return ImageTranslator.showTranslationDialog$lambda$8((C6415t) this.f768b, (ImageTranslator) this.f769c, (Unit) obj);
            default:
                return TextTranslator.detectLanguage$lambda$10((TextTranslator) this.f768b, (List) this.f769c, (NeuralTranslator) obj);
        }
    }

    public /* synthetic */ C0261d(C0273a c0273a, ExtractionSolutionAdapter extractionSolutionAdapter, MultimodalEntity multimodalEntity) {
        this.f767a = 1;
        this.f768b = c0273a;
        this.f769c = multimodalEntity;
    }
}
