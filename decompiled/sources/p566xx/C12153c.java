package p566xx;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p534wx.InterfaceC11562j;

/* JADX INFO: renamed from: xx.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12153c implements InterfaceC11562j {

    /* JADX INFO: renamed from: a */
    public final CharSequence f46099a;

    /* JADX INFO: renamed from: b */
    public final int f46100b;

    /* JADX INFO: renamed from: c */
    public final Function2 f46101c;

    public C12153c(CharSequence input, int i11, Function2 function2) {
        AbstractC6405j.m14278f(input, "input");
        this.f46099a = input;
        this.f46100b = i11;
        this.f46101c = function2;
    }

    @Override // p534wx.InterfaceC11562j
    public final Iterator iterator() {
        return new C12152b(this);
    }
}
