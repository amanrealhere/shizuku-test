package com.samsung.android.app.smartcapture.aiassist.controller.screenentity;

import android.content.Context;
import android.widget.FrameLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.action.ActionManager;
import com.samsung.android.app.smartcapture.aiassist.controller.AiSelectUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.HeroHighlighter;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.HeroEntity;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.SemanticText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.reflect.KClass;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p526wg.C11449a;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/HeroEntityHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/ScreenEntityProcessable;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class HeroEntityHandler implements ScreenEntityProcessable {

    /* JADX INFO: renamed from: i */
    public static final Set f11531i;

    /* JADX INFO: renamed from: j */
    public static final Set f11532j;

    /* JADX INFO: renamed from: a */
    public final Context f11533a;

    /* JADX INFO: renamed from: b */
    public final DataCollector f11534b;

    /* JADX INFO: renamed from: c */
    public final ScreenAiFeature f11535c;

    /* JADX INFO: renamed from: d */
    public final LoggerBase f11536d;

    /* JADX INFO: renamed from: e */
    public AiSelectMainLayoutBinding f11537e;

    /* JADX INFO: renamed from: f */
    public HeroHighlighter f11538f;

    /* JADX INFO: renamed from: g */
    public AiSelectUiViewModel f11539g;

    /* JADX INFO: renamed from: h */
    public C11449a f11540h;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/HeroEntityHandler$Companion;", "", "<init>", "()V", "ADD_TO_WALLET", "", "Lcom/samsung/android/app/smartcapture/solution/model/Classification;", "SPOTIFY", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f11531i = AbstractC7329l.m15683Q(new Classification[]{Classification.COUPON, Classification.MEMBERSHIP, Classification.BOARDING_PASS});
        f11532j = AbstractC7325h0.m15659g(Classification.MEDIA);
    }

    public HeroEntityHandler(Context context, DataCollector dataCollector) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(dataCollector, "dataCollector");
        this.f11533a = context;
        this.f11534b = dataCollector;
        this.f11535c = ScreenAiFeature.AUTO_HIGHLIGHT;
        Logger.f13199a.getClass();
        this.f11536d = Logger.Companion.m6513b("HeroEntityHandler");
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ScreenAiFeature getF11575b() {
        return this.f11535c;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0166  */
    /* JADX WARN: Code duplicated, block: B:102:0x0169  */
    /* JADX WARN: Code duplicated, block: B:105:0x0178  */
    /* JADX WARN: Code duplicated, block: B:107:0x0185  */
    /* JADX WARN: Code duplicated, block: B:109:0x0191  */
    /* JADX WARN: Code duplicated, block: B:110:0x0193  */
    /* JADX WARN: Code duplicated, block: B:116:0x019f  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:121:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:124:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:134:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:137:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:139:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:141:0x0202  */
    /* JADX WARN: Code duplicated, block: B:143:0x0206  */
    /* JADX WARN: Code duplicated, block: B:144:0x020a  */
    /* JADX WARN: Code duplicated, block: B:146:0x020e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0212  */
    /* JADX WARN: Code duplicated, block: B:150:0x0216  */
    /* JADX WARN: Code duplicated, block: B:151:0x021a  */
    /* JADX WARN: Code duplicated, block: B:155:0x0222  */
    /* JADX WARN: Code duplicated, block: B:157:0x022d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0233  */
    /* JADX WARN: Code duplicated, block: B:160:0x0241  */
    /* JADX WARN: Code duplicated, block: B:164:0x0250  */
    /* JADX WARN: Code duplicated, block: B:184:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0196 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00da  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:69:0x0103  */
    /* JADX WARN: Code duplicated, block: B:71:0x010f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0113  */
    /* JADX WARN: Code duplicated, block: B:75:0x0117  */
    /* JADX WARN: Code duplicated, block: B:77:0x011d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x011e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0124  */
    /* JADX WARN: Code duplicated, block: B:83:0x012e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0141  */
    /* JADX WARN: Code duplicated, block: B:90:0x0144  */
    /* JADX WARN: Code duplicated, block: B:93:0x0149  */
    /* JADX WARN: Code duplicated, block: B:94:0x014c  */
    /* JADX WARN: Code duplicated, block: B:96:0x014f  */
    /* JADX WARN: Code duplicated, block: B:99:0x015a  */
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessable
    /* JADX INFO: renamed from: b */
    public final void mo5877b(List list) {
        boolean z9;
        DataCollector dataCollector;
        boolean zIsEmpty;
        Context context;
        Iterator it;
        Object next;
        HeroEntity heroEntity;
        OnScreenEntity onScreenEntity;
        MultimodalEntity multimodalEntity;
        boolean zIsSupportAction;
        HeroEntity heroEntity2;
        SemanticText semanticText;
        OnScreenEntity onScreenEntity2;
        HeroHighlighter heroHighlighter;
        HeroHighlighter heroHighlighter2;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding;
        AiSelectAnimator aiSelectAnimator;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding2;
        HeroHighlighter heroHighlighter3;
        ArrayList arrayList;
        OnScreenEntity onScreenEntity3;
        boolean z11;
        ArrayList arrayList2;
        OnScreenEntity onScreenEntity4;
        boolean z12;
        C13113q c13113q;
        C11449a c11449a;
        AiSelectUiViewModel aiSelectUiViewModel;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding3;
        AbstractC6405j.m14278f(list, "list");
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding4 = this.f11537e;
        LoggerBase loggerBase = this.f11536d;
        if (aiSelectMainLayoutBinding4 == null || this.f11538f == null || this.f11539g == null || this.f11540h == null) {
            loggerBase.mo6510b("HeroEntityHandler is not initialized", new Object[0]);
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof HeroEntity) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            OnScreenEntity onScreenEntity5 = ((HeroEntity) next2).f16679c;
            if (onScreenEntity5 != null ? onScreenEntity5.mo7867a() : true) {
                arrayList4.add(next2);
            }
        }
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding5 = this.f11537e;
        if (aiSelectMainLayoutBinding5 == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        if (aiSelectMainLayoutBinding5.f11951r2.getVisibility() != 0) {
            loggerBase.mo6511c("User touch received.", new Object[0]);
            return;
        }
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding6 = this.f11537e;
        if (aiSelectMainLayoutBinding6 == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        if (aiSelectMainLayoutBinding6.f11951r2.m6166n()) {
            loggerBase.mo6511c("use useContextualMenu", new Object[0]);
            return;
        }
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding7 = this.f11537e;
        if (aiSelectMainLayoutBinding7 == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        if (aiSelectMainLayoutBinding7.f11951r2.f12760c.isEmpty()) {
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding8 = this.f11537e;
            if (aiSelectMainLayoutBinding8 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            if (aiSelectMainLayoutBinding8.f11951r2.f12762e.isEmpty()) {
                Rune.f13043a.getClass();
                if (((Boolean) Rune.f13034V0.getValue()).booleanValue()) {
                    aiSelectMainLayoutBinding3 = this.f11537e;
                    if (aiSelectMainLayoutBinding3 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    if (aiSelectMainLayoutBinding3.f11951r2.m6167o()) {
                        loggerBase.mo6511c("Because Proactivity capsule was already displayed, Hero rect won't be shown", new Object[0]);
                    }
                }
                z9 = false;
            } else if (!Rune.f13018N0) {
                loggerBase.mo6511c("Because there is Dot or Line, Hero rect won't be shown", new Object[0]);
            } else {
                Rune.f13043a.getClass();
                if (((Boolean) Rune.f13034V0.getValue()).booleanValue()) {
                    aiSelectMainLayoutBinding3 = this.f11537e;
                    if (aiSelectMainLayoutBinding3 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    if (aiSelectMainLayoutBinding3.f11951r2.m6167o()) {
                        loggerBase.mo6511c("Because Proactivity capsule was already displayed, Hero rect won't be shown", new Object[0]);
                    }
                }
                z9 = false;
            }
            if (z9) {
                Rune.f13043a.getClass();
                return;
            }
            KClass kClassMo14287b = AbstractC6416u.f28156a.mo14287b(HeroEntity.class);
            dataCollector = this.f11534b;
            dataCollector.m5993e(kClassMo14287b);
            dataCollector.m5989a(arrayList4);
            zIsEmpty = arrayList4.isEmpty();
            context = this.f11533a;
            if (zIsEmpty) {
                c11449a = this.f11540h;
                if (c11449a != null) {
                    AbstractC6405j.m14283k("isFtuDialogShownProvider");
                    throw null;
                }
                if (((Boolean) c11449a.invoke()).booleanValue()) {
                    return;
                }
                aiSelectUiViewModel = this.f11539g;
                if (aiSelectUiViewModel != null) {
                    aiSelectUiViewModel.m5616h(context);
                    return;
                } else {
                    AbstractC6405j.m14283k("aiSelectUiViewModel");
                    throw null;
                }
            }
            it = arrayList4.iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((HeroEntity) next).f16679c instanceof MultimodalEntity));
            heroEntity = (HeroEntity) next;
            if (heroEntity != null) {
                onScreenEntity = heroEntity.f16679c;
            } else {
                onScreenEntity = null;
            }
            if (onScreenEntity instanceof MultimodalEntity) {
                multimodalEntity = (MultimodalEntity) onScreenEntity;
            } else {
                multimodalEntity = null;
            }
            if (multimodalEntity != null) {
                c13113q = multimodalEntity.f16690e;
                if (c13113q.f48318a.isEmpty()) {
                    zIsSupportAction = false;
                } else {
                    zIsSupportAction = new ActionManager(context, multimodalEntity.f16691f, c13113q).isSupportAction();
                }
            } else {
                zIsSupportAction = false;
            }
            if (!zIsSupportAction) {
                arrayList2 = new ArrayList();
                for (Object obj2 : arrayList4) {
                    onScreenEntity4 = ((HeroEntity) obj2).f16679c;
                    if (onScreenEntity4 instanceof MultimodalEntity) {
                        z12 = false;
                    } else if (f11531i.contains(((MultimodalEntity) onScreenEntity4).f16688c)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        arrayList2.add(obj2);
                    }
                }
                arrayList4 = arrayList2;
            }
            if (!Rune.f13016M0) {
                arrayList = new ArrayList();
                for (Object obj3 : arrayList4) {
                    onScreenEntity3 = ((HeroEntity) obj3).f16679c;
                    if (onScreenEntity3 instanceof MultimodalEntity) {
                        z11 = false;
                    } else if (f11532j.contains(((MultimodalEntity) onScreenEntity3).f16688c)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        arrayList.add(obj3);
                    }
                }
                arrayList4 = arrayList;
            }
            heroEntity2 = (HeroEntity) AbstractC7332o.m15722J(arrayList4);
            if (heroEntity2 == null) {
                SALoggingHelper.f11980a.getClass();
                SALoggingHelper.m5964d(false);
                return;
            }
            SALoggingHelper.f11980a.getClass();
            SALoggingHelper.m5964d(true);
            if (heroEntity2.f16681e != null) {
                heroHighlighter3 = this.f11538f;
                if (heroHighlighter3 != null) {
                    AbstractC6405j.m14283k("heroHighlighter");
                    throw null;
                }
                heroHighlighter3.m5619b(heroEntity2.f16677a);
            } else {
                semanticText = heroEntity2.f16680d;
                if (semanticText != null) {
                    heroHighlighter2 = this.f11538f;
                    if (heroHighlighter2 != null) {
                        AbstractC6405j.m14283k("heroHighlighter");
                        throw null;
                    }
                    heroHighlighter2.m5620c(semanticText);
                } else {
                    onScreenEntity2 = heroEntity2.f16679c;
                    if (onScreenEntity2 != null) {
                        heroHighlighter = this.f11538f;
                        if (heroHighlighter != null) {
                            AbstractC6405j.m14283k("heroHighlighter");
                            throw null;
                        }
                        heroHighlighter.m5618a(onScreenEntity2, true);
                    }
                }
            }
            aiSelectMainLayoutBinding = this.f11537e;
            if (aiSelectMainLayoutBinding != null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            aiSelectMainLayoutBinding.f11951r2.m6160g();
            if (!DeviceUtils.m6291P()) {
                aiSelectAnimator = AiSelectAnimator.f12476a;
                aiSelectMainLayoutBinding2 = this.f11537e;
                if (aiSelectMainLayoutBinding2 != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                FrameLayout closeButton = aiSelectMainLayoutBinding2.f11947n2;
                AbstractC6405j.m14277e(closeButton, "closeButton");
                aiSelectAnimator.getClass();
                AiSelectAnimator.m6109b(closeButton);
            }
            loggerBase.mo6511c("Add heroObject to DebugData", new Object[0]);
            dataCollector.m5994f();
        }
        if (!Rune.f13018N0) {
            Rune.f13043a.getClass();
            if (((Boolean) Rune.f13034V0.getValue()).booleanValue()) {
                aiSelectMainLayoutBinding3 = this.f11537e;
                if (aiSelectMainLayoutBinding3 == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                if (aiSelectMainLayoutBinding3.f11951r2.m6167o()) {
                    loggerBase.mo6511c("Because Proactivity capsule was already displayed, Hero rect won't be shown", new Object[0]);
                }
                if (z9) {
                    Rune.f13043a.getClass();
                    return;
                }
                KClass kClassMo14287b2 = AbstractC6416u.f28156a.mo14287b(HeroEntity.class);
                dataCollector = this.f11534b;
                dataCollector.m5993e(kClassMo14287b2);
                dataCollector.m5989a(arrayList4);
                zIsEmpty = arrayList4.isEmpty();
                context = this.f11533a;
                if (zIsEmpty) {
                    c11449a = this.f11540h;
                    if (c11449a != null) {
                        AbstractC6405j.m14283k("isFtuDialogShownProvider");
                        throw null;
                    }
                    if (((Boolean) c11449a.invoke()).booleanValue()) {
                        aiSelectUiViewModel = this.f11539g;
                        if (aiSelectUiViewModel != null) {
                            aiSelectUiViewModel.m5616h(context);
                            return;
                        } else {
                            AbstractC6405j.m14283k("aiSelectUiViewModel");
                            throw null;
                        }
                    }
                    return;
                }
                it = arrayList4.iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((HeroEntity) next).f16679c instanceof MultimodalEntity));
                heroEntity = (HeroEntity) next;
                if (heroEntity != null) {
                    onScreenEntity = heroEntity.f16679c;
                } else {
                    onScreenEntity = null;
                }
                if (onScreenEntity instanceof MultimodalEntity) {
                    multimodalEntity = (MultimodalEntity) onScreenEntity;
                } else {
                    multimodalEntity = null;
                }
                if (multimodalEntity != null) {
                    c13113q = multimodalEntity.f16690e;
                    if (c13113q.f48318a.isEmpty()) {
                        zIsSupportAction = false;
                    } else {
                        zIsSupportAction = new ActionManager(context, multimodalEntity.f16691f, c13113q).isSupportAction();
                    }
                } else {
                    zIsSupportAction = false;
                }
                if (!zIsSupportAction) {
                    arrayList2 = new ArrayList();
                    while (r11.hasNext()) {
                        onScreenEntity4 = ((HeroEntity) obj2).f16679c;
                        if (onScreenEntity4 instanceof MultimodalEntity) {
                            z12 = false;
                        } else if (f11531i.contains(((MultimodalEntity) onScreenEntity4).f16688c)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (!z12) {
                            arrayList2.add(obj2);
                        }
                    }
                    arrayList4 = arrayList2;
                }
                if (!Rune.f13016M0) {
                    arrayList = new ArrayList();
                    while (r11.hasNext()) {
                        onScreenEntity3 = ((HeroEntity) obj3).f16679c;
                        if (onScreenEntity3 instanceof MultimodalEntity) {
                            z11 = false;
                        } else if (f11532j.contains(((MultimodalEntity) onScreenEntity3).f16688c)) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!z11) {
                            arrayList.add(obj3);
                        }
                    }
                    arrayList4 = arrayList;
                }
                heroEntity2 = (HeroEntity) AbstractC7332o.m15722J(arrayList4);
                if (heroEntity2 == null) {
                    SALoggingHelper.f11980a.getClass();
                    SALoggingHelper.m5964d(false);
                    return;
                }
                SALoggingHelper.f11980a.getClass();
                SALoggingHelper.m5964d(true);
                if (heroEntity2.f16681e != null) {
                    heroHighlighter3 = this.f11538f;
                    if (heroHighlighter3 != null) {
                        AbstractC6405j.m14283k("heroHighlighter");
                        throw null;
                    }
                    heroHighlighter3.m5619b(heroEntity2.f16677a);
                } else {
                    semanticText = heroEntity2.f16680d;
                    if (semanticText != null) {
                        heroHighlighter2 = this.f11538f;
                        if (heroHighlighter2 != null) {
                            AbstractC6405j.m14283k("heroHighlighter");
                            throw null;
                        }
                        heroHighlighter2.m5620c(semanticText);
                    } else {
                        onScreenEntity2 = heroEntity2.f16679c;
                        if (onScreenEntity2 != null) {
                            heroHighlighter = this.f11538f;
                            if (heroHighlighter != null) {
                                AbstractC6405j.m14283k("heroHighlighter");
                                throw null;
                            }
                            heroHighlighter.m5618a(onScreenEntity2, true);
                        }
                    }
                }
                aiSelectMainLayoutBinding = this.f11537e;
                if (aiSelectMainLayoutBinding != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding.f11951r2.m6160g();
                if (!DeviceUtils.m6291P()) {
                    aiSelectAnimator = AiSelectAnimator.f12476a;
                    aiSelectMainLayoutBinding2 = this.f11537e;
                    if (aiSelectMainLayoutBinding2 != null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    FrameLayout closeButton2 = aiSelectMainLayoutBinding2.f11947n2;
                    AbstractC6405j.m14277e(closeButton2, "closeButton");
                    aiSelectAnimator.getClass();
                    AiSelectAnimator.m6109b(closeButton2);
                }
                loggerBase.mo6511c("Add heroObject to DebugData", new Object[0]);
                dataCollector.m5994f();
            }
            z9 = false;
            if (z9) {
                Rune.f13043a.getClass();
                return;
            }
            KClass kClassMo14287b3 = AbstractC6416u.f28156a.mo14287b(HeroEntity.class);
            dataCollector = this.f11534b;
            dataCollector.m5993e(kClassMo14287b3);
            dataCollector.m5989a(arrayList4);
            zIsEmpty = arrayList4.isEmpty();
            context = this.f11533a;
            if (zIsEmpty) {
                c11449a = this.f11540h;
                if (c11449a != null) {
                    AbstractC6405j.m14283k("isFtuDialogShownProvider");
                    throw null;
                }
                if (((Boolean) c11449a.invoke()).booleanValue()) {
                    aiSelectUiViewModel = this.f11539g;
                    if (aiSelectUiViewModel != null) {
                        aiSelectUiViewModel.m5616h(context);
                        return;
                    } else {
                        AbstractC6405j.m14283k("aiSelectUiViewModel");
                        throw null;
                    }
                }
                return;
            }
            it = arrayList4.iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((HeroEntity) next).f16679c instanceof MultimodalEntity));
            heroEntity = (HeroEntity) next;
            if (heroEntity != null) {
                onScreenEntity = heroEntity.f16679c;
            } else {
                onScreenEntity = null;
            }
            if (onScreenEntity instanceof MultimodalEntity) {
                multimodalEntity = (MultimodalEntity) onScreenEntity;
            } else {
                multimodalEntity = null;
            }
            if (multimodalEntity != null) {
                c13113q = multimodalEntity.f16690e;
                if (c13113q.f48318a.isEmpty()) {
                    zIsSupportAction = false;
                } else {
                    zIsSupportAction = new ActionManager(context, multimodalEntity.f16691f, c13113q).isSupportAction();
                }
            } else {
                zIsSupportAction = false;
            }
            if (!zIsSupportAction) {
                arrayList2 = new ArrayList();
                while (r11.hasNext()) {
                    onScreenEntity4 = ((HeroEntity) obj2).f16679c;
                    if (onScreenEntity4 instanceof MultimodalEntity) {
                        z12 = false;
                    } else if (f11531i.contains(((MultimodalEntity) onScreenEntity4).f16688c)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        arrayList2.add(obj2);
                    }
                }
                arrayList4 = arrayList2;
            }
            if (!Rune.f13016M0) {
                arrayList = new ArrayList();
                while (r11.hasNext()) {
                    onScreenEntity3 = ((HeroEntity) obj3).f16679c;
                    if (onScreenEntity3 instanceof MultimodalEntity) {
                        z11 = false;
                    } else if (f11532j.contains(((MultimodalEntity) onScreenEntity3).f16688c)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        arrayList.add(obj3);
                    }
                }
                arrayList4 = arrayList;
            }
            heroEntity2 = (HeroEntity) AbstractC7332o.m15722J(arrayList4);
            if (heroEntity2 == null) {
                SALoggingHelper.f11980a.getClass();
                SALoggingHelper.m5964d(false);
                return;
            }
            SALoggingHelper.f11980a.getClass();
            SALoggingHelper.m5964d(true);
            if (heroEntity2.f16681e != null) {
                heroHighlighter3 = this.f11538f;
                if (heroHighlighter3 != null) {
                    AbstractC6405j.m14283k("heroHighlighter");
                    throw null;
                }
                heroHighlighter3.m5619b(heroEntity2.f16677a);
            } else {
                semanticText = heroEntity2.f16680d;
                if (semanticText != null) {
                    heroHighlighter2 = this.f11538f;
                    if (heroHighlighter2 != null) {
                        AbstractC6405j.m14283k("heroHighlighter");
                        throw null;
                    }
                    heroHighlighter2.m5620c(semanticText);
                } else {
                    onScreenEntity2 = heroEntity2.f16679c;
                    if (onScreenEntity2 != null) {
                        heroHighlighter = this.f11538f;
                        if (heroHighlighter != null) {
                            AbstractC6405j.m14283k("heroHighlighter");
                            throw null;
                        }
                        heroHighlighter.m5618a(onScreenEntity2, true);
                    }
                }
            }
            aiSelectMainLayoutBinding = this.f11537e;
            if (aiSelectMainLayoutBinding != null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            aiSelectMainLayoutBinding.f11951r2.m6160g();
            if (!DeviceUtils.m6291P()) {
                aiSelectAnimator = AiSelectAnimator.f12476a;
                aiSelectMainLayoutBinding2 = this.f11537e;
                if (aiSelectMainLayoutBinding2 != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                FrameLayout closeButton3 = aiSelectMainLayoutBinding2.f11947n2;
                AbstractC6405j.m14277e(closeButton3, "closeButton");
                aiSelectAnimator.getClass();
                AiSelectAnimator.m6109b(closeButton3);
            }
            loggerBase.mo6511c("Add heroObject to DebugData", new Object[0]);
            dataCollector.m5994f();
        }
        loggerBase.mo6511c("Because there is Dot or Line, Hero rect won't be shown", new Object[0]);
        z9 = true;
        if (z9) {
            Rune.f13043a.getClass();
            return;
        }
        KClass kClassMo14287b4 = AbstractC6416u.f28156a.mo14287b(HeroEntity.class);
        dataCollector = this.f11534b;
        dataCollector.m5993e(kClassMo14287b4);
        dataCollector.m5989a(arrayList4);
        zIsEmpty = arrayList4.isEmpty();
        context = this.f11533a;
        if (zIsEmpty) {
            c11449a = this.f11540h;
            if (c11449a != null) {
                AbstractC6405j.m14283k("isFtuDialogShownProvider");
                throw null;
            }
            if (((Boolean) c11449a.invoke()).booleanValue()) {
                aiSelectUiViewModel = this.f11539g;
                if (aiSelectUiViewModel != null) {
                    aiSelectUiViewModel.m5616h(context);
                    return;
                } else {
                    AbstractC6405j.m14283k("aiSelectUiViewModel");
                    throw null;
                }
            }
            return;
        }
        it = arrayList4.iterator();
        do {
            if (it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((HeroEntity) next).f16679c instanceof MultimodalEntity));
        heroEntity = (HeroEntity) next;
        if (heroEntity != null) {
            onScreenEntity = heroEntity.f16679c;
        } else {
            onScreenEntity = null;
        }
        if (onScreenEntity instanceof MultimodalEntity) {
            multimodalEntity = (MultimodalEntity) onScreenEntity;
        } else {
            multimodalEntity = null;
        }
        if (multimodalEntity != null) {
            c13113q = multimodalEntity.f16690e;
            if (c13113q.f48318a.isEmpty()) {
                zIsSupportAction = false;
            } else {
                zIsSupportAction = new ActionManager(context, multimodalEntity.f16691f, c13113q).isSupportAction();
            }
        } else {
            zIsSupportAction = false;
        }
        if (!zIsSupportAction) {
            arrayList2 = new ArrayList();
            while (r11.hasNext()) {
                onScreenEntity4 = ((HeroEntity) obj2).f16679c;
                if (onScreenEntity4 instanceof MultimodalEntity) {
                    z12 = false;
                } else if (f11531i.contains(((MultimodalEntity) onScreenEntity4).f16688c)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    arrayList2.add(obj2);
                }
            }
            arrayList4 = arrayList2;
        }
        if (!Rune.f13016M0) {
            arrayList = new ArrayList();
            while (r11.hasNext()) {
                onScreenEntity3 = ((HeroEntity) obj3).f16679c;
                if (onScreenEntity3 instanceof MultimodalEntity) {
                    z11 = false;
                } else if (f11532j.contains(((MultimodalEntity) onScreenEntity3).f16688c)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    arrayList.add(obj3);
                }
            }
            arrayList4 = arrayList;
        }
        heroEntity2 = (HeroEntity) AbstractC7332o.m15722J(arrayList4);
        if (heroEntity2 == null) {
            SALoggingHelper.f11980a.getClass();
            SALoggingHelper.m5964d(false);
            return;
        }
        SALoggingHelper.f11980a.getClass();
        SALoggingHelper.m5964d(true);
        if (heroEntity2.f16681e != null) {
            heroHighlighter3 = this.f11538f;
            if (heroHighlighter3 != null) {
                AbstractC6405j.m14283k("heroHighlighter");
                throw null;
            }
            heroHighlighter3.m5619b(heroEntity2.f16677a);
        } else {
            semanticText = heroEntity2.f16680d;
            if (semanticText != null) {
                heroHighlighter2 = this.f11538f;
                if (heroHighlighter2 != null) {
                    AbstractC6405j.m14283k("heroHighlighter");
                    throw null;
                }
                heroHighlighter2.m5620c(semanticText);
            } else {
                onScreenEntity2 = heroEntity2.f16679c;
                if (onScreenEntity2 != null) {
                    heroHighlighter = this.f11538f;
                    if (heroHighlighter != null) {
                        AbstractC6405j.m14283k("heroHighlighter");
                        throw null;
                    }
                    heroHighlighter.m5618a(onScreenEntity2, true);
                }
            }
        }
        aiSelectMainLayoutBinding = this.f11537e;
        if (aiSelectMainLayoutBinding != null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        aiSelectMainLayoutBinding.f11951r2.m6160g();
        if (!DeviceUtils.m6291P()) {
            aiSelectAnimator = AiSelectAnimator.f12476a;
            aiSelectMainLayoutBinding2 = this.f11537e;
            if (aiSelectMainLayoutBinding2 != null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            FrameLayout closeButton4 = aiSelectMainLayoutBinding2.f11947n2;
            AbstractC6405j.m14277e(closeButton4, "closeButton");
            aiSelectAnimator.getClass();
            AiSelectAnimator.m6109b(closeButton4);
        }
        loggerBase.mo6511c("Add heroObject to DebugData", new Object[0]);
        dataCollector.m5994f();
    }
}
