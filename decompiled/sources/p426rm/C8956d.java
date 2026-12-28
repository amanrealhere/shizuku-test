package p426rm;

import android.graphics.RectF;
import com.samsung.android.aidrawing.imagen.gemini.GeminiService;
import com.samsung.android.app.sdk.deepsky.screenai.normalizer.DateNormalizer;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualActionController;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.solution.model.TableCell;
import com.samsung.android.sdk.routines.p070v3.data.parameter.ParameterFactory;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjectExtractor;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkVideoObjectRemover;
import com.samsung.android.vexfwk.sdk.winedetector.VexFwkWineDetector;
import gs.C5150b;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p154fs.C4851f;
import p154fs.C4858i0;
import p233j4.C6042b;
import p302m4.C7149a;
import p355os.AbstractC7975c0;
import p461tq.AbstractC9875z0;
import p463ty.AbstractC9927z;
import p469u4.C10024a;
import p474u9.AbstractC10229q;
import p545x9.AbstractC11726g0;
import py.C8348a;
import si.C9453a;
import sy.AbstractC9575m;
import sy.C9578p;

/* JADX INFO: renamed from: rm.d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8956d implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37267a;

    public /* synthetic */ C8956d(int i11) {
        this.f37267a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f37267a;
        boolean z9 = true;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                return VexFwkObjectExtractor.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
            case 1:
                return VexFwkObjectExtractor.configure$lambda$1((VexFwkObjectExtractor) obj);
            case 2:
                return VexFwkVideoObjectRemover.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
            case 3:
                return VexFwkVideoObjectRemover.configure$lambda$1((VexFwkVideoObjectRemover) obj);
            case 4:
                TableCell it = (TableCell) obj;
                AbstractC6405j.m14278f(it, "it");
                return Integer.valueOf(it.f16732b);
            case 5:
                TableCell it2 = (TableCell) obj;
                AbstractC6405j.m14278f(it2, "it");
                return Integer.valueOf(it2.f16733c);
            case 6:
                List lineWords = (List) obj;
                AbstractC6405j.m14278f(lineWords, "lineWords");
                return AbstractC7332o.m15727O(AbstractC7332o.m15754p0(lineWords, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.model.TableEntityKt$formatCellWordsToText$lambda$1$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        return AbstractC11726g0.m21021b(Integer.valueOf(((OcrData.WordInfo) obj2).getRect().left), Integer.valueOf(((OcrData.WordInfo) obj3).getRect().left));
                    }
                }), " ", null, null, new C8956d(7), 30);
            case 7:
                OcrData.WordInfo it3 = (OcrData.WordInfo) obj;
                AbstractC6405j.m14278f(it3, "it");
                return it3.toString();
            case 8:
                return VexFwkWineDetector.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
            case 9:
                return VexFwkWineDetector.configure$lambda$1((VexFwkWineDetector) obj);
            case 10:
                C8348a buildSerialDescriptor = (C8348a) obj;
                AbstractC6405j.m14278f(buildSerialDescriptor, "$this$buildSerialDescriptor");
                C8348a.m17471a(buildSerialDescriptor, "JsonPrimitive", new C9578p(new C9453a(23)));
                C8348a.m17471a(buildSerialDescriptor, "JsonNull", new C9578p(new C9453a(24)));
                C8348a.m17471a(buildSerialDescriptor, "JsonLiteral", new C9578p(new C9453a(25)));
                C8348a.m17471a(buildSerialDescriptor, "JsonObject", new C9578p(new C9453a(26)));
                C8348a.m17471a(buildSerialDescriptor, "JsonArray", new C9578p(new C9453a(27)));
                return unit;
            case 11:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC6405j.m14278f(entry, "<destruct>");
                String str = (String) entry.getKey();
                AbstractC9575m abstractC9575m = (AbstractC9575m) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                AbstractC9927z.m19180a(sb2, str);
                sb2.append(':');
                sb2.append(abstractC9575m);
                String string = sb2.toString();
                AbstractC6405j.m14277e(string, "toString(...)");
                return string;
            case 12:
                Byte b9 = (Byte) obj;
                b9.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b9}, 1));
            case 13:
                Byte b11 = (Byte) obj;
                b11.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b11}, 1));
            case 14:
                AbstractC6405j.m14278f((C6042b) obj, "it");
                AbstractC9875z0.m19093l("checkpoint DataStore file was corrupt and was reset");
                return new C7149a(z9);
            case 15:
                C10024a it4 = (C10024a) obj;
                AbstractC6405j.m14278f(it4, "it");
                return "[" + it4 + ']';
            case 16:
                AbstractC6405j.m14278f((RectF) obj, "it");
                return unit;
            case 17:
                C4851f defaultRequest = (C4851f) obj;
                GeminiService.Companion companion = GeminiService.Companion.f9284a;
                AbstractC6405j.m14278f(defaultRequest, "$this$defaultRequest");
                AbstractC7975c0.m17048b(defaultRequest.f23223b, "https://us-central1-aiplatform.googleapis.com");
                return unit;
            case 18:
                C4858i0 install = (C4858i0) obj;
                GeminiService.Companion companion2 = GeminiService.Companion.f9284a;
                AbstractC6405j.m14278f(install, "$this$install");
                C4858i0.m12334a(20000L);
                install.f23240b = 20000L;
                return unit;
            case 19:
                C5150b install2 = (C5150b) obj;
                GeminiService.Companion companion3 = GeminiService.Companion.f9284a;
                AbstractC6405j.m14278f(install2, "$this$install");
                AbstractC10229q.m19493a(install2);
                return unit;
            case 20:
                return DateNormalizer.normalizeRRule$lambda$25((Map.Entry) obj);
            case 21:
                LocalTime localTime = ContextualActionController.f10222i;
                AbstractC6405j.m14278f((List) obj, "it");
                return unit;
            case 22:
                LocalTime localTime2 = ContextualActionController.f10222i;
                AbstractC6405j.m14278f((List) obj, "it");
                return unit;
            case 23:
                LocalTime localTime3 = ContextualActionController.f10222i;
                AbstractC6405j.m14278f((List) obj, "it");
                return unit;
            case 24:
                LocalTime localTime4 = ContextualActionController.f10222i;
                AbstractC6405j.m14278f((List) obj, "it");
                return unit;
            case 25:
                Throwable it5 = (Throwable) obj;
                C2paEmbedder c2paEmbedder = C2paEmbedder.f13120a;
                AbstractC6405j.m14278f(it5, "it");
                return it5.getCause();
            case 26:
                return ParameterFactory.m8567a((String) obj);
            case 27:
                return ParameterFactory.m8574b((String) obj);
            case 28:
                return ParameterFactory.m8575c((String) obj);
            default:
                return ParameterFactory.m8576d((String) obj);
        }
    }
}
