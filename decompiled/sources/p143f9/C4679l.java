package p143f9;

import a30.AbstractC0084a;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.session.PlaybackState;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.FloatMath;
import android.util.Log;
import android.util.Property;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.media3.session.legacy.MediaSessionCompat$Token;
import androidx.media3.session.legacy.PlaybackStateCompat;
import aq.C0726b0;
import b50.AbstractC1062b;
import b50.AbstractC1064d;
import c10.AbstractC1393v;
import c10.C1347f1;
import c10.C1370n0;
import c10.C1373o0;
import c10.C1376p0;
import c10.C1384s;
import c10.C1399x;
import c10.C1402y;
import c20.AbstractC1500l;
import ca.C1610h;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.android.gms.common.api.Status;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.solution.solutionadapter.mlkit.MlkitModelDownloadRequester;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.C3029a;
import com.sec.spac.core.data.local.p075db.model.AttestationModel;
import gn.C5142a;
import h00.AbstractC5254o;
import h00.C5248l;
import h00.InterfaceC5238g;
import h00.InterfaceC5256p;
import ie.C5674a;
import io.reactivex.exceptions.CompositeException;
import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.C6014q;
import j20.C6015r;
import j20.C6023z;
import j20.InterfaceC5995a;
import j20.InterfaceC6018u;
import j20.InterfaceC6019v;
import java.io.IOException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kp.C6426a;
import kp.C6427b;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7340w;
import p003a2.C0030g1;
import p003a2.InterfaceC0033h1;
import p083d4.AbstractC3874f0;
import p083d4.AbstractC3898n0;
import p083d4.C3909s0;
import p088d9.C3974d;
import p088d9.C3977g;
import p099dq.AbstractC4012c;
import p115e8.C4208e;
import p116e9.C4212d;
import p137f3.C4544j;
import p144fa.C4714u;
import p144fa.C4715v;
import p144fa.C4716w;
import p156fu.C4889c;
import p168g5.AbstractBinderC5058e;
import p168g5.C5057d;
import p168g5.C5067n;
import p168g5.InterfaceC5059f;
import p171g8.AbstractC5092b;
import p172g9.AbstractC5116s;
import p178gx.AbstractC5198a;
import p191hb.C5390v;
import p199hs.InterfaceC5462g;
import p200hv.C5478g;
import p202hx.AbstractC5485a;
import p202hx.AbstractC5491d;
import p202hx.C5512w;
import p202hx.EnumC5487b;
import p202hx.InterfaceC5489c;
import p202hx.InterfaceC5493e;
import p205i.C5543b;
import p206i0.C5577r;
import p227iz.AbstractC5901b;
import p227iz.C5906g;
import p227iz.C5909j;
import p228j.C5967x;
import p228j.LayoutInflaterFactory2C5937f0;
import p234j5.C6099a;
import p257k3.AbstractC6317a;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC7022x;
import p329nx.C7694l;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p401qp.C8604a;
import p403qr.C8626f1;
import p403qr.C8642l;
import p432rv.AbstractC9231w;
import p432rv.EnumC9199g;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9216o0;
import p449t.AbstractC9604b;
import p449t.C9608f;
import p449t.InterfaceC9603a;
import p464u.MenuC9947k;
import p464u.MenuC9962z;
import p474u9.AbstractC10177l0;
import p488uv.C10439i;
import p488uv.C10458r0;
import p489uw.C10473f;
import p498v7.C10702h0;
import p511vw.AbstractC10811a;
import p522w9.AbstractC11246pc;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11345v0;
import p522w9.AbstractC11400y1;
import p530wt.InterfaceC11521g;
import p545x9.AbstractC11710e8;
import p554xk.C12033a;
import p562xt.InterfaceC12092a;
import p565xw.AbstractC12138e;
import p578y9.AbstractC12471je;
import p600z.C12938f0;
import pw.C8291b0;
import pw.C8292b1;
import pw.C8299e;
import pw.C8302f;
import pw.C8308h;
import pw.C8314j0;
import pw.C8321n;
import pw.C8334t0;
import pw.C8339w;
import pw.C8344y0;
import pw.EnumC8296d;
import r00.C8822e;
import ru.EnumC9174a;
import rw.AbstractC9242d;
import rw.InterfaceC9244f;
import su.AbstractC9529c;
import sv.C9537c;
import tm.C9809a;
import zw.AbstractC13195g;
import zw.C13188a;
import zw.C13189a0;
import zw.C13190b;
import zw.C13191c;
import zw.C13192d;
import zw.C13193e;
import zw.C13197i;
import zw.C13198j;
import zw.C13199k;
import zw.C13209u;
import zw.C13210v;
import zw.C13212x;
import zw.C13213y;
import zw.C13214z;

/* JADX INFO: renamed from: f9.l */
/* JADX INFO: loaded from: classes.dex */
public class C4679l implements InterfaceC11521g, InterfaceC5256p, InterfaceC5462g, InterfaceC5489c, InterfaceC5493e, InterfaceC0033h1, InterfaceC9603a, InterfaceC6018u {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22896a;

    /* JADX INFO: renamed from: b */
    public Object f22897b;

    /* JADX INFO: renamed from: c */
    public Object f22898c;

    public /* synthetic */ C4679l(int i11, Object obj, Object obj2) {
        this.f22896a = i11;
        this.f22898c = obj;
        this.f22897b = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x006e, TryCatch #0 {IOException -> 0x006e, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x005b), top: B:30:0x0000 }] */
    /* JADX INFO: renamed from: I */
    public static C4679l m12128I(String... strArr) {
        String str;
        try {
            C5909j[] c5909jArr = new C5909j[strArr.length];
            C5906g c5906g = new C5906g();
            for (int i11 = 0; i11 < strArr.length; i11++) {
                String str2 = strArr[i11];
                String[] strArr2 = AbstractC5092b.f23936e;
                c5906g.m13524a0(34);
                int length = str2.length();
                int i12 = 0;
                for (int i13 = 0; i13 < length; i13++) {
                    char cCharAt = str2.charAt(i13);
                    if (cCharAt < 128) {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i12 < i13) {
                                c5906g.m13536j0(i12, i13, str2);
                            }
                            c5906g.m13537k0(str);
                            i12 = i13 + 1;
                        }
                    } else {
                        if (cCharAt == 8232) {
                            str = "\\u2028";
                        } else if (cCharAt == 8233) {
                            str = "\\u2029";
                        }
                        if (i12 < i13) {
                            c5906g.m13536j0(i12, i13, str2);
                        }
                        c5906g.m13537k0(str);
                        i12 = i13 + 1;
                    }
                }
                if (i12 < length) {
                    c5906g.m13536j0(i12, length, str2);
                }
                c5906g.m13524a0(34);
                c5906g.readByte();
                c5909jArr[i11] = c5906g.mo13534i(c5906g.f26512b);
            }
            return new C4679l(9, strArr.clone(), (Object) AbstractC5901b.m13496f(c5909jArr), false);
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0108  */
    /* JADX INFO: renamed from: A */
    public C9537c m12129A(C8308h proto, InterfaceC9244f nameResolver) {
        Map mapM15645l;
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        InterfaceC9196f interfaceC9196fM18479f = AbstractC9231w.m18479f((InterfaceC9182a0) this.f22897b, AbstractC11400y1.m20675a(nameResolver, proto.f35032c), (C0726b0) this.f22898c);
        if (proto.f35033d.size() == 0 || C7694l.m16254f(interfaceC9196fM18479f)) {
            mapM15645l = C7340w.f30922a;
        } else {
            int i11 = AbstractC12138e.f46073a;
            if (AbstractC12138e.m21578m(interfaceC9196fM18479f, EnumC9199g.ANNOTATION_CLASS)) {
                Collection collectionMo13453v = interfaceC9196fM18479f.mo13453v();
                AbstractC6405j.m14277e(collectionMo13453v, "getConstructors(...)");
                C10439i c10439i = (C10439i) AbstractC7332o.m15750l0(collectionMo13453v);
                if (c10439i != null) {
                    List listMo16231Q = c10439i.mo16231Q();
                    AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
                    int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(listMo16231Q, 10));
                    if (iM15647a < 16) {
                        iM15647a = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
                    for (Object obj : listMo16231Q) {
                        linkedHashMap.put(((C10458r0) obj).getName(), obj);
                    }
                    List<C8302f> list = proto.f35033d;
                    AbstractC6405j.m14277e(list, "getArgumentList(...)");
                    ArrayList arrayList = new ArrayList();
                    for (C8302f c8302f : list) {
                        AbstractC6405j.m14275c(c8302f);
                        C10458r0 c10458r0 = (C10458r0) linkedHashMap.get(AbstractC11400y1.m20676b(nameResolver, c8302f.f34986c));
                        Object pair = null;
                        if (c10458r0 != null) {
                            C10473f c10473fM20676b = AbstractC11400y1.m20676b(nameResolver, c8302f.f34986c);
                            AbstractC7022x type = c10458r0.getType();
                            AbstractC6405j.m14277e(type, "getType(...)");
                            C8299e c8299e = c8302f.f34987d;
                            AbstractC6405j.m14277e(c8299e, "getValue(...)");
                            AbstractC13195g abstractC13195gM12139L = m12139L(type, c8299e, nameResolver);
                            pair = m12130B(abstractC13195gM12139L, type, c8299e) ? abstractC13195gM12139L : null;
                            if (pair == null) {
                                String message = "Unexpected argument value: actual type " + c8299e.f34971c + " != expected type " + type;
                                AbstractC6405j.m14278f(message, "message");
                                pair = new C13198j(message);
                            }
                            pair = new Pair(c10473fM20676b, pair);
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    mapM15645l = AbstractC7313b0.m15645l(arrayList);
                } else {
                    mapM15645l = C7340w.f30922a;
                }
            } else {
                mapM15645l = C7340w.f30922a;
            }
        }
        return new C9537c(interfaceC9196fM18479f.mo14055n(), mapM15645l, InterfaceC9216o0.f38079L0);
    }

    /* JADX INFO: renamed from: B */
    public boolean m12130B(AbstractC13195g abstractC13195g, AbstractC7022x abstractC7022x, C8299e c8299e) {
        InterfaceC9182a0 interfaceC9182a0 = (InterfaceC9182a0) this.f22897b;
        EnumC8296d enumC8296d = c8299e.f34971c;
        int i11 = enumC8296d == null ? -1 : AbstractC5491d.f25268a[enumC8296d.ordinal()];
        if (i11 == 10) {
            InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
            InterfaceC9196f interfaceC9196f = interfaceC9203iMo13435f instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo13435f : null;
            if (interfaceC9196f == null) {
                return true;
            }
            C10473f c10473f = AbstractC8039i.f34015e;
            return AbstractC8039i.m17076b(interfaceC9196f, AbstractC8046p.f34045Q);
        }
        if (i11 != 13) {
            return AbstractC6405j.m14274b(abstractC13195g.mo22665a(interfaceC9182a0), abstractC7022x);
        }
        if (abstractC13195g instanceof C13190b) {
            Object obj = ((C13190b) abstractC13195g).f48430a;
            if (((List) obj).size() == c8299e.f34964Q.size()) {
                AbstractC7022x abstractC7022xM17086g = interfaceC9182a0.mo16225e().m17086g(abstractC7022x);
                if (abstractC7022xM17086g == null) {
                    return false;
                }
                Iterable iterableM15777g = AbstractC7333p.m15777g((Collection) obj);
                if ((iterableM15777g instanceof Collection) && ((Collection) iterableM15777g).isEmpty()) {
                    return true;
                }
                C5478g it = iterableM15777g.iterator();
                while (it.f25227c) {
                    int iNextInt = it.nextInt();
                    AbstractC13195g abstractC13195g2 = (AbstractC13195g) ((List) obj).get(iNextInt);
                    C8299e c8299e2 = (C8299e) c8299e.f34964Q.get(iNextInt);
                    AbstractC6405j.m14277e(c8299e2, "getArrayElement(...)");
                    if (!m12130B(abstractC13195g2, abstractC7022xM17086g, c8299e2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + abstractC13195g).toString());
    }

    /* JADX INFO: renamed from: C */
    public PlaybackStateCompat m12131C() {
        C5067n c5067n = (C5067n) this.f22897b;
        InterfaceC5059f interfaceC5059fM1542a = c5067n.f2290e.m1542a();
        if (interfaceC5059fM1542a != null) {
            try {
                return ((C5057d) interfaceC5059fM1542a).m12527m();
            } catch (RemoteException e2) {
                Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", e2);
            }
        }
        PlaybackState playbackState = c5067n.f2286a.getPlaybackState();
        if (playbackState != null) {
            return PlaybackStateCompat.m1543a(playbackState);
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public int m12132D() {
        InterfaceC5059f interfaceC5059fM1542a = ((C5067n) this.f22897b).f2290e.m1542a();
        if (interfaceC5059fM1542a == null) {
            return -1;
        }
        try {
            C5057d c5057d = (C5057d) interfaceC5059fM1542a;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                if (!c5057d.f23785g.transact(37, parcelObtain, parcelObtain2, 0)) {
                    int i11 = AbstractBinderC5058e.f23786g;
                }
                parcelObtain2.readException();
                return parcelObtain2.readInt();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (RemoteException e2) {
            Log.e("MediaControllerCompat", "Dead object in getRepeatMode.", e2);
            return -1;
        }
    }

    /* JADX INFO: renamed from: E */
    public int m12133E() {
        InterfaceC5059f interfaceC5059fM1542a = ((C5067n) this.f22897b).f2290e.m1542a();
        if (interfaceC5059fM1542a == null) {
            return -1;
        }
        try {
            C5057d c5057d = (C5057d) interfaceC5059fM1542a;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                if (!c5057d.f23785g.transact(47, parcelObtain, parcelObtain2, 0)) {
                    int i11 = AbstractBinderC5058e.f23786g;
                }
                parcelObtain2.readException();
                return parcelObtain2.readInt();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (RemoteException e2) {
            Log.e("MediaControllerCompat", "Dead object in getShuffleMode.", e2);
            return -1;
        }
    }

    /* JADX INFO: renamed from: F */
    public Object mo12134F(C5390v c5390v) {
        return (C10702h0) this.f22898c;
    }

    /* JADX INFO: renamed from: G */
    public Object m12135G(float f11, float f12, Object obj, Object obj2, float f13, float f14, float f15) {
        C5390v c5390v = (C5390v) this.f22897b;
        c5390v.f25002a = f11;
        c5390v.f25003b = f12;
        c5390v.f25007f = obj;
        c5390v.f25008g = obj2;
        c5390v.f25004c = f13;
        c5390v.f25005d = f14;
        c5390v.f25006e = f15;
        return mo12134F(c5390v);
    }

    /* JADX INFO: renamed from: H */
    public C9537c m12136H(C8308h proto, InterfaceC9244f nameResolver) {
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        return ((C4679l) this.f22898c).m12129A(proto, nameResolver);
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [j.q, java.lang.Object] */
    /* JADX INFO: renamed from: J */
    public void m12137J(AbstractC9604b abstractC9604b) {
        C0726b0 c0726b0 = (C0726b0) this.f22897b;
        ((ActionMode.Callback) c0726b0.f3519b).onDestroyActionMode(c0726b0.m2234T(abstractC9604b));
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) this.f22898c;
        if (layoutInflaterFactory2C5937f0.f26658m2 != null) {
            layoutInflaterFactory2C5937f0.f26635M.getDecorView().removeCallbacks(layoutInflaterFactory2C5937f0.f26659n2);
        }
        ActionBarContextView actionBarContextView = layoutInflaterFactory2C5937f0.f26657l2;
        if (actionBarContextView != null) {
            actionBarContextView.m640j(false);
            C3909s0 c3909s0 = layoutInflaterFactory2C5937f0.f26660o2;
            if (c3909s0 != null) {
                c3909s0.m11331b();
            }
            long jLongValue = layoutInflaterFactory2C5937f0.f26657l2.f942s2 ? 0L : LayoutInflaterFactory2C5937f0.f26620d3.longValue();
            C3909s0 c3909s0M11315a = AbstractC3898n0.m11315a(layoutInflaterFactory2C5937f0.f26657l2);
            c3909s0M11315a.m11330a(0.0f);
            c3909s0M11315a.m11334e(0L);
            c3909s0M11315a.m11332c(jLongValue);
            layoutInflaterFactory2C5937f0.f26660o2 = c3909s0M11315a;
            c3909s0M11315a.m11333d(new C5967x(this, abstractC9604b));
        }
        layoutInflaterFactory2C5937f0.f26649X.onSupportActionModeFinished(layoutInflaterFactory2C5937f0.f26656k2);
        layoutInflaterFactory2C5937f0.f26656k2 = null;
        ViewGroup viewGroup = layoutInflaterFactory2C5937f0.f26662q2;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3874f0.m11267b(viewGroup);
        layoutInflaterFactory2C5937f0.m13586I();
    }

    /* JADX INFO: renamed from: K */
    public boolean m12138K(AbstractC9604b abstractC9604b, Menu menu) {
        ViewGroup viewGroup = ((LayoutInflaterFactory2C5937f0) this.f22898c).f26662q2;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3874f0.m11267b(viewGroup);
        C0726b0 c0726b0 = (C0726b0) this.f22897b;
        ActionMode.Callback callback = (ActionMode.Callback) c0726b0.f3519b;
        C9608f c9608fM2234T = c0726b0.m2234T(abstractC9604b);
        C12938f0 c12938f0 = (C12938f0) c0726b0.f3522e;
        Menu menuC9962z = (Menu) c12938f0.get(menu);
        if (menuC9962z == null) {
            menuC9962z = new MenuC9962z((Context) c0726b0.f3520c, (MenuC9947k) menu);
            c12938f0.put(menu, menuC9962z);
        }
        return callback.onPrepareActionMode(c9608fM2234T, menuC9962z);
    }

    /* JADX INFO: renamed from: L */
    public AbstractC13195g m12139L(AbstractC7022x abstractC7022x, C8299e value, InterfaceC9244f nameResolver) {
        AbstractC6405j.m14278f(value, "value");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        boolean zBooleanValue = AbstractC9242d.f38133P.mo337d(value.f34967Y).booleanValue();
        EnumC8296d enumC8296d = value.f34971c;
        switch (enumC8296d == null ? -1 : AbstractC5491d.f25268a[enumC8296d.ordinal()]) {
            case 1:
                byte b9 = (byte) value.f34972d;
                return zBooleanValue ? new C13189a0(b9) : new C13192d(b9);
            case 2:
                return new C13193e(Character.valueOf((char) value.f34972d));
            case 3:
                short s5 = (short) value.f34972d;
                return zBooleanValue ? new C13189a0(s5) : new C13212x(s5);
            case 4:
                int i11 = (int) value.f34972d;
                return zBooleanValue ? new C13189a0(i11) : new C13199k(i11);
            case 5:
                long j11 = value.f34972d;
                return zBooleanValue ? new C13189a0(j11) : new C13210v(j11);
            case 6:
                return new C13191c(value.f34973e);
            case 7:
                return new C13191c(value.f34974f);
            case 8:
                return new C13191c(Boolean.valueOf(value.f34972d != 0));
            case 9:
                return new C13213y(nameResolver.getString(value.f34975s));
            case 10:
                return new C13209u(AbstractC11400y1.m20675a(nameResolver, value.f34961H), value.f34966X);
            case 11:
                return new C13197i(AbstractC11400y1.m20675a(nameResolver, value.f34961H), AbstractC11400y1.m20676b(nameResolver, value.f34962L));
            case 12:
                C8308h c8308h = value.f34963M;
                AbstractC6405j.m14277e(c8308h, "getAnnotation(...)");
                return new C13188a((Object) m12129A(c8308h, nameResolver));
            case 13:
                List<C8299e> list = value.f34964Q;
                AbstractC6405j.m14277e(list, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
                for (C8299e c8299e : list) {
                    AbstractC6977b0 abstractC6977b0M17084e = ((InterfaceC9182a0) this.f22897b).mo16225e().m17084e();
                    AbstractC6405j.m14275c(c8299e);
                    arrayList.add(m12139L(abstractC6977b0M17084e, c8299e, nameResolver));
                }
                return new C13214z(arrayList, abstractC7022x);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.f34971c + " (expected " + abstractC7022x + ')').toString());
        }
    }

    /* JADX INFO: renamed from: M */
    public void m12140M(View view) {
        C5543b c5543b;
        if (view.isClickable()) {
            ArrayList arrayList = (ArrayList) this.f22897b;
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            c5543b = new C5543b(view, (Context) this.f22898c);
                            arrayList.add(c5543b);
                            break;
                        } else {
                            c5543b = (C5543b) it2.next();
                            if (!c5543b.f25421d && !c5543b.f25420c.isRunning()) {
                                c5543b.f25418a = view;
                                break;
                            }
                        }
                    }
                } else {
                    c5543b = (C5543b) it.next();
                }
            } while (c5543b.f25418a != view);
            if (c5543b.f25418a instanceof ViewGroup) {
                c5543b.f25419b = true;
            } else {
                c5543b.f25419b = false;
            }
            ValueAnimator valueAnimator = c5543b.f25420c;
            if (c5543b.f25421d) {
                return;
            }
            c5543b.f25421d = true;
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (fFloatValue == 0.0f) {
                fFloatValue = 1.0f;
            }
            valueAnimator.setFloatValues(fFloatValue, 0.99f);
            valueAnimator.setDuration(100L);
            valueAnimator.setInterpolator(C5543b.f25416f);
            valueAnimator.start();
        }
    }

    /* JADX INFO: renamed from: N */
    public void m12141N() {
        ((ArrayList) this.f22897b).forEach(new C3029a(5));
    }

    /* JADX INFO: renamed from: O */
    public void m12142O(RectF bounds) {
        AbstractC6405j.m14278f(bounds, "bounds");
        ((RectF) this.f22898c).set(bounds);
        this.f22897b = AbstractC7333p.m15780j(new PointF(bounds.left, bounds.top), new PointF(bounds.right, bounds.top), new PointF(bounds.right, bounds.bottom), new PointF(bounds.left, bounds.bottom));
    }

    /* JADX INFO: renamed from: P */
    public void m12143P(boolean z9, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.f22897b)) {
            map = new HashMap((Map) this.f22897b);
        }
        synchronized (((Map) this.f22898c)) {
            map2 = new HashMap((Map) this.f22898c);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z9 || ((Boolean) entry.getValue()).booleanValue()) {
                entry.getKey().getClass();
                throw new ClassCastException();
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z9 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C1610h) entry2.getKey()).m3454a(new C4212d(status));
            }
        }
    }

    @Override // h00.InterfaceC5256p
    /* JADX INFO: renamed from: a */
    public void mo208a(boolean z9, InterfaceC5238g interfaceC5238g) {
        SecureRandom secureRandomM12722b = null;
        switch (this.f22896a) {
            case 5:
                if (z9) {
                    if (interfaceC5238g instanceof C1347f1) {
                        C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
                        secureRandomM12722b = c1347f1.f5521a;
                        interfaceC5238g = c1347f1.f5522b;
                    }
                    this.f22897b = (C1399x) interfaceC5238g;
                    if (secureRandomM12722b == null) {
                        secureRandomM12722b = AbstractC5254o.m12722b();
                    } else {
                        ThreadLocal threadLocal = AbstractC5254o.f24432a;
                    }
                } else {
                    this.f22897b = (C1402y) interfaceC5238g;
                }
                this.f22898c = secureRandomM12722b;
                AbstractC11345v0.m20592a("ECGOST3410", (AbstractC1393v) this.f22897b, z9);
                AbstractC5254o.m12721a();
                break;
            default:
                if (z9) {
                    if (interfaceC5238g instanceof C1347f1) {
                        C1347f1 c1347f2 = (C1347f1) interfaceC5238g;
                        secureRandomM12722b = c1347f2.f5521a;
                        interfaceC5238g = c1347f2.f5522b;
                    }
                    this.f22897b = (C1373o0) interfaceC5238g;
                    if (secureRandomM12722b == null) {
                        secureRandomM12722b = AbstractC5254o.m12722b();
                    } else {
                        ThreadLocal threadLocal2 = AbstractC5254o.f24432a;
                    }
                } else {
                    this.f22897b = (C1376p0) interfaceC5238g;
                }
                this.f22898c = secureRandomM12722b;
                AbstractC11246pc.m20525b(((C1370n0) ((AbstractC0084a) this.f22897b).f220b).f5574a);
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                break;
        }
    }

    @Override // p530wt.InterfaceC11521g, p530wt.InterfaceC11515a, p530wt.InterfaceC11516b
    /* JADX INFO: renamed from: b */
    public void mo10785b(InterfaceC12092a interfaceC12092a) {
        ((InterfaceC11521g) this.f22897b).mo10785b(interfaceC12092a);
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: c */
    public List mo12144c(AbstractC1500l abstractC1500l, AbstractC10811a callableProto, EnumC5487b kind, int i11, C8292b1 proto) {
        AbstractC6405j.m14278f(callableProto, "callableProto");
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(proto, "proto");
        Iterable iterable = (List) proto.m20213k(((AbstractC5198a) this.f22897b).f24249j);
        if (iterable == null) {
            iterable = C7339v.f30921a;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(m12136H((C8308h) it.next(), (InterfaceC9244f) abstractC1500l.f6032b));
        }
        return arrayList;
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: d */
    public List mo12145d(AbstractC1500l abstractC1500l, AbstractC10811a callableProto, EnumC5487b kind, int i11, C8292b1 c8292b1) {
        AbstractC6405j.m14278f(callableProto, "callableProto");
        AbstractC6405j.m14278f(kind, "kind");
        List listMo12144c = c8292b1 != null ? mo12144c(abstractC1500l, callableProto, kind, i11, c8292b1) : null;
        return listMo12144c == null ? C7339v.f30921a : listMo12144c;
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: e */
    public List mo12146e(AbstractC1500l abstractC1500l, AbstractC10811a proto, EnumC5487b kind) {
        List list;
        AbstractC5198a abstractC5198a = (AbstractC5198a) this.f22897b;
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(kind, "kind");
        if (proto instanceof C8321n) {
            list = (List) ((C8321n) proto).m20213k(abstractC5198a.f24241b);
        } else if (proto instanceof C8291b0) {
            list = (List) ((C8291b0) proto).m20213k(abstractC5198a.f24243d);
        } else {
            if (!(proto instanceof C8314j0)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i11 = AbstractC5485a.f25262a[kind.ordinal()];
            if (i11 == 1) {
                list = (List) ((C8314j0) proto).m20213k(abstractC5198a.f24244e);
            } else if (i11 == 2) {
                list = (List) ((C8314j0) proto).m20213k(abstractC5198a.f24245f);
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                list = (List) ((C8314j0) proto).m20213k(abstractC5198a.f24246g);
            }
        }
        if (list == null) {
            list = C7339v.f30921a;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m12136H((C8308h) it.next(), (InterfaceC9244f) abstractC1500l.f6032b));
        }
        return arrayList;
    }

    @Override // h00.InterfaceC5256p
    /* JADX INFO: renamed from: f */
    public BigInteger[] mo213f(byte[] bArr) {
        BigInteger bigInteger;
        BigInteger bigIntegerM2606d;
        int i11 = this.f22896a;
        byte[] bArrM2632T = AbstractC1064d.m2632T(bArr);
        switch (i11) {
            case 5:
                BigInteger bigInteger2 = new BigInteger(1, bArrM2632T);
                AbstractC1393v abstractC1393v = (AbstractC1393v) this.f22897b;
                C1384s c1384s = abstractC1393v.f5659b;
                BigInteger bigInteger3 = c1384s.f5643d;
                BigInteger bigInteger4 = ((C1399x) abstractC1393v).f5673c;
                C6014q c6014q = new C6014q(0);
                while (true) {
                    BigInteger bigIntegerM2606d2 = AbstractC1062b.m2606d(bigInteger3.bitLength(), (SecureRandom) this.f22898c);
                    BigInteger bigInteger5 = InterfaceC5995a.f26859x0;
                    if (!bigIntegerM2606d2.equals(bigInteger5)) {
                        AbstractC6013p abstractC6013pM13816p = c6014q.m13743w(c1384s.f5642c, bigIntegerM2606d2).m13816p();
                        abstractC6013pM13816p.m13806b();
                        BigInteger bigIntegerMod = abstractC6013pM13816p.f26912b.mo13729L().mod(bigInteger3);
                        if (bigIntegerMod.equals(bigInteger5)) {
                            continue;
                        } else {
                            BigInteger bigIntegerMod2 = bigIntegerM2606d2.multiply(bigInteger2).add(bigInteger4.multiply(bigIntegerMod)).mod(bigInteger3);
                            if (!bigIntegerMod2.equals(bigInteger5)) {
                                return new BigInteger[]{bigIntegerMod, bigIntegerMod2};
                            }
                        }
                    }
                }
                break;
            default:
                BigInteger bigInteger6 = new BigInteger(1, bArrM2632T);
                C1370n0 c1370n0 = (C1370n0) ((AbstractC0084a) this.f22897b).f220b;
                do {
                    bigInteger = c1370n0.f5575b;
                    bigIntegerM2606d = AbstractC1062b.m2606d(bigInteger.bitLength(), (SecureRandom) this.f22898c);
                } while (bigIntegerM2606d.compareTo(bigInteger) >= 0);
                BigInteger bigIntegerMod3 = c1370n0.f5576c.modPow(bigIntegerM2606d, c1370n0.f5574a).mod(bigInteger);
                return new BigInteger[]{bigIntegerMod3, bigIntegerM2606d.multiply(bigInteger6).add(((C1373o0) ((AbstractC0084a) this.f22897b)).f5587c.multiply(bigIntegerMod3)).mod(bigInteger)};
        }
    }

    @Override // h00.InterfaceC5256p
    /* JADX INFO: renamed from: g */
    public boolean mo214g(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        int i11 = this.f22896a;
        byte[] bArrM2632T = AbstractC1064d.m2632T(bArr);
        switch (i11) {
            case 5:
                BigInteger bigInteger3 = new BigInteger(1, bArrM2632T);
                BigInteger bigInteger4 = ((AbstractC1393v) this.f22897b).f5659b.f5643d;
                BigInteger bigInteger5 = InterfaceC5995a.f26860y0;
                if (bigInteger.compareTo(bigInteger5) >= 0 && bigInteger.compareTo(bigInteger4) < 0 && bigInteger2.compareTo(bigInteger5) >= 0 && bigInteger2.compareTo(bigInteger4) < 0) {
                    BigInteger bigIntegerM2612j = AbstractC1062b.m2612j(bigInteger4, bigInteger3);
                    BigInteger bigIntegerMod = bigInteger2.multiply(bigIntegerM2612j).mod(bigInteger4);
                    BigInteger bigIntegerMod2 = bigInteger4.subtract(bigInteger).multiply(bigIntegerM2612j).mod(bigInteger4);
                    AbstractC1393v abstractC1393v = (AbstractC1393v) this.f22897b;
                    AbstractC6013p abstractC6013pM13816p = AbstractC5996a0.m13711J(abstractC1393v.f5659b.f5642c, bigIntegerMod, ((C1402y) abstractC1393v).f5684c, bigIntegerMod2).m13816p();
                    if (!abstractC6013pM13816p.m13813l()) {
                        abstractC6013pM13816p.m13806b();
                        return abstractC6013pM13816p.f26912b.mo13729L().mod(bigInteger4).equals(bigInteger);
                    }
                }
                return false;
            default:
                BigInteger bigInteger6 = new BigInteger(1, bArrM2632T);
                C1370n0 c1370n0 = (C1370n0) ((AbstractC0084a) this.f22897b).f220b;
                BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
                if (bigIntegerValueOf.compareTo(bigInteger) < 0) {
                    BigInteger bigInteger7 = c1370n0.f5575b;
                    BigInteger bigInteger8 = c1370n0.f5574a;
                    if (bigInteger7.compareTo(bigInteger) > 0 && bigIntegerValueOf.compareTo(bigInteger2) < 0 && bigInteger7.compareTo(bigInteger2) > 0) {
                        BigInteger bigIntegerModPow = bigInteger6.modPow(bigInteger7.subtract(new BigInteger("2")), bigInteger7);
                        return c1370n0.f5576c.modPow(bigInteger2.multiply(bigIntegerModPow).mod(bigInteger7), bigInteger8).multiply(((C1376p0) ((AbstractC0084a) this.f22897b)).f5590c.modPow(bigInteger7.subtract(bigInteger).multiply(bigIntegerModPow).mod(bigInteger7), bigInteger8)).mod(bigInteger8).mod(bigInteger7).equals(bigInteger);
                    }
                }
                return false;
        }
    }

    @Override // h00.InterfaceC5256p
    public BigInteger getOrder() {
        int i11 = this.f22896a;
        Object obj = this.f22897b;
        switch (i11) {
            case 5:
                return ((AbstractC1393v) obj).f5659b.f5643d;
            default:
                return ((C1370n0) ((AbstractC0084a) obj).f220b).f5575b;
        }
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: h */
    public ArrayList mo12147h(C5512w container) {
        AbstractC6405j.m14278f(container, "container");
        Iterable iterable = (List) container.f25343e.m20213k(((AbstractC5198a) this.f22897b).f24242c);
        if (iterable == null) {
            iterable = C7339v.f30921a;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(m12136H((C8308h) it.next(), (InterfaceC9244f) container.f6032b));
        }
        return arrayList;
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: i */
    public ArrayList mo12148i(C8344y0 proto, InterfaceC9244f nameResolver) {
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.m20213k(((AbstractC5198a) this.f22897b).f24251l);
        if (iterable == null) {
            iterable = C7339v.f30921a;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(m12136H((C8308h) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: j */
    public List mo12149j(AbstractC1500l abstractC1500l, AbstractC10811a proto, EnumC5487b kind) {
        AbstractC5198a abstractC5198a = (AbstractC5198a) this.f22897b;
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(kind, "kind");
        if (proto instanceof C8291b0) {
            abstractC5198a.getClass();
        } else {
            if (!(proto instanceof C8314j0)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i11 = AbstractC5485a.f25262a[kind.ordinal()];
            if (i11 != 1 && i11 != 2 && i11 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            abstractC5198a.getClass();
        }
        C7339v c7339v = C7339v.f30921a;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c7339v, 10));
        Iterator<E> it = c7339v.iterator();
        while (it.hasNext()) {
            arrayList.add(m12136H((C8308h) it.next(), (InterfaceC9244f) abstractC1500l.f6032b));
        }
        return arrayList;
    }

    @Override // j20.InterfaceC6018u
    /* JADX INFO: renamed from: k */
    public InterfaceC6019v mo538k(InterfaceC6019v interfaceC6019v) {
        AbstractC5996a0 abstractC5996a0;
        AbstractC6013p[] abstractC6013pArr;
        AbstractC6013p[] abstractC6013pArr2;
        switch (this.f22896a) {
            case 22:
                AbstractC6005h abstractC6005h = (AbstractC6005h) this.f22897b;
                C6015r c6015r = interfaceC6019v instanceof C6015r ? (C6015r) interfaceC6019v : null;
                int iM13715i = AbstractC5996a0.m13715i(abstractC6005h);
                int i11 = iM13715i > 250 ? 6 : 5;
                int i12 = 1 << i11;
                if (c6015r != null && (abstractC5996a0 = c6015r.f26918b) != null && abstractC5996a0.mo13737m() >= i12) {
                    return c6015r;
                }
                int i13 = ((iM13715i + i11) - 1) / i11;
                int i14 = i11 + 1;
                AbstractC6013p[] abstractC6013pArr3 = new AbstractC6013p[i14];
                abstractC6013pArr3[0] = (AbstractC6013p) this.f22898c;
                for (int i15 = 1; i15 < i11; i15++) {
                    abstractC6013pArr3[i15] = abstractC6013pArr3[i15 - 1].mo13805x(i13);
                }
                abstractC6013pArr3[i11] = abstractC6013pArr3[0].mo13792v(abstractC6013pArr3[1]);
                abstractC6005h.m13768p(abstractC6013pArr3, 0, i14, null);
                AbstractC6013p[] abstractC6013pArr4 = new AbstractC6013p[i12];
                abstractC6013pArr4[0] = abstractC6013pArr3[0];
                for (int i16 = i11 - 1; i16 >= 0; i16--) {
                    AbstractC6013p abstractC6013p = abstractC6013pArr3[i16];
                    int i17 = 1 << i16;
                    for (int i18 = i17; i18 < i12; i18 += i17 << 1) {
                        abstractC6013pArr4[i18] = abstractC6013pArr4[i18 - i17].mo13783a(abstractC6013p);
                    }
                }
                abstractC6005h.m13768p(abstractC6013pArr4, 0, i12, null);
                C6015r c6015r2 = new C6015r();
                c6015r2.f26917a = null;
                c6015r2.f26918b = null;
                c6015r2.f26919c = -1;
                c6015r2.f26918b = abstractC6005h.mo13756b(abstractC6013pArr4, i12);
                c6015r2.f26917a = abstractC6013pArr3[i11];
                c6015r2.f26919c = i11;
                return c6015r2;
            default:
                C6023z c6023z = interfaceC6019v instanceof C6023z ? (C6023z) interfaceC6019v : null;
                C6023z c6023z2 = (C6023z) this.f22897b;
                int i19 = c6023z2.f26940f;
                int length = c6023z2.f26937c.length;
                if (c6023z == null || c6023z.f26940f < i19 || (abstractC6013pArr = c6023z.f26937c) == null || abstractC6013pArr.length < length || (abstractC6013pArr2 = c6023z.f26938d) == null || abstractC6013pArr2.length < length) {
                    c6023z = new C6023z();
                    c6023z.f26935a = c6023z2.f26935a;
                    AbstractC6013p abstractC6013p2 = ((C6023z) this.f22897b).f26939e;
                    if (abstractC6013p2 != null) {
                        c6023z.f26939e = abstractC6013p2.mo13790t((AbstractC5996a0) ((C9809a) this.f22898c).f40245b);
                    }
                    AbstractC6013p[] abstractC6013pArr5 = ((C6023z) this.f22897b).f26937c;
                    int length2 = abstractC6013pArr5.length;
                    AbstractC6013p[] abstractC6013pArr6 = new AbstractC6013p[length2];
                    for (int i21 = 0; i21 < abstractC6013pArr5.length; i21++) {
                        abstractC6013pArr6[i21] = abstractC6013pArr5[i21].mo13790t((AbstractC5996a0) ((C9809a) this.f22898c).f40245b);
                    }
                    c6023z.f26937c = abstractC6013pArr6;
                    c6023z.f26940f = i19;
                    AbstractC6013p[] abstractC6013pArr7 = new AbstractC6013p[length2];
                    for (int i22 = 0; i22 < length2; i22++) {
                        abstractC6013pArr7[i22] = abstractC6013pArr6[i22].mo13787o();
                    }
                    c6023z.f26938d = abstractC6013pArr7;
                } else {
                    int i23 = c6023z.f26935a;
                    if (i23 > 0) {
                        c6023z.f26935a = i23 - 1;
                    }
                }
                return c6023z;
        }
    }

    @Override // p003a2.InterfaceC0033h1
    /* JADX INFO: renamed from: l */
    public boolean mo95l(Object obj, Object obj2) {
        C5577r c5577r = (C5577r) this.f22897b;
        return AbstractC6405j.m14274b(c5577r.m13101b(obj), c5577r.m13101b(obj2));
    }

    @Override // p199hs.InterfaceC5462g
    /* JADX INFO: renamed from: m */
    public void mo4964m(String message) {
        C4208e c4208e = (C4208e) this.f22897b;
        AbstractC6405j.m14278f(message, "message");
        Method method = (Method) this.f22898c;
        if (method == null) {
            c4208e.mo4964m(message);
            return;
        }
        try {
            method.invoke(null, "Ktor Client", message);
        } catch (Throwable unused) {
            c4208e.mo4964m(message);
        }
    }

    @Override // p202hx.InterfaceC5489c
    /* JADX INFO: renamed from: n */
    public Object mo12150n(AbstractC1500l abstractC1500l, C8314j0 proto, AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(proto, "proto");
        return null;
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: o */
    public List mo12151o(AbstractC1500l abstractC1500l, C8314j0 proto) {
        AbstractC6405j.m14278f(proto, "proto");
        ((AbstractC5198a) this.f22897b).getClass();
        C7339v c7339v = C7339v.f30921a;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c7339v, 10));
        Iterator<E> it = c7339v.iterator();
        while (it.hasNext()) {
            arrayList.add(m12136H((C8308h) it.next(), (InterfaceC9244f) abstractC1500l.f6032b));
        }
        return arrayList;
    }

    @Override // p530wt.InterfaceC11521g, p530wt.InterfaceC11515a, p530wt.InterfaceC11516b
    public void onError(Throwable th2) {
        try {
            ((C6099a) ((C4889c) this.f22898c).f23321c).mo574e(th2);
        } catch (Throwable th3) {
            AbstractC12471je.m21986a(th3);
            th2 = new CompositeException(th2, th3);
        }
        ((InterfaceC11521g) this.f22897b).onError(th2);
    }

    @Override // p530wt.InterfaceC11521g, p530wt.InterfaceC11516b
    public void onSuccess(Object obj) {
        ((InterfaceC11521g) this.f22897b).onSuccess(obj);
    }

    @Override // p003a2.InterfaceC0033h1
    /* JADX INFO: renamed from: p */
    public void mo96p(C0030g1 c0030g1) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f22898c;
        linkedHashMap.clear();
        Iterator it = c0030g1.f82a.iterator();
        while (it.hasNext()) {
            Object objM13101b = ((C5577r) this.f22897b).m13101b(it.next());
            Integer num = (Integer) linkedHashMap.get(objM13101b);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 7) {
                it.remove();
            } else {
                linkedHashMap.put(objM13101b, Integer.valueOf(iIntValue + 1));
            }
        }
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: q */
    public ArrayList mo12152q(C8334t0 proto, InterfaceC9244f nameResolver) {
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.m20213k(((AbstractC5198a) this.f22897b).f24250k);
        if (iterable == null) {
            iterable = C7339v.f30921a;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(m12136H((C8308h) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: r */
    public List mo12153r(AbstractC1500l container, C8339w c8339w) {
        AbstractC6405j.m14278f(container, "container");
        Iterable iterable = (List) c8339w.m20213k(((AbstractC5198a) this.f22897b).f24247h);
        if (iterable == null) {
            iterable = C7339v.f30921a;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(m12136H((C8308h) it.next(), (InterfaceC9244f) container.f6032b));
        }
        return arrayList;
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: s */
    public List mo12154s(AbstractC1500l abstractC1500l, C8314j0 proto) {
        AbstractC6405j.m14278f(proto, "proto");
        ((AbstractC5198a) this.f22897b).getClass();
        C7339v c7339v = C7339v.f30921a;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c7339v, 10));
        Iterator<E> it = c7339v.iterator();
        while (it.hasNext()) {
            arrayList.add(m12136H((C8308h) it.next(), (InterfaceC9244f) abstractC1500l.f6032b));
        }
        return arrayList;
    }

    @Override // p202hx.InterfaceC5489c
    /* JADX INFO: renamed from: t */
    public Object mo12155t(AbstractC1500l abstractC1500l, C8314j0 proto, AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(proto, "proto");
        C8299e c8299e = (C8299e) AbstractC11710e8.m20983a(proto, ((AbstractC5198a) this.f22897b).f24248i);
        if (c8299e == null) {
            return null;
        }
        return ((C4679l) this.f22898c).m12139L(abstractC7022x, c8299e, (InterfaceC9244f) abstractC1500l.f6032b);
    }

    public String toString() {
        switch (this.f22896a) {
            case 10:
                StringBuilder sb2 = new StringBuilder(100);
                sb2.append(this.f22898c.getClass().getSimpleName());
                sb2.append('{');
                ArrayList arrayList = (ArrayList) this.f22897b;
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    sb2.append((String) arrayList.get(i11));
                    if (i11 < size - 1) {
                        sb2.append(ArcCommonLog.TAG_COMMA);
                    }
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public C5142a m12156u(C4208e c4208e) {
        float f11;
        int i11;
        C5674a c5674a = (C5674a) this.f22897b;
        if (c5674a == null) {
            Log.e("ART2Net", "ART2Net does not created");
            return null;
        }
        int i12 = c5674a.f25802a;
        int i13 = c5674a.f25810i;
        float f12 = i12 * 10000;
        int i14 = c5674a.f25805d;
        int i15 = -1;
        if (i14 == 0) {
            f11 = f12;
            i11 = -1;
            for (int i16 = 0; i16 < i13; i16++) {
                C4208e c4208e2 = (C4208e) ((C8626f1[]) this.f22898c)[i16].f36354b;
                float fAbs = 0.0f;
                for (int i17 = 0; i17 < i12; i17++) {
                    fAbs += Math.abs(((float[]) c4208e2.f21324b)[i17] - ((float[]) c4208e.f21324b)[i17]);
                }
                if (fAbs < f11) {
                    f11 = fAbs;
                    i11 = i16;
                }
            }
        } else if (i14 == 1) {
            f11 = f12;
            i11 = -1;
            for (int i18 = 0; i18 < i13; i18++) {
                C4208e c4208e3 = (C4208e) ((C8626f1[]) this.f22898c)[i18].f36354b;
                float f13 = 0.0f;
                for (int i19 = 0; i19 < i12; i19++) {
                    float f14 = ((float[]) c4208e3.f21324b)[i19] - ((float[]) c4208e.f21324b)[i19];
                    f13 += f14 * f14;
                }
                float fSqrt = FloatMath.sqrt(f13);
                if (fSqrt < f11) {
                    f11 = fSqrt;
                    i11 = i18;
                }
            }
        } else {
            if (i14 != 2) {
                return null;
            }
            for (int i21 = 0; i21 < i13; i21++) {
                C4208e c4208e4 = (C4208e) ((C8626f1[]) this.f22898c)[i21].f36354b;
                float f15 = 0.0f;
                for (int i22 = 0; i22 < i12; i22++) {
                    float f16 = ((float[]) c4208e4.f21324b)[i22];
                    float f17 = ((float[]) c4208e.f21324b)[i22];
                    if (f16 >= f17) {
                        f16 = f17;
                    }
                    f15 += f16;
                }
                if (f15 < f12) {
                    i15 = i21;
                    f12 = f15;
                }
            }
            f11 = f12;
            i11 = i15;
        }
        C5142a c5142a = new C5142a();
        c5142a.f24087b = f11;
        c5142a.f24086a = i11;
        return c5142a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: v */
    public Object m12157v(String str, String str2, AbstractC9529c abstractC9529c) {
        C6426a c6426a;
        if (abstractC9529c instanceof C6426a) {
            c6426a = (C6426a) abstractC9529c;
            int i11 = c6426a.f28168H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6426a.f28168H = i11 - Integer.MIN_VALUE;
            } else {
                c6426a = new C6426a(this, abstractC9529c);
            }
        } else {
            c6426a = new C6426a(this, abstractC9529c);
        }
        Object objM17785E = c6426a.f28170f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6426a.f28168H;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM17785E);
                C8642l c8642l = (C8642l) this.f22897b;
                c6426a.f28169e = str2;
                c6426a.f28168H = 1;
                objM17785E = c8642l.m17785E(str, str2, c6426a);
                if (objM17785E == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = c6426a.f28169e;
                AbstractC11267qe.m20542b(objM17785E);
            }
            AbstractC4012c.m11451c("LimitedReuseKeyHandler", "Dropped unaccounted bundle: keyId=" + str2 + ", deleted=" + ((Number) objM17785E).intValue());
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e11) {
            AbstractC6317a.m14176t("Could not drop unaccounted bundle keyId=", str2, "LimitedReuseKeyHandler", e11);
        }
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x02ca A[PHI: r10
      0x02ca: PHI (r10v20 ru.a) = (r10v1 ru.a), (r10v10 ru.a), (r10v12 ru.a), (r10v17 ru.a), (r10v21 ru.a) binds: [B:119:0x0276, B:52:0x0100, B:67:0x0164, B:78:0x0197, B:129:0x02c8] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:131:0x02cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0115 A[Catch: Exception -> 0x0125, CancellationException -> 0x02cc, TryCatch #11 {CancellationException -> 0x02cc, blocks: (B:15:0x005f, B:81:0x01a0, B:21:0x0077, B:70:0x016f, B:72:0x0177, B:77:0x0184, B:85:0x01c9, B:27:0x008d, B:55:0x010d, B:57:0x0115, B:61:0x0128, B:63:0x0141, B:64:0x0145, B:66:0x0160, B:33:0x009f, B:34:0x00a2, B:36:0x00a8, B:40:0x00c1, B:42:0x00cf, B:47:0x00df, B:48:0x00e3, B:50:0x00fa, B:107:0x0219, B:112:0x0247, B:122:0x027b, B:118:0x0269), top: B:154:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0128 A[Catch: Exception -> 0x0125, CancellationException -> 0x02cc, TRY_LEAVE, TryCatch #11 {CancellationException -> 0x02cc, blocks: (B:15:0x005f, B:81:0x01a0, B:21:0x0077, B:70:0x016f, B:72:0x0177, B:77:0x0184, B:85:0x01c9, B:27:0x008d, B:55:0x010d, B:57:0x0115, B:61:0x0128, B:63:0x0141, B:64:0x0145, B:66:0x0160, B:33:0x009f, B:34:0x00a2, B:36:0x00a8, B:40:0x00c1, B:42:0x00cf, B:47:0x00df, B:48:0x00e3, B:50:0x00fa, B:107:0x0219, B:112:0x0247, B:122:0x027b, B:118:0x0269), top: B:154:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0168  */
    /* JADX WARN: Code duplicated, block: B:72:0x0177 A[Catch: Exception -> 0x0180, CancellationException -> 0x02cc, TryCatch #5 {Exception -> 0x0180, blocks: (B:70:0x016f, B:72:0x0177, B:77:0x0184, B:85:0x01c9), top: B:144:0x016f }] */
    /* JADX WARN: Code duplicated, block: B:74:0x017d  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    /* JADX WARN: Code duplicated, block: B:80:0x019b  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c9 A[Catch: Exception -> 0x0180, CancellationException -> 0x02cc, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x0180, blocks: (B:70:0x016f, B:72:0x0177, B:77:0x0184, B:85:0x01c9), top: B:144:0x016f }] */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x0115, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x0128, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x01c9, please report this as an issue */
    /* JADX INFO: renamed from: w */
    public Object m12158w(String str, byte[] bytes, boolean z9, Continuation continuation) {
        C6427b c6427b;
        EnumC9174a enumC9174a;
        String strM15670D;
        C4679l c4679l;
        String str2;
        String str3;
        C4679l c4679l2;
        String str4;
        String str5;
        AttestationModel attestationModel;
        long j11;
        C4679l c4679l3;
        long j12;
        String str6;
        long j13;
        String str7;
        String str8;
        String str9;
        C6427b c6427b2;
        Object objM17783C;
        long j14;
        String strM12159x;
        Object objM17785E;
        String str10;
        C4679l c4679l4;
        C4679l c4679l5 = this;
        String str11 = str;
        C8642l c8642l = (C8642l) c4679l5.f22897b;
        if (continuation instanceof C6427b) {
            c6427b = (C6427b) continuation;
            int i11 = c6427b.f28176X;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6427b.f28176X = i11 - Integer.MIN_VALUE;
            } else {
                c6427b = new C6427b(c4679l5, (AbstractC9529c) continuation);
            }
        } else {
            c6427b = new C6427b(c4679l5, (AbstractC9529c) continuation);
        }
        Object obj = c6427b.f28174M;
        EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6427b.f28176X;
        Object obj2 = obj;
        Unit unit = Unit.f28134a;
        try {
            switch (i12) {
                case 0:
                    enumC9174a = enumC9174a2;
                    AbstractC11267qe.m20542b(obj2);
                    AbstractC6405j.m14278f(bytes, "bytes");
                    strM15670D = AbstractC7329l.m15670D(bytes, "", new C12033a(2), 30);
                    try {
                        c6427b.f28177e = c4679l5;
                        c6427b.f28178f = str11;
                        c6427b.f28179s = strM15670D;
                        c6427b.f28176X = 1;
                        Object objM17785E2 = c8642l.m17785E(str11, strM15670D, c6427b);
                        if (objM17785E2 != enumC9174a) {
                            obj2 = objM17785E2;
                            try {
                                AbstractC4012c.m11451c("LimitedReuseKeyHandler", "Affinity not requested, consumed one-time: keyId=" + strM15670D + ", deleted=" + ((Number) obj2).intValue());
                                return unit;
                            } catch (Exception e2) {
                                e = e2;
                                str2 = str11;
                                c4679l2 = c4679l5;
                                str3 = strM15670D;
                            }
                        }
                        break;
                    } catch (Exception e11) {
                        e = e11;
                        c4679l = c4679l5;
                        str2 = str11;
                        str3 = strM15670D;
                        AbstractC4012c.m11452d("LimitedReuseKeyHandler", "Failed to apply reuse policy for keyId=" + str3 + "; dropping bundle", e);
                        c6427b.f28177e = null;
                        c6427b.f28178f = null;
                        c6427b.f28179s = null;
                        c6427b.f28172H = null;
                        c6427b.f28176X = 7;
                        if (c4679l.m12157v(str2, str3, c6427b) != enumC9174a) {
                            return unit;
                        }
                    }
                    return enumC9174a;
                case 1:
                    enumC9174a = enumC9174a2;
                    str3 = c6427b.f28179s;
                    str11 = c6427b.f28178f;
                    C4679l c4679l6 = c6427b.f28177e;
                    try {
                        AbstractC11267qe.m20542b(obj2);
                        strM15670D = str3;
                        c4679l5 = c4679l6;
                        AbstractC4012c.m11451c("LimitedReuseKeyHandler", "Affinity not requested, consumed one-time: keyId=" + strM15670D + ", deleted=" + ((Number) obj2).intValue());
                        return unit;
                    } catch (Exception e12) {
                        e = e12;
                        str2 = str11;
                        c4679l2 = c4679l6;
                    }
                    break;
                case 2:
                    enumC9174a = enumC9174a2;
                    str3 = c6427b.f28179s;
                    String str12 = c6427b.f28178f;
                    C4679l c4679l7 = c6427b.f28177e;
                    try {
                        AbstractC11267qe.m20542b(obj2);
                        AbstractC4012c.m11451c("LimitedReuseKeyHandler", "Reserved reuse confirmed: keyId=" + str3 + ", touched=" + ((Number) obj2).intValue());
                        return unit;
                    } catch (Exception e13) {
                        e = e13;
                        str2 = str12;
                        c4679l2 = c4679l7;
                    }
                    break;
                case 3:
                    str3 = c6427b.f28179s;
                    str2 = c6427b.f28178f;
                    c4679l2 = c6427b.f28177e;
                    try {
                        AbstractC11267qe.m20542b(obj2);
                        try {
                            AttestationModel attestationModel2 = (AttestationModel) obj2;
                            try {
                                if (attestationModel2 == null) {
                                    AbstractC4012c.m11454f("LimitedReuseKeyHandler", "No attestation row for keyId=" + str3 + "; nothing to account", null);
                                    return unit;
                                }
                                long epochSecond = Instant.now().getEpochSecond();
                                if (attestationModel2.getFirstUsedAt() == null || attestationModel2.getLastUsedAt() == null) {
                                    try {
                                        C8642l c8642l2 = (C8642l) c4679l2.f22897b;
                                        c6427b.f28177e = c4679l2;
                                        c6427b.f28178f = str2;
                                        c6427b.f28179s = str3;
                                        c6427b.f28172H = attestationModel2;
                                        c6427b.f28173L = epochSecond;
                                        c6427b.f28176X = 4;
                                        str4 = str3;
                                        C6427b c6427b3 = c6427b;
                                        enumC9174a = enumC9174a2;
                                        try {
                                            Object objM17784D = c8642l2.m17784D(str2, str4, epochSecond, c6427b3);
                                            c6427b = c6427b3;
                                            if (objM17784D != enumC9174a) {
                                                c4679l = c4679l2;
                                                str5 = str4;
                                                attestationModel = attestationModel2;
                                                obj2 = objM17784D;
                                                j11 = epochSecond;
                                                try {
                                                    if (((Number) obj2).intValue() > 0) {
                                                        AbstractC4012c.m11451c("LimitedReuseKeyHandler", "First use anchored: keyId=" + str5);
                                                        return unit;
                                                    }
                                                    AbstractC4012c.m11451c("LimitedReuseKeyHandler", "Concurrent first use for keyId=" + str5 + "; counting as reuse");
                                                    j12 = j11;
                                                    str3 = str5;
                                                    c4679l3 = c4679l;
                                                    str6 = str2;
                                                    j13 = j12;
                                                    try {
                                                        C8642l c8642l3 = (C8642l) c4679l3.f22897b;
                                                        try {
                                                            c6427b.f28177e = c4679l3;
                                                            c6427b.f28178f = str6;
                                                            c6427b.f28179s = str3;
                                                            c6427b.f28172H = attestationModel;
                                                            c6427b.f28173L = j13;
                                                            c6427b.f28176X = 5;
                                                            str7 = str3;
                                                            c6427b2 = c6427b;
                                                            str8 = str6;
                                                            try {
                                                                objM17783C = c8642l3.m17783C(str8, str7, j13, 16, 600L, 1800L, c6427b2);
                                                                if (objM17783C != enumC9174a) {
                                                                    str9 = str8;
                                                                    str5 = str7;
                                                                    obj2 = objM17783C;
                                                                    j14 = j13;
                                                                    try {
                                                                        if (((Number) obj2).intValue() == 0) {
                                                                            int reuseCount = attestationModel.getReuseCount();
                                                                            Object obj3 = c4679l3.f22898c;
                                                                            AbstractC4012c.m11451c("LimitedReuseKeyHandler", "Reuse accounted (was " + reuseCount + ", cap 16): keyId=" + str5);
                                                                            return unit;
                                                                        }
                                                                        strM12159x = c4679l3.m12159x(attestationModel, j14);
                                                                        if (strM12159x == null) {
                                                                            strM12159x = "lost a concurrent reuse race";
                                                                        }
                                                                        C8642l c8642l4 = (C8642l) c4679l3.f22897b;
                                                                        c6427b.f28177e = c4679l3;
                                                                        c6427b.f28178f = str9;
                                                                        c6427b.f28179s = str5;
                                                                        c6427b.f28172H = strM12159x;
                                                                        c6427b.f28176X = 6;
                                                                        objM17785E = c8642l4.m17785E(str9, str5, c6427b);
                                                                        if (objM17785E != enumC9174a) {
                                                                            obj2 = objM17785E;
                                                                            str3 = str5;
                                                                            str10 = str9;
                                                                            c4679l4 = c4679l3;
                                                                            try {
                                                                                AbstractC4012c.m11453e("LimitedReuseKeyHandler", "Reuse budget exhausted (" + strM12159x + "): keyId=" + str3 + ", deleted=" + ((Number) obj2).intValue());
                                                                                return unit;
                                                                            } catch (Exception e14) {
                                                                                e = e14;
                                                                                str2 = str10;
                                                                                c4679l = c4679l4;
                                                                            }
                                                                        }
                                                                    } catch (Exception e15) {
                                                                        e = e15;
                                                                        str3 = str5;
                                                                        str2 = str9;
                                                                        c4679l = c4679l3;
                                                                    }
                                                                }
                                                            } catch (Exception e16) {
                                                                e = e16;
                                                                c6427b = c6427b2;
                                                                str9 = str8;
                                                                str3 = str7;
                                                                str2 = str9;
                                                                c4679l = c4679l3;
                                                                AbstractC4012c.m11452d("LimitedReuseKeyHandler", "Failed to apply reuse policy for keyId=" + str3 + "; dropping bundle", e);
                                                                c6427b.f28177e = null;
                                                                c6427b.f28178f = null;
                                                                c6427b.f28179s = null;
                                                                c6427b.f28172H = null;
                                                                c6427b.f28176X = 7;
                                                                if (c4679l.m12157v(str2, str3, c6427b) != enumC9174a) {
                                                                    return enumC9174a;
                                                                }
                                                                return unit;
                                                            }
                                                        } catch (Exception e17) {
                                                            e = e17;
                                                            str9 = str6;
                                                            str2 = str9;
                                                            c4679l = c4679l3;
                                                            AbstractC4012c.m11452d("LimitedReuseKeyHandler", "Failed to apply reuse policy for keyId=" + str3 + "; dropping bundle", e);
                                                            c6427b.f28177e = null;
                                                            c6427b.f28178f = null;
                                                            c6427b.f28179s = null;
                                                            c6427b.f28172H = null;
                                                            c6427b.f28176X = 7;
                                                            if (c4679l.m12157v(str2, str3, c6427b) != enumC9174a) {
                                                                return enumC9174a;
                                                            }
                                                            return unit;
                                                        }
                                                    } catch (Exception e18) {
                                                        e = e18;
                                                        str7 = str3;
                                                        str8 = str6;
                                                    }
                                                } catch (Exception e19) {
                                                    e = e19;
                                                    str3 = str5;
                                                }
                                            }
                                        } catch (Exception e21) {
                                            e = e21;
                                            c6427b = c6427b3;
                                            str3 = str4;
                                            c4679l = c4679l2;
                                        }
                                    } catch (Exception e22) {
                                        e = e22;
                                        str4 = str3;
                                        enumC9174a = enumC9174a2;
                                    }
                                } else {
                                    c4679l3 = c4679l2;
                                    attestationModel = attestationModel2;
                                    j12 = epochSecond;
                                    enumC9174a = enumC9174a2;
                                    str6 = str2;
                                    j13 = j12;
                                    C8642l c8642l5 = (C8642l) c4679l3.f22897b;
                                    c6427b.f28177e = c4679l3;
                                    c6427b.f28178f = str6;
                                    c6427b.f28179s = str3;
                                    c6427b.f28172H = attestationModel;
                                    c6427b.f28173L = j13;
                                    c6427b.f28176X = 5;
                                    str7 = str3;
                                    c6427b2 = c6427b;
                                    str8 = str6;
                                    objM17783C = c8642l5.m17783C(str8, str7, j13, 16, 600L, 1800L, c6427b2);
                                    if (objM17783C != enumC9174a) {
                                        str9 = str8;
                                        str5 = str7;
                                        obj2 = objM17783C;
                                        j14 = j13;
                                        if (((Number) obj2).intValue() == 0) {
                                            int reuseCount2 = attestationModel.getReuseCount();
                                            Object obj4 = c4679l3.f22898c;
                                            AbstractC4012c.m11451c("LimitedReuseKeyHandler", "Reuse accounted (was " + reuseCount2 + ", cap 16): keyId=" + str5);
                                            return unit;
                                        }
                                        strM12159x = c4679l3.m12159x(attestationModel, j14);
                                        if (strM12159x == null) {
                                            strM12159x = "lost a concurrent reuse race";
                                        }
                                        C8642l c8642l6 = (C8642l) c4679l3.f22897b;
                                        c6427b.f28177e = c4679l3;
                                        c6427b.f28178f = str9;
                                        c6427b.f28179s = str5;
                                        c6427b.f28172H = strM12159x;
                                        c6427b.f28176X = 6;
                                        objM17785E = c8642l6.m17785E(str9, str5, c6427b);
                                        if (objM17785E != enumC9174a) {
                                            obj2 = objM17785E;
                                            str3 = str5;
                                            str10 = str9;
                                            c4679l4 = c4679l3;
                                            AbstractC4012c.m11453e("LimitedReuseKeyHandler", "Reuse budget exhausted (" + strM12159x + "): keyId=" + str3 + ", deleted=" + ((Number) obj2).intValue());
                                            return unit;
                                        }
                                    }
                                }
                                return enumC9174a;
                            } catch (Exception e23) {
                                e = e23;
                                enumC9174a = enumC9174a2;
                            }
                        } catch (Exception e24) {
                            e = e24;
                        }
                    } catch (Exception e25) {
                        e = e25;
                    }
                    enumC9174a = enumC9174a2;
                    c4679l = c4679l2;
                    AbstractC4012c.m11452d("LimitedReuseKeyHandler", "Failed to apply reuse policy for keyId=" + str3 + "; dropping bundle", e);
                    c6427b.f28177e = null;
                    c6427b.f28178f = null;
                    c6427b.f28179s = null;
                    c6427b.f28172H = null;
                    c6427b.f28176X = 7;
                    if (c4679l.m12157v(str2, str3, c6427b) != enumC9174a) {
                        return enumC9174a;
                    }
                    return unit;
                case 4:
                    j11 = c6427b.f28173L;
                    attestationModel = (AttestationModel) c6427b.f28172H;
                    str5 = c6427b.f28179s;
                    String str13 = c6427b.f28178f;
                    c4679l = c6427b.f28177e;
                    try {
                        AbstractC11267qe.m20542b(obj2);
                        str2 = str13;
                        enumC9174a = enumC9174a2;
                        if (((Number) obj2).intValue() > 0) {
                            AbstractC4012c.m11451c("LimitedReuseKeyHandler", "First use anchored: keyId=" + str5);
                            return unit;
                        }
                        AbstractC4012c.m11451c("LimitedReuseKeyHandler", "Concurrent first use for keyId=" + str5 + "; counting as reuse");
                        j12 = j11;
                        str3 = str5;
                        c4679l3 = c4679l;
                        str6 = str2;
                        j13 = j12;
                        C8642l c8642l7 = (C8642l) c4679l3.f22897b;
                        c6427b.f28177e = c4679l3;
                        c6427b.f28178f = str6;
                        c6427b.f28179s = str3;
                        c6427b.f28172H = attestationModel;
                        c6427b.f28173L = j13;
                        c6427b.f28176X = 5;
                        str7 = str3;
                        c6427b2 = c6427b;
                        str8 = str6;
                        objM17783C = c8642l7.m17783C(str8, str7, j13, 16, 600L, 1800L, c6427b2);
                        if (objM17783C != enumC9174a) {
                            str9 = str8;
                            str5 = str7;
                            obj2 = objM17783C;
                            j14 = j13;
                            if (((Number) obj2).intValue() == 0) {
                                int reuseCount3 = attestationModel.getReuseCount();
                                Object obj5 = c4679l3.f22898c;
                                AbstractC4012c.m11451c("LimitedReuseKeyHandler", "Reuse accounted (was " + reuseCount3 + ", cap 16): keyId=" + str5);
                                return unit;
                            }
                            strM12159x = c4679l3.m12159x(attestationModel, j14);
                            if (strM12159x == null) {
                                strM12159x = "lost a concurrent reuse race";
                            }
                            C8642l c8642l8 = (C8642l) c4679l3.f22897b;
                            c6427b.f28177e = c4679l3;
                            c6427b.f28178f = str9;
                            c6427b.f28179s = str5;
                            c6427b.f28172H = strM12159x;
                            c6427b.f28176X = 6;
                            objM17785E = c8642l8.m17785E(str9, str5, c6427b);
                            if (objM17785E != enumC9174a) {
                                obj2 = objM17785E;
                                str3 = str5;
                                str10 = str9;
                                c4679l4 = c4679l3;
                                AbstractC4012c.m11453e("LimitedReuseKeyHandler", "Reuse budget exhausted (" + strM12159x + "): keyId=" + str3 + ", deleted=" + ((Number) obj2).intValue());
                                return unit;
                            }
                        }
                        return enumC9174a;
                    } catch (Exception e26) {
                        e = e26;
                        str9 = str13;
                        str3 = str5;
                        str2 = str9;
                        enumC9174a = enumC9174a2;
                    }
                    break;
                case 5:
                    j14 = c6427b.f28173L;
                    attestationModel = (AttestationModel) c6427b.f28172H;
                    str5 = c6427b.f28179s;
                    str9 = c6427b.f28178f;
                    c4679l3 = c6427b.f28177e;
                    try {
                        AbstractC11267qe.m20542b(obj2);
                        enumC9174a = enumC9174a2;
                        if (((Number) obj2).intValue() == 0) {
                            int reuseCount4 = attestationModel.getReuseCount();
                            Object obj6 = c4679l3.f22898c;
                            AbstractC4012c.m11451c("LimitedReuseKeyHandler", "Reuse accounted (was " + reuseCount4 + ", cap 16): keyId=" + str5);
                            return unit;
                        }
                        strM12159x = c4679l3.m12159x(attestationModel, j14);
                        if (strM12159x == null) {
                            strM12159x = "lost a concurrent reuse race";
                        }
                        C8642l c8642l9 = (C8642l) c4679l3.f22897b;
                        c6427b.f28177e = c4679l3;
                        c6427b.f28178f = str9;
                        c6427b.f28179s = str5;
                        c6427b.f28172H = strM12159x;
                        c6427b.f28176X = 6;
                        objM17785E = c8642l9.m17785E(str9, str5, c6427b);
                        if (objM17785E != enumC9174a) {
                            obj2 = objM17785E;
                            str3 = str5;
                            str10 = str9;
                            c4679l4 = c4679l3;
                            AbstractC4012c.m11453e("LimitedReuseKeyHandler", "Reuse budget exhausted (" + strM12159x + "): keyId=" + str3 + ", deleted=" + ((Number) obj2).intValue());
                            return unit;
                        }
                        return enumC9174a;
                    } catch (Exception e27) {
                        e = e27;
                        c4679l = c4679l3;
                        str3 = str5;
                        str2 = str9;
                        enumC9174a = enumC9174a2;
                    }
                    break;
                case 6:
                    strM12159x = (String) c6427b.f28172H;
                    str3 = c6427b.f28179s;
                    str10 = c6427b.f28178f;
                    c4679l4 = c6427b.f28177e;
                    try {
                        AbstractC11267qe.m20542b(obj2);
                        enumC9174a = enumC9174a2;
                        AbstractC4012c.m11453e("LimitedReuseKeyHandler", "Reuse budget exhausted (" + strM12159x + "): keyId=" + str3 + ", deleted=" + ((Number) obj2).intValue());
                        return unit;
                    } catch (Exception e28) {
                        e = e28;
                        str2 = str10;
                        c4679l = c4679l4;
                        enumC9174a = enumC9174a2;
                    }
                    break;
                case 7:
                    AbstractC11267qe.m20542b(obj2);
                    return unit;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e29) {
            throw e29;
        }
    }

    /* JADX INFO: renamed from: x */
    public String m12159x(AttestationModel attestationModel, long j11) {
        Long firstUsedAt = attestationModel.getFirstUsedAt();
        if (firstUsedAt == null) {
            return null;
        }
        long jLongValue = firstUsedAt.longValue();
        Long lastUsedAt = attestationModel.getLastUsedAt();
        if (lastUsedAt == null) {
            return null;
        }
        long jLongValue2 = lastUsedAt.longValue();
        if (attestationModel.getReuseCount() + 1 > 16) {
            return "hardcap 16";
        }
        if (j11 - jLongValue > 1800) {
            return "absolute timeout";
        }
        if (j11 - jLongValue2 > 600) {
            return "idle timeout";
        }
        if (j11 >= attestationModel.getExpiredAt()) {
            return "attestation expired";
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public void m12160y(Object obj, String str) {
        ((ArrayList) this.f22897b).add(AbstractC10177l0.m19442h(str, "=", String.valueOf(obj)));
    }

    /* JADX INFO: renamed from: z */
    public boolean m12161z(C4208e c4208e, int i11) {
        C5674a c5674a = (C5674a) this.f22897b;
        int i12 = c5674a.f25810i;
        if (i12 >= c5674a.f25803b) {
            c5674a.getClass();
            return false;
        }
        C8626f1 c8626f1 = ((C8626f1[]) this.f22898c)[i12];
        C4208e c4208e2 = (C4208e) c8626f1.f36354b;
        if (c4208e2 == null) {
            Log.e("ART2Cluster", "Cluster does not created");
        } else {
            c4208e2.m11650C(c4208e);
            ((int[]) c8626f1.f36356d)[0] = i11;
            c8626f1.f36353a = 1;
        }
        ((C5674a) this.f22897b).f25810i++;
        return true;
    }

    public /* synthetic */ C4679l(int i11, Object obj, Object obj2, boolean z9) {
        this.f22896a = i11;
        this.f22897b = obj;
        this.f22898c = obj2;
    }

    public /* synthetic */ C4679l(int i11, boolean z9) {
        this.f22896a = i11;
    }

    public C4679l(int i11) {
        this.f22896a = i11;
        switch (i11) {
            case 2:
                this.f22897b = new Rect();
                this.f22898c = new Rect();
                break;
            case 11:
                C3974d c3974d = C3974d.f20691d;
                this.f22897b = new SparseIntArray();
                this.f22898c = c3974d;
                break;
            case 19:
                this.f22897b = new C5390v();
                this.f22898c = null;
                break;
            default:
                this.f22897b = Collections.synchronizedMap(new WeakHashMap());
                this.f22898c = Collections.synchronizedMap(new WeakHashMap());
                break;
        }
    }

    public /* synthetic */ C4679l(Object obj) {
        this.f22896a = 10;
        this.f22898c = obj;
        this.f22897b = new ArrayList();
    }

    public /* synthetic */ C4679l(ArrayList arrayList, MlkitModelDownloadRequester.ModuleInstallProgressListener moduleInstallProgressListener) {
        this.f22896a = 25;
        AbstractC5116s.m12591a("APIs must not be empty.", !arrayList.isEmpty());
        this.f22897b = arrayList;
        this.f22898c = moduleInstallProgressListener;
    }

    public C4679l(C8642l c8642l, String keyId) {
        this.f22896a = 27;
        AbstractC6405j.m14278f(keyId, "keyId");
        this.f22897b = c8642l;
        this.f22898c = keyId;
    }

    public C4679l(C8642l attestationLocalDataSource, C8604a c8604a) {
        this.f22896a = 28;
        AbstractC6405j.m14278f(attestationLocalDataSource, "attestationLocalDataSource");
        this.f22897b = attestationLocalDataSource;
        this.f22898c = c8604a;
    }

    public C4679l(C8822e c8822e) {
        this.f22896a = 29;
        this.f22897b = c8822e;
        byte[] bArrM2647h = AbstractC1064d.m2647h(c8822e.f36786f);
        AbstractC6405j.m14277e(bArrM2647h, "getEncapsulation(...)");
        this.f22898c = bArrM2647h;
    }

    public C4679l(RectF rectF) {
        this.f22896a = 12;
        this.f22897b = C7339v.f30921a;
        this.f22898c = rectF;
    }

    public C4679l(InterfaceC9182a0 module, C0726b0 c0726b0, AbstractC5198a protocol) {
        this.f22896a = 15;
        AbstractC6405j.m14278f(module, "module");
        AbstractC6405j.m14278f(protocol, "protocol");
        this.f22897b = protocol;
        this.f22898c = new C4679l(module, c0726b0);
    }

    public C4679l(FrameLayout frameLayout) {
        this.f22896a = 3;
        this.f22897b = frameLayout;
        this.f22898c = new C4714u();
        Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(frameLayout.getContext(), R.interpolator.sesl_interpolator_0_0_1_1);
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) property, 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(interpolatorLoadInterpolator);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setStartDelay(100L);
        objectAnimatorOfFloat.addListener(new C4716w(0, objectAnimatorOfFloat));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) property, 1.0f, 0.0f);
        objectAnimatorOfFloat2.setInterpolator(interpolatorLoadInterpolator);
        objectAnimatorOfFloat2.setDuration(100L);
        objectAnimatorOfFloat2.addListener(new C4715v(objectAnimatorOfFloat2, this));
        new AnimatorSet().playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
    }

    public C4679l(InterfaceC9182a0 module, C0726b0 notFoundClasses) {
        this.f22896a = 16;
        AbstractC6405j.m14278f(module, "module");
        AbstractC6405j.m14278f(notFoundClasses, "notFoundClasses");
        this.f22897b = module;
        this.f22898c = notFoundClasses;
    }

    public C4679l(C10702h0 c10702h0) {
        this.f22896a = 19;
        this.f22897b = new C5390v();
        this.f22898c = c10702h0;
    }

    public C4679l(Class cls, C4208e c4208e) {
        Method declaredMethod;
        this.f22896a = 14;
        this.f22897b = c4208e;
        try {
            declaredMethod = cls.getDeclaredMethod("i", String.class, String.class);
        } catch (Throwable unused) {
            declaredMethod = null;
        }
        this.f22898c = declaredMethod;
    }

    public C4679l(C3977g c3977g, int i11, int i12, int i13) {
        this.f22896a = 26;
        this.f22897b = new C4544j(c3977g, i11, i13);
        this.f22898c = new ArrayList(i12);
    }

    public C4679l(C5577r c5577r) {
        this.f22896a = 18;
        this.f22897b = c5577r;
        this.f22898c = new LinkedHashMap();
    }

    public C4679l(Context context) {
        this.f22896a = 17;
        this.f22897b = new ArrayList();
        this.f22898c = context;
    }

    public C4679l(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.f22896a = 7;
        if (mediaSessionCompat$Token != null) {
            this.f22898c = Collections.synchronizedSet(new HashSet());
            this.f22897b = new C5067n(context, mediaSessionCompat$Token);
            return;
        }
        throw new IllegalArgumentException("sessionToken must not be null");
    }
}
