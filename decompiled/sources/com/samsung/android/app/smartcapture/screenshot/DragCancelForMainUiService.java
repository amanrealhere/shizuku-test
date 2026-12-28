package com.samsung.android.app.smartcapture.screenshot;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.UserHandle;
import android.view.Display;
import android.view.DragEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.samsung.android.app.SemUiSupportService;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ViewOnDragListenerC2158f;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.device.ExternalScreenReflectionUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.WindowManagerUtils;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.view.SemWindowManager;
import com.samsung.android.view.animation.SineOut60;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mh.RunnableC7272e;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0921r1;
import p203hy.AbstractC5528m;
import p203hy.C5518c;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11960z6;
import p566xx.AbstractC12165o;
import ru.EnumC9174a;
import su.AbstractC9531e;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/DragCancelForMainUiService;", "Lcom/samsung/android/app/SemUiSupportService;", "<init>", "()V", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DragCancelForMainUiService extends SemUiSupportService {

    /* JADX INFO: renamed from: M */
    public static final /* synthetic */ int f14680M = 0;

    /* JADX INFO: renamed from: H */
    public final DragCancelForMainUiService$broadcastReceiver$1 f14681H;

    /* JADX INFO: renamed from: L */
    public final ViewOnDragListenerC2158f f14682L;

    /* JADX INFO: renamed from: a */
    public Context f14683a;

    /* JADX INFO: renamed from: b */
    public WindowManager f14684b;

    /* JADX INFO: renamed from: c */
    public View f14685c;

    /* JADX INFO: renamed from: d */
    public final C5518c f14686d;

    /* JADX INFO: renamed from: e */
    public boolean f14687e;

    /* JADX INFO: renamed from: f */
    public boolean f14688f;

    /* JADX INFO: renamed from: s */
    public final PathInterpolator f14689s;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/DragCancelForMainUiService$Companion;", "", "<init>", "()V", "TAG", "", "CANCEL_WINDOW_TITLE", "DRAG_START_WAIT", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.DragCancelForMainUiService$onStartCommand$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.DragCancelForMainUiService$onStartCommand$1", m18691f = "DragCancelForMainUiService.kt", m18692l = {159}, m18693m = "invokeSuspend", m18694v = 1)
    final class C24711 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public int f14691e;

        public C24711(Continuation continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return DragCancelForMainUiService.this.new C24711(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C24711) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f14691e;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                this.f14691e = 1;
                if (AbstractC0878d0.m2373o(150L, this) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            DragCancelForMainUiService dragCancelForMainUiService = DragCancelForMainUiService.this;
            if (dragCancelForMainUiService.f14688f) {
                AbstractC9531e.m18695a(Log.m6504d("DragCancelForMainUiService", "Drag started successfully"));
            } else {
                Log.m6504d("DragCancelForMainUiService", "Drag not started, stop service");
                dragCancelForMainUiService.m7278c(false);
            }
            return Unit.f28134a;
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.samsung.android.app.smartcapture.screenshot.DragCancelForMainUiService$broadcastReceiver$1] */
    public DragCancelForMainUiService() {
        C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
        C6237f c6237f = AbstractC0899k0.f3948a;
        this.f14686d = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(AbstractC5528m.f25392a, c0921r1M2363e));
        this.f14689s = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);
        this.f14681H = new BroadcastReceiver() { // from class: com.samsung.android.app.smartcapture.screenshot.DragCancelForMainUiService$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                AbstractC6405j.m14278f(context, "context");
                AbstractC6405j.m14278f(intent, "intent");
                Log.m6504d("DragCancelForMainUiService", "onReceive : action = " + intent.getAction());
                if ("com.samsung.android.action.ENTER_CONTENTS_TO_WINDOW".equals(intent.getAction())) {
                    int i11 = DragCancelForMainUiService.f14680M;
                    this.f14690a.m7278c(false);
                }
            }
        };
        this.f14682L = new ViewOnDragListenerC2158f(6, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m7276a(DragCancelForMainUiService dragCancelForMainUiService) {
        dragCancelForMainUiService.stopSelf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static boolean m7277b(DragCancelForMainUiService dragCancelForMainUiService, DragEvent dragEvent) {
        AbstractC6405j.m14278f(dragEvent, "dragEvent");
        Log.m6504d("DragCancelForMainUiService", "onDrag, action : " + dragEvent.getAction());
        switch (dragEvent.getAction()) {
            case 1:
                Log.m6504d("DragCancelForMainUiService", "drag start, dragEvent.getClipDescription() : " + dragEvent.getClipDescription());
                dragCancelForMainUiService.f14688f = true;
                return dragEvent.getClipDescription().hasMimeType("image/jpeg");
            case 3:
                dragCancelForMainUiService.f14687e = true;
                dragCancelForMainUiService.f14688f = false;
                HashMap map = SamsungAnalyticsUtils.f13370a;
                SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3407", "Cancel");
            case 2:
                return true;
            case 4:
                Log.m6504d("DragCancelForMainUiService", "drag end, dragEvent.getResult() : " + dragEvent.getResult());
                if (!dragEvent.getResult()) {
                    new ToastManager(dragCancelForMainUiService).m7352a(dragCancelForMainUiService.getResources().getDimensionPixelSize(R.dimen.toast_margin_bottom), dragCancelForMainUiService.getResources().getString(R.string.drop_not_possible));
                    HashMap map2 = SamsungAnalyticsUtils.f13370a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3407", "Fail");
                } else if (!dragCancelForMainUiService.f14687e) {
                    HashMap map3 = SamsungAnalyticsUtils.f13370a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3407", "Success");
                }
                dragCancelForMainUiService.f14688f = false;
                dragCancelForMainUiService.m7278c(false);
                return true;
            case 5:
                dragCancelForMainUiService.m7279d(true);
                return true;
            case 6:
                dragCancelForMainUiService.m7279d(false);
                return true;
            default:
                dragCancelForMainUiService.f14688f = false;
                return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7278c(boolean z9) {
        RunnableC7272e runnableC7272e;
        float f11;
        float f12 = 0.95f;
        if (z9) {
            View view = this.f14685c;
            if (view == null) {
                AbstractC6405j.m14283k("cancelViewContainer");
                throw null;
            }
            view.setScaleX(0.95f);
            view.setScaleY(0.95f);
            view.setAlpha(0.95f);
            view.animate().cancel();
            View view2 = this.f14685c;
            if (view2 == null) {
                AbstractC6405j.m14283k("cancelViewContainer");
                throw null;
            }
            TextView textView = (TextView) view2.findViewById(R.id.cancel_text);
            Context context = this.f14683a;
            if (context == null) {
                AbstractC6405j.m14283k("displayContext");
                throw null;
            }
            float f13 = context.getResources().getConfiguration().fontScale;
            Context context2 = this.f14683a;
            if (context2 == null) {
                AbstractC6405j.m14283k("displayContext");
                throw null;
            }
            float dimensionPixelOffset = context2.getResources().getDimensionPixelOffset(R.dimen.remove_button_text_size);
            if (f13 > 1.3f) {
                textView.setTextSize(0, (dimensionPixelOffset / f13) * 1.3f);
            } else {
                textView.setTextSize(0, dimensionPixelOffset);
            }
            f12 = 1.0f;
            f11 = 1.0f;
            runnableC7272e = null;
        } else {
            runnableC7272e = new RunnableC7272e(20, this);
            f11 = 0.0f;
        }
        View view3 = this.f14685c;
        if (view3 == null) {
            AbstractC6405j.m14283k("cancelViewContainer");
            throw null;
        }
        view3.animate().cancel();
        View view4 = this.f14685c;
        if (view4 != null) {
            view4.animate().scaleX(f12).scaleY(f12).alpha(f11).setDuration(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular).setStartDelay(0L).setInterpolator(this.f14689s).withEndAction(runnableC7272e).withLayer().start();
        } else {
            AbstractC6405j.m14283k("cancelViewContainer");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WindowManager.LayoutParams createLayoutParams() {
        WindowManager.LayoutParams layoutParamsCreateLayoutParams = super.createLayoutParams();
        layoutParamsCreateLayoutParams.x = 0;
        layoutParamsCreateLayoutParams.y = StatusBarUtils.m6748a(this);
        layoutParamsCreateLayoutParams.width = -2;
        layoutParamsCreateLayoutParams.height = -2;
        layoutParamsCreateLayoutParams.flags |= 8;
        layoutParamsCreateLayoutParams.gravity = 49;
        layoutParamsCreateLayoutParams.setTitle("CancelContainer" + UserHandle.semGetMyUserId());
        return layoutParamsCreateLayoutParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final void m7279d(boolean z9) {
        float f11;
        SineOut60 sineOut60 = new SineOut60();
        View view = this.f14685c;
        if (view == null) {
            AbstractC6405j.m14283k("cancelViewContainer");
            throw null;
        }
        View viewFindViewById = view.findViewById(R.id.cancel_box_container);
        TextView textView = (TextView) viewFindViewById.findViewById(R.id.cancel_text);
        ImageView imageView = (ImageView) viewFindViewById.findViewById(R.id.remove_icon);
        float f12 = 1.0f;
        if (z9) {
            int color = getColor(R.color.remove_text_color);
            textView.setTextColor(color);
            imageView.setColorFilter(color);
            viewFindViewById.setBackgroundResource(R.drawable.trashbox_background_focus);
            View view2 = this.f14685c;
            if (view2 == null) {
                AbstractC6405j.m14283k("cancelViewContainer");
                throw null;
            }
            view2.setAlpha(1.0f);
            View view3 = this.f14685c;
            if (view3 == null) {
                AbstractC6405j.m14283k("cancelViewContainer");
                throw null;
            }
            view3.setVisibility(0);
            f12 = 1.15f;
            f11 = 0.8f;
        } else {
            int color2 = getColor(R.color.remove_text_color);
            textView.setTextColor(color2);
            imageView.setColorFilter(color2);
            viewFindViewById.setBackgroundResource(R.drawable.remove_background_normal);
            f11 = 1.0f;
        }
        View view4 = this.f14685c;
        if (view4 == null) {
            AbstractC6405j.m14283k("cancelViewContainer");
            throw null;
        }
        view4.animate().cancel();
        View view5 = this.f14685c;
        if (view5 != null) {
            view5.animate().scaleX(f12).scaleY(f12).alpha(f11).setInterpolator(sineOut60).setDuration(200).withLayer().start();
        } else {
            AbstractC6405j.m14283k("cancelViewContainer");
            throw null;
        }
    }

    public final boolean dispatchTouchEvent(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        return super.dispatchTouchEvent(event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onCreate() {
        super.onCreate();
        Context baseContext = getBaseContext();
        AbstractC6405j.m14277e(baseContext, "getBaseContext(...)");
        this.f14683a = baseContext;
        registerReceiver(this.f14681H, new IntentFilter("com.samsung.android.action.ENTER_CONTENTS_TO_WINDOW"), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onDestroy() {
        View view = this.f14685c;
        if (view == null) {
            AbstractC6405j.m14283k("cancelViewContainer");
            throw null;
        }
        view.setOnDragListener(null);
        WindowManager windowManager = this.f14684b;
        if (windowManager == null) {
            AbstractC6405j.m14283k("windowManager");
            throw null;
        }
        View view2 = this.f14685c;
        if (view2 == null) {
            AbstractC6405j.m14283k("cancelViewContainer");
            throw null;
        }
        windowManager.removeView(view2);
        try {
            unregisterReceiver(this.f14681H);
        } catch (IllegalArgumentException e2) {
            Log.m6502b("DragCancelForMainUiService", e2.toString());
        }
        AbstractC0878d0.m2368j(this.f14686d, null);
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:47:0x0105  */
    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:51:0x010d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111  */
    /* JADX WARN: Multi-variable type inference failed */
    public final int onStartCommand(Intent intent, int i11, int i12) {
        WindowManager windowManager;
        Context context;
        View viewInflate;
        WindowManager windowManager2;
        View view;
        View view2;
        AbstractC6405j.m14278f(intent, "intent");
        List<SemWindowManager.VisibleWindowInfo> listM6766b = WindowManagerUtils.m6766b();
        if (listM6766b != null) {
            for (SemWindowManager.VisibleWindowInfo visibleWindowInfo : listM6766b) {
                String name = visibleWindowInfo.name;
                AbstractC6405j.m14277e(name, "name");
                if (AbstractC12165o.m21672s(name, "CancelContainer", false) && AbstractC6405j.m14274b(visibleWindowInfo.packageName, getPackageName())) {
                    Log.m6504d("DragCancelForMainUiService", "Cancel window active: " + visibleWindowInfo.name);
                    Log.m6504d("DragCancelForMainUiService", "Cancel window already exists.");
                    return 2;
                }
            }
        }
        if (!intent.getBooleanExtra("isUiDisplayedInDex", false)) {
            Window window = getWindow();
            if (window != null && (windowManager = window.getWindowManager()) != null) {
                this.f14684b = windowManager;
                context = this.f14683a;
                if (context != null) {
                    AbstractC6405j.m14283k("displayContext");
                    throw null;
                }
                viewInflate = LayoutInflater.from(context).inflate(R.layout.drag_cancel_layout, (ViewGroup) null);
                AbstractC6405j.m14277e(viewInflate, "inflate(...)");
                this.f14685c = viewInflate;
                windowManager2 = this.f14684b;
                if (windowManager2 != null) {
                    AbstractC6405j.m14283k("windowManager");
                    throw null;
                }
                windowManager2.addView(viewInflate, getWindowAttributes());
                view = this.f14685c;
                if (view != null) {
                    AbstractC6405j.m14283k("cancelViewContainer");
                    throw null;
                }
                view.setOnDragListener(this.f14682L);
                view2 = this.f14685c;
                if (view2 != null) {
                    AbstractC6405j.m14283k("cancelViewContainer");
                    throw null;
                }
                view2.requestPointerCapture();
                m7278c(true);
                AbstractC0878d0.m2345C(this.f14686d, null, null, new C24711(null), 3);
                return 2;
            }
            return 2;
        }
        Display displayM6353b = DexUtils.m6353b(getContext(), -1);
        if (displayM6353b != null) {
            Context context2 = this.f14683a;
            if (context2 == null) {
                AbstractC6405j.m14283k("displayContext");
                throw null;
            }
            Context contextCreateDisplayContext = context2.createDisplayContext(displayM6353b);
            AbstractC6405j.m14277e(contextCreateDisplayContext, "createDisplayContext(...)");
            this.f14683a = contextCreateDisplayContext;
            Object systemService = contextCreateDisplayContext.getSystemService("window");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            this.f14684b = (WindowManager) systemService;
            Context context3 = this.f14683a;
            if (context3 == null) {
                AbstractC6405j.m14283k("displayContext");
                throw null;
            }
            ExternalScreenReflectionUtils.m6369e(this, "mContext", context3);
            ExternalScreenReflectionUtils.m6369e(this, "mWindowAttributes", createLayoutParams());
            WindowManager windowManager3 = this.f14684b;
            if (windowManager3 == null) {
                AbstractC6405j.m14283k("windowManager");
                throw null;
            }
            ExternalScreenReflectionUtils.m6369e(this, "mWindowManager", windowManager3);
            context = this.f14683a;
            if (context != null) {
                AbstractC6405j.m14283k("displayContext");
                throw null;
            }
            viewInflate = LayoutInflater.from(context).inflate(R.layout.drag_cancel_layout, (ViewGroup) null);
            AbstractC6405j.m14277e(viewInflate, "inflate(...)");
            this.f14685c = viewInflate;
            windowManager2 = this.f14684b;
            if (windowManager2 != null) {
                AbstractC6405j.m14283k("windowManager");
                throw null;
            }
            windowManager2.addView(viewInflate, getWindowAttributes());
            view = this.f14685c;
            if (view != null) {
                AbstractC6405j.m14283k("cancelViewContainer");
                throw null;
            }
            view.setOnDragListener(this.f14682L);
            view2 = this.f14685c;
            if (view2 != null) {
                AbstractC6405j.m14283k("cancelViewContainer");
                throw null;
            }
            view2.requestPointerCapture();
            m7278c(true);
            AbstractC0878d0.m2345C(this.f14686d, null, null, new C24711(null), 3);
            return 2;
        }
        return 2;
    }
}
