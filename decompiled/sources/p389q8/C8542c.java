package p389q8;

import java.io.Closeable;
import p269ku.InterfaceC6439a;
import p418r8.C8920e;
import p521w8.C10945g;
import p521w8.InterfaceC10941c;

/* JADX INFO: renamed from: q8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C8542c implements Closeable {

    /* JADX INFO: renamed from: a */
    public InterfaceC6439a f36131a;

    /* JADX INFO: renamed from: b */
    public C8920e f36132b;

    /* JADX INFO: renamed from: c */
    public InterfaceC6439a f36133c;

    /* JADX INFO: renamed from: d */
    public InterfaceC6439a f36134d;

    /* JADX INFO: renamed from: e */
    public InterfaceC6439a f36135e;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((C10945g) ((InterfaceC10941c) this.f36134d.get())).close();
    }
}
