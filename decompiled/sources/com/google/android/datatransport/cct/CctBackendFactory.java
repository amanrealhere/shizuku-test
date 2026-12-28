package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import p339o8.C7834b;
import p418r8.AbstractC8919d;
import p418r8.C8917b;
import p418r8.InterfaceC8923h;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory {
    public InterfaceC8923h create(AbstractC8919d abstractC8919d) {
        C8917b c8917b = (C8917b) abstractC8919d;
        return new C7834b(c8917b.f37112a, c8917b.f37113b, c8917b.f37114c);
    }
}
