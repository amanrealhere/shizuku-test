package com.samsung.android.app.smartcapture.aiassist.controller.gesture;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.samsung.android.aicraft.support.IaStatus;
import com.samsung.android.app.smartcapture.aiassist.controller.AiSelectUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.HeroHighlighter;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.SelectionMethod;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.AiCraftLoggingManager;
import com.samsung.android.app.smartcapture.aiassist.logging.aicraft.AiCraftLogger;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.model.selectionrect.CropBoundaryRectData;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.TextHighlightRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtils;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.util.PreferenceUtil;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p526wg.C11449a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/SelectGestureHandler;", "Landroid/view/GestureDetector$OnGestureListener;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SelectGestureHandler implements GestureDetector.OnGestureListener {

    /* JADX INFO: renamed from: a */
    public final SelectionHandler f11358a;

    /* JADX INFO: renamed from: b */
    public final GestureStateManager f11359b;

    /* JADX INFO: renamed from: c */
    public final TouchGestureScrollHandler f11360c;

    /* JADX INFO: renamed from: d */
    public final LongPressGestureHandler f11361d;

    /* JADX INFO: renamed from: e */
    public final CropBoundaryHolder f11362e;

    /* JADX INFO: renamed from: f */
    public final AiCraftLoggingManager f11363f;

    /* JADX INFO: renamed from: g */
    public final LoggerBase f11364g;

    /* JADX INFO: renamed from: h */
    public Activity f11365h;

    /* JADX INFO: renamed from: i */
    public CapsuleUiViewModel f11366i;

    /* JADX INFO: renamed from: j */
    public AiSelectUiViewModel f11367j;

    /* JADX INFO: renamed from: k */
    public ObjectCaptureViewModel f11368k;

    /* JADX INFO: renamed from: l */
    public CropHandlerViewModel f11369l;

    /* JADX INFO: renamed from: m */
    public TextExtractionViewModel f11370m;

    /* JADX INFO: renamed from: n */
    public C11449a f11371n;

    /* JADX INFO: renamed from: o */
    public C11449a f11372o;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/SelectGestureHandler$Companion;", "", "<init>", "()V", "TAG", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public SelectGestureHandler(SelectionHandler selectionHandler, GestureStateManager gestureStateManager, TouchGestureScrollHandler scrollHandler, LongPressGestureHandler longPressHandler, CropBoundaryHolder cropBoundaryHolder, AiCraftLoggingManager aiCraftLoggingManager) {
        AbstractC6405j.m14278f(selectionHandler, "selectionHandler");
        AbstractC6405j.m14278f(gestureStateManager, "gestureStateManager");
        AbstractC6405j.m14278f(scrollHandler, "scrollHandler");
        AbstractC6405j.m14278f(longPressHandler, "longPressHandler");
        AbstractC6405j.m14278f(aiCraftLoggingManager, "aiCraftLoggingManager");
        this.f11358a = selectionHandler;
        this.f11359b = gestureStateManager;
        this.f11360c = scrollHandler;
        this.f11361d = longPressHandler;
        this.f11362e = cropBoundaryHolder;
        this.f11363f = aiCraftLoggingManager;
        Logger.f13199a.getClass();
        this.f11364g = Logger.Companion.m6513b("SelectGestureHandler");
    }

    /* JADX WARN: Failed to calculate best type for var: r5v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v17 ??, new type: com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v17 ??, new type: com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v18 ??, new type: com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TouchedHandlerView
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v18 ??, new type: com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TouchedHandlerView
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v19 ??, new type: java.lang.Enum
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v21 ??, new type: com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TouchedHandlerView
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v10 ??, new type: com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TouchedHandlerView
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v18 ??, new type: java.lang.Enum
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderAllow(TypeUpdate.java:66)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryWiderObjects(FixTypesVisitor.java:795)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:249)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instruction units count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.app.smartcapture.aiassist.controller.gesture.SelectGestureHandler.onDown(android.view.MotionEvent):boolean");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent event, float f11, float f12) {
        AbstractC6405j.m14278f(event, "event");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:101:0x01da  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:112:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:114:0x0204  */
    /* JADX WARN: Code duplicated, block: B:116:0x020a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0210  */
    /* JADX WARN: Code duplicated, block: B:120:0x023f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0253  */
    /* JADX WARN: Code duplicated, block: B:126:0x0263  */
    /* JADX WARN: Code duplicated, block: B:129:0x0271  */
    /* JADX WARN: Code duplicated, block: B:132:0x0287  */
    /* JADX WARN: Code duplicated, block: B:134:0x028b  */
    /* JADX WARN: Code duplicated, block: B:136:0x028f  */
    /* JADX WARN: Code duplicated, block: B:138:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:141:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:144:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:147:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:149:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:151:0x0304  */
    /* JADX WARN: Code duplicated, block: B:153:0x0308  */
    /* JADX WARN: Code duplicated, block: B:155:0x0316  */
    /* JADX WARN: Code duplicated, block: B:157:0x0322  */
    /* JADX WARN: Code duplicated, block: B:159:0x0326  */
    /* JADX WARN: Code duplicated, block: B:161:0x0330  */
    /* JADX WARN: Code duplicated, block: B:163:0x0339  */
    /* JADX WARN: Code duplicated, block: B:165:0x033d  */
    /* JADX WARN: Code duplicated, block: B:167:0x034b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0357  */
    /* JADX WARN: Code duplicated, block: B:16:0x005b  */
    /* JADX WARN: Code duplicated, block: B:171:0x035b  */
    /* JADX WARN: Code duplicated, block: B:176:0x0373  */
    /* JADX WARN: Code duplicated, block: B:178:0x0377  */
    /* JADX WARN: Code duplicated, block: B:183:0x038f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0393  */
    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    /* JADX WARN: Code duplicated, block: B:190:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:192:0x03af  */
    /* JADX WARN: Code duplicated, block: B:199:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:202:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:204:0x040d  */
    /* JADX WARN: Code duplicated, block: B:208:0x041f  */
    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    /* JADX WARN: Code duplicated, block: B:220:0x0448  */
    /* JADX WARN: Code duplicated, block: B:222:0x044c  */
    /* JADX WARN: Code duplicated, block: B:224:0x0452  */
    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    /* JADX WARN: Code duplicated, block: B:230:0x0427 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0419 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x008c  */
    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:50:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fe A[LOOP:0: B:58:0x00fc->B:59:0x00fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x011c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0120  */
    /* JADX WARN: Code duplicated, block: B:64:0x0124  */
    /* JADX WARN: Code duplicated, block: B:66:0x0128  */
    /* JADX WARN: Code duplicated, block: B:68:0x012c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0130  */
    /* JADX WARN: Code duplicated, block: B:74:0x013c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0144  */
    /* JADX WARN: Code duplicated, block: B:78:0x015c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0164  */
    /* JADX WARN: Code duplicated, block: B:82:0x0171  */
    /* JADX WARN: Code duplicated, block: B:84:0x017b  */
    /* JADX WARN: Code duplicated, block: B:87:0x018b  */
    /* JADX WARN: Code duplicated, block: B:89:0x018f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0195  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:9:0x004e  */
    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent event, float f11, float f12) {
        int i11;
        CropBoundaryHolder cropBoundaryHolder;
        CropBoundaryRectController cropBoundaryRectController;
        CropHandlerViewModel cropHandlerViewModel;
        CropHandlerViewController cropHandlerViewController;
        float y6;
        Point point;
        CropBoundaryRectData cropBoundaryRectData;
        ScreenBoundaryInfo screenBoundaryInfo;
        float x2;
        float f13;
        float f14;
        float f15;
        ScreenBoundaryInfo screenBoundaryInfo2;
        RectF rectF;
        int i12;
        float f16;
        float f17;
        float f18;
        float f19;
        float f21;
        OverlayViewController overlayViewController;
        OverlayViewController overlayViewController2;
        ArrayList arrayList;
        C11449a c11449a;
        OverlayViewController overlayViewController3;
        View view;
        float f22;
        CropBoundaryRectController cropBoundaryRectController2;
        CropHandlerViewModel cropHandlerViewModel2;
        boolean z9;
        CropBoundaryRectData cropBoundaryRectData2;
        ScreenBoundaryInfo screenBoundaryInfo3;
        RectF rectF2;
        float f23;
        OverlayViewController overlayViewController4;
        C11449a c11449a2;
        ObjectCaptureViewModel objectCaptureViewModel;
        C11449a c11449a3;
        OverlayViewController overlayViewController5;
        float fSqrt;
        TextExtractionViewModel textExtractionViewModel;
        C11449a c11449a4;
        CropHandlerViewModel cropHandlerViewModel3;
        CropHandlerViewModel cropHandlerViewModel4;
        CapsuleUiViewModel capsuleUiViewModel;
        boolean z11;
        CropHandlerViewModel cropHandlerViewModel5;
        CapsuleUiViewModel capsuleUiViewModel2;
        int historySize;
        int i13;
        GestureState gestureState;
        CapsuleUiViewModel capsuleUiViewModel3;
        CropHandlerViewModel cropHandlerViewModel6;
        AbstractC6405j.m14278f(event, "event");
        TouchGestureScrollHandler touchGestureScrollHandler = this.f11360c;
        LoggerBase loggerBase = touchGestureScrollHandler.f11378f;
        GestureStateManager gestureStateManager = touchGestureScrollHandler.f11373a;
        SelectionHandler selectionHandler = touchGestureScrollHandler.f11376d;
        CommonUtil commonUtil = CommonUtil.f12429a;
        Context context = touchGestureScrollHandler.f11379g;
        if (context == null) {
            AbstractC6405j.m14283k("context");
            throw null;
        }
        commonUtil.getClass();
        int iApplyDimension = (int) TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics());
        int i14 = iApplyDimension * iApplyDimension;
        float x5 = event.getX();
        PointF pointF = selectionHandler.f11631s;
        ArrayList arrayList2 = selectionHandler.f11630r;
        float f24 = x5 - pointF.x;
        float y11 = event.getY() - selectionHandler.f11631s.y;
        boolean z12 = touchGestureScrollHandler.f11390r;
        if (z12) {
            i11 = selectionHandler.f11632t;
            if (i11 != 2) {
                if (!z12) {
                    touchGestureScrollHandler.f11390r = true;
                    c11449a4 = touchGestureScrollHandler.f11387o;
                    if (c11449a4 != null) {
                        AbstractC6405j.m14283k("cancelLongPress");
                        throw null;
                    }
                    c11449a4.invoke();
                    cropHandlerViewModel3 = touchGestureScrollHandler.f11381i;
                    if (cropHandlerViewModel3 != null) {
                        AbstractC6405j.m14283k("cropHandlerViewModel");
                        throw null;
                    }
                    float x11 = event.getX();
                    float y12 = event.getY();
                    cropHandlerViewModel3.f11701M = x11;
                    cropHandlerViewModel3.f11702Q = y12;
                    cropHandlerViewModel4 = touchGestureScrollHandler.f11381i;
                    if (cropHandlerViewModel4 != null) {
                        AbstractC6405j.m14283k("cropHandlerViewModel");
                        throw null;
                    }
                    capsuleUiViewModel = touchGestureScrollHandler.f11380h;
                    if (capsuleUiViewModel != null) {
                        AbstractC6405j.m14283k("capsuleUiViewModel");
                        throw null;
                    }
                    if (capsuleUiViewModel.f10821b.m5705a()) {
                        z11 = false;
                    } else {
                        cropHandlerViewModel6 = touchGestureScrollHandler.f11381i;
                        if (cropHandlerViewModel6 != null) {
                            AbstractC6405j.m14283k("cropHandlerViewModel");
                            throw null;
                        }
                        if (cropHandlerViewModel6.f11705d.f12083b.contains(event.getX(), event.getY())) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    }
                    cropHandlerViewModel4.f11708s = z11;
                    cropHandlerViewModel5 = touchGestureScrollHandler.f11381i;
                    if (cropHandlerViewModel5 != null) {
                        AbstractC6405j.m14283k("cropHandlerViewModel");
                        throw null;
                    }
                    if (cropHandlerViewModel5.f11708s) {
                        gestureState = gestureStateManager.f11341b;
                        if (gestureState instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                            loggerBase.m6514d("cancel long press and set scroll mode. but ignore touching.", new Object[0]);
                            return true;
                        }
                        if (gestureState instanceof GestureState.SelectedState) {
                            capsuleUiViewModel3 = touchGestureScrollHandler.f11380h;
                            if (capsuleUiViewModel3 != null) {
                                AbstractC6405j.m14283k("capsuleUiViewModel");
                                throw null;
                            }
                            if (!capsuleUiViewModel3.f10821b.m5705a()) {
                                loggerBase.m6514d("Crop area is touched and now trying to move.", new Object[0]);
                                gestureStateManager.f11341b = GestureState.MovingSelectionAreaState.f11335a;
                            }
                        }
                    }
                    capsuleUiViewModel2 = touchGestureScrollHandler.f11380h;
                    if (capsuleUiViewModel2 != null) {
                        AbstractC6405j.m14283k("capsuleUiViewModel");
                        throw null;
                    }
                    capsuleUiViewModel2.m5691i(gestureStateManager);
                    if (motionEvent != null) {
                        arrayList2.add(new PointF(motionEvent.getX(), motionEvent.getY()));
                    }
                    historySize = event.getHistorySize();
                    for (i13 = 0; i13 < historySize; i13++) {
                        loggerBase.m6514d(AbstractC8471a.m17545f(i13, "touch history index : "), new Object[0]);
                        arrayList2.add(new PointF(event.getHistoricalX(i13), event.getHistoricalY(i13)));
                    }
                }
                if (gestureStateManager.f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                    loggerBase.m6514d("Ignore touch because move is started  in text selection area .", new Object[0]);
                    return true;
                }
                arrayList2.add(new PointF(event.getX(), event.getY()));
                cropBoundaryHolder = touchGestureScrollHandler.f11377e;
                cropBoundaryRectController = touchGestureScrollHandler.f11382j;
                if (cropBoundaryRectController != null) {
                    AbstractC6405j.m14283k("cropBoundaryRectController");
                    throw null;
                }
                cropHandlerViewModel = cropBoundaryRectController.f11658c;
                cropHandlerViewController = cropBoundaryRectController.f11657b;
                if (cropHandlerViewController.f11689n == 0) {
                    y6 = event.getY();
                    point = cropHandlerViewModel.f11707f;
                    cropBoundaryRectData = cropHandlerViewModel.f11705d;
                    screenBoundaryInfo = cropHandlerViewModel.f11706e;
                    if (point.y - y6 <= screenBoundaryInfo.m5973c().bottom) {
                        y6 = cropHandlerViewModel.f11707f.y - screenBoundaryInfo.m5973c().bottom;
                    }
                    x2 = event.getX();
                    if (x2 <= screenBoundaryInfo.m5975e()) {
                        x2 = screenBoundaryInfo.m5975e();
                    } else if (x2 >= screenBoundaryInfo.m5976f()) {
                        x2 = screenBoundaryInfo.m5976f();
                    }
                    f13 = x2 - cropHandlerViewModel.f11699H;
                    f14 = y6 - cropHandlerViewModel.f11700L;
                    f15 = cropHandlerViewController.f11696u;
                    screenBoundaryInfo2 = cropHandlerViewController.f11695t;
                    AbstractC6405j.m14278f(cropBoundaryRectData, "cropBoundaryRectData");
                    rectF = new RectF(cropBoundaryRectData.f12083b);
                    i12 = cropHandlerViewController.f11689n;
                    if (i12 == CropHandlerViewController.f11673x) {
                        f22 = rectF.left + f13;
                        if (f15 + f22 < rectF.right) {
                            rectF.left = f22;
                        }
                        rectF.top += f14;
                    } else if (i12 == CropHandlerViewController.f11674y) {
                        if (rectF.right + f13 < screenBoundaryInfo2.m5977g().x) {
                            rectF.right += f13;
                        }
                        rectF.top += f14;
                    } else if (i12 == CropHandlerViewController.f11675z) {
                        f21 = rectF.left + f13;
                        if (f15 + f21 < rectF.right) {
                            rectF.left = f21;
                        }
                        rectF.bottom += f14;
                    } else if (i12 == CropHandlerViewController.f11667A) {
                        if (rectF.right + f13 < screenBoundaryInfo2.m5977g().x) {
                            rectF.right += f13;
                        }
                        rectF.bottom += f14;
                    } else if (i12 == CropHandlerViewController.f11668B) {
                        f19 = rectF.left + f13;
                        if (f15 + f19 < rectF.right) {
                            rectF.left += f13;
                        }
                    } else if (i12 == CropHandlerViewController.f11669C) {
                        f18 = rectF.right + f13;
                        if (f18 > rectF.left + f15) {
                            rectF.right += f13;
                        }
                    } else if (i12 == CropHandlerViewController.f11670D) {
                        f17 = rectF.top + f14;
                        if (f15 + f17 < rectF.bottom) {
                            rectF.top += f14;
                        }
                    } else if (i12 == CropHandlerViewController.f11671E) {
                        f16 = rectF.bottom + f14;
                        if (f16 > rectF.top + f15) {
                            rectF.bottom += f14;
                        }
                    }
                    cropHandlerViewController.m5902f(rectF, cropBoundaryRectData);
                    cropBoundaryRectData.m5995a(rectF, rectF, screenBoundaryInfo2);
                    cropHandlerViewModel.f11699H = x2;
                    cropHandlerViewModel.f11700L = y6;
                    cropHandlerViewController.m5903g(cropBoundaryRectData, true);
                    overlayViewController = cropBoundaryRectController.f11656a;
                    if (overlayViewController != null) {
                        overlayViewController.m6145a(cropBoundaryRectData);
                    }
                    DataCollector dataCollector = touchGestureScrollHandler.f11374b;
                    RectF rectF3 = cropBoundaryHolder.f11653b;
                    Rect rect = new Rect();
                    rectF3.roundOut(rect);
                    ArrayList arrayListM5991c = dataCollector.m5991c(rect);
                    HeroHighlighter heroHighlighter = touchGestureScrollHandler.f11375c;
                    RectF boundaryRect = cropBoundaryHolder.f11652a;
                    heroHighlighter.getClass();
                    AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
                    overlayViewController2 = heroHighlighter.f10471b;
                    if (overlayViewController2 != null) {
                        TextHighlightRenderer textHighlightRenderer = overlayViewController2.f12735a.f12709Q;
                        textHighlightRenderer.f12652b.clear();
                        view = (View) textHighlightRenderer.f12651a.get();
                        if (view != null) {
                            view.invalidate();
                        }
                    }
                    arrayList = new ArrayList();
                    for (Object obj : arrayListM5991c) {
                        if (obj instanceof TextEntity) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        overlayViewController3.f12735a.getClass();
                    }
                    c11449a = touchGestureScrollHandler.f11386n;
                    if (c11449a != null) {
                        c11449a.invoke();
                        return true;
                    }
                    AbstractC6405j.m14283k("dismissPreInteractionView");
                    throw null;
                }
                cropBoundaryRectController.f11659d.m6514d("Crop handler view is not selected", new Object[0]);
                cropBoundaryRectController2 = touchGestureScrollHandler.f11382j;
                if (cropBoundaryRectController2 != null) {
                    AbstractC6405j.m14283k("cropBoundaryRectController");
                    throw null;
                }
                cropHandlerViewModel2 = cropBoundaryRectController2.f11658c;
                z9 = cropHandlerViewModel2.f11708s;
                cropBoundaryRectData2 = cropHandlerViewModel2.f11705d;
                screenBoundaryInfo3 = cropHandlerViewModel2.f11706e;
                if (z9) {
                    float x12 = event.getX() - cropHandlerViewModel2.f11701M;
                    float y13 = event.getY() - cropHandlerViewModel2.f11702Q;
                    cropHandlerViewModel2.f11701M = event.getX();
                    cropHandlerViewModel2.f11702Q = event.getY();
                    rectF2 = new RectF(cropBoundaryRectData2.f12082a);
                    rectF2.offset(x12, y13);
                    if (rectF2.left < screenBoundaryInfo3.m5975e()) {
                        rectF2.offset(screenBoundaryInfo3.m5975e() - rectF2.left, 0.0f);
                    }
                    if (rectF2.right > screenBoundaryInfo3.m5976f()) {
                        rectF2.offset(screenBoundaryInfo3.m5976f() - rectF2.right, 0.0f);
                    }
                    f23 = rectF2.top;
                    if (f23 < 0.0f) {
                        rectF2.offset(0.0f, -f23);
                    }
                    if (rectF2.bottom > screenBoundaryInfo3.m5971a()) {
                        rectF2.offset(0.0f, screenBoundaryInfo3.m5971a() - rectF2.bottom);
                    }
                    cropBoundaryRectData2.m5995a(rectF2, rectF2, screenBoundaryInfo3);
                    cropBoundaryRectController2.f11657b.m5903g(cropBoundaryRectData2, true);
                    overlayViewController4 = cropBoundaryRectController2.f11656a;
                    if (overlayViewController4 != null) {
                        overlayViewController4.m6145a(cropBoundaryRectData2);
                        return true;
                    }
                } else {
                    cropBoundaryRectController2.f11659d.m6514d("rectIsTouchedWhileTextOff false", new Object[0]);
                    if (!(gestureStateManager.f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                        c11449a3 = touchGestureScrollHandler.f11385m;
                        if (c11449a3 != null) {
                            AbstractC6405j.m14283k("overlayControllerProvider");
                            throw null;
                        }
                        overlayViewController5 = c11449a3.f44365b.f10391k3;
                        if (overlayViewController5 != null) {
                            overlayViewController5.m6146b(event);
                        }
                        if (touchGestureScrollHandler.f11389q) {
                            CommonUtil commonUtil2 = CommonUtil.f12429a;
                            float x13 = motionEvent.getX();
                            float y14 = motionEvent.getY();
                            float x14 = event.getX();
                            float y15 = event.getY();
                            commonUtil2.getClass();
                            float f25 = x13 - x14;
                            float f26 = y14 - y15;
                            fSqrt = (float) Math.sqrt((f26 * f26) + (f25 * f25));
                            int i15 = DimensionUtils.f12663a;
                            if (fSqrt / Resources.getSystem().getDisplayMetrics().density > 10.0f) {
                                textExtractionViewModel = touchGestureScrollHandler.f11383k;
                                if (textExtractionViewModel != null) {
                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                    throw null;
                                }
                                textExtractionViewModel.m5945p();
                                touchGestureScrollHandler.f11389q = false;
                            }
                        }
                    }
                    if (event.getEventTime() - selectionHandler.f11634v > 550) {
                        c11449a2 = touchGestureScrollHandler.f11388p;
                        if (c11449a2 != null) {
                            AbstractC6405j.m14283k("cancelObjectIndicator");
                            throw null;
                        }
                        c11449a2.invoke();
                        objectCaptureViewModel = touchGestureScrollHandler.f11384l;
                        if (objectCaptureViewModel != null) {
                            objectCaptureViewModel.m5624g();
                            return true;
                        }
                        AbstractC6405j.m14283k("objectCaptureViewModel");
                        throw null;
                    }
                }
            }
        } else if ((y11 * y11) + (f24 * f24) >= i14) {
            i11 = selectionHandler.f11632t;
            if (i11 != 2 && i11 != 3) {
                if (!z12) {
                    touchGestureScrollHandler.f11390r = true;
                    c11449a4 = touchGestureScrollHandler.f11387o;
                    if (c11449a4 != null) {
                        AbstractC6405j.m14283k("cancelLongPress");
                        throw null;
                    }
                    c11449a4.invoke();
                    cropHandlerViewModel3 = touchGestureScrollHandler.f11381i;
                    if (cropHandlerViewModel3 != null) {
                        AbstractC6405j.m14283k("cropHandlerViewModel");
                        throw null;
                    }
                    float x15 = event.getX();
                    float y16 = event.getY();
                    cropHandlerViewModel3.f11701M = x15;
                    cropHandlerViewModel3.f11702Q = y16;
                    cropHandlerViewModel4 = touchGestureScrollHandler.f11381i;
                    if (cropHandlerViewModel4 != null) {
                        AbstractC6405j.m14283k("cropHandlerViewModel");
                        throw null;
                    }
                    capsuleUiViewModel = touchGestureScrollHandler.f11380h;
                    if (capsuleUiViewModel != null) {
                        AbstractC6405j.m14283k("capsuleUiViewModel");
                        throw null;
                    }
                    if (capsuleUiViewModel.f10821b.m5705a()) {
                        z11 = false;
                    } else {
                        cropHandlerViewModel6 = touchGestureScrollHandler.f11381i;
                        if (cropHandlerViewModel6 != null) {
                            AbstractC6405j.m14283k("cropHandlerViewModel");
                            throw null;
                        }
                        if (cropHandlerViewModel6.f11705d.f12083b.contains(event.getX(), event.getY())) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    }
                    cropHandlerViewModel4.f11708s = z11;
                    cropHandlerViewModel5 = touchGestureScrollHandler.f11381i;
                    if (cropHandlerViewModel5 != null) {
                        AbstractC6405j.m14283k("cropHandlerViewModel");
                        throw null;
                    }
                    if (cropHandlerViewModel5.f11708s) {
                        gestureState = gestureStateManager.f11341b;
                        if (gestureState instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                            loggerBase.m6514d("cancel long press and set scroll mode. but ignore touching.", new Object[0]);
                            return true;
                        }
                        if (gestureState instanceof GestureState.SelectedState) {
                            capsuleUiViewModel3 = touchGestureScrollHandler.f11380h;
                            if (capsuleUiViewModel3 != null) {
                                AbstractC6405j.m14283k("capsuleUiViewModel");
                                throw null;
                            }
                            if (!capsuleUiViewModel3.f10821b.m5705a()) {
                                loggerBase.m6514d("Crop area is touched and now trying to move.", new Object[0]);
                                gestureStateManager.f11341b = GestureState.MovingSelectionAreaState.f11335a;
                            }
                        }
                    }
                    capsuleUiViewModel2 = touchGestureScrollHandler.f11380h;
                    if (capsuleUiViewModel2 != null) {
                        AbstractC6405j.m14283k("capsuleUiViewModel");
                        throw null;
                    }
                    capsuleUiViewModel2.m5691i(gestureStateManager);
                    if (motionEvent != null) {
                        arrayList2.add(new PointF(motionEvent.getX(), motionEvent.getY()));
                    }
                    historySize = event.getHistorySize();
                    while (i13 < historySize) {
                        loggerBase.m6514d(AbstractC8471a.m17545f(i13, "touch history index : "), new Object[0]);
                        arrayList2.add(new PointF(event.getHistoricalX(i13), event.getHistoricalY(i13)));
                    }
                }
                if (gestureStateManager.f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                    loggerBase.m6514d("Ignore touch because move is started  in text selection area .", new Object[0]);
                    return true;
                }
                arrayList2.add(new PointF(event.getX(), event.getY()));
                cropBoundaryHolder = touchGestureScrollHandler.f11377e;
                cropBoundaryRectController = touchGestureScrollHandler.f11382j;
                if (cropBoundaryRectController != null) {
                    AbstractC6405j.m14283k("cropBoundaryRectController");
                    throw null;
                }
                cropHandlerViewModel = cropBoundaryRectController.f11658c;
                cropHandlerViewController = cropBoundaryRectController.f11657b;
                if (cropHandlerViewController.f11689n == 0) {
                    y6 = event.getY();
                    point = cropHandlerViewModel.f11707f;
                    cropBoundaryRectData = cropHandlerViewModel.f11705d;
                    screenBoundaryInfo = cropHandlerViewModel.f11706e;
                    if (point.y - y6 <= screenBoundaryInfo.m5973c().bottom) {
                        y6 = cropHandlerViewModel.f11707f.y - screenBoundaryInfo.m5973c().bottom;
                    }
                    x2 = event.getX();
                    if (x2 <= screenBoundaryInfo.m5975e()) {
                        x2 = screenBoundaryInfo.m5975e();
                    } else if (x2 >= screenBoundaryInfo.m5976f()) {
                        x2 = screenBoundaryInfo.m5976f();
                    }
                    f13 = x2 - cropHandlerViewModel.f11699H;
                    f14 = y6 - cropHandlerViewModel.f11700L;
                    f15 = cropHandlerViewController.f11696u;
                    screenBoundaryInfo2 = cropHandlerViewController.f11695t;
                    AbstractC6405j.m14278f(cropBoundaryRectData, "cropBoundaryRectData");
                    rectF = new RectF(cropBoundaryRectData.f12083b);
                    i12 = cropHandlerViewController.f11689n;
                    if (i12 == CropHandlerViewController.f11673x) {
                        f22 = rectF.left + f13;
                        if (f15 + f22 < rectF.right) {
                            rectF.left = f22;
                        }
                        rectF.top += f14;
                    } else if (i12 == CropHandlerViewController.f11674y) {
                        if (rectF.right + f13 < screenBoundaryInfo2.m5977g().x) {
                            rectF.right += f13;
                        }
                        rectF.top += f14;
                    } else if (i12 == CropHandlerViewController.f11675z) {
                        f21 = rectF.left + f13;
                        if (f15 + f21 < rectF.right) {
                            rectF.left = f21;
                        }
                        rectF.bottom += f14;
                    } else if (i12 == CropHandlerViewController.f11667A) {
                        if (rectF.right + f13 < screenBoundaryInfo2.m5977g().x) {
                            rectF.right += f13;
                        }
                        rectF.bottom += f14;
                    } else if (i12 == CropHandlerViewController.f11668B) {
                        f19 = rectF.left + f13;
                        if (f15 + f19 < rectF.right && f19 > screenBoundaryInfo2.m5975e()) {
                            rectF.left += f13;
                        }
                    } else if (i12 == CropHandlerViewController.f11669C) {
                        f18 = rectF.right + f13;
                        if (f18 > rectF.left + f15 && f18 < screenBoundaryInfo2.m5976f()) {
                            rectF.right += f13;
                        }
                    } else if (i12 == CropHandlerViewController.f11670D) {
                        f17 = rectF.top + f14;
                        if (f15 + f17 < rectF.bottom && f17 > screenBoundaryInfo2.m5980j()) {
                            rectF.top += f14;
                        }
                    } else if (i12 == CropHandlerViewController.f11671E) {
                        f16 = rectF.bottom + f14;
                        if (f16 > rectF.top + f15 && f16 < screenBoundaryInfo2.m5971a()) {
                            rectF.bottom += f14;
                        }
                    }
                    cropHandlerViewController.m5902f(rectF, cropBoundaryRectData);
                    cropBoundaryRectData.m5995a(rectF, rectF, screenBoundaryInfo2);
                    cropHandlerViewModel.f11699H = x2;
                    cropHandlerViewModel.f11700L = y6;
                    cropHandlerViewController.m5903g(cropBoundaryRectData, true);
                    overlayViewController = cropBoundaryRectController.f11656a;
                    if (overlayViewController != null) {
                        overlayViewController.m6145a(cropBoundaryRectData);
                    }
                    DataCollector dataCollector2 = touchGestureScrollHandler.f11374b;
                    RectF rectF4 = cropBoundaryHolder.f11653b;
                    Rect rect2 = new Rect();
                    rectF4.roundOut(rect2);
                    ArrayList arrayListM5991c2 = dataCollector2.m5991c(rect2);
                    HeroHighlighter heroHighlighter2 = touchGestureScrollHandler.f11375c;
                    RectF boundaryRect2 = cropBoundaryHolder.f11652a;
                    heroHighlighter2.getClass();
                    AbstractC6405j.m14278f(boundaryRect2, "boundaryRect");
                    overlayViewController2 = heroHighlighter2.f10471b;
                    if (overlayViewController2 != null) {
                        TextHighlightRenderer textHighlightRenderer2 = overlayViewController2.f12735a.f12709Q;
                        textHighlightRenderer2.f12652b.clear();
                        view = (View) textHighlightRenderer2.f12651a.get();
                        if (view != null) {
                            view.invalidate();
                        }
                    }
                    arrayList = new ArrayList();
                    while (r4.hasNext()) {
                        if (obj instanceof TextEntity) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty() && arrayList.size() == arrayListM5991c2.size() && (overlayViewController3 = heroHighlighter2.f10471b) != null) {
                        overlayViewController3.f12735a.getClass();
                    }
                    c11449a = touchGestureScrollHandler.f11386n;
                    if (c11449a != null) {
                        c11449a.invoke();
                        return true;
                    }
                    AbstractC6405j.m14283k("dismissPreInteractionView");
                    throw null;
                }
                cropBoundaryRectController.f11659d.m6514d("Crop handler view is not selected", new Object[0]);
                cropBoundaryRectController2 = touchGestureScrollHandler.f11382j;
                if (cropBoundaryRectController2 != null) {
                    AbstractC6405j.m14283k("cropBoundaryRectController");
                    throw null;
                }
                cropHandlerViewModel2 = cropBoundaryRectController2.f11658c;
                z9 = cropHandlerViewModel2.f11708s;
                cropBoundaryRectData2 = cropHandlerViewModel2.f11705d;
                screenBoundaryInfo3 = cropHandlerViewModel2.f11706e;
                if (z9) {
                    cropBoundaryRectController2.f11659d.m6514d("rectIsTouchedWhileTextOff false", new Object[0]);
                    if (!(gestureStateManager.f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                        c11449a3 = touchGestureScrollHandler.f11385m;
                        if (c11449a3 != null) {
                            AbstractC6405j.m14283k("overlayControllerProvider");
                            throw null;
                        }
                        overlayViewController5 = c11449a3.f44365b.f10391k3;
                        if (overlayViewController5 != null) {
                            overlayViewController5.m6146b(event);
                        }
                        if (touchGestureScrollHandler.f11389q && motionEvent != null) {
                            CommonUtil commonUtil3 = CommonUtil.f12429a;
                            float x16 = motionEvent.getX();
                            float y17 = motionEvent.getY();
                            float x17 = event.getX();
                            float y18 = event.getY();
                            commonUtil3.getClass();
                            float f27 = x16 - x17;
                            float f28 = y17 - y18;
                            fSqrt = (float) Math.sqrt((f28 * f28) + (f27 * f27));
                            int i16 = DimensionUtils.f12663a;
                            if (fSqrt / Resources.getSystem().getDisplayMetrics().density > 10.0f) {
                                textExtractionViewModel = touchGestureScrollHandler.f11383k;
                                if (textExtractionViewModel != null) {
                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                    throw null;
                                }
                                textExtractionViewModel.m5945p();
                                touchGestureScrollHandler.f11389q = false;
                            }
                        }
                    }
                    if (event.getEventTime() - selectionHandler.f11634v > 550) {
                        c11449a2 = touchGestureScrollHandler.f11388p;
                        if (c11449a2 != null) {
                            AbstractC6405j.m14283k("cancelObjectIndicator");
                            throw null;
                        }
                        c11449a2.invoke();
                        objectCaptureViewModel = touchGestureScrollHandler.f11384l;
                        if (objectCaptureViewModel != null) {
                            objectCaptureViewModel.m5624g();
                            return true;
                        }
                        AbstractC6405j.m14283k("objectCaptureViewModel");
                        throw null;
                    }
                } else {
                    float x18 = event.getX() - cropHandlerViewModel2.f11701M;
                    float y19 = event.getY() - cropHandlerViewModel2.f11702Q;
                    cropHandlerViewModel2.f11701M = event.getX();
                    cropHandlerViewModel2.f11702Q = event.getY();
                    rectF2 = new RectF(cropBoundaryRectData2.f12082a);
                    rectF2.offset(x18, y19);
                    if (rectF2.left < screenBoundaryInfo3.m5975e()) {
                        rectF2.offset(screenBoundaryInfo3.m5975e() - rectF2.left, 0.0f);
                    }
                    if (rectF2.right > screenBoundaryInfo3.m5976f()) {
                        rectF2.offset(screenBoundaryInfo3.m5976f() - rectF2.right, 0.0f);
                    }
                    f23 = rectF2.top;
                    if (f23 < 0.0f) {
                        rectF2.offset(0.0f, -f23);
                    }
                    if (rectF2.bottom > screenBoundaryInfo3.m5971a()) {
                        rectF2.offset(0.0f, screenBoundaryInfo3.m5971a() - rectF2.bottom);
                    }
                    cropBoundaryRectData2.m5995a(rectF2, rectF2, screenBoundaryInfo3);
                    cropBoundaryRectController2.f11657b.m5903g(cropBoundaryRectData2, true);
                    overlayViewController4 = cropBoundaryRectController2.f11656a;
                    if (overlayViewController4 != null) {
                        overlayViewController4.m6145a(cropBoundaryRectData2);
                        return true;
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        CapsuleUiViewModel capsuleUiViewModel = this.f11366i;
        if (capsuleUiViewModel == null) {
            AbstractC6405j.m14283k("capsuleUiViewModel");
            throw null;
        }
        GestureStateManager gestureStateManager = this.f11359b;
        capsuleUiViewModel.m5691i(gestureStateManager);
        this.f11361d.m5822a();
        if (!(gestureStateManager.f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
            C11449a c11449a = this.f11371n;
            if (c11449a == null) {
                AbstractC6405j.m14283k("overlayControllerProvider");
                throw null;
            }
            OverlayViewController overlayViewController = c11449a.f44365b.f10391k3;
            if (overlayViewController != null) {
                overlayViewController.m6146b(event);
            }
        }
        Activity activity = this.f11365h;
        if (activity == null) {
            AbstractC6405j.m14283k("activity");
            throw null;
        }
        Context baseContext = activity.getBaseContext();
        AbstractC6405j.m14277e(baseContext, "getBaseContext(...)");
        float x2 = event.getX();
        float y6 = event.getY();
        AiCraftLoggingManager aiCraftLoggingManager = this.f11363f;
        aiCraftLoggingManager.getClass();
        if (aiCraftLoggingManager.m5957a()) {
            Bitmap bitmapM6720e = CaptureUtils.m6720e(baseContext);
            AiCraftLogger aiCraftLogger = aiCraftLoggingManager.f11965b;
            if (bitmapM6720e != null) {
                aiCraftLogger.getClass();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapM6720e);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint();
                paint.setStyle(Paint.Style.STROKE);
                OverlayConfigs.f12500a.getClass();
                paint.setStrokeWidth(OverlayConfigs.f12516q);
                paint.setMaskFilter(new BlurMaskFilter(OverlayConfigs.f12512m, BlurMaskFilter.Blur.NORMAL));
                paint.setColor(-1);
                canvas.drawCircle(x2, y6, paint.getStrokeWidth(), paint);
                bitmapM6720e.recycle();
                bitmapM6720e = bitmapCreateBitmap;
            }
            LoggerBase loggerBase = aiCraftLogger.f11986a;
            if (aiCraftLogger.f11987b.getStatus() == IaStatus.UNAVAILABLE) {
                loggerBase.mo6511c("AiCraftLogger", "putPathImage - Unavailable");
            } else if (bitmapM6720e == null) {
                loggerBase.mo6510b("AiCraftLogger", "putPathImage - bitmap is null");
            } else {
                aiCraftLogger.f11988c.putBitmap("path_image", bitmapM6720e);
            }
        }
        this.f11364g.mo6511c(AbstractC2834b.m8492i("smartSelectState = ", gestureStateManager.f11341b.toString()), new Object[0]);
        PreferenceUtil preferenceUtil = PreferenceUtil.f12448a;
        Activity activity2 = this.f11365h;
        if (activity2 == null) {
            AbstractC6405j.m14283k("activity");
            throw null;
        }
        preferenceUtil.getClass();
        PreferenceUtil.m6104e(activity2);
        SelectionMethod selectionMethod = SelectionMethod.SELECTION_METHOD_TAP;
        SelectionHandler selectionHandler = this.f11358a;
        SelectionHandler.m5883c(selectionHandler, event, selectionMethod);
        this.f11360c.f11390r = false;
        selectionHandler.f11630r.clear();
        return true;
    }
}
