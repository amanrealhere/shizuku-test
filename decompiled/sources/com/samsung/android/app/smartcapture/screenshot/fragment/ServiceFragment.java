package com.samsung.android.app.smartcapture.screenshot.fragment;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.setting.GlobalScreenshotParams;
import com.samsung.android.app.smartcapture.screenshot.ScreenshotUiService;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureBaseServiceFragment;
import java.util.ArrayList;
import p503vj.RunnableC10761a;

/* JADX INFO: loaded from: classes.dex */
public abstract class ServiceFragment {

    /* JADX INFO: renamed from: h */
    public static int f14892h;

    /* JADX INFO: renamed from: a */
    public final Context f14893a;

    /* JADX INFO: renamed from: b */
    public FragmentDecorView f14894b;

    /* JADX INFO: renamed from: c */
    public ServiceFragmentManager f14895c;

    /* JADX INFO: renamed from: d */
    public final int f14896d;

    /* JADX INFO: renamed from: e */
    public State f14897e = State.INACTIVE;

    /* JADX INFO: renamed from: f */
    public boolean f14898f = false;

    /* JADX INFO: renamed from: g */
    public final Intent f14899g;

    public static class FragmentDecorView extends FrameLayout {

        /* JADX INFO: renamed from: a */
        public ScrollCaptureBaseServiceFragment f14900a;

        /* JADX INFO: renamed from: b */
        public boolean f14901b;

        @Override // android.view.ViewGroup, android.view.View
        public final void onAttachedToWindow() {
            super.onAttachedToWindow();
            this.f14901b = false;
        }

        @Override // android.view.View
        public final void onConfigurationChanged(Configuration configuration) {
            super.onConfigurationChanged(configuration);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            this.f14901b = true;
            ScrollCaptureBaseServiceFragment scrollCaptureBaseServiceFragment = this.f14900a;
            if (scrollCaptureBaseServiceFragment != null) {
                Log.m6501a("ServiceFragment", "onDetachedFromWindow : UI was detached from the window");
                if (scrollCaptureBaseServiceFragment.f14897e == State.DESTROYING && scrollCaptureBaseServiceFragment.m7365a()) {
                    scrollCaptureBaseServiceFragment.m7369g();
                }
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        private static final /* synthetic */ State[] $VALUES;
        public static final State ACTIVE;
        public static final State DESTROYED;
        public static final State DESTROYING;
        public static final State INACTIVE;

        static {
            State state = new State("INACTIVE", 0);
            INACTIVE = state;
            State state2 = new State("ACTIVE", 1);
            ACTIVE = state2;
            State state3 = new State("DESTROYING", 2);
            DESTROYING = state3;
            State state4 = new State("DESTROYED", 3);
            DESTROYED = state4;
            $VALUES = new State[]{state, state2, state3, state4};
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public ServiceFragment(Context context, Intent intent) {
        this.f14896d = 0;
        this.f14893a = context;
        GlobalScreenshotParams globalScreenshotParamsM6680a = GlobalScreenshotParams.m6680a(intent.getBundleExtra("globalScreenshotParams"));
        if (globalScreenshotParamsM6680a != null) {
            boolean zM6685f = globalScreenshotParamsM6680a.m6685f();
            Log.m6501a("ServiceFragment", "mIsUiDisplayedInDesktop : " + zM6685f);
            if (DexUtils.m6358g(context, zM6685f)) {
                int i11 = globalScreenshotParamsM6680a.f13389c;
                Context contextM6322k = DeviceUtils.m6322k(context, i11);
                Display displayM6353b = DexUtils.m6353b(contextM6322k, i11);
                this.f14893a = displayM6353b != null ? contextM6322k.createDisplayContext(displayM6353b) : contextM6322k;
            } else {
                this.f14893a = DeviceUtils.m6322k(context, 0);
            }
        }
        this.f14899g = intent;
        int i12 = f14892h;
        this.f14896d = i12;
        f14892h = i12 + 1;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7365a() {
        if (this.f14897e != State.DESTROYING) {
            return false;
        }
        FragmentDecorView fragmentDecorView = this.f14894b;
        return fragmentDecorView == null || fragmentDecorView.f14901b;
    }

    /* JADX INFO: renamed from: b */
    public abstract WindowManager.LayoutParams mo7343b();

    /* JADX INFO: renamed from: c */
    public final boolean m7366c() {
        return this.f14897e == State.ACTIVE;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo7344d();

    /* JADX INFO: renamed from: e */
    public final void m7367e(final View view, String str) {
        if (this.f14894b != null) {
            Log.m6502b("ServiceFragment", "registerUi : Decor view is already exists");
            return;
        }
        Context context = this.f14893a;
        final FragmentDecorView fragmentDecorView = new FragmentDecorView(context);
        fragmentDecorView.f14901b = true;
        final ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        fragmentDecorView.f14900a = (ScrollCaptureBaseServiceFragment) this;
        fragmentDecorView.setBackgroundColor(context.getColor(R.color.transparent));
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParamsMo7343b = mo7343b();
        layoutParamsMo7343b.layoutInDisplayCutoutMode = 2;
        layoutParamsMo7343b.setTitle(str);
        windowManager.addView(fragmentDecorView, layoutParamsMo7343b);
        fragmentDecorView.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenshot.fragment.a
            @Override // java.lang.Runnable
            public final void run() {
                fragmentDecorView.addView(view, layoutParams);
            }
        });
        this.f14894b = fragmentDecorView;
    }

    /* JADX INFO: renamed from: f */
    public final void m7368f() {
        Log.m6504d("ServiceFragment", "stopFragment");
        State state = this.f14897e;
        State state2 = State.DESTROYING;
        if (state == state2 || state == State.DESTROYED) {
            Log.m6502b("ServiceFragment", "stopFragment : stopFragment is already requested");
            return;
        }
        this.f14897e = state2;
        mo7344d();
        FragmentDecorView fragmentDecorView = this.f14894b;
        if (fragmentDecorView != null) {
            fragmentDecorView.post(new RunnableC10761a(this, 0));
        } else {
            m7369g();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7369g() {
        Log.m6504d("ServiceFragment", "unloadFragment");
        if (!m7365a()) {
            Log.m6502b("ServiceFragment", "unloadFragment : canBeUnloadImmediately() returns false");
        }
        FragmentDecorView fragmentDecorView = this.f14894b;
        if (fragmentDecorView != null && !fragmentDecorView.f14901b) {
            Log.m6502b("ServiceFragment", "unloadFragment : DecorView is not unregistered");
        }
        ServiceFragmentManager serviceFragmentManager = this.f14895c;
        ArrayList arrayList = serviceFragmentManager.f14909a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((ServiceFragmentManager.FragmentItem) arrayList.get(size)).f14911a.equals(this)) {
                arrayList.remove(size);
                ScreenshotUiService screenshotUiService = serviceFragmentManager.f14910b;
                if (screenshotUiService != null) {
                    Log.m6504d("ScreenshotUiService", "onFragmentDestroyed : Fragment destoryed. id=" + this.f14896d);
                    screenshotUiService.m7328c();
                }
            }
        }
        this.f14897e = State.DESTROYED;
    }

    /* JADX INFO: renamed from: h */
    public final void m7370h() {
        FragmentDecorView fragmentDecorView = this.f14894b;
        if (fragmentDecorView == null) {
            Log.m6502b("ServiceFragment", "unregisterUi : UI is not registered");
        } else {
            fragmentDecorView.post(new RunnableC10761a(this, 1));
        }
    }
}
