package p139f5;

import android.content.ComponentName;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Objects;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4568a1 implements InterfaceC4617y0 {

    /* JADX INFO: renamed from: a */
    public final int f22474a;

    /* JADX INFO: renamed from: b */
    public final int f22475b;

    /* JADX INFO: renamed from: c */
    public final int f22476c;

    /* JADX INFO: renamed from: d */
    public final int f22477d;

    /* JADX INFO: renamed from: e */
    public final String f22478e;

    /* JADX INFO: renamed from: f */
    public final String f22479f;

    /* JADX INFO: renamed from: g */
    public final ComponentName f22480g;

    /* JADX INFO: renamed from: h */
    public final IBinder f22481h;

    /* JADX INFO: renamed from: i */
    public final Bundle f22482i;

    /* JADX INFO: renamed from: j */
    public final MediaSession.Token f22483j;

    static {
        AbstractC3933g.m11366a(0);
        AbstractC3933g.m11366a(1);
        AbstractC3933g.m11366a(2);
        AbstractC3933g.m11366a(3);
        AbstractC3933g.m11366a(4);
        AbstractC3933g.m11366a(5);
        AbstractC3933g.m11366a(6);
        AbstractC3933g.m11366a(7);
        AbstractC3933g.m11366a(8);
        AbstractC3933g.m11366a(9);
    }

    public C4568a1(int i11, int i12, int i13, int i14, String str, String str2, ComponentName componentName, IBinder iBinder, Bundle bundle, MediaSession.Token token) {
        this.f22474a = i11;
        this.f22475b = i12;
        this.f22476c = i13;
        this.f22477d = i14;
        this.f22478e = str;
        this.f22479f = str2;
        this.f22480g = componentName;
        this.f22481h = iBinder;
        this.f22482i = bundle;
        this.f22483j = token;
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: a */
    public final String mo12000a() {
        return this.f22479f;
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: b */
    public final int mo12001b() {
        return this.f22474a;
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: c */
    public final ComponentName mo12002c() {
        return this.f22480g;
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: d */
    public final Object mo12003d() {
        return this.f22481h;
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: e */
    public final boolean mo12004e() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4568a1)) {
            return false;
        }
        C4568a1 c4568a1 = (C4568a1) obj;
        return this.f22474a == c4568a1.f22474a && this.f22475b == c4568a1.f22475b && this.f22476c == c4568a1.f22476c && this.f22477d == c4568a1.f22477d && TextUtils.equals(this.f22478e, c4568a1.f22478e) && TextUtils.equals(this.f22479f, c4568a1.f22479f) && Objects.equals(this.f22480g, c4568a1.f22480g) && Objects.equals(this.f22481h, c4568a1.f22481h) && Objects.equals(this.f22483j, c4568a1.f22483j);
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: f */
    public final int mo12005f() {
        return this.f22477d;
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: g */
    public final String mo12006g() {
        return this.f22478e;
    }

    @Override // p139f5.InterfaceC4617y0
    public final int getType() {
        return this.f22475b;
    }

    @Override // p139f5.InterfaceC4617y0
    /* JADX INFO: renamed from: h */
    public final MediaSession.Token mo12007h() {
        return this.f22483j;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f22474a), Integer.valueOf(this.f22475b), Integer.valueOf(this.f22476c), Integer.valueOf(this.f22477d), this.f22478e, this.f22479f, this.f22480g, this.f22481h, this.f22483j);
    }

    public final String toString() {
        return "SessionToken {pkg=" + this.f22478e + " type=" + this.f22475b + " libraryVersion=" + this.f22476c + " interfaceVersion=" + this.f22477d + " service=" + this.f22479f + " IMediaSession=" + this.f22481h + " extras=" + this.f22482i + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
