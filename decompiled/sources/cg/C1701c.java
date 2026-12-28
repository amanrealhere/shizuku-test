package cg;

import androidx.sqlite.SQLiteConnection;
import com.samsung.android.app.SmartCaptureApplication;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.sdk.routines.p070v3.internal.HandlerFactoryMetadata;
import com.samsung.android.sdk.routines.p070v3.internal.TagProviderStore;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.Action;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paAssertion;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifest;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.ValidationStatus;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase;
import com.samsung.android.spen.SpenLoader;
import com.sec.spac.core.data.local.p075db.dao.AttestationDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.FPTDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.KeyDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.LTTDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.OTTDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.PolicyDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao_Impl;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: cg.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1701c implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6729a;

    public /* synthetic */ C1701c(int i11) {
        this.f6729a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f6729a) {
            case 0:
                return OcrData.BlockInfo.toString$lambda$2((OcrData.LineInfo) obj);
            case 1:
                return OcrData.LineInfo.toString$lambda$1((OcrData.WordInfo) obj);
            case 2:
                return OcrData.WordInfo.toString$lambda$1((OcrData.CharInfo) obj);
            case 3:
                return SmartCaptureApplication.init$lambda$0((Configuration) obj);
            case 4:
                return SmartCaptureApplication.Companion.initRxJavaPlugins$lambda$0((Throwable) obj);
            case 5:
                return HandlerFactoryMetadata.m8634a((Class) obj);
            case 6:
                return TagProviderStore.m8657a((String) obj);
            case 7:
                return C2paManifest.Builder.build$lambda$2((C2paAssertion) obj);
            case 8:
                return C2paManifest.Builder.build$lambda$3((Action) obj);
            case 9:
                return C2paManifestList.checkInvalid$lambda$22((ValidationStatus) obj);
            case 10:
                return Boolean.valueOf(VibeRenderEffectBase.hasVisibleView$lambda$2((WeakReference) obj));
            case 11:
                return SpenLoader.loadCoreFactory$lambda$10$lambda$8((String) obj);
            case 12:
                return SpenLoader.sha256Digest$lambda$14(((Byte) obj).byteValue());
            case 13:
                return Boolean.valueOf(((File) obj).isFile());
            case 14:
                return AttestationDao_Impl.lambda$deleteAll$11((SQLiteConnection) obj);
            case 15:
                return AttestationDao_Impl.lambda$getAll$5((SQLiteConnection) obj);
            case 16:
                return FPTDao_Impl.lambda$deleteAll$2((SQLiteConnection) obj);
            case 17:
                return KeyDao_Impl.lambda$getAll$5((SQLiteConnection) obj);
            case 18:
                return KeyDao_Impl.lambda$deleteAll$9((SQLiteConnection) obj);
            case 19:
                return LTTDao_Impl.lambda$deleteAll$9((SQLiteConnection) obj);
            case 20:
                return OTTDao_Impl.lambda$getCountInternal$11((SQLiteConnection) obj);
            case 21:
                return OTTDao_Impl.lambda$deleteOrphanedOtts$13((SQLiteConnection) obj);
            case 22:
                return OTTDao_Impl.lambda$deleteAll$17((SQLiteConnection) obj);
            case 23:
                return PolicyDao_Impl.lambda$deleteAll$10((SQLiteConnection) obj);
            case 24:
                return PolicyDao_Impl.lambda$getAll$5((SQLiteConnection) obj);
            case 25:
                return PolicyDao_Impl.lambda$getPollingIntervalSeconds$8((SQLiteConnection) obj);
            case 26:
                return SpacTransparencyReportDao_Impl.lambda$getAll$2((SQLiteConnection) obj);
            case 27:
                return SpacTransparencyReportDao_Impl.lambda$getCount$4((SQLiteConnection) obj);
            case 28:
                return SpacTransparencyReportDao_Impl.lambda$clear$10((SQLiteConnection) obj);
            default:
                return TiledLogTileCacheDao_Impl.lambda$countTiles$3((SQLiteConnection) obj);
        }
    }
}
