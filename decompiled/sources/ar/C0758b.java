package ar;

import a10.C0009b;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import androidx.room.C0624a0;
import androidx.sqlite.SQLiteConnection;
import aq.C0726b0;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslator;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.C2311x4244dec0;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationOutlineWindow;
import com.samsung.android.app.smartcapture.aiassist.view.TranslateOutlineView;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.MultimodalInferenceEngine;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContextBuilder;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenMetaData;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenMetaDataBuilder;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineState;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.ClassificationMethod;
import com.samsung.android.app.smartcapture.solution.model.TranslationConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.util.AppClassificationUtil;
import com.samsung.android.app.smartcapture.solution.util.BitmapUtil;
import com.samsung.android.sdk.scs.p071ai.translation.NeuralTranslator;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.IColorEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.IEffectColorProvider;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.GuidingLightControl;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightControl;
import com.sec.spac.core.infra.storage.C3409f;
import com.sec.spac.core.infra.storage.C3417n;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p004a3.AbstractC0073a;
import p021ay.C0934w;
import p099dq.AbstractC4012c;
import p106dy.C4061j;
import p106dy.C4068q;
import p113e6.InterfaceC4197a;
import p187h7.C5338g;
import p187h7.C5348q;
import p195hi.C5422b;
import p213i7.C5652f;
import p263kd.C6359a;
import p302m4.C7154f;
import p425rk.C8952a;
import p474u9.AbstractC10089d0;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11121j1;
import p546xa.C12006v;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12166p;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12365df;
import p578y9.AbstractC12417gd;
import p600z.C12935e;
import p606z6.C13032e;
import p606z6.C13038h;
import p606z6.EnumC13024a;
import p606z6.EnumC13047l0;
import p606z6.EnumC13067z;
import ua.C10334f;

/* JADX INFO: renamed from: ar.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0758b implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3677a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3678b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f3679c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f3680d;

    public /* synthetic */ C0758b(TextTranslator textTranslator, String str, String str2) {
        this.f3677a = 8;
        this.f3679c = textTranslator;
        this.f3678b = str;
        this.f3680d = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v72 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v18 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i11;
        long j11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j12;
        int i16;
        int i17;
        int i18;
        boolean z9;
        int i19;
        boolean z11;
        int i21;
        boolean z12;
        int i22;
        boolean z13;
        int i23;
        Integer numValueOf;
        Throwable th2;
        String packageName;
        int i24 = this.f3677a;
        String str = null;
        str = null;
        ?? r5 = 0;
        ?? r11 = 0;
        ?? r12 = 1;
        Unit unit = Unit.f28134a;
        Object obj2 = this.f3680d;
        Object obj3 = this.f3679c;
        Object obj4 = this.f3678b;
        switch (i24) {
            case 0:
                String str2 = (String) obj4;
                C3417n c3417n = ((C0768l) obj3).f3728b;
                Boolean bool = (Boolean) obj2;
                C3409f editSuspend = (C3409f) obj;
                AbstractC6405j.m14278f(editSuspend, "$this$editSuspend");
                if (str2 != null) {
                    c3417n.m10403l();
                    if (!c3417n.f19131h.containsKey("spac_transparency_report_retention_seconds")) {
                        TimeUnit timeUnit = TimeUnit.MINUTES;
                        C7154f c7154f = C0768l.f3723e;
                        long seconds = timeUnit.toSeconds(C6359a.m14221b(str2));
                        editSuspend.m10389b("spac_transparency_report_retention_seconds", seconds);
                        StringBuilder sbM19445k = AbstractC10177l0.m19445k("Migrated legacy retention: ", str2, " -> ", seconds);
                        sbM19445k.append(" seconds");
                        AbstractC4012c.m11453e("TransparencyReportPrefs", sbM19445k.toString());
                    }
                }
                if (bool != null) {
                    c3417n.m10403l();
                    if (!c3417n.f19131h.containsKey("spac_transparency_report_enabled")) {
                        editSuspend.m10391d("spac_transparency_report_enabled", bool.booleanValue());
                        AbstractC4012c.m11453e("TransparencyReportPrefs", "Migrated legacy enabled state: " + bool);
                    }
                }
                return unit;
            case 1:
                return OcrData.joinToStringWithSeparator$lambda$9((String) obj4, (String) obj3, (String) obj2, (OcrData.BlockInfo) obj);
            case 2:
                return GuidingLightControl.setColorEffect$lambda$1((VibeRenderEffectBase) obj4, (GuidingLightControl) obj3, (IColorEffect) obj2, ((Boolean) obj).booleanValue());
            case 3:
                return ProcessingLightControl.setColorEffect$lambda$3((VibeRenderEffectBase) obj4, (ProcessingLightControl) obj3, (IEffectColorProvider) obj2, ((Boolean) obj).booleanValue());
            case 4:
                ContextualTranslationActivity contextualTranslationActivity = (ContextualTranslationActivity) obj4;
                ImageOverlayHelper imageOverlayHelper = (ImageOverlayHelper) obj3;
                C2311x4244dec0 c2311x4244dec0 = (C2311x4244dec0) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                contextualTranslationActivity.f12376t2.mo6511c(AbstractC0073a.m164p("onLanguageChanged = ", zBooleanValue), new Object[0]);
                if (zBooleanValue) {
                    Pair currentLanguages = imageOverlayHelper.getCurrentLanguages();
                    String str3 = (String) currentLanguages.f28131a;
                    String str4 = (String) currentLanguages.f28132b;
                    contextualTranslationActivity.f12381y2 = str3;
                    contextualTranslationActivity.f12382z2 = str4;
                    ContextualTranslationOutlineWindow contextualTranslationOutlineWindow = contextualTranslationActivity.f12356D2;
                    TranslateOutlineView translateOutlineView = contextualTranslationOutlineWindow.f12400d;
                    if (translateOutlineView == null) {
                        contextualTranslationOutlineWindow.f12402f = true;
                    } else {
                        translateOutlineView.m6180a();
                    }
                    imageOverlayHelper.doImageOverlay(c2311x4244dec0);
                }
                return unit;
            case 5:
                C0009b c0009b = (C0009b) obj3;
                C5338g c5338g = (C5338g) obj2;
                SQLiteConnection _connection = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d0 = _connection.mo2099d0((String) obj4);
                try {
                    ((C0624a0) c0009b.f33b).invoke(interfaceC4197aMo2099d0);
                    int iM19341c = AbstractC10089d0.m19341c(interfaceC4197aMo2099d0, "id");
                    int iM19339a = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "state");
                    int iM19339a2 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "output");
                    int iM19339a3 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "initial_delay");
                    int iM19339a4 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "interval_duration");
                    int iM19339a5 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "flex_duration");
                    int iM19339a6 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "run_attempt_count");
                    int iM19339a7 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "backoff_policy");
                    int iM19339a8 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "backoff_delay_duration");
                    int iM19339a9 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "last_enqueue_time");
                    int iM19339a10 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "period_count");
                    int iM19339a11 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "generation");
                    String str5 = "getValue(...)";
                    int iM19339a12 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "next_schedule_time_override");
                    int iM19339a13 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "stop_reason");
                    int iM19339a14 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "required_network_type");
                    int iM19339a15 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "required_network_request");
                    int iM19339a16 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "requires_charging");
                    int iM19339a17 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "requires_device_idle");
                    int iM19339a18 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "requires_battery_not_low");
                    int iM19339a19 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "requires_storage_not_low");
                    int iM19339a20 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "trigger_content_update_delay");
                    int iM19339a21 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "trigger_max_content_delay");
                    int iM19339a22 = AbstractC10089d0.m19339a(interfaceC4197aMo2099d0, "content_uri_triggers");
                    int i25 = iM19339a11;
                    C12935e c12935e = new C12935e(0);
                    int i26 = iM19339a10;
                    C12935e c12935e2 = new C12935e(0);
                    while (interfaceC4197aMo2099d0.step()) {
                        String strMo2055H = interfaceC4197aMo2099d0.mo2055H(iM19341c);
                        if (!c12935e.containsKey(strMo2055H)) {
                            c12935e.put(strMo2055H, new ArrayList());
                        }
                        String strMo2055H2 = interfaceC4197aMo2099d0.mo2055H(iM19341c);
                        if (!c12935e2.containsKey(strMo2055H2)) {
                            c12935e2.put(strMo2055H2, new ArrayList());
                        }
                        iM19339a9 = iM19339a9;
                    }
                    int i27 = iM19339a9;
                    interfaceC4197aMo2099d0.reset();
                    c5338g.m12818b(_connection, c12935e);
                    c5338g.m12817a(_connection, c12935e2);
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC4197aMo2099d0.step()) {
                        if (iM19341c == -1) {
                            throw new IllegalStateException("Missing value for a NON-NULL column 'id', found NULL value instead.");
                        }
                        String strMo2055H3 = interfaceC4197aMo2099d0.mo2055H(iM19341c);
                        if (iM19339a == -1) {
                            throw new IllegalStateException("Missing value for a NON-NULL column 'state', found NULL value instead.");
                        }
                        ArrayList arrayList2 = arrayList;
                        C12935e c12935e3 = c12935e;
                        EnumC13047l0 enumC13047l0M20421g = AbstractC11121j1.m20421g((int) interfaceC4197aMo2099d0.getLong(iM19339a));
                        if (iM19339a2 == -1) {
                            throw new IllegalStateException("Missing value for a NON-NULL column 'output', found NULL value instead.");
                        }
                        byte[] blob = interfaceC4197aMo2099d0.getBlob(iM19339a2);
                        C13038h c13038h = C13038h.f48185b;
                        C13038h c13038hM21890a = AbstractC12365df.m21890a(blob);
                        long j13 = iM19339a3 == -1 ? 0L : interfaceC4197aMo2099d0.getLong(iM19339a3);
                        long j14 = iM19339a4 == -1 ? 0L : interfaceC4197aMo2099d0.getLong(iM19339a4);
                        long j15 = iM19339a5 == -1 ? 0L : interfaceC4197aMo2099d0.getLong(iM19339a5);
                        int i28 = iM19339a6 == -1 ? 0 : (int) interfaceC4197aMo2099d0.getLong(iM19339a6);
                        if (iM19339a7 == -1) {
                            throw new IllegalStateException("Missing value for a NON-NULL column 'backoff_policy', found NULL value instead.");
                        }
                        int i29 = iM19339a;
                        EnumC13024a enumC13024aM20418d = AbstractC11121j1.m20418d((int) interfaceC4197aMo2099d0.getLong(iM19339a7));
                        long j16 = iM19339a8 == -1 ? 0L : interfaceC4197aMo2099d0.getLong(iM19339a8);
                        i27 = i27;
                        if (i27 == -1) {
                            i11 = i26;
                            j11 = 0;
                        } else {
                            i11 = i26;
                            j11 = interfaceC4197aMo2099d0.getLong(i27);
                        }
                        if (i11 == -1) {
                            i12 = 0;
                            i13 = -1;
                        } else {
                            i12 = (int) interfaceC4197aMo2099d0.getLong(i11);
                            i13 = -1;
                        }
                        int i31 = i25;
                        if (i31 == i13) {
                            i14 = 0;
                            i15 = i13;
                        } else {
                            i14 = (int) interfaceC4197aMo2099d0.getLong(i31);
                            i15 = -1;
                        }
                        int i32 = iM19339a12;
                        if (i32 == i15) {
                            i16 = iM19339a13;
                            j12 = 0;
                        } else {
                            j12 = interfaceC4197aMo2099d0.getLong(i32);
                            i16 = iM19339a13;
                        }
                        if (i16 == i15) {
                            i17 = 0;
                            i18 = i15;
                        } else {
                            i17 = (int) interfaceC4197aMo2099d0.getLong(i16);
                            i18 = -1;
                        }
                        int i33 = iM19339a14;
                        if (i33 == i18) {
                            throw new IllegalStateException("Missing value for a NON-NULL column 'required_network_type', found NULL value instead.");
                        }
                        int i34 = iM19339a3;
                        EnumC13067z enumC13067zM20419e = AbstractC11121j1.m20419e((int) interfaceC4197aMo2099d0.getLong(i33));
                        int i35 = iM19339a15;
                        if (i35 == -1) {
                            throw new IllegalStateException("Missing value for a NON-NULL column 'required_network_request', found NULL value instead.");
                        }
                        C5652f c5652fM20426l = AbstractC11121j1.m20426l(interfaceC4197aMo2099d0.getBlob(i35));
                        int i36 = i16;
                        int i37 = iM19339a16;
                        if (i37 == -1) {
                            z9 = false;
                            i19 = -1;
                        } else {
                            z9 = ((int) interfaceC4197aMo2099d0.getLong(i37)) != 0;
                            i19 = -1;
                        }
                        int i38 = iM19339a17;
                        if (i38 == i19) {
                            z11 = false;
                            i21 = i19;
                        } else {
                            z11 = ((int) interfaceC4197aMo2099d0.getLong(i38)) != 0;
                            i21 = -1;
                        }
                        int i39 = iM19339a18;
                        if (i39 == i21) {
                            z12 = false;
                            i22 = i21;
                        } else {
                            z12 = ((int) interfaceC4197aMo2099d0.getLong(i39)) != 0;
                            i22 = -1;
                        }
                        int i41 = iM19339a19;
                        if (i41 == i22) {
                            z13 = false;
                            i23 = i22;
                        } else {
                            z13 = ((int) interfaceC4197aMo2099d0.getLong(i41)) != 0;
                            i23 = -1;
                        }
                        int i42 = iM19339a20;
                        long j17 = i42 == i23 ? 0L : interfaceC4197aMo2099d0.getLong(i42);
                        int i43 = iM19339a21;
                        long j18 = i43 == i23 ? 0L : interfaceC4197aMo2099d0.getLong(i43);
                        iM19339a21 = i43;
                        int i44 = iM19339a22;
                        if (i44 == i23) {
                            throw new IllegalStateException("Missing value for a NON-NULL column 'content_uri_triggers', found NULL value instead.");
                        }
                        C13032e c13032e = new C13032e(c5652fM20426l, enumC13067zM20419e, z9, z11, z12, z13, j17, j18, AbstractC11121j1.m20416b(interfaceC4197aMo2099d0.getBlob(i44)));
                        iM19339a22 = i44;
                        Object objM15637d = AbstractC7313b0.m15637d(interfaceC4197aMo2099d0.mo2055H(iM19341c), c12935e3);
                        String str6 = str5;
                        AbstractC6405j.m14277e(objM15637d, str6);
                        Object objM15637d2 = AbstractC7313b0.m15637d(interfaceC4197aMo2099d0.mo2055H(iM19341c), c12935e2);
                        AbstractC6405j.m14277e(objM15637d2, str6);
                        arrayList2.add(new C5348q(strMo2055H3, enumC13047l0M20421g, c13038hM21890a, j13, j14, j15, c13032e, i28, enumC13024aM20418d, j16, j11, i12, i14, j12, i17, (List) objM15637d, (List) objM15637d2));
                        iM19339a18 = i39;
                        iM19339a4 = iM19339a4;
                        iM19339a16 = i37;
                        iM19339a20 = i42;
                        iM19339a6 = iM19339a6;
                        i26 = i11;
                        iM19339a13 = i36;
                        iM19339a7 = iM19339a7;
                        c12935e = c12935e3;
                        i25 = i31;
                        iM19339a15 = i35;
                        iM19339a19 = i41;
                        iM19339a5 = iM19339a5;
                        iM19339a2 = iM19339a2;
                        iM19339a12 = i32;
                        iM19339a17 = i38;
                        iM19339a3 = i34;
                        iM19339a = i29;
                        str5 = str6;
                        iM19339a14 = i33;
                        arrayList = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList;
                    interfaceC4197aMo2099d0.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    interfaceC4197aMo2099d0.close();
                    throw th3;
                }
            case 6:
                C0934w c0934w = (C0934w) obj2;
                Throwable th4 = (Throwable) obj;
                ((C5422b) obj4).invoke(th4);
                C4061j c4061j = (C4061j) ((C0726b0) obj3).f3522e;
                c4061j.m11493l(th4, false);
                while (true) {
                    Object objM11510b = C4068q.m11510b(c4061j.mo11471i());
                    if (objM11510b == null) {
                        return unit;
                    }
                    c0934w.invoke(objM11510b, th4);
                }
                break;
            case 7:
                return ImageTranslator.showTranslationDialog$lambda$10((ImageTranslator) obj4, (OcrData.BlockInfo) obj3, (C6415t) obj2, (Unit) obj);
            case 8:
                return Boolean.valueOf(TextTranslator.isOnDeviceTranslationAvailable$lambda$7((TextTranslator) obj3, (String) obj4, (String) obj2, (NeuralTranslator) obj));
            case 9:
                Context context = (Context) obj4;
                Uri uri = (Uri) obj3;
                URL url = (URL) obj2;
                ScreenMetaDataBuilder screenMetaData = (ScreenMetaDataBuilder) obj;
                AbstractC6405j.m14278f(screenMetaData, "$this$screenMetaData");
                AppClassificationUtil.f17471a.getClass();
                List listM8219b = AppClassificationUtil.m8219b(context, uri);
                if (listM8219b != null && listM8219b.size() == 2) {
                    screenMetaData.f16496a = (String) listM8219b.get(0);
                    screenMetaData.f16497b = (String) listM8219b.get(1);
                }
                LoggerBase loggerBase = AppClassificationUtil.f17472b;
                Long lM8220c = AppClassificationUtil.m8220c(context, uri);
                if (lM8220c != null) {
                    String string = AbstractC12165o.m21669X(AbstractC12166p.m21682c("\n            media_id == " + lM8220c.longValue() + "\n        ")).toString();
                    String[] strArr = {"_display_name"};
                    loggerBase.m6514d("selection  and projection", new Object[0]);
                    try {
                        Cursor cursorQuery = context.getContentResolver().query(AppClassificationUtil.f17473c, strArr, string, null, null);
                        try {
                            if (cursorQuery != null) {
                                try {
                                    numValueOf = Integer.valueOf(cursorQuery.getCount());
                                } catch (Throwable th5) {
                                    th = th5;
                                    r12 = 0;
                                    th2 = th;
                                    try {
                                        throw th2;
                                    } catch (Throwable th6) {
                                        AbstractC12417gd.m21935a(cursorQuery, th2);
                                        throw th6;
                                    }
                                }
                            } else {
                                numValueOf = null;
                            }
                            loggerBase.mo6511c("cursor size :: " + numValueOf, new Object[0]);
                            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                                loggerBase.mo6509a("Got null cursor from table", new Object[0]);
                                AbstractC12417gd.m21935a(cursorQuery, null);
                                str = (String) r5;
                            } else {
                                String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                                loggerBase.m6514d("title of the image:", new Object[0]);
                                AbstractC6405j.m14275c(string2);
                                List listM21660O = AbstractC12165o.m21660O(string2, new char[]{'_'});
                                Object obj5 = listM21660O.get(listM21660O.size() - 1);
                                try {
                                    Object obj6 = AbstractC12165o.m21661P((CharSequence) obj5, new String[]{"."}, 6).get(0);
                                    if (AbstractC12172v.m21696q((String) obj6) != null) {
                                        loggerBase.mo6510b("Source app of the image not found", new Object[0]);
                                        loggerBase.m6514d("No url or app found for", new Object[0]);
                                    } else {
                                        str = (String) obj6;
                                    }
                                    cursorQuery.close();
                                } catch (Throwable th7) {
                                    th = th7;
                                    r12 = obj5;
                                    th2 = th;
                                    throw th2;
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            r11 = r12;
                            loggerBase.mo6510b(AbstractC10177l0.m19440f(e, "Error occurred while getting data url/title data for image :: "), new Object[0]);
                            r5 = r11;
                            str = (String) r5;
                            screenMetaData.f16498c = str;
                            screenMetaData.f16499d = url;
                            return unit;
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                }
                screenMetaData.f16498c = str;
                screenMetaData.f16499d = url;
                return unit;
            case 10:
                ArrayList arrayList4 = (ArrayList) obj4;
                List partial = (List) obj;
                int i45 = MultimodalInferenceEngine.f16448e;
                AbstractC6405j.m14278f(partial, "partial");
                AbstractC7337t.m15788r(arrayList4, partial);
                ((C8952a) obj3).invoke(new Snapshot((ScreenAiOption) obj2, PipelineState.IN_PROGRESS, AbstractC7332o.m15762v0(arrayList4), null));
                return unit;
            case 11:
                Context context2 = (Context) obj4;
                Bitmap bitmap = (Bitmap) obj3;
                ScreenAiViewModel screenAiViewModel = (ScreenAiViewModel) obj2;
                ScreenAiContextBuilder screenAiContext = (ScreenAiContextBuilder) obj;
                int i46 = ScreenAiViewModel.f10551h2;
                AbstractC6405j.m14278f(screenAiContext, "$this$screenAiContext");
                BitmapUtil.f17630a.getClass();
                Uri uriM8293d = BitmapUtil.m8293d(context2, bitmap);
                screenAiContext.f16485a = DeviceUtils.m6328n(context2, bitmap.getWidth(), bitmap.getHeight(), false, false);
                screenAiContext.f16486b = uriM8293d;
                EnumEntries enumEntriesM7871a = Classification.m7871a();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj7 : enumEntriesM7871a) {
                    if (((Boolean) ((Classification) obj7).getSupportAiSelect().invoke()).booleanValue()) {
                        arrayList5.add(obj7);
                    }
                }
                int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList5, 10));
                if (iM15647a < 16) {
                    iM15647a = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
                for (Object obj8 : arrayList5) {
                    int i47 = ScreenAiViewModel.WhenMappings.f10566a[((Classification) obj8).ordinal()];
                    linkedHashMap.put(obj8, (i47 == 1 || i47 == 2 || i47 == 3) ? ClassificationMethod.RULE : ClassificationMethod.RULE_AND_SMALL_MODEL);
                }
                screenAiContext.f16490f = linkedHashMap;
                ScreenMetaDataBuilder screenMetaDataBuilder = new ScreenMetaDataBuilder();
                int i48 = ScreenAiViewModel.f10551h2;
                ComponentName componentNameM6278C = DeviceUtils.m6278C(context2);
                if (componentNameM6278C != null && (packageName = componentNameM6278C.getPackageName()) != null) {
                    screenMetaDataBuilder.f16496a = packageName;
                    screenMetaDataBuilder.f16498c = DeviceUtils.m6281F(context2, packageName);
                }
                screenAiContext.f16488d = new ScreenMetaData(screenMetaDataBuilder.f16496a, screenMetaDataBuilder.f16497b, screenMetaDataBuilder.f16498c, screenMetaDataBuilder.f16499d);
                screenAiContext.f16489e = new TranslationConfig(screenAiViewModel.f10562d.m6798c0(), screenAiViewModel.f10562d.m6799d0() / 100);
                screenAiContext.f16491g = true;
                return unit;
            default:
                View view = (View) obj4;
                LinkedHashMap linkedHashMap2 = ((C12006v) obj3).f45755r2;
                C10334f c10334f = (C10334f) obj2;
                if (!((Boolean) obj).booleanValue() && view.getScaleX() == 1.0f && view.getScaleY() == 1.0f && linkedHashMap2.get(view) == c10334f) {
                    linkedHashMap2.remove(view);
                }
                return unit;
        }
    }

    public /* synthetic */ C0758b(Object obj, Object obj2, Object obj3, int i11) {
        this.f3677a = i11;
        this.f3678b = obj;
        this.f3679c = obj2;
        this.f3680d = obj3;
    }
}
