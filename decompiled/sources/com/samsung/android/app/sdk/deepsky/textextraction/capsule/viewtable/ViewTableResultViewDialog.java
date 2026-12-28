package com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable;

import af.ViewOnClickListenerC0248f;
import android.R;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.widget.InterfaceC0326m;
import androidx.core.widget.NestedScrollView;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0555p;
import bb.AbstractC1093b;
import com.google.android.material.oneui.floatingdock.FloatingPaneLayout;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.R$id;
import com.samsung.android.app.sdk.deepsky.textextraction.R$layout;
import com.samsung.android.app.sdk.deepsky.textextraction.R$style;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.TextActionModeCallback;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.ClipboardUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.sdk.scs.p071ai.core.SteNameEntity;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import fk.ViewOnLayoutChangeListenerC4756e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import kotlin.jvm.internal.Ref$BooleanRef;
import mu.AbstractC7333p;
import ng.C7548a;
import p012ab.C0190b;
import p012ab.C0197i;
import p012ab.C0200l;
import p012ab.C0208t;
import p012ab.C0214z;
import p012ab.InterfaceC0189a0;
import p015ak.C0270e;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3883i0;
import p083d4.AbstractC3898n0;
import p083d4.C3896m1;
import p083d4.C3899n1;
import p090db.C3986a;
import p104dv.AbstractC4040a;
import p191hb.C5374f;
import p228j.AbstractDialogC5941h0;
import p228j.LayoutInflaterFactory2C5937f0;
import p301m3.C7141d;
import p434ry.C9275a1;
import p495v3.AbstractC10659a;
import p522w9.AbstractC11346v1;
import p527wj.RunnableC11458c;
import p546xa.C11991n0;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12308ac;
import p612zf.RunnableC13130b;
import p612zf.ViewOnClickListenerC13129a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000Û\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001x\b\u0000\u0018\u0000 \u007f2\u00020\u00012\u00020\u0002:\u0001\u007fB'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u000eJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u000eJ\u0017\u0010&\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020$H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u0010\u000eJ\u000f\u00100\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u0010\u000eJ\u0017\u00103\u001a\u0002022\u0006\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\fH\u0002¢\u0006\u0004\b5\u0010\u000eJ\u0017\u00108\u001a\u00020\f2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010<\u001a\u00020\f2\u0006\u0010;\u001a\u00020:2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b<\u0010=J!\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010?\u001a\u00020>2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\bA\u0010BJ\u001b\u0010E\u001a\u00020C*\u00020C2\u0006\u0010D\u001a\u000202H\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010J\u001a\u00020\f2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020GH\u0002¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010LR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010Q\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010S\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010U\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u0002060W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010MR&\u0010Z\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002020Y0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010MR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010MR\u0014\u0010^\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010f\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010i\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010k\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010m\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010q\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010nR\u0016\u0010r\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010nR\u0014\u0010v\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010y\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010~\u001a\u00020{8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}¨\u0006\u0080\u0001"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/ViewTableResultViewDialog;", "Lj/h0;", "Landroidx/lifecycle/LifecycleOwner;", "Landroid/content/Context;", "ctx", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "tableList", "", "forceDarkMode", "<init>", "(Landroid/content/Context;Ljava/util/List;Z)V", "", "dismiss", "()V", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "dismissNow", "show", "onStop", "clearAllSelections", "upward", "onPaneFling", "(Z)V", "applyStatusBarVisibility", "matchHostStatusBarAppearance", "Ld4/m1;", "insets", "applyInsets", "(Ld4/m1;)V", "Lm3/d;", "barInsets", "(Ld4/m1;)Lm3/d;", "applyPaneMode", "", "paneWidthPx", "buttonAreaHeightPx", "(I)I", "isPortrait", "()Z", "", "tableIconSizePx", "()F", "tableWrapperWidthPx", "()I", "applyTableAreaLayout", "attachFooter", "table", "Landroid/view/View;", "createTableView", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;)Landroid/view/View;", "updateStickyTableSelectionIcons", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridView;", "gridView", "startTableActionMode", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridView;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextActionModeCallback;", "callback", "updateActionModeSelection", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextActionModeCallback;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridView;)V", "Landroid/view/ViewGroup;", "hostView", "Landroid/view/ActionMode;", "startActionModeForHostView", "(Landroid/view/ViewGroup;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextActionModeCallback;)Landroid/view/ActionMode;", "Landroid/graphics/Rect;", SteNameEntity.KEY_ANCHOR, "toWindowCoordinates", "(Landroid/graphics/Rect;Landroid/view/View;)Landroid/graphics/Rect;", "", "markdown", "html", "shareTable", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "Ljava/util/List;", "Landroidx/lifecycle/y;", "lifecycleRegistry", "Landroidx/lifecycle/y;", "currentActionMode", "Landroid/view/ActionMode;", "currentActionModeGridView", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridView;", "currentActionModeCallback", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextActionModeCallback;", "", "gridViews", "Lkotlin/Pair;", "tableSelectionIcons", "Landroid/widget/LinearLayout;", "tableWrappers", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableAreaSpec;", "areaSpec", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableAreaSpec;", "Landroid/widget/FrameLayout;", "root", "Landroid/widget/FrameLayout;", "Lcom/google/android/material/oneui/floatingdock/FloatingPaneLayout;", "pane", "Lcom/google/android/material/oneui/floatingdock/FloatingPaneLayout;", "content", "Landroid/view/View;", "Landroidx/core/widget/NestedScrollView;", "verticalScrollView", "Landroidx/core/widget/NestedScrollView;", "tableContainer", "Landroid/widget/LinearLayout;", "paneShown", "Z", "hostStatusBarVisible", "Ljava/lang/Boolean;", "hiding", "bottomDefaultHeightPx", "I", "paneAnimatedOnRelease", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/PaneDragHelper;", "paneDragHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/PaneDragHelper;", "com/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/ViewTableResultViewDialog$configCallbacks$1", "configCallbacks", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/ViewTableResultViewDialog$configCallbacks$1;", "Landroidx/lifecycle/q;", "getLifecycle", "()Landroidx/lifecycle/q;", "lifecycle", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ViewTableResultViewDialog extends AbstractDialogC5941h0 {
    private final TableAreaSpec areaSpec;
    private int bottomDefaultHeightPx;
    private final ViewTableResultViewDialog$configCallbacks$1 configCallbacks;
    private final View content;
    private final Context ctx;
    private ActionMode currentActionMode;
    private TextActionModeCallback currentActionModeCallback;
    private TableGridView currentActionModeGridView;
    private final List<TableGridView> gridViews;
    private boolean hiding;
    private final Boolean hostStatusBarVisible;
    private final C0573y lifecycleRegistry;
    private final FloatingPaneLayout pane;
    private boolean paneAnimatedOnRelease;
    private final PaneDragHelper paneDragHelper;
    private boolean paneShown;
    private final FrameLayout root;
    private final LinearLayout tableContainer;
    private final List<OcrData.TableInfo> tableList;
    private final List<Pair> tableSelectionIcons;
    private final List<LinearLayout> tableWrappers;
    private final NestedScrollView verticalScrollView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:15:0x006b  */
    public ViewTableResultViewDialog(Context ctx, List<OcrData.TableInfo> tableList, boolean z9) {
        Boolean boolValueOf;
        Window window;
        View decorView;
        super(ctx, R$style.ViewTableResultViewDialog);
        AbstractC6405j.m14278f(ctx, "ctx");
        AbstractC6405j.m14278f(tableList, "tableList");
        this.ctx = ctx;
        this.tableList = tableList;
        C0573y c0573y = new C0573y(this);
        this.lifecycleRegistry = c0573y;
        this.gridViews = new ArrayList();
        this.tableSelectionIcons = new ArrayList();
        this.tableWrappers = new ArrayList();
        Resources resources = ctx.getResources();
        AbstractC6405j.m14277e(resources, "getResources(...)");
        this.areaSpec = new TableAreaSpec(resources);
        Activity activity = ctx instanceof Activity ? (Activity) ctx : null;
        final int i11 = 1;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            boolValueOf = null;
        } else {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            C3896m1 c3896m1M11290a = AbstractC3883i0.m11290a(decorView);
            if (c3896m1M11290a != null) {
                boolValueOf = Boolean.valueOf(c3896m1M11290a.f20458a.mo11296m(1));
            } else {
                boolValueOf = null;
            }
        }
        this.hostStatusBarVisible = boolValueOf;
        final int i12 = 0;
        this.paneDragHelper = new PaneDragHelper(ctx, new Function0(this) { // from class: zf.c

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ViewTableResultViewDialog f48336b;

            {
                this.f48336b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                ViewTableResultViewDialog viewTableResultViewDialog = this.f48336b;
                switch (i13) {
                    case 0:
                        return ViewTableResultViewDialog.paneDragHelper$lambda$2(viewTableResultViewDialog);
                    default:
                        return Integer.valueOf(ViewTableResultViewDialog.paneDragHelper$lambda$3(viewTableResultViewDialog));
                }
            }
        }, new Function0(this) { // from class: zf.c

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ViewTableResultViewDialog f48336b;

            {
                this.f48336b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i11;
                ViewTableResultViewDialog viewTableResultViewDialog = this.f48336b;
                switch (i13) {
                    case 0:
                        return ViewTableResultViewDialog.paneDragHelper$lambda$2(viewTableResultViewDialog);
                    default:
                        return Integer.valueOf(ViewTableResultViewDialog.paneDragHelper$lambda$3(viewTableResultViewDialog));
                }
            }
        }, new ViewTableResultViewDialog$paneDragHelper$3(this));
        this.configCallbacks = new ViewTableResultViewDialog$configCallbacks$1(this);
        int i13 = 2;
        if (z9) {
            LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) getDelegate();
            if (layoutInflaterFactory2C5937f0.f26630I2 != 2) {
                layoutInflaterFactory2C5937f0.f26630I2 = 2;
                if (layoutInflaterFactory2C5937f0.f26625E2) {
                    layoutInflaterFactory2C5937f0.m13599o(true);
                }
            }
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setDecorFitsSystemWindows(false);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.addFlags(512);
        }
        View viewInflate = LayoutInflater.from(z9 ? ViewTableResultViewDialogKt.forcedNightContext(ctx) : ctx).inflate(R$layout.view_table_result_view, (ViewGroup) null);
        AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type com.google.android.material.oneui.floatingdock.FloatingPaneLayout");
        FloatingPaneLayout floatingPaneLayout = (FloatingPaneLayout) viewInflate;
        this.pane = floatingPaneLayout;
        FrameLayout frameLayout = new FrameLayout(ctx);
        frameLayout.addView(floatingPaneLayout, new FrameLayout.LayoutParams(-1, -1));
        this.root = frameLayout;
        setContentView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setLayout(-1, -1);
        }
        applyStatusBarVisibility();
        matchHostStatusBarAppearance();
        c0573y.m1533g(EnumC0555p.INITIALIZED);
        View viewFindViewById = floatingPaneLayout.findViewById(R$id.result_layout_content);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.content = viewFindViewById;
        View viewFindViewById2 = floatingPaneLayout.findViewById(R$id.view_table_scroll_container);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        this.verticalScrollView = (NestedScrollView) viewFindViewById2;
        View viewFindViewById3 = floatingPaneLayout.findViewById(R$id.view_table_container);
        AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
        this.tableContainer = (LinearLayout) viewFindViewById3;
        Iterator<T> it = tableList.iterator();
        while (it.hasNext()) {
            this.tableContainer.addView(createTableView((OcrData.TableInfo) it.next()));
        }
        this.verticalScrollView.setOnScrollChangeListener(new InterfaceC0326m() { // from class: zf.d
            @Override // androidx.core.widget.InterfaceC0326m
            /* JADX INFO: renamed from: a */
            public final void mo881a(NestedScrollView nestedScrollView, int i14, int i15, int i16, int i17) {
                ViewTableResultViewDialog._init_$lambda$8(this.f48337a, nestedScrollView, i14, i15, i16, i17);
            }
        });
        this.tableContainer.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC4756e(5, this));
        applyTableAreaLayout();
        attachFooter();
        this.pane.findViewById(R$id.view_table_close_button).setOnClickListener(new ViewOnClickListenerC13129a(this, i13));
        this.root.setOnClickListener(new ViewOnClickListenerC13129a(this, 3));
        FrameLayout frameLayout2 = this.root;
        C11991n0 c11991n0 = new C11991n0(6, this);
        WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
        AbstractC3880h0.m11279i(frameLayout2, c11991n0);
        ViewOnClickListenerC13129a viewOnClickListenerC13129a = new ViewOnClickListenerC13129a(this, 4);
        this.content.setClickable(true);
        this.content.setOnClickListener(viewOnClickListenerC13129a);
        NestedScrollView nestedScrollView = this.verticalScrollView;
        nestedScrollView.setClickable(true);
        nestedScrollView.setOnClickListener(viewOnClickListenerC13129a);
        this.tableContainer.setClickable(true);
        this.tableContainer.setOnClickListener(viewOnClickListenerC13129a);
        this.pane.setBlurDisable(true);
        FloatingPaneLayout floatingPaneLayout2 = this.pane;
        InterfaceC0189a0 interfaceC0189a0 = new InterfaceC0189a0() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog.11
            @Override // p012ab.InterfaceC0189a0
            public void onPreInsert(Rect rect) {
                ViewTableResultViewDialog.this.paneAnimatedOnRelease = true;
            }

            @Override // p012ab.InterfaceC0189a0
            public void onResizeAnimate(Rect from, Rect to, long duration) {
                AbstractC6405j.m14278f(from, "from");
                AbstractC6405j.m14278f(to, "to");
                ViewTableResultViewDialog.this.paneAnimatedOnRelease = true;
            }

            @Override // p012ab.InterfaceC0189a0
            public void onVisibilityChanged(int visibility) {
                if (ViewTableResultViewDialog.this.paneShown && visibility == 8) {
                    ViewTableResultViewDialog.super.dismiss();
                }
            }
        };
        floatingPaneLayout2.getClass();
        AbstractC10659a.m20002c(floatingPaneLayout2, "addCallback " + interfaceC0189a0);
        C0214z c0214z = floatingPaneLayout2.f7124b;
        if (c0214z != null) {
            C3986a c3986a = c0214z.f642j2;
            if (!c3986a.contains(interfaceC0189a0)) {
                c3986a.f20749a.add(interfaceC0189a0);
            }
        } else {
            AbstractC10659a.m20003d(floatingPaneLayout2, "Floating not added yet");
        }
        this.pane.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog.12
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ViewTableResultViewDialog.this.pane.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (ViewTableResultViewDialog.this.isShowing()) {
                    ViewTableResultViewDialog.this.applyPaneMode();
                    FloatingPaneLayout floatingPaneLayout3 = ViewTableResultViewDialog.this.pane;
                    floatingPaneLayout3.getClass();
                    StringBuilder sb2 = new StringBuilder("show animate=true floatingView=");
                    sb2.append(floatingPaneLayout3.f7124b != null);
                    AbstractC10659a.m20002c(floatingPaneLayout3, sb2.toString());
                    C0214z c0214z2 = floatingPaneLayout3.f7124b;
                    if (c0214z2 != null) {
                        FloatingPaneLayout floatingPaneLayout4 = c0214z2.f634a;
                        if (!c0214z2.m493i()) {
                            c0214z2.setAlpha(1.0f);
                            c0214z2.setScaleX(1.0f);
                            c0214z2.setScaleY(1.0f);
                            c0214z2.setTranslationY(0.0f);
                            c0214z2.setTranslationX(0.0f);
                            c0214z2.setVisibility(0);
                            c0214z2.f647o2.mo2751s(floatingPaneLayout4);
                            c0214z2.m502s();
                            AbstractC12308ac.m21839c(c0214z2.f647o2.mo2740r(floatingPaneLayout4, true), c0214z2);
                            AbstractC1093b abstractC1093b = c0214z2.f647o2;
                            Context context = c0214z2.getContext();
                            AbstractC6405j.m14277e(context, "getContext(...)");
                            SpringAnimation springAnimationMo2739q = abstractC1093b.mo2739q(context, c0214z2);
                            if (springAnimationMo2739q != null) {
                                springAnimationMo2739q.m1235b(new C0200l(0, new Ref$BooleanRef(), c0214z2));
                                springAnimationMo2739q.m1234a(new C0197i(c0214z2, 1));
                                springAnimationMo2739q.m1243k();
                            } else {
                                springAnimationMo2739q = null;
                            }
                            if (springAnimationMo2739q == null) {
                                AbstractC1093b abstractC1093b2 = c0214z2.f647o2;
                                Context context2 = c0214z2.getContext();
                                AbstractC6405j.m14277e(context2, "getContext(...)");
                                AnimatorSet animatorSetMo2750p = abstractC1093b2.mo2750p(context2, c0214z2);
                                if (animatorSetMo2750p != null) {
                                    animatorSetMo2750p.addListener(new C0208t(c0214z2, 3));
                                    animatorSetMo2750p.addListener(new C0208t(c0214z2, 2));
                                    animatorSetMo2750p.start();
                                }
                            }
                        }
                    } else {
                        AbstractC10659a.m20003d(floatingPaneLayout3, "Floating not added yet");
                    }
                    ViewTableResultViewDialog.this.paneShown = true;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3896m1 _init_$lambda$12(ViewTableResultViewDialog viewTableResultViewDialog, View view, C3896m1 insets) {
        AbstractC6405j.m14278f(view, "<unused var>");
        AbstractC6405j.m14278f(insets, "insets");
        viewTableResultViewDialog.applyInsets(insets);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$8(ViewTableResultViewDialog viewTableResultViewDialog, NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
        AbstractC6405j.m14278f(nestedScrollView, "<unused var>");
        viewTableResultViewDialog.updateStickyTableSelectionIcons();
    }

    private final void applyInsets(C3896m1 insets) {
        C7141d c7141dBarInsets = barInsets(insets);
        boolean zCoversStatusBar = this.areaSpec.coversStatusBar(this.ctx.getResources().getConfiguration().screenWidthDp, isPortrait());
        ViewGroup.LayoutParams layoutParams = this.pane.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.leftMargin = c7141dBarInsets.f30400a;
        layoutParams2.rightMargin = c7141dBarInsets.f30402c;
        layoutParams2.topMargin = (isPortrait() || zCoversStatusBar) ? 0 : c7141dBarInsets.f30401b;
        layoutParams2.bottomMargin = 0;
        this.pane.requestLayout();
        this.content.setPadding(0, 0, 0, c7141dBarInsets.f30403d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyPaneMode() {
        WindowMetrics currentWindowMetrics = ((WindowManager) this.ctx.getSystemService(WindowManager.class)).getCurrentWindowMetrics();
        AbstractC6405j.m14277e(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        Rect bounds = currentWindowMetrics.getBounds();
        AbstractC6405j.m14277e(bounds, "getBounds(...)");
        C7141d c7141dBarInsets = barInsets(C3896m1.m11308f(null, currentWindowMetrics.getWindowInsets()));
        int iSideMinWidthPx = this.areaSpec.sideMinWidthPx(bounds.width());
        int iSideMaxWidthPx = this.areaSpec.sideMaxWidthPx(this.ctx.getResources().getConfiguration().screenWidthDp, bounds.width());
        this.pane.setPaneMode(isPortrait() ? 1 : 2);
        FloatingPaneLayout floatingPaneLayout = this.pane;
        Integer numValueOf = Integer.valueOf(iSideMinWidthPx);
        floatingPaneLayout.getClass();
        AbstractC10659a.m20002c(floatingPaneLayout, "setMinWidth mode=" + ((Object) C0190b.m462a(2)) + ", width=" + numValueOf);
        C0214z c0214z = floatingPaneLayout.f7124b;
        if (c0214z != null) {
            c0214z.m490e(2).mo2722A(numValueOf);
        }
        FloatingPaneLayout floatingPaneLayout2 = this.pane;
        Integer numValueOf2 = Integer.valueOf(iSideMaxWidthPx);
        floatingPaneLayout2.getClass();
        AbstractC10659a.m20002c(floatingPaneLayout2, "setMaxWidth mode=" + ((Object) C0190b.m462a(2)) + ", width=" + numValueOf2);
        C0214z c0214z2 = floatingPaneLayout2.f7124b;
        if (c0214z2 != null) {
            c0214z2.m490e(2).mo2742z(numValueOf2);
        }
        FloatingPaneLayout floatingPaneLayout3 = this.pane;
        int iM20596c = AbstractC11346v1.m20596c(AbstractC4040a.m11465b(this.areaSpec.getLandscapePanelWidthPx()), iSideMinWidthPx, Math.max(iSideMinWidthPx, iSideMaxWidthPx));
        Integer numValueOf3 = Integer.valueOf(iM20596c);
        floatingPaneLayout3.getClass();
        AbstractC10659a.m20002c(floatingPaneLayout3, "setResultWidth mode=" + ((Object) C0190b.m462a(2)) + ", width=" + numValueOf3);
        C0214z c0214z3 = floatingPaneLayout3.f7124b;
        if (c0214z3 != null) {
            AbstractC1093b abstractC1093bM490e = c0214z3.m490e(2);
            abstractC1093bM490e.mo2723B(numValueOf3);
            if (c0214z3.getWidth() != iM20596c) {
                abstractC1093bM490e.mo2723B(numValueOf3);
                if (c0214z3.m493i() && abstractC1093bM490e.equals(c0214z3.f647o2)) {
                    C0214z.m487p(c0214z3, c0214z3.f647o2.mo2740r(c0214z3.f634a, true), 0L, 6);
                }
            }
        }
        int iBottomDefaultHeightPx = this.areaSpec.bottomDefaultHeightPx(bounds.height(), buttonAreaHeightPx((bounds.width() - c7141dBarInsets.f30400a) - c7141dBarInsets.f30402c), c7141dBarInsets.f30403d);
        this.bottomDefaultHeightPx = iBottomDefaultHeightPx;
        this.pane.m3722e(Integer.valueOf(iBottomDefaultHeightPx));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyStatusBarVisibility() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        boolean zCoversStatusBar = this.areaSpec.coversStatusBar(this.ctx.getResources().getConfiguration().screenWidthDp, isPortrait());
        WindowInsetsController windowInsetsController = new C3899n1(window, new C5374f(window.getDecorView())).f20465a;
        if (!zCoversStatusBar && !AbstractC6405j.m14274b(this.hostStatusBarVisible, Boolean.FALSE)) {
            windowInsetsController.show(1);
        } else {
            windowInsetsController.setSystemBarsBehavior(2);
            windowInsetsController.hide(1 & (-9));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyTableAreaLayout() {
        int i11 = this.ctx.getResources().getConfiguration().screenWidthDp;
        this.tableContainer.setPaddingRelative(AbstractC4040a.m11465b(this.areaSpec.tableStartPaddingPx(i11, isPortrait(), tableIconSizePx())), this.tableContainer.getPaddingTop(), AbstractC4040a.m11465b(this.areaSpec.sideMarginPx(i11, isPortrait())), this.tableContainer.getPaddingBottom());
        int iTableWrapperWidthPx = tableWrapperWidthPx();
        for (LinearLayout linearLayout : this.tableWrappers) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.width = iTableWrapperWidthPx;
            linearLayout.setLayoutParams(layoutParams2);
        }
    }

    private final void attachFooter() {
        ((Button) this.pane.findViewById(R$id.view_table_copy_button)).setOnClickListener(new ViewOnClickListenerC13129a(this, 0));
        ((Button) this.pane.findViewById(R$id.view_table_share_button)).setOnClickListener(new ViewOnClickListenerC13129a(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachFooter$lambda$23(ViewTableResultViewDialog viewTableResultViewDialog, View view) {
        ClipboardUtil.INSTANCE.copyHtmlClipboard(viewTableResultViewDialog.ctx, TableMarkdownConverter.INSTANCE.toMarkdown(viewTableResultViewDialog.tableList), TableHtmlConverter.INSTANCE.toHtml(viewTableResultViewDialog.tableList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachFooter$lambda$24(ViewTableResultViewDialog viewTableResultViewDialog, View view) {
        viewTableResultViewDialog.shareTable(TableMarkdownConverter.INSTANCE.toMarkdown(viewTableResultViewDialog.tableList), TableHtmlConverter.INSTANCE.toHtml(viewTableResultViewDialog.tableList));
    }

    private final C7141d barInsets(C3896m1 insets) {
        C7141d c7141dMo11295g = insets.f20458a.mo11295g(647);
        AbstractC6405j.m14277e(c7141dMo11295g, "getInsetsIgnoringVisibility(...)");
        return c7141dMo11295g;
    }

    private final int buttonAreaHeightPx(int paneWidthPx) {
        View viewFindViewById = this.pane.findViewById(R$id.view_table_button_row);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        viewFindViewById.measure(View.MeasureSpec.makeMeasureSpec(paneWidthPx - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return viewFindViewById.getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearAllSelections() {
        ActionMode actionMode = this.currentActionMode;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.currentActionMode = null;
        this.currentActionModeGridView = null;
        this.currentActionModeCallback = null;
        Iterator<T> it = this.gridViews.iterator();
        while (it.hasNext()) {
            ((TableGridView) it.next()).clearSelection();
        }
    }

    private final View createTableView(OcrData.TableInfo table) {
        C6415t c6415t = new C6415t();
        TableGridView tableGridView = new TableGridView(this.ctx, table, new C0270e(27, this, c6415t), new C7548a(12, c6415t, this));
        c6415t.f28155a = tableGridView;
        this.gridViews.add(tableGridView);
        Object obj = c6415t.f28155a;
        if (obj == null) {
            AbstractC6405j.m14283k("gridView");
            throw null;
        }
        View rootView = ((TableGridView) obj).getRootView();
        AbstractC6405j.m14276d(rootView, "null cannot be cast to non-null type android.widget.HorizontalScrollView");
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) rootView;
        Object obj2 = c6415t.f28155a;
        if (obj2 == null) {
            AbstractC6405j.m14283k("gridView");
            throw null;
        }
        TableGridLayout rowsContainer = ((TableGridView) obj2).getRowsContainer();
        Object obj3 = c6415t.f28155a;
        if (obj3 == null) {
            AbstractC6405j.m14283k("gridView");
            throw null;
        }
        rowsContainer.setOnTouchListener(new CellSelectionTouchListener((TableGridView) obj3, horizontalScrollView, this.verticalScrollView));
        int iTableIconSizePx = (int) tableIconSizePx();
        ImageView imageView = new ImageView(this.ctx);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(iTableIconSizePx, iTableIconSizePx));
        imageView.setImageResource(R$drawable.ic_table_selection);
        imageView.setContentDescription(this.ctx.getString(R.string.selectAll));
        imageView.setOnClickListener(new ViewOnClickListenerC0248f(29, c6415t));
        this.tableSelectionIcons.add(new Pair(imageView, horizontalScrollView));
        ViewGroup.LayoutParams layoutParams = horizontalScrollView.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).setMarginStart(iTableIconSizePx);
        LinearLayout linearLayout = new LinearLayout(this.ctx);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(tableWrapperWidthPx(), -2);
        layoutParams2.gravity = 1;
        linearLayout.setLayoutParams(layoutParams2);
        linearLayout.addView(imageView);
        linearLayout.addView(horizontalScrollView);
        this.tableWrappers.add(linearLayout);
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTableView$lambda$25(ViewTableResultViewDialog viewTableResultViewDialog, C6415t c6415t) {
        TableGridView tableGridView = viewTableResultViewDialog.currentActionModeGridView;
        if (tableGridView != null) {
            Object obj = c6415t.f28155a;
            if (obj == null) {
                AbstractC6405j.m14283k("gridView");
                throw null;
            }
            if (tableGridView != ((TableGridView) obj)) {
                ActionMode actionMode = viewTableResultViewDialog.currentActionMode;
                if (actionMode != null) {
                    actionMode.finish();
                }
                viewTableResultViewDialog.currentActionMode = null;
                viewTableResultViewDialog.currentActionModeGridView = null;
                viewTableResultViewDialog.currentActionModeCallback = null;
            }
        }
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTableView$lambda$27(C6415t c6415t, ViewTableResultViewDialog viewTableResultViewDialog, boolean z9) {
        if (z9) {
            Object obj = c6415t.f28155a;
            if (obj == null) {
                AbstractC6405j.m14283k("gridView");
                throw null;
            }
            ((TableGridView) obj).getRootView().post(new RunnableC11458c(9, viewTableResultViewDialog, c6415t));
        } else {
            ActionMode actionMode = viewTableResultViewDialog.currentActionMode;
            if (actionMode != null) {
                actionMode.finish();
            }
            viewTableResultViewDialog.currentActionMode = null;
            viewTableResultViewDialog.currentActionModeGridView = null;
            viewTableResultViewDialog.currentActionModeCallback = null;
        }
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createTableView$lambda$27$lambda$26(ViewTableResultViewDialog viewTableResultViewDialog, C6415t c6415t) {
        Object obj = c6415t.f28155a;
        if (obj != null) {
            viewTableResultViewDialog.startTableActionMode((TableGridView) obj);
        } else {
            AbstractC6405j.m14283k("gridView");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createTableView$lambda$29$lambda$28(C6415t c6415t, View view) {
        Object obj = c6415t.f28155a;
        if (obj != null) {
            ((TableGridView) obj).selectAll();
        } else {
            AbstractC6405j.m14283k("gridView");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismiss$lambda$16(ViewTableResultViewDialog viewTableResultViewDialog) {
        if (viewTableResultViewDialog.isShowing()) {
            super.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dispatchTouchEvent$lambda$17(ViewTableResultViewDialog viewTableResultViewDialog, MotionEvent it) {
        AbstractC6405j.m14278f(it, "it");
        return super.dispatchTouchEvent(it);
    }

    private final boolean isPortrait() {
        return this.ctx.getResources().getConfiguration().orientation == 1;
    }

    private final void matchHostStatusBarAppearance() {
        Window window;
        View decorView;
        Window window2 = getWindow();
        if (window2 == null) {
            return;
        }
        Context context = this.ctx;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        C3899n1 c3899n1 = new C3899n1(window, new C5374f(decorView));
        C3899n1 c3899n2 = new C3899n1(window2, new C5374f(window2.getDecorView()));
        WindowInsetsController windowInsetsController = c3899n1.f20465a;
        boolean z9 = (windowInsetsController.getSystemBarsAppearance() & 8) != 0;
        WindowInsetsController windowInsetsController2 = c3899n2.f20465a;
        Window window3 = c3899n2.f20466b;
        if (z9) {
            if (window3 != null) {
                c3899n2.m11325a(SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
            }
            windowInsetsController2.setSystemBarsAppearance(8, 8);
        } else {
            if (window3 != null) {
                c3899n2.m11326b(SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
            }
            windowInsetsController2.setSystemBarsAppearance(0, 8);
        }
        boolean z11 = (windowInsetsController.getSystemBarsAppearance() & 16) != 0;
        Window window4 = c3899n2.f20466b;
        if (z11) {
            if (window4 != null) {
                c3899n2.m11325a(16);
            }
            windowInsetsController2.setSystemBarsAppearance(16, 16);
        } else {
            if (window4 != null) {
                c3899n2.m11326b(16);
            }
            windowInsetsController2.setSystemBarsAppearance(0, 16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPaneFling(boolean upward) {
        if (!this.paneShown || this.hiding) {
            return;
        }
        C0214z c0214z = this.pane.f7124b;
        if (!(c0214z != null ? c0214z.m493i() : false) || this.paneAnimatedOnRelease || this.pane.m3719b()) {
            return;
        }
        int scaledTouchSlop = ViewConfiguration.get(this.ctx).getScaledTouchSlop();
        if (upward) {
            this.pane.m3722e(Integer.valueOf(EnumC1814f0.EDITION_MAX_VALUE));
            return;
        }
        int height = this.content.getHeight();
        int i11 = this.bottomDefaultHeightPx;
        if (height > scaledTouchSlop + i11) {
            this.pane.m3722e(Integer.valueOf(i11));
        } else {
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer paneDragHelper$lambda$2(ViewTableResultViewDialog viewTableResultViewDialog) {
        if (!viewTableResultViewDialog.paneShown || viewTableResultViewDialog.hiding || !viewTableResultViewDialog.isPortrait() || viewTableResultViewDialog.pane.m3719b()) {
            return null;
        }
        int[] iArr = new int[2];
        viewTableResultViewDialog.content.getLocationInWindow(iArr);
        return Integer.valueOf(iArr[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int paneDragHelper$lambda$3(ViewTableResultViewDialog viewTableResultViewDialog) {
        return viewTableResultViewDialog.pane.findViewById(R$id.view_table_header).getHeight();
    }

    private final void shareTable(String markdown, String html) {
        if (Rune.INSTANCE.getSHOW_PRIVACY_LOG_FOR_DEBUG()) {
            Iterator it = AbstractC12165o.m21652G(html).iterator();
            while (it.hasNext()) {
                LibLogger.m5344i("ViewTableResultViewDialog", "share html: " + ((String) it.next()));
            }
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", markdown);
        intent.putExtra("android.intent.extra.HTML_TEXT", html);
        Context context = this.ctx;
        Intent intentCreateChooser = Intent.createChooser(intent, null);
        intentCreateChooser.setFlags(268435456);
        context.startActivity(intentCreateChooser);
    }

    private final ActionMode startActionModeForHostView(ViewGroup hostView, TextActionModeCallback callback) {
        ViewParent parent = hostView.getParent();
        if (parent == null || !hostView.isAttachedToWindow()) {
            return null;
        }
        try {
            return parent.startActionModeForChild(hostView, callback, 99);
        } catch (AbstractMethodError unused) {
            return parent.startActionModeForChild(hostView, callback);
        }
    }

    private final void startTableActionMode(TableGridView gridView) {
        if (!isShowing() || this.hiding || gridView.getSelectionMarkdown() == null) {
            return;
        }
        if (this.currentActionModeGridView == gridView && this.currentActionMode != null) {
            TextActionModeCallback textActionModeCallback = this.currentActionModeCallback;
            if (textActionModeCallback != null) {
                updateActionModeSelection(textActionModeCallback, gridView);
            }
            ActionMode actionMode = this.currentActionMode;
            if (actionMode != null) {
                actionMode.invalidateContentRect();
                return;
            }
            return;
        }
        ActionMode actionMode2 = this.currentActionMode;
        if (actionMode2 != null) {
            actionMode2.finish();
        }
        this.currentActionModeGridView = gridView;
        View rootView = gridView.getRootView();
        AbstractC6405j.m14276d(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) rootView;
        TextActionModeCallback textActionModeCallback2 = new TextActionModeCallback(this.ctx, viewGroup, new ActionModeListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog$startTableActionMode$actionModeListener$1
            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener
            public void onAssistMenuClicked() {
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener
            public void onCopyClicked() {
                ActionMode actionMode3 = this.this$0.currentActionMode;
                if (actionMode3 != null) {
                    actionMode3.finish();
                }
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener
            public void onMultiSelectClicked() {
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener
            public void onSelectAllClicked() {
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener
            public void onShareClicked() {
                ActionMode actionMode3 = this.this$0.currentActionMode;
                if (actionMode3 != null) {
                    actionMode3.finish();
                }
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener
            public void onTranslateClicked() {
            }
        });
        textActionModeCallback2.setShowTranslateMenu(false);
        updateActionModeSelection(textActionModeCallback2, gridView);
        textActionModeCallback2.setOnDestroyListener(new C0270e(28, this, gridView));
        this.currentActionMode = startActionModeForHostView(viewGroup, textActionModeCallback2);
        this.currentActionModeCallback = textActionModeCallback2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startTableActionMode$lambda$35$lambda$34(ViewTableResultViewDialog viewTableResultViewDialog, TableGridView tableGridView) {
        if (viewTableResultViewDialog.currentActionModeGridView == tableGridView) {
            viewTableResultViewDialog.currentActionMode = null;
            viewTableResultViewDialog.currentActionModeGridView = null;
            viewTableResultViewDialog.currentActionModeCallback = null;
        }
        tableGridView.clearSelection();
        return Unit.f28134a;
    }

    private final float tableIconSizePx() {
        return this.ctx.getResources().getDisplayMetrics().density * 16.0f;
    }

    private final int tableWrapperWidthPx() {
        if (this.areaSpec.hasFixedAreaWidth(this.ctx.getResources().getConfiguration().screenWidthDp, isPortrait())) {
            return AbstractC4040a.m11465b(this.areaSpec.getFixedAreaWidthPx() + tableIconSizePx());
        }
        return -1;
    }

    private final Rect toWindowCoordinates(Rect rect, View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i11 = rect.left;
        int i12 = iArr[0];
        int i13 = rect.top;
        int i14 = iArr[1];
        return new Rect(i11 + i12, i13 + i14, rect.right + i12, rect.bottom + i14);
    }

    private final void updateActionModeSelection(TextActionModeCallback callback, TableGridView gridView) {
        Rect rect;
        View rootView = gridView.getRootView();
        AbstractC6405j.m14276d(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) rootView;
        String selectionMarkdown = gridView.getSelectionMarkdown();
        if (selectionMarkdown == null) {
            selectionMarkdown = "";
        }
        String str = selectionMarkdown;
        Rect selectionRect = gridView.getSelectionRect(viewGroup);
        if (selectionRect == null || (rect = toWindowCoordinates(selectionRect, viewGroup)) == null) {
            rect = new Rect();
        }
        TextActionModeCallback.setSelectedTextInformation$default(callback, str, AbstractC7333p.m15779i(rect), false, true, false, false, false, gridView.getSelectionHtml(), 48, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateStickyTableSelectionIcons() {
        int paddingTop = (this.verticalScrollView.getPaddingTop() + this.verticalScrollView.getScrollY()) - this.tableContainer.getTop();
        for (Pair pair : this.tableSelectionIcons) {
            View view = (View) pair.f28131a;
            View view2 = (View) pair.f28132b;
            Object parent = view.getParent();
            AbstractC6405j.m14276d(parent, "null cannot be cast to non-null type android.view.View");
            View view3 = (View) parent;
            int bottom = (view2.getBottom() - view2.getPaddingBottom()) - view.getHeight();
            if (bottom < 0) {
                bottom = 0;
            }
            view.setTranslationY(AbstractC11346v1.m20596c(paddingTop - view3.getTop(), 0, bottom));
        }
    }

    @Override // p228j.AbstractDialogC5941h0, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.hiding) {
            return;
        }
        clearAllSelections();
        if (!this.paneShown || !isShowing()) {
            super.dismiss();
            return;
        }
        this.hiding = true;
        FloatingPaneLayout floatingPaneLayout = this.pane;
        floatingPaneLayout.getClass();
        StringBuilder sb2 = new StringBuilder("hide animate=true floatingView=");
        sb2.append(floatingPaneLayout.f7124b != null);
        AbstractC10659a.m20002c(floatingPaneLayout, sb2.toString());
        C0214z c0214z = floatingPaneLayout.f7124b;
        if (c0214z != null) {
            c0214z.m491g();
        } else {
            AbstractC10659a.m20003d(floatingPaneLayout, "Floating not added yet");
        }
        this.pane.postDelayed(new RunnableC13130b(this, 0), 1000L);
    }

    public final void dismissNow() {
        clearAllSelections();
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        AbstractC6405j.m14278f(ev2, "ev");
        if (ev2.getActionMasked() == 1) {
            this.paneAnimatedOnRelease = false;
        }
        return this.paneDragHelper.dispatchTouchEvent(ev2, new C9275a1(11, this));
    }

    @Override // p039c.DialogC1251m, androidx.lifecycle.LifecycleOwner
    public AbstractC0557q getLifecycle() {
        return this.lifecycleRegistry;
    }

    @Override // p228j.AbstractDialogC5941h0, p039c.DialogC1251m, android.app.Dialog
    public void onStop() {
        this.ctx.unregisterComponentCallbacks(this.configCallbacks);
        this.lifecycleRegistry.m1533g(EnumC0555p.DESTROYED);
        super.onStop();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        this.lifecycleRegistry.m1533g(EnumC0555p.RESUMED);
        this.ctx.unregisterComponentCallbacks(this.configCallbacks);
        this.ctx.registerComponentCallbacks(this.configCallbacks);
    }
}
