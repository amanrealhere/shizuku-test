package aq;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableLine;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.textselection.TextSelectionHelper;
import com.samsung.android.app.settings.developermenu.ComposableSingletons$DeveloperMenuActivityKt;
import com.samsung.android.app.settings.developermenu.DeveloperMenuComponentKt;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.TextButtonToggleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.ActionLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.MoreCapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TextButtonManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.CapsuleLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.observer.CapsuleStatusObservable;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureState;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.TextEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindPolicy;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.CustomMaxHeightScrollView;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.MoreButtonLayout;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.SocialEntityExtractor;
import com.samsung.android.p064ia.support.C2740a;
import io.grpc.Metadata;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p015ak.C0270e;
import p021ay.C0891h1;
import p021ay.C0940y;
import p021ay.InterfaceC0913p;
import p024b1.C0972b;
import p036bq.AbstractC1191b;
import p036bq.AbstractC1193d;
import p036bq.C1192c;
import p036bq.C1194e;
import p036bq.EnumC1190a;
import p135f1.C4516i;
import p160fy.C4932v;
import p200hv.C5479h;
import p203hy.C5531p;
import p266ko.C6394l;
import p266ko.EnumC6393k;
import p376pp.C8245d;
import p382q0.AbstractC8454v2;
import p382q0.AbstractC8468z0;
import p395qg.C8572a;
import p403qr.AbstractC8608a1;
import p403qr.C8633i;
import p403qr.C8676w0;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p450t0.C9629d;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.InterfaceC9679t0;
import p474u9.AbstractC10128g6;
import p484uq.C10397c;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p566xx.C12163m;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: aq.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0731e implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3531a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3532b;

    public /* synthetic */ C0731e(int i11, int i12, Object obj) {
        this.f3531a = i12;
        this.f3532b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:270:0x06be  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x009a A[LOOP:0: B:21:0x0067->B:32:0x009a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:350:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0039  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14, types: [byte[], java.io.Serializable] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Job job;
        Integer num;
        int i11;
        Object next;
        Pair pair;
        Object next2;
        String str;
        String str2;
        int i12 = this.f3531a;
        boolean z9 = false;
        int i13 = 0;
        z9 = false;
        int i14 = 1;
        Unit unit = Unit.f28134a;
        Object obj3 = this.f3532b;
        switch (i12) {
            case 0:
                C0745o c0745o = (C0745o) obj3;
                C0725b c0725b = c0745o.f3602h;
                byte[] decryptedBytes = (byte[]) obj;
                ((Boolean) obj2).getClass();
                AbstractC6405j.m14278f(decryptedBytes, "decryptedBytes");
                if (decryptedBytes.length != 0) {
                    C1194e c1194e = c0745o.f3594J;
                    c1194e.getClass();
                    C1192c c1192c = (C1192c) c1194e.f5080c;
                    c1192c.getClass();
                    if (decryptedBytes.length != 0) {
                        c1192c.m2877a();
                        byte[] bArr = (byte[]) c1192c.f5075d;
                        int length = bArr.length;
                        int i15 = c1192c.f5073b;
                        int i16 = length - i15;
                        byte[] bArr2 = new byte[decryptedBytes.length + i16];
                        if (i16 > 0) {
                            System.arraycopy(bArr, i15, bArr2, 0, i16);
                        }
                        System.arraycopy(decryptedBytes, 0, bArr2, i16, decryptedBytes.length);
                        c1192c.f5075d = bArr2;
                        c1192c.f5073b = 0;
                    }
                    ArrayList<C6394l> arrayList = new ArrayList();
                    while (true) {
                        int length2 = ((byte[]) c1192c.f5075d).length - c1192c.f5073b;
                        if (length2 != 0) {
                            int i17 = AbstractC1191b.f5070a[((EnumC1190a) c1192c.f5076e).ordinal()];
                            if (i17 != 1) {
                                if (i17 != 2) {
                                    throw new C0436e0(7);
                                }
                                int i18 = c1192c.f5074c;
                                if (length2 >= i18) {
                                    byte[] bArr3 = (byte[]) c1192c.f5075d;
                                    int i19 = c1192c.f5073b;
                                    byte[] bArrM15697n = AbstractC7329l.m15697n(i19, i18 + i19, bArr3);
                                    c1192c.f5073b += c1192c.f5074c;
                                    arrayList.add(C6394l.m14251u(bArrM15697n));
                                    c1192c.f5076e = EnumC1190a.f5066a;
                                    c1192c.m2877a();
                                }
                            } else if (length2 >= 4) {
                                int i21 = ByteBuffer.wrap((byte[]) c1192c.f5075d, c1192c.f5073b, 4).getInt();
                                c1192c.f5074c = i21;
                                c1192c.f5073b += 4;
                                if (i21 < 0) {
                                    throw new C8245d(AbstractC8471a.m17545f(c1192c.f5074c, "Invalid WorkloadResponse length: "), 800009, 0);
                                }
                                if (i21 > 4194304) {
                                    throw new C8245d(AbstractC8471a.m17546g(c1192c.f5074c, "WorkloadResponse frame size ", " exceeds maximum allowed size of 4194304 bytes"), 800009, 0);
                                }
                                c1192c.f5076e = EnumC1190a.f5067b;
                            }
                        }
                    }
                    for (C6394l c6394l : arrayList) {
                        EnumC6393k enumC6393kM14253t = c6394l.m14253t();
                        int i22 = enumC6393kM14253t == null ? -1 : AbstractC1193d.f5077a[enumC6393kM14253t.ordinal()];
                        if (i22 != -1) {
                            if (i22 == 1) {
                                c1194e.f5079b = true;
                                byte[] bArr4 = (byte[]) c1194e.f5081d;
                                if (bArr4 != null) {
                                    c0725b.f3516a.invoke(c0725b.f3517b.invoke(bArr4), Boolean.FALSE);
                                }
                                c1194e.f5081d = c6394l.m14252s().m10584v();
                            } else if (i22 == 2) {
                                byte[] bArr5 = (byte[]) c1194e.f5081d;
                                if (bArr5 != null) {
                                    c0725b.f3516a.invoke(c0725b.f3517b.invoke(bArr5), Boolean.TRUE);
                                    c1194e.f5081d = null;
                                }
                                c1194e.f5078a = true;
                            } else if (i22 != 3) {
                                throw new C0436e0(7);
                            }
                        }
                    }
                }
                return unit;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                InterfaceC8701e interfaceC8701e = (InterfaceC8701e) obj2;
                InterfaceC8702f key = interfaceC8701e.getKey();
                InterfaceC8701e interfaceC8701eMo2090U = ((C4932v) obj3).f23418f.mo2090U(key);
                if (key == C0940y.f3999b) {
                    Job job2 = (Job) interfaceC8701eMo2090U;
                    Job parent = (Job) interfaceC8701e;
                    while (true) {
                        if (parent == null) {
                            job = null;
                        } else if (parent != job2 && (parent instanceof C5531p)) {
                            InterfaceC0913p interfaceC0913p = (InterfaceC0913p) C0891h1.f3941b.get((C5531p) parent);
                            parent = interfaceC0913p != null ? interfaceC0913p.getParent() : null;
                        } else {
                            job = parent;
                        }
                    }
                    if (job != job2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + job + ", expected child of " + job2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (job2 != null) {
                        iIntValue++;
                    }
                } else if (interfaceC8701e != interfaceC8701eMo2090U) {
                    iIntValue = Integer.MIN_VALUE;
                } else {
                    iIntValue++;
                }
                return Integer.valueOf(iIntValue);
            case 2:
                return Integer.valueOf(TextSelectionHelper.findNearestLineInBlockLineByLine$lambda$49((Point) obj3, (SelectableLine) obj, (SelectableLine) obj2));
            case 3:
                HashMap map = (HashMap) obj;
                String str3 = (String) obj2;
                C8633i c8633i = Metadata.f25846e;
                BitSet bitSet = AbstractC8608a1.f36298d;
                String str4 = (String) ((Metadata) obj3).m13226c(new C8676w0(str3, c8633i));
                if (str4 != null && str4.length() > 0) {
                    AbstractC6405j.m14275c(map);
                    map.put(str3, str4);
                }
                return unit;
            case 4:
                PartialRecordingController partialRecordingController = (PartialRecordingController) obj3;
                MotionEvent event = (MotionEvent) obj;
                ((Integer) obj2).getClass();
                int i23 = PartialRecordingController.f14001p;
                AbstractC6405j.m14278f(event, "event");
                if (!partialRecordingController.f14012k && (event.isFromSource(8194) || event.isFromSource(1048584))) {
                    int x2 = (int) event.getX();
                    int y6 = (int) event.getY();
                    if (partialRecordingController.m7053b().getMoveHandlerBoundRect().contains(x2, y6)) {
                        num = 1013;
                    } else if (partialRecordingController.m7053b().getLeftTopHandlerBoundRect().contains(x2, y6) || partialRecordingController.m7053b().getRightBottomHandlerBoundRect().contains(x2, y6)) {
                        num = 1017;
                    } else {
                        num = (partialRecordingController.m7053b().getRightTopHandlerBoundRect().contains(x2, y6) || partialRecordingController.m7053b().getLeftBottomHandlerBoundRect().contains(x2, y6)) ? 1016 : null;
                    }
                    if (num != null) {
                        return PointerIcon.getSystemIcon(partialRecordingController.f14002a, num.intValue());
                    }
                }
                return null;
            case 5:
                ArrayList arrayList2 = (ArrayList) obj3;
                String id2 = (String) obj;
                List rects = (List) obj2;
                C12163m c12163m = SocialEntityExtractor.f17607b;
                AbstractC6405j.m14278f(id2, "id");
                AbstractC6405j.m14278f(rects, "rects");
                if (id2.length() > 1) {
                    arrayList2.add(new Pair(id2, rects));
                }
                return unit;
            case 6:
                TextEntityHandler textEntityHandler = (TextEntityHandler) obj3;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Bitmap bitmap = (Bitmap) obj2;
                TextExtractionViewModel textExtractionViewModel = textEntityHandler.f11582g;
                if (textExtractionViewModel == null) {
                    AbstractC6405j.m14283k("textExtractionViewModel");
                    throw null;
                }
                if (!zBooleanValue) {
                    CapsuleUiViewModel capsuleUiViewModel = textEntityHandler.f11584i;
                    if (capsuleUiViewModel == null) {
                        AbstractC6405j.m14283k("capsuleUiViewModel");
                        throw null;
                    }
                    if (capsuleUiViewModel.f10821b.m5705a()) {
                        z9 = true;
                    }
                }
                textExtractionViewModel.f11890j2 = z9;
                TextExtractionViewModel textExtractionViewModel2 = textEntityHandler.f11582g;
                if (textExtractionViewModel2 == null) {
                    AbstractC6405j.m14283k("textExtractionViewModel");
                    throw null;
                }
                textExtractionViewModel2.m5948s(zBooleanValue);
                if (bitmap == null) {
                    return null;
                }
                TextExtractionViewModel textExtractionViewModel3 = textEntityHandler.f11582g;
                if (textExtractionViewModel3 != null) {
                    textExtractionViewModel3.f11891k2 = bitmap;
                    return null;
                }
                AbstractC6405j.m14283k("textExtractionViewModel");
                throw null;
            case 7:
                SelectionHandler selectionHandler = (SelectionHandler) obj3;
                int i24 = SelectionHandler.f11612A;
                AbstractC6405j.m14278f((MotionEvent) obj, "<unused var>");
                AbstractC6405j.m14278f((RectF) obj2, "<unused var>");
                TextButtonManager textButtonManager = selectionHandler.f11613a;
                GestureStateManager gestureStateManager = selectionHandler.f11626n;
                if (gestureStateManager != null) {
                    gestureStateManager.f11341b = GestureState.SelectedState.f11339a;
                }
                TextExtractionViewModel textExtractionViewModel4 = selectionHandler.f11618f;
                if (textExtractionViewModel4 == null) {
                    AbstractC6405j.m14283k("textExtractionViewModel");
                    throw null;
                }
                textExtractionViewModel4.f11890j2 = true;
                if (textExtractionViewModel4.m5942m()) {
                    textButtonManager.f10855b = 1;
                    selectionHandler.f11632t = 4;
                } else {
                    textButtonManager.f10855b = 2;
                    selectionHandler.f11632t = 0;
                }
                CropHandlerViewModel cropHandlerViewModel = selectionHandler.f11628p;
                if (cropHandlerViewModel != null) {
                    cropHandlerViewModel.m5907f();
                }
                return unit;
            case 8:
                InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) obj3;
                C9663o c9663o = (C9663o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    Object objM18834G = c9663o.m18834G();
                    if (objM18834G == C9654l.f39858a) {
                        objM18834G = new C8572a(interfaceC9679t0, 1);
                        c9663o.m18852Z(objM18834G);
                    }
                    ComposableSingletons$DeveloperMenuActivityKt.f10048a.getClass();
                    AbstractC8468z0.m17535f((Function0) objM18834G, null, false, null, null, null, ComposableSingletons$DeveloperMenuActivityKt.f10053f, c9663o, 805306374);
                }
                return unit;
            case 9:
                RewindPolicy rewindPolicy = (RewindPolicy) obj3;
                C9663o c9663o2 = (C9663o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                } else {
                    AbstractC8454v2.m17528b(AbstractC7332o.m15727O(rewindPolicy.f12200c, "\n", null, null, null, 62), AbstractC10128g6.m19371b(C4516i.f22167a, AbstractC10128g6.m19370a(c9663o2)), 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o2, 0, 131068);
                }
                return unit;
            case 10:
                Map.Entry entry = (Map.Entry) obj3;
                C9663o c9663o3 = (C9663o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && c9663o3.m18879x()) {
                    c9663o3.m18838L();
                } else {
                    AbstractC8454v2.m17528b(AbstractC12165o.m21655J(String.valueOf(entry.getKey()), "FORCE_"), null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o3, 0, 131070);
                }
                return unit;
            case 11:
                ((Integer) obj2).getClass();
                DeveloperMenuComponentKt.m5520b((C0972b) obj3, (C9663o) obj, C9629d.m18758P(7));
                return unit;
            case 12:
                ((Integer) obj2).getClass();
                DeveloperMenuComponentKt.m5522d((String) obj3, (C9663o) obj, C9629d.m18758P(7));
                return unit;
            case 13:
                ((TextExtractionViewHelper) obj3).f11842d.mo5934b((Bitmap) obj2, ((Boolean) obj).booleanValue());
                return null;
            case 14:
                MotionEvent event2 = (MotionEvent) obj;
                RectF targetBoundary = (RectF) obj2;
                AbstractC6405j.m14278f(event2, "event");
                AbstractC6405j.m14278f(targetBoundary, "targetBoundary");
                ((TextButtonToggleController) obj3).m5649a(event2, targetBoundary);
                return unit;
            case 15:
                CapsuleController capsuleController = (CapsuleController) obj3;
                List capsules = (List) obj;
                long jLongValue = ((Long) obj2).longValue();
                int i25 = CapsuleController.f10768B;
                AbstractC6405j.m14278f(capsules, "capsules");
                long j11 = capsuleController.f10782m;
                MoreCapsuleController moreCapsuleController = capsuleController.f10784o;
                ActionLayoutManager actionLayoutManager = capsuleController.f10780k;
                LinkedList linkedList = capsuleController.f10788s;
                ArrayList<AbstractCapsuleAdaptor> arrayList3 = capsuleController.f10790u;
                LoggerBase loggerBase = capsuleController.f10785p;
                if (j11 == -1) {
                    loggerBase.mo6511c("Skip entity capsules created for a cleared selection", new Object[0]);
                } else {
                    ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(capsules, 10));
                    Iterator it = capsules.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(((EntityCapsule) it.next()).f12030f);
                        i14 = i14;
                    }
                    int i26 = i14;
                    loggerBase.mo6511c("addEntityCapsule, created capsule, actionTypes: " + AbstractC7332o.m15712B(arrayList4) + ", queried timeStamp: " + jLongValue + ", latest timeStamp: " + capsuleController.f10782m, new Object[0]);
                    Iterator it2 = capsules.iterator();
                    while (it2.hasNext()) {
                        ((EntityCapsule) it2.next()).f12027d = capsuleController.f10782m;
                    }
                    HashMap map2 = capsuleController.f10791v;
                    map2.isEmpty();
                    map2.clear();
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj4 : arrayList3) {
                        if (obj4 instanceof CapsuleStatusObservable) {
                            arrayList5.add(obj4);
                        }
                    }
                    Iterator it3 = arrayList5.iterator();
                    while (it3.hasNext()) {
                        ((CapsuleStatusObservable) it3.next()).mo5730b();
                    }
                    ArrayList arrayList6 = capsuleController.f10789t;
                    int size = arrayList6.size();
                    while (true) {
                        size--;
                        if (-1 >= size) {
                            ArrayList arrayList7 = moreCapsuleController.f10853d;
                            ArrayList arrayList8 = moreCapsuleController.f10852c;
                            arrayList7.removeIf(new C2740a(24, new C10397c(28)));
                            arrayList8.removeIf(new C2740a(25, new C10397c(29)));
                            ArrayList arrayList9 = moreCapsuleController.f10853d;
                            arrayList8.removeAll(arrayList9);
                            Object objClone = arrayList9.clone();
                            AbstractC6405j.m14276d(objClone, "null cannot be cast to non-null type java.util.ArrayList<com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule>");
                            arrayList9.clear();
                            Iterator it4 = ((ArrayList) objClone).iterator();
                            while (it4.hasNext()) {
                                capsuleController.m5672a((Capsule) it4.next());
                            }
                            Iterator it5 = capsules.iterator();
                            while (it5.hasNext()) {
                                capsuleController.m5672a((EntityCapsule) it5.next());
                            }
                            CapsuleLayoutManager capsuleLayoutManager = actionLayoutManager.f10727m;
                            CapsuleLayoutManager capsuleLayoutManager2 = actionLayoutManager.f10727m;
                            if ((capsuleLayoutManager.f11067c.getVisibility() == 0 ? i26 : 0) != 0) {
                                LinearLayout linearLayout = capsuleLayoutManager2.f11071g;
                                MoreButtonLayout moreButtonLayout = capsuleLayoutManager2.f11073i;
                                linearLayout.removeAllViews();
                                moreButtonLayout.setVisibility(4);
                                linkedList.clear();
                                ArrayList arrayList10 = new ArrayList();
                                for (Object obj5 : arrayList3) {
                                    if (obj5 instanceof CapsuleStatusObservable) {
                                        arrayList10.add(obj5);
                                    }
                                }
                                Iterator it6 = arrayList10.iterator();
                                while (it6.hasNext()) {
                                    ((CapsuleStatusObservable) it6.next()).mo5730b();
                                }
                                MoreButtonLayout moreButtonLayout2 = capsuleLayoutManager2.f11073i;
                                MoreMenuDrawHelper moreMenuDrawHelper = moreButtonLayout2.f12816e;
                                if (moreMenuDrawHelper != null) {
                                    ArrayList arrayList11 = moreMenuDrawHelper.f11045h;
                                    if (moreMenuDrawHelper.f11044g != null) {
                                        Iterator it7 = arrayList11.iterator();
                                        while (it7.hasNext()) {
                                            ((CapsuleStatusObservable) it7.next()).mo5730b();
                                        }
                                        arrayList11.clear();
                                        CustomMaxHeightScrollView customMaxHeightScrollView = (CustomMaxHeightScrollView) moreMenuDrawHelper.m5764d().findViewById(R.id.entity_scroll_view);
                                        AiSelectAnimator aiSelectAnimator = AiSelectAnimator.f12476a;
                                        AbstractC6405j.m14275c(customMaxHeightScrollView);
                                        boolean z11 = moreMenuDrawHelper.f11048k;
                                        C0270e c0270e = new C0270e(i26, customMaxHeightScrollView, moreMenuDrawHelper);
                                        aiSelectAnimator.getClass();
                                        AiSelectAnimator.m6111d(customMaxHeightScrollView, z11, c0270e);
                                    }
                                }
                                moreButtonLayout2.f12816e = null;
                                if (arrayList8.isEmpty()) {
                                    moreButtonLayout.setVisibility(4);
                                } else {
                                    actionLayoutManager.m5664e();
                                    capsuleController.m5673b();
                                }
                                RectF drawingBoundaryRect = capsuleController.f10769A;
                                AbstractC6405j.m14278f(drawingBoundaryRect, "drawingBoundaryRect");
                                int iM5774b = CapsuleLayoutManager.m5774b(capsuleLayoutManager2, arrayList3);
                                float f11 = (drawingBoundaryRect.left + drawingBoundaryRect.right) / 2;
                                int dimensionPixelSize = actionLayoutManager.f10715a.getResources().getDimensionPixelSize(R.dimen.ai_select_toolbar_capsule_start_end_margin);
                                float f12 = iM5774b / 2;
                                int i27 = (int) (f11 - f12);
                                int i28 = (int) (f11 + f12);
                                ScreenBoundaryInfo screenBoundaryInfo = actionLayoutManager.f10722h;
                                int iM5975e = (int) screenBoundaryInfo.m5975e();
                                if (iM5975e < dimensionPixelSize) {
                                    iM5975e = dimensionPixelSize;
                                }
                                int iM5976f = (int) screenBoundaryInfo.m5976f();
                                int i29 = actionLayoutManager.f10723i.x - dimensionPixelSize;
                                if (iM5976f > i29) {
                                    iM5976f = i29;
                                }
                                if (i27 <= iM5975e) {
                                    i28 = iM5975e + iM5774b;
                                    i27 = iM5975e;
                                } else if (i28 >= iM5976f) {
                                    i27 = iM5976f - iM5774b;
                                    i28 = iM5976f;
                                }
                                if (screenBoundaryInfo.m5974d() != 0) {
                                    i27 = iM5976f - i28;
                                }
                                LinearLayout linearLayout2 = capsuleLayoutManager2.f11072h;
                                LinearLayout linearLayout3 = capsuleLayoutManager2.f11071g;
                                capsuleLayoutManager2.f11068d = false;
                                for (AbstractCapsuleAdaptor abstractCapsuleAdaptor : arrayList3) {
                                    int i31 = i13 + 1;
                                    BasicCapsuleView basicCapsuleViewMo5546h = abstractCapsuleAdaptor.mo5546h(linearLayout3, i13);
                                    if (basicCapsuleViewMo5546h != null) {
                                        basicCapsuleViewMo5546h.setCreatedEventTime(abstractCapsuleAdaptor.f10863d);
                                    }
                                    if (basicCapsuleViewMo5546h != null) {
                                        abstractCapsuleAdaptor.mo5712g(linearLayout3, basicCapsuleViewMo5546h, i13);
                                        linkedList.add(i13, basicCapsuleViewMo5546h);
                                    }
                                    i13 = i31;
                                }
                                ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
                                AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                                layoutParams2.setMarginStart(i27);
                                linearLayout2.setLayoutParams(layoutParams2);
                                actionLayoutManager.m5663d(arrayList3);
                            } else {
                                capsuleController.m5683m();
                                capsuleController.m5682l(true);
                            }
                        } else if (arrayList6.get(size) instanceof EntityCapsule) {
                            Object obj6 = linkedList.get(size);
                            AbstractC6405j.m14277e(obj6, "get(...)");
                            BasicCapsuleView basicCapsuleView = (BasicCapsuleView) obj6;
                            AbstractCapsuleAdaptor abstractCapsuleAdaptor2 = (AbstractCapsuleAdaptor) arrayList3.get(size);
                            arrayList6.remove(size);
                            CapsuleLayoutManager capsuleLayoutManager3 = actionLayoutManager.f10727m;
                            capsuleLayoutManager3.getClass();
                            capsuleLayoutManager3.f11071g.removeView(basicCapsuleView);
                            linkedList.remove(basicCapsuleView);
                            arrayList3.remove(abstractCapsuleAdaptor2);
                        }
                    }
                }
                return unit;
            case 16:
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                AbstractC6405j.m14278f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                int iM21647B = AbstractC12165o.m21647B(DelimitedRangesSequence, (char[]) obj3, iIntValue2, false);
                if (iM21647B < 0) {
                    return null;
                }
                return new Pair(Integer.valueOf(iM21647B), 1);
            default:
                List list = (List) obj3;
                CharSequence DelimitedRangesSequence2 = (CharSequence) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                AbstractC6405j.m14278f(DelimitedRangesSequence2, "$this$DelimitedRangesSequence");
                if (list.size() == 1) {
                    String str5 = (String) AbstractC7332o.m15748j0(list);
                    int iM21646A = AbstractC12165o.m21646A(DelimitedRangesSequence2, str5, iIntValue3, false, 4);
                    if (iM21646A < 0) {
                        pair = null;
                    } else {
                        pair = new Pair(Integer.valueOf(iM21646A), str5);
                    }
                } else {
                    int i32 = iIntValue3 >= 0 ? iIntValue3 : 0;
                    C5479h c5479h = new C5479h(i32, DelimitedRangesSequence2.length(), 1);
                    boolean z12 = DelimitedRangesSequence2 instanceof String;
                    int i33 = c5479h.f25224c;
                    int i34 = c5479h.f25223b;
                    if (z12) {
                        if ((i33 <= 0 || i32 > i34) && (i33 >= 0 || i34 > i32)) {
                            pair = null;
                        } else {
                            int i35 = i32;
                            while (true) {
                                Iterator it8 = list.iterator();
                                do {
                                    if (it8.hasNext()) {
                                        next2 = it8.next();
                                        str2 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str = (String) next2;
                                    if (str != null) {
                                        pair = new Pair(Integer.valueOf(i35), str);
                                    } else if (i35 != i34) {
                                        i35 += i33;
                                    } else {
                                        pair = null;
                                    }
                                } while (!AbstractC12172v.m21689j(0, i35, str2.length(), str2, (String) DelimitedRangesSequence2, false));
                                str = (String) next2;
                                if (str != null) {
                                    pair = new Pair(Integer.valueOf(i35), str);
                                } else if (i35 != i34) {
                                    i35 += i33;
                                } else {
                                    pair = null;
                                }
                            }
                        }
                    } else if ((i33 <= 0 || i32 > i34) && (i33 >= 0 || i34 > i32)) {
                        pair = null;
                    } else {
                        int i36 = i32;
                        while (true) {
                            Iterator it9 = list.iterator();
                            while (true) {
                                if (it9.hasNext()) {
                                    next = it9.next();
                                    String str6 = (String) next;
                                    i11 = i36;
                                    if (!AbstractC12165o.m21654I(str6, 0, DelimitedRangesSequence2, i36, str6.length(), false)) {
                                        i36 = i11;
                                    }
                                } else {
                                    i11 = i36;
                                    next = null;
                                }
                            }
                            String str7 = (String) next;
                            if (str7 != null) {
                                pair = new Pair(Integer.valueOf(i11), str7);
                            } else if (i11 != i34) {
                                i36 = i11 + i33;
                            } else {
                                pair = null;
                            }
                        }
                    }
                }
                if (pair != null) {
                    return new Pair(pair.f28131a, Integer.valueOf(((String) pair.f28132b).length()));
                }
                return null;
        }
    }

    public /* synthetic */ C0731e(int i11, Object obj) {
        this.f3531a = i11;
        this.f3532b = obj;
    }
}
