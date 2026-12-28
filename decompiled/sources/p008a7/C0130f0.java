package p008a7;

import ai.C0261d;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.work.Configuration;
import androidx.work.impl.WorkDatabase;
import aq.C0742l;
import aq.C0745o;
import cg.C1700b;
import com.samsung.android.app.SmartCaptureApplication;
import com.samsung.android.app.sdk.deepsky.barcode.BarcodeProvider;
import com.samsung.android.app.sdk.deepsky.barcode.BarcodeScanner;
import com.samsung.android.app.sdk.deepsky.textextraction.Recognizer;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui.TranslateLayoutAnimator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.C2283b;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.C2284c;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.C2285d;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.EntityCapsuleConverter;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.util.LockScreenHelper;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.barcode.BarcodeProviderWrapper;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.DeepskyTextExtractor;
import com.samsung.android.ocr.AbstractC2834b;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.Ref$BooleanRef;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p015ak.C0270e;
import p021ay.AbstractC0878d0;
import p021ay.C0919r;
import p036bq.C1192c;
import p036bq.C1194e;
import p099dq.AbstractC4012c;
import p187h7.C5345n;
import p187h7.C5346o;
import p187h7.C5347p;
import p187h7.C5349r;
import p187h7.C5350s;
import p187h7.C5351t;
import p187h7.C5354w;
import p187h7.C5356y;
import p213i7.AbstractC5649c;
import p213i7.AbstractC5653g;
import p213i7.C5661o;
import p450t0.InterfaceC9679t0;
import p453t3.EnumC9711a;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10319z;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11807m9;
import p546xa.C12000s;
import p546xa.C12006v;
import p546xa.C12009w0;
import p606z6.AbstractC13055p0;
import p606z6.C13038h;
import p606z6.C13066y;
import p606z6.EnumC13047l0;
import p606z6.EnumC13048m;
import p606z6.EnumC13051n0;
import p613zg.C13137e;

/* JADX INFO: renamed from: a7.f0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0130f0 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f348a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f349b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f350c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f351d;

    public /* synthetic */ C0130f0(Object obj, Object obj2, Object obj3, int i11) {
        this.f348a = i11;
        this.f349b = obj;
        this.f350c = obj2;
        this.f351d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v37, types: [java.lang.Iterable, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        final boolean z9;
        byte[] bArr;
        int i11 = 3;
        Continuation continuation = null;
        char c11 = 1;
        int i12 = 0;
        switch (this.f348a) {
            case 0:
                C0120a0 c0120a0 = (C0120a0) this.f349b;
                String str = (String) this.f350c;
                AbstractC13055p0 abstractC13055p0 = (AbstractC13055p0) this.f351d;
                C5354w c5354wMo2143h = c0120a0.f315c.mo2143h();
                List listM12829f = c5354wMo2143h.m12829f(str);
                if (listM12829f.size() > 1) {
                    throw new UnsupportedOperationException("Can't apply UPDATE policy to the chains of work.");
                }
                C5347p c5347p = (C5347p) AbstractC7332o.m15722J(listM12829f);
                if (c5347p == null) {
                    AbstractC5649c.m13173a(new C0155s(c0120a0, str, EnumC13048m.KEEP, AbstractC7333p.m15779i(abstractC13055p0), null));
                } else {
                    String str2 = c5347p.f24749a;
                    C5349r c5349rM12828e = c5354wMo2143h.m12828e(str2);
                    if (c5349rM12828e == null) {
                        throw new IllegalStateException(AbstractC2834b.m8494k("WorkSpec with ", str2, ", that matches a name \"", str, "\", wasn't found"));
                    }
                    if (!c5349rM12828e.m12822c()) {
                        throw new UnsupportedOperationException("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
                    }
                    if (c5347p.f24750b == EnumC13047l0.CANCELLED) {
                        c5354wMo2143h.m12826c(str2);
                        AbstractC5649c.m13173a(new C0155s(c0120a0, str, EnumC13048m.KEEP, AbstractC7333p.m15779i(abstractC13055p0), null));
                    } else {
                        final C5349r c5349rM12820b = C5349r.m12820b(abstractC13055p0.f48213b, c5347p.f24749a, null, null, null, 0, 0L, 0, 0, 0L, 0, 33554430);
                        C0131g c0131g = c0120a0.f318f;
                        AbstractC6405j.m14277e(c0131g, "getProcessor(...)");
                        final WorkDatabase workDatabase = c0120a0.f315c;
                        AbstractC6405j.m14277e(workDatabase, "getWorkDatabase(...)");
                        Configuration configuration = c0120a0.f314b;
                        AbstractC6405j.m14277e(configuration, "<get-configuration>(...)");
                        final List list = c0120a0.f317e;
                        AbstractC6405j.m14277e(list, "getSchedulers(...)");
                        final Set set = abstractC13055p0.f48214c;
                        final String str3 = c5349rM12820b.f24770a;
                        final C5349r c5349rM12828e2 = workDatabase.mo2143h().m12828e(str3);
                        if (c5349rM12828e2 == null) {
                            throw new IllegalArgumentException(AbstractC2834b.m8493j("Worker with ", str3, " doesn't exist"));
                        }
                        if (c5349rM12828e2.f24771b.m22538a()) {
                            EnumC13051n0 enumC13051n0 = EnumC13051n0.NOT_APPLIED;
                        } else {
                            if (c5349rM12828e2.m12822c() ^ c5349rM12820b.m12822c()) {
                                StringBuilder sb2 = new StringBuilder("Can't update ");
                                sb2.append(c5349rM12828e2.m12822c() ? "Periodic" : "OneTime");
                                sb2.append(" Worker to ");
                                throw new UnsupportedOperationException(AbstractC0073a.m167s(sb2, c5349rM12820b.m12822c() ? "Periodic" : "OneTime", " Worker. Update operation must preserve worker's type."));
                            }
                            synchronized (c0131g.f363k) {
                                z9 = c0131g.m355c(str3) != null;
                                break;
                            }
                            if (!z9) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    ((InterfaceC0135i) it.next()).cancel(str3);
                                }
                            }
                            workDatabase.runInTransaction(new Runnable() { // from class: a7.g0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    WorkDatabase workDatabase2 = workDatabase;
                                    C5354w c5354wMo2143h2 = workDatabase2.mo2143h();
                                    C5356y c5356yMo2144i = workDatabase2.mo2144i();
                                    C5349r c5349r = c5349rM12828e2;
                                    EnumC13047l0 enumC13047l0 = c5349r.f24771b;
                                    int i13 = c5349r.f24780k;
                                    long j11 = c5349r.f24783n;
                                    int i14 = c5349r.f24789t + 1;
                                    int i15 = c5349r.f24788s;
                                    long j12 = c5349r.f24790u;
                                    int i16 = c5349r.f24791v;
                                    C5349r c5349r2 = c5349rM12820b;
                                    C5349r c5349rM12820b2 = C5349r.m12820b(c5349r2, null, enumC13047l0, null, null, i13, j11, i15, i14, j12, i16, 29613053);
                                    if (c5349r2.f24791v == 1) {
                                        c5349rM12820b2.f24790u = c5349r2.f24790u;
                                        c5349rM12820b2.f24791v++;
                                    }
                                    C5349r c5349rM13182f = AbstractC5653g.m13182f(list, c5349rM12820b2);
                                    c5354wMo2143h2.getClass();
                                    AbstractC10319z.m19575c(c5354wMo2143h2.f24803a, false, true, new C5350s(c5354wMo2143h2, c5349rM13182f, 1));
                                    c5356yMo2144i.getClass();
                                    String id2 = str3;
                                    AbstractC6405j.m14278f(id2, "id");
                                    AbstractC10319z.m19575c(c5356yMo2144i.f24808a, false, true, new C5351t(id2, 6));
                                    c5356yMo2144i.m12835a(id2, set);
                                    if (z9) {
                                        return;
                                    }
                                    c5354wMo2143h2.m12830g(-1L, id2);
                                    C5346o c5346oMo2142g = workDatabase2.mo2142g();
                                    c5346oMo2142g.getClass();
                                    AbstractC10319z.m19575c(c5346oMo2142g.f24747a, false, true, new C1700b(id2, 23));
                                }
                            });
                            if (!z9) {
                                AbstractC0141l.m372b(configuration, workDatabase, list);
                            }
                            EnumC13051n0 enumC13051n1 = EnumC13051n0.NOT_APPLIED;
                        }
                    }
                }
                return Unit.f28134a;
            case 1:
                Unit unit = Unit.f28134a;
                C0745o c0745o = (C0745o) this.f349b;
                Function2 function2 = (Function2) this.f350c;
                Function0 function0 = (Function0) this.f351d;
                C1194e c1194e = c0745o.f3594J;
                if (c0745o.f3618x.compareAndSet(false, true)) {
                    AbstractC0878d0.m2345C(c0745o.f3620z, null, null, new C0742l(c0745o, continuation, c11 == true ? 1 : 0), 3);
                }
                AtomicBoolean atomicBoolean = c0745o.f3589E;
                if (!atomicBoolean.get() && !c0745o.f3587C.get()) {
                    AbstractC4012c.m11453e("GrpcStreamOrchestrator", "onCompletedReceived");
                    if (c0745o.f3590F.get()) {
                        C1192c c1192c = (C1192c) c1194e.f5080c;
                        if (((byte[]) c1192c.f5075d).length - c1192c.f5073b > 0 || (bArr = (byte[]) c1194e.f5081d) != null) {
                            AbstractC4012c.m11452d("GrpcStreamOrchestrator", "Stream closed with incomplete buffered WorkloadResponse bytes - truncated response", null);
                            atomicBoolean.set(true);
                            c0745o.m2278k(function2, "Stream closed with incomplete buffered WorkloadResponse bytes - truncated response", 800009);
                            C0745o.m2268f(c0745o, "Stream closed with incomplete buffered WorkloadResponse bytes - truncated response", 0, 4);
                        } else if (c1194e.f5078a || !c1194e.f5079b) {
                            C0919r c0919r = c0745o.f3604j;
                            C0919r c0919r2 = c0745o.f3603i;
                            if (!c0919r2.mo2411T()) {
                                c0919r2.m2418d0(unit);
                            }
                            if (!c0919r.mo2411T()) {
                                c0919r.m2418d0(unit);
                            }
                            c0745o.f3607m.mo11473c(unit);
                            function0.invoke();
                        } else {
                            String str4 = bArr != null ? "Stream closed before WorkloadResponse.End frame received - response incomplete (pending payload dropped)" : "Stream closed before WorkloadResponse.End frame received - protocol framing error";
                            AbstractC4012c.m11452d("GrpcStreamOrchestrator", str4, null);
                            atomicBoolean.set(true);
                            c0745o.m2278k(function2, str4, 800009);
                            C0745o.m2268f(c0745o, str4, 0, 4);
                        }
                    } else {
                        c0745o.m2277j(function2);
                    }
                }
                return unit;
            case 2:
                return SmartCaptureApplication.init$lambda$4((SmartCaptureApplication) this.f349b, (Ref$BooleanRef) this.f350c, (Boolean) this.f351d);
            case 3:
                C5661o c5661o = (C5661o) this.f349b;
                UUID uuid = (UUID) this.f350c;
                C13038h c13038h = (C13038h) this.f351d;
                String string = uuid.toString();
                C13066y c13066yM22547e = C13066y.m22547e();
                String str5 = C5661o.f25767b;
                c13066yM22547e.m22549a(str5, "Updating progress for " + uuid + " (" + c13038h + ")");
                WorkDatabase workDatabase2 = c5661o.f25768a;
                workDatabase2.beginTransaction();
                try {
                    C5349r c5349rM12828e3 = workDatabase2.mo2143h().m12828e(string);
                    if (c5349rM12828e3 == null) {
                        throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    if (c5349rM12828e3.f24771b == EnumC13047l0.RUNNING) {
                        C5345n c5345n = new C5345n(string, c13038h);
                        C5346o c5346oMo2142g = workDatabase2.mo2142g();
                        c5346oMo2142g.getClass();
                        AbstractC10319z.m19575c(c5346oMo2142g.f24747a, false, true, new C0261d(18, c5346oMo2142g, c5345n));
                    } else {
                        C13066y.m22547e().m22554h(str5, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
                    }
                    workDatabase2.setTransactionSuccessful();
                    workDatabase2.endTransaction();
                    return null;
                } catch (Throwable th2) {
                    try {
                        C13066y.m22547e().m22552d(str5, "Error updating Worker progress", th2);
                        throw th2;
                    } catch (Throwable th3) {
                        workDatabase2.endTransaction();
                        throw th3;
                    }
                }
            case 4:
                NamedTextEntity namedTextEntity = (NamedTextEntity) this.f349b;
                PreInteractionView preInteractionView = (PreInteractionView) this.f350c;
                RemoteAction remoteAction = (RemoteAction) this.f351d;
                int i13 = PreInteractionView.f12752v2;
                SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
                String strMo7868b = namedTextEntity.mo7868b();
                sALoggingHelper.getClass();
                SALoggingHelper.m5969i(strMo7868b);
                LockScreenHelper lockScreenHelper = LockScreenHelper.f12442a;
                Context context = preInteractionView.getContext();
                AbstractC6405j.m14277e(context, "getContext(...)");
                LockScreenHelper.m6095a(lockScreenHelper, context, new C0270e(13, preInteractionView, remoteAction));
                return Unit.f28134a;
            case 5:
                return TranslateLayoutAnimator.playExpandLayoutAnimation$lambda$1((FrameLayout) this.f349b, (LinearLayout) this.f350c, (FrameLayout) this.f351d);
            case 6:
                Context context2 = (Context) this.f349b;
                ScreenAiContext screenAiContext = (ScreenAiContext) this.f350c;
                Bitmap bitmap = (Bitmap) this.f351d;
                Recognizer recognizerM8257a = DeepskyTextExtractor.Companion.m8257a(DeepskyTextExtractor.f17572b, context2);
                Rect rect = screenAiContext.f16478a;
                if (rect == null) {
                    rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                }
                return Boolean.valueOf(recognizerM8257a != null && recognizerM8257a.detectText(bitmap, rect));
            case 7:
                Object obj = this.f349b;
                Function1 function1 = (Function1) this.f350c;
                InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) this.f351d;
                Map mapM15648b = AbstractC7315c0.m15648b(new Pair(obj, Boolean.TRUE));
                Map map = (Map) interfaceC9679t0.getValue();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (!AbstractC6405j.m14274b(entry.getKey(), obj)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC7315c0.m15647a(linkedHashMap.size()));
                Iterator it2 = linkedHashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    linkedHashMap2.put(((Map.Entry) it2.next()).getKey(), Boolean.FALSE);
                }
                interfaceC9679t0.setValue(AbstractC7313b0.m15641h(mapM15648b, linkedHashMap2));
                function1.invoke((Map) interfaceC9679t0.getValue());
                return Unit.f28134a;
            case 8:
                Map.Entry entry2 = (Map.Entry) this.f349b;
                Function1 function3 = (Function1) this.f350c;
                InterfaceC9679t0 interfaceC9679t1 = (InterfaceC9679t0) this.f351d;
                Map mapM15648b2 = AbstractC7315c0.m15648b(new Pair(entry2.getKey(), Boolean.TRUE));
                Map map2 = (Map) interfaceC9679t1.getValue();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry entry3 : map2.entrySet()) {
                    if (!AbstractC6405j.m14274b(entry3.getKey(), entry2.getKey())) {
                        linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                    }
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(AbstractC7315c0.m15647a(linkedHashMap3.size()));
                Iterator it3 = linkedHashMap3.entrySet().iterator();
                while (it3.hasNext()) {
                    linkedHashMap4.put(((Map.Entry) it3.next()).getKey(), Boolean.FALSE);
                }
                interfaceC9679t1.setValue(AbstractC7313b0.m15641h(mapM15648b2, linkedHashMap4));
                function3.invoke((Map) interfaceC9679t1.getValue());
                return Unit.f28134a;
            case 9:
                Context context3 = (Context) this.f349b;
                Integer num = (Integer) this.f350c;
                Bitmap bitmap2 = (Bitmap) this.f351d;
                BarcodeProviderWrapper barcodeProviderWrapper = BarcodeProviderWrapper.f16970a;
                BarcodeScanner barcodeScanner = BarcodeProviderWrapper.f16971b;
                if (barcodeScanner == null) {
                    synchronized (barcodeProviderWrapper) {
                        barcodeScanner = BarcodeProviderWrapper.f16971b;
                        if (barcodeScanner == null) {
                            Context applicationContext = context3.getApplicationContext();
                            AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
                            BarcodeScanner barcodeScanner2 = BarcodeProvider.getBarcodeScanner(applicationContext);
                            BarcodeProviderWrapper.f16971b = barcodeScanner2;
                            barcodeScanner = barcodeScanner2;
                        }
                    }
                } else {
                    barcodeProviderWrapper.getClass();
                }
                return num == null ? barcodeScanner.process(bitmap2) : barcodeScanner.process(bitmap2, num.intValue());
            case 10:
                ((C12006v) this.f349b).m21447h((String) this.f350c, (C12000s) this.f351d);
                return Unit.f28134a;
            case 11:
                C12000s c12000s = (C12000s) this.f349b;
                C12009w0 c12009w0 = (C12009w0) this.f350c;
                C12006v c12006v = (C12006v) this.f351d;
                ?? r5 = c12000s.f45688v;
                Iterator it4 = r5.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).setAlpha(c12009w0.getAlpha());
                }
                if (c12009w0.getAlpha() >= 1.0f) {
                    EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
                    if (AbstractC11807m9.m21113a(enumC9711a)) {
                        StringBuilder sb3 = new StringBuilder("[");
                        StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb3, "] ", "referenceViewsAppearWithPill done id=");
                        sbM19446l.append(c12000s.f45670d);
                        sbM19446l.append(" views=");
                        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(r5, 10));
                        Iterator it5 = r5.iterator();
                        while (it5.hasNext()) {
                            arrayList.add(C12006v.m21432t((View) it5.next()));
                        }
                        sbM19446l.append(arrayList);
                        sb3.append(sbM19446l.toString());
                        AbstractC10659a.m20000a(c12006v, sb3.toString());
                    }
                    c12000s.f45688v = C7339v.f30921a;
                    c12009w0.setAlphaUpdateListener$material_release(null);
                }
                return Unit.f28134a;
            case 12:
                MultimodalEntity multimodalEntity = (MultimodalEntity) this.f349b;
                BasicCapsuleCreator basicCapsuleCreator = (BasicCapsuleCreator) this.f350c;
                Context context4 = basicCapsuleCreator.f10905a;
                C2284c c2284c = (C2284c) this.f351d;
                LocalTime localTime = BasicCapsuleCreator.f10918l;
                if (BasicCapsuleCreator.WhenMappings.f10921a[multimodalEntity.f16688c.ordinal()] == 6) {
                    basicCapsuleCreator.f10919j.m6514d("MultimodalEntityCapsule(Media) onClick", new Object[0]);
                    LockScreenHelper.m6095a(LockScreenHelper.f12442a, context4, new C2283b(c2284c, basicCapsuleCreator, i12));
                } else {
                    LockScreenHelper.m6095a(LockScreenHelper.f12442a, context4, new C2283b(basicCapsuleCreator, c2284c));
                }
                return Unit.f28134a;
            default:
                EntityCapsuleConverter entityCapsuleConverter = (EntityCapsuleConverter) this.f349b;
                C2285d c2285d = (C2285d) this.f350c;
                RemoteAction remoteAction2 = (RemoteAction) this.f351d;
                EntityCapsuleConverter.Companion companion = EntityCapsuleConverter.f10948g;
                LockScreenHelper.m6095a(LockScreenHelper.f12442a, entityCapsuleConverter.f10950a, new C13137e(i11, c2285d, remoteAction2));
                return Unit.f28134a;
        }
    }
}
