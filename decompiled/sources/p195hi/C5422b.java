package p195hi;

import a10.C0009b;
import android.graphics.Path;
import android.graphics.PointF;
import android.view.View;
import androidx.fragment.app.C0436e0;
import androidx.room.C0624a0;
import androidx.room.C0681v0;
import androidx.room.C0683w0;
import androidx.work.impl.WorkDatabase;
import ar.C0758b;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.debug.DebugCapsuleComponent;
import com.samsung.android.aidrawing.executor.ExecutorComponent;
import com.samsung.android.aidrawing.imageaction.ImageActionComponent;
import com.samsung.android.aidrawing.imagen.ImagenComponent;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.DimLayerRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.OutlineRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.UnderlineRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.PaintUtil;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.lmm.ChnLMM;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.language.Result;
import com.samsung.android.vexfwk.imageenhancer.EnhanceType;
import com.samsung.android.vexfwk.imagestyletransfer.VexFwkImageStyleTransferStyles;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkImageEffectParams;
import com.samsung.android.vexfwk.sdk.imageeffect.VexFwkImageEffectProcessor;
import com.samsung.android.vexfwk.sdk.imageenhancer.VexFwkImageEnhancer;
import com.samsung.android.vexfwk.sdk.imgstyletransfer.VexFwkImageStyleTransfer;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjectExtractor;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import jo.AbstractC6179q;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6421z;
import kotlin.jvm.internal.C6396a0;
import kotlinx.coroutines.CoroutineScope;
import lu.C6866o;
import mu.AbstractC7310a;
import mu.AbstractC7320f;
import mu.AbstractC7333p;
import mu.C7339v;
import my.C7413a;
import my.C7414b;
import p021ay.AbstractC0878d0;
import p099dq.AbstractC4012c;
import p106dy.AbstractC4065n;
import p106dy.InterfaceC4077z;
import p112e5.C4193a;
import p187h7.C5338g;
import p187h7.C5349r;
import p213i7.AbstractC5653g;
import p224iv.C5860x;
import p224iv.EnumC5861y;
import p224iv.InterfaceC5857u;
import p233j4.C6052e0;
import p233j4.C6060h0;
import p233j4.C6076p0;
import p233j4.C6093y;
import p292lp.C6803g0;
import p330ny.C7699d;
import p400qo.C8603c;
import p434ry.C9325p1;
import p434ry.C9348x0;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10207n8;
import p474u9.AbstractC10319z;
import p474u9.C10205n6;
import p522w9.AbstractC11121j1;
import p545x9.AbstractC11756i6;
import p606z6.EnumC13047l0;
import py.C8348a;
import py.C8355h;
import py.C8356i;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: hi.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5422b implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25110a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25111b;

    public /* synthetic */ C5422b(int i11, Object obj) {
        this.f25110a = i11;
        this.f25111b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        String strM14263f;
        int i11 = this.f25110a;
        C7339v c7339v = C7339v.f30921a;
        int i12 = 3;
        Object[] objArr = 0;
        Unit unit = Unit.f28134a;
        Object obj2 = this.f25111b;
        switch (i11) {
            case 0:
                ((DimLayerRenderer) obj2).m6124a(((Float) obj).floatValue());
                return unit;
            case 1:
                float fFloatValue = ((Float) obj).floatValue();
                int i13 = OutlineRenderer.f12589I;
                ((OutlineRenderer) obj2).m6129e(fFloatValue);
                return unit;
            case 2:
                UnderlineRenderer underlineRenderer = (UnderlineRenderer) obj2;
                float fFloatValue2 = ((Float) obj).floatValue();
                underlineRenderer.f12661e = fFloatValue2;
                PaintUtil.f12664a.getClass();
                underlineRenderer.f12659c.setAlpha(PaintUtil.m6138a(fFloatValue2));
                View view = (View) underlineRenderer.f12657a.get();
                if (view != null) {
                    view.invalidate();
                }
                return unit;
            case 3:
                C10205n6 c10205n6 = (C10205n6) obj2;
                WorkDatabase db2 = (WorkDatabase) obj;
                AbstractC6405j.m14278f(db2, "db");
                C4193a c4193a = C5349r.f24768A;
                C5338g c5338gMo2139d = db2.mo2139d();
                AbstractC6405j.m14278f(c10205n6, "<this>");
                ArrayList arrayList = (ArrayList) c10205n6.f41257b;
                ArrayList arrayList2 = (ArrayList) c10205n6.f41258c;
                ArrayList arrayList3 = (ArrayList) c10205n6.f41256a;
                ArrayList arrayList4 = new ArrayList();
                StringBuilder sb2 = new StringBuilder("SELECT * FROM workspec");
                ArrayList arrayList5 = (ArrayList) c10205n6.f41259d;
                String str2 = " AND";
                if (arrayList5.isEmpty()) {
                    str = " WHERE";
                } else {
                    ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(arrayList5, 10));
                    Iterator it = arrayList5.iterator();
                    while (it.hasNext()) {
                        arrayList6.add(Integer.valueOf(AbstractC11121j1.m20425k((EnumC13047l0) it.next())));
                    }
                    sb2.append(" WHERE state IN (");
                    AbstractC5653g.m13177a(arrayList6.size(), sb2);
                    sb2.append(")");
                    arrayList4.addAll(arrayList6);
                    str = " AND";
                }
                if (!arrayList3.isEmpty()) {
                    ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(arrayList3, 10));
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        arrayList7.add(((UUID) it2.next()).toString());
                    }
                    sb2.append(str.concat(" id IN ("));
                    AbstractC5653g.m13177a(arrayList3.size(), sb2);
                    sb2.append(")");
                    arrayList4.addAll(arrayList7);
                    str = " AND";
                }
                if (arrayList2.isEmpty()) {
                    str2 = str;
                } else {
                    sb2.append(str.concat(" id IN (SELECT work_spec_id FROM worktag WHERE tag IN ("));
                    AbstractC5653g.m13177a(arrayList2.size(), sb2);
                    sb2.append("))");
                    arrayList4.addAll(arrayList2);
                }
                if (!arrayList.isEmpty()) {
                    sb2.append(str2.concat(" id IN (SELECT work_spec_id FROM workname WHERE name IN ("));
                    AbstractC5653g.m13177a(arrayList.size(), sb2);
                    sb2.append("))");
                    arrayList4.addAll(arrayList);
                }
                sb2.append(";");
                String string = sb2.toString();
                AbstractC6405j.m14277e(string, "toString(...)");
                Object[] array = arrayList4.toArray(new Object[0]);
                c5338gMo2139d.getClass();
                TreeMap treeMap = C0683w0.f3309L;
                C0683w0 c0683w0M13983a = AbstractC6179q.m13983a(array != null ? array.length : 0, string);
                AbstractC10207n8.m19474a(new C0681v0(c0683w0M13983a), array);
                String strMo278l = c0683w0M13983a.mo278l();
                Object objApply = c4193a.apply((List) AbstractC10319z.m19575c(c5338gMo2139d.f24730a, true, false, new C0758b(strMo278l, new C0009b(strMo278l, new C0624a0(i12, c0683w0M13983a)), c5338gMo2139d, 5)));
                AbstractC6405j.m14277e(objApply, "apply(...)");
                return (List) objApply;
            case 4:
                C6093y c6093y = (C6093y) obj2;
                C6866o c6866o = c6093y.f27169j;
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    c6093y.f27167h.m11671c0(new C6060h0(th2));
                }
                if (c6866o.mo429b()) {
                    ((C6052e0) c6866o.getValue()).close();
                }
                return unit;
            case 5:
                File it3 = (File) obj;
                AbstractC6405j.m14278f(it3, "it");
                return new C6076p0(((CoroutineScope) obj2).mo1514d(), it3);
            case 6:
                Throwable it4 = (Throwable) obj;
                int i14 = DrawingActivity.f8378B2;
                AbstractC6405j.m14278f(it4, "it");
                LoggerBase loggerBase = ((DrawingActivity) obj2).f8380s2;
                it4.printStackTrace();
                loggerBase.m4852c("handleEvent error : " + unit, new Object[0]);
                return unit;
            case 7:
                InterfaceC4077z interfaceC4077z = (InterfaceC4077z) obj2;
                Task task = (Task) obj;
                if (task.isSuccessful()) {
                    ChnLMM.f17490b.mo6511c("extract success", new Object[0]);
                    Result result = (Result) task.getResult();
                    String content = result != null ? result.getContent() : null;
                    if (content == null) {
                        content = "";
                    }
                    ((AbstractC4065n) interfaceC4077z).mo11473c(content);
                } else {
                    ChnLMM.f17490b.mo6510b(AbstractC10177l0.m19440f(task.getException(), "extract failed : "), new Object[0]);
                    ((AbstractC4065n) interfaceC4077z).mo11473c(null);
                }
                ((AbstractC4065n) interfaceC4077z).mo11472b(null);
                return unit;
            case 8:
                C5860x it5 = (C5860x) obj;
                AbstractC6405j.m14278f(it5, "it");
                ((C6396a0) obj2).getClass();
                EnumC5861y enumC5861y = it5.f26363a;
                InterfaceC5857u interfaceC5857u = it5.f26364b;
                if (enumC5861y == null) {
                    return "*";
                }
                C6396a0 c6396a0 = interfaceC5857u instanceof C6396a0 ? (C6396a0) interfaceC5857u : null;
                String strValueOf = (c6396a0 == null || (strM14263f = c6396a0.m14263f(true)) == null) ? String.valueOf(interfaceC5857u) : strM14263f;
                int i15 = AbstractC6421z.f28159a[enumC5861y.ordinal()];
                if (i15 == 1) {
                    return strValueOf;
                }
                if (i15 == 2) {
                    return "in ".concat(strValueOf);
                }
                if (i15 == 3) {
                    return "out ".concat(strValueOf);
                }
                throw new C0436e0(7);
            case 9:
                return VexFwkImageEffectProcessor.applyEffectImpl$lambda$9$lambda$3((VexFwkImageEffectParams) obj2, (VexFwkMetadataNative) obj);
            case 10:
                return VexFwkImageEnhancer.applyImageEnhancer$lambda$11$lambda$2((EnhanceType) obj2, (VexFwkMetadataNative) obj);
            case 11:
                return obj == ((AbstractC7310a) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 12:
                AbstractC7320f abstractC7320f = (AbstractC7320f) obj2;
                Map.Entry it6 = (Map.Entry) obj;
                AbstractC6405j.m14278f(it6, "it");
                StringBuilder sb3 = new StringBuilder();
                Object key = it6.getKey();
                sb3.append(key == abstractC7320f ? "(this Map)" : String.valueOf(key));
                sb3.append('=');
                Object value = it6.getValue();
                sb3.append(value != abstractC7320f ? String.valueOf(value) : "(this Map)");
                return sb3.toString();
            case 13:
                ((C7414b) obj2).mo14315d(null);
                return unit;
            case 14:
                C8348a buildSerialDescriptor = (C8348a) obj;
                AbstractC6405j.m14278f(buildSerialDescriptor, "$this$buildSerialDescriptor");
                C8348a.m17471a(buildSerialDescriptor, "type", C9325p1.f38325b);
                C8348a.m17471a(buildSerialDescriptor, "value", AbstractC11756i6.m21069c("kotlinx.serialization.Polymorphic<" + ((C7699d) obj2).f32177a.mo14268k() + '>', C8356i.f35405b, new InterfaceC8354g[0]));
                buildSerialDescriptor.f35373b = c7339v;
                return unit;
            case 15:
                Throwable it7 = (Throwable) obj;
                AbstractC6405j.m14278f(it7, "it");
                LoggerBase loggerBase2 = ((DebugCapsuleComponent) obj2).f8911e;
                it7.printStackTrace();
                loggerBase2.m4852c("handleEvent error : " + unit, new Object[0]);
                return unit;
            case 16:
                Throwable it8 = (Throwable) obj;
                AbstractC6405j.m14278f(it8, "it");
                LoggerBase loggerBase3 = ((ExecutorComponent) obj2).f8927d;
                it8.printStackTrace();
                loggerBase3.m4852c("handleEvent error : " + unit, new Object[0]);
                return unit;
            case 17:
                C8355h c8355h = (C8355h) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return c8355h.f35398f[iIntValue] + ": " + c8355h.f35399g[iIntValue].mo17473g();
            case 18:
                Throwable it9 = (Throwable) obj;
                AbstractC6405j.m14278f(it9, "it");
                LoggerBase loggerBase4 = ((ImageActionComponent) obj2).f8972f;
                it9.printStackTrace();
                loggerBase4.m4852c("handleEvent error : " + unit, new Object[0]);
                return unit;
            case 19:
                Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder, "builder");
                builder.m6937f0((Configuration.TableSolution) obj2);
                return builder;
            case 20:
                Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder2, "builder");
                builder2.m6933b0((Configuration.MultimodalInferenceSolution) obj2);
                return builder2;
            case 21:
                Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder3, "builder");
                builder3.m6936e0((Configuration.SmallVisionLanguageModel) obj2);
                return builder3;
            case 22:
                Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder4, "builder");
                builder4.m6934c0((Configuration.ObjectExtractionSolution) obj2);
                return builder4;
            case 23:
                Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder5, "builder");
                builder5.m6935d0((Configuration.OcrSolution) obj2);
                return builder5;
            case 24:
                return VexFwkImageStyleTransfer.applyStyleTransferImpl$lambda$9$lambda$3((VexFwkImageStyleTransferStyles.Companion.StyleTransferType) obj2, (VexFwkMetadataNative) obj);
            case 25:
                C8603c c8603c = (C8603c) obj2;
                Throwable it10 = (Throwable) obj;
                AbstractC6405j.m14278f(it10, "it");
                AbstractC4012c.m11452d("ChatCompletionsUseCase", "Error during streaming", it10);
                AbstractC0878d0.m2345C(c8603c.f36286e, null, null, new C6803g0(c8603c, it10, objArr == true ? 1 : 0, 8), 3);
                return unit;
            case 26:
                Throwable it11 = (Throwable) obj;
                AbstractC6405j.m14278f(it11, "it");
                LoggerBase loggerBase5 = ((ImagenComponent) obj2).f8986e;
                it11.printStackTrace();
                loggerBase5.m4852c("handleEvent error : " + unit, new Object[0]);
                return unit;
            case 27:
                return VexFwkObjectExtractor.extractObject$lambda$5$lambda$2((PointF) obj2, (VexFwkMetadataNative) obj);
            case 28:
                return VexFwkObjectExtractor.extractObjectWithContourPath$lambda$10$lambda$7((Path) obj2, (VexFwkMetadataNative) obj);
            default:
                C8348a buildSerialDescriptor2 = (C8348a) obj;
                AbstractC6405j.m14278f(buildSerialDescriptor2, "$this$buildSerialDescriptor");
                ((C9348x0) obj2).getClass();
                buildSerialDescriptor2.f35373b = c7339v;
                return unit;
        }
    }

    public /* synthetic */ C5422b(C7414b c7414b, C7413a c7413a) {
        this.f25110a = 13;
        this.f25111b = c7414b;
    }
}
