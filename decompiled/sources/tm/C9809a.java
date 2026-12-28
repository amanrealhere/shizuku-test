package tm;

import a10.C0009b;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.Trace;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.picker.widget.SeslDatePicker;
import androidx.picker.widget.SeslDatePickerSpinnerLayout;
import androidx.picker.widget.SeslNumberPicker;
import androidx.sqlite.p018db.SupportSQLiteQuery;
import aq.C0726b0;
import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1384s;
import c10.C1402y;
import ca.C1610h;
import ca.C1615m;
import com.samsung.android.app.SmartCaptureApplication;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.sec.spac.core.data.local.C3394s;
import com.sec.spac.core.data.local.C3396t;
import com.sec.spac.core.data.local.C3398u;
import com.sec.spac.core.data.local.p075db.dao.KeyDao;
import com.sec.spac.core.data.local.p075db.model.KeyModel;
import com.sec.spac.core.infra.storage.C3408e;
import com.sec.spac.shaded.google.protobuf.AbstractC3426a;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3499s0;
import com.sec.spac.shaded.google.protobuf.C3512w;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fr.AbstractC4840c;
import g10.C5031p;
import h00.InterfaceC5267z;
import j20.AbstractC6005h;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0153r;
import p008a7.C0155s;
import p023b0.AbstractC0963g;
import p023b0.AbstractC0965i;
import p023b0.C0962f;
import p040c0.AbstractC1301s;
import p040c0.C1308v0;
import p040c0.InterfaceC1312x0;
import p083d4.AbstractC3883i0;
import p083d4.AbstractC3898n0;
import p083d4.C3863b1;
import p083d4.C3896m1;
import p083d4.C3899n1;
import p083d4.InterfaceC3894m;
import p088d9.C3977g;
import p099dq.AbstractC4012c;
import p140f6.InterfaceC4622a;
import p143f9.C4678k;
import p143f9.InterfaceC4677j;
import p172g9.C5107j;
import p186h6.C5329e;
import p191hb.C5374f;
import p215i9.C5664a;
import p215i9.C5666c;
import p225iw.C5885q;
import p228j.C5951m0;
import p228j.LayoutInflaterFactory2C5937f0;
import p233j4.C6042b;
import p233j4.InterfaceC6045c;
import p259k9.BinderC6335h;
import p259k9.C6328a;
import p259k9.C6334g;
import p259k9.C6337j;
import p259k9.C6338k;
import p271kx.InterfaceC6454n;
import p278l5.C6605n0;
import p278l5.InterfaceC6610s;
import p278l5.InterfaceC6612u;
import p301m3.C7141d;
import p305m7.BinderC7227p;
import p305m7.InterfaceC7216e;
import p305m7.InterfaceC7225n;
import p318n7.C7505k;
import p318n7.C7506l;
import p403qr.InterfaceC8685z0;
import p419r9.AbstractC8926c;
import p432rv.InterfaceC9216o0;
import p464u.InterfaceC9945i;
import p464u.MenuC9947k;
import p474u9.AbstractC10217o7;
import p474u9.AbstractC10237q7;
import p474u9.AbstractC10256s6;
import p491v.AbstractC10515d4;
import p494v2.InterfaceC10641b;
import p522w9.AbstractC11061fg;
import p522w9.AbstractC11190md;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import r00.C8818a;
import ru.EnumC9174a;
import su.AbstractC9529c;
import t00.C9699a;

/* JADX INFO: renamed from: tm.a */
/* JADX INFO: loaded from: classes2.dex */
public class C9809a implements InterfaceC1312x0, InterfaceC5267z, InterfaceC8685z0, SupportSQLiteQuery, InterfaceC4677j, InterfaceC3894m, InterfaceC9945i, InterfaceC6045c, InterfaceC6454n, InterfaceC6612u, InterfaceC6610s, InterfaceC7225n, InterfaceC9216o0 {

    /* JADX INFO: renamed from: c */
    public static C9809a f40243c;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40244a;

    /* JADX INFO: renamed from: b */
    public Object f40245b;

    public /* synthetic */ C9809a(int i11, Object obj) {
        this.f40244a = i11;
        this.f40245b = obj;
    }

    /* JADX INFO: renamed from: y */
    public static C9809a m19033y() {
        if (f40243c == null) {
            AbstractC10237q7.m19506i("call after setConfiguration() method");
            if (Build.TYPE.equals("user")) {
                synchronized (C9809a.class) {
                    try {
                        if (f40243c == null) {
                            f40243c = new C9809a((SmartCaptureApplication) null, (C4678k) null);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        return f40243c;
    }

    /* JADX INFO: renamed from: A */
    public void m19034A(int i11) {
        ((C3899n1) this.f40245b).f20465a.hide(i11 & (-9));
    }

    /* JADX INFO: renamed from: B */
    public void m19035B(HashMap map) {
        AbstractC10217o7.m19475a("sendLog");
        try {
            C5031p c5031p = (C5031p) this.f40245b;
            c5031p.getClass();
            Trace.beginAsyncSection("Tracker SendLog SingleThreadExecutor", 1468411569);
            C3977g c3977gM11415i = C3977g.m11415i();
            C9699a c9699a = new C9699a(5, c5031p, map);
            c3977gM11415i.getClass();
            C3977g.m11414h(c9699a);
            Trace.endAsyncSection("Tracker SendLog SingleThreadExecutor", 1468411569);
        } catch (NullPointerException unused) {
        }
    }

    /* JADX INFO: renamed from: C */
    public void m19036C(int i11, Bundle bundle, Messenger messenger) throws RemoteException {
        Message messageObtain = Message.obtain();
        messageObtain.what = i11;
        messageObtain.arg1 = 1;
        if (bundle != null) {
            messageObtain.setData(bundle);
        }
        messageObtain.replyTo = messenger;
        ((Messenger) this.f40245b).send(messageObtain);
    }

    /* JADX INFO: renamed from: D */
    public void m19037D(int i11) {
        AbstractC1064d.m2615C(i11, 20, (byte[]) this.f40245b);
    }

    /* JADX INFO: renamed from: E */
    public void m19038E(int i11) {
        AbstractC1064d.m2615C(i11, 0, (byte[]) this.f40245b);
    }

    /* JADX INFO: renamed from: F */
    public void m19039F(long j11) {
        AbstractC1064d.m2629Q(j11, 8, (byte[]) this.f40245b);
    }

    /* JADX INFO: renamed from: G */
    public void m19040G(int i11) {
        AbstractC1064d.m2615C(i11, 24, (byte[]) this.f40245b);
    }

    /* JADX INFO: renamed from: H */
    public void m19041H(int i11) {
        AbstractC1064d.m2615C(i11, 28, (byte[]) this.f40245b);
    }

    /* JADX INFO: renamed from: I */
    public void m19042I(int i11) {
        byte[] bArr = (byte[]) this.f40245b;
        AbstractC1064d.m2615C(i11, 16, bArr);
        Arrays.fill(bArr, 20, bArr.length, (byte) 0);
    }

    @Override // p464u.InterfaceC9945i
    /* JADX INFO: renamed from: a */
    public void mo13587a(MenuC9947k menuC9947k) {
        C5951m0 c5951m0 = (C5951m0) this.f40245b;
        Window.Callback callback = c5951m0.f26725b;
        if (c5951m0.f26724a.f42434a.m723r()) {
            callback.onPanelClosed(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, menuC9947k);
        } else if (callback.onPreparePanel(0, null, menuC9947k)) {
            callback.onMenuOpened(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, menuC9947k);
        }
    }

    @Override // p143f9.InterfaceC4677j
    public void accept(Object obj, Object obj2) {
        switch (this.f40244a) {
            case 17:
                C1610h c1610h = (C1610h) obj2;
                C5664a c5664a = (C5664a) ((C5666c) obj).m3606q();
                C5107j c5107j = (C5107j) this.f40245b;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(c5664a.f37126i);
                AbstractC8926c.m18195c(parcelObtain, c5107j);
                try {
                    c5664a.f37125h.transact(1, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    c1610h.f6535a.m3463h(null);
                    return;
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            default:
                BinderC6335h binderC6335h = new BinderC6335h(1, (C1610h) obj2);
                C6334g c6334g = (C6334g) ((C6338k) obj).m3606q();
                C6328a c6328a = (C6328a) this.f40245b;
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(c6334g.f37126i);
                AbstractC8926c.m18196d(parcelObtain2, binderC6335h);
                AbstractC8926c.m18195c(parcelObtain2, c6328a);
                AbstractC8926c.m18196d(parcelObtain2, null);
                c6334g.m18190m(parcelObtain2, 2);
                return;
        }
    }

    @Override // p464u.InterfaceC9945i
    /* JADX INFO: renamed from: b */
    public boolean mo13588b(MenuC9947k menuC9947k, MenuItem menuItem) {
        return false;
    }

    @Override // p403qr.InterfaceC8685z0
    /* JADX INFO: renamed from: c */
    public byte[] mo17768c(Object obj) {
        return ((AbstractC3426a) obj).m10433c();
    }

    @Override // p278l5.InterfaceC6610s
    /* JADX INFO: renamed from: d */
    public void mo14681d(boolean z9) {
        C6605n0 c6605n0 = (C6605n0) this.f40245b;
        c6605n0.m14674g(z9);
        SeslNumberPicker seslNumberPicker = c6605n0.f28885j;
        SeslNumberPicker seslNumberPicker2 = c6605n0.f28884i;
        if (c6605n0.f28900y == z9 || z9) {
            return;
        }
        if (seslNumberPicker2.f2405a.f2491k0) {
            seslNumberPicker2.setEditTextMode(false);
        }
        if (seslNumberPicker.f2405a.f2491k0) {
            seslNumberPicker.setEditTextMode(false);
        }
    }

    @Override // p040c0.InterfaceC1312x0
    /* JADX INFO: renamed from: f */
    public long mo2251f(AbstractC1301s abstractC1301s, AbstractC1301s abstractC1301s2, AbstractC1301s abstractC1301s3) {
        return ((C0726b0) this.f40245b).mo2251f(abstractC1301s, abstractC1301s2, abstractC1301s3);
    }

    @Override // p040c0.InterfaceC1312x0
    /* JADX INFO: renamed from: g */
    public boolean mo3032g() {
        ((C0726b0) this.f40245b).getClass();
        return false;
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteQuery
    /* JADX INFO: renamed from: h */
    public void mo274h(InterfaceC4622a interfaceC4622a) {
        C5329e c5329e = (C5329e) this.f40245b;
        int length = c5329e.f24710d.length;
        for (int i11 = 1; i11 < length; i11++) {
            int i12 = c5329e.f24710d[i11];
            if (i12 == 1) {
                interfaceC4622a.bindLong(i11, c5329e.f24711e[i11]);
            } else if (i12 == 2) {
                interfaceC4622a.bindDouble(i11, c5329e.f24712f[i11]);
            } else if (i12 == 3) {
                String str = c5329e.f24713s[i11];
                AbstractC6405j.m14275c(str);
                interfaceC4622a.bindString(i11, str);
            } else if (i12 == 4) {
                byte[] bArr = c5329e.f24708H[i11];
                AbstractC6405j.m14275c(bArr);
                interfaceC4622a.bindBlob(i11, bArr);
            } else if (i12 == 5) {
                interfaceC4622a.bindNull(i11);
            }
        }
    }

    @Override // h00.InterfaceC5267z
    /* JADX INFO: renamed from: i */
    public AbstractC1333b mo11006i(ByteArrayInputStream byteArrayInputStream) throws IOException {
        boolean z9;
        C1384s c1384s = (C1384s) this.f40245b;
        int i11 = byteArrayInputStream.read();
        if (i11 < 0) {
            throw new EOFException();
        }
        if (i11 == 0) {
            throw new IOException("Sender's public key invalid.");
        }
        if (i11 == 2 || i11 == 3) {
            z9 = true;
        } else {
            if (i11 != 4 && i11 != 6 && i11 != 7) {
                throw new IOException("Sender's public key has invalid point encoding 0x" + Integer.toString(i11, 16));
            }
            z9 = false;
        }
        AbstractC6005h abstractC6005h = c1384s.f5640a;
        int iMo13767k = abstractC6005h.mo13767k();
        if (!z9) {
            iMo13767k *= 2;
        }
        int i12 = iMo13767k + 1;
        byte[] bArr = new byte[i12];
        bArr[0] = (byte) i11;
        int i13 = i12 - 1;
        if (AbstractC10256s6.m19526c(byteArrayInputStream, bArr, 1, i13) == i13) {
            return new C1402y(abstractC6005h.m13765g(bArr), c1384s);
        }
        throw new EOFException();
    }

    @Override // p040c0.InterfaceC1312x0
    /* JADX INFO: renamed from: j */
    public AbstractC1301s mo2258j(AbstractC1301s abstractC1301s, AbstractC1301s abstractC1301s2, AbstractC1301s abstractC1301s3) {
        return ((C0726b0) this.f40245b).mo2258j(abstractC1301s, abstractC1301s2, abstractC1301s3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public Object m19043k(KeyModel keyModel, AbstractC9529c abstractC9529c) {
        C3398u c3398u;
        if (abstractC9529c instanceof C3398u) {
            c3398u = (C3398u) abstractC9529c;
            int i11 = c3398u.f19062s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3398u.f19062s = i11 - Integer.MIN_VALUE;
            } else {
                c3398u = new C3398u(this, abstractC9529c);
            }
        } else {
            c3398u = new C3398u(this, abstractC9529c);
        }
        Object objInsert = c3398u.f19060e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3398u.f19062s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInsert);
            KeyDao keyDao = (KeyDao) this.f40245b;
            c3398u.f19062s = 1;
            objInsert = keyDao.insert(keyModel, c3398u);
            if (objInsert == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objInsert);
        }
        AbstractC4012c.m11451c("KeyLocalDataSource", "insert - long: " + ((Number) objInsert).longValue());
        return objInsert;
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteQuery
    /* JADX INFO: renamed from: l */
    public String mo278l() {
        return ((C5329e) this.f40245b).f24716b;
    }

    @Override // p271kx.InterfaceC6454n
    public void lock() {
        ((ReentrantLock) this.f40245b).lock();
    }

    @Override // p305m7.InterfaceC7225n
    /* JADX INFO: renamed from: m */
    public void mo43m(IInterface iInterface, BinderC7227p binderC7227p) {
        C0155s c0155s = (C0155s) this.f40245b;
        C7506l c7506l = new C7506l();
        c7506l.f31367a = new C7505k(c0155s);
        ((InterfaceC7216e) iInterface).mo15526B(binderC7227p, AbstractC11061fg.m20385a(c7506l));
    }

    @Override // p403qr.InterfaceC8685z0
    /* JADX INFO: renamed from: n */
    public Object mo17775n(byte[] bArr) {
        try {
            InterfaceC3456h1 interfaceC3456h1 = (InterfaceC3456h1) ((AbstractC3455h0) ((AbstractC3426a) this.f40245b)).mo2151g(EnumC3451g0.GET_PARSER);
            C3512w c3512w = AbstractC4840c.f23198a;
            C3447f0 c3447f0 = (C3447f0) interfaceC3456h1;
            c3447f0.getClass();
            AbstractC3455h0 abstractC3455h0M10573p = AbstractC3455h0.m10573p(c3447f0.f19198a, bArr, bArr.length, c3512w);
            C3447f0.m10531a(abstractC3455h0M10573p);
            return abstractC3455h0M10573p;
        } catch (C3499s0 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    @Override // p040c0.InterfaceC1312x0
    /* JADX INFO: renamed from: o */
    public AbstractC1301s mo318o(long j11, AbstractC1301s abstractC1301s, AbstractC1301s abstractC1301s2, AbstractC1301s abstractC1301s3) {
        return ((C0726b0) this.f40245b).mo318o(j11, abstractC1301s, abstractC1301s2, abstractC1301s3);
    }

    @Override // p233j4.InterfaceC6045c
    /* JADX INFO: renamed from: q */
    public Object mo13856q(C6042b c6042b) {
        return ((Function1) this.f40245b).invoke(c6042b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: r */
    public Object m19044r(AbstractC9529c abstractC9529c) {
        C3394s c3394s;
        if (abstractC9529c instanceof C3394s) {
            c3394s = (C3394s) abstractC9529c;
            int i11 = c3394s.f19052s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3394s.f19052s = i11 - Integer.MIN_VALUE;
            } else {
                c3394s = new C3394s(this, abstractC9529c);
            }
        } else {
            c3394s = new C3394s(this, abstractC9529c);
        }
        Object objDeleteAll = c3394s.f19050e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3394s.f19052s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objDeleteAll);
            KeyDao keyDao = (KeyDao) this.f40245b;
            c3394s.f19052s = 1;
            objDeleteAll = keyDao.deleteAll(c3394s);
            if (objDeleteAll == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objDeleteAll);
        }
        AbstractC4012c.m11451c("KeyLocalDataSource", "deleteAll - count: " + ((Number) objDeleteAll).intValue());
        return objDeleteAll;
    }

    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public C3896m1 mo49s(View view, C3896m1 c3896m1) {
        boolean z9;
        C3896m1 c3896m1Mo11247b;
        boolean z11;
        View view2;
        int iM11312d = c3896m1.m11312d();
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) this.f40245b;
        Context context = layoutInflaterFactory2C5937f0.f26633L;
        int iM11312d2 = c3896m1.m11312d();
        ActionBarContextView actionBarContextView = layoutInflaterFactory2C5937f0.f26657l2;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z9 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutInflaterFactory2C5937f0.f26657l2.getLayoutParams();
            boolean z12 = true;
            if (layoutInflaterFactory2C5937f0.f26657l2.isShown()) {
                if (layoutInflaterFactory2C5937f0.f26643S2 == null) {
                    layoutInflaterFactory2C5937f0.f26643S2 = new Rect();
                    layoutInflaterFactory2C5937f0.f26644T2 = new Rect();
                }
                Rect rect = layoutInflaterFactory2C5937f0.f26643S2;
                Rect rect2 = layoutInflaterFactory2C5937f0.f26644T2;
                rect.set(c3896m1.m11310b(), c3896m1.m11312d(), c3896m1.m11311c(), c3896m1.m11309a());
                AbstractC10515d4.m19804a(layoutInflaterFactory2C5937f0.f26662q2, rect, rect2);
                int i11 = rect.top;
                int i12 = rect.left;
                int i13 = rect.right;
                ViewGroup viewGroup = layoutInflaterFactory2C5937f0.f26662q2;
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                C3896m1 c3896m1M11290a = AbstractC3883i0.m11290a(viewGroup);
                int iM11310b = c3896m1M11290a == null ? 0 : c3896m1M11290a.m11310b();
                int iM11311c = c3896m1M11290a == null ? 0 : c3896m1M11290a.m11311c();
                if (marginLayoutParams.topMargin == i11 && marginLayoutParams.leftMargin == i12 && marginLayoutParams.rightMargin == i13) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i11;
                    marginLayoutParams.leftMargin = i12;
                    marginLayoutParams.rightMargin = i13;
                    z11 = true;
                }
                if (i11 <= 0 || layoutInflaterFactory2C5937f0.f26664s2 != null) {
                    View view3 = layoutInflaterFactory2C5937f0.f26664s2;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i14 = marginLayoutParams2.height;
                        int i15 = marginLayoutParams.topMargin;
                        if (i14 != i15 || marginLayoutParams2.leftMargin != iM11310b || marginLayoutParams2.rightMargin != iM11311c) {
                            marginLayoutParams2.height = i15;
                            marginLayoutParams2.leftMargin = iM11310b;
                            marginLayoutParams2.rightMargin = iM11311c;
                            layoutInflaterFactory2C5937f0.f26664s2.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view4 = new View(context);
                    layoutInflaterFactory2C5937f0.f26664s2 = view4;
                    view4.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iM11310b;
                    layoutParams.rightMargin = iM11311c;
                    layoutInflaterFactory2C5937f0.f26662q2.addView(layoutInflaterFactory2C5937f0.f26664s2, -1, layoutParams);
                }
                View view5 = layoutInflaterFactory2C5937f0.f26664s2;
                z12 = view5 != null;
                if (z12 && view5.getVisibility() != 0) {
                    View view6 = layoutInflaterFactory2C5937f0.f26664s2;
                    view6.setBackgroundColor((view6.getWindowSystemUiVisibility() & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!layoutInflaterFactory2C5937f0.f26669x2 && z12 && !layoutInflaterFactory2C5937f0.f26650X2) {
                    iM11312d2 = 0;
                }
                layoutInflaterFactory2C5937f0.m13606w();
                View viewFindViewById = layoutInflaterFactory2C5937f0.f26635M.findViewById(android.R.id.content);
                if (viewFindViewById instanceof ContentFrameLayout) {
                    if (viewFindViewById.getPaddingTop() != 0) {
                        marginLayoutParams.topMargin = 0;
                    }
                    if (viewFindViewById.getPaddingRight() != 0) {
                        marginLayoutParams.rightMargin = 0;
                    }
                    if (viewFindViewById.getPaddingLeft() != 0) {
                        marginLayoutParams.leftMargin = 0;
                    }
                }
                ActionBarContextView actionBarContextView2 = layoutInflaterFactory2C5937f0.f26657l2;
                if (actionBarContextView2 != null && (view2 = (View) actionBarContextView2.getParent()) != null) {
                    if (view2.getId() == view2.getContext().getResources().getIdentifier("sesl_floating_toolbar_layout", "id", view2.getContext().getPackageName())) {
                        marginLayoutParams.topMargin = 0;
                        marginLayoutParams.rightMargin = 0;
                        marginLayoutParams.leftMargin = 0;
                    }
                }
                z9 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z9 = false;
            } else {
                z9 = false;
                z12 = false;
            }
            if (z12) {
                layoutInflaterFactory2C5937f0.f26657l2.setLayoutParams(marginLayoutParams);
                View view7 = layoutInflaterFactory2C5937f0.f26664s2;
                if (view7 != null) {
                    ViewGroup.LayoutParams layoutParams2 = view7.getLayoutParams();
                    if (layoutParams2.height != iM11312d2) {
                        layoutParams2.height = iM11312d2;
                        layoutInflaterFactory2C5937f0.f26664s2.setLayoutParams(layoutParams2);
                    }
                }
            }
        }
        View view8 = layoutInflaterFactory2C5937f0.f26664s2;
        if (view8 != null) {
            view8.setVisibility(z9 ? 0 : 8);
        }
        if (iM11312d != iM11312d2) {
            int iM11310b2 = c3896m1.m11310b();
            int iM11311c2 = c3896m1.m11311c();
            int iM11309a = c3896m1.m11309a();
            C3863b1 c3863b1 = new C3863b1(c3896m1);
            c3863b1.mo11250e(C7141d.m15477b(iM11310b2, iM11312d2, iM11311c2, iM11309a));
            c3896m1Mo11247b = c3863b1.mo11247b();
        } else {
            c3896m1Mo11247b = c3896m1;
        }
        return AbstractC3898n0.m11319e(view, c3896m1Mo11247b);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    @Override // p278l5.InterfaceC6612u
    /* JADX INFO: renamed from: t */
    public void mo50t(SeslNumberPicker seslNumberPicker, int i11, int i12) {
        boolean z9;
        boolean z11;
        C0009b c0009b;
        int i13;
        int i14;
        int i15;
        SeslDatePicker seslDatePicker;
        Calendar calendar;
        Calendar calendar2;
        int i16;
        SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = (SeslDatePickerSpinnerLayout) this.f40245b;
        seslDatePickerSpinnerLayout.f2387c.setTimeInMillis(seslDatePickerSpinnerLayout.f2390f.getTimeInMillis());
        if (!seslNumberPicker.equals(seslDatePickerSpinnerLayout.f2382M)) {
            if (seslNumberPicker.equals(seslDatePickerSpinnerLayout.f2383Q)) {
                if ((i11 == 11 && i12 == 0) || (i11 == 0 && i12 == 11)) {
                    seslDatePickerSpinnerLayout.f2387c.set(2, i12);
                } else {
                    seslDatePickerSpinnerLayout.f2387c.add(2, i12 - i11);
                }
                z11 = true;
                z9 = false;
            } else {
                if (!seslNumberPicker.equals(seslDatePickerSpinnerLayout.f2384V1)) {
                    throw new IllegalArgumentException();
                }
                seslDatePickerSpinnerLayout.f2387c.add(1, i12 - i11);
                z9 = true;
            }
            seslDatePickerSpinnerLayout.m1575c(seslDatePickerSpinnerLayout.f2387c.get(1), seslDatePickerSpinnerLayout.f2387c.get(2), seslDatePickerSpinnerLayout.f2387c.get(5));
            if (z9 || z11) {
                seslDatePickerSpinnerLayout.m1584n(false, false, z9, z11);
            }
            c0009b = seslDatePickerSpinnerLayout.f2400q2;
            if (c0009b != null) {
                i13 = seslDatePickerSpinnerLayout.f2390f.get(1);
                i14 = seslDatePickerSpinnerLayout.f2390f.get(2);
                i15 = seslDatePickerSpinnerLayout.f2390f.get(5);
                seslDatePicker = (SeslDatePicker) c0009b.f33b;
                Calendar calendar3 = seslDatePicker.f2337V1;
                calendar = seslDatePicker.f2358i2;
                calendar2 = seslDatePicker.f2356h2;
                calendar3.set(1, i13);
                seslDatePicker.f2337V1.set(2, i14);
                seslDatePicker.f2337V1.set(5, i15);
                i16 = seslDatePicker.f2318G2;
                if (i16 != 1) {
                    if (calendar2.compareTo(calendar) != 0 || seslDatePicker.f2337V1.compareTo(calendar) > 0) {
                        SeslDatePicker.m1557g(calendar, i13, i14, i15);
                    }
                    SeslDatePicker.m1557g(calendar2, i13, i14, i15);
                } else if (i16 != 2) {
                    SeslDatePicker.m1557g(calendar2, i13, i14, i15);
                    SeslDatePicker.m1557g(calendar, i13, i14, i15);
                } else {
                    if (seslDatePicker.f2337V1.compareTo(calendar2) < 0) {
                        SeslDatePicker.m1557g(calendar2, i13, i14, i15);
                    }
                    SeslDatePicker.m1557g(calendar, i13, i14, i15);
                }
                calendar2.after(calendar);
                seslDatePicker.m1569r(false);
                if (seslDatePicker.f2318G2 == 3 && seslDatePicker.f2326M) {
                    seslDatePicker.m1570s(seslDatePicker.getDayOffset(), i13, i14, i15);
                }
                seslDatePicker.m1564l();
            }
        }
        int actualMaximum = seslDatePickerSpinnerLayout.f2387c.getActualMaximum(5);
        if ((i11 == actualMaximum && i12 == 1) || (i11 == 1 && i12 == actualMaximum)) {
            seslDatePickerSpinnerLayout.f2387c.set(5, i12);
        } else {
            seslDatePickerSpinnerLayout.f2387c.add(5, i12 - i11);
        }
        z9 = false;
        z11 = z9;
        seslDatePickerSpinnerLayout.m1575c(seslDatePickerSpinnerLayout.f2387c.get(1), seslDatePickerSpinnerLayout.f2387c.get(2), seslDatePickerSpinnerLayout.f2387c.get(5));
        if (z9) {
            seslDatePickerSpinnerLayout.m1584n(false, false, z9, z11);
        } else {
            seslDatePickerSpinnerLayout.m1584n(false, false, z9, z11);
        }
        c0009b = seslDatePickerSpinnerLayout.f2400q2;
        if (c0009b != null) {
            i13 = seslDatePickerSpinnerLayout.f2390f.get(1);
            i14 = seslDatePickerSpinnerLayout.f2390f.get(2);
            i15 = seslDatePickerSpinnerLayout.f2390f.get(5);
            seslDatePicker = (SeslDatePicker) c0009b.f33b;
            Calendar calendar4 = seslDatePicker.f2337V1;
            calendar = seslDatePicker.f2358i2;
            calendar2 = seslDatePicker.f2356h2;
            calendar4.set(1, i13);
            seslDatePicker.f2337V1.set(2, i14);
            seslDatePicker.f2337V1.set(5, i15);
            i16 = seslDatePicker.f2318G2;
            if (i16 != 1) {
                if (calendar2.compareTo(calendar) != 0) {
                    SeslDatePicker.m1557g(calendar, i13, i14, i15);
                } else {
                    SeslDatePicker.m1557g(calendar, i13, i14, i15);
                }
                SeslDatePicker.m1557g(calendar2, i13, i14, i15);
            } else if (i16 != 2) {
                SeslDatePicker.m1557g(calendar2, i13, i14, i15);
                SeslDatePicker.m1557g(calendar, i13, i14, i15);
            } else {
                if (seslDatePicker.f2337V1.compareTo(calendar2) < 0) {
                    SeslDatePicker.m1557g(calendar2, i13, i14, i15);
                }
                SeslDatePicker.m1557g(calendar, i13, i14, i15);
            }
            calendar2.after(calendar);
            seslDatePicker.m1569r(false);
            if (seslDatePicker.f2318G2 == 3) {
                seslDatePicker.m1570s(seslDatePicker.getDayOffset(), i13, i14, i15);
            }
            seslDatePicker.m1564l();
        }
    }

    public String toString() {
        switch (this.f40244a) {
            case 29:
                StringBuilder sb2 = new StringBuilder();
                C5885q c5885q = (C5885q) this.f40245b;
                sb2.append(c5885q);
                sb2.append(": ");
                sb2.append(((Map) AbstractC11190md.m20489a(c5885q.f26458M, C5885q.f26455Z[0])).keySet());
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    @Override // p271kx.InterfaceC6454n
    public void unlock() {
        ((ReentrantLock) this.f40245b).unlock();
    }

    @Override // p040c0.InterfaceC1312x0
    /* JADX INFO: renamed from: v */
    public AbstractC1301s mo325v(long j11, AbstractC1301s abstractC1301s, AbstractC1301s abstractC1301s2, AbstractC1301s abstractC1301s3) {
        return ((C0726b0) this.f40245b).mo325v(j11, abstractC1301s, abstractC1301s2, abstractC1301s3);
    }

    /* JADX INFO: renamed from: w */
    public byte[] m19045w(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException, C3408e {
        switch (this.f40244a) {
            case 7:
                if (bArr.length < 2) {
                    throw new C3408e("Encrypted settings payload too short");
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                byte b9 = byteBufferWrap.get();
                if (b9 != 1) {
                    throw new C3408e(AbstractC8471a.m17545f(b9, "Unsupported encrypted settings version: "));
                }
                int i11 = byteBufferWrap.get() & 255;
                if (1 > i11 || i11 >= 17 || byteBufferWrap.remaining() < i11) {
                    throw new C3408e(AbstractC8471a.m17545f(i11, "Invalid IV length in encrypted settings payload: "));
                }
                byte[] bArr2 = new byte[i11];
                byteBufferWrap.get(bArr2);
                byte[] bArr3 = new byte[byteBufferWrap.remaining()];
                byteBufferWrap.get(bArr3);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, (Key) ((C0153r) this.f40245b).invoke(), new GCMParameterSpec(128, bArr2));
                byte[] bArrDoFinal = cipher.doFinal(bArr3);
                AbstractC6405j.m14277e(bArrDoFinal, "doFinal(...)");
                return bArrDoFinal;
            default:
                C8818a c8818a = (C8818a) this.f40245b;
                if (c8818a == null) {
                    throw new RuntimeException("symmetric/ AEAD key is not derived yet. Please call deriveAeadKey method first.");
                }
                Charset charset = StandardCharsets.UTF_8;
                return c8818a.m18064c(false, AbstractC8471a.m17564y(charset, "UTF_8", "", charset, "getBytes(...)"), bArr, bArr.length);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: x */
    public Object m19046x(AbstractC9529c abstractC9529c) {
        C3396t c3396t;
        if (abstractC9529c instanceof C3396t) {
            c3396t = (C3396t) abstractC9529c;
            int i11 = c3396t.f19058s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3396t.f19058s = i11 - Integer.MIN_VALUE;
            } else {
                c3396t = new C3396t(this, abstractC9529c);
            }
        } else {
            c3396t = new C3396t(this, abstractC9529c);
        }
        Object all = c3396t.f19056e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3396t.f19058s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(all);
            KeyDao keyDao = (KeyDao) this.f40245b;
            c3396t.f19058s = 1;
            all = keyDao.getAll(c3396t);
            if (all == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(all);
        }
        AbstractC4012c.m11451c("KeyLocalDataSource", "getAll - size: " + ((List) all).size());
        return all;
    }

    /* JADX INFO: renamed from: z */
    public int m19047z() {
        return AbstractC1064d.m2643d(20, (byte[]) this.f40245b);
    }

    public /* synthetic */ C9809a(int i11, boolean z9) {
        this.f40244a = i11;
    }

    public /* synthetic */ C9809a(C6337j c6337j, C6328a c6328a) {
        this.f40244a = 22;
        this.f40245b = c6328a;
    }

    public C9809a(C9809a c9809a) {
        this.f40244a = 16;
        byte[] bArr = new byte[32];
        this.f40245b = bArr;
        byte[] bArr2 = (byte[]) c9809a.f40245b;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
    }

    public C9809a(KeyDao keyDao) {
        this.f40244a = 6;
        AbstractC6405j.m14278f(keyDao, "keyDao");
        this.f40245b = keyDao;
    }

    public C9809a(InterfaceC10641b interfaceC10641b) {
        this.f40244a = 3;
        float f11 = AbstractC0965i.f4042a;
        C0962f c0962f = new C0962f();
        c0962f.f4039a = f11;
        float fMo122b = interfaceC10641b.mo122b();
        float f12 = AbstractC0963g.f4041a;
        c0962f.f4040b = fMo122b * 386.0878f * 160.0f * 0.84f;
        this.f40245b = c0962f;
    }

    public C9809a(int i11) {
        this.f40244a = i11;
        switch (i11) {
            case 5:
                this.f40245b = new C1615m();
                break;
            case 16:
                this.f40245b = new byte[32];
                break;
            default:
                this.f40245b = Handler.createAsync(Looper.getMainLooper());
                break;
        }
    }

    public C9809a(SmartCaptureApplication smartCaptureApplication, C4678k c4678k) {
        this.f40244a = 0;
        this.f40245b = null;
        if (smartCaptureApplication == null) {
            AbstractC10237q7.m19506i("context cannot be null");
            return;
        }
        if (c4678k == null) {
            AbstractC10237q7.m19506i("Configuration cannot be null");
            return;
        }
        if (TextUtils.isEmpty("414-399-1005648")) {
            AbstractC10237q7.m19506i("TrackingId is empty, set TrackingId");
            return;
        }
        if (TextUtils.isEmpty(null) && !c4678k.f22893c) {
            AbstractC10237q7.m19506i("Device Id is empty, set Device Id or enable auto device id");
            return;
        }
        if (!TextUtils.isEmpty(null)) {
            AbstractC10237q7.m19506i("This mode is not allowed to set device Id");
        } else if (TextUtils.isEmpty((String) c4678k.f22895e)) {
            AbstractC10237q7.m19506i("you should set the UI version");
        } else {
            this.f40245b = new C5031p(smartCaptureApplication, c4678k);
        }
    }

    public C9809a(Window window, View view) {
        this.f40244a = 9;
        this.f40245b = new C3899n1(window, new C5374f(view));
    }

    public C9809a(float f11, AbstractC1301s abstractC1301s) {
        Object c0009b;
        this.f40244a = 4;
        if (abstractC1301s != null) {
            c0009b = new C1308v0(f11, abstractC1301s);
        } else {
            c0009b = new C0009b(f11);
        }
        this.f40245b = new C0726b0(2, c0009b);
    }
}
