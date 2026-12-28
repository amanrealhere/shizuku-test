package p039c;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C0509x0;
import androidx.lifecycle.AbstractC0556p0;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0525c1;
import androidx.lifecycle.C0534f1;
import androidx.lifecycle.C0562s0;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0555p;
import androidx.lifecycle.FragmentC0560r0;
import androidx.lifecycle.InterfaceC0528d1;
import androidx.lifecycle.InterfaceC0537g1;
import androidx.lifecycle.InterfaceC0543j;
import androidx.lifecycle.LifecycleOwner;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import lu.C6866o;
import p004a3.C0076d;
import p044c4.InterfaceC1530a;
import p083d4.AbstractC3898n0;
import p083d4.InterfaceC3873f;
import p083d4.InterfaceC3876g;
import p085d6.C3936b;
import p085d6.C3939e;
import p085d6.C3940f;
import p085d6.InterfaceC3941g;
import p107e.C4091a;
import p107e.InterfaceC4092b;
import p133f.AbstractC4446c;
import p133f.InterfaceC4445b;
import p133f.InterfaceC4452i;
import p162g.AbstractC4939b;
import p232j3.C6026c;
import p232j3.C6034k;
import p232j3.InterfaceC6032i;
import p232j3.InterfaceC6033j;
import p257k3.InterfaceC6319c;
import p257k3.InterfaceC6320d;
import p258k6.AbstractC6327a;
import p474u9.AbstractC10266t6;
import p474u9.AbstractC10269u;
import p522w9.AbstractC11001cd;
import p522w9.AbstractC11248pe;
import p541x4.AbstractC11612b;
import p541x4.C11613c;

/* JADX INFO: renamed from: c.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC1250l extends Activity implements InterfaceC0537g1, InterfaceC0543j, InterfaceC3941g, InterfaceC1238b0, InterfaceC4452i, InterfaceC6319c, InterfaceC6320d, InterfaceC6032i, InterfaceC6033j, InterfaceC3876g, LifecycleOwner, InterfaceC3873f {

    /* JADX INFO: renamed from: l2 */
    public static final /* synthetic */ int f5204l2 = 0;

    /* JADX INFO: renamed from: H */
    public final AtomicInteger f5205H;

    /* JADX INFO: renamed from: L */
    public final C1248j f5206L;

    /* JADX INFO: renamed from: M */
    public final CopyOnWriteArrayList f5207M;

    /* JADX INFO: renamed from: Q */
    public final CopyOnWriteArrayList f5208Q;

    /* JADX INFO: renamed from: V1 */
    public final CopyOnWriteArrayList f5209V1;

    /* JADX INFO: renamed from: X */
    public final CopyOnWriteArrayList f5210X;

    /* JADX INFO: renamed from: Y */
    public final CopyOnWriteArrayList f5211Y;

    /* JADX INFO: renamed from: Z */
    public final CopyOnWriteArrayList f5212Z;

    /* JADX INFO: renamed from: a */
    public final C0573y f5213a = new C0573y(this);

    /* JADX INFO: renamed from: b */
    public final C4091a f5214b;

    /* JADX INFO: renamed from: c */
    public final C0076d f5215c;

    /* JADX INFO: renamed from: d */
    public final C3940f f5216d;

    /* JADX INFO: renamed from: e */
    public C0534f1 f5217e;

    /* JADX INFO: renamed from: f */
    public final ViewTreeObserverOnDrawListenerC1246h f5218f;

    /* JADX INFO: renamed from: h2 */
    public boolean f5219h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f5220i2;

    /* JADX INFO: renamed from: j2 */
    public final C6866o f5221j2;

    /* JADX INFO: renamed from: k2 */
    public final C6866o f5222k2;

    /* JADX INFO: renamed from: s */
    public final C6866o f5223s;

    public AbstractActivityC1250l() {
        C4091a c4091a = new C4091a();
        c4091a.f20988a = new CopyOnWriteArraySet();
        this.f5214b = c4091a;
        this.f5215c = new C0076d(new RunnableC1239c(this, 0));
        C3940f c3940f = new C3940f(this);
        this.f5216d = c3940f;
        this.f5218f = new ViewTreeObserverOnDrawListenerC1246h(this);
        this.f5223s = AbstractC11248pe.m20529b(new C1249k(this, 2));
        this.f5205H = new AtomicInteger();
        this.f5206L = new C1248j(this);
        this.f5207M = new CopyOnWriteArrayList();
        this.f5208Q = new CopyOnWriteArrayList();
        this.f5210X = new CopyOnWriteArrayList();
        this.f5211Y = new CopyOnWriteArrayList();
        this.f5212Z = new CopyOnWriteArrayList();
        this.f5209V1 = new CopyOnWriteArrayList();
        C0573y c0573y = this.f5213a;
        if (c0573y == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        c0573y.mo1512a(new C1241d(0, this));
        this.f5213a.mo1512a(new C1241d(1, this));
        this.f5213a.mo1512a(new C3936b(3, this));
        c3940f.m11374a();
        AbstractC0568v0.m1519d(this);
        c3940f.f20548b.m11372c("android:support:activity-result", new C0562s0(1, this));
        m2979q(new InterfaceC4092b() { // from class: c.e
            @Override // p107e.InterfaceC4092b
            /* JADX INFO: renamed from: a */
            public final void mo1338a(AbstractActivityC1250l it) {
                AbstractC6405j.m14278f(it, "it");
                AbstractActivityC1250l abstractActivityC1250l = this.f5182a;
                Bundle bundleM11370a = abstractActivityC1250l.f5216d.f20548b.m11370a("android:support:activity-result");
                if (bundleM11370a != null) {
                    C1248j c1248j = abstractActivityC1250l.f5206L;
                    LinkedHashMap linkedHashMap = c1248j.f5195b;
                    LinkedHashMap linkedHashMap2 = c1248j.f5194a;
                    Bundle bundle = c1248j.f5200g;
                    ArrayList<Integer> integerArrayList = bundleM11370a.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleM11370a.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList == null || integerArrayList == null) {
                        return;
                    }
                    ArrayList<String> stringArrayList2 = bundleM11370a.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                    if (stringArrayList2 != null) {
                        c1248j.f5197d.addAll(stringArrayList2);
                    }
                    Bundle bundle2 = bundleM11370a.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                    if (bundle2 != null) {
                        bundle.putAll(bundle2);
                    }
                    int size = stringArrayList.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        String str = stringArrayList.get(i11);
                        if (linkedHashMap.containsKey(str)) {
                            Integer num = (Integer) linkedHashMap.remove(str);
                            if (!bundle.containsKey(str)) {
                                AbstractC6419x.m14298c(linkedHashMap2).remove(num);
                            }
                        }
                        Integer num2 = integerArrayList.get(i11);
                        AbstractC6405j.m14277e(num2, "rcs[i]");
                        int iIntValue = num2.intValue();
                        String str2 = stringArrayList.get(i11);
                        AbstractC6405j.m14277e(str2, "keys[i]");
                        String str3 = str2;
                        linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                        c1248j.f5195b.put(str3, Integer.valueOf(iIntValue));
                    }
                }
            }
        });
        this.f5221j2 = AbstractC11248pe.m20529b(new C1249k(this, 0));
        this.f5222k2 = AbstractC11248pe.m20529b(new C1249k(this, 3));
    }

    @Override // p257k3.InterfaceC6320d
    /* JADX INFO: renamed from: a */
    public final void mo1347a(InterfaceC1530a listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.f5208Q.remove(listener);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m2981s();
        View decorView = getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView, "window.decorView");
        this.f5218f.m2970a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // p257k3.InterfaceC6319c
    /* JADX INFO: renamed from: b */
    public final void mo1348b(InterfaceC1530a listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.f5207M.add(listener);
    }

    @Override // p133f.InterfaceC4452i
    /* JADX INFO: renamed from: c */
    public final C1248j mo1349c() {
        return this.f5206L;
    }

    @Override // p232j3.InterfaceC6032i
    /* JADX INFO: renamed from: d */
    public final void mo1350d(InterfaceC1530a listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.f5211Y.remove(listener);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        AbstractC6405j.m14278f(event, "event");
        AbstractC6405j.m14277e(getWindow().getDecorView(), "getDecorView(...)");
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        return mo2978g(event);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent event) {
        AbstractC6405j.m14278f(event, "event");
        AbstractC6405j.m14277e(getWindow().getDecorView(), "getDecorView(...)");
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        return super.dispatchKeyShortcutEvent(event);
    }

    @Override // p083d4.InterfaceC3876g
    /* JADX INFO: renamed from: f */
    public final void mo715f(C0509x0 provider) {
        AbstractC6405j.m14278f(provider, "provider");
        C0076d c0076d = this.f5215c;
        ((CopyOnWriteArrayList) c0076d.f179c).add(provider);
        ((Runnable) c0076d.f178b).run();
    }

    @Override // p083d4.InterfaceC3873f
    /* JADX INFO: renamed from: g */
    public final boolean mo2978g(KeyEvent event) {
        AbstractC6405j.m14278f(event, "event");
        return super.dispatchKeyEvent(event);
    }

    @Override // androidx.lifecycle.InterfaceC0543j
    public final AbstractC11612b getDefaultViewModelCreationExtras() {
        C11613c c11613c = new C11613c(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = c11613c.f44981a;
        if (application != null) {
            Application application2 = getApplication();
            AbstractC6405j.m14277e(application2, "application");
            linkedHashMap.put(C0525c1.f2125d, application2);
        }
        linkedHashMap.put(AbstractC0568v0.f2205a, this);
        linkedHashMap.put(AbstractC0568v0.f2206b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(AbstractC0568v0.f2207c, extras);
        }
        return c11613c;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final AbstractC0557q getLifecycle() {
        return this.f5213a;
    }

    @Override // p039c.InterfaceC1238b0
    public final C1264z getOnBackPressedDispatcher() {
        return (C1264z) this.f5222k2.getValue();
    }

    @Override // p085d6.InterfaceC3941g
    public final C3939e getSavedStateRegistry() {
        return this.f5216d.f20548b;
    }

    @Override // androidx.lifecycle.InterfaceC0537g1
    public final C0534f1 getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f5217e == null) {
            C1245g c1245g = (C1245g) getLastNonConfigurationInstance();
            if (c1245g != null) {
                this.f5217e = c1245g.f5185a;
            }
            if (this.f5217e == null) {
                this.f5217e = new C0534f1();
            }
        }
        C0534f1 c0534f1 = this.f5217e;
        AbstractC6405j.m14275c(c0534f1);
        return c0534f1;
    }

    @Override // p232j3.InterfaceC6033j
    /* JADX INFO: renamed from: i */
    public final void mo1354i(InterfaceC1530a listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.f5212Z.add(listener);
    }

    @Override // p232j3.InterfaceC6033j
    /* JADX INFO: renamed from: k */
    public final void mo1355k(InterfaceC1530a listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.f5212Z.remove(listener);
    }

    @Override // p257k3.InterfaceC6320d
    /* JADX INFO: renamed from: l */
    public final void mo1356l(InterfaceC1530a listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.f5208Q.add(listener);
    }

    @Override // p083d4.InterfaceC3876g
    /* JADX INFO: renamed from: m */
    public final void mo720m(C0509x0 provider) {
        AbstractC6405j.m14278f(provider, "provider");
        C0076d c0076d = this.f5215c;
        ((CopyOnWriteArrayList) c0076d.f179c).remove(provider);
        if (((HashMap) c0076d.f180d).remove(provider) != null) {
            throw new ClassCastException();
        }
        ((Runnable) c0076d.f178b).run();
    }

    @Override // p232j3.InterfaceC6032i
    /* JADX INFO: renamed from: n */
    public final void mo1357n(InterfaceC1530a listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.f5211Y.add(listener);
    }

    @Override // p257k3.InterfaceC6319c
    /* JADX INFO: renamed from: o */
    public final void mo1358o(InterfaceC1530a listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.f5207M.remove(listener);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (this.f5206L.m2971a(i11, i12, intent)) {
            return;
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        getOnBackPressedDispatcher().m2990c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        AbstractC6405j.m14278f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator it = this.f5207M.iterator();
        while (it.hasNext()) {
            ((InterfaceC1530a) it.next()).accept(newConfig);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f5216d.m11375b(bundle);
        C4091a c4091a = this.f5214b;
        c4091a.getClass();
        c4091a.f20989b = this;
        Iterator it = ((CopyOnWriteArraySet) c4091a.f20988a).iterator();
        while (it.hasNext()) {
            ((InterfaceC4092b) it.next()).mo1338a(this);
        }
        m2982t(bundle);
        int i11 = FragmentC0560r0.f2196a;
        AbstractC0556p0.m1511b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i11, Menu menu) {
        AbstractC6405j.m14278f(menu, "menu");
        if (i11 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i11, menu);
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f5215c.f179c).iterator();
        while (it.hasNext()) {
            ((C0509x0) it.next()).f2091a.m1316k(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i11, MenuItem item) {
        AbstractC6405j.m14278f(item, "item");
        if (super.onMenuItemSelected(i11, item)) {
            return true;
        }
        if (i11 == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.f5215c.f179c).iterator();
            while (it.hasNext()) {
                if (((C0509x0) it.next()).f2091a.m1321p(item)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z9) {
        if (this.f5219h2) {
            return;
        }
        Iterator it = this.f5211Y.iterator();
        while (it.hasNext()) {
            ((InterfaceC1530a) it.next()).accept(new C6026c(z9));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        AbstractC6405j.m14278f(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.f5210X.iterator();
        while (it.hasNext()) {
            ((InterfaceC1530a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i11, Menu menu) {
        AbstractC6405j.m14278f(menu, "menu");
        Iterator it = ((CopyOnWriteArrayList) this.f5215c.f179c).iterator();
        while (it.hasNext()) {
            ((C0509x0) it.next()).f2091a.m1322q(menu);
        }
        super.onPanelClosed(i11, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z9) {
        if (this.f5220i2) {
            return;
        }
        Iterator it = this.f5212Z.iterator();
        while (it.hasNext()) {
            ((InterfaceC1530a) it.next()).accept(new C6034k(z9));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i11, View view, Menu menu) {
        AbstractC6405j.m14278f(menu, "menu");
        if (i11 != 0) {
            return true;
        }
        super.onPreparePanel(i11, view, menu);
        this.f5215c.m229x(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i11, String[] permissions, int[] grantResults) {
        AbstractC6405j.m14278f(permissions, "permissions");
        AbstractC6405j.m14278f(grantResults, "grantResults");
        if (this.f5206L.m2971a(i11, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", permissions).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", grantResults))) {
            return;
        }
        super.onRequestPermissionsResult(i11, permissions, grantResults);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C1245g c1245g;
        C0534f1 c0534f1 = this.f5217e;
        if (c0534f1 == null && (c1245g = (C1245g) getLastNonConfigurationInstance()) != null) {
            c0534f1 = c1245g.f5185a;
        }
        if (c0534f1 == null) {
            return null;
        }
        C1245g c1245g2 = new C1245g();
        c1245g2.f5185a = c0534f1;
        return c1245g2;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        AbstractC6405j.m14278f(outState, "outState");
        C0573y c0573y = this.f5213a;
        if (c0573y != null) {
            c0573y.m1533g(EnumC0555p.CREATED);
        }
        m2983u(outState);
        this.f5216d.m11376c(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i11) {
        super.onTrimMemory(i11);
        Iterator it = this.f5208Q.iterator();
        while (it.hasNext()) {
            ((InterfaceC1530a) it.next()).accept(Integer.valueOf(i11));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f5209V1.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m2979q(InterfaceC4092b interfaceC4092b) {
        C4091a c4091a = this.f5214b;
        c4091a.getClass();
        AbstractActivityC1250l abstractActivityC1250l = (AbstractActivityC1250l) c4091a.f20989b;
        if (abstractActivityC1250l != null) {
            interfaceC4092b.mo1338a(abstractActivityC1250l);
        }
        ((CopyOnWriteArraySet) c4091a.f20988a).add(interfaceC4092b);
    }

    /* JADX INFO: renamed from: r */
    public InterfaceC0528d1 mo2980r() {
        return (InterfaceC0528d1) this.f5221j2.getValue();
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (AbstractC6327a.m14184a()) {
                Trace.beginSection(AbstractC11001cd.m20352a("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            C1257s c1257s = (C1257s) this.f5223s.getValue();
            synchronized (c1257s.f5227b) {
                try {
                    c1257s.f5228c = true;
                    Iterator it = c1257s.f5229d.iterator();
                    while (it.hasNext()) {
                        ((Function0) it.next()).invoke();
                    }
                    c1257s.f5229d.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Trace.endSection();
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m2981s() {
        View decorView = getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView, "window.decorView");
        AbstractC0568v0.m1525j(decorView, this);
        View decorView2 = getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView2, "window.decorView");
        AbstractC0568v0.m1526k(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView3, "window.decorView");
        AbstractC10266t6.m19537b(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView4, "window.decorView");
        AbstractC10269u.m19540a(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView5, "window.decorView");
        decorView5.setTag(R.id.report_drawn, this);
    }

    @Override // android.app.Activity
    public void setContentView(int i11) {
        m2981s();
        View decorView = getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView, "window.decorView");
        this.f5218f.m2970a(decorView);
        super.setContentView(i11);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i11) {
        AbstractC6405j.m14278f(intent, "intent");
        super.startActivityForResult(intent, i11);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intent, int i11, Intent intent2, int i12, int i13, int i14) throws IntentSender.SendIntentException {
        AbstractC6405j.m14278f(intent, "intent");
        super.startIntentSenderForResult(intent, i11, intent2, i12, i13, i14);
    }

    /* JADX INFO: renamed from: t */
    public final void m2982t(Bundle bundle) {
        super.onCreate(bundle);
        int i11 = FragmentC0560r0.f2196a;
        AbstractC0556p0.m1511b(this);
    }

    /* JADX INFO: renamed from: u */
    public final void m2983u(Bundle outState) {
        AbstractC6405j.m14278f(outState, "outState");
        this.f5213a.m1533g(EnumC0555p.CREATED);
        super.onSaveInstanceState(outState);
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC4446c m2984v(AbstractC4939b abstractC4939b, InterfaceC4445b interfaceC4445b) {
        C1248j registry = this.f5206L;
        AbstractC6405j.m14278f(registry, "registry");
        return registry.m2973c("activity_rq#" + this.f5205H.getAndIncrement(), this, abstractC4939b, interfaceC4445b);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i11, Bundle bundle) {
        AbstractC6405j.m14278f(intent, "intent");
        super.startActivityForResult(intent, i11, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intent, int i11, Intent intent2, int i12, int i13, int i14, Bundle bundle) throws IntentSender.SendIntentException {
        AbstractC6405j.m14278f(intent, "intent");
        super.startIntentSenderForResult(intent, i11, intent2, i12, i13, i14, bundle);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z9, Configuration newConfig) {
        AbstractC6405j.m14278f(newConfig, "newConfig");
        this.f5219h2 = true;
        try {
            super.onMultiWindowModeChanged(z9, newConfig);
            this.f5219h2 = false;
            Iterator it = this.f5211Y.iterator();
            while (it.hasNext()) {
                ((InterfaceC1530a) it.next()).accept(new C6026c(z9));
            }
        } catch (Throwable th2) {
            this.f5219h2 = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z9, Configuration newConfig) {
        AbstractC6405j.m14278f(newConfig, "newConfig");
        this.f5220i2 = true;
        try {
            super.onPictureInPictureModeChanged(z9, newConfig);
            this.f5220i2 = false;
            Iterator it = this.f5212Z.iterator();
            while (it.hasNext()) {
                ((InterfaceC1530a) it.next()).accept(new C6034k(z9));
            }
        } catch (Throwable th2) {
            this.f5220i2 = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m2981s();
        View decorView = getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView, "window.decorView");
        this.f5218f.m2970a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m2981s();
        View decorView = getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView, "window.decorView");
        this.f5218f.m2970a(decorView);
        super.setContentView(view, layoutParams);
    }
}
