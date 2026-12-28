package com.samsung.android.app.smartcapture.aiassist.controller.livescroll;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Looper;
import android.os.SystemClock;
import android.view.AttachedSurfaceControl;
import android.view.Display;
import android.view.InputEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.SurfaceControl;
import android.view.SurfaceControlInputReceiver;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.window.InputTransferToken;
import android.window.OnBackInvokedDispatcher;
import android.window.SurfaceSyncGroup;
import androidx.fragment.app.AbstractActivityC0464l0;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.controller.util.InitializeUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import fj.RunnableC4750h;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mh.C7271d;
import mh.RunnableC7272e;
import mh.ViewTreeObserverOnPreDrawListenerC7275h;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p083d4.ViewTreeObserverOnPreDrawListenerC3897n;
import p228j.C5944j;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import p526wg.C11449a;
import p526wg.C11450b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/livescroll/LiveScrollWindow;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LiveScrollWindow {

    /* JADX INFO: renamed from: V */
    public static final /* synthetic */ int f11408V = 0;

    /* JADX INFO: renamed from: A */
    public boolean f11409A;

    /* JADX INFO: renamed from: B */
    public boolean f11410B;

    /* JADX INFO: renamed from: C */
    public SurfaceControl f11411C;

    /* JADX INFO: renamed from: D */
    public InputTransferToken f11412D;

    /* JADX INFO: renamed from: E */
    public boolean f11413E;

    /* JADX INFO: renamed from: F */
    public boolean f11414F;

    /* JADX INFO: renamed from: G */
    public ViewTreeObserverOnPreDrawListenerC7275h f11415G;

    /* JADX INFO: renamed from: H */
    public boolean f11416H;

    /* JADX INFO: renamed from: I */
    public int f11417I;

    /* JADX INFO: renamed from: J */
    public int f11418J;

    /* JADX INFO: renamed from: K */
    public boolean f11419K;

    /* JADX INFO: renamed from: L */
    public boolean f11420L;

    /* JADX INFO: renamed from: M */
    public boolean f11421M;

    /* JADX INFO: renamed from: N */
    public Object f11422N;

    /* JADX INFO: renamed from: O */
    public Method f11423O;

    /* JADX INFO: renamed from: P */
    public Method f11424P;

    /* JADX INFO: renamed from: Q */
    public boolean f11425Q;

    /* JADX INFO: renamed from: R */
    public final int[] f11426R;

    /* JADX INFO: renamed from: S */
    public final int[] f11427S;

    /* JADX INFO: renamed from: T */
    public MotionEvent f11428T;

    /* JADX INFO: renamed from: U */
    public final LiveScrollWindow$hostAttachListener$1 f11429U;

    /* JADX INFO: renamed from: a */
    public final AbstractActivityC0464l0 f11430a;

    /* JADX INFO: renamed from: b */
    public final Function0 f11431b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f11432c;

    /* JADX INFO: renamed from: d */
    public final ActivityManager f11433d;

    /* JADX INFO: renamed from: e */
    public final Context f11434e;

    /* JADX INFO: renamed from: f */
    public final WindowManager f11435f;

    /* JADX INFO: renamed from: g */
    public LiveScrollWindow$attach$view$1 f11436g;

    /* JADX INFO: renamed from: h */
    public LiveScrollWindow$setScrollIndicator$view$1 f11437h;

    /* JADX INFO: renamed from: i */
    public C11450b f11438i;

    /* JADX INFO: renamed from: j */
    public OnBackInvokedDispatcher f11439j;

    /* JADX INFO: renamed from: k */
    public final C5944j f11440k;

    /* JADX INFO: renamed from: l */
    public View f11441l;

    /* JADX INFO: renamed from: m */
    public ViewGroup f11442m;

    /* JADX INFO: renamed from: n */
    public int f11443n;

    /* JADX INFO: renamed from: o */
    public ViewGroup.LayoutParams f11444o;

    /* JADX INFO: renamed from: p */
    public ActivityManager.AppTask f11445p;

    /* JADX INFO: renamed from: q */
    public Object f11446q;

    /* JADX INFO: renamed from: r */
    public int f11447r;

    /* JADX INFO: renamed from: s */
    public ComponentName f11448s;

    /* JADX INFO: renamed from: t */
    public volatile boolean f11449t;

    /* JADX INFO: renamed from: u */
    public long f11450u;

    /* JADX INFO: renamed from: v */
    public int f11451v;

    /* JADX INFO: renamed from: w */
    public volatile boolean f11452w;

    /* JADX INFO: renamed from: x */
    public volatile boolean f11453x;

    /* JADX INFO: renamed from: y */
    public volatile boolean f11454y;

    /* JADX INFO: renamed from: z */
    public int f11455z;

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/livescroll/LiveScrollWindow$Companion;", "", "<init>", "()V", "WINDOWING_MODE_FREEFORM", "", "WINDOWING_MODE_PINNED", "EXTRA_LIVE_SCROLL_RETURN", "", "LEAVE_CONFIRM_MS", "", "RESTORE_RETRY_MS", "RESTORE_RETRY_MAX", "RETURN_DRAW_TIMEOUT_MS", "TARGET_WAIT_MS", "TARGET_POLL_MS", "FOCUS_WAIT_MS", "FOCUS_POLL_MS", "FOCUS_GAIN_GAP_MS", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    /* JADX WARN: Type inference failed for: r3v10, types: [com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow$hostAttachListener$1] */
    public LiveScrollWindow(AbstractActivityC0464l0 abstractActivityC0464l0, Function0 function0) {
        this.f11430a = abstractActivityC0464l0;
        this.f11431b = function0;
        Logger.f13199a.getClass();
        this.f11432c = Logger.Companion.m6513b("LiveScrollWindow");
        this.f11433d = (ActivityManager) abstractActivityC0464l0.getSystemService(ActivityManager.class);
        Display display = abstractActivityC0464l0.getDisplay();
        AbstractC6405j.m14275c(display);
        Context contextCreateWindowContext = abstractActivityC0464l0.createWindowContext(display, 2038, null);
        AbstractC6405j.m14277e(contextCreateWindowContext, "createWindowContext(...)");
        this.f11434e = contextCreateWindowContext;
        this.f11435f = (WindowManager) contextCreateWindowContext.getSystemService(WindowManager.class);
        this.f11440k = new C5944j(5, this);
        this.f11447r = -1;
        this.f11450u = -1L;
        this.f11419K = true;
        this.f11426R = new int[2];
        this.f11427S = new int[2];
        this.f11429U = new View.OnAttachStateChangeListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow$hostAttachListener$1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                AbstractC6405j.m14278f(view, "view");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                AbstractC6405j.m14278f(view, "view");
                LiveScrollWindow liveScrollWindow = this.f11459a;
                liveScrollWindow.f11422N = null;
                MotionEvent motionEvent = liveScrollWindow.f11428T;
                if (motionEvent != null) {
                    motionEvent.recycle();
                }
                liveScrollWindow.f11428T = null;
            }
        };
    }

    /* JADX INFO: renamed from: j */
    public static boolean m5829j(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Object objM20541a;
        try {
            Object obj = TaskInfo.class.getField("configuration").get(runningTaskInfo);
            Object obj2 = obj.getClass().getField("windowConfiguration").get(obj);
            Object objInvoke = obj2.getClass().getMethod("getWindowingMode", null).invoke(obj2, null);
            AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objInvoke).intValue();
            objM20541a = Boolean.valueOf(iIntValue == 5 || iIntValue == 2);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Object obj3 = Boolean.FALSE;
        if (objM20541a instanceof C6864m) {
            objM20541a = obj3;
        }
        return ((Boolean) objM20541a).booleanValue();
    }

    /* JADX INFO: renamed from: v */
    public static void m5830v(Object obj, boolean z9) throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        Class<?> cls = Class.forName("android.window.WindowContainerToken");
        Class<?> cls2 = Class.forName("android.window.WindowContainerTransaction");
        Object objNewInstance = cls2.getConstructor(null).newInstance(null);
        cls2.getMethod("setTaskTrimmableFromRecents", cls, Boolean.TYPE).invoke(objNewInstance, obj, Boolean.valueOf(z9));
        Class<?> cls3 = Class.forName("android.window.WindowOrganizer");
        cls3.getMethod("applyTransaction", cls2).invoke(cls3.getConstructor(null).newInstance(null), objNewInstance);
    }

    /* JADX INFO: renamed from: A */
    public final ArrayList m5831A() {
        List<ActivityManager.RunningTaskInfo> runningTasks = this.f11433d.getRunningTasks(20);
        AbstractC6405j.m14277e(runningTasks, "getRunningTasks(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : runningTasks) {
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
            AbstractC6405j.m14275c(runningTaskInfo);
            if (m5841k(runningTaskInfo) && runningTaskInfo.isVisible()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: B */
    public final void m5832B(View view) {
        Object next;
        ActivityManager.RecentTaskInfo taskInfo;
        ActivityManager.RunningTaskInfo runningTaskInfoM5840i;
        Object objM20541a;
        boolean zBooleanValue;
        Object objM20541a2;
        boolean zBooleanValue2;
        m5850t(false);
        if (m5843m() || this.f11452w) {
            return;
        }
        List<ActivityManager.AppTask> appTasks = this.f11433d.getAppTasks();
        AbstractC6405j.m14277e(appTasks, "getAppTasks(...)");
        Iterator<T> it = appTasks.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ActivityManager.RecentTaskInfo taskInfo2 = ((ActivityManager.AppTask) next).getTaskInfo();
            if (taskInfo2 != null && taskInfo2.taskId == this.f11430a.getTaskId()) {
                break;
            }
        }
        ActivityManager.AppTask appTask = (ActivityManager.AppTask) next;
        if (appTask == null || (taskInfo = appTask.getTaskInfo()) == null || (runningTaskInfoM5840i = m5840i()) == null) {
            return;
        }
        this.f11432c.mo6511c("Live scroll target task=" + runningTaskInfoM5840i.taskId + " component=" + runningTaskInfoM5840i.topActivity, new Object[0]);
        m5844n(runningTaskInfoM5840i);
        if (this.f11446q != null) {
            zBooleanValue = true;
        } else {
            try {
                Object obj = TaskInfo.class.getField(ScpmApiContract.Key.TOKEN).get(taskInfo);
                AbstractC6405j.m14275c(obj);
                m5830v(obj, false);
                this.f11446q = obj;
                objM20541a = Boolean.TRUE;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                this.f11432c.mo6510b(AbstractC0073a.m163o("Cannot protect translation task; scroll handoff skipped: ", thM14262a), new Object[0]);
                objM20541a = Boolean.FALSE;
            }
            zBooleanValue = ((Boolean) objM20541a).booleanValue();
        }
        if (zBooleanValue) {
            this.f11455z++;
            this.f11410B = false;
            this.f11447r = runningTaskInfoM5840i.taskId;
            this.f11448s = runningTaskInfoM5840i.topActivity;
            this.f11449t = false;
            this.f11450u = -1L;
            this.f11451v = 0;
            m5839h();
            this.f11445p = appTask;
            if (view != null) {
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    this.f11441l = view;
                    this.f11442m = viewGroup;
                    this.f11443n = viewGroup.indexOfChild(view);
                    this.f11444o = view.getLayoutParams();
                    viewGroup.removeView(view);
                    LiveScrollWindow$attach$view$1 liveScrollWindow$attach$view$1 = this.f11436g;
                    if (liveScrollWindow$attach$view$1 != null) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        liveScrollWindow$attach$view$1.addView(view, new FrameLayout.LayoutParams((FrameLayout.LayoutParams) layoutParams));
                    }
                }
            }
            View decorView = this.f11430a.getWindow().getDecorView();
            AbstractC6405j.m14277e(decorView, "getDecorView(...)");
            LiveScrollWindow$attach$view$1 liveScrollWindow$attach$view$2 = this.f11436g;
            SurfaceSyncGroup surfaceSyncGroup = new SurfaceSyncGroup("LiveScrollIndicatorHandoff");
            boolean zAdd = surfaceSyncGroup.add(decorView.getRootSurfaceControl(), (Runnable) null);
            boolean zAdd2 = surfaceSyncGroup.add(liveScrollWindow$attach$view$2 != null ? liveScrollWindow$attach$view$2.getRootSurfaceControl() : null, (Runnable) null);
            m5851u(true);
            decorView.invalidate();
            if (liveScrollWindow$attach$view$2 != null) {
                liveScrollWindow$attach$view$2.invalidate();
            }
            surfaceSyncGroup.markSyncReady();
            if (!zAdd || !zAdd2) {
                this.f11432c.mo6509a("Could not synchronize live-scroll indicator handoff", new Object[0]);
            }
            if (this.f11412D != null && !this.f11420L) {
                LiveScrollWindow$attach$view$1 liveScrollWindow$attach$view$3 = this.f11436g;
                this.f11418J = this.f11417I;
                if (liveScrollWindow$attach$view$3 != null && m5848r(liveScrollWindow$attach$view$3)) {
                    LoggerBase loggerBase = this.f11432c;
                    InputTransferToken inputTransferToken = this.f11412D;
                    if (inputTransferToken == null) {
                        zBooleanValue2 = false;
                    } else {
                        try {
                            AttachedSurfaceControl rootSurfaceControl = this.f11430a.getWindow().getDecorView().getRootSurfaceControl();
                            if (rootSurfaceControl == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            InputTransferToken inputTransferToken2 = rootSurfaceControl.getInputTransferToken();
                            AbstractC6405j.m14277e(inputTransferToken2, "getInputTransferToken(...)");
                            objM20541a2 = Boolean.valueOf(this.f11435f.transferTouchGesture(inputTransferToken2, inputTransferToken));
                            Throwable thM14262a2 = Result.m14262a(objM20541a2);
                            if (thM14262a2 != null) {
                                loggerBase.mo6510b(AbstractC0073a.m163o("Cannot transfer live scroll gesture: ", thM14262a2), new Object[0]);
                                objM20541a2 = Boolean.FALSE;
                            }
                            zBooleanValue2 = ((Boolean) objM20541a2).booleanValue();
                            loggerBase.mo6511c(AbstractC0073a.m164p("Live scroll transfer=", zBooleanValue2), new Object[0]);
                        } catch (Throwable th3) {
                            objM20541a2 = AbstractC11267qe.m20541a(th3);
                        }
                    }
                    if (zBooleanValue2) {
                        this.f11413E = true;
                        this.f11416H = true;
                        m5852w(true);
                    }
                }
                m5851u(false);
                m5835d();
                m5846p();
                return;
            }
            if (this.f11430a.moveTaskToBack(true)) {
                this.f11430a.semOverridePendingTransition(0, 0);
                m5855z();
            } else {
                this.f11432c.mo6510b("Cannot move translation task behind the live app", new Object[0]);
                m5851u(false);
                m5835d();
                m5846p();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13, types: [android.view.ViewTreeObserver$OnPreDrawListener, mh.h] */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow$attach$view$1] */
    /* JADX INFO: renamed from: a */
    public final void m5833a(final Function1 function1, final Function2 resolvePointerIcon) {
        AbstractC6405j.m14278f(resolvePointerIcon, "resolvePointerIcon");
        final Context context = this.f11434e;
        ?? r1 = new FrameLayout(context) { // from class: com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow$attach$view$1
            @Override // android.view.ViewGroup, android.view.View
            public final boolean dispatchHoverEvent(MotionEvent event) {
                AbstractC6405j.m14278f(event, "event");
                if (this.m5843m() || this.f11452w || this.f11430a.isFinishing() || this.f11430a.isDestroyed()) {
                    return super.dispatchHoverEvent(event);
                }
                return this.m5838g(event) || super.dispatchHoverEvent(event);
            }

            @Override // android.view.ViewGroup, android.view.View
            public final boolean dispatchKeyEvent(KeyEvent event) {
                AbstractC6405j.m14278f(event, "event");
                if (event.getKeyCode() != 4) {
                    return super.dispatchKeyEvent(event);
                }
                if (event.getAction() == 1 && !event.isCanceled()) {
                    this.f11431b.invoke();
                }
                return true;
            }

            @Override // android.view.ViewGroup, android.view.View
            public final PointerIcon onResolvePointerIcon(MotionEvent event, int i11) {
                AbstractC6405j.m14278f(event, "event");
                PointerIcon pointerIcon = (PointerIcon) resolvePointerIcon.invoke(event, Integer.valueOf(i11));
                return pointerIcon == null ? super.onResolvePointerIcon(event, i11) : pointerIcon;
            }
        };
        r1.setOnTouchListener(new View.OnTouchListener() { // from class: mh.f
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Function1 function2 = function1;
                int i11 = LiveScrollWindow.f11408V;
                int actionMasked = motionEvent.getActionMasked();
                LiveScrollWindow liveScrollWindow = this.f30771a;
                if (actionMasked == 0) {
                    liveScrollWindow.f11421M = true;
                } else if (actionMasked == 1 || actionMasked == 3) {
                    liveScrollWindow.f11421M = false;
                }
                liveScrollWindow.f11420L = true;
                try {
                    ((Boolean) function2.invoke(motionEvent)).getClass();
                    liveScrollWindow.f11420L = false;
                    if (!liveScrollWindow.f11421M) {
                        liveScrollWindow.m5855z();
                    }
                    return true;
                } catch (Throwable th2) {
                    liveScrollWindow.f11420L = false;
                    throw th2;
                }
            }
        });
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 16777496, -3);
        layoutParams.setTitle("LiveScrollTouch");
        layoutParams.screenOrientation = 14;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.layoutInDisplayCutoutMode = 3;
        InitializeUtils.f11908a.getClass();
        InitializeUtils.m5952c(layoutParams);
        final int i11 = 0;
        r1.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener(this) { // from class: mh.g

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ LiveScrollWindow f30774b;

            {
                this.f30774b = this;
            }

            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z9) {
                int i12 = i11;
                LiveScrollWindow liveScrollWindow = this.f30774b;
                switch (i12) {
                    case 0:
                        liveScrollWindow.f11453x = z9;
                        break;
                    default:
                        liveScrollWindow.f11454y = z9;
                        break;
                }
            }
        });
        View decorView = this.f11430a.getWindow().getDecorView();
        decorView.addOnAttachStateChangeListener(this.f11429U);
        this.f11454y = decorView.hasWindowFocus();
        final int i12 = 1;
        decorView.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener(this) { // from class: mh.g

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ LiveScrollWindow f30774b;

            {
                this.f30774b = this;
            }

            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z9) {
                int i13 = i12;
                LiveScrollWindow liveScrollWindow = this.f30774b;
                switch (i13) {
                    case 0:
                        liveScrollWindow.f11453x = z9;
                        break;
                    default:
                        liveScrollWindow.f11454y = z9;
                        break;
                }
            }
        });
        this.f11435f.addView(r1, layoutParams);
        this.f11436g = r1;
        ?? r11 = new ViewTreeObserver.OnPreDrawListener() { // from class: mh.h
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                Object objM20541a;
                final Function1 function2 = function1;
                final LiveScrollWindow liveScrollWindow = this.f30775a;
                SurfaceControl surfaceControl = liveScrollWindow.f11411C;
                AbstractActivityC0464l0 abstractActivityC0464l0 = liveScrollWindow.f11430a;
                if (surfaceControl == null) {
                    LoggerBase loggerBase = liveScrollWindow.f11432c;
                    AttachedSurfaceControl rootSurfaceControl = abstractActivityC0464l0.getWindow().getDecorView().getRootSurfaceControl();
                    if (rootSurfaceControl != null) {
                        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName("LiveScrollTransfer").build();
                        AbstractC6405j.m14277e(surfaceControlBuild, "build(...)");
                        SurfaceControl.Transaction transactionBuildReparentTransaction = rootSurfaceControl.buildReparentTransaction(surfaceControlBuild);
                        if (transactionBuildReparentTransaction == null) {
                            surfaceControlBuild.release();
                        } else {
                            liveScrollWindow.f11411C = surfaceControlBuild;
                            try {
                                transactionBuildReparentTransaction.setCrop(surfaceControlBuild, new Rect(0, 0, 1, 1)).setVisibility(surfaceControlBuild, true).apply();
                                liveScrollWindow.f11414F = true;
                                liveScrollWindow.f11412D = liveScrollWindow.f11435f.registerUnbatchedSurfaceControlInputReceiver(rootSurfaceControl.getInputTransferToken(), surfaceControlBuild, Looper.getMainLooper(), new SurfaceControlInputReceiver() { // from class: mh.b
                                    public final boolean onInputEvent(InputEvent event) {
                                        Function1 function3 = function2;
                                        int i13 = LiveScrollWindow.f11408V;
                                        AbstractC6405j.m14278f(event, "event");
                                        if (event instanceof MotionEvent) {
                                            LiveScrollWindow liveScrollWindow2 = liveScrollWindow;
                                            if (liveScrollWindow2.f11413E) {
                                                MotionEvent motionEvent = (MotionEvent) event;
                                                int actionMasked = motionEvent.getActionMasked();
                                                if (!liveScrollWindow2.f11416H || motionEvent.getPointerCount() > liveScrollWindow2.f11418J || (actionMasked != 0 && actionMasked != 5)) {
                                                    liveScrollWindow2.f11416H = false;
                                                    liveScrollWindow2.f11420L = true;
                                                    try {
                                                        ((Boolean) function3.invoke(motionEvent)).getClass();
                                                        liveScrollWindow2.f11420L = false;
                                                        if (actionMasked == 1 || actionMasked == 3) {
                                                            liveScrollWindow2.f11413E = false;
                                                            liveScrollWindow2.m5852w(false);
                                                            liveScrollWindow2.m5855z();
                                                            return true;
                                                        }
                                                    } catch (Throwable th2) {
                                                        liveScrollWindow2.f11420L = false;
                                                        throw th2;
                                                    }
                                                }
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                });
                                loggerBase.mo6511c("Live scroll transfer surface ready", new Object[0]);
                                objM20541a = Unit.f28134a;
                            } catch (Throwable th2) {
                                objM20541a = AbstractC11267qe.m20541a(th2);
                            }
                            Throwable thM14262a = Result.m14262a(objM20541a);
                            if (thM14262a != null) {
                                loggerBase.mo6510b(AbstractC0073a.m163o("Live scroll transfer surface unavailable: ", thM14262a), new Object[0]);
                                liveScrollWindow.m5847q();
                            }
                        }
                    }
                } else if (!liveScrollWindow.f11414F && !liveScrollWindow.f11413E && !liveScrollWindow.m5843m()) {
                    View decorView2 = abstractActivityC0464l0.getWindow().getDecorView();
                    AbstractC6405j.m14277e(decorView2, "getDecorView(...)");
                    liveScrollWindow.m5848r(decorView2);
                }
                return true;
            }
        };
        this.f11430a.getWindow().getDecorView().getViewTreeObserver().addOnPreDrawListener(r11);
        this.f11415G = r11;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5834c() throws InterruptedException {
        if (!m5843m()) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + 1500;
        while (SystemClock.uptimeMillis() < jUptimeMillis) {
            boolean zM5842l = m5842l(m5831A());
            if (zM5842l) {
                this.f11449t = true;
            }
            if (zM5842l) {
                if (this.f11453x || this.f11454y) {
                    long jUptimeMillis2 = SystemClock.uptimeMillis() + 300;
                    while (true) {
                        if ((!this.f11453x && !this.f11454y) || SystemClock.uptimeMillis() >= jUptimeMillis2) {
                            break;
                        }
                        Thread.sleep(5L);
                    }
                    Thread.sleep(50L);
                }
                return true;
            }
            Thread.sleep(30L);
        }
        this.f11432c.mo6510b("Target did not come to front; gesture injection skipped", new Object[0]);
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m5835d() {
        m5850t(false);
        this.f11445p = null;
        this.f11448s = null;
        this.f11449t = false;
        this.f11450u = -1L;
        this.f11451v = 0;
        View view = this.f11441l;
        if (view != null) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            ViewGroup viewGroup2 = this.f11442m;
            if (viewGroup2 != null) {
                viewGroup2.addView(view, this.f11443n, this.f11444o);
            }
        }
        this.f11441l = null;
        this.f11442m = null;
        this.f11444o = null;
    }

    /* JADX INFO: renamed from: e */
    public final void m5836e() {
        m5839h();
        this.f11430a.getWindow().getDecorView().removeOnAttachStateChangeListener(this.f11429U);
        this.f11422N = null;
        this.f11423O = null;
        this.f11424P = null;
        this.f11452w = false;
        this.f11410B = false;
        this.f11455z++;
        this.f11409A = false;
        m5851u(false);
        m5835d();
        m5846p();
        m5847q();
        LiveScrollWindow$attach$view$1 liveScrollWindow$attach$view$1 = this.f11436g;
        if (liveScrollWindow$attach$view$1 != null) {
            this.f11435f.removeViewImmediate(liveScrollWindow$attach$view$1);
        }
        this.f11436g = null;
        this.f11437h = null;
        this.f11438i = null;
    }

    /* JADX INFO: renamed from: f */
    public final void m5837f(Exception exc) {
        this.f11425Q = true;
        this.f11422N = null;
        MotionEvent motionEvent = this.f11428T;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.f11428T = null;
        this.f11432c.mo6510b(AbstractC10177l0.m19440f(exc, "Could not forward hover to host input pipeline: "), new Object[0]);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m5838g(MotionEvent motionEvent) {
        LiveScrollWindow$attach$view$1 liveScrollWindow$attach$view$1;
        if (!this.f11425Q) {
            View decorView = this.f11430a.getWindow().getDecorView();
            AbstractC6405j.m14277e(decorView, "getDecorView(...)");
            if (decorView.isAttachedToWindow() && (liveScrollWindow$attach$view$1 = this.f11436g) != null) {
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                int[] iArr = this.f11426R;
                liveScrollWindow$attach$view$1.getLocationOnScreen(iArr);
                int[] iArr2 = this.f11427S;
                decorView.getLocationOnScreen(iArr2);
                motionEventObtain.offsetLocation(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
                try {
                    Object objInvoke = this.f11422N;
                    Method method = this.f11423O;
                    if (objInvoke == null || method == null) {
                        Method method2 = this.f11424P;
                        if (method2 == null) {
                            method2 = View.class.getMethod("getViewRootImpl", null);
                            this.f11424P = method2;
                        }
                        objInvoke = method2.invoke(decorView, null);
                        if (objInvoke == null) {
                            motionEventObtain.recycle();
                            return false;
                        }
                        method = objInvoke.getClass().getMethod("dispatchInputEvent", InputEvent.class);
                        this.f11422N = objInvoke;
                        this.f11423O = method;
                    }
                    method.invoke(objInvoke, motionEventObtain);
                    if (motionEvent.getActionMasked() != 10) {
                        if (this.f11428T == null) {
                            this.f11428T = MotionEvent.obtain(motionEvent);
                        }
                        return true;
                    }
                    MotionEvent motionEvent2 = this.f11428T;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    this.f11428T = null;
                    return true;
                } catch (IllegalArgumentException e2) {
                    motionEventObtain.recycle();
                    m5837f(e2);
                } catch (ReflectiveOperationException e11) {
                    motionEventObtain.recycle();
                    m5837f(e11);
                } catch (SecurityException e12) {
                    motionEventObtain.recycle();
                    m5837f(e12);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final void m5839h() {
        MotionEvent motionEvent = this.f11428T;
        if (motionEvent == null) {
            return;
        }
        this.f11428T = null;
        try {
            motionEvent.setAction(10);
            m5838g(motionEvent);
        } finally {
            motionEvent.recycle();
        }
    }

    /* JADX INFO: renamed from: i */
    public final ActivityManager.RunningTaskInfo m5840i() {
        Object next;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        List<ActivityManager.RunningTaskInfo> runningTasks = this.f11433d.getRunningTasks(20);
        AbstractC6405j.m14277e(runningTasks, "getRunningTasks(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : runningTasks) {
            ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) obj;
            if (runningTaskInfo2.taskId != this.f11430a.getTaskId() && m5841k(runningTaskInfo2) && runningTaskInfo2.isVisible()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            runningTaskInfo = (ActivityManager.RunningTaskInfo) next;
            AbstractC6405j.m14275c(runningTaskInfo);
        } while (m5829j(runningTaskInfo));
        ActivityManager.RunningTaskInfo runningTaskInfo3 = (ActivityManager.RunningTaskInfo) next;
        return runningTaskInfo3 == null ? (ActivityManager.RunningTaskInfo) AbstractC7332o.m15722J(arrayList) : runningTaskInfo3;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m5841k(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Object objM20541a;
        try {
            Display display = this.f11430a.getDisplay();
            boolean z9 = false;
            if (display != null && TaskInfo.class.getField("displayId").getInt(runningTaskInfo) == display.getDisplayId()) {
                z9 = true;
            }
            objM20541a = Boolean.valueOf(z9);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Object obj = Boolean.FALSE;
        if (objM20541a instanceof C6864m) {
            objM20541a = obj;
        }
        return ((Boolean) objM20541a).booleanValue();
    }

    /* JADX INFO: renamed from: l */
    public final boolean m5842l(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            if (((ActivityManager.RunningTaskInfo) it.next()).taskId == this.f11447r) {
                break;
            }
            i11++;
        }
        if (i11 >= 0) {
            List listM15755q0 = AbstractC7332o.m15755q0(arrayList, i11);
            if (listM15755q0.isEmpty()) {
                return true;
            }
            Iterator it2 = listM15755q0.iterator();
            while (it2.hasNext()) {
                if (!m5829j((ActivityManager.RunningTaskInfo) it2.next())) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5843m() {
        return this.f11445p != null;
    }

    /* JADX INFO: renamed from: n */
    public final void m5844n(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ActivityManager.TaskDescription taskDescription;
        Object objM20541a;
        Integer num;
        Object objM20541a2;
        if (runningTaskInfo == null || (taskDescription = ((TaskInfo) runningTaskInfo).taskDescription) == null) {
            return;
        }
        try {
            Iterator it = AbstractC7333p.m15780j("getTopOpaqueSystemBarsAppearance", "getSystemBarsAppearance").iterator();
            do {
                objM20541a = null;
                if (!it.hasNext()) {
                    num = null;
                    break;
                }
                try {
                    Object objInvoke = taskDescription.getClass().getMethod((String) it.next(), null).invoke(taskDescription, null);
                    AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                    objM20541a2 = (Integer) objInvoke;
                } catch (Throwable th2) {
                    objM20541a2 = AbstractC11267qe.m20541a(th2);
                }
                if (objM20541a2 instanceof C6864m) {
                    objM20541a2 = null;
                }
                num = (Integer) objM20541a2;
            } while (num == null);
            if (num == null) {
                return;
            }
            int iIntValue = num.intValue();
            WindowInsetsController insetsController = this.f11430a.getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.setSystemBarsAppearance(iIntValue & 24, 24);
                objM20541a = Unit.f28134a;
            }
        } catch (Throwable th3) {
            objM20541a = AbstractC11267qe.m20541a(th3);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            this.f11432c.mo6510b(AbstractC0073a.m163o("Cannot match system bars appearance: ", thM14262a), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m5845o(C11449a c11449a, long j11) {
        LiveScrollWindow$setScrollIndicator$view$1 liveScrollWindow$setScrollIndicator$view$1;
        if (m5843m()) {
            return;
        }
        if (this.f11452w && (liveScrollWindow$setScrollIndicator$view$1 = this.f11437h) != null && liveScrollWindow$setScrollIndicator$view$1.getVisibility() == 0) {
            final View decorView = this.f11430a.getWindow().getDecorView();
            AbstractC6405j.m14277e(decorView, "getDecorView(...)");
            final C7271d c7271d = new C7271d(this, this.f11455z, decorView, c11449a, j11);
            ViewTreeObserverOnPreDrawListenerC3897n.m11314a(decorView, new Runnable() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow$onHostResumed$$inlined$doOnPreDraw$1
                @Override // java.lang.Runnable
                public final void run() {
                    c7271d.invoke();
                }
            });
            decorView.postDelayed(new RunnableC7272e(0, c7271d), 1500L);
            return;
        }
        if (this.f11410B) {
            return;
        }
        this.f11452w = false;
        m5855z();
        m5851u(false);
        m5846p();
    }

    /* JADX INFO: renamed from: p */
    public final void m5846p() {
        Object objM20541a;
        Object obj = this.f11446q;
        if (obj == null) {
            return;
        }
        try {
            m5830v(obj, true);
            this.f11446q = null;
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            this.f11432c.mo6510b(AbstractC0073a.m163o("Cannot restore translation task Recents trimming: ", thM14262a), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m5847q() {
        ViewTreeObserverOnPreDrawListenerC7275h viewTreeObserverOnPreDrawListenerC7275h = this.f11415G;
        if (viewTreeObserverOnPreDrawListenerC7275h != null) {
            this.f11430a.getWindow().getDecorView().getViewTreeObserver().removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC7275h);
        }
        this.f11415G = null;
        SurfaceControl surfaceControl = this.f11411C;
        if (surfaceControl == null) {
            return;
        }
        if (this.f11412D != null) {
            try {
                this.f11435f.unregisterSurfaceControlInputReceiver(surfaceControl);
            } catch (Throwable th2) {
                AbstractC11267qe.m20541a(th2);
            }
        }
        new SurfaceControl.Transaction().reparent(surfaceControl, null).apply();
        surfaceControl.release();
        this.f11411C = null;
        this.f11412D = null;
        this.f11413E = false;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m5848r(View view) {
        AttachedSurfaceControl rootSurfaceControl;
        SurfaceControl.Transaction transactionBuildReparentTransaction;
        SurfaceControl surfaceControl = this.f11411C;
        if (surfaceControl == null || (rootSurfaceControl = view.getRootSurfaceControl()) == null || (transactionBuildReparentTransaction = rootSurfaceControl.buildReparentTransaction(surfaceControl)) == null) {
            return false;
        }
        transactionBuildReparentTransaction.apply();
        this.f11414F = view == this.f11430a.getWindow().getDecorView();
        return true;
    }

    /* JADX INFO: renamed from: s */
    public final void m5849s() {
        if (this.f11445p == null) {
            return;
        }
        if (this.f11430a.isFinishing() || this.f11430a.isDestroyed()) {
            m5835d();
            return;
        }
        if (m5854y()) {
            m5835d();
            this.f11430a.finish();
            return;
        }
        boolean zM5842l = m5842l(m5831A());
        if (zM5842l) {
            this.f11449t = true;
        }
        if (zM5842l) {
            m5835d();
            this.f11452w = true;
            this.f11455z++;
            AbstractActivityC0464l0 abstractActivityC0464l0 = this.f11430a;
            Intent intent = new Intent(abstractActivityC0464l0, abstractActivityC0464l0.getClass());
            intent.addFlags(537329664);
            intent.putExtra("live_scroll_return", true);
            this.f11430a.startActivity(intent);
            return;
        }
        int i11 = this.f11451v;
        if (i11 < 20) {
            this.f11451v = i11 + 1;
            this.f11430a.getWindow().getDecorView().postDelayed(new RunnableC4750h(29, this), 300L);
        } else {
            this.f11432c.mo6510b("Target never became foreground; ending yield without restore", new Object[0]);
            m5835d();
            this.f11430a.finish();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m5850t(boolean z9) {
        LiveScrollWindow$attach$view$1 liveScrollWindow$attach$view$1 = this.f11436g;
        if (liveScrollWindow$attach$view$1 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = liveScrollWindow$attach$view$1.getLayoutParams();
        OnBackInvokedDispatcher onBackInvokedDispatcher = null;
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        C5944j c5944j = this.f11440k;
        if (z9) {
            if (this.f11439j == null) {
                OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = liveScrollWindow$attach$view$1.findOnBackInvokedDispatcher();
                if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
                    onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, c5944j);
                    onBackInvokedDispatcher = onBackInvokedDispatcherFindOnBackInvokedDispatcher;
                }
                this.f11439j = onBackInvokedDispatcher;
            }
            layoutParams2.flags &= -9;
        } else {
            OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f11439j;
            if (onBackInvokedDispatcher2 != null) {
                onBackInvokedDispatcher2.unregisterOnBackInvokedCallback(c5944j);
            }
            this.f11439j = null;
            layoutParams2.flags |= 8;
        }
        this.f11435f.updateViewLayout(liveScrollWindow$attach$view$1, layoutParams2);
    }

    /* JADX INFO: renamed from: u */
    public final void m5851u(boolean z9) {
        LiveScrollWindow$setScrollIndicator$view$1 liveScrollWindow$setScrollIndicator$view$1 = this.f11437h;
        if (liveScrollWindow$setScrollIndicator$view$1 == null) {
            return;
        }
        if ((liveScrollWindow$setScrollIndicator$view$1.getVisibility() == 0) == z9) {
            return;
        }
        C11450b c11450b = this.f11438i;
        if (c11450b != null) {
            c11450b.invoke(Boolean.valueOf(z9));
        }
        liveScrollWindow$setScrollIndicator$view$1.setVisibility(z9 ? 0 : 8);
    }

    /* JADX INFO: renamed from: w */
    public final void m5852w(boolean z9) {
        SurfaceControl surfaceControl = this.f11411C;
        if (surfaceControl == null) {
            return;
        }
        LiveScrollWindow$attach$view$1 liveScrollWindow$attach$view$1 = this.f11436g;
        new SurfaceControl.Transaction().setCrop(surfaceControl, (!z9 || liveScrollWindow$attach$view$1 == null) ? new Rect(0, 0, 1, 1) : new Rect(0, 0, liveScrollWindow$attach$view$1.getWidth(), liveScrollWindow$attach$view$1.getHeight())).apply();
    }

    /* JADX INFO: renamed from: x */
    public final void m5853x(boolean z9) {
        if (!z9) {
            m5839h();
        }
        LiveScrollWindow$attach$view$1 liveScrollWindow$attach$view$1 = this.f11436g;
        if (liveScrollWindow$attach$view$1 != null) {
            liveScrollWindow$attach$view$1.setVisibility(z9 ? 0 : 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX INFO: renamed from: y */
    public final boolean m5854y() {
        Object next;
        boolean z9;
        if (m5843m() && this.f11447r >= 0 && this.f11449t) {
            ArrayList arrayListM5831A = m5831A();
            Iterator it = arrayListM5831A.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ActivityManager.RunningTaskInfo) next).taskId != this.f11447r);
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) next;
            ComponentName componentName = this.f11448s;
            if (componentName == null) {
                z9 = false;
            } else {
                if ((runningTaskInfo != null ? runningTaskInfo.topActivity : null) == null || AbstractC6405j.m14274b(runningTaskInfo.topActivity, componentName)) {
                    z9 = false;
                } else {
                    z9 = true;
                }
            }
            if (m5842l(arrayListM5831A) && !z9) {
                this.f11449t = true;
                this.f11450u = -1L;
                return false;
            }
            if (this.f11450u < 0) {
                this.f11450u = SystemClock.uptimeMillis();
            }
            if (SystemClock.uptimeMillis() - this.f11450u >= 800) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public final void m5855z() {
        LiveScrollWindow$attach$view$1 liveScrollWindow$attach$view$1;
        if (this.f11421M || this.f11413E || (liveScrollWindow$attach$view$1 = this.f11436g) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = liveScrollWindow$attach$view$1.getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        boolean z9 = this.f11419K && (m5843m() || this.f11452w);
        int i11 = z9 ? layoutParams2.flags & (-17) : layoutParams2.flags | 16;
        if (layoutParams2.flags != i11) {
            layoutParams2.flags = i11;
            this.f11435f.updateViewLayout(liveScrollWindow$attach$view$1, layoutParams2);
            this.f11432c.mo6511c(AbstractC0073a.m164p("Live scroll overlay touchable=", z9), new Object[0]);
        }
    }
}
