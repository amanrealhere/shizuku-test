package p306m8;

import a10.C0009b;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import androidx.datastore.preferences.protobuf.C0367i1;
import androidx.fragment.app.C0468m0;
import aq.C0726b0;
import b50.AbstractC1064d;
import bd.C1106b;
import c10.C1385s0;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.TranslationConst;
import com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3294c;
import g10.C5031p;
import h00.C5231c0;
import h00.InterfaceC5261t;
import h00.InterfaceC5262u;
import h00.InterfaceC5263v;
import io.grpc.Metadata;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import mn.AbstractC7286a;
import mn.AbstractC7287b;
import mo.InterfaceC7289a;
import nc.C7522b;
import p003a2.C0069z0;
import p004a3.AbstractC0073a;
import p008a7.C0157t;
import p024b1.AbstractC0977g;
import p024b1.C0976f;
import p042c2.AbstractC1426f;
import p088d9.C3977g;
import p097dn.C4004a;
import p097dn.C4005b;
import p097dn.EnumC4006c;
import p143f9.C4678k;
import p200hv.C5479h;
import p234j5.C6099a;
import p276l3.AbstractC6559k;
import p299m1.InterfaceC7062n;
import p301m3.AbstractC7142e;
import p313n2.C7460b;
import p319n8.C7514b;
import p319n8.EnumC7515c;
import p319n8.InterfaceC7516d;
import p321nd.C7539a;
import p324nn.AbstractC7563a;
import p324nn.AbstractC7566d;
import p324nn.C7568f;
import p333o1.C7763b;
import p334o2.C7788s;
import p336o4.C7796c;
import p336o4.C7809p;
import p336o4.C7812s;
import p336o4.C7813t;
import p336o4.InterfaceC7798e;
import p336o4.InterfaceC7806m;
import p348on.C7884b;
import p348on.C7886d;
import p366p4.C8119a;
import p389q8.C8540a;
import p389q8.C8541b;
import p389q8.C8547h;
import p389q8.C8548i;
import p403qr.AbstractC8618d;
import p403qr.C8606a;
import p403qr.C8649n0;
import p403qr.C8660r;
import p403qr.C8668t1;
import p403qr.EnumC8623e1;
import p403qr.EnumC8665s1;
import p427rn.AbstractC8963f;
import p430rr.C9098s;
import p430rr.C9105t;
import p430rr.C9112u;
import p430rr.C9119v;
import p430rr.EnumC9131x;
import p430rr.InterfaceC9137y;
import p432rv.InterfaceC9205j;
import p450t0.AbstractC9621b;
import p450t0.InterfaceC9698z1;
import p473u8.C10052a;
import p474u9.AbstractC10217o7;
import p474u9.AbstractC10227p7;
import p474u9.AbstractC10237q7;
import p474u9.C10143i;
import p475ub.C10340b;
import p475ub.C10342c;
import p475ub.C10343d;
import p475ub.C10354o;
import p475ub.C10358s;
import p476uc.InterfaceC10369d;
import p491v.C10567o0;
import p491v.C10596u;
import p493v1.C10634a;
import p493v1.C10635b;
import p493v1.C10638e;
import p494v2.C10653n;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p499v8.C10725d;
import p500v9.C10736h;
import p509vt.AbstractC10805b;
import p521w8.C10945g;
import p522w9.AbstractC11099hg;
import p522w9.AbstractC11227oc;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11411yc;
import p544x8.InterfaceC11651b;
import p545x9.AbstractC11663a9;
import p556xn.AbstractC12036b;
import p578y9.AbstractC12333c1;
import p578y9.AbstractC12344cc;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;
import q00.C8473c;
import r50.C8886s;
import ru.EnumC9174a;
import sn.AbstractC9460a;
import sn.C9465f;
import su.AbstractC9529c;
import tn.C9810a;
import tn.C9811b;
import tn.InterfaceC9813d;
import vc.InterfaceC10749a;
import zm.C13145b;

/* JADX INFO: renamed from: m8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7238b implements InterfaceC5261t, InterfaceC9137y, InterfaceC11651b, InterfaceC10749a, InterfaceC7289a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30696a;

    /* JADX INFO: renamed from: b */
    public Object f30697b;

    /* JADX INFO: renamed from: c */
    public Object f30698c;

    /* JADX INFO: renamed from: d */
    public Object f30699d;

    public /* synthetic */ C7238b(int i11, boolean z9) {
        this.f30696a = i11;
    }

    /* JADX INFO: renamed from: B */
    public static void m15539B(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }

    /* JADX INFO: renamed from: C */
    public static C7238b m15540C(Context context, AttributeSet attributeSet, int[] iArr, int i11) {
        return new C7238b(context, context.obtainStyledAttributes(attributeSet, iArr, i11, 0));
    }

    /* JADX INFO: renamed from: l */
    public static boolean m15541l(Editable editable, KeyEvent keyEvent, boolean z9) {
        C7813t[] c7813tArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (c7813tArr = (C7813t[]) editable.getSpans(selectionStart, selectionEnd, C7813t.class)) != null && c7813tArr.length > 0) {
                for (C7813t c7813t : c7813tArr) {
                    int spanStart = editable.getSpanStart(c7813t);
                    int spanEnd = editable.getSpanEnd(c7813t);
                    if ((z9 && spanStart == selectionStart) || ((!z9 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: A */
    public boolean m15542A() {
        if (((InterfaceC9698z1) this.f30697b).getValue() != this.f30699d) {
            return true;
        }
        C7238b c7238b = (C7238b) this.f30698c;
        return c7238b != null && c7238b.m15542A();
    }

    /* JADX INFO: renamed from: D */
    public Object m15543D(CharSequence charSequence, int i11, int i12, int i13, boolean z9, InterfaceC7806m interfaceC7806m) {
        int i14;
        char c11;
        C7460b c7460b = new C7460b((C7809p) ((C0726b0) this.f30698c).f3521d);
        int iCodePointAt = Character.codePointAt(charSequence, i11);
        int i15 = 0;
        boolean zMo2769d = true;
        int iCharCount = i11;
        loop0: while (true) {
            i14 = iCharCount;
            while (true) {
                if (iCharCount < i12 && i15 < i13 && zMo2769d) {
                    SparseArray sparseArray = ((C7809p) c7460b.f31225f).f32616a;
                    C7809p c7809p = sparseArray == null ? null : (C7809p) sparseArray.get(iCodePointAt);
                    if (c7460b.f31221b == 2) {
                        if (c7809p != null) {
                            c7460b.f31225f = c7809p;
                            c7460b.f31223d++;
                        } else {
                            if (iCodePointAt == 65038) {
                                c7460b.reset();
                            } else if (iCodePointAt != 65039) {
                                C7809p c7809p2 = (C7809p) c7460b.f31225f;
                                if (c7809p2.f32617b != null) {
                                    if (c7460b.f31223d != 1) {
                                        c7460b.f31226s = c7809p2;
                                        c7460b.reset();
                                    } else if (c7460b.m15992l()) {
                                        c7460b.f31226s = (C7809p) c7460b.f31225f;
                                        c7460b.reset();
                                    } else {
                                        c7460b.reset();
                                    }
                                    c11 = 3;
                                } else {
                                    c7460b.reset();
                                }
                            }
                            c11 = 1;
                        }
                        c11 = 2;
                    } else if (c7809p == null) {
                        c7460b.reset();
                        c11 = 1;
                    } else {
                        c7460b.f31221b = 2;
                        c7460b.f31225f = c7809p;
                        c7460b.f31223d = 1;
                        c11 = 2;
                    }
                    c7460b.f31222c = iCodePointAt;
                    if (c11 == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i14)) + i14;
                        if (iCharCount >= i12) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c11 == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i12) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c11 == 3) {
                        if (!z9 && m15573z(charSequence, i14, iCharCount, ((C7809p) c7460b.f31226s).f32617b)) {
                            break;
                        }
                        zMo2769d = interfaceC7806m.mo2769d(charSequence, i14, iCharCount, ((C7809p) c7460b.f31226s).f32617b);
                        i15++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (c7460b.f31221b == 2 && ((C7809p) c7460b.f31225f).f32617b != null && ((c7460b.f31223d > 1 || c7460b.m15992l()) && i15 < i13 && zMo2769d && (z9 || !m15573z(charSequence, i14, iCharCount, ((C7809p) c7460b.f31225f).f32617b)))) {
            interfaceC7806m.mo2769d(charSequence, i14, iCharCount, ((C7809p) c7460b.f31225f).f32617b);
        }
        return interfaceC7806m.getResult();
    }

    /* JADX INFO: renamed from: E */
    public void m15544E(Field field, Class cls, Serializable serializable) {
        C10342c c10342c = (C10342c) this.f30698c;
        C10343d c10343d = (C10343d) c10342c.get(field);
        if (c10343d == null) {
            c10343d = new C10343d(cls);
            c10342c.put(field, c10343d);
        }
        AbstractC12580pf.m22107d(cls == c10343d.f41485a);
        c10343d.f41486b.add(serializable);
    }

    /* JADX INFO: renamed from: F */
    public void m15545F() {
        ((TypedArray) this.f30698c).recycle();
    }

    /* JADX INFO: renamed from: G */
    public void m15546G(Object obj) {
        long id2 = Thread.currentThread().getId();
        if (id2 == AbstractC9621b.f39747a) {
            this.f30699d = obj;
            return;
        }
        synchronized (this.f30698c) {
            C0976f c0976f = (C0976f) ((AtomicReference) this.f30697b).get();
            int iM2517a = c0976f.m2517a(id2);
            if (iM2517a < 0) {
                ((AtomicReference) this.f30697b).set(c0976f.m2518b(id2, obj));
            } else {
                c0976f.f4111c[iM2517a] = obj;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public void m15547H(InterfaceC7062n interfaceC7062n) {
        ((C7763b) this.f30699d).f32514a.f32512c = interfaceC7062n;
    }

    /* JADX INFO: renamed from: I */
    public void m15548I(InterfaceC10641b interfaceC10641b) {
        ((C7763b) this.f30699d).f32514a.f32510a = interfaceC10641b;
    }

    /* JADX INFO: renamed from: J */
    public void m15549J(EnumC10649j enumC10649j) {
        ((C7763b) this.f30699d).f32514a.f32511b = enumC10649j;
    }

    /* JADX INFO: renamed from: K */
    public void m15550K(long j11) {
        ((C7763b) this.f30699d).f32514a.f32513d = j11;
    }

    /* JADX INFO: renamed from: L */
    public void m15551L() {
        Object obj = this.f30699d;
        C10342c c10342c = (C10342c) this.f30697b;
        c10342c.getClass();
        Iterator it = new C0367i1(3, c10342c).iterator();
        while (true) {
            C10340b c10340b = (C10340b) it;
            if (!c10340b.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c10340b.next();
            Object key = entry.getKey();
            C10343d c10343d = (C10343d) entry.getValue();
            ((Map) obj).put(key, AbstractC12333c1.m21871k(c10343d.f41486b, c10343d.f41485a));
        }
        C10342c c10342c2 = (C10342c) this.f30698c;
        c10342c2.getClass();
        Iterator it2 = new C0367i1(3, c10342c2).iterator();
        while (true) {
            C10340b c10340b2 = (C10340b) it2;
            if (!c10340b2.hasNext()) {
                return;
            }
            Map.Entry entry2 = (Map.Entry) c10340b2.next();
            Field field = (Field) entry2.getKey();
            C10343d c10343d2 = (C10343d) entry2.getValue();
            C10354o.m19622d(field, obj, AbstractC12333c1.m21871k(c10343d2.f41486b, c10343d2.f41485a));
        }
    }

    @Override // p430rr.InterfaceC9137y
    /* JADX INFO: renamed from: a */
    public void mo15552a(C8886s c8886s) {
        C9119v c9119v = (C9119v) this.f30699d;
        AbstractC10805b.m20142c();
        try {
            AbstractC10805b.m20140a();
            AbstractC10805b.m20141b();
            c9119v.f37766k.execute(new C9098s(this, c8886s));
            AbstractC10805b.f43109a.getClass();
        } catch (Throwable th2) {
            try {
                AbstractC10805b.f43109a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // p430rr.InterfaceC9137y
    /* JADX INFO: renamed from: b */
    public void mo15553b(Metadata metadata) {
        C9119v c9119v = (C9119v) this.f30699d;
        AbstractC10805b.m20142c();
        try {
            AbstractC10805b.m20140a();
            AbstractC10805b.m20141b();
            c9119v.f37766k.execute(new C9098s(this, metadata));
            AbstractC10805b.f43109a.getClass();
        } catch (Throwable th2) {
            try {
                AbstractC10805b.f43109a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // mo.InterfaceC7289a
    /* JADX INFO: renamed from: c */
    public int mo430c() {
        return 0;
    }

    @Override // p430rr.InterfaceC9137y
    /* JADX INFO: renamed from: d */
    public void mo15554d() {
        C9119v c9119v = (C9119v) this.f30699d;
        EnumC8623e1 enumC8623e1 = (EnumC8623e1) c9119v.f37765j.f31297d;
        enumC8623e1.getClass();
        if (enumC8623e1 == EnumC8623e1.UNARY || enumC8623e1 == EnumC8623e1.SERVER_STREAMING) {
            return;
        }
        AbstractC10805b.m20142c();
        try {
            AbstractC10805b.m20140a();
            AbstractC10805b.m20141b();
            c9119v.f37766k.execute(new C9112u(this));
            AbstractC10805b.f43109a.getClass();
        } catch (Throwable th2) {
            try {
                AbstractC10805b.f43109a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // vc.InterfaceC10749a
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ InterfaceC10749a mo15555e(Class cls, InterfaceC10369d interfaceC10369d) {
        ((HashMap) this.f30697b).put(cls, interfaceC10369d);
        ((HashMap) this.f30698c).remove(cls);
        return this;
    }

    @Override // p544x8.InterfaceC11651b
    public Object execute() {
        C10052a c10052a = (C10052a) this.f30697b;
        C8541b c8541b = (C8541b) this.f30698c;
        C8540a c8540a = (C8540a) this.f30699d;
        C10945g c10945g = (C10945g) c10052a.f41098d;
        c10945g.getClass();
        EnumC7515c enumC7515c = c8541b.f36130c;
        String str = c8540a.f36122a;
        String str2 = c8541b.f36128a;
        Log.d("TransportRuntime.".concat("SQLiteEventStore"), "Storing event with priority=" + enumC7515c + ", name=" + str + " for destination " + str2);
        ((Long) c10945g.m20321e(new C10725d(c10945g, c8541b, c8540a, 6))).getClass();
        c10052a.f41095a.m20065g(c8541b, 1, false);
        return null;
    }

    @Override // h00.InterfaceC5261t
    /* JADX INFO: renamed from: f */
    public void mo535f(InterfaceC5262u interfaceC5262u) {
        if (!(interfaceC5262u instanceof C1385s0)) {
            throw new IllegalArgumentException("KDF parameters required for generator");
        }
        C1385s0 c1385s0 = (C1385s0) interfaceC5262u;
        this.f30698c = c1385s0.f5647b;
        this.f30699d = c1385s0.f5646a;
    }

    @Override // p430rr.InterfaceC9137y
    /* JADX INFO: renamed from: g */
    public void mo15556g(C8668t1 c8668t1, EnumC9131x enumC9131x, Metadata metadata) {
        AbstractC10805b.m20142c();
        try {
            AbstractC10805b.m20140a();
            m15559k(c8668t1, metadata);
            AbstractC10805b.f43109a.getClass();
        } catch (Throwable th2) {
            try {
                AbstractC10805b.f43109a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5261t
    /* JADX INFO: renamed from: h */
    public int mo537h(int i11, byte[] bArr) {
        ?? r1 = this.f30697b;
        if (bArr.length - i11 < 0) {
            throw new C5231c0("output buffer too small");
        }
        r1.reset();
        int iMo11228i = r1.mo11228i();
        if (i11 > ((long) iMo11228i) * SeslTokenColorPrimitives.basic_token_gray_white) {
            throw new IllegalArgumentException("Output length too large");
        }
        byte[] bArr2 = new byte[4];
        int i12 = 1;
        int i13 = i11;
        int i14 = 0;
        while (i13 > 0) {
            AbstractC1064d.m2616D(i12, bArr2);
            byte[] bArr3 = (byte[]) this.f30698c;
            r1.mo11227e(0, bArr3.length, bArr3);
            r1.mo11227e(0, 4, bArr2);
            byte[] bArr4 = (byte[]) this.f30699d;
            if (bArr4 != null) {
                r1.mo11227e(0, bArr4.length, bArr4);
            }
            if (i13 < iMo11228i) {
                byte[] bArr5 = new byte[iMo11228i];
                r1.mo11225c(0, bArr5);
                System.arraycopy(bArr5, 0, bArr, i14, i13);
                return i11;
            }
            r1.mo11225c(i14, bArr);
            i14 += iMo11228i;
            i13 -= iMo11228i;
            i12++;
        }
        return i11;
    }

    /* JADX INFO: renamed from: i */
    public C8541b m15557i() {
        String strConcat = ((String) this.f30697b) == null ? " backendName" : "";
        if (((EnumC7515c) this.f30699d) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new C8541b((String) this.f30697b, (byte[]) this.f30698c, (EnumC7515c) this.f30699d);
        }
        throw new IllegalStateException("Missing required properties:".concat(strConcat));
    }

    /* JADX INFO: renamed from: j */
    public C8649n0 m15558j() {
        return new C8649n0((List) this.f30697b, (C8606a) this.f30698c, this.f30699d);
    }

    /* JADX INFO: renamed from: k */
    public void m15559k(C8668t1 c8668t1, Metadata metadata) {
        C9119v c9119v = (C9119v) this.f30699d;
        C8660r c8660r = c9119v.f37772q.f36305a;
        c9119v.f37769n.getClass();
        if (c8660r == null) {
            c8660r = null;
        }
        if (c8668t1.f36460a == EnumC8665s1.CANCELLED && c8660r != null && c8660r.m17825b()) {
            c8668t1 = c9119v.f37770o.m18401a();
            metadata = new Metadata();
        }
        AbstractC10805b.m20141b();
        c9119v.f37766k.execute(new C9105t(this, c8668t1, metadata));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: m */
    public Object m15560m(long j11, long j12, AbstractC9529c abstractC9529c) {
        C10634a c10634a;
        long j13;
        if (abstractC9529c instanceof C10634a) {
            c10634a = (C10634a) abstractC9529c;
            int i11 = c10634a.f42490s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10634a.f42490s = i11 - Integer.MIN_VALUE;
            } else {
                c10634a = new C10634a(this, abstractC9529c);
            }
        } else {
            c10634a = new C10634a(this, abstractC9529c);
        }
        C10634a c10634a2 = c10634a;
        Object objM19954w0 = c10634a2.f42488e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10634a2.f42490s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM19954w0);
            C10638e c10638e = (C10638e) this.f30697b;
            C10638e c10638e2 = null;
            if (c10638e != null && c10638e.f22173Y) {
                c10638e2 = (C10638e) AbstractC1426f.m3126k(c10638e);
            }
            C10638e c10638e3 = c10638e2;
            if (c10638e3 != null) {
                c10634a2.f42490s = 1;
                objM19954w0 = c10638e3.m19954w0(j11, j12, c10634a2);
                if (objM19954w0 == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                j13 = 0;
            }
            return new C10653n(j13);
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(objM19954w0);
        j13 = ((C10653n) objM19954w0).f42534a;
        return new C10653n(j13);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public Object m15561n(long j11, AbstractC9529c abstractC9529c) {
        C10635b c10635b;
        long j12;
        if (abstractC9529c instanceof C10635b) {
            c10635b = (C10635b) abstractC9529c;
            int i11 = c10635b.f42493s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10635b.f42493s = i11 - Integer.MIN_VALUE;
            } else {
                c10635b = new C10635b(this, abstractC9529c);
            }
        } else {
            c10635b = new C10635b(this, abstractC9529c);
        }
        Object objM19956y0 = c10635b.f42491e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10635b.f42493s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM19956y0);
            C10638e c10638e = (C10638e) this.f30697b;
            C10638e c10638e2 = null;
            if (c10638e != null && c10638e.f22173Y) {
                c10638e2 = (C10638e) AbstractC1426f.m3126k(c10638e);
            }
            if (c10638e2 != null) {
                c10635b.f42493s = 1;
                objM19956y0 = c10638e2.m19956y0(j11, c10635b);
                if (objM19956y0 == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                j12 = 0;
            }
            return new C10653n(j12);
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(objM19956y0);
        j12 = ((C10653n) objM19956y0).f42534a;
        return new C10653n(j12);
    }

    /* JADX INFO: renamed from: o */
    public void m15562o() throws C7886d {
        String strM18613a;
        Bundle bundle;
        C7568f c7568f;
        ((C1106b) this.f30697b).m2770e("getPlatformConfiguration");
        if (System.currentTimeMillis() > ((Context) this.f30699d).getSharedPreferences("scsp.platform.configuration.preferences", 0).getLong("expiredTime", 0L)) {
            String strM167s = AbstractC0073a.m167s(new StringBuilder(), AbstractC8963f.m18253a((C7884b) this.f30698c).f37273b, "/platform-config/v2/configurations");
            C7884b c7884b = (C7884b) this.f30698c;
            HashMap map = new HashMap();
            map.put("User-Agent", (String) c7884b.f32793d);
            AbstractC9460a abstractC9460aM20950a = AbstractC11663a9.m20950a(c7884b.f32790a);
            abstractC9460aM20950a.mo18605a();
            if (!abstractC9460aM20950a.f38888b) {
                abstractC9460aM20950a.mo18606b();
            }
            synchronized (AbstractC9460a.f38886c) {
                strM18613a = ((C9465f) abstractC9460aM20950a.f38887a.f22786d).m18613a();
            }
            if (strM18613a.isEmpty()) {
                throw new C7886d(70000000, "Authorization is invalid.");
            }
            map.put("Authorization", strM18613a);
            if (c7884b.f32791b) {
                Context contextM15613a = AbstractC7286a.m15613a();
                Uri uri = AbstractC7287b.f30821a;
                if ("7d0c5d6752ae6c77f730eb67179c4066c11a6523011a8b00d7b5d36240268d38".equals((String) AbstractC11099hg.m20404a(new C0157t(contextM15613a, 2), "", true).f31666d)) {
                    Bundle bundle2 = Bundle.EMPTY;
                    try {
                        c7568f = new C7568f(contextM15613a.getContentResolver().call(AbstractC7287b.f30821a, "get", "drs_code", new Bundle()));
                    } catch (Throwable th2) {
                        c7568f = new C7568f(bundle2, AbstractC7563a.m16099a(th2));
                    }
                    bundle = (Bundle) c7568f.f31666d;
                } else {
                    bundle = Bundle.EMPTY;
                }
                String string = bundle.getString("drs_code", "");
                if (!AbstractC12036b.m21477d(string)) {
                    Object obj = AbstractC7566d.f31664b.f21324b;
                    Log.i("[SCSPSDK][HeaderSetUp]", "Test with QR Code");
                    map.put("x-sc-drs-code", string);
                }
            }
            String string2 = ((Context) this.f30699d).getSharedPreferences("scsp.platform.configuration.preferences", 0).getString("eTag", "");
            if (!AbstractC12036b.m21477d(string2)) {
                map.put("if-none-match", string2);
            }
            C7884b c7884b2 = (C7884b) this.f30698c;
            c7884b2.getClass();
            C9810a c9810a = new C9810a(map, strM167s, EternalContract.ONEUI_6_0_0, c7884b2.f32790a);
            c9810a.f40252g = "PlatformConfigurationImpl";
            ((InterfaceC9813d) ((C7884b) this.f30698c).f32795f).mo19049a(new C9811b(c9810a), new C6099a(11, this));
        }
    }

    /* JADX INFO: renamed from: p */
    public Object m15563p() {
        long id2 = Thread.currentThread().getId();
        if (id2 == AbstractC9621b.f39747a) {
            return this.f30699d;
        }
        C0976f c0976f = (C0976f) ((AtomicReference) this.f30697b).get();
        int iM2517a = c0976f.m2517a(id2);
        if (iM2517a >= 0) {
            return c0976f.f4111c[iM2517a];
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC7062n m15564q() {
        return ((C7763b) this.f30699d).f32514a.f32512c;
    }

    /* JADX INFO: renamed from: r */
    public ColorStateList m15565r(int i11) {
        int resourceId;
        ColorStateList colorStateListM20680a;
        TypedArray typedArray = (TypedArray) this.f30698c;
        return (!typedArray.hasValue(i11) || (resourceId = typedArray.getResourceId(i11, 0)) == 0 || (colorStateListM20680a = AbstractC11411yc.m20680a((Context) this.f30697b, resourceId)) == null) ? typedArray.getColorStateList(i11) : colorStateListM20680a;
    }

    @Override // mo.InterfaceC7289a
    public void run() {
        C4678k c4678k = (C4678k) this.f30697b;
        C5031p c5031p = (C5031p) this.f30699d;
        Context context = (Context) c5031p.f23749e;
        if (C5031p.m12478f(c5031p)) {
            if (!AbstractC10237q7.m19501d(context, "appVersionForInit")) {
                AbstractC10237q7.m19505h(context, c4678k);
                AbstractC10237q7.m19504g(context, c4678k);
            }
            Application application = (Application) this.f30698c;
            EnumC4006c enumC4006c = EnumC4006c.SEND_PREVIOUS_REGISTRATION_INFO;
            Trace.beginSection("RegisterLogSender sendLog");
            C0726b0 c0726b0 = new C0726b0(application, c4678k, enumC4006c);
            for (Map.Entry<String, ?> entry : application.getSharedPreferences(AbstractC10227p7.m19490a("SATerms"), 0).getAll().entrySet()) {
                String key = entry.getKey();
                long jLongValue = ((Long) entry.getValue()).longValue();
                AbstractC10217o7.m19475a("Send previous agreement, timestamp : " + jLongValue);
                C3977g c3977gM11415i = C3977g.m11415i();
                C4005b c4005b = new C4005b(key, jLongValue, new C4004a(c0726b0, key, jLongValue));
                c3977gM11415i.getClass();
                C3977g.m11414h(c4005b);
            }
            EnumC4006c enumC4006c2 = (EnumC4006c) c0726b0.f3522e;
            if (enumC4006c2 != EnumC4006c.SEND_PREVIOUS_REGISTRATION_INFO) {
                if (AbstractC12344cc.f46649a >= 2) {
                    AbstractC10217o7.m19475a("Send broadcast for " + enumC4006c2.m11446a() + ", tid : 414-399-1005648");
                    Intent intent = new Intent();
                    intent.setPackage("com.sec.android.diagmonagent");
                    intent.setAction(enumC4006c2.m11446a());
                    intent.putExtra(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.TID, "414-399-1005648");
                    intent.putExtra("agree", false);
                    if (enumC4006c2 == EnumC4006c.DELETE_SENSITIVE_APP_DATA) {
                        ArrayList<Integer> arrayList = new ArrayList<>();
                        arrayList.add(10);
                        arrayList.add(11);
                        intent.putIntegerArrayListExtra("event_type", arrayList);
                    }
                    application.sendBroadcast(intent);
                    if (AbstractC12344cc.f46649a == 2) {
                        ((C13145b) AbstractC3294c.m10009b(application, 2, c4678k)).f48372f = true;
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                AbstractC10217o7.m19475a("Send agreement, timestamp : " + jCurrentTimeMillis);
                C3977g c3977gM11415i2 = C3977g.m11415i();
                String str = (String) c0726b0.f3521d;
                C4005b c4005b2 = new C4005b(str, jCurrentTimeMillis, new C4004a(c0726b0, str, jCurrentTimeMillis));
                c3977gM11415i2.getClass();
                C3977g.m11414h(c4005b2);
            }
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: s */
    public Drawable m15566s(int i11) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f30698c;
        return (!typedArray.hasValue(i11) || (resourceId = typedArray.getResourceId(i11, 0)) == 0) ? typedArray.getDrawable(i11) : AbstractC11227oc.m20516a((Context) this.f30697b, resourceId);
    }

    /* JADX INFO: renamed from: t */
    public Drawable m15567t(int i11) {
        int resourceId;
        Drawable drawableM19803d;
        if (!((TypedArray) this.f30698c).hasValue(i11) || (resourceId = ((TypedArray) this.f30698c).getResourceId(i11, 0)) == 0) {
            return null;
        }
        C10596u c10596uM19902a = C10596u.m19902a();
        Context context = (Context) this.f30697b;
        synchronized (c10596uM19902a) {
            drawableM19803d = c10596uM19902a.f42337a.m19803d(context, resourceId, true);
        }
        return drawableM19803d;
    }

    public String toString() {
        switch (this.f30696a) {
            case 12:
                C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
                c0468m0M22073b.m1372j((List) this.f30697b, "addrs");
                c0468m0M22073b.m1372j((C8606a) this.f30698c, "attrs");
                c0468m0M22073b.m1372j(Arrays.deepToString((Object[][]) this.f30699d), "customOptions");
                return c0468m0M22073b.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public Typeface m15568u(int i11, int i12, C10567o0 c10567o0) {
        int resourceId = ((TypedArray) this.f30698c).getResourceId(i11, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f30699d) == null) {
            this.f30699d = new TypedValue();
        }
        Context context = (Context) this.f30697b;
        TypedValue typedValue = (TypedValue) this.f30699d;
        ThreadLocal threadLocal = AbstractC6559k.f28705a;
        if (context.isRestricted()) {
            return null;
        }
        return AbstractC6559k.m14613b(context, resourceId, typedValue, i12, c10567o0, true, false);
    }

    /* JADX INFO: renamed from: v */
    public Object m15569v(C8473c c8473c) {
        Object[][] objArr = (Object[][]) this.f30699d;
        for (int i11 = 0; i11 < objArr.length; i11++) {
            if (c8473c.equals(objArr[i11][0])) {
                return objArr[i11][1];
            }
        }
        return c8473c.f35951b;
    }

    /* JADX INFO: renamed from: w */
    public long m15570w() {
        return ((C7763b) this.f30699d).f32514a.f32513d;
    }

    /* JADX INFO: renamed from: x */
    public C8547h m15571x(C7514b c7514b, InterfaceC7516d interfaceC7516d) {
        Set set = (Set) this.f30697b;
        if (set.contains(c7514b)) {
            return new C8547h((C8541b) this.f30698c, c7514b, interfaceC7516d, (C8548i) this.f30699d);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c7514b, set));
    }

    /* JADX INFO: renamed from: y */
    public File m15572y(Context context) {
        ((C7539a) this.f30698c).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("pl_droidsonroids_gif"));
    }

    /* JADX INFO: renamed from: z */
    public boolean m15573z(CharSequence charSequence, int i11, int i12, C7812s c7812s) {
        if ((c7812s.f32625c & 3) == 0) {
            InterfaceC7798e interfaceC7798e = (InterfaceC7798e) this.f30699d;
            C8119a c8119aM16550b = c7812s.m16550b();
            int iM11258a = c8119aM16550b.m11258a(8);
            if (iM11258a != 0) {
                ((ByteBuffer) c8119aM16550b.f20443d).getShort(iM11258a + c8119aM16550b.f20440a);
            }
            C7796c c7796c = (C7796c) interfaceC7798e;
            c7796c.getClass();
            ThreadLocal threadLocal = C7796c.f32589b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb2 = (StringBuilder) threadLocal.get();
            sb2.setLength(0);
            while (i11 < i12) {
                sb2.append(charSequence.charAt(i11));
                i11++;
            }
            TextPaint textPaint = c7796c.f32590a;
            String string = sb2.toString();
            int i13 = AbstractC7142e.f30404a;
            boolean zHasGlyph = textPaint.hasGlyph(string);
            int i14 = c7812s.f32625c & 4;
            c7812s.f32625c = zHasGlyph ? i14 | 2 : i14 | 1;
        }
        return (c7812s.f32625c & 3) == 2;
    }

    public C7238b(InterfaceC5263v interfaceC5263v) {
        this.f30696a = 7;
        this.f30697b = interfaceC5263v;
    }

    public /* synthetic */ C7238b(Object obj, Object obj2, Object obj3, int i11) {
        this.f30696a = i11;
        this.f30697b = obj;
        this.f30698c = obj2;
        this.f30699d = obj3;
    }

    public C7238b(C7884b c7884b) {
        this.f30696a = 11;
        this.f30697b = new C1106b("PlatformConfigurationImpl");
        this.f30698c = c7884b;
        this.f30699d = AbstractC7286a.m15613a();
    }

    public C7238b(int i11) {
        this.f30696a = i11;
        switch (i11) {
            case 8:
                this.f30699d = new C10736h(16);
                break;
            case 16:
                this.f30697b = new WeakHashMap();
                this.f30698c = new WeakHashMap();
                this.f30699d = new WeakHashMap();
                break;
            case 22:
                this.f30697b = new AtomicReference(AbstractC0977g.f4112a);
                this.f30698c = new Object();
                break;
            case 24:
                this.f30697b = new HashMap();
                this.f30698c = new HashMap();
                this.f30699d = C10143i.f41204c;
                break;
            case 29:
                this.f30698c = new C0069z0(28, this);
                break;
            default:
                C7539a c7539a = new C7539a(11);
                C7247b c7247b = new C7247b(11);
                this.f30697b = new HashSet();
                this.f30698c = c7539a;
                this.f30699d = c7247b;
                break;
        }
    }

    public C7238b(C7522b c7522b) {
        this.f30696a = 2;
        this.f30697b = c7522b;
        this.f30698c = null;
        this.f30699d = null;
    }

    public C7238b(InterfaceC9205j classifierDescriptor, List arguments, C7238b c7238b) {
        this.f30696a = 20;
        AbstractC6405j.m14278f(classifierDescriptor, "classifierDescriptor");
        AbstractC6405j.m14278f(arguments, "arguments");
        this.f30697b = classifierDescriptor;
        this.f30698c = arguments;
        this.f30699d = c7238b;
    }

    public C7238b(C7763b c7763b) {
        this.f30696a = 3;
        this.f30699d = c7763b;
        this.f30697b = new C0009b(29, this);
    }

    public C7238b(Context context, TypedArray typedArray) {
        this.f30696a = 28;
        this.f30697b = context;
        this.f30698c = typedArray;
    }

    public C7238b(C5479h argumentRange, List[] listArr, Method method) {
        this.f30696a = 1;
        AbstractC6405j.m14278f(argumentRange, "argumentRange");
        this.f30697b = argumentRange;
        this.f30698c = listArr;
        this.f30699d = method;
    }

    public C7238b(C10358s c10358s) {
        this.f30696a = 25;
        this.f30697b = C10342c.m19601b();
        this.f30698c = C10342c.m19601b();
        this.f30699d = c10358s;
    }

    public C7238b(C5031p c5031p, C4678k c4678k, Application application) {
        this.f30696a = 26;
        this.f30699d = c5031p;
        this.f30697b = c4678k;
        this.f30698c = application;
    }

    public C7238b(C0726b0 c0726b0, C7539a c7539a, C7796c c7796c, Set set) {
        this.f30696a = 4;
        this.f30697b = c7539a;
        this.f30698c = c0726b0;
        this.f30699d = c7796c;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m15543D(str, 0, str.length(), 1, true, new C1106b(str, 3));
        }
    }

    public C7238b(C7788s c7788s, C7238b c7238b) {
        this.f30696a = 15;
        this.f30697b = c7788s;
        this.f30698c = c7238b;
        this.f30699d = c7788s.f32555a;
    }

    public C7238b(C9119v c9119v, AbstractC8618d abstractC8618d) {
        this.f30696a = 18;
        this.f30699d = c9119v;
        AbstractC12580pf.m22112i(abstractC8618d, "observer");
        this.f30697b = abstractC8618d;
    }

    public C7238b(List list, C8606a c8606a, Object[][] objArr) {
        this.f30696a = 12;
        AbstractC12580pf.m22112i(list, "addresses are not set");
        this.f30697b = list;
        AbstractC12580pf.m22112i(c8606a, "attrs");
        this.f30698c = c8606a;
        AbstractC12580pf.m22112i(objArr, "customOptions");
        this.f30699d = objArr;
    }
}
