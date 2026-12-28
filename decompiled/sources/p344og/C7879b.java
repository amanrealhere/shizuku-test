package p344og;

import android.os.SemSystemProperties;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationSerializer;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.DocumentDetector;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.TableDetector;
import com.samsung.android.app.smartcapture.solution.solutionadapter.document.DocumentDewarper;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.SerTableSolutionAdapter;
import com.samsung.android.app.smartcapture.solution.util.Model;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkImageObjectRemover;
import kotlin.jvm.functions.Function0;
import p434ry.C9285d;
import p434ry.C9290e0;
import p434ry.C9306j0;
import p434ry.C9325p1;

/* JADX INFO: renamed from: og.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7879b implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32762a;

    public /* synthetic */ C7879b(int i11) {
        this.f32762a = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f32762a) {
            case 0:
                return Boolean.valueOf(Rune.SUPPORT_TRANSLATION_delegate$lambda$13());
            case 1:
                return Boolean.valueOf(Rune.SUPPORT_IMAGE_IN_PAINTING_delegate$lambda$14());
            case 2:
                return Boolean.valueOf(Rune.SUPPORT_VEX_IMAGE_TRANSLATION_delegate$lambda$15());
            case 3:
                return SemSystemProperties.getCountryCode();
            case 4:
                return Boolean.valueOf(Rune.SUPPORT_VEX_IMAGE_TRANSLATION_V2_delegate$lambda$19());
            case 5:
                return Boolean.valueOf(Rune.SUPPORT_VEX_delegate$lambda$20());
            case 6:
                return Boolean.valueOf(Rune.CONFIG_AI_VERSION_OVER_20271);
            case 7:
                return Boolean.valueOf(Rune.CONFIG_AI_VERSION_OVER_20271);
            case 8:
                return Boolean.valueOf(Rune.FEATURE_DISABLE_NATIVE_AI_delegate$lambda$6());
            case 9:
                return Integer.valueOf(Rune.FEATURE_CONFIG_AI_VERSION_delegate$lambda$9());
            case 10:
                return Boolean.valueOf(Rune.SUPPORT_FOLDABLE_TYPE_FOLD_delegate$lambda$10());
            case 11:
                return Boolean.valueOf(Rune.SUPPORT_AFTER_ONE_UI_4_1_1);
            case 12:
                return Boolean.valueOf(Rune.SUPPORT_AFTER_ONE_UI_6_1);
            case 13:
                Model.Companion companion = Model.INSTANCE;
                return new C9285d(C9325p1.f38324a, 0);
            case 14:
                Model.Companion companion2 = Model.INSTANCE;
                return new C9290e0(C9325p1.f38324a, C9306j0.f38297a, 1);
            case 15:
                return new DocumentDetector();
            case 16:
                ConfigurationSerializer.f12961a.getClass();
                return ConfigurationSerializer.m6272d();
            case 17:
                int i11 = DocumentDetector.f16426b;
                return new DocumentDewarper();
            case 18:
                int i12 = TableDetector.f16465f;
                return new SerTableSolutionAdapter();
            case 19:
                return Integer.valueOf(com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune.semPlatformInt_delegate$lambda$1());
            case 20:
                return Boolean.valueOf(com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune.SUPPORT_NATIVE_AI_delegate$lambda$2());
            case 21:
                return Integer.valueOf(com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune.FEATURE_CONFIG_AI_VERSION_delegate$lambda$5());
            case 22:
                return Boolean.valueOf(com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune.SUPPORT_VIDEO_CLIPPER_MODEL_delegate$lambda$6());
            case 23:
                return Boolean.valueOf(com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune.SUPPORT_SRIB_CLIPPER_delegate$lambda$7());
            case 24:
                return Boolean.valueOf(com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune.SUPPORT_AFTER_ONEUI_9_5_delegate$lambda$8());
            case 25:
                return Boolean.valueOf(com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune.SUPPORT_C2PA_delegate$lambda$9());
            case 26:
                return Boolean.valueOf(com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune.SUPPORT_VEX_delegate$lambda$10());
            case 27:
                return Boolean.valueOf(com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune.SUPPORT_WINDOW_BLUR_delegate$lambda$11());
            case 28:
                return Boolean.valueOf(com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune.SUPPORT_GENERATE_STICKERS_ABOVE_TOOLBAR_delegate$lambda$12());
            default:
                return Boolean.valueOf(VexFwkImageObjectRemover.isAvailable_delegate$lambda$11());
        }
    }
}
