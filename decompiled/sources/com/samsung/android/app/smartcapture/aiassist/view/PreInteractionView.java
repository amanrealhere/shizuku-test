package com.samsung.android.app.smartcapture.aiassist.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleType;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.ProactiveCapsuleInterface;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.ProactiveEntityCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.util.OutGlowCapsuleHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.DelayedSALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ContextualIAManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.CategorizableScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6866o;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p004a3.AbstractC0073a;
import p008a7.RunnableC0129f;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p083d4.AbstractC3898n0;
import p111e4.C4179e;
import p131ey.AbstractC4374e1;
import p131ey.C4371d1;
import p131ey.C4426x0;
import p131ey.InterfaceC4430z0;
import p184h4.AbstractC5309a;
import p200hv.C5479h;
import p219ii.C5678c;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11726g0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0003_`aB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR#\u0010&\u001a\n !*\u0004\u0018\u00010 0 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R#\u00108\u001a\n !*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010#\u001a\u0004\b6\u00107R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020:098\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\"\u0010C\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010N\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR*\u0010V\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR*\u0010Z\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010S\"\u0004\bY\u0010UR*\u0010^\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010Q\u001a\u0004\b\\\u0010S\"\u0004\b]\u0010U¨\u0006b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/PreInteractionView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "", "setCloseButtonPosition", "(Landroid/graphics/Rect;)V", "Ljava/lang/Runnable;", "runnable", "setTranslationResultCallback", "(Ljava/lang/Runnable;)V", "getContextualCapsulesPlacementRect", "()Landroid/graphics/Rect;", "", "getProactiveObstacleRects", "()Ljava/util/List;", "", "getContextualCapsulesRectList", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "a", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "getLog", "()Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "log", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getCapsuleParent", "()Landroid/widget/LinearLayout;", "capsuleParent", "Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualLayoutManager;", "H", "getContextualLayoutManager", "()Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualLayoutManager;", "contextualLayoutManager", "Lcom/samsung/android/app/smartcapture/aiassist/controller/textextraction/TextExtractionViewModel;", "M", "Lcom/samsung/android/app/smartcapture/aiassist/controller/textextraction/TextExtractionViewModel;", "getTextExtractionViewModel", "()Lcom/samsung/android/app/smartcapture/aiassist/controller/textextraction/TextExtractionViewModel;", "setTextExtractionViewModel", "(Lcom/samsung/android/app/smartcapture/aiassist/controller/textextraction/TextExtractionViewModel;)V", "textExtractionViewModel", "Lcom/samsung/android/app/smartcapture/aiassist/view/CapsuleScrollView;", "l2", "getContextualMenu", "()Lcom/samsung/android/app/smartcapture/aiassist/view/CapsuleScrollView;", "contextualMenu", "Ley/z0;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent;", "m2", "Ley/z0;", "getEventFlow", "()Ley/z0;", "eventFlow", "", "p2", "Z", "isTranslationResultShown", "()Z", "setTranslationResultShown", "(Z)V", "Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "r2", "Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "getDownedEntity", "()Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "setDownedEntity", "(Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;)V", "downedEntity", "Lkotlin/Function0;", "s2", "Lkotlin/jvm/functions/Function0;", "getOnContextualCapsuleShown", "()Lkotlin/jvm/functions/Function0;", "setOnContextualCapsuleShown", "(Lkotlin/jvm/functions/Function0;)V", "onContextualCapsuleShown", "t2", "getOnCloseRequested", "setOnCloseRequested", "onCloseRequested", "u2", "getOnEntityDrawn", "setOnEntityDrawn", "onEntityDrawn", "AccessHelper", "Companion", "Line", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PreInteractionView extends FrameLayout {

    /* JADX INFO: renamed from: v2 */
    public static final /* synthetic */ int f12752v2 = 0;

    /* JADX INFO: renamed from: H */
    public final C6866o f12753H;

    /* JADX INFO: renamed from: L */
    public final Paint f12754L;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public TextExtractionViewModel textExtractionViewModel;

    /* JADX INFO: renamed from: Q */
    public final ArrayList f12756Q;

    /* JADX INFO: renamed from: V1 */
    public List f12757V1;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f12758a;

    /* JADX INFO: renamed from: b */
    public RectF f12759b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f12760c;

    /* JADX INFO: renamed from: d */
    public final ReentrantLock f12761d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f12762e;

    /* JADX INFO: renamed from: f */
    public final ReentrantLock f12763f;

    /* JADX INFO: renamed from: h2 */
    public final Drawable f12764h2;

    /* JADX INFO: renamed from: i2 */
    public final AccessHelper f12765i2;

    /* JADX INFO: renamed from: j2 */
    public final int f12766j2;

    /* JADX INFO: renamed from: k2 */
    public final C4371d1 f12767k2;

    /* JADX INFO: renamed from: l2 */
    public final C6866o f12768l2;

    /* JADX INFO: renamed from: m2 */
    public final C4426x0 f12769m2;

    /* JADX INFO: renamed from: n2 */
    public Runnable f12770n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f12771o2;

    /* JADX INFO: renamed from: p2, reason: from kotlin metadata */
    public boolean isTranslationResultShown;

    /* JADX INFO: renamed from: q2 */
    public Rect f12773q2;

    /* JADX INFO: renamed from: r2, reason: from kotlin metadata */
    public OnScreenEntity downedEntity;

    /* JADX INFO: renamed from: s */
    public final C6866o f12775s;

    /* JADX INFO: renamed from: s2, reason: from kotlin metadata */
    public Function0 onContextualCapsuleShown;

    /* JADX INFO: renamed from: t2, reason: from kotlin metadata */
    public Function0 onCloseRequested;

    /* JADX INFO: renamed from: u2, reason: from kotlin metadata */
    public Function0 onEntityDrawn;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/PreInteractionView$AccessHelper;", "Lh4/a;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public final class AccessHelper extends AbstractC5309a {

        /* JADX INFO: renamed from: n */
        public final String f12779n;

        public AccessHelper() {
            super(PreInteractionView.this);
            AbstractC6405j.m14277e(PreInteractionView.this.getResources().getString(R.string.acc_dot), "getString(...)");
            String string = PreInteractionView.this.getResources().getString(R.string.acc_line);
            AbstractC6405j.m14277e(string, "getString(...)");
            this.f12779n = string;
            AbstractC6405j.m14277e(PreInteractionView.this.getResources().getString(R.string.acc_object), "getString(...)");
        }

        @Override // p184h4.AbstractC5309a
        /* JADX INFO: renamed from: e */
        public final int mo6176e(float f11, float f12) {
            PreInteractionView preInteractionView = PreInteractionView.this;
            ReentrantLock reentrantLock = preInteractionView.f12761d;
            reentrantLock.lock();
            try {
                Iterator it = preInteractionView.f12760c.iterator();
                if (it.hasNext()) {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
                reentrantLock.unlock();
                for (Line line : preInteractionView.f12762e) {
                    if (line.f12781a.getF16738a().contains((int) f11, (int) f12)) {
                        return line.f12783c;
                    }
                }
                return -1;
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }

        @Override // p184h4.AbstractC5309a
        /* JADX INFO: renamed from: f */
        public final void mo6177f(ArrayList arrayList) {
            PreInteractionView preInteractionView = PreInteractionView.this;
            ReentrantLock reentrantLock = preInteractionView.f12761d;
            reentrantLock.lock();
            try {
                Iterator it = preInteractionView.f12760c.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
                reentrantLock.unlock();
                Iterator it2 = preInteractionView.f12762e.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(((Line) it2.next()).f12783c));
                }
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }

        @Override // p184h4.AbstractC5309a
        /* JADX INFO: renamed from: j */
        public final boolean mo6178j(int i11, int i12) {
            return false;
        }

        @Override // p184h4.AbstractC5309a
        /* JADX INFO: renamed from: l */
        public final void mo6179l(int i11, C4179e c4179e) {
            Object next;
            c4179e.m11583f("PreInteractionView");
            c4179e.f21295b = -1;
            AccessibilityNodeInfo accessibilityNodeInfo = c4179e.f21294a;
            PreInteractionView preInteractionView = PreInteractionView.this;
            accessibilityNodeInfo.setParent(preInteractionView);
            Iterator it = preInteractionView.f12760c.iterator();
            if (it.hasNext()) {
                throw AbstractC2834b.m8490g(it);
            }
            Iterator it2 = preInteractionView.f12762e.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((Line) next).f12783c != i11);
            Line line = (Line) next;
            if (line != null) {
                c4179e.m11585h(this.f12779n);
                accessibilityNodeInfo.setBoundsInParent(line.f12781a.getF16738a());
                accessibilityNodeInfo.setContentDescription(line.f12782b);
            }
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/PreInteractionView$Companion;", "", "<init>", "()V", "MAX_DOT_COUNT", "", "PROACTIVE_QR_CAPSULE_MAX_DISPLAYED_COUNT", "SELECTED_PROACTIVE_CAPSULE_QR", "", "SELECTED_PROACTIVE_CAPSULE_QR_OPTIONS", "SELECTED_PROACTIVE_CAPSULE_COPY", "PROACTIVE_ENTITY_CAPSULE_MAX_DISPLAYED_COUNT", "MAX_BARCODE_TITLE_LENGTH", "ACTION_ID_CREATE_MESSAGE", "ACTION_ID_CREATE_CONTACT_POINT", "ACTION_ID_CREATE_EVENT", "ACTION_ID_CREATE_REMINDER", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/PreInteractionView$Line;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public final class Line {

        /* JADX INFO: renamed from: a */
        public final OnScreenEntity f12781a;

        /* JADX INFO: renamed from: b */
        public final String f12782b;

        /* JADX INFO: renamed from: c */
        public final int f12783c;

        /* JADX INFO: renamed from: d */
        public final int f12784d;

        public Line(CategorizableScreenEntity entity, String textToRead) {
            AbstractC6405j.m14278f(entity, "entity");
            AbstractC6405j.m14278f(textToRead, "textToRead");
            this.f12781a = entity;
            this.f12782b = textToRead;
            this.f12783c = View.generateViewId();
            this.f12784d = entity.getF16738a().height() * entity.getF16738a().width();
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12785a;

        static {
            int[] iArr = new int[EntityType.values().length];
            try {
                iArr[EntityType.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntityType.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EntityType.URL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EntityType.ADDRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EntityType.UNIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EntityType.BANK_ACCOUNT_NUMBER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EntityType.DATE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EntityType.DATE_TIME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f12785a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreInteractionView(Context context) {
        this(context, null, 0, 6, null);
        AbstractC6405j.m14278f(context, "context");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v22 java.lang.Object, still in use, count: 2, list:
          (r5v22 java.lang.Object) from 0x03dc: PHI (r5 I:??) = (r5v20 java.lang.Object), (r5v22 java.lang.Object) binds: [B:94:0x03db, B:120:0x03dc] A[DONT_GENERATE, DONT_INLINE]
          (r5v22 java.lang.Object) from 0x03d2: CHECK_CAST (android.graphics.Rect) (r5v22 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX INFO: renamed from: a */
    public static void m6153a(com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView r27, java.util.List r28) {
        /*
            Method dump skipped, instruction units count: 1118
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView.m6153a(com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView, java.util.List):void");
    }

    /* JADX INFO: renamed from: b */
    public static ContextualLayoutManager m6154b(PreInteractionView preInteractionView) {
        return new ContextualLayoutManager(preInteractionView.getCapsuleParent());
    }

    /* JADX INFO: renamed from: c */
    public static void m6155c(PreInteractionView preInteractionView) {
        preInteractionView.getContextualCapsulesRectList();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = preInteractionView.f12760c;
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
        Iterator it2 = AbstractC7332o.m15747i0(arrayList).iterator();
        if (it2.hasNext()) {
            arrayList2.remove(((Number) it2.next()).intValue()).getClass();
            throw new ClassCastException();
        }
        preInteractionView.invalidate();
    }

    /* JADX INFO: renamed from: d */
    public static final Pair m6156d(PreInteractionView preInteractionView, RectF rectF, float f11, float f12) {
        return new Pair(Float.valueOf(AbstractC11346v1.m20595b(f11, rectF.left, rectF.right)), Float.valueOf(AbstractC11346v1.m20595b(f12, rectF.top, rectF.bottom)));
    }

    private final LinearLayout getCapsuleParent() {
        return (LinearLayout) this.f12775s.getValue();
    }

    private final List<Rect> getContextualCapsulesRectList() {
        ArrayList arrayList = new ArrayList();
        ContextualLayoutManager contextualLayoutManager = getContextualLayoutManager();
        ArrayList arrayList2 = contextualLayoutManager.f10259d;
        ArrayList<View> arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            KeyEvent.Callback view = ((ContextualCapsuleAdaptor) it.next()).f10868i;
            if (view == null) {
                LinearLayout linearLayout = contextualLayoutManager.f10256a;
                view = new View(linearLayout != null ? linearLayout.getContext() : null);
            }
            arrayList3.add(view);
        }
        for (View view2 : arrayList3) {
            Rect rect = new Rect();
            if (view2.getGlobalVisibleRect(rect)) {
                arrayList.add(rect);
            }
        }
        return arrayList;
    }

    private final ContextualLayoutManager getContextualLayoutManager() {
        return (ContextualLayoutManager) this.f12753H.getValue();
    }

    private final CapsuleScrollView getContextualMenu() {
        return (CapsuleScrollView) this.f12768l2.getValue();
    }

    private final List<Rect> getProactiveObstacleRects() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f12756Q.iterator();
        while (it.hasNext()) {
            Rect rect = ((ProactiveCapsuleInterface) it.next()).getF10898v();
            if (rect != null) {
                arrayList.add(new Rect(rect));
            }
        }
        arrayList.add(getContextualCapsulesPlacementRect());
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public static float m6157m(float f11, float f12, float f13, float f14) {
        double d11 = 2;
        return (float) Math.sqrt(((float) Math.pow(f13 - f11, d11)) + ((float) Math.pow(f14 - f12, d11)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        this.f12765i2.m12765d(event);
        return super.dispatchHoverEvent(event);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent event) {
        boolean zM12767h;
        AbstractC6405j.m14278f(event, "event");
        if (getFocusedChild() != null) {
            return super.dispatchKeyEvent(event);
        }
        AccessHelper accessHelper = this.f12765i2;
        accessHelper.getClass();
        if (event.getAction() != 1) {
            int keyCode = event.getKeyCode();
            if (keyCode != 61) {
                int i11 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (!event.hasNoModifiers()) {
                                zM12767h = false;
                            } else {
                                if (keyCode == 19) {
                                    i11 = 33;
                                } else if (keyCode == 21) {
                                    i11 = 17;
                                } else if (keyCode != 22) {
                                    i11 = MOCRLang.THAI;
                                }
                                int repeatCount = event.getRepeatCount() + 1;
                                int i12 = 0;
                                zM12767h = false;
                                while (i12 < repeatCount && accessHelper.m12767h(i11, null)) {
                                    i12++;
                                    zM12767h = true;
                                }
                            }
                            break;
                        case 23:
                            if (!event.hasNoModifiers() && event.getRepeatCount() == 0) {
                                zM12767h = true;
                            }
                            break;
                        default:
                            zM12767h = false;
                            break;
                    }
                } else {
                    zM12767h = !event.hasNoModifiers() ? false : false;
                }
            } else if (event.hasNoModifiers()) {
                zM12767h = accessHelper.m12767h(2, null);
            } else {
                zM12767h = event.hasModifiers(1) ? accessHelper.m12767h(1, null) : false;
            }
        } else {
            zM12767h = false;
        }
        return zM12767h || super.dispatchKeyEvent(event);
    }

    /* JADX INFO: renamed from: e */
    public final void m6158e(ProactiveEntityCapsuleAdaptor proactiveEntityCapsuleAdaptor, BasicCapsuleView basicCapsuleView, Rect rect, NamedTextEntity namedTextEntity) {
        proactiveEntityCapsuleAdaptor.mo5711f(this, basicCapsuleView, rect);
        this.f12756Q.add(proactiveEntityCapsuleAdaptor);
        SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
        String strMo7868b = namedTextEntity.mo7868b();
        sALoggingHelper.getClass();
        Context context = SALoggingHelper.f11985f;
        if (context == null) {
            AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
            throw null;
        }
        HashMap map = SamsungAnalyticsUtils.f12841a;
        HashMap map2 = new HashMap();
        map2.put("action1", strMo7868b);
        SmartCaptureSamsungAnalyticsUtils.m6197c(SamsungAnalyticsUtils.m6194a(context, 901), "9046", map2);
        DelayedSALoggingHelper.Companion companion = DelayedSALoggingHelper.f11966i;
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        companion.getClass();
        DelayedSALoggingHelper.Companion.m5960a(context2).f11974g++;
        this.f12758a.mo6511c("attachNamedTextCapsule: " + namedTextEntity.f16697c.getType() + " rect=" + namedTextEntity.f16695a + " -> capsuleRect=" + rect + ", visibility=" + getVisibility(), new Object[0]);
    }

    /* JADX INFO: renamed from: f */
    public final void m6159f() {
        ReentrantLock reentrantLock = this.f12761d;
        reentrantLock.lock();
        try {
            Iterator it = this.f12760c.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
            reentrantLock.unlock();
            getContextualLayoutManager().m5561a();
            OutGlowCapsuleHelper.f11277a.m5809a();
            ArrayList arrayList = this.f12756Q;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((ProactiveCapsuleInterface) it2.next()).mo5735c(this);
            }
            arrayList.clear();
            this.f12757V1 = null;
            invalidate();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m6160g() {
        if (getVisibility() != 8) {
            m6159f();
            setVisibility(8);
        }
    }

    public final Rect getContextualCapsulesPlacementRect() {
        int height = (getHeight() != 0 ? getHeight() : this.f12773q2.bottom) - getContextualMenu().getBottomMargin();
        return new Rect(getLeft(), height - getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_outline_height_width), getRight(), height);
    }

    public final OnScreenEntity getDownedEntity() {
        return this.downedEntity;
    }

    public final InterfaceC4430z0 getEventFlow() {
        return this.f12769m2;
    }

    public final Logger getLog() {
        return this.f12758a;
    }

    public final Function0 getOnCloseRequested() {
        return this.onCloseRequested;
    }

    public final Function0 getOnContextualCapsuleShown() {
        return this.onContextualCapsuleShown;
    }

    public final Function0 getOnEntityDrawn() {
        return this.onEntityDrawn;
    }

    public final TextExtractionViewModel getTextExtractionViewModel() {
        TextExtractionViewModel textExtractionViewModel = this.textExtractionViewModel;
        if (textExtractionViewModel != null) {
            return textExtractionViewModel;
        }
        AbstractC6405j.m14283k("textExtractionViewModel");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[LOOP:0: B:19:0x006e->B:103:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v13 java.lang.Object, still in use, count: 2, list:
          (r12v13 java.lang.Object) from 0x00d9: PHI (r12 I:??) = (r12v10 java.lang.Object), (r12v13 java.lang.Object) binds: [B:37:0x00d8, B:105:0x00d9] A[DONT_GENERATE, DONT_INLINE]
          (r12v13 java.lang.Object) from 0x00cf: CHECK_CAST (java.util.Map$Entry) (r12v13 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX INFO: renamed from: h */
    public final void m6161h(com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleAdaptor r18) {
        /*
            Method dump skipped, instruction units count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView.m6161h(com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleAdaptor):void");
    }

    /* JADX INFO: renamed from: i */
    public final void m6162i() {
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new PreInteractionView$drawDot$1(this, null), 3);
        Drawable drawable = this.f12764h2;
        boolean z9 = drawable instanceof BitmapDrawable;
        int i11 = this.f12766j2;
        if (z9) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() == null) {
                throw new IllegalArgumentException("bitmap is null");
            }
            if (i11 == bitmapDrawable.getBitmap().getWidth() && i11 == bitmapDrawable.getBitmap().getHeight()) {
                bitmapDrawable.getBitmap();
                throw null;
            }
            Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), i11, i11, true);
            throw null;
        }
        Rect bounds = drawable.getBounds();
        int i12 = bounds.left;
        int i13 = bounds.top;
        int i14 = bounds.right;
        int i15 = bounds.bottom;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i11, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, i11, i11);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(i12, i13, i14, i15);
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public final void m6163j(Canvas canvas, List list) {
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new PreInteractionView$drawLine$1(this, null), 3);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EntityData.UnderlineInfo underlineInfo = (EntityData.UnderlineInfo) it.next();
            LinearGradient linearGradient = new LinearGradient(underlineInfo.getStart().x, underlineInfo.getStart().y, underlineInfo.getEnd().x, underlineInfo.getEnd().y, new int[]{getContext().getColor(R.color.ai_select_text_entity_parsing_line_gradient_start), getContext().getColor(R.color.ai_select_text_entity_parsing_line_gradient_50), getContext().getColor(R.color.ai_select_text_entity_parsing_line_gradient_75), getContext().getColor(R.color.ai_select_text_entity_parsing_line_gradient_end)}, new float[]{0.0f, 0.5f, 0.75f, 1.0f}, Shader.TileMode.CLAMP);
            Paint paint = this.f12754L;
            paint.setShader(linearGradient);
            canvas.drawLine(underlineInfo.getStart().x, underlineInfo.getStart().y, underlineInfo.getEnd().x, underlineInfo.getEnd().y, paint);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m6164k(Canvas canvas, Rect rect) {
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new PreInteractionView$drawMultimodalLine$1(this, null), 3);
        PointF pointF = new PointF(new Point(rect.left, rect.bottom));
        PointF pointF2 = new PointF(new Point(rect.right, rect.bottom));
        LinearGradient linearGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, new int[]{getContext().getColor(R.color.ai_select_text_entity_parsing_line_gradient_start), getContext().getColor(R.color.ai_select_text_entity_parsing_line_gradient_50), getContext().getColor(R.color.ai_select_text_entity_parsing_line_gradient_75), getContext().getColor(R.color.ai_select_text_entity_parsing_line_gradient_end)}, new float[]{0.0f, 0.5f, 0.75f, 1.0f}, Shader.TileMode.CLAMP);
        Paint paint = this.f12754L;
        paint.setShader(linearGradient);
        canvas.drawLine(pointF.x, pointF.y, pointF2.x, pointF2.y, paint);
    }

    /* JADX INFO: renamed from: l */
    public final Rect m6165l(Point point, Point point2, ArrayList arrayList) {
        Object next = null;
        if (point2.x > this.f12773q2.width() || point2.y > this.f12773q2.height()) {
            return null;
        }
        int i11 = point.x;
        Rect rect = this.f12773q2;
        int iM20596c = AbstractC11346v1.m20596c(i11, rect.left, rect.right - point2.x);
        int i12 = point.y;
        Rect rect2 = this.f12773q2;
        int iM20596c2 = AbstractC11346v1.m20596c(i12, rect2.top, rect2.bottom - point2.y);
        Rect rect3 = this.f12773q2;
        List listM15712B = AbstractC7332o.m15712B(AbstractC7332o.m15743e0(AbstractC11346v1.m20599f(new C5479h(rect3.left, rect3.right - point2.x, 1), Math.max(1, point2.x / 2)), Integer.valueOf(this.f12773q2.right - point2.x)));
        Rect rect4 = this.f12773q2;
        List listM15712B2 = AbstractC7332o.m15712B(AbstractC7332o.m15743e0(AbstractC11346v1.m20599f(new C5479h(rect4.top, rect4.bottom - point2.y, 1), Math.max(1, point2.y / 2)), Integer.valueOf(this.f12773q2.bottom - point2.y)));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listM15712B.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(listM15712B2, 10));
            Iterator it2 = listM15712B2.iterator();
            while (it2.hasNext()) {
                int iIntValue2 = ((Number) it2.next()).intValue();
                arrayList3.add(new Rect(iIntValue, iIntValue2, point2.x + iIntValue, point2.y + iIntValue2));
            }
            AbstractC7337t.m15788r(arrayList2, arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList2) {
            if (m6169q((Rect) obj, arrayList)) {
                arrayList4.add(obj);
            }
        }
        Iterator it3 = arrayList4.iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                Rect rect5 = (Rect) next;
                float f11 = iM20596c;
                float f12 = iM20596c2;
                float fM6157m = m6157m(rect5.left, rect5.top, f11, f12);
                do {
                    Object next2 = it3.next();
                    Rect rect6 = (Rect) next2;
                    float fM6157m2 = m6157m(rect6.left, rect6.top, f11, f12);
                    if (Float.compare(fM6157m, fM6157m2) > 0) {
                        next = next2;
                        fM6157m = fM6157m2;
                    }
                } while (it3.hasNext());
            }
        }
        return (Rect) next;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m6166n() {
        return !getContextualLayoutManager().f10259d.isEmpty();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m6167o() {
        ArrayList arrayList = this.f12756Q;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((ProactiveCapsuleInterface) it.next()).getF10897u()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OutGlowCapsuleHelper.f11277a.m5809a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.f12762e;
        ArrayList arrayList2 = this.f12760c;
        AbstractC6405j.m14278f(canvas, "canvas");
        super.onDraw(canvas);
        if (Rune.f13018N0) {
            this.f12773q2 = DeviceUtils.m6326m(getContext(), Boolean.FALSE);
            ReentrantLock reentrantLock = this.f12761d;
            reentrantLock.lock();
            try {
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    m6162i();
                    throw null;
                }
                reentrantLock.unlock();
                ReentrantLock reentrantLock2 = this.f12763f;
                reentrantLock2.lock();
                try {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : arrayList) {
                        if (m6170r((Line) obj)) {
                            arrayList3.add(obj);
                        }
                    }
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        OnScreenEntity onScreenEntity = ((Line) it2.next()).f12781a;
                        if (onScreenEntity instanceof NamedTextEntity) {
                            m6163j(canvas, ((NamedTextEntity) onScreenEntity).f16697c.getUnderlineList());
                        } else {
                            m6164k(canvas, onScreenEntity.getF16738a());
                        }
                    }
                    Rune.f13043a.getClass();
                    if (((Boolean) Rune.f13034V0.getValue()).booleanValue()) {
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            OnScreenEntity onScreenEntity2 = ((Line) it3.next()).f12781a;
                            NamedTextEntity namedTextEntity = onScreenEntity2 instanceof NamedTextEntity ? (NamedTextEntity) onScreenEntity2 : null;
                            if (namedTextEntity != null) {
                                arrayList4.add(namedTextEntity);
                            }
                        }
                        m6172t(arrayList4);
                    }
                    reentrantLock2.unlock();
                    if (!arrayList2.isEmpty() || !arrayList.isEmpty() || m6167o() || m6166n()) {
                        Function0 function0 = this.onEntityDrawn;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        this.onEntityDrawn = null;
                    }
                } catch (Throwable th2) {
                    reentrantLock2.unlock();
                    throw th2;
                }
            } catch (Throwable th3) {
                reentrantLock.unlock();
                throw th3;
            }
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z9, int i11, Rect rect) {
        super.onFocusChanged(z9, i11, rect);
        AccessHelper accessHelper = this.f12765i2;
        int i12 = accessHelper.f24628i;
        if (i12 != Integer.MIN_VALUE) {
            accessHelper.m12762a(i12);
        }
        if (z9) {
            accessHelper.m12767h(i11, rect);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        super.onLayout(z9, i11, i12, i13, i14);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ArrayList arrayList = this.f12760c;
        if (this.downedEntity != null) {
            return true;
        }
        if (motionEvent != null && motionEvent.getAction() == 0) {
            if (this.downedEntity == null) {
                ReentrantLock reentrantLock = this.f12761d;
                reentrantLock.lock();
                try {
                    if (!arrayList.isEmpty()) {
                        int i11 = 0;
                        for (Object obj : arrayList) {
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                AbstractC7333p.m15785o();
                                throw null;
                            }
                            if (obj != null) {
                                throw new ClassCastException();
                            }
                            if (this.downedEntity == null && arrayList.size() > i11) {
                                if (arrayList.get(i11) == null) {
                                    throw null;
                                }
                                throw new ClassCastException();
                            }
                            i11 = i12;
                        }
                    }
                    reentrantLock.unlock();
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            if (this.downedEntity == null) {
                ReentrantLock reentrantLock2 = this.f12763f;
                reentrantLock2.lock();
                try {
                    ArrayList arrayList2 = this.f12762e;
                    ArrayList<Line> arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (m6170r((Line) obj2)) {
                            arrayList3.add(obj2);
                        }
                    }
                    for (Line line : arrayList3) {
                        if (line.f12781a.getF16738a().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            this.downedEntity = line.f12781a;
                        }
                    }
                    reentrantLock2.unlock();
                } catch (Throwable th3) {
                    reentrantLock2.unlock();
                    throw th3;
                }
            }
        }
        if (this.isTranslationResultShown) {
            this.f12770n2.run();
        }
        OnScreenEntity onScreenEntity = this.downedEntity;
        if (onScreenEntity == null) {
            return super.onTouchEvent(motionEvent);
        }
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new PreInteractionView$tapEntity$1(this, onScreenEntity, null), 3);
        m6160g();
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m6168p() {
        ContextualLayoutManager contextualLayoutManager = getContextualLayoutManager();
        ContextualCapsuleType type = ContextualCapsuleType.CONTEXTUAL_SAVE_SCREENSHOT;
        contextualLayoutManager.getClass();
        AbstractC6405j.m14278f(type, "type");
        return contextualLayoutManager.f10258c.containsValue(type);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m6169q(Rect rect, ArrayList arrayList) {
        int i11 = rect.left;
        Rect rect2 = this.f12773q2;
        if (i11 < rect2.left || rect.top < rect2.top || rect.right > rect2.right || rect.bottom > rect2.bottom) {
            return false;
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (Rect.intersects((Rect) it.next(), rect)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m6170r(Line line) {
        Iterator it = this.f12762e.iterator();
        while (true) {
            if (!it.hasNext()) {
                RectF rectF = new RectF(line.f12781a.getF16738a());
                RectF rectF2 = this.f12759b;
                return !(rectF2 != null ? RectF.intersects(rectF2, rectF) : false);
            }
            Line line2 = (Line) it.next();
            if (!AbstractC6405j.m14274b(line2, line)) {
                Rect f16677a = line.f12781a.getF16738a();
                OnScreenEntity onScreenEntity = line2.f12781a;
                int i11 = line2.f12784d;
                if (Rect.intersects(f16677a, onScreenEntity.getF16738a())) {
                    OnScreenEntity onScreenEntity2 = line.f12781a;
                    int i12 = line.f12784d;
                    if (!(onScreenEntity2 instanceof NamedTextEntity) ? !(!(onScreenEntity instanceof NamedTextEntity) && i12 <= i11) : !(!(onScreenEntity instanceof NamedTextEntity) || i12 <= i11)) {
                        line2 = line;
                    }
                    if (!line2.equals(line)) {
                        return false;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m6171s() {
        getContextualLayoutManager().m5561a();
        ArrayList arrayList = this.f12756Q;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ProactiveCapsuleInterface) it.next()).mo5735c(this);
        }
        arrayList.clear();
        this.f12757V1 = null;
        ReentrantLock reentrantLock = this.f12761d;
        reentrantLock.lock();
        try {
            this.f12760c.clear();
            reentrantLock.unlock();
            ReentrantLock reentrantLock2 = this.f12763f;
            reentrantLock2.lock();
            try {
                this.f12762e.clear();
                reentrantLock2.unlock();
                this.downedEntity = null;
                setVisibility(0);
                getContextualMenu().setVisibility(0);
            } catch (Throwable th2) {
                reentrantLock2.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            reentrantLock.unlock();
            throw th3;
        }
    }

    public final void setCloseButtonPosition(Rect rect) {
        AbstractC6405j.m14278f(rect, "rect");
        this.f12759b = new RectF(rect);
    }

    public final void setDownedEntity(OnScreenEntity onScreenEntity) {
        this.downedEntity = onScreenEntity;
    }

    public final void setOnCloseRequested(Function0 function0) {
        this.onCloseRequested = function0;
    }

    public final void setOnContextualCapsuleShown(Function0 function0) {
        this.onContextualCapsuleShown = function0;
    }

    public final void setOnEntityDrawn(Function0 function0) {
        this.onEntityDrawn = function0;
    }

    public final void setTextExtractionViewModel(TextExtractionViewModel textExtractionViewModel) {
        AbstractC6405j.m14278f(textExtractionViewModel, "<set-?>");
        this.textExtractionViewModel = textExtractionViewModel;
    }

    public final void setTranslationResultCallback(Runnable runnable) {
        AbstractC6405j.m14278f(runnable, "runnable");
        this.f12770n2 = runnable;
    }

    public final void setTranslationResultShown(boolean z9) {
        this.isTranslationResultShown = z9;
    }

    /* JADX INFO: renamed from: t */
    public final void m6172t(ArrayList arrayList) {
        int i11;
        ArrayList arrayList2 = this.f12756Q;
        if (arrayList2 == null || !arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            i11 = 0;
            while (it.hasNext()) {
                if ((((ProactiveCapsuleInterface) it.next()) instanceof ProactiveEntityCapsuleAdaptor) && (i11 = i11 + 1) < 0) {
                    AbstractC7333p.m15784n();
                    throw null;
                }
            }
        } else {
            i11 = 0;
        }
        if (i11 >= 2) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        final float fCenterX = this.f12773q2.centerX();
        final float fCenterY = this.f12773q2.centerY();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            NamedTextEntity namedTextEntity = (NamedTextEntity) obj;
            if (namedTextEntity.f16697c.getAction() != null) {
                int i12 = NamedTextEntity.WhenMappings.f16698a[EntityType.INSTANCE.toEntityType(namedTextEntity.f16697c.getType()).ordinal()];
                if (i12 == 1 || i12 == 2 || i12 == 3 || i12 == 4 || i12 == 5) {
                    arrayList3.add(obj);
                }
            }
        }
        List listM15754p0 = AbstractC7332o.m15754p0(arrayList3, new Comparator() { // from class: com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView$requestNamedTextCapsule$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                RectF rectF = new RectF(((NamedTextEntity) obj2).f16695a);
                PreInteractionView preInteractionView = this.f12792a;
                float f11 = fCenterX;
                float f12 = fCenterY;
                Pair pairM6156d = PreInteractionView.m6156d(preInteractionView, rectF, f11, f12);
                Float fValueOf = Float.valueOf(PreInteractionView.m6157m(((Number) pairM6156d.f28131a).floatValue(), ((Number) pairM6156d.f28132b).floatValue(), f11, f12));
                Pair pairM6156d2 = PreInteractionView.m6156d(preInteractionView, new RectF(((NamedTextEntity) obj3).f16695a), f11, f12);
                return AbstractC11726g0.m21021b(fValueOf, Float.valueOf(PreInteractionView.m6157m(((Number) pairM6156d2.f28131a).floatValue(), ((Number) pairM6156d2.f28132b).floatValue(), f11, f12)));
            }
        });
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listM15754p0) {
            NamedTextEntity namedTextEntity2 = (NamedTextEntity) obj2;
            String strM19442h = AbstractC10177l0.m19442h(namedTextEntity2.f16697c.getType(), ":", namedTextEntity2.f16697c.getText());
            if (!linkedHashSet.contains(strM19442h)) {
                linkedHashSet.add(strM19442h);
                arrayList4.add(obj2);
            }
        }
        List listM15755q0 = AbstractC7332o.m15755q0(arrayList4, 2 - i11);
        if (listM15755q0.equals(this.f12757V1)) {
            return;
        }
        this.f12757V1 = listM15755q0;
        int size = listM15755q0.size();
        int size2 = arrayList2.size();
        Rect rect = this.f12773q2;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("requestNamedTextCapsule: candidates=", ", proactiveCapsules=", ", screenRect=", size, size2);
        sbM8502s.append(rect);
        this.f12758a.mo6511c(sbM8502s.toString(), new Object[0]);
        post(new RunnableC0129f(25, this, listM15755q0));
    }

    /* JADX INFO: renamed from: u */
    public final void m6173u() {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f12762e) {
            if (hashSet.add(((Line) obj).f12781a.getF16738a())) {
                arrayList.add(obj);
            }
        }
        ContextualIAManager.Companion companion = ContextualIAManager.f12843j;
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        companion.getClass();
        ContextualIAManager.Companion.m6203a(context).m6202c(arrayList.size());
        DelayedSALoggingHelper.Companion companion2 = DelayedSALoggingHelper.f11966i;
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        companion2.getClass();
        DelayedSALoggingHelper delayedSALoggingHelperM5960a = DelayedSALoggingHelper.Companion.m5960a(context2);
        int size = arrayList.size();
        LoggerBase loggerBase = delayedSALoggingHelperM5960a.f11969b;
        loggerBase.mo6511c(AbstractC8471a.m17545f(size, "Highlighted entity count : "), new Object[0]);
        ConcurrentHashMap concurrentHashMap = delayedSALoggingHelperM5960a.f11971d;
        concurrentHashMap.put("Highlight", String.valueOf(size));
        loggerBase.mo6511c(AbstractC0073a.m158j(concurrentHashMap.get("Highlight"), "Total highlighted entity count : "), new Object[0]);
    }

    /* JADX INFO: renamed from: v */
    public final void m6174v(ArrayList arrayList, LinkedHashMap linkedHashMap) {
        AccessHelper accessHelper = this.f12765i2;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            MultimodalEntity multimodalEntity = (MultimodalEntity) obj;
            if (Rune.f13016M0 && multimodalEntity.f16688c == Classification.MEDIA) {
                arrayList2.add(obj);
            }
        }
        List<MultimodalEntity> listM15754p0 = AbstractC7332o.m15754p0(arrayList2, new Comparator() { // from class: com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView$updateMultimodalListForLine$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                MultimodalEntity multimodalEntity2 = (MultimodalEntity) obj2;
                MultimodalEntity multimodalEntity3 = (MultimodalEntity) obj3;
                return AbstractC11726g0.m21021b(Integer.valueOf(multimodalEntity2.f16686a.height() * multimodalEntity2.f16686a.width()), Integer.valueOf(multimodalEntity3.f16686a.height() * multimodalEntity3.f16686a.width()));
            }
        });
        ReentrantLock reentrantLock = this.f12763f;
        reentrantLock.lock();
        try {
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(listM15754p0, 10));
            for (MultimodalEntity multimodalEntity2 : listM15754p0) {
                arrayList3.add(new Line(multimodalEntity2, (String) linkedHashMap.getOrDefault(multimodalEntity2, "")));
            }
            ContextualIAManager.Companion companion = ContextualIAManager.f12843j;
            Context context = getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            companion.getClass();
            ContextualIAManager.Companion.m6203a(context).m6202c(arrayList3.size());
            SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (((Line) obj2).f12781a instanceof CategorizableScreenEntity) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(arrayList4, 10));
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                OnScreenEntity onScreenEntity = ((Line) it.next()).f12781a;
                AbstractC6405j.m14276d(onScreenEntity, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.solution.model.CategorizableScreenEntity");
                arrayList5.add(((CategorizableScreenEntity) onScreenEntity).mo7868b());
            }
            sALoggingHelper.getClass();
            SALoggingHelper.m5965e(arrayList5);
            this.f12762e.addAll(arrayList3);
            PreInteractionView preInteractionView = PreInteractionView.this;
            if ((preInteractionView.f12760c.isEmpty() && preInteractionView.f12762e.isEmpty()) || this.f12771o2) {
                accessHelper.m12766g();
            } else {
                this.f12771o2 = true;
                AbstractC3898n0.m11322h(this, accessHelper);
            }
            reentrantLock.unlock();
            m6173u();
            invalidate();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m6175w(ArrayList arrayList) {
        ReentrantLock reentrantLock = this.f12763f;
        reentrantLock.lock();
        try {
            HashSet hashSet = new HashSet();
            ArrayList<NamedTextEntity> arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                NamedTextEntity namedTextEntity = (NamedTextEntity) obj;
                if (hashSet.add(AbstractC7333p.m15780j(namedTextEntity.f16697c.getText(), namedTextEntity.f16695a))) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
            for (NamedTextEntity namedTextEntity2 : arrayList2) {
                arrayList3.add(new Line(namedTextEntity2, namedTextEntity2.f16697c.getText()));
            }
            ContextualIAManager.Companion companion = ContextualIAManager.f12843j;
            Context context = getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            companion.getClass();
            ContextualIAManager.Companion.m6203a(context).m6202c(arrayList3.size());
            SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (((Line) obj2).f12781a instanceof CategorizableScreenEntity) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(arrayList4, 10));
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                OnScreenEntity onScreenEntity = ((Line) it.next()).f12781a;
                AbstractC6405j.m14276d(onScreenEntity, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.solution.model.CategorizableScreenEntity");
                arrayList5.add(((CategorizableScreenEntity) onScreenEntity).mo7868b());
            }
            sALoggingHelper.getClass();
            SALoggingHelper.m5965e(arrayList5);
            this.f12762e.addAll(arrayList3);
            reentrantLock.unlock();
            AccessHelper accessHelper = this.f12765i2;
            PreInteractionView preInteractionView = PreInteractionView.this;
            if ((preInteractionView.f12760c.isEmpty() && preInteractionView.f12762e.isEmpty()) || this.f12771o2) {
                accessHelper.m12766g();
            } else {
                this.f12771o2 = true;
                AbstractC3898n0.m11322h(this, accessHelper);
            }
            m6173u();
            invalidate();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreInteractionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreInteractionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        Logger.f13199a.getClass();
        this.f12758a = Logger.Companion.m6513b("PreInteractionView");
        this.f12760c = new ArrayList();
        this.f12761d = new ReentrantLock();
        this.f12762e = new ArrayList();
        this.f12763f = new ReentrantLock();
        this.f12775s = AbstractC11248pe.m20529b(new C5678c(this, 1));
        this.f12753H = AbstractC11248pe.m20529b(new C5678c(this, 2));
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(DimensionUtilsKt.m6136a(1.5f));
        this.f12754L = paint;
        this.f12756Q = new ArrayList();
        Drawable drawable = context.getDrawable(R.drawable.dot_bg);
        AbstractC6405j.m14276d(drawable, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
        this.f12764h2 = drawable;
        this.f12765i2 = new AccessHelper();
        setFocusable(false);
        this.f12766j2 = (int) DimensionUtilsKt.m6136a(15.0f);
        DimensionUtilsKt.m6136a(16.0f);
        C4371d1 c4371d1M11835b = AbstractC4374e1.m11835b(0, 0, null, 7);
        this.f12767k2 = c4371d1M11835b;
        this.f12768l2 = AbstractC11248pe.m20529b(new C5678c(this, 3));
        this.f12769m2 = new C4426x0(c4371d1M11835b, null);
        this.f12770n2 = new RunnableC2794a(4);
        this.f12773q2 = new Rect();
        setWillNotDraw(false);
    }

    public /* synthetic */ PreInteractionView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
