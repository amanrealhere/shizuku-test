package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.C0534f1;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.EnumC0555p;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import mu.AbstractC7332o;
import p021ay.InterfaceC0905m0;
import p039c.AbstractActivityC1250l;
import p044c4.InterfaceC1530a;
import p107e.InterfaceC4092b;
import p232j3.InterfaceC6024a;
import p499v8.C10725d;
import p541x4.C11611a;
import p578y9.AbstractC12670uf;
import p600z.C12940g0;
import p604z4.C12990a;

/* JADX INFO: renamed from: androidx.fragment.app.l0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC0464l0 extends AbstractActivityC1250l implements InterfaceC6024a {

    /* JADX INFO: renamed from: o2 */
    public boolean f1956o2;

    /* JADX INFO: renamed from: p2 */
    public boolean f1957p2;

    /* JADX INFO: renamed from: m2 */
    public final C0424b0 f1954m2 = new C0424b0(new C0460k0(this));

    /* JADX INFO: renamed from: n2 */
    public final C0573y f1955n2 = new C0573y(this);

    /* JADX INFO: renamed from: q2 */
    public boolean f1958q2 = true;

    public AbstractActivityC0464l0() {
        this.f5216d.f20548b.m11372c("android:support:lifecycle", new C0448h0(0, this));
        final int i11 = 0;
        mo1348b(new InterfaceC1530a(this) { // from class: androidx.fragment.app.i0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractActivityC0464l0 f1918b;

            {
                this.f1918b = this;
            }

            @Override // p044c4.InterfaceC1530a
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        this.f1918b.f1954m2.m1264b();
                        break;
                    default:
                        this.f1918b.f1954m2.m1264b();
                        break;
                }
            }
        });
        final int i12 = 1;
        this.f5210X.add(new InterfaceC1530a(this) { // from class: androidx.fragment.app.i0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractActivityC0464l0 f1918b;

            {
                this.f1918b = this;
            }

            @Override // p044c4.InterfaceC1530a
            public final void accept(Object obj) {
                switch (i12) {
                    case 0:
                        this.f1918b.f1954m2.m1264b();
                        break;
                    default:
                        this.f1918b.f1954m2.m1264b();
                        break;
                }
            }
        });
        m2979q(new InterfaceC4092b() { // from class: androidx.fragment.app.j0
            @Override // p107e.InterfaceC4092b
            /* JADX INFO: renamed from: a */
            public final void mo1338a(AbstractActivityC1250l abstractActivityC1250l) {
                C0460k0 c0460k0 = (C0460k0) this.f1926a.f1954m2.f1816a;
                c0460k0.f2048d.m1304b(c0460k0, c0460k0, null);
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public static boolean m1359x(AbstractC0441f1 abstractC0441f1, EnumC0555p enumC0555p) {
        boolean zM1359x = false;
        for (Fragment fragment : abstractC0441f1.f1872c.m1425f()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zM1359x |= m1359x(fragment.getChildFragmentManager(), enumC0555p);
                }
                C0516z1 c0516z1 = fragment.mViewLifecycleOwner;
                if (c0516z1 != null) {
                    c0516z1.m1482b();
                    if (c0516z1.f2105d.f2218d.m1509a(EnumC0555p.STARTED)) {
                        fragment.mViewLifecycleOwner.f2105d.m1533g(enumC0555p);
                        zM1359x = true;
                    }
                }
                if (fragment.mLifecycleRegistry.f2218d.m1509a(EnumC0555p.STARTED)) {
                    fragment.mLifecycleRegistry.m1533g(enumC0555p);
                    zM1359x = true;
                }
            }
        }
        return zM1359x;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation")) {
                        return;
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        return;
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        return;
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture")) {
                        return;
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill")) {
                        return;
                    }
                    break;
            }
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.f1956o2);
        printWriter.print(" mResumed=");
        printWriter.print(this.f1957p2);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1958q2);
        if (getApplication() != null) {
            C0534f1 store = getViewModelStore();
            AbstractC6405j.m14278f(store, "store");
            C11611a defaultCreationExtras = C11611a.f44980b;
            AbstractC6405j.m14278f(defaultCreationExtras, "defaultCreationExtras");
            C10725d c10725d = new C10725d(store, C12990a.f48002c, defaultCreationExtras);
            KClass kClassM22195e = AbstractC12670uf.m22195e(C12990a.class);
            String strMo14266i = kClassM22195e.mo14266i();
            if (strMo14266i == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            C12940g0 c12940g0 = ((C12990a) c10725d.m20063d("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo14266i), kClassM22195e)).f48003b;
            if (c12940g0.f47862c > 0) {
                printWriter.print(str3);
                printWriter.println("Loaders:");
                if (c12940g0.f47862c > 0) {
                    if (c12940g0.m22440d(0) != null) {
                        throw new ClassCastException();
                    }
                    printWriter.print(str3);
                    printWriter.print("  #");
                    printWriter.print(c12940g0.f47860a[0]);
                    printWriter.print(": ");
                    throw null;
                }
            }
        }
        ((C0460k0) this.f1954m2.f1816a).f2048d.m1327v(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        this.f1954m2.m1264b();
        super.onActivityResult(i11, i12, intent);
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity
    public void onBackPressed() {
        InterfaceC0905m0 interfaceC0905m0;
        Fragment fragment = (Fragment) AbstractC7332o.m15723K(0, m1360w().f1872c.m1425f());
        if (fragment != null && (interfaceC0905m0 = fragment.mDisposableHandle) != null) {
            interfaceC0905m0.dispose();
        }
        super.onBackPressed();
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1955n2.m1531e(EnumC0553o.ON_CREATE);
        C0445g1 c0445g1 = ((C0460k0) this.f1954m2.f1816a).f2048d;
        c0445g1.f1861H = false;
        c0445g1.f1862I = false;
        c0445g1.f1868O.f1933s = false;
        c0445g1.m1326u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((C0460k0) this.f1954m2.f1816a).f2048d.f1875f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((C0460k0) this.f1954m2.f1816a).f2048d.m1317l();
        this.f1955n2.m1531e(EnumC0553o.ON_DESTROY);
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i11, MenuItem menuItem) {
        if (super.onMenuItemSelected(i11, menuItem)) {
            return true;
        }
        if (i11 == 6) {
            return ((C0460k0) this.f1954m2.f1816a).f2048d.m1315j(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f1957p2 = false;
        ((C0460k0) this.f1954m2.f1816a).f2048d.m1326u(5);
        this.f1955n2.m1531e(EnumC0553o.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f1955n2.m1531e(EnumC0553o.ON_RESUME);
        C0445g1 c0445g1 = ((C0460k0) this.f1954m2.f1816a).f2048d;
        c0445g1.f1861H = false;
        c0445g1.f1862I = false;
        c0445g1.f1868O.f1933s = false;
        c0445g1.m1326u(7);
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        this.f1954m2.m1264b();
        super.onRequestPermissionsResult(i11, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f1957p2 = true;
        C0424b0 c0424b0 = this.f1954m2;
        c0424b0.m1264b();
        ((C0460k0) c0424b0.f1816a).f2048d.m1331z(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.f1958q2 = false;
        boolean z9 = this.f1956o2;
        C0424b0 c0424b0 = this.f1954m2;
        if (!z9) {
            this.f1956o2 = true;
            C0445g1 c0445g1 = ((C0460k0) c0424b0.f1816a).f2048d;
            c0445g1.f1861H = false;
            c0445g1.f1862I = false;
            c0445g1.f1868O.f1933s = false;
            c0445g1.m1326u(4);
        }
        c0424b0.m1264b();
        C0460k0 c0460k0 = (C0460k0) c0424b0.f1816a;
        c0460k0.f2048d.m1331z(true);
        this.f1955n2.m1531e(EnumC0553o.ON_START);
        C0445g1 c0445g2 = c0460k0.f2048d;
        c0445g2.f1861H = false;
        c0445g2.f1862I = false;
        c0445g2.f1868O.f1933s = false;
        c0445g2.m1326u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f1954m2.m1264b();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f1958q2 = true;
        while (m1359x(m1360w(), EnumC0555p.CREATED)) {
        }
        C0445g1 c0445g1 = ((C0460k0) this.f1954m2.f1816a).f2048d;
        c0445g1.f1862I = true;
        c0445g1.f1868O.f1933s = true;
        c0445g1.m1326u(4);
        this.f1955n2.m1531e(EnumC0553o.ON_STOP);
    }

    /* JADX INFO: renamed from: w */
    public final C0445g1 m1360w() {
        return ((C0460k0) this.f1954m2.f1816a).f2048d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((C0460k0) this.f1954m2.f1816a).f2048d.f1875f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }
}
