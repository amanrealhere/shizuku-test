package p139f5;

import android.content.ComponentName;
import android.media.session.MediaSession;
import android.os.Bundle;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Objects;
import p084d5.AbstractC3933g;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: f5.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4571b1 implements InterfaceC4617y0 {

    /* JADX INFO: renamed from: a */
    public final int f22505a;

    /* JADX INFO: renamed from: b */
    public final int f22506b;

    /* JADX INFO: renamed from: c */
    public final ComponentName f22507c;

    /* JADX INFO: renamed from: d */
    public final String f22508d;

    static {
        AbstractC3933g.m11366a(0);
        AbstractC3933g.m11366a(1);
        AbstractC3933g.m11366a(2);
        AbstractC3933g.m11366a(3);
        AbstractC3933g.m11366a(4);
        AbstractC3933g.m11366a(5);
    }

    public C4571b1(int i11, ComponentName componentName) {
        String packageName = componentName.getPackageName();
        Bundle bundle = Bundle.EMPTY;
        this.f22505a = i11;
        this.f22506b = 101;
        this.f22507c = componentName;
        this.f22508d = packageName;
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: a */
    public final String mo12000a() {
        ComponentName componentName = this.f22507c;
        return componentName == null ? "" : componentName.getClassName();
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: b */
    public final int mo12001b() {
        return this.f22505a;
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: c */
    public final ComponentName mo12002c() {
        return this.f22507c;
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: d */
    public final Object mo12003d() {
        return null;
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: e */
    public final boolean mo12004e() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4571b1)) {
            return false;
        }
        C4571b1 c4571b1 = (C4571b1) obj;
        int i11 = c4571b1.f22506b;
        int i12 = this.f22506b;
        if (i12 != i11) {
            return false;
        }
        if (i12 == 100) {
            int i13 = AbstractC3933g.f20530a;
            return true;
        }
        if (i12 != 101) {
            return false;
        }
        ComponentName componentName = c4571b1.f22507c;
        int i14 = AbstractC3933g.f20530a;
        return Objects.equals(this.f22507c, componentName);
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: f */
    public final int mo12005f() {
        return 0;
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: g */
    public final String mo12006g() {
        return this.f22508d;
    }

    @Override // p139f5.InterfaceC4617y0
    public final int getType() {
        return this.f22506b != 101 ? 0 : 2;
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: h */
    public final MediaSession.Token mo12007h() {
        return null;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f22506b), this.f22507c, null);
    }

    public final String toString() {
        return AbstractC6317a.m14169m(new StringBuilder("SessionToken {legacy, uid="), this.f22505a, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }
}
