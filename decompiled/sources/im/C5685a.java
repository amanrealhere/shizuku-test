package im;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.fragment.app.C0436e0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.utils.AiDrawingKiller;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.DrawUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.textclassification.TextClassificationHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslator;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.MocrTableSolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.TableIconColumnFilter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.TableListViewFilter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.pipeline.MocrTableDetector;
import com.samsung.android.ocr.MOCRResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.depthmap.VexFwkDepthMapProcessor;
import com.samsung.android.vexfwk.sdk.focallength.VexFwkFocalLengthProcessor;
import com.samsung.android.vexfwk.sdk.imageeffect.VexFwkImageEffectProcessor;
import com.samsung.android.vexfwk.sdk.imageenhancer.VexFwkImageEnhancer;
import com.sec.spac.core.domain.model.PolicyFetchResult;
import com.sec.spac.core.domain.model.tuf.TufConfigurationFetchResult;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.C7323g0;
import p233j4.C6044b1;
import p257k3.AbstractC6317a;
import p302m4.C7154f;
import p522w9.AbstractC11376wd;
import p566xx.AbstractC12172v;
import p566xx.C12161k;
import p566xx.InterfaceC12160j;

/* JADX INFO: renamed from: im.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5685a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25833a;

    public /* synthetic */ C5685a(int i11) {
        this.f25833a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        int i11 = 5;
        boolean zM20633a = false;
        switch (this.f25833a) {
            case 0:
                return VexFwkDepthMapProcessor.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
            case 1:
                return VexFwkDepthMapProcessor.configure$lambda$1((VexFwkDepthMapProcessor) obj);
            case 2:
                File it = (File) obj;
                AbstractC6405j.m14278f(it, "it");
                String absolutePath = it.getCanonicalFile().getAbsolutePath();
                AbstractC6405j.m14277e(absolutePath, "getAbsolutePath(...)");
                return new C6044b1(absolutePath);
            case 3:
                return DrawUtil.logEntityData$lambda$0((Point[]) obj);
            case 4:
                return DrawUtil.logEntityData$lambda$1((Rect) obj);
            case 5:
                OcrDataUtils.Sentence it2 = (OcrDataUtils.Sentence) obj;
                AbstractC6405j.m14278f(it2, "it");
                return it2.f13440a;
            case 6:
                InterfaceC12160j matchResult = (InterfaceC12160j) obj;
                AbstractC6405j.m14278f(matchResult, "matchResult");
                C12161k c12161k = (C12161k) matchResult;
                return String.format("\"%04d-%02d-%02d %02d:%02d\"", Arrays.copyOf(new Object[]{Integer.valueOf(LocalDateTime.now().getYear()), Integer.valueOf(Integer.parseInt((String) ((C7323g0) c12161k.m21635a()).get(1))), Integer.valueOf(Integer.parseInt((String) ((C7323g0) c12161k.m21635a()).get(2))), Integer.valueOf(Integer.parseInt((String) ((C7323g0) c12161k.m21635a()).get(3))), Integer.valueOf(Integer.parseInt((String) ((C7323g0) c12161k.m21635a()).get(4)))}, 5));
            case 7:
                OcrData.BlockInfo it3 = (OcrData.BlockInfo) obj;
                AbstractC6405j.m14278f(it3, "it");
                OcrDataUtils.f13439a.getClass();
                return AbstractC7332o.m15727O(OcrDataUtils.m6709c(it3), "\n", null, null, new C5685a(i11), 30);
            case 8:
                OcrDataUtils.Sentence it4 = (OcrDataUtils.Sentence) obj;
                AbstractC6405j.m14278f(it4, "it");
                return it4.f13440a;
            case 9:
                OcrData.BlockInfo it5 = (OcrData.BlockInfo) obj;
                AbstractC6405j.m14278f(it5, "it");
                OcrDataUtils.f13439a.getClass();
                return AbstractC7332o.m15727O(OcrDataUtils.m6709c(it5), "\n", null, null, new C5685a(8), 30);
            case 10:
                return VexFwkFocalLengthProcessor.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
            case 11:
                return VexFwkFocalLengthProcessor.configure$lambda$1((VexFwkFocalLengthProcessor) obj);
            case 12:
                Map.Entry it6 = (Map.Entry) obj;
                AbstractC6405j.m14278f(it6, "it");
                return Boolean.valueOf(it6.getValue() == null);
            case 13:
                String str = (String) obj;
                AbstractC6405j.m14275c(str);
                return Boolean.valueOf(!AbstractC12172v.m21686g(str, "-bin", false));
            case 14:
                return TextClassificationHelper.classifyTextWithTimeout$lambda$2((Throwable) obj);
            case 15:
                return ImageTranslator.showTranslationDialog$lambda$11((Throwable) obj);
            case 16:
                OcrData.TableCellInfo cell = (OcrData.TableCellInfo) obj;
                int i12 = MocrTableSolutionAdapter.f17523e;
                AbstractC6405j.m14278f(cell, "cell");
                return new Pair(Integer.valueOf(cell.getRowSpan()), Integer.valueOf(cell.getColSpan()));
            case 17:
                Rect it7 = (Rect) obj;
                TableIconColumnFilter tableIconColumnFilter = TableIconColumnFilter.f17535a;
                AbstractC6405j.m14278f(it7, "it");
                String shortString = it7.toShortString();
                AbstractC6405j.m14277e(shortString, "toShortString(...)");
                return shortString;
            case 18:
                Rect it8 = (Rect) obj;
                TableIconColumnFilter tableIconColumnFilter2 = TableIconColumnFilter.f17535a;
                AbstractC6405j.m14278f(it8, "it");
                String shortString2 = it8.toShortString();
                AbstractC6405j.m14277e(shortString2, "toShortString(...)");
                return shortString2;
            case 19:
                Rect it9 = (Rect) obj;
                TableIconColumnFilter tableIconColumnFilter3 = TableIconColumnFilter.f17535a;
                AbstractC6405j.m14278f(it9, "it");
                String shortString3 = it9.toShortString();
                AbstractC6405j.m14277e(shortString3, "toShortString(...)");
                return shortString3;
            case 20:
                Rect it10 = (Rect) obj;
                TableListViewFilter tableListViewFilter = TableListViewFilter.f17537a;
                AbstractC6405j.m14278f(it10, "it");
                String shortString4 = it10.toShortString();
                AbstractC6405j.m14277e(shortString4, "toShortString(...)");
                return shortString4;
            case 21:
                return VexFwkImageEffectProcessor.configure$lambda$1((VexFwkImageEffectProcessor) obj);
            case 22:
                return VexFwkImageEffectProcessor.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
            case 23:
                PolicyFetchResult policyFetchResult = (PolicyFetchResult) obj;
                if (policyFetchResult instanceof PolicyFetchResult.NetworkFailure) {
                    zM20633a = AbstractC11376wd.m20633a(((PolicyFetchResult.NetworkFailure) policyFetchResult).getCause());
                } else if (policyFetchResult instanceof PolicyFetchResult.ParseFailure) {
                    zM20633a = AbstractC11376wd.m20633a(((PolicyFetchResult.ParseFailure) policyFetchResult).getCause());
                } else if (policyFetchResult instanceof PolicyFetchResult.UnknownFailure) {
                    zM20633a = AbstractC11376wd.m20633a(((PolicyFetchResult.UnknownFailure) policyFetchResult).getCause());
                } else if (!(policyFetchResult instanceof PolicyFetchResult.CancellationFailure) && !(policyFetchResult instanceof PolicyFetchResult.VerificationFailure) && !(policyFetchResult instanceof PolicyFetchResult.Success)) {
                    throw new C0436e0(7);
                }
                return Boolean.valueOf(zM20633a);
            case 24:
                TufConfigurationFetchResult tufConfigurationFetchResult = (TufConfigurationFetchResult) obj;
                if (tufConfigurationFetchResult instanceof TufConfigurationFetchResult.NetworkFailure) {
                    zM20633a = AbstractC11376wd.m20633a(((TufConfigurationFetchResult.NetworkFailure) tufConfigurationFetchResult).getCause());
                } else if (tufConfigurationFetchResult instanceof TufConfigurationFetchResult.ParseFailure) {
                    zM20633a = AbstractC11376wd.m20633a(((TufConfigurationFetchResult.ParseFailure) tufConfigurationFetchResult).getCause());
                } else if (tufConfigurationFetchResult instanceof TufConfigurationFetchResult.UnknownFailure) {
                    zM20633a = AbstractC11376wd.m20633a(((TufConfigurationFetchResult.UnknownFailure) tufConfigurationFetchResult).getCause());
                } else if (!(tufConfigurationFetchResult instanceof TufConfigurationFetchResult.Success)) {
                    throw new C0436e0(7);
                }
                return Boolean.valueOf(zM20633a);
            case 25:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC6405j.m14278f(entry, "entry");
                Object value = entry.getValue();
                return AbstractC6317a.m14170n(new StringBuilder("  "), ((C7154f) entry.getKey()).f30439a, " = ", value instanceof byte[] ? AbstractC7329l.m15670D((byte[]) value, ArcCommonLog.TAG_COMMA, null, 56) : String.valueOf(entry.getValue()));
            case 26:
                MOCRResult.TableCell it11 = (MOCRResult.TableCell) obj;
                int i13 = MocrTableDetector.f17544c;
                AbstractC6405j.m14278f(it11, "it");
                return new Pair(Integer.valueOf(it11.rowSpan), Integer.valueOf(it11.colSpan));
            case 27:
                return VexFwkImageEnhancer.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
            case 28:
                return VexFwkImageEnhancer.configure$lambda$1((VexFwkImageEnhancer) obj);
            default:
                Throwable it12 = (Throwable) obj;
                AiDrawingKiller aiDrawingKiller = AiDrawingKiller.f8685a;
                AbstractC6405j.m14278f(it12, "it");
                LoggerBase loggerBase = AiDrawingKiller.f8686b;
                it12.printStackTrace();
                StringBuilder sb2 = new StringBuilder("handleEvent error : ");
                Unit unit = Unit.f28134a;
                sb2.append(unit);
                loggerBase.m4852c(sb2.toString(), new Object[0]);
                return unit;
        }
    }
}
