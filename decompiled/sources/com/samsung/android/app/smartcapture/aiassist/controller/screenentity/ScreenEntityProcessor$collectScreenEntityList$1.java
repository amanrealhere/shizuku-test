package com.samsung.android.app.smartcapture.aiassist.controller.screenentity;

import androidx.fragment.app.C0436e0;
import com.samsung.android.aicraft.support.IaStatus;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.AiCraftLoggingManager;
import com.samsung.android.app.smartcapture.aiassist.logging.aicraft.AiCraftLogger;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.model.HeroEntity;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TableEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p131ey.C4371d1;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import p526wg.C11449a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessor$collectScreenEntityList$1", m18691f = "ScreenEntityProcessor.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenEntityProcessor$collectScreenEntityList$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ DataCollector f11565H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C11449a f11566L;

    /* JADX INFO: renamed from: e */
    public int f11567e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ScreenAiViewModel f11568f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ScreenEntityProcessor f11569s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenEntityProcessor$collectScreenEntityList$1(ScreenAiViewModel screenAiViewModel, ScreenEntityProcessor screenEntityProcessor, DataCollector dataCollector, C11449a c11449a, Continuation continuation) {
        super(2, continuation);
        this.f11568f = screenAiViewModel;
        this.f11569s = screenEntityProcessor;
        this.f11565H = dataCollector;
        this.f11566L = c11449a;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenEntityProcessor$collectScreenEntityList$1(this.f11568f, this.f11569s, this.f11565H, this.f11566L, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenEntityProcessor$collectScreenEntityList$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f11567e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            final ScreenAiViewModel screenAiViewModel = this.f11568f;
            C4371d1 c4371d1 = screenAiViewModel.f10561c;
            final DataCollector dataCollector = this.f11565H;
            final C11449a c11449a = this.f11566L;
            final ScreenEntityProcessor screenEntityProcessor = this.f11569s;
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessor$collectScreenEntityList$1.1
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) {
                    int i12;
                    Pair pair = (Pair) obj2;
                    ArrayList<OnScreenEntity> dataList = dataCollector.f12079a;
                    ScreenAiOption option = (ScreenAiOption) pair.f28131a;
                    List list = (List) pair.f28132b;
                    AbstractC6405j.m14278f(option, "option");
                    AbstractC6405j.m14278f(list, "list");
                    ScreenEntityProcessor screenEntityProcessor2 = screenEntityProcessor;
                    ScreenEntityHandlerFactory screenEntityHandlerFactory = screenEntityProcessor2.f11563a;
                    ScreenAiFeature feature = option.f16502a;
                    screenEntityHandlerFactory.getClass();
                    AbstractC6405j.m14278f(feature, "feature");
                    ScreenEntityProcessable screenEntityProcessable = (ScreenEntityProcessable) screenEntityHandlerFactory.f11562g.get(feature);
                    if (screenEntityProcessable != null) {
                        screenEntityProcessable.mo5877b(list);
                    }
                    AiCraftLoggingManager aiCraftLoggingManager = screenEntityProcessor2.f11564b;
                    if (aiCraftLoggingManager == null) {
                        AbstractC6405j.m14283k("aiCraftLoggingManager");
                        throw null;
                    }
                    AbstractC6405j.m14278f(dataList, "itemList");
                    if (aiCraftLoggingManager.m5957a()) {
                        AiCraftLogger aiCraftLogger = aiCraftLoggingManager.f11965b;
                        LoggerBase loggerBase = aiCraftLogger.f11986a;
                        if (aiCraftLogger.f11987b.getStatus() == IaStatus.UNAVAILABLE) {
                            loggerBase.mo6511c("AiCraftLogger", "putTotalItems - Unavailable");
                        } else {
                            JSONArray jSONArray = new JSONArray();
                            try {
                                for (OnScreenEntity onScreenEntity : dataList) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put(ImageConst.KEY_RECT, AiCraftLogger.m5970a(onScreenEntity.getF16738a()));
                                    if (onScreenEntity instanceof BoundaryEntity) {
                                        i12 = 0;
                                    } else if (onScreenEntity instanceof TextEntity) {
                                        i12 = 1;
                                    } else {
                                        i12 = onScreenEntity instanceof ClippedImageEntity ? 2 : -1;
                                    }
                                    jSONObject.put("type", i12);
                                    jSONArray.put(jSONObject);
                                }
                            } catch (JSONException e2) {
                                loggerBase.mo6510b("AiCraftLogger", "Generating putTotalItems result json failed : " + e2);
                            }
                            aiCraftLogger.f11988c.putLog("total_items", jSONArray.toString());
                        }
                    }
                    OverlayViewController overlayViewController = c11449a.f44365b.f10391k3;
                    if (overlayViewController != null) {
                        OverlayView overlayView = overlayViewController.f12735a;
                        Configuration.AiSelectConfiguration configuration = screenAiViewModel.f10562d;
                        AbstractC6405j.m14278f(dataList, "dataList");
                        AbstractC6405j.m14278f(configuration, "configuration");
                        boolean zM6808n0 = configuration.m6808n0();
                        boolean zM6811q0 = configuration.m6811q0();
                        boolean zM6813s0 = configuration.m6813s0();
                        boolean zM6809o0 = configuration.m6809o0();
                        boolean zM6810p0 = configuration.m6810p0();
                        boolean zM6812r0 = configuration.m6812r0();
                        if (zM6808n0) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : dataList) {
                                if (obj3 instanceof BoundaryEntity) {
                                    arrayList.add(obj3);
                                }
                            }
                            ArrayList<OnScreenEntity> arrayList2 = new ArrayList<>();
                            AbstractC7332o.m15757s0(arrayList, arrayList2);
                            overlayView.setBoundaryRectList(arrayList2);
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj4 : dataList) {
                                if (obj4 instanceof ObjectEntity) {
                                    arrayList3.add(obj4);
                                }
                            }
                            ArrayList<OnScreenEntity> arrayList4 = new ArrayList<>();
                            AbstractC7332o.m15757s0(arrayList3, arrayList4);
                            overlayView.setInstanceRectList(arrayList4);
                        } else {
                            overlayView.f12708M.f12564a.clear();
                            overlayView.f12708M.f12567d.clear();
                        }
                        if (zM6811q0) {
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj5 : dataList) {
                                if (obj5 instanceof ClippedImageEntity) {
                                    arrayList5.add(obj5);
                                }
                            }
                            ArrayList<OnScreenEntity> arrayList6 = new ArrayList<>();
                            AbstractC7332o.m15757s0(arrayList5, arrayList6);
                            overlayView.setObjectRectList(arrayList6);
                        } else {
                            overlayView.f12708M.f12565b.clear();
                        }
                        if (zM6813s0) {
                            ArrayList arrayList7 = new ArrayList();
                            for (Object obj6 : dataList) {
                                if (obj6 instanceof TextEntity) {
                                    arrayList7.add(obj6);
                                }
                            }
                            ArrayList<OnScreenEntity> arrayList8 = new ArrayList<>();
                            AbstractC7332o.m15757s0(arrayList7, arrayList8);
                            overlayView.setTextRectList(arrayList8);
                        } else {
                            overlayView.f12708M.f12566c.clear();
                        }
                        if (zM6809o0) {
                            ArrayList arrayList9 = new ArrayList();
                            for (Object obj7 : dataList) {
                                if (obj7 instanceof HeroEntity) {
                                    arrayList9.add(obj7);
                                }
                            }
                            ArrayList<OnScreenEntity> arrayList10 = new ArrayList<>();
                            AbstractC7332o.m15757s0(arrayList9, arrayList10);
                            overlayView.setHeroRectList(arrayList10);
                        } else {
                            overlayView.f12708M.f12568e.clear();
                        }
                        if (zM6810p0) {
                            ArrayList arrayList11 = new ArrayList();
                            for (Object obj8 : dataList) {
                                if (obj8 instanceof MultimodalEntity) {
                                    arrayList11.add(obj8);
                                }
                            }
                            ArrayList<OnScreenEntity> arrayList12 = new ArrayList<>();
                            AbstractC7332o.m15757s0(arrayList11, arrayList12);
                            overlayView.setMultimodalList(arrayList12);
                        } else {
                            overlayView.f12708M.f12569f.clear();
                        }
                        if (zM6812r0) {
                            ArrayList arrayList13 = new ArrayList();
                            for (Object obj9 : dataList) {
                                if (obj9 instanceof TableEntity) {
                                    arrayList13.add(obj9);
                                }
                            }
                            ArrayList<OnScreenEntity> arrayList14 = new ArrayList<>();
                            AbstractC7332o.m15757s0(arrayList13, arrayList14);
                            overlayView.setTableEntityList(arrayList14);
                        } else {
                            overlayView.f12708M.f12570g.clear();
                        }
                        overlayView.invalidate();
                    }
                    return Unit.f28134a;
                }
            };
            this.f11567e = 1;
            c4371d1.getClass();
            if (C4371d1.m11818n(c4371d1, interfaceC4390k, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        throw new C0436e0(6);
    }
}
