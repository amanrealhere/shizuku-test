package p554xk;

import com.samsung.android.aidrawing.saccount.SAccountTokenManager;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.TableHtmlConverter;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.TableMarkdownConverter;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.CapsuleAdaptorFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.CapsuleCreationManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.EntityCapsuleConverter;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.SemanticScreenEngine;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.util.JsonSerializer;
import com.sec.spac.core.infra.storage.C3409f;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import sy.C9570h;

/* JADX INFO: renamed from: xk.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12033a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45833a;

    public /* synthetic */ C12033a(int i11) {
        this.f45833a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f45833a;
        boolean z9 = true;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                BoundaryEntity it = (BoundaryEntity) obj;
                SemanticScreenEngine.Companion companion = SemanticScreenEngine.f17007e;
                AbstractC6405j.m14278f(it, "it");
                return it.f16660a;
            case 1:
                return JsonSerializer.m8687a((C9570h) obj);
            case 2:
                Byte b9 = (Byte) obj;
                b9.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b9}, 1));
            case 3:
                C3409f editSuspend = (C3409f) obj;
                AbstractC6405j.m14278f(editSuspend, "$this$editSuspend");
                editSuspend.m10388a("ohttp_relay_kid");
                editSuspend.m10388a("ohttp_relay_secret");
                return unit;
            case 4:
                C3409f editSuspend2 = (C3409f) obj;
                AbstractC6405j.m14278f(editSuspend2, "$this$editSuspend");
                editSuspend2.m10388a("last_policy_fetched_at");
                return unit;
            case 5:
                SAccountTokenManager sAccountTokenManager = SAccountTokenManager.f9392a;
                AbstractC6405j.m14278f((Unit) obj, "it");
                SAccountTokenManager.f9407p = null;
                return unit;
            case 6:
                SAccountTokenManager sAccountTokenManager2 = SAccountTokenManager.f9392a;
                AbstractC6405j.m14278f((Throwable) obj, "it");
                SAccountTokenManager.f9407p = null;
                return unit;
            case 7:
                List<CapsuleAction> it2 = (List) obj;
                CapsuleAdaptorFactory capsuleAdaptorFactory = CapsuleAdaptorFactory.f10877a;
                AbstractC6405j.m14278f(it2, "it");
                for (CapsuleAction capsuleAction : it2) {
                    SALoggingHelper.f11980a.getClass();
                    SALoggingHelper.m5962b(capsuleAction);
                }
                return unit;
            case 8:
                CapsuleAdaptorFactory capsuleAdaptorFactory2 = CapsuleAdaptorFactory.f10877a;
                AbstractC6405j.m14278f((AbstractCapsuleAdaptor) obj, "it");
                return unit;
            case 9:
                OnScreenEntity it3 = (OnScreenEntity) obj;
                DataCollector.Companion companion2 = DataCollector.f12077d;
                AbstractC6405j.m14278f(it3, "it");
                if (it3.getF16738a().height() > 0 && it3.getF16738a().width() > 0) {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            case 10:
                Byte b11 = (Byte) obj;
                b11.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b11}, 1));
            case 11:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC6405j.m14278f(entry, "<destruct>");
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                StringBuilder sbM8500q = AbstractC2834b.m8500q(str, " : ");
                if (value instanceof Object[]) {
                    value = Arrays.toString((Object[]) value);
                    AbstractC6405j.m14277e(value, "toString(...)");
                }
                sbM8500q.append(value);
                return sbM8500q.toString();
            case 12:
                return TableHtmlConverter.toHtml$lambda$0((OcrData.TableInfo) obj);
            case 13:
                return TableMarkdownConverter.toMarkdown$lambda$0((OcrData.TableInfo) obj);
            case 14:
                OcrData.BlockInfo it4 = (OcrData.BlockInfo) obj;
                LocalTime localTime = BasicCapsuleCreator.f10918l;
                AbstractC6405j.m14278f(it4, "it");
                return it4.toString("\n");
            case 15:
                OcrData.BlockInfo block = (OcrData.BlockInfo) obj;
                int i12 = CapsuleCreationManager.f10936l;
                AbstractC6405j.m14278f(block, "block");
                return block.toString("\n");
            default:
                OcrData.BlockInfo it5 = (OcrData.BlockInfo) obj;
                EntityCapsuleConverter.Companion companion3 = EntityCapsuleConverter.f10948g;
                AbstractC6405j.m14278f(it5, "it");
                return it5.toString("\n");
        }
    }
}
