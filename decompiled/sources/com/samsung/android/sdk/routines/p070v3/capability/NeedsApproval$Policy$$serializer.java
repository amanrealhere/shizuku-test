package com.samsung.android.sdk.routines.p070v3.capability;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6854c;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p434ry.AbstractC9354z0;
import p434ry.C9347x;
import p434ry.InterfaceC9282c0;
import py.InterfaceC8354g;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m14256d2 = {"com/samsung/android/sdk/routines/v3/capability/NeedsApproval.Policy.$serializer", "Lry/c0;", "Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval$Policy;", "Lqy/d;", "encoder", "value", "", "serialize", "(Lqy/d;Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval$Policy;)V", "Lqy/c;", "decoder", "deserialize", "(Lqy/c;)Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval$Policy;", "", "Lny/a;", "childSerializers", "()[Lny/a;", "Lpy/g;", "a", "Lpy/g;", "getDescriptor", "()Lpy/g;", "descriptor", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC6854c
public /* synthetic */ class NeedsApproval$Policy$$serializer implements InterfaceC9282c0 {
    public static final NeedsApproval$Policy$$serializer INSTANCE = new NeedsApproval$Policy$$serializer();

    /* JADX INFO: renamed from: a */
    public static final C9347x f17931a;

    static {
        C9347x c9347x = new C9347x("com.samsung.android.sdk.routines.v3.capability.NeedsApproval.Policy", 3);
        c9347x.m18511b("ALWAYS_ALLOW", false);
        c9347x.m18511b("ASK_FIRST_TIME", false);
        c9347x.m18511b("ASK_EVERY_TIME", false);
        f17931a = c9347x;
    }

    @Override // p434ry.InterfaceC9282c0
    public final InterfaceC7696a[] childSerializers() {
        return new InterfaceC7696a[0];
    }

    @Override // p330ny.InterfaceC7696a
    public final NeedsApproval.Policy deserialize(InterfaceC8733c decoder) {
        AbstractC6405j.m14278f(decoder, "decoder");
        return NeedsApproval.Policy.values()[decoder.mo17912i(f17931a)];
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f17931a;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d encoder, NeedsApproval.Policy value) {
        AbstractC6405j.m14278f(encoder, "encoder");
        AbstractC6405j.m14278f(value, "value");
        encoder.mo17929i(f17931a, value.ordinal());
    }

    @Override // p434ry.InterfaceC9282c0
    public InterfaceC7696a[] typeParametersSerializers() {
        return AbstractC9354z0.f38377b;
    }
}
