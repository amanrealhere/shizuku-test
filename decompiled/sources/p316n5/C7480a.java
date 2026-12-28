package p316n5;

import android.content.res.AssetManager;
import androidx.fragment.app.C0468m0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p039c.RunnableC1247i;
import p084d5.C3929c;
import p403qr.EnumC8623e1;
import p403qr.InterfaceC8620d1;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: n5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7480a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31294a;

    /* JADX INFO: renamed from: b */
    public final String f31295b;

    /* JADX INFO: renamed from: c */
    public boolean f31296c;

    /* JADX INFO: renamed from: d */
    public final Object f31297d;

    /* JADX INFO: renamed from: e */
    public final Object f31298e;

    /* JADX INFO: renamed from: f */
    public final Object f31299f;

    /* JADX INFO: renamed from: g */
    public Object f31300g;

    /* JADX INFO: renamed from: h */
    public Object f31301h;

    public C7480a(AssetManager assetManager, Executor executor, InterfaceC7484e interfaceC7484e, String str, File file) {
        this.f31294a = 0;
        this.f31296c = false;
        this.f31297d = executor;
        this.f31298e = interfaceC7484e;
        this.f31295b = str;
        this.f31299f = file;
    }

    /* JADX INFO: renamed from: a */
    public static String m16004a(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        AbstractC12580pf.m22112i(str, "fullServiceName");
        sb2.append(str);
        sb2.append("/");
        AbstractC12580pf.m22112i(str2, "methodName");
        sb2.append(str2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static C3929c m16005b() {
        C3929c c3929c = new C3929c();
        c3929c.f20520b = null;
        c3929c.f20521c = null;
        return c3929c;
    }

    /* JADX INFO: renamed from: c */
    public FileInputStream m16006c(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e2) {
            String message = e2.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((InterfaceC7484e) this.f31298e).mo14225h();
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m16007d(int i11, IOException iOException) {
        ((Executor) this.f31297d).execute(new RunnableC1247i(this, i11, iOException, 5));
    }

    public String toString() {
        switch (this.f31294a) {
            case 1:
                C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
                c0468m0M22073b.m1372j(this.f31295b, "fullMethodName");
                c0468m0M22073b.m1372j((EnumC8623e1) this.f31297d, "type");
                c0468m0M22073b.m1374l("idempotent", false);
                c0468m0M22073b.m1374l("safe", false);
                c0468m0M22073b.m1374l("sampledToLocalTracing", this.f31296c);
                c0468m0M22073b.m1372j((InterfaceC8620d1) this.f31299f, "requestMarshaller");
                c0468m0M22073b.m1372j((InterfaceC8620d1) this.f31300g, "responseMarshaller");
                c0468m0M22073b.m1372j(this.f31301h, "schemaDescriptor");
                c0468m0M22073b.f1980b = true;
                return c0468m0M22073b.toString();
            default:
                return super.toString();
        }
    }

    public C7480a(EnumC8623e1 enumC8623e1, String str, InterfaceC8620d1 interfaceC8620d1, InterfaceC8620d1 interfaceC8620d2, Object obj, boolean z9) {
        this.f31294a = 1;
        new AtomicReferenceArray(2);
        AbstractC12580pf.m22112i(enumC8623e1, "type");
        this.f31297d = enumC8623e1;
        AbstractC12580pf.m22112i(str, "fullMethodName");
        this.f31295b = str;
        int iLastIndexOf = str.lastIndexOf(47);
        this.f31298e = iLastIndexOf == -1 ? null : str.substring(0, iLastIndexOf);
        AbstractC12580pf.m22112i(interfaceC8620d1, "requestMarshaller");
        this.f31299f = interfaceC8620d1;
        AbstractC12580pf.m22112i(interfaceC8620d2, "responseMarshaller");
        this.f31300g = interfaceC8620d2;
        this.f31301h = obj;
        this.f31296c = z9;
    }
}
