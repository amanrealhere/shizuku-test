package p028b5;

import ac.AbstractC0220f;
import ac.C0231q;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Layout;
import android.text.SpannableString;
import android.view.View;
import androidx.core.util.Supplier;
import bd.C1118n;
import bd.InterfaceC1119o;
import com.samsung.android.aicore.sdkcommon.IOnDeviceService;
import com.samsung.android.app.smartcapture.aiassist.setting.AiSelectIntelligentSettingsActivity;
import com.samsung.android.sdk.scs.p071ai.gateway.AiServiceExecutorFactory;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessTask;
import com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcr;
import com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2;
import com.samsung.android.visual.p074ai.sdkcommon.IImageEditorService;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p040c0.InterfaceC1313y;
import p045c5.AbstractC1553c;
import p045c5.C1551a;
import p045c5.C1554d;
import p045c5.C1555e;
import p045c5.C1556f;
import p083d4.C3896m1;
import p083d4.InterfaceC3894m;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;
import p146fc.C4726b;
import p301m3.C7141d;
import p321nd.C7539a;
import p578y9.AbstractC12544nf;
import p609zb.InterfaceC13079f;

/* JADX INFO: renamed from: b5.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1029k implements InterfaceC13079f, InterfaceC1119o, InterfaceC3894m, InterfaceC1313y, AiServiceExecutorFactory.ServiceStubFactory, Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4489a;

    public /* synthetic */ C1029k(int i11) {
        this.f4489a = i11;
    }

    @Override // p040c0.InterfaceC1313y
    /* JADX INFO: renamed from: a */
    public float mo2584a(float f11) {
        return f11;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0117  */
    /* JADX WARN: Code duplicated, block: B:64:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r1v109, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v142 */
    /* JADX WARN: Type inference failed for: r1v143, types: [android.text.Spannable, android.text.SpannableString] */
    @Override // p609zb.InterfaceC13079f
    public Object apply(Object obj) {
        C1006b c1006b;
        C1003a[] c1003aArr;
        ?? r14;
        Bitmap bitmapDecodeByteArray;
        float f11;
        int i11;
        float f12;
        int i12;
        int i13;
        int i14 = 0;
        switch (this.f4489a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                String string = bundle.getString(C1037o.f4629c);
                String string2 = bundle.getString(C1037o.f4630d);
                string2.getClass();
                return new C1037o(string, string2);
            case 1:
                Bundle bundle2 = (Bundle) obj;
                return new C1042q0(bundle2.getInt(C1042q0.f4645d, 0), bundle2.getInt(C1042q0.f4646e, 0), bundle2.getInt(C1042q0.f4647f, 0));
            case 2:
                Bundle bundle3 = (Bundle) obj;
                Uri uri = (Uri) bundle3.getParcelable(C1007b0.f4200h);
                uri.getClass();
                String string3 = bundle3.getString(C1007b0.f4201i);
                String string4 = bundle3.getString(C1007b0.f4202j);
                int i15 = bundle3.getInt(C1007b0.f4203k, 0);
                int i16 = bundle3.getInt(C1007b0.f4204l, 0);
                String string5 = bundle3.getString(C1007b0.f4205m);
                String string6 = bundle3.getString(C1007b0.f4206n);
                C1004a0 c1004a0 = new C1004a0();
                c1004a0.f4178c = uri;
                c1004a0.f4179d = AbstractC1026i0.m2582c(string3);
                c1004a0.f4180e = string4;
                c1004a0.f4176a = i15;
                c1004a0.f4177b = i16;
                c1004a0.f4181f = string5;
                c1004a0.f4182g = string6;
                return new C1007b0(c1004a0);
            case 3:
                Bundle bundle4 = (Bundle) obj;
                Bundle bundle5 = bundle4.getBundle(C1052v0.f4723s);
                C1010c0 c1010c0M2577a = bundle5 != null ? C1010c0.m2577a(bundle5) : C1010c0.f4253g;
                long j11 = bundle4.getLong(C1052v0.f4724t, -9223372036854775807L);
                long j12 = bundle4.getLong(C1052v0.f4725u, -9223372036854775807L);
                long j13 = bundle4.getLong(C1052v0.f4726v, -9223372036854775807L);
                boolean z9 = bundle4.getBoolean(C1052v0.f4727w, false);
                boolean z11 = bundle4.getBoolean(C1052v0.f4728x, false);
                Bundle bundle6 = bundle4.getBundle(C1052v0.f4729y);
                C1053w c1053wM2599a = bundle6 != null ? C1053w.m2599a(bundle6) : null;
                boolean z12 = bundle4.getBoolean(C1052v0.f4730z, false);
                long j14 = bundle4.getLong(C1052v0.f4715A, 0L);
                long j15 = bundle4.getLong(C1052v0.f4716B, -9223372036854775807L);
                int i17 = bundle4.getInt(C1052v0.f4717C, 0);
                int i18 = bundle4.getInt(C1052v0.f4718D, 0);
                long j16 = bundle4.getLong(C1052v0.f4719E, 0L);
                C1052v0 c1052v0 = new C1052v0();
                c1052v0.m2598a(C1052v0.f4721q, c1010c0M2577a, j11, j12, j13, z9, z11, c1053wM2599a, j14, j15, i17, i18, j16);
                c1052v0.f4740j = z12;
                return c1052v0;
            case 4:
                Bundle bundle7 = (Bundle) obj;
                int i19 = bundle7.getInt(C1048t0.f4679g, 0);
                long j17 = bundle7.getLong(C1048t0.f4680h, -9223372036854775807L);
                long j18 = bundle7.getLong(C1048t0.f4681i, 0L);
                boolean z13 = bundle7.getBoolean(C1048t0.f4682j, false);
                Bundle bundle8 = bundle7.getBundle(C1048t0.f4683k);
                if (bundle8 != null) {
                    ArrayList parcelableArrayList = bundle8.getParcelableArrayList(C1006b.f4191g);
                    if (parcelableArrayList == null) {
                        c1003aArr = new C1003a[0];
                    } else {
                        C1003a[] c1003aArr2 = new C1003a[parcelableArrayList.size()];
                        for (int i21 = 0; i21 < parcelableArrayList.size(); i21++) {
                            c1003aArr2[i21] = C1003a.m2573a((Bundle) parcelableArrayList.get(i21));
                        }
                        c1003aArr = c1003aArr2;
                    }
                    c1006b = new C1006b(c1003aArr, bundle8.getLong(C1006b.f4192h, 0L), bundle8.getLong(C1006b.f4193i, -9223372036854775807L), bundle8.getInt(C1006b.f4194j, 0));
                } else {
                    c1006b = C1006b.f4190f;
                }
                C1006b c1006b2 = c1006b;
                C1048t0 c1048t0 = new C1048t0();
                c1048t0.f4684a = null;
                c1048t0.f4685b = i19;
                c1048t0.f4686c = j17;
                c1048t0.f4687d = j18;
                c1048t0.f4689f = c1006b2;
                c1048t0.f4688e = z13;
                return c1048t0;
            case 5:
                Bundle bundle9 = (Bundle) obj;
                C1033m c1033m = C1033m.f4537K;
                C1031l c1031l = new C1031l();
                if (bundle9 != null) {
                    ClassLoader classLoader = AbstractC3927a.class.getClassLoader();
                    int i22 = AbstractC3933g.f20530a;
                    bundle9.setClassLoader(classLoader);
                }
                String string7 = bundle9.getString(C1033m.f4538L);
                String str = c1033m.f4582a;
                if (string7 == null) {
                    string7 = str;
                }
                c1031l.f4506a = string7;
                String string8 = bundle9.getString(C1033m.f4539M);
                String str2 = c1033m.f4583b;
                if (string8 == null) {
                    string8 = str2;
                }
                c1031l.f4507b = string8;
                ArrayList parcelableArrayList2 = bundle9.getParcelableArrayList(C1033m.f4570r0);
                c1031l.f4508c = AbstractC0220f.m522s(parcelableArrayList2 == null ? C0231q.f701e : AbstractC3927a.m11356g(new C1029k(i14), parcelableArrayList2));
                String string9 = bundle9.getString(C1033m.f4540N);
                String str3 = c1033m.f4585d;
                if (string9 == null) {
                    string9 = str3;
                }
                c1031l.f4509d = string9;
                c1031l.f4510e = bundle9.getInt(C1033m.f4541O, c1033m.f4586e);
                c1031l.f4511f = bundle9.getInt(C1033m.f4542P, c1033m.f4587f);
                c1031l.f4512g = bundle9.getInt(C1033m.f4571s0, c1033m.f4588g);
                c1031l.f4513h = bundle9.getInt(C1033m.f4543Q, c1033m.f4589h);
                c1031l.f4514i = bundle9.getInt(C1033m.f4544R, c1033m.f4590i);
                String string10 = bundle9.getString(C1033m.f4545S);
                String str4 = c1033m.f4592k;
                if (string10 == null) {
                    string10 = str4;
                }
                c1031l.f4515j = string10;
                C1024h0 c1024h0 = (C1024h0) bundle9.getParcelable(C1033m.f4546T);
                C1024h0 c1024h1 = c1033m.f4593l;
                if (c1024h0 == null) {
                    c1024h0 = c1024h1;
                }
                c1031l.f4516k = c1024h0;
                String string11 = bundle9.getString(C1033m.f4547U);
                String str5 = c1033m.f4594m;
                if (string11 == null) {
                    string11 = str5;
                }
                c1031l.f4517l = AbstractC1026i0.m2582c(string11);
                String string12 = bundle9.getString(C1033m.f4548V);
                String str6 = c1033m.f4595n;
                if (string12 == null) {
                    string12 = str6;
                }
                c1031l.f4518m = AbstractC1026i0.m2582c(string12);
                c1031l.f4519n = bundle9.getInt(C1033m.f4549W, c1033m.f4596o);
                ArrayList arrayList = new ArrayList();
                while (true) {
                    byte[] byteArray = bundle9.getByteArray(C1033m.f4550X + "_" + Integer.toString(i14, 36));
                    if (byteArray == null) {
                        c1031l.f4520o = arrayList;
                        c1031l.f4521p = (C1025i) bundle9.getParcelable(C1033m.f4551Y);
                        c1031l.f4522q = bundle9.getLong(C1033m.f4552Z, c1033m.f4599r);
                        c1031l.f4523r = bundle9.getInt(C1033m.f4553a0, c1033m.f4600s);
                        c1031l.f4524s = bundle9.getInt(C1033m.f4554b0, c1033m.f4601t);
                        c1031l.f4525t = bundle9.getFloat(C1033m.f4555c0, c1033m.f4602u);
                        c1031l.f4526u = bundle9.getInt(C1033m.f4556d0, c1033m.f4603v);
                        c1031l.f4527v = bundle9.getFloat(C1033m.f4557e0, c1033m.f4604w);
                        c1031l.f4528w = bundle9.getByteArray(C1033m.f4558f0);
                        c1031l.f4529x = bundle9.getInt(C1033m.f4559g0, c1033m.f4606y);
                        Bundle bundle10 = bundle9.getBundle(C1033m.f4560h0);
                        if (bundle10 != null) {
                            c1031l.f4530y = new C1018f(bundle10.getInt(C1018f.f4375h, -1), bundle10.getInt(C1018f.f4376i, -1), bundle10.getInt(C1018f.f4377j, -1), bundle10.getByteArray(C1018f.f4378k), bundle10.getInt(C1018f.f4379l, -1), bundle10.getInt(C1018f.f4380m, -1));
                        }
                        c1031l.f4531z = bundle9.getInt(C1033m.f4561i0, c1033m.f4572A);
                        c1031l.f4498A = bundle9.getInt(C1033m.f4562j0, c1033m.f4573B);
                        c1031l.f4499B = bundle9.getInt(C1033m.f4563k0, c1033m.f4574C);
                        c1031l.f4500C = bundle9.getInt(C1033m.f4564l0, c1033m.f4575D);
                        c1031l.f4501D = bundle9.getInt(C1033m.f4565m0, c1033m.f4576E);
                        c1031l.f4502E = bundle9.getInt(C1033m.f4566n0, c1033m.f4577F);
                        c1031l.f4503F = bundle9.getInt(C1033m.f4568p0, c1033m.f4578G);
                        c1031l.f4504G = bundle9.getInt(C1033m.f4569q0, c1033m.f4579H);
                        c1031l.f4505H = bundle9.getInt(C1033m.f4567o0, c1033m.f4580I);
                        return new C1033m(c1031l);
                    }
                    arrayList.add(byteArray);
                    i14++;
                }
                break;
            case 6:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(C1058y0.f4790c);
                bundle12.getClass();
                C1056x0 c1056x0M2601a = C1056x0.m2601a(bundle12);
                int[] intArray = bundle11.getIntArray(C1058y0.f4791d);
                intArray.getClass();
                return new C1058y0(c1056x0M2601a, intArray.length == 0 ? Collections.EMPTY_LIST : new C4726b(0, intArray.length, intArray));
            case 7:
                Bundle bundle13 = (Bundle) obj;
                Bundle bundle14 = bundle13.getBundle(C1014d1.f4328e);
                bundle14.getClass();
                C1056x0 c1056x0M2601a2 = C1056x0.m2601a(bundle14);
                int[] intArray2 = bundle13.getIntArray(C1014d1.f4329f);
                int i23 = c1056x0M2601a2.f4779a;
                return new C1014d1(c1056x0M2601a2, bundle13.getBoolean(C1014d1.f4331h, false), (int[]) AbstractC12544nf.m22072a(intArray2, new int[i23]), (boolean[]) AbstractC12544nf.m22072a(bundle13.getBooleanArray(C1014d1.f4330g), new boolean[i23]));
            default:
                Bundle bundle15 = (Bundle) obj;
                ?? charSequence = bundle15.getCharSequence(C1551a.f6325r);
                boolean z14 = true;
                if (charSequence != 0) {
                    ArrayList<Bundle> parcelableArrayList3 = bundle15.getParcelableArrayList(C1551a.f6326s);
                    if (parcelableArrayList3 != null) {
                        charSequence = SpannableString.valueOf(charSequence);
                        for (Bundle bundle16 : parcelableArrayList3) {
                            int i24 = bundle16.getInt(AbstractC1553c.f6355a);
                            int i25 = bundle16.getInt(AbstractC1553c.f6356b);
                            int i26 = bundle16.getInt(AbstractC1553c.f6357c);
                            int i27 = bundle16.getInt(AbstractC1553c.f6358d, -1);
                            Bundle bundle17 = bundle16.getBundle(AbstractC1553c.f6359e);
                            if (i27 == 1) {
                                bundle17.getClass();
                                bundle17.getString(C1554d.f6360a).getClass();
                                bundle17.getInt(C1554d.f6361b);
                                charSequence.setSpan(new C1554d(), i24, i25, i26);
                            } else if (i27 != 2) {
                                int i28 = 3;
                                if (i27 == 3) {
                                    charSequence.setSpan(new C7539a(i28), i24, i25, i26);
                                } else if (i27 == 4) {
                                    bundle17.getClass();
                                    bundle17.getString(C1556f.f6365a).getClass();
                                    charSequence.setSpan(new C1556f(), i24, i25, i26);
                                }
                            } else {
                                bundle17.getClass();
                                bundle17.getInt(C1555e.f6362a);
                                bundle17.getInt(C1555e.f6363b);
                                bundle17.getInt(C1555e.f6364c);
                                charSequence.setSpan(new C1555e(), i24, i25, i26);
                            }
                        }
                    }
                    r14 = charSequence;
                } else {
                    r14 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle15.getSerializable(C1551a.f6327t);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle15.getSerializable(C1551a.f6328u);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap = (Bitmap) bundle15.getParcelable(C1551a.f6329v);
                if (bitmap != null) {
                    bitmapDecodeByteArray = bitmap;
                } else {
                    byte[] byteArray2 = bundle15.getByteArray(C1551a.f6330w);
                    bitmapDecodeByteArray = byteArray2 != null ? BitmapFactory.decodeByteArray(byteArray2, 0, byteArray2.length) : null;
                }
                String str7 = C1551a.f6331x;
                if (bundle15.containsKey(str7)) {
                    String str8 = C1551a.f6332y;
                    if (bundle15.containsKey(str8)) {
                        f11 = bundle15.getFloat(str7);
                        i11 = bundle15.getInt(str8);
                    } else {
                        f11 = -3.4028235E38f;
                        i11 = Integer.MIN_VALUE;
                    }
                } else {
                    f11 = -3.4028235E38f;
                    i11 = Integer.MIN_VALUE;
                }
                String str9 = C1551a.f6333z;
                int i29 = bundle15.containsKey(str9) ? bundle15.getInt(str9) : Integer.MIN_VALUE;
                String str10 = C1551a.f6315A;
                float f13 = bundle15.containsKey(str10) ? bundle15.getFloat(str10) : -3.4028235E38f;
                String str11 = C1551a.f6316B;
                int i31 = bundle15.containsKey(str11) ? bundle15.getInt(str11) : Integer.MIN_VALUE;
                String str12 = C1551a.f6318D;
                if (bundle15.containsKey(str12)) {
                    String str13 = C1551a.f6317C;
                    if (bundle15.containsKey(str13)) {
                        f12 = bundle15.getFloat(str12);
                        i12 = bundle15.getInt(str13);
                    } else {
                        f12 = -3.4028235E38f;
                        i12 = Integer.MIN_VALUE;
                    }
                } else {
                    f12 = -3.4028235E38f;
                    i12 = Integer.MIN_VALUE;
                }
                String str14 = C1551a.f6319E;
                float f14 = bundle15.containsKey(str14) ? bundle15.getFloat(str14) : -3.4028235E38f;
                String str15 = C1551a.f6320F;
                float f15 = bundle15.containsKey(str15) ? bundle15.getFloat(str15) : -3.4028235E38f;
                String str16 = C1551a.f6321G;
                if (bundle15.containsKey(str16)) {
                    i13 = bundle15.getInt(str16);
                } else {
                    i13 = -16777216;
                    z14 = false;
                }
                int i32 = i13;
                boolean z15 = !bundle15.getBoolean(C1551a.f6322H, false) ? false : z14;
                String str17 = C1551a.f6323I;
                int i33 = bundle15.containsKey(str17) ? bundle15.getInt(str17) : Integer.MIN_VALUE;
                String str18 = C1551a.f6324J;
                return new C1551a(r14, alignment2, alignment4, bitmapDecodeByteArray, f11, i11, i29, f13, i31, i12, f12, f14, f15, z15, i32, i33, bundle15.containsKey(str18) ? bundle15.getFloat(str18) : 0.0f);
        }
    }

    @Override // bd.InterfaceC1119o
    /* JADX INFO: renamed from: b */
    public Object mo571b() {
        switch (this.f4489a) {
            case 8:
                return new ArrayList();
            case 9:
                return new ConcurrentHashMap();
            case 10:
                return new ConcurrentSkipListMap();
            case 11:
                return new LinkedHashSet();
            case 12:
                return new TreeSet();
            case 13:
                return new ArrayDeque();
            case 14:
                return new C1118n(true);
            case 15:
                return new LinkedHashMap();
            default:
                return new TreeMap();
        }
    }

    @Override // com.samsung.android.sdk.scs.ai.gateway.AiServiceExecutorFactory.ServiceStubFactory
    public Object createStub(IBinder iBinder) {
        switch (this.f4489a) {
            case 20:
                return IOnDeviceService.Stub.asInterface(iBinder);
            default:
                return IImageEditorService.Stub.asInterface(iBinder);
        }
    }

    @Override // androidx.core.util.Supplier
    public Object get() {
        switch (this.f4489a) {
            case 22:
                return VexFwkHelperProcessTask.processRequest$lambda$0();
            case 23:
                return Boolean.FALSE;
            case 24:
                return VexFwkImageOcr.capabilities_delegate$lambda$21$lambda$19$lambda$18();
            case 25:
                return C7339v.f30921a;
            default:
                return VexFwkImageOcrV2.capabilities_delegate$lambda$4$lambda$2$lambda$1();
        }
    }

    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public C3896m1 mo49s(View v5, C3896m1 c3896m1) {
        int i11 = AiSelectIntelligentSettingsActivity.f12208s2;
        AbstractC6405j.m14278f(v5, "v");
        C7141d c7141dMo11294f = c3896m1.f20458a.mo11294f(655);
        AbstractC6405j.m14277e(c7141dMo11294f, "getInsets(...)");
        v5.setPadding(c7141dMo11294f.f30400a, c7141dMo11294f.f30401b, c7141dMo11294f.f30402c, c7141dMo11294f.f30403d);
        v5.invalidate();
        return C3896m1.f20457b;
    }
}
