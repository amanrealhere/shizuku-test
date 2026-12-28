package p418r8;

import android.content.Context;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p004a3.AbstractC0073a;
import p577y8.InterfaceC12294a;

/* JADX INFO: renamed from: r8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8917b extends AbstractC8919d {

    /* JADX INFO: renamed from: a */
    public final Context f37112a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12294a f37113b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12294a f37114c;

    /* JADX INFO: renamed from: d */
    public final String f37115d;

    public C8917b(Context context, InterfaceC12294a interfaceC12294a, InterfaceC12294a interfaceC12294a2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f37112a = context;
        if (interfaceC12294a == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f37113b = interfaceC12294a;
        if (interfaceC12294a2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f37114c = interfaceC12294a2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f37115d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8919d) {
            C8917b c8917b = (C8917b) ((AbstractC8919d) obj);
            if (this.f37112a.equals(c8917b.f37112a) && this.f37113b.equals(c8917b.f37113b) && this.f37114c.equals(c8917b.f37114c) && this.f37115d.equals(c8917b.f37115d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f37115d.hashCode() ^ ((((((this.f37112a.hashCode() ^ 1000003) * 1000003) ^ this.f37113b.hashCode()) * 1000003) ^ this.f37114c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreationContext{applicationContext=");
        sb2.append(this.f37112a);
        sb2.append(", wallClock=");
        sb2.append(this.f37113b);
        sb2.append(", monotonicClock=");
        sb2.append(this.f37114c);
        sb2.append(", backendName=");
        return AbstractC0073a.m167s(sb2, this.f37115d, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }
}
