package p010a9;

import ac.AbstractC0220f;
import ac.C0231q;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.Layout;
import android.text.TextUtils;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.lifecycle.AbstractC0522b1;
import androidx.lifecycle.C0534f1;
import androidx.lifecycle.InterfaceC0528d1;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.C0591e0;
import androidx.recyclerview.widget.RecyclerView;
import aq.C0726b0;
import aw.C0816e1;
import aw.EnumC0819f1;
import aw.EnumC0822g1;
import b50.AbstractC1064d;
import bw.C1219i;
import ca.C1610h;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.context.sdk.samsunganalytics.internal.connection.EnumC3288a;
import com.samsung.context.sdk.samsunganalytics.internal.connection.EnumC3289b;
import com.samsung.context.sdk.samsunganalytics.internal.connection.EnumC3290c;
import g10.C5020e;
import i10.AbstractC5603e;
import i10.C5599a;
import i10.C5600b;
import ir.C5826a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.security.SecureRandom;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.X509TrustManager;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.reflect.KClass;
import lu.EnumC6855d;
import lu.EnumC6861j;
import mo.InterfaceC7289a;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7340w;
import org.json.JSONException;
import org.json.JSONObject;
import p009a8.C0175j;
import p028b5.C1034m0;
import p031b8.C1080c;
import p083d4.AbstractC3898n0;
import p115e8.C4208e;
import p139f5.C4599p0;
import p139f5.C4603r0;
import p139f5.C4609u0;
import p139f5.C4611v0;
import p141f7.AbstractC4632j;
import p141f7.C4623a;
import p141f7.C4631i;
import p143f9.InterfaceC4677j;
import p188h8.AbstractC5359b;
import p238j9.InterfaceC6117a;
import p245jr.C6186a;
import p245jr.C6187b;
import p245jr.EnumC6188c;
import p256k2.AbstractC6287d;
import p256k2.C6283b;
import p256k2.C6285c;
import p256k2.C6286c0;
import p256k2.C6295i;
import p256k2.C6297k;
import p256k2.C6299m;
import p256k2.InterfaceC6298l;
import p259k9.BinderC6330c;
import p259k9.BinderC6336i;
import p259k9.C6328a;
import p259k9.C6334g;
import p259k9.C6337j;
import p259k9.C6338k;
import p275l2.C6532i;
import p281l8.C6658a;
import p281l8.C6660c;
import p281l8.C6661d;
import p328nw.InterfaceC7675n;
import p328nw.InterfaceC7676o;
import p334o2.InterfaceC7773d;
import p413r2.C8827d;
import p419r9.AbstractC8926c;
import p457t9.AbstractC9779t;
import p474u9.AbstractC10217o7;
import p481um.InterfaceC10383a;
import p489uw.C10469b;
import p489uw.C10473f;
import p494v2.InterfaceC10641b;
import p499v8.C10725d;
import p504vm.C10762a;
import p513vy.AbstractC10855c;
import p513vy.AbstractC10860e0;
import p513vy.C10880s;
import p513vy.C10881t;
import p513vy.C10882u;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11346v1;
import p535wy.AbstractC11571b;
import p541x4.AbstractC11612b;
import p555xm.AbstractC12034a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import pw.EnumC8301e1;
import q00.AbstractC8471a;
import rw.C9248j;
import sv.InterfaceC9536b;
import tm.C9809a;
import zw.C13188a;
import zw.C13194f;

/* JADX INFO: renamed from: a9.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0179d implements Lazy, InterfaceC6298l, InterfaceC4677j, InterfaceC7675n, InterfaceC7289a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f522a;

    /* JADX INFO: renamed from: b */
    public Object f523b;

    /* JADX INFO: renamed from: c */
    public Object f524c;

    /* JADX INFO: renamed from: d */
    public Object f525d;

    /* JADX INFO: renamed from: e */
    public Object f526e;

    /* JADX INFO: renamed from: f */
    public Object f527f;

    public /* synthetic */ C0179d(int i11, boolean z9) {
        this.f522a = i11;
    }

    /* JADX INFO: renamed from: A */
    public void m410A(View view, C0177b c0177b, int i11, int i12, int i13, int i14) {
        InterfaceC0176a interfaceC0176a = (InterfaceC0176a) view.getLayoutParams();
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) this.f523b;
        int i15 = flexboxLayoutManager.f6796r;
        C0182g c0182g = (C0182g) interfaceC0176a;
        int i16 = c0182g.f545s;
        if (i16 != -1) {
            i15 = i16;
        }
        int i17 = c0177b.f509c;
        if (i15 != 0) {
            if (i15 == 1) {
                if (flexboxLayoutManager.f6795q != 2) {
                    int i18 = i12 + i17;
                    int measuredHeight = i18 - view.getMeasuredHeight();
                    int i19 = ((ViewGroup.MarginLayoutParams) c0182g).bottomMargin;
                    view.layout(i11, measuredHeight - i19, i13, i18 - i19);
                    return;
                }
                view.layout(i11, view.getMeasuredHeight() + (i12 - i17) + ((ViewGroup.MarginLayoutParams) c0182g).topMargin, i13, view.getMeasuredHeight() + (i14 - i17) + ((ViewGroup.MarginLayoutParams) c0182g).topMargin);
                return;
            }
            if (i15 == 2) {
                int measuredHeight2 = (((i17 - view.getMeasuredHeight()) + ((ViewGroup.MarginLayoutParams) c0182g).topMargin) - ((ViewGroup.MarginLayoutParams) c0182g).bottomMargin) / 2;
                if (flexboxLayoutManager.f6795q != 2) {
                    int i21 = i12 + measuredHeight2;
                    view.layout(i11, i21, i13, view.getMeasuredHeight() + i21);
                    return;
                } else {
                    int i22 = i12 - measuredHeight2;
                    view.layout(i11, i22, i13, view.getMeasuredHeight() + i22);
                    return;
                }
            }
            if (i15 == 3) {
                if (flexboxLayoutManager.f6795q != 2) {
                    int iMax = Math.max(c0177b.f514h - view.getBaseline(), ((ViewGroup.MarginLayoutParams) c0182g).topMargin);
                    view.layout(i11, i12 + iMax, i13, i14 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max(view.getBaseline() + (c0177b.f514h - view.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) c0182g).bottomMargin);
                    view.layout(i11, i12 - iMax2, i13, i14 - iMax2);
                    return;
                }
            }
            if (i15 != 4) {
                return;
            }
        }
        if (flexboxLayoutManager.f6795q != 2) {
            int i23 = ((ViewGroup.MarginLayoutParams) c0182g).topMargin;
            view.layout(i11, i12 + i23, i13, i14 + i23);
        } else {
            int i24 = ((ViewGroup.MarginLayoutParams) c0182g).bottomMargin;
            view.layout(i11, i12 - i24, i13, i14 - i24);
        }
    }

    /* JADX INFO: renamed from: B */
    public void m411B(View view, C0177b c0177b, boolean z9, int i11, int i12, int i13, int i14) {
        InterfaceC0176a interfaceC0176a = (InterfaceC0176a) view.getLayoutParams();
        int i15 = ((FlexboxLayoutManager) this.f523b).f6796r;
        C0182g c0182g = (C0182g) interfaceC0176a;
        int i16 = c0182g.f545s;
        if (i16 != -1) {
            i15 = i16;
        }
        int i17 = c0177b.f509c;
        if (i15 != 0) {
            if (i15 == 1) {
                if (!z9) {
                    view.layout(((i11 + i17) - view.getMeasuredWidth()) - ((ViewGroup.MarginLayoutParams) c0182g).rightMargin, i12, ((i13 + i17) - view.getMeasuredWidth()) - ((ViewGroup.MarginLayoutParams) c0182g).rightMargin, i14);
                    return;
                }
                view.layout(view.getMeasuredWidth() + (i11 - i17) + ((ViewGroup.MarginLayoutParams) c0182g).leftMargin, i12, view.getMeasuredWidth() + (i13 - i17) + ((ViewGroup.MarginLayoutParams) c0182g).leftMargin, i14);
                return;
            }
            if (i15 == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int marginStart = ((marginLayoutParams.getMarginStart() + (i17 - view.getMeasuredWidth())) - marginLayoutParams.getMarginEnd()) / 2;
                if (z9) {
                    view.layout(i11 - marginStart, i12, i13 - marginStart, i14);
                    return;
                } else {
                    view.layout(i11 + marginStart, i12, i13 + marginStart, i14);
                    return;
                }
            }
            if (i15 != 3 && i15 != 4) {
                return;
            }
        }
        if (z9) {
            int i18 = ((ViewGroup.MarginLayoutParams) c0182g).rightMargin;
            view.layout(i11 - i18, i12, i13 - i18, i14);
        } else {
            int i19 = ((ViewGroup.MarginLayoutParams) c0182g).leftMargin;
            view.layout(i11 + i19, i12, i13 + i19, i14);
        }
    }

    /* JADX INFO: renamed from: C */
    public int m412C(int i11, int i12) {
        while (i11 > i12) {
            char cCharAt = ((Layout) this.f523b).getText().charAt(i11 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((AbstractC6405j.m14279g(cCharAt, SpenSettingSelectionInfo.FIND_TYPE_PAINTING) < 0 || AbstractC6405j.m14279g(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i11;
            }
            i11--;
        }
        return i11;
    }

    /* JADX INFO: renamed from: D */
    public void m413D(String method, AbstractC10860e0 abstractC10860e0) {
        AbstractC6405j.m14278f(method, "method");
        if (method.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true");
        }
        if (abstractC10860e0 == null) {
            if (method.equals("POST") || method.equals("PUT") || method.equals("PATCH") || method.equals("PROPPATCH") || method.equals("REPORT")) {
                throw new IllegalArgumentException(AbstractC2834b.m8493j("method ", method, " must have a request body.").toString());
            }
        } else if (!AbstractC9779t.m19014a(method)) {
            throw new IllegalArgumentException(AbstractC2834b.m8493j("method ", method, " must not have a request body.").toString());
        }
        this.f524c = method;
        this.f526e = abstractC10860e0;
    }

    /* JADX INFO: renamed from: E */
    public void m414E(AbstractC10860e0 body) {
        AbstractC6405j.m14278f(body, "body");
        m413D("POST", body);
    }

    /* JADX INFO: renamed from: F */
    public void m415F(JSONObject jSONObject) {
        try {
            ((SharedPreferences) this.f525d).edit().putInt("oq-3g", jSONObject.getInt("oq-3g") * SpenSettingSelectionInfo.FIND_TYPE_FORMULA).putInt("dq-3g", jSONObject.getInt("dq-3g") * SpenSettingSelectionInfo.FIND_TYPE_FORMULA).putInt("oq-w", jSONObject.getInt("oq-w") * SpenSettingSelectionInfo.FIND_TYPE_FORMULA).putInt("dq-w", jSONObject.getInt("dq-w") * SpenSettingSelectionInfo.FIND_TYPE_FORMULA).putString("dom", "https://" + jSONObject.getString("dom")).putString("uri", jSONObject.getString("uri")).putString("bat-uri", jSONObject.getString("bat-uri")).putString("lgt", jSONObject.getString("lgt")).putInt("rint", jSONObject.getInt("rint")).putLong("policy_received_date", System.currentTimeMillis()).apply();
            EnumC3290c.DLS.m10002a("https://" + jSONObject.getString("dom"));
            EnumC3289b.DLS_DIR.m10001a(jSONObject.getString("uri"));
            EnumC3289b.DLS_DIR_BAT.m10001a(jSONObject.getString("bat-uri"));
            AbstractC10217o7.m19478d("dq-3g: " + (jSONObject.getInt("dq-3g") * SpenSettingSelectionInfo.FIND_TYPE_FORMULA) + ", dq-w: " + (jSONObject.getInt("dq-w") * SpenSettingSelectionInfo.FIND_TYPE_FORMULA) + ", oq-3g: " + (jSONObject.getInt("oq-3g") * SpenSettingSelectionInfo.FIND_TYPE_FORMULA) + ", oq-w: " + (jSONObject.getInt("oq-w") * SpenSettingSelectionInfo.FIND_TYPE_FORMULA));
        } catch (JSONException e2) {
            AbstractC10217o7.m19481g("Fail to save policy" + e2.getMessage());
            AbstractC10217o7.m19478d("[GetPolicyClient] " + e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b0  */
    /* JADX INFO: renamed from: G */
    public void m416G(int i11, int i12, C0177b c0177b, int i13, int i14, boolean z9) {
        float f11;
        boolean z11;
        int iMax;
        boolean z12;
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) this.f523b;
        int i15 = c0177b.f507a;
        float f12 = c0177b.f513g;
        float f13 = 0.0f;
        if (f12 <= 0.0f || i13 > i15) {
            return;
        }
        float f14 = (i15 - i13) / f12;
        c0177b.f507a = i14 + c0177b.f508b;
        if (!z9) {
            c0177b.f509c = Integer.MIN_VALUE;
        }
        int i16 = 0;
        boolean z13 = false;
        int i17 = 0;
        float f15 = 0.0f;
        while (i16 < c0177b.f510d) {
            int i18 = c0177b.f517k + i16;
            View viewM3579a1 = flexboxLayoutManager.m3579a1(i18);
            if (viewM3579a1 == null || viewM3579a1.getVisibility() == 8) {
                f11 = f13;
                f14 = f14;
                z11 = z13;
                i16 = i16;
            } else {
                InterfaceC0176a interfaceC0176a = (InterfaceC0176a) viewM3579a1.getLayoutParams();
                int i19 = flexboxLayoutManager.f6794p;
                f11 = f13;
                if (i19 == 0 || i19 == 1) {
                    f14 = f14;
                    z11 = z13;
                    int measuredWidth = viewM3579a1.getMeasuredWidth();
                    long[] jArr = (long[]) this.f527f;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i18];
                    }
                    int measuredHeight = viewM3579a1.getMeasuredHeight();
                    long[] jArr2 = (long[]) this.f527f;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i18] >> 32);
                    }
                    if (((boolean[]) this.f524c)[i18]) {
                        i16 = i16;
                    } else {
                        C0182g c0182g = (C0182g) interfaceC0176a;
                        float f16 = c0182g.f544f;
                        if (f16 > f11) {
                            float f17 = measuredWidth - (f14 * f16);
                            if (i16 == c0177b.f510d - 1) {
                                f17 += f15;
                                f15 = f11;
                            }
                            int iRound = Math.round(f17);
                            int i21 = c0182g.f538L;
                            if (iRound < i21) {
                                ((boolean[]) this.f524c)[i18] = true;
                                c0177b.f513g -= f16;
                                z11 = true;
                                iRound = i21;
                            } else {
                                float f18 = (f17 - iRound) + f15;
                                double d11 = f18;
                                if (d11 > 1.0d) {
                                    iRound++;
                                    f18 -= 1.0f;
                                } else if (d11 < -1.0d) {
                                    iRound--;
                                    f18 += 1.0f;
                                }
                                f15 = f18;
                            }
                            int iM445r = m445r(i12, interfaceC0176a, c0177b.f515i);
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                            viewM3579a1.measure(iMakeMeasureSpec, iM445r);
                            int measuredWidth2 = viewM3579a1.getMeasuredWidth();
                            int measuredHeight2 = viewM3579a1.getMeasuredHeight();
                            m424O(i18, iMakeMeasureSpec, iM445r, viewM3579a1);
                            flexboxLayoutManager.m3590l1(viewM3579a1, i18);
                            measuredWidth = measuredWidth2;
                            measuredHeight = measuredHeight2;
                        } else {
                            i16 = i16;
                        }
                    }
                    C0182g c0182g2 = (C0182g) interfaceC0176a;
                    int iMax2 = Math.max(i17, flexboxLayoutManager.m3578Z0(viewM3579a1) + measuredHeight + ((ViewGroup.MarginLayoutParams) c0182g2).topMargin + ((ViewGroup.MarginLayoutParams) c0182g2).bottomMargin);
                    c0177b.f507a = measuredWidth + ((ViewGroup.MarginLayoutParams) c0182g2).leftMargin + ((ViewGroup.MarginLayoutParams) c0182g2).rightMargin + c0177b.f507a;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewM3579a1.getMeasuredHeight();
                    long[] jArr3 = (long[]) this.f527f;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i18] >> 32);
                    }
                    int measuredWidth3 = viewM3579a1.getMeasuredWidth();
                    long[] jArr4 = (long[]) this.f527f;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i18];
                    }
                    if (((boolean[]) this.f524c)[i18]) {
                        z12 = z13;
                    } else {
                        C0182g c0182g3 = (C0182g) interfaceC0176a;
                        float f19 = c0182g3.f544f;
                        if (f19 > f11) {
                            float f21 = measuredHeight3 - (f14 * f19);
                            if (i16 == c0177b.f510d - 1) {
                                f21 += f15;
                                f15 = f11;
                            }
                            int iRound2 = Math.round(f21);
                            int i22 = c0182g3.f539M;
                            if (iRound2 < i22) {
                                ((boolean[]) this.f524c)[i18] = true;
                                c0177b.f513g -= f19;
                                z12 = true;
                                iRound2 = i22;
                            } else {
                                float f22 = (f21 - iRound2) + f15;
                                boolean z14 = z13;
                                double d12 = f22;
                                if (d12 > 1.0d) {
                                    iRound2++;
                                    f22 -= 1.0f;
                                } else if (d12 < -1.0d) {
                                    iRound2--;
                                    f22 += 1.0f;
                                }
                                f15 = f22;
                                z12 = z14;
                            }
                            int iM447t = m447t(i11, interfaceC0176a, c0177b.f515i);
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                            viewM3579a1.measure(iM447t, iMakeMeasureSpec2);
                            int measuredWidth4 = viewM3579a1.getMeasuredWidth();
                            int measuredHeight4 = viewM3579a1.getMeasuredHeight();
                            m424O(i18, iM447t, iMakeMeasureSpec2, viewM3579a1);
                            flexboxLayoutManager.m3590l1(viewM3579a1, i18);
                            measuredWidth3 = measuredWidth4;
                            measuredHeight3 = measuredHeight4;
                        } else {
                            z12 = z13;
                        }
                    }
                    C0182g c0182g4 = (C0182g) interfaceC0176a;
                    iMax = Math.max(i17, flexboxLayoutManager.m3578Z0(viewM3579a1) + measuredWidth3 + ((ViewGroup.MarginLayoutParams) c0182g4).leftMargin + ((ViewGroup.MarginLayoutParams) c0182g4).rightMargin);
                    c0177b.f507a = measuredHeight3 + ((ViewGroup.MarginLayoutParams) c0182g4).topMargin + ((ViewGroup.MarginLayoutParams) c0182g4).bottomMargin + c0177b.f507a;
                    z11 = z12;
                    i16 = i16;
                }
                c0177b.f509c = Math.max(c0177b.f509c, iMax);
                i17 = iMax;
            }
            i16++;
            z13 = z11;
            f13 = f11;
            f14 = f14;
        }
        if (!z13 || i15 == c0177b.f507a) {
            return;
        }
        m416G(i11, i12, c0177b, i13, i14, true);
    }

    /* JADX INFO: renamed from: H */
    public void m417H(View view, int i11, int i12) {
        C0182g c0182g = (C0182g) ((InterfaceC0176a) view.getLayoutParams());
        int i13 = (i11 - ((ViewGroup.MarginLayoutParams) c0182g).leftMargin) - ((ViewGroup.MarginLayoutParams) c0182g).rightMargin;
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) this.f523b;
        int iMin = Math.min(Math.max(i13 - flexboxLayoutManager.m3578Z0(view), c0182g.f538L), c0182g.f540Q);
        long[] jArr = (long[]) this.f527f;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i12] >> 32) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        m424O(i12, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        flexboxLayoutManager.m3590l1(view, i12);
    }

    /* JADX INFO: renamed from: I */
    public void m418I(View view, int i11, int i12) {
        C0182g c0182g = (C0182g) ((InterfaceC0176a) view.getLayoutParams());
        int i13 = (i11 - ((ViewGroup.MarginLayoutParams) c0182g).topMargin) - ((ViewGroup.MarginLayoutParams) c0182g).bottomMargin;
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) this.f523b;
        int iMin = Math.min(Math.max(i13 - flexboxLayoutManager.m3578Z0(view), c0182g.f539M), c0182g.f541X);
        long[] jArr = (long[]) this.f527f;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i12] : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        m424O(i12, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        flexboxLayoutManager.m3590l1(view, i12);
    }

    /* JADX INFO: renamed from: J */
    public void m419J(int i11) {
        View viewM3579a1;
        int i12;
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) this.f523b;
        if (i11 >= flexboxLayoutManager.f6803y.m2008b()) {
            return;
        }
        int i13 = flexboxLayoutManager.f6794p;
        if (flexboxLayoutManager.f6796r != 4) {
            for (C0177b c0177b : flexboxLayoutManager.f6800v) {
                for (Integer num : c0177b.f516j) {
                    View viewM3579a2 = flexboxLayoutManager.m3579a1(num.intValue());
                    if (i13 == 0 || i13 == 1) {
                        m418I(viewM3579a2, c0177b.f509c, num.intValue());
                    } else {
                        if (i13 != 2 && i13 != 3) {
                            throw new IllegalArgumentException(AbstractC8471a.m17545f(i13, "Invalid flex direction: "));
                        }
                        m417H(viewM3579a2, c0177b.f509c, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = (int[]) this.f525d;
        List list = flexboxLayoutManager.f6800v;
        int size = list.size();
        for (int i14 = iArr != null ? iArr[i11] : 0; i14 < size; i14++) {
            C0177b c0177b2 = (C0177b) list.get(i14);
            int i15 = c0177b2.f510d;
            for (int i16 = 0; i16 < i15; i16++) {
                int i17 = c0177b2.f517k + i16;
                if (i16 < flexboxLayoutManager.f6803y.m2008b() && (viewM3579a1 = flexboxLayoutManager.m3579a1(i17)) != null && viewM3579a1.getVisibility() != 8 && ((i12 = ((C0182g) ((InterfaceC0176a) viewM3579a1.getLayoutParams())).f545s) == -1 || i12 == 4)) {
                    if (i13 == 0 || i13 == 1) {
                        m418I(viewM3579a1, c0177b2.f509c, i17);
                    } else {
                        if (i13 != 2 && i13 != 3) {
                            throw new IllegalArgumentException(AbstractC8471a.m17545f(i13, "Invalid flex direction: "));
                        }
                        m417H(viewM3579a1, c0177b2.f509c, i17);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public void m420K(Class type, Object obj) {
        AbstractC6405j.m14278f(type, "type");
        if (obj == null) {
            ((LinkedHashMap) this.f527f).remove(type);
            return;
        }
        if (((LinkedHashMap) this.f527f).isEmpty()) {
            this.f527f = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f527f;
        Object objCast = type.cast(obj);
        AbstractC6405j.m14275c(objCast);
        linkedHashMap.put(type, objCast);
    }

    /* JADX INFO: renamed from: L */
    public byte[] m421L(byte[] bArr, int i11, int i12, byte[] bArr2, C9809a c9809a) {
        int i13 = i11;
        if (((i13 >>> i12) << i12) != i13) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        C9809a c9809a2 = new C9809a(c9809a);
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int i16 = 1;
            if (i15 >= (1 << i12)) {
                return ((C5599a) linkedList.get(i14)).f25551a;
            }
            c9809a2.m19042I(i14);
            int i17 = i13 + i15;
            c9809a2.m19037D(i17);
            C4208e c4208e = (C4208e) this.f526e;
            C9809a c9809a3 = new C9809a(c9809a2);
            AbstractC5603e abstractC5603e = (AbstractC5603e) c4208e.f21324b;
            int i18 = abstractC5603e.f25568c;
            byte[][] bArr3 = new byte[i18][];
            int i19 = i14;
            while (i19 < i18) {
                C9809a c9809a4 = new C9809a(c9809a2);
                byte[] bArr4 = (byte[]) c9809a4.f40245b;
                c9809a4.m19042I(5);
                c9809a4.m19037D(c9809a2.m19047z());
                AbstractC1064d.m2615C(i19, 24, bArr4);
                AbstractC1064d.m2615C(0, 28, bArr4);
                int i21 = i18;
                byte[][] bArr5 = bArr3;
                byte[] bArrMo13114d = abstractC5603e.mo13114d(c9809a4, bArr2, bArr);
                c9809a4.m19042I(0);
                c9809a4.m19037D(c9809a2.m19047z());
                AbstractC1064d.m2615C(i19, 24, bArr4);
                AbstractC1064d.m2615C(0, 28, bArr4);
                int i22 = i19;
                bArr5[i22] = c4208e.m11658N(bArrMo13114d, 0, 15, bArr2, c9809a4);
                i19 = i22 + 1;
                bArr3 = bArr5;
                i18 = i21;
                i16 = 1;
            }
            int i23 = i16;
            c9809a3.m19042I(i23);
            c9809a3.m19037D(c9809a2.m19047z());
            byte[] bArrMo13116f = abstractC5603e.mo13116f(c9809a3, bArr2, AbstractC1064d.m2655p(bArr3));
            c9809a2.m19042I(2);
            c9809a2.m19040G(i23);
            c9809a2.m19041H(i17);
            int i24 = i23;
            while (!linkedList.isEmpty() && ((C5599a) linkedList.get(0)).f25552b == i24) {
                i17 = (i17 - i23) / 2;
                c9809a2.m19041H(i17);
                bArrMo13116f = ((AbstractC5603e) this.f525d).mo13112b(bArr2, c9809a2, ((C5599a) linkedList.remove(0)).f25551a, bArrMo13116f);
                i24++;
                c9809a2.m19040G(i24);
            }
            linkedList.add(0, new C5599a(bArrMo13116f, i24));
            i15++;
            i13 = i11;
            i14 = 0;
        }
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: M */
    public InterfaceC7676o mo422M(C10473f c10473f) {
        return ((C1219i) this.f523b).mo422M(c10473f);
    }

    /* JADX INFO: renamed from: N */
    public void m423N(EnumC6188c newConfigType, boolean z9) {
        AbstractC6405j.m14278f(newConfigType, "newConfigType");
        List<C6186a> listM15780j = AbstractC7333p.m15780j((C6186a) this.f524c, (C6186a) this.f525d, (C6186a) this.f526e, (C6186a) this.f527f);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM15780j, 10));
        for (C6186a c6186a : listM15780j) {
            arrayList.add(AbstractC7333p.m15780j(c6186a.f27524a, c6186a.f27525b));
        }
        for (C6660c c6660c : AbstractC7333p.m15776f(arrayList)) {
            C6661d c6661dM14006a = newConfigType.m14006a();
            if (c6661dM14006a == null) {
                c6660c.getClass();
                throw new IllegalArgumentException("springConfig is required");
            }
            c6660c.f29046a = c6661dM14006a;
            if (z9) {
                c6661dM14006a.f29058b = 600.0d;
                c6661dM14006a.f29057a = 50.0d;
            } else {
                c6661dM14006a.f29058b = 266.4d;
                c6661dM14006a.f29057a = 34.0d;
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public void m424O(int i11, int i12, int i13, View view) {
        long[] jArr = (long[]) this.f526e;
        if (jArr != null) {
            jArr[i11] = (((long) i12) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) i13) << 32);
        }
        long[] jArr2 = (long[]) this.f527f;
        if (jArr2 != null) {
            jArr2[i11] = (((long) view.getMeasuredHeight()) << 32) | (((long) view.getMeasuredWidth()) & SeslTokenColorPrimitives.basic_token_gray_white);
        }
    }

    /* JADX INFO: renamed from: P */
    public void m425P(String url) {
        AbstractC6405j.m14278f(url, "url");
        if (AbstractC12172v.m21694o(url, "ws:", true)) {
            String strSubstring = url.substring(3);
            AbstractC6405j.m14277e(strSubstring, "this as java.lang.String).substring(startIndex)");
            url = "http:".concat(strSubstring);
        } else if (AbstractC12172v.m21694o(url, "wss:", true)) {
            String strSubstring2 = url.substring(4);
            AbstractC6405j.m14277e(strSubstring2, "this as java.lang.String).substring(startIndex)");
            url = "https:".concat(strSubstring2);
        }
        AbstractC6405j.m14278f(url, "<this>");
        C10881t c10881t = new C10881t();
        c10881t.m20269d(null, url);
        this.f523b = c10881t.m20266a();
    }

    /* JADX INFO: renamed from: Q */
    public byte[] m426Q(int i11, C5600b c5600b, byte[] bArr, byte[] bArr2, C9809a c9809a) {
        AbstractC5603e abstractC5603e = (AbstractC5603e) this.f525d;
        C9809a c9809a2 = new C9809a(c9809a);
        byte[] bArr3 = (byte[]) c9809a2.f40245b;
        int i12 = 0;
        c9809a2.m19042I(0);
        c9809a2.m19037D(i11);
        byte[] bArr4 = c5600b.f25553a;
        byte[][] bArr5 = c5600b.f25554b;
        C4208e c4208e = (C4208e) this.f526e;
        C9809a c9809a3 = new C9809a(c9809a2);
        AbstractC5603e abstractC5603e2 = (AbstractC5603e) c4208e.f21324b;
        int i13 = abstractC5603e2.f25568c;
        int i14 = abstractC5603e2.f25566a;
        int[] iArr = new int[i13];
        c4208e.m11653G(bArr, 0, iArr, 0, abstractC5603e2.f25569d);
        int i15 = 0;
        for (int i16 = 0; i16 < abstractC5603e2.f25569d; i16++) {
            i15 += 15 - iArr[i16];
        }
        int i17 = abstractC5603e2.f25570e * abstractC5603e2.f25567b;
        c4208e.m11653G(AbstractC1064d.m2617E(i15 << (8 - (i17 % 8))), 4 - ((i17 + 7) / 8), iArr, abstractC5603e2.f25569d, abstractC5603e2.f25570e);
        byte[] bArr6 = new byte[i14];
        byte[][] bArr7 = new byte[i13][];
        int i18 = 0;
        while (i18 < i13) {
            AbstractC1064d.m2615C(i18, 24, bArr3);
            System.arraycopy(bArr4, i18 * i14, bArr6, 0, i14);
            int i19 = i14;
            int i21 = iArr[i18];
            int i22 = i13;
            byte[] bArr8 = bArr6;
            C4208e c4208e2 = c4208e;
            bArr7[i18] = c4208e2.m11658N(bArr8, i21, 15 - i21, bArr2, c9809a2);
            i18++;
            c4208e = c4208e2;
            abstractC5603e2 = abstractC5603e2;
            bArr6 = bArr8;
            i13 = i22;
            i14 = i19;
        }
        c9809a3.m19042I(1);
        c9809a3.m19037D(c9809a2.m19047z());
        byte[] bArrMo13116f = abstractC5603e2.mo13116f(c9809a3, bArr2, AbstractC1064d.m2655p(bArr7));
        c9809a2.m19042I(2);
        c9809a2.m19041H(i11);
        while (i12 < abstractC5603e.f25575j) {
            int i23 = i12 + 1;
            c9809a2.m19040G(i23);
            if (((1 << i12) & i11) == 0) {
                c9809a2.m19041H(AbstractC1064d.m2643d(28, bArr3) / 2);
                bArrMo13116f = abstractC5603e.mo13112b(bArr2, c9809a2, bArrMo13116f, bArr5[i12]);
            } else {
                c9809a2.m19041H((AbstractC1064d.m2643d(28, bArr3) - 1) / 2);
                bArrMo13116f = abstractC5603e.mo13112b(bArr2, c9809a2, bArr5[i12], bArrMo13116f);
            }
            i12 = i23;
        }
        return bArrMo13116f;
    }

    /* JADX INFO: renamed from: R */
    public C5600b m427R(byte[] bArr, byte[] bArr2, int i11, byte[] bArr3, C9809a c9809a) {
        int i12 = ((AbstractC5603e) this.f525d).f25575j;
        byte[][] bArr4 = new byte[i12][];
        C9809a c9809a2 = new C9809a(c9809a);
        c9809a2.m19042I(2);
        byte[] bArr5 = (byte[]) c9809a.f40245b;
        c9809a2.m19038E(AbstractC1064d.m2643d(0, bArr5));
        c9809a2.m19039F(AbstractC1064d.m2644e(8, bArr5));
        for (int i13 = 0; i13 < i12; i13++) {
            bArr4[i13] = m421L(bArr2, ((i11 >>> i13) ^ 1) << i13, i13, bArr3, c9809a2);
        }
        C9809a c9809a3 = new C9809a(c9809a);
        c9809a3.m19042I(0);
        c9809a3.m19037D(i11);
        C4208e c4208e = (C4208e) this.f526e;
        C9809a c9809a4 = new C9809a(c9809a3);
        byte[] bArr6 = (byte[]) c9809a4.f40245b;
        AbstractC5603e abstractC5603e = (AbstractC5603e) c4208e.f21324b;
        int i14 = abstractC5603e.f25568c;
        int i15 = abstractC5603e.f25570e;
        int[] iArr = new int[i14];
        c4208e.m11653G(bArr, 0, iArr, 0, abstractC5603e.f25569d);
        int i16 = 0;
        for (int i17 = 0; i17 < abstractC5603e.f25569d; i17++) {
            i16 += 15 - iArr[i17];
        }
        int i18 = abstractC5603e.f25567b;
        if (i18 % 8 != 0) {
            i16 <<= 8 - ((i15 * i18) % 8);
        }
        c4208e.m11653G(AbstractC1064d.m2617E(i16), 4 - (((i15 * i18) + 7) / 8), iArr, abstractC5603e.f25569d, abstractC5603e.f25570e);
        byte[][] bArr7 = new byte[i14][];
        int i19 = 0;
        while (i19 < i14) {
            c9809a4.m19042I(5);
            c9809a4.m19037D(c9809a3.m19047z());
            AbstractC1064d.m2615C(i19, 24, bArr6);
            AbstractC1064d.m2615C(0, 28, bArr6);
            int i21 = i14;
            byte[] bArrMo13114d = abstractC5603e.mo13114d(c9809a4, bArr3, bArr2);
            c9809a4.m19042I(0);
            c9809a4.m19037D(c9809a3.m19047z());
            AbstractC1064d.m2615C(i19, 24, bArr6);
            AbstractC1064d.m2615C(0, 28, bArr6);
            C9809a c9809a5 = c9809a4;
            AbstractC5603e abstractC5603e2 = abstractC5603e;
            C4208e c4208e2 = c4208e;
            bArr7[i19] = c4208e2.m11658N(bArrMo13114d, 0, iArr[i19], bArr3, c9809a5);
            i19++;
            i14 = i21;
            c4208e = c4208e2;
            abstractC5603e = abstractC5603e2;
            c9809a4 = c9809a5;
        }
        return new C5600b(AbstractC1064d.m2655p(bArr7), bArr4);
    }

    @Override // p256k2.InterfaceC6298l
    /* JADX INFO: renamed from: a */
    public boolean mo428a() {
        ArrayList arrayList = (ArrayList) this.f527f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((C6297k) arrayList.get(i11)).f27801a.mo428a()) {
                return true;
            }
        }
        return false;
    }

    @Override // p143f9.InterfaceC4677j
    public void accept(Object obj, Object obj2) {
        BinderC6336i binderC6336i = new BinderC6336i((C6337j) this.f523b, (AtomicReference) this.f524c, (C1610h) obj2, (InterfaceC6117a) this.f525d);
        C6334g c6334g = (C6334g) ((C6338k) obj).m3606q();
        C6328a c6328a = (C6328a) this.f526e;
        BinderC6330c binderC6330c = (BinderC6330c) this.f527f;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(c6334g.f37126i);
        AbstractC8926c.m18196d(parcelObtain, binderC6336i);
        AbstractC8926c.m18195c(parcelObtain, c6328a);
        AbstractC8926c.m18196d(parcelObtain, binderC6330c);
        c6334g.m18190m(parcelObtain, 2);
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: b */
    public boolean mo429b() {
        return ((AbstractC0522b1) this.f527f) != null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f4 A[Catch: IOException -> 0x00f7, TRY_LEAVE, TryCatch #1 {IOException -> 0x00f7, blocks: (B:34:0x00eb, B:35:0x00ee, B:37:0x00f4), top: B:54:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0121 A[Catch: IOException -> 0x0124, TRY_LEAVE, TryCatch #3 {IOException -> 0x0124, blocks: (B:45:0x0118, B:46:0x011b, B:48:0x0121), top: B:58:0x0118 }] */
    @Override // mo.InterfaceC7289a
    /* JADX INFO: renamed from: c */
    public int mo430c() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        int i11;
        HttpsURLConnection httpsURLConnection2;
        InterfaceC10383a interfaceC10383a = (InterfaceC10383a) this.f526e;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f525d;
        BufferedReader bufferedReader = null;
        try {
            try {
                if (((HttpsURLConnection) this.f527f).getResponseCode() != 200) {
                    AbstractC10217o7.m19477c("Fail to get Policy. Response code : " + ((HttpsURLConnection) this.f527f).getResponseCode());
                    i11 = -61;
                } else {
                    i11 = 0;
                }
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(((HttpsURLConnection) this.f527f).getInputStream()));
                try {
                    String line = bufferedReader2.readLine();
                    AbstractC10217o7.m19478d(line);
                    JSONObject jSONObject = new JSONObject(line);
                    int i12 = jSONObject.getInt("rc");
                    if (i12 == 1000) {
                        AbstractC10217o7.m19476b("GetPolicyClient", "Get Policy Success");
                        if (TextUtils.isEmpty(sharedPreferences.getString("lgt", "")) && interfaceC10383a != null && jSONObject.getString("lgt").equals("rtb")) {
                            interfaceC10383a.onResult(Boolean.TRUE);
                        }
                        m415F(jSONObject);
                    } else if (i12 == 1201) {
                        AbstractC10217o7.m19476b("GetPolicyClient", "Result code : 1201, quota should be changed to zero");
                        sharedPreferences.edit().putInt("oq-3g", 0).putInt("dq-3g", 0).putInt("oq-w", 0).putInt("dq-w", 0).putLong("policy_received_date", System.currentTimeMillis()).apply();
                    } else {
                        AbstractC10217o7.m19481g("Fail to get Policy; Invalid Message. Result code : " + i12);
                        i11 = -61;
                    }
                    try {
                        bufferedReader2.close();
                        HttpsURLConnection httpsURLConnection3 = (HttpsURLConnection) this.f527f;
                        if (httpsURLConnection3 != null) {
                            httpsURLConnection3.disconnect();
                        }
                    } catch (IOException unused) {
                    }
                } catch (Exception unused2) {
                    bufferedReader = bufferedReader2;
                    AbstractC10217o7.m19477c("Fail to get Policy");
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            httpsURLConnection2 = (HttpsURLConnection) this.f527f;
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                        } catch (IOException unused3) {
                            i11 = -61;
                            boolean zIsEmpty = TextUtils.isEmpty(sharedPreferences.getString("dom", ""));
                            if (i11 == -61) {
                                sharedPreferences.edit().putLong("policy_received_date", System.currentTimeMillis()).apply();
                            }
                            return i11;
                        }
                    } else {
                        httpsURLConnection2 = (HttpsURLConnection) this.f527f;
                        if (httpsURLConnection2 != null) {
                            httpsURLConnection2.disconnect();
                        }
                    }
                    i11 = -61;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            httpsURLConnection = (HttpsURLConnection) this.f527f;
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                        } catch (IOException unused4) {
                            throw th;
                        }
                    } else {
                        httpsURLConnection = (HttpsURLConnection) this.f527f;
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused5) {
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(sharedPreferences.getString("dom", ""));
        if (i11 == -61 && !zIsEmpty2) {
            sharedPreferences.edit().putLong("policy_received_date", System.currentTimeMillis()).apply();
        }
        return i11;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p256k2.InterfaceC6298l
    /* JADX INFO: renamed from: d */
    public float mo431d() {
        return ((Number) this.f525d.getValue()).floatValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p256k2.InterfaceC6298l
    /* JADX INFO: renamed from: e */
    public float mo432e() {
        return ((Number) this.f526e.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: f */
    public void m433f(String name, String value) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(value, "value");
        ((C1080c) this.f525d).m2688b(name, value);
    }

    /* JADX INFO: renamed from: g */
    public C10762a m434g() {
        Map mapUnmodifiableMap;
        C10882u c10882u = (C10882u) this.f523b;
        if (c10882u == null) {
            throw new IllegalStateException("url == null");
        }
        String str = (String) this.f524c;
        C10880s c10880sM2691e = ((C1080c) this.f525d).m2691e();
        AbstractC10860e0 abstractC10860e0 = (AbstractC10860e0) this.f526e;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f527f;
        byte[] bArr = AbstractC11571b.f44690a;
        AbstractC6405j.m14278f(linkedHashMap, "<this>");
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = C7340w.f30922a;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            AbstractC6405j.m14277e(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        return new C10762a(c10882u, str, c10880sM2691e, abstractC10860e0, mapUnmodifiableMap);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // kotlin.Lazy
    public Object getValue() {
        AbstractC0522b1 abstractC0522b1 = (AbstractC0522b1) this.f527f;
        if (abstractC0522b1 != null) {
            return abstractC0522b1;
        }
        C0534f1 store = (C0534f1) ((AbstractC6406k) this.f524c).invoke();
        InterfaceC0528d1 factory = (InterfaceC0528d1) ((Function0) this.f525d).invoke();
        AbstractC11612b extras = (AbstractC11612b) ((AbstractC6406k) this.f526e).invoke();
        AbstractC6405j.m14278f(store, "store");
        AbstractC6405j.m14278f(factory, "factory");
        AbstractC6405j.m14278f(extras, "extras");
        C10725d c10725d = new C10725d(store, factory, extras);
        KClass modelClass = (KClass) this.f523b;
        AbstractC6405j.m14278f(modelClass, "modelClass");
        String strMo14266i = modelClass.mo14266i();
        if (strMo14266i == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        AbstractC0522b1 abstractC0522b1M20063d = c10725d.m20063d("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo14266i), modelClass);
        this.f527f = abstractC0522b1M20063d;
        return abstractC0522b1M20063d;
    }

    /* JADX INFO: renamed from: h */
    public void m435h(C0178c c0178c, int i11, int i12, int i13, int i14, int i15, List list) {
        int iM1972M;
        int iM1968J;
        int paddingStart;
        int paddingEnd;
        boolean z9;
        boolean z11;
        int i16;
        int iM1958x;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        byte b9;
        int i23;
        int i24 = i15;
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) this.f523b;
        boolean zM3583e1 = flexboxLayoutManager.m3583e1();
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        List arrayList = list == null ? new ArrayList() : list;
        c0178c.f521a = arrayList;
        boolean z12 = i24 == -1;
        if (zM3583e1) {
            RecyclerView recyclerView = flexboxLayoutManager.f2930b;
            if (recyclerView != null) {
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                iM1972M = recyclerView.getPaddingStart();
            } else {
                iM1972M = 0;
            }
        } else {
            iM1972M = flexboxLayoutManager.m1972M();
        }
        if (zM3583e1) {
            RecyclerView recyclerView2 = flexboxLayoutManager.f2930b;
            if (recyclerView2 != null) {
                WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                iM1968J = recyclerView2.getPaddingEnd();
            } else {
                iM1968J = 0;
            }
        } else {
            iM1968J = flexboxLayoutManager.m1968J();
        }
        if (zM3583e1) {
            paddingStart = flexboxLayoutManager.m1972M();
        } else {
            RecyclerView recyclerView3 = flexboxLayoutManager.f2930b;
            if (recyclerView3 != null) {
                WeakHashMap weakHashMap3 = AbstractC3898n0.f20462a;
                paddingStart = recyclerView3.getPaddingStart();
            } else {
                paddingStart = 0;
            }
        }
        if (zM3583e1) {
            paddingEnd = flexboxLayoutManager.m1968J();
        } else {
            RecyclerView recyclerView4 = flexboxLayoutManager.f2930b;
            if (recyclerView4 != null) {
                WeakHashMap weakHashMap4 = AbstractC3898n0.f20462a;
                paddingEnd = recyclerView4.getPaddingEnd();
            } else {
                paddingEnd = 0;
            }
        }
        C0177b c0177b = new C0177b();
        int i25 = i14;
        c0177b.f517k = i25;
        int i26 = iM1972M + iM1968J;
        c0177b.f507a = i26;
        int iM2008b = flexboxLayoutManager.f6803y.m2008b();
        int i27 = Integer.MIN_VALUE;
        int i28 = 1;
        int i29 = 0;
        int iCombineMeasuredStates = 0;
        while (i25 < iM2008b) {
            View viewM3579a1 = flexboxLayoutManager.m3579a1(i25);
            if (viewM3579a1 == null) {
                if (i25 == iM2008b - 1) {
                    z9 = zM3583e1;
                    if (c0177b.f510d - c0177b.f511e != 0) {
                        c0177b.f515i = i29;
                        c0177b.f518l = i25;
                        arrayList.add(c0177b);
                    }
                } else {
                    z9 = zM3583e1;
                }
                z11 = z12;
            } else {
                z9 = zM3583e1;
                z11 = z12;
                if (viewM3579a1.getVisibility() == 8) {
                    int i31 = c0177b.f511e + 1;
                    c0177b.f511e = i31;
                    int i32 = c0177b.f510d + 1;
                    c0177b.f510d = i32;
                    if (i25 == iM2008b - 1 && i32 - i31 != 0) {
                        c0177b.f515i = i29;
                        c0177b.f518l = i25;
                        arrayList.add(c0177b);
                    }
                } else {
                    if (viewM3579a1 instanceof CompoundButton) {
                        CompoundButton compoundButton = (CompoundButton) viewM3579a1;
                        C0182g c0182g = (C0182g) ((InterfaceC0176a) compoundButton.getLayoutParams());
                        int i33 = c0182g.f538L;
                        int i34 = c0182g.f539M;
                        Drawable buttonDrawable = compoundButton.getButtonDrawable();
                        int minimumWidth = buttonDrawable == null ? 0 : buttonDrawable.getMinimumWidth();
                        int minimumHeight = buttonDrawable == null ? 0 : buttonDrawable.getMinimumHeight();
                        if (i33 == -1) {
                            i33 = minimumWidth;
                        }
                        c0182g.f538L = i33;
                        if (i34 == -1) {
                            i34 = minimumHeight;
                        }
                        c0182g.f539M = i34;
                    }
                    InterfaceC0176a interfaceC0176a = (InterfaceC0176a) viewM3579a1.getLayoutParams();
                    C0182g c0182g2 = (C0182g) interfaceC0176a;
                    if (c0182g2.f545s == 4) {
                        c0177b.f516j.add(Integer.valueOf(i25));
                    }
                    int iRound = z9 ? ((ViewGroup.MarginLayoutParams) c0182g2).width : ((ViewGroup.MarginLayoutParams) c0182g2).height;
                    float f11 = c0182g2.f544f;
                    float f12 = c0182g2.f543e;
                    float f13 = c0182g2.f537H;
                    if (f13 != -1.0f && mode == 1073741824) {
                        iRound = Math.round(size * f13);
                    }
                    if (z9) {
                        i16 = paddingEnd;
                        iM1958x = AbstractC0589d0.m1958x(flexboxLayoutManager.f2942n, flexboxLayoutManager.f2940l, ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).rightMargin + ((ViewGroup.MarginLayoutParams) c0182g2).leftMargin + i26, iRound, flexboxLayoutManager.mo1733e());
                        int iM1958x2 = AbstractC0589d0.m1958x(flexboxLayoutManager.f2943o, flexboxLayoutManager.f2941m, ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).bottomMargin + ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).topMargin + paddingStart + i16 + i29, ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).height, flexboxLayoutManager.mo1735f());
                        viewM3579a1.measure(iM1958x, iM1958x2);
                        m424O(i25, iM1958x, iM1958x2, viewM3579a1);
                    } else {
                        i16 = paddingEnd;
                        int iM1958x3 = AbstractC0589d0.m1958x(flexboxLayoutManager.f2942n, flexboxLayoutManager.f2940l, ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).rightMargin + ((ViewGroup.MarginLayoutParams) c0182g2).leftMargin + paddingStart + i16 + i29, ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).width, flexboxLayoutManager.mo1733e());
                        iM1958x = AbstractC0589d0.m1958x(flexboxLayoutManager.f2943o, flexboxLayoutManager.f2941m, ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).bottomMargin + ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).topMargin + i26, iRound, flexboxLayoutManager.mo1735f());
                        viewM3579a1.measure(iM1958x3, iM1958x);
                        m424O(i25, iM1958x3, iM1958x, viewM3579a1);
                    }
                    flexboxLayoutManager.m3590l1(viewM3579a1, i25);
                    m436i(viewM3579a1, i25);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewM3579a1.getMeasuredState());
                    int i35 = c0177b.f507a;
                    int measuredWidth = (z9 ? ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).rightMargin : ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).bottomMargin) + (z9 ? ((ViewGroup.MarginLayoutParams) c0182g2).leftMargin : ((ViewGroup.MarginLayoutParams) c0182g2).topMargin) + (z9 ? viewM3579a1.getMeasuredWidth() : viewM3579a1.getMeasuredHeight());
                    int size2 = arrayList.size();
                    if (flexboxLayoutManager.f6795q != 0) {
                        if (!c0182g2.f542Y) {
                            if (mode != 0 && ((i18 = flexboxLayoutManager.f6797s) == -1 || i18 > size2 + 1)) {
                                if (flexboxLayoutManager.m3583e1()) {
                                    i19 = ((C0591e0) viewM3579a1.getLayoutParams()).f2947b.left;
                                    i21 = ((C0591e0) viewM3579a1.getLayoutParams()).f2947b.right;
                                } else {
                                    i19 = ((C0591e0) viewM3579a1.getLayoutParams()).f2947b.top;
                                    i21 = ((C0591e0) viewM3579a1.getLayoutParams()).f2947b.bottom;
                                }
                                int i36 = i19 + i21;
                                if (i36 > 0) {
                                    measuredWidth += i36;
                                }
                                if (size < i35 + measuredWidth) {
                                }
                            }
                            c0177b.f510d += i28;
                            i17 = i27;
                        }
                        if (c0177b.f510d - c0177b.f511e > 0) {
                            int i37 = i25 > 0 ? i25 - 1 : 0;
                            c0177b.f515i = i29;
                            c0177b.f518l = i37;
                            arrayList.add(c0177b);
                            i29 += c0177b.f509c;
                        }
                        if (z9) {
                            if (((ViewGroup.MarginLayoutParams) c0182g2).height == -1) {
                                viewM3579a1.measure(iM1958x, AbstractC0589d0.m1958x(flexboxLayoutManager.f2943o, flexboxLayoutManager.f2941m, flexboxLayoutManager.m1968J() + flexboxLayoutManager.m1972M() + ((ViewGroup.MarginLayoutParams) c0182g2).topMargin + ((ViewGroup.MarginLayoutParams) c0182g2).bottomMargin + i29, ((ViewGroup.MarginLayoutParams) c0182g2).height, flexboxLayoutManager.mo1735f()));
                                m436i(viewM3579a1, i25);
                            }
                        } else if (((ViewGroup.MarginLayoutParams) c0182g2).width == -1) {
                            viewM3579a1.measure(AbstractC0589d0.m1958x(flexboxLayoutManager.f2942n, flexboxLayoutManager.f2940l, flexboxLayoutManager.m1971L() + flexboxLayoutManager.m1969K() + ((ViewGroup.MarginLayoutParams) c0182g2).leftMargin + ((ViewGroup.MarginLayoutParams) c0182g2).rightMargin + i29, ((ViewGroup.MarginLayoutParams) c0182g2).width, flexboxLayoutManager.mo1733e()), iM1958x);
                            m436i(viewM3579a1, i25);
                        }
                        c0177b = new C0177b();
                        c0177b.f510d = i28;
                        c0177b.f507a = i26;
                        c0177b.f517k = i25;
                        i17 = Integer.MIN_VALUE;
                    } else {
                        c0177b.f510d += i28;
                        i17 = i27;
                    }
                    c0177b.f519m |= f12 != 0.0f;
                    c0177b.f520n |= f11 != 0.0f;
                    int[] iArr = (int[]) this.f525d;
                    if (iArr != null) {
                        iArr[i25] = arrayList.size();
                    }
                    c0177b.f507a = (z9 ? ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).rightMargin : ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).bottomMargin) + (z9 ? ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).leftMargin : ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).topMargin) + (z9 ? viewM3579a1.getMeasuredWidth() : viewM3579a1.getMeasuredHeight()) + c0177b.f507a;
                    c0177b.f512f += f12;
                    c0177b.f513g += f11;
                    flexboxLayoutManager.m1977d(FlexboxLayoutManager.f6780N, viewM3579a1);
                    if (flexboxLayoutManager.m3583e1()) {
                        int i38 = ((C0591e0) viewM3579a1.getLayoutParams()).f2947b.left + ((C0591e0) viewM3579a1.getLayoutParams()).f2947b.right;
                        c0177b.f507a += i38;
                        c0177b.f508b += i38;
                    } else {
                        int i39 = ((C0591e0) viewM3579a1.getLayoutParams()).f2947b.top + ((C0591e0) viewM3579a1.getLayoutParams()).f2947b.bottom;
                        c0177b.f507a += i39;
                        c0177b.f508b += i39;
                    }
                    int iMax = Math.max(i17, flexboxLayoutManager.m3578Z0(viewM3579a1) + (z9 ? ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).bottomMargin : ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).rightMargin) + (z9 ? ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).topMargin : ((ViewGroup.MarginLayoutParams) ((C0182g) interfaceC0176a)).leftMargin) + (z9 ? viewM3579a1.getMeasuredHeight() : viewM3579a1.getMeasuredWidth()));
                    c0177b.f509c = Math.max(c0177b.f509c, iMax);
                    if (z9) {
                        if (flexboxLayoutManager.f6795q != 2) {
                            c0177b.f514h = Math.max(c0177b.f514h, viewM3579a1.getBaseline() + ((ViewGroup.MarginLayoutParams) c0182g2).topMargin);
                        } else {
                            c0177b.f514h = Math.max(c0177b.f514h, (viewM3579a1.getMeasuredHeight() - viewM3579a1.getBaseline()) + ((ViewGroup.MarginLayoutParams) c0182g2).bottomMargin);
                        }
                    }
                    if (i25 == iM2008b - 1 && c0177b.f510d - c0177b.f511e != 0) {
                        c0177b.f515i = i29;
                        c0177b.f518l = i25;
                        arrayList.add(c0177b);
                        i29 += c0177b.f509c;
                    }
                    i22 = i15;
                    b9 = -1;
                    if (i22 == -1 || arrayList.size() <= 0) {
                        i23 = 1;
                    } else {
                        i23 = 1;
                        if (((C0177b) arrayList.get(arrayList.size() - 1)).f518l >= i22 && i25 >= i22 && !z11) {
                            i29 = -c0177b.f509c;
                            z12 = true;
                        }
                        if (i29 <= i13 && z12) {
                            return;
                        } else {
                            i27 = iMax;
                        }
                    }
                    z12 = z11;
                    if (i29 <= i13) {
                    }
                    i27 = iMax;
                }
                i25++;
                i24 = i22;
                i28 = i23;
                zM3583e1 = z9;
                iM2008b = iM2008b;
                mode = mode;
                paddingEnd = i16;
                paddingStart = paddingStart;
            }
            i23 = i28;
            z12 = z11;
            i22 = i24;
            mode = mode;
            iM2008b = iM2008b;
            paddingStart = paddingStart;
            i16 = paddingEnd;
            b9 = -1;
            i25++;
            i24 = i22;
            i28 = i23;
            zM3583e1 = z9;
            iM2008b = iM2008b;
            mode = mode;
            paddingEnd = i16;
            paddingStart = paddingStart;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m436i(View view, int i11) {
        boolean z9;
        InterfaceC0176a interfaceC0176a = (InterfaceC0176a) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        C0182g c0182g = (C0182g) interfaceC0176a;
        int i12 = c0182g.f538L;
        boolean z11 = true;
        if (measuredWidth >= i12 && measuredWidth <= (i12 = c0182g.f540Q)) {
            z9 = false;
        } else {
            measuredWidth = i12;
            z9 = true;
        }
        int i13 = c0182g.f539M;
        if (measuredHeight < i13) {
            measuredHeight = i13;
        } else {
            int i14 = c0182g.f541X;
            if (measuredHeight > i14) {
                measuredHeight = i14;
            } else {
                z11 = z9;
            }
        }
        if (z11) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            m424O(i11, iMakeMeasureSpec, iMakeMeasureSpec2, view);
            ((FlexboxLayoutManager) this.f523b).m3590l1(view, i11);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m437j(int i11, List list) {
        int i12 = ((int[]) this.f525d)[i11];
        if (i12 == -1) {
            i12 = 0;
        }
        if (list.size() > i12) {
            list.subList(i12, list.size()).clear();
        }
        int[] iArr = (int[]) this.f525d;
        int length = iArr.length - 1;
        if (i11 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i11, length, -1);
        }
        long[] jArr = (long[]) this.f526e;
        int length2 = jArr.length - 1;
        if (i11 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i11, length2, 0L);
        }
    }

    /* JADX INFO: renamed from: k */
    public C6186a m438k(PointF pointF) {
        C5020e c5020e = new C5020e(new C6658a(Choreographer.getInstance()));
        C6660c c6660c = new C6660c(c5020e);
        HashMap map = (HashMap) c5020e.f23660d;
        String str = c6660c.f29047b;
        if (map.containsKey(str)) {
            throw new IllegalArgumentException("spring is already registered");
        }
        map.put(str, c6660c);
        C6187b c6187b = (C6187b) this.f523b;
        c6660c.f29053h.add(c6187b);
        EnumC6188c enumC6188c = EnumC6188c.MOVE;
        C6661d c6661dM14006a = enumC6188c.m14006a();
        if (c6661dM14006a == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        c6660c.f29046a = c6661dM14006a;
        c6660c.m14745b(pointF.x);
        C5020e c5020e2 = new C5020e(new C6658a(Choreographer.getInstance()));
        C6660c c6660c2 = new C6660c(c5020e2);
        HashMap map2 = (HashMap) c5020e2.f23660d;
        String str2 = c6660c2.f29047b;
        if (map2.containsKey(str2)) {
            throw new IllegalArgumentException("spring is already registered");
        }
        map2.put(str2, c6660c2);
        c6660c2.f29053h.add(c6187b);
        C6661d c6661dM14006a2 = enumC6188c.m14006a();
        if (c6661dM14006a2 == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        c6660c2.f29046a = c6661dM14006a2;
        c6660c2.m14745b(pointF.y);
        return new C6186a(c6660c, c6660c2);
    }

    /* JADX INFO: renamed from: l */
    public void m439l(int i11, int i12, int i13) {
        int size;
        int iM1969K;
        int iM1971L;
        C0179d c0179d;
        int i14;
        int i15;
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) this.f523b;
        int iM2008b = flexboxLayoutManager.f6803y.m2008b();
        boolean[] zArr = (boolean[]) this.f524c;
        if (zArr == null) {
            this.f524c = new boolean[Math.max(iM2008b, 10)];
        } else if (zArr.length < iM2008b) {
            this.f524c = new boolean[Math.max(zArr.length * 2, iM2008b)];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i13 >= flexboxLayoutManager.f6803y.m2008b()) {
            return;
        }
        int i16 = flexboxLayoutManager.f6794p;
        if (i16 == 0 || i16 == 1) {
            int mode = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            int iM3580b1 = flexboxLayoutManager.m3580b1();
            if (mode != 1073741824) {
                size = Math.min(iM3580b1, size);
            }
            iM1969K = flexboxLayoutManager.m1969K();
            iM1971L = flexboxLayoutManager.m1971L();
        } else {
            if (i16 != 2 && i16 != 3) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i16, "Invalid flex direction: "));
            }
            int mode2 = View.MeasureSpec.getMode(i12);
            size = View.MeasureSpec.getSize(i12);
            if (mode2 != 1073741824) {
                size = flexboxLayoutManager.m3580b1();
            }
            iM1969K = flexboxLayoutManager.m1972M();
            iM1971L = flexboxLayoutManager.m1968J();
        }
        int i17 = iM1971L + iM1969K;
        int i18 = size;
        int[] iArr = (int[]) this.f525d;
        int i19 = iArr != null ? iArr[i13] : 0;
        List list = flexboxLayoutManager.f6800v;
        int size2 = list.size();
        while (i19 < size2) {
            C0177b c0177b = (C0177b) list.get(i19);
            int i21 = c0177b.f507a;
            if (i21 >= i18 || !c0177b.f519m) {
                c0179d = this;
                i14 = i11;
                i15 = i12;
                if (i21 > i18 && c0177b.f520n) {
                    c0179d.m416G(i14, i15, c0177b, i18, i17, false);
                }
            } else {
                c0179d = this;
                i14 = i11;
                i15 = i12;
                c0179d.m444q(i14, i15, c0177b, i18, i17, false);
            }
            i19++;
            this = c0179d;
            i11 = i14;
            i12 = i15;
        }
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: m */
    public void mo440m() {
        ((C1219i) this.f524c).mo440m();
        C1219i c1219i = (C1219i) this.f525d;
        ((HashMap) c1219i.f5120c).put((C10473f) this.f526e, new C13188a((InterfaceC9536b) AbstractC7332o.m15749k0((ArrayList) this.f527f)));
    }

    /* JADX INFO: renamed from: n */
    public void m441n(int i11) {
        int[] iArr = (int[]) this.f525d;
        if (iArr == null) {
            this.f525d = new int[Math.max(i11, 10)];
        } else if (iArr.length < i11) {
            this.f525d = Arrays.copyOf((int[]) this.f525d, Math.max(iArr.length * 2, i11));
        }
    }

    /* JADX INFO: renamed from: o */
    public void m442o(int i11) {
        long[] jArr = (long[]) this.f526e;
        if (jArr == null) {
            this.f526e = new long[Math.max(i11, 10)];
        } else if (jArr.length < i11) {
            this.f526e = Arrays.copyOf((long[]) this.f526e, Math.max(jArr.length * 2, i11));
        }
    }

    /* JADX INFO: renamed from: p */
    public void m443p(int i11) {
        long[] jArr = (long[]) this.f527f;
        if (jArr == null) {
            this.f527f = new long[Math.max(i11, 10)];
        } else if (jArr.length < i11) {
            this.f527f = Arrays.copyOf((long[]) this.f527f, Math.max(jArr.length * 2, i11));
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b8  */
    /* JADX INFO: renamed from: q */
    public void m444q(int i11, int i12, C0177b c0177b, int i13, int i14, boolean z9) {
        int i15;
        float f11;
        int iMax;
        double d11;
        int i16;
        int i17;
        double d12;
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) this.f523b;
        float f12 = c0177b.f512f;
        float f13 = 0.0f;
        if (f12 <= 0.0f || i13 < (i15 = c0177b.f507a)) {
            return;
        }
        float f14 = (i13 - i15) / f12;
        c0177b.f507a = i14 + c0177b.f508b;
        if (!z9) {
            c0177b.f509c = Integer.MIN_VALUE;
        }
        int i18 = 0;
        boolean z11 = false;
        int i19 = 0;
        float f15 = 0.0f;
        while (i18 < c0177b.f510d) {
            int i21 = c0177b.f517k + i18;
            View viewM3579a1 = flexboxLayoutManager.m3579a1(i21);
            if (viewM3579a1 == null || viewM3579a1.getVisibility() == 8) {
                i18 = i18;
                f11 = f13;
                f14 = f14;
                z11 = z11;
            } else {
                InterfaceC0176a interfaceC0176a = (InterfaceC0176a) viewM3579a1.getLayoutParams();
                int i22 = flexboxLayoutManager.f6794p;
                f11 = f13;
                if (i22 == 0 || i22 == 1) {
                    int measuredWidth = viewM3579a1.getMeasuredWidth();
                    long[] jArr = (long[]) this.f527f;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i21];
                    }
                    int measuredHeight = viewM3579a1.getMeasuredHeight();
                    long[] jArr2 = (long[]) this.f527f;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i21] >> 32);
                    }
                    if (((boolean[]) this.f524c)[i21]) {
                        z11 = z11;
                    } else {
                        C0182g c0182g = (C0182g) interfaceC0176a;
                        float f16 = c0182g.f543e;
                        if (f16 > f11) {
                            float f17 = (f14 * f16) + measuredWidth;
                            if (i18 == c0177b.f510d - 1) {
                                f17 += f15;
                                f15 = f11;
                            }
                            int iRound = Math.round(f17);
                            int i23 = c0182g.f540Q;
                            if (iRound > i23) {
                                ((boolean[]) this.f524c)[i21] = true;
                                c0177b.f512f -= f16;
                                z11 = true;
                                iRound = i23;
                            } else {
                                float f18 = (f17 - iRound) + f15;
                                double d13 = f18;
                                if (d13 > 1.0d) {
                                    iRound++;
                                    d11 = d13 - 1.0d;
                                } else {
                                    if (d13 < -1.0d) {
                                        iRound--;
                                        d11 = d13 + 1.0d;
                                    }
                                    f15 = f18;
                                    z11 = z11;
                                }
                                f18 = (float) d11;
                                f15 = f18;
                                z11 = z11;
                            }
                            int iM445r = m445r(i12, interfaceC0176a, c0177b.f515i);
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                            viewM3579a1.measure(iMakeMeasureSpec, iM445r);
                            measuredWidth = viewM3579a1.getMeasuredWidth();
                            int measuredHeight2 = viewM3579a1.getMeasuredHeight();
                            m424O(i21, iMakeMeasureSpec, iM445r, viewM3579a1);
                            flexboxLayoutManager.m3590l1(viewM3579a1, i21);
                            measuredHeight = measuredHeight2;
                        } else {
                            z11 = z11;
                        }
                    }
                    C0182g c0182g2 = (C0182g) interfaceC0176a;
                    int iMax2 = Math.max(i19, flexboxLayoutManager.m3578Z0(viewM3579a1) + measuredHeight + ((ViewGroup.MarginLayoutParams) c0182g2).topMargin + ((ViewGroup.MarginLayoutParams) c0182g2).bottomMargin);
                    c0177b.f507a = measuredWidth + ((ViewGroup.MarginLayoutParams) c0182g2).leftMargin + ((ViewGroup.MarginLayoutParams) c0182g2).rightMargin + c0177b.f507a;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewM3579a1.getMeasuredHeight();
                    long[] jArr3 = (long[]) this.f527f;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i21] >> 32);
                    }
                    int measuredWidth2 = viewM3579a1.getMeasuredWidth();
                    long[] jArr4 = (long[]) this.f527f;
                    if (jArr4 != null) {
                        measuredWidth2 = (int) jArr4[i21];
                    }
                    if (!((boolean[]) this.f524c)[i21]) {
                        C0182g c0182g3 = (C0182g) interfaceC0176a;
                        float f19 = c0182g3.f543e;
                        if (f19 > f11) {
                            float f21 = (f14 * f19) + measuredHeight3;
                            if (i18 == c0177b.f510d - 1) {
                                f21 += f15;
                                f15 = f11;
                            }
                            int iRound2 = Math.round(f21);
                            int i24 = c0182g3.f541X;
                            if (iRound2 > i24) {
                                ((boolean[]) this.f524c)[i21] = true;
                                c0177b.f512f -= f19;
                                z11 = true;
                                i16 = i24;
                            } else {
                                float f22 = (f21 - iRound2) + f15;
                                double d14 = f22;
                                if (d14 > 1.0d) {
                                    i17 = iRound2 + 1;
                                    d12 = d14 - 1.0d;
                                } else if (d14 < -1.0d) {
                                    i17 = iRound2 - 1;
                                    d12 = d14 + 1.0d;
                                } else {
                                    i16 = iRound2;
                                    f15 = f22;
                                }
                                int i25 = i17;
                                f15 = (float) d12;
                                i16 = i25;
                            }
                            int iM447t = m447t(i11, interfaceC0176a, c0177b.f515i);
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                            viewM3579a1.measure(iM447t, iMakeMeasureSpec2);
                            int measuredWidth3 = viewM3579a1.getMeasuredWidth();
                            int measuredHeight4 = viewM3579a1.getMeasuredHeight();
                            m424O(i21, iM447t, iMakeMeasureSpec2, viewM3579a1);
                            flexboxLayoutManager.m3590l1(viewM3579a1, i21);
                            measuredWidth2 = measuredWidth3;
                            measuredHeight3 = measuredHeight4;
                        }
                    }
                    C0182g c0182g4 = (C0182g) interfaceC0176a;
                    iMax = Math.max(i19, flexboxLayoutManager.m3578Z0(viewM3579a1) + measuredWidth2 + ((ViewGroup.MarginLayoutParams) c0182g4).leftMargin + ((ViewGroup.MarginLayoutParams) c0182g4).rightMargin);
                    c0177b.f507a = measuredHeight3 + ((ViewGroup.MarginLayoutParams) c0182g4).topMargin + ((ViewGroup.MarginLayoutParams) c0182g4).bottomMargin + c0177b.f507a;
                    i18 = i18;
                    f14 = f14;
                }
                c0177b.f509c = Math.max(c0177b.f509c, iMax);
                i19 = iMax;
            }
            i18++;
            f14 = f14;
            f13 = f11;
        }
        if (!z11 || i15 == c0177b.f507a) {
            return;
        }
        m444q(i11, i12, c0177b, i13, i14, true);
    }

    /* JADX INFO: renamed from: r */
    public int m445r(int i11, InterfaceC0176a interfaceC0176a, int i12) {
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) this.f523b;
        C0182g c0182g = (C0182g) interfaceC0176a;
        int iM1958x = AbstractC0589d0.m1958x(flexboxLayoutManager.f2943o, flexboxLayoutManager.f2941m, flexboxLayoutManager.m1968J() + flexboxLayoutManager.m1972M() + ((ViewGroup.MarginLayoutParams) c0182g).topMargin + ((ViewGroup.MarginLayoutParams) c0182g).bottomMargin + i12, ((ViewGroup.MarginLayoutParams) c0182g).height, flexboxLayoutManager.mo1735f());
        int size = View.MeasureSpec.getSize(iM1958x);
        int i13 = c0182g.f541X;
        if (size > i13) {
            return View.MeasureSpec.makeMeasureSpec(i13, View.MeasureSpec.getMode(iM1958x));
        }
        int i14 = c0182g.f539M;
        return size < i14 ? View.MeasureSpec.makeMeasureSpec(i14, View.MeasureSpec.getMode(iM1958x)) : iM1958x;
    }

    @Override // mo.InterfaceC7289a
    public void run() {
        HashMap map = (HashMap) this.f523b;
        EnumC3288a enumC3288a = (EnumC3288a) this.f524c;
        try {
            Uri.Builder builderBuildUpon = Uri.parse(enumC3288a.m10000b()).buildUpon();
            for (String str : map.keySet()) {
                builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
            }
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(builderBuildUpon.build().toString()).openConnection();
            this.f527f = httpsURLConnection;
            httpsURLConnection.setSSLSocketFactory(((SSLContext) AbstractC12034a.f45834a.f32546a).getSocketFactory());
            ((HttpsURLConnection) this.f527f).setRequestMethod(enumC3288a.m9999a());
            ((HttpsURLConnection) this.f527f).setConnectTimeout(3000);
        } catch (Exception unused) {
            AbstractC10217o7.m19477c("Fail to get Policy");
        }
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: s */
    public void mo446s(C10473f c10473f, C10469b c10469b, C10473f c10473f2) {
        ((C1219i) this.f523b).mo446s(c10473f, c10469b, c10473f2);
    }

    /* JADX INFO: renamed from: t */
    public int m447t(int i11, InterfaceC0176a interfaceC0176a, int i12) {
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) this.f523b;
        C0182g c0182g = (C0182g) interfaceC0176a;
        int iM1958x = AbstractC0589d0.m1958x(flexboxLayoutManager.f2942n, flexboxLayoutManager.f2940l, flexboxLayoutManager.m1971L() + flexboxLayoutManager.m1969K() + ((ViewGroup.MarginLayoutParams) c0182g).leftMargin + ((ViewGroup.MarginLayoutParams) c0182g).rightMargin + i12, ((ViewGroup.MarginLayoutParams) c0182g).width, flexboxLayoutManager.mo1733e());
        int size = View.MeasureSpec.getSize(iM1958x);
        int i13 = c0182g.f540Q;
        if (size > i13) {
            return View.MeasureSpec.makeMeasureSpec(i13, View.MeasureSpec.getMode(iM1958x));
        }
        int i14 = c0182g.f538L;
        return size < i14 ? View.MeasureSpec.makeMeasureSpec(i14, View.MeasureSpec.getMode(iM1958x)) : iM1958x;
    }

    public String toString() {
        String str;
        switch (this.f522a) {
            case 2:
                StringBuilder sb2 = new StringBuilder("KmVersionRequirement(kind=");
                EnumC0822g1 enumC0822g1 = (EnumC0822g1) this.f523b;
                if (enumC0822g1 == null) {
                    AbstractC6405j.m14283k("kind");
                    throw null;
                }
                sb2.append(enumC0822g1);
                sb2.append(", level=");
                EnumC0819f1 enumC0819f1 = (EnumC0819f1) this.f524c;
                if (enumC0819f1 == null) {
                    AbstractC6405j.m14283k("level");
                    throw null;
                }
                sb2.append(enumC0819f1);
                sb2.append(", version=");
                C0816e1 c0816e1 = (C0816e1) this.f527f;
                if (c0816e1 == null) {
                    AbstractC6405j.m14283k("version");
                    throw null;
                }
                sb2.append(c0816e1);
                sb2.append(", errorCode=");
                sb2.append((Integer) this.f525d);
                sb2.append(", message=");
                return AbstractC8471a.m17550k(sb2, (String) this.f526e, ')');
            case 13:
                String str2 = (String) this.f527f;
                StringBuilder sb3 = new StringBuilder("since ");
                sb3.append((C9248j) this.f523b);
                sb3.append(' ');
                sb3.append((EnumC6855d) this.f525d);
                Integer num = (Integer) this.f526e;
                String str3 = "";
                if (num != null) {
                    str = " error " + num.intValue();
                } else {
                    str = "";
                }
                sb3.append(str);
                if (str2 != null) {
                    str3 = ": " + str2;
                }
                sb3.append(str3);
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public float m448u(int i11, boolean z9) {
        Layout layout = (Layout) this.f523b;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i11));
        if (i11 > lineEnd) {
            i11 = lineEnd;
        }
        return z9 ? layout.getPrimaryHorizontal(i11) : layout.getSecondaryHorizontal(i11);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0156  */
    /* JADX WARN: Code duplicated, block: B:80:0x015c  */
    /* JADX WARN: Code duplicated, block: B:81:0x015f  */
    /* JADX INFO: renamed from: v */
    public float m449v(int i11, boolean z9, boolean z11) {
        int lineForOffset;
        int i12;
        boolean z12;
        Bidi bidi;
        char[] cArr;
        boolean z13;
        ArrayList arrayList = (ArrayList) this.f525d;
        Layout layout = (Layout) this.f523b;
        if (!z11) {
            return m448u(i11, z9);
        }
        if (i11 <= 0) {
            lineForOffset = 0;
        } else {
            if (i11 >= layout.getText().length()) {
                lineForOffset = layout.getLineCount();
            } else {
                lineForOffset = layout.getLineForOffset(i11);
                int lineStart = layout.getLineStart(lineForOffset);
                int lineEnd = layout.getLineEnd(lineForOffset);
                if (lineStart == i11 || lineEnd == i11) {
                    if (lineStart == i11) {
                        if (z11) {
                        }
                    } else if (!z11) {
                        lineForOffset++;
                    }
                }
            }
            lineForOffset--;
        }
        int lineStart2 = layout.getLineStart(lineForOffset);
        int lineEnd2 = layout.getLineEnd(lineForOffset);
        if (i11 != lineStart2 && i11 != lineEnd2) {
            return m448u(i11, z9);
        }
        if (i11 == 0 || i11 == layout.getText().length()) {
            return m448u(i11, z9);
        }
        int iM15772b = AbstractC7333p.m15772b(arrayList, Integer.valueOf(i11));
        int i13 = iM15772b < 0 ? -(iM15772b + 1) : iM15772b + 1;
        if (z11 && i13 > 0) {
            int i14 = i13 - 1;
            if (i11 == ((Number) arrayList.get(i14)).intValue()) {
                i13 = i14;
            }
        }
        boolean z14 = layout.getParagraphDirection(layout.getLineForOffset(i13 == 0 ? 0 : ((Number) arrayList.get(i13 + (-1))).intValue())) == -1;
        int iM412C = m412C(lineEnd2, lineStart2);
        int iIntValue = i13 == 0 ? 0 : ((Number) arrayList.get(i13 - 1)).intValue();
        int i15 = lineStart2 - iIntValue;
        int i16 = iM412C - iIntValue;
        ArrayList arrayList2 = (ArrayList) this.f526e;
        boolean[] zArr = (boolean[]) this.f524c;
        if (zArr[i13]) {
            bidi = (Bidi) arrayList2.get(i13);
            i12 = -1;
        } else {
            int iIntValue2 = i13 == 0 ? 0 : ((Number) arrayList.get(i13 - 1)).intValue();
            int iIntValue3 = ((Number) arrayList.get(i13)).intValue();
            int i17 = iIntValue3 - iIntValue2;
            char[] cArr2 = (char[]) this.f527f;
            if (cArr2 == null || cArr2.length < i17) {
                cArr2 = new char[i17];
            }
            TextUtils.getChars(layout.getText(), iIntValue2, iIntValue3, cArr2, 0);
            if (Bidi.requiresBidi(cArr2, 0, i17)) {
                i12 = -1;
                Bidi bidi2 = new Bidi(cArr2, 0, null, 0, i17, layout.getParagraphDirection(layout.getLineForOffset(i13 == 0 ? 0 : ((Number) arrayList.get(i13 + (-1))).intValue())) == -1 ? 1 : 0);
                z12 = true;
                if (bidi2.getRunCount() != 1) {
                    bidi = bidi2;
                }
                arrayList2.set(i13, bidi);
                zArr[i13] = z12;
                if (bidi != null) {
                    cArr = (char[]) this.f527f;
                    if (cArr2 == cArr) {
                        cArr2 = null;
                    } else {
                        cArr2 = cArr;
                    }
                }
                this.f527f = cArr2;
            } else {
                i12 = -1;
                z12 = true;
            }
            bidi = null;
            arrayList2.set(i13, bidi);
            zArr[i13] = z12;
            if (bidi != null) {
                cArr = (char[]) this.f527f;
                if (cArr2 == cArr) {
                    cArr2 = null;
                } else {
                    cArr2 = cArr;
                }
            }
            this.f527f = cArr2;
        }
        Bidi bidiCreateLineBidi = bidi != null ? bidi.createLineBidi(i15, i16) : null;
        if (bidiCreateLineBidi == null) {
            z13 = true;
        } else {
            if (bidiCreateLineBidi.getRunCount() != 1) {
                int runCount = bidiCreateLineBidi.getRunCount();
                C6532i[] c6532iArr = new C6532i[runCount];
                for (int i18 = 0; i18 < runCount; i18++) {
                    c6532iArr[i18] = new C6532i(bidiCreateLineBidi.getRunStart(i18) + lineStart2, bidiCreateLineBidi.getRunLimit(i18) + lineStart2, bidiCreateLineBidi.getRunLevel(i18) % 2 == 1);
                }
                int runCount2 = bidiCreateLineBidi.getRunCount();
                byte[] bArr = new byte[runCount2];
                for (int i19 = 0; i19 < runCount2; i19++) {
                    bArr[i19] = (byte) bidiCreateLineBidi.getRunLevel(i19);
                }
                Bidi.reorderVisually(bArr, 0, c6532iArr, 0, runCount);
                if (i11 == lineStart2) {
                    int i21 = 0;
                    while (true) {
                        if (i21 >= runCount) {
                            i21 = i12;
                            break;
                        }
                        if (c6532iArr[i21].f28624a == i11) {
                            break;
                        }
                        i21++;
                    }
                    boolean z15 = (z9 || z14 == c6532iArr[i21].f28626c) ? !z14 : z14;
                    if (i21 == 0 && z15) {
                        return layout.getLineLeft(lineForOffset);
                    }
                    int i22 = lineForOffset;
                    if (i21 != runCount - 1 || z15) {
                        return z15 ? layout.getPrimaryHorizontal(c6532iArr[i21 - 1].f28624a) : layout.getPrimaryHorizontal(c6532iArr[i21 + 1].f28624a);
                    }
                    return layout.getLineRight(i22);
                }
                int i23 = lineForOffset;
                int iM412C2 = i11 > iM412C ? m412C(i11, lineStart2) : i11;
                int i24 = 0;
                while (true) {
                    if (i24 >= runCount) {
                        i24 = i12;
                        break;
                    }
                    if (c6532iArr[i24].f28625b == iM412C2) {
                        break;
                    }
                    i24++;
                }
                boolean z16 = (z9 || z14 == c6532iArr[i24].f28626c) ? z14 : !z14;
                if (i24 == 0 && z16) {
                    return layout.getLineLeft(i23);
                }
                if (i24 != runCount - 1 || z16) {
                    return z16 ? layout.getPrimaryHorizontal(c6532iArr[i24 - 1].f28625b) : layout.getPrimaryHorizontal(c6532iArr[i24 + 1].f28625b);
                }
                return layout.getLineRight(i23);
            }
            z13 = true;
        }
        int i25 = lineForOffset;
        boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart2);
        if (z9 || z14 == zIsRtlCharAt) {
            z14 = !z14 ? z13 : false;
        }
        return i11 == lineStart2 ? z14 : !z14 ? z13 : false ? layout.getLineLeft(i25) : layout.getLineRight(i25);
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: w */
    public void mo450w(C10473f c10473f, C13194f c13194f) {
        ((C1219i) this.f523b).mo450w(c10473f, c13194f);
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: x */
    public InterfaceC7675n mo451x(C10469b c10469b, C10473f c10473f) {
        return ((C1219i) this.f523b).mo451x(c10469b, c10473f);
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: y */
    public void mo452y(C10473f c10473f, Object obj) {
        ((C1219i) this.f523b).mo452y(c10473f, obj);
    }

    /* JADX INFO: renamed from: z */
    public void m453z(String str, String value) {
        AbstractC6405j.m14278f(value, "value");
        C1080c c1080c = (C1080c) this.f525d;
        c1080c.getClass();
        AbstractC10855c.m20235a(str);
        AbstractC10855c.m20236b(value, str);
        c1080c.m2692f(str);
        c1080c.m2689c(str, value);
    }

    public C0179d(AbstractC5603e abstractC5603e, byte[] bArr, byte[] bArr2) {
        this.f522a = 6;
        this.f523b = bArr;
        this.f524c = bArr2;
        this.f525d = abstractC5603e;
        this.f526e = new C4208e(17, abstractC5603e);
        C9809a c9809a = new C9809a(16);
        c9809a.m19038E(abstractC5603e.f25571f - 1);
        c9809a.m19039F(0L);
        if (bArr != null) {
            this.f527f = m421L(bArr, 0, abstractC5603e.f25575j, bArr2, c9809a);
        } else {
            this.f527f = null;
        }
    }

    public /* synthetic */ C0179d(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i11) {
        this.f522a = i11;
        this.f523b = obj;
        this.f524c = obj2;
        this.f525d = obj3;
        this.f526e = obj4;
        this.f527f = obj5;
    }

    public /* synthetic */ C0179d(boolean z9) {
        this.f522a = 14;
    }

    public C0179d(C5826a c5826a, C6187b c6187b) {
        this.f522a = 7;
        this.f523b = c6187b;
        this.f524c = m438k(c5826a.f26341a);
        this.f525d = m438k(c5826a.f26342b);
        this.f526e = m438k(c5826a.f26343c);
        this.f527f = m438k(c5826a.f26344d);
    }

    public C0179d(SecureRandom secureRandom, List certificates, X509TrustManager trustManager, List cipherSuites, String str) {
        this.f522a = 19;
        AbstractC6405j.m14278f(certificates, "certificates");
        AbstractC6405j.m14278f(trustManager, "trustManager");
        AbstractC6405j.m14278f(cipherSuites, "cipherSuites");
        this.f523b = secureRandom;
        this.f524c = certificates;
        this.f525d = trustManager;
        this.f526e = cipherSuites;
        this.f527f = str;
    }

    public C0179d(C9248j c9248j, EnumC8301e1 enumC8301e1, EnumC6855d level, Integer num, String str) {
        this.f522a = 13;
        AbstractC6405j.m14278f(level, "level");
        this.f523b = c9248j;
        this.f524c = enumC8301e1;
        this.f525d = level;
        this.f526e = num;
        this.f527f = str;
    }

    public C0179d(Context context, C0726b0 c0726b0) {
        this.f522a = 4;
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        C4623a c4623a = new C4623a(applicationContext, c0726b0, 0);
        Context applicationContext2 = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext2, "getApplicationContext(...)");
        C4623a c4623a2 = new C4623a(applicationContext2, c0726b0, 1);
        Context applicationContext3 = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext3, "getApplicationContext(...)");
        String str = AbstractC4632j.f22792a;
        C4631i c4631i = new C4631i(applicationContext3, c0726b0);
        Context applicationContext4 = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext4, "getApplicationContext(...)");
        C4623a c4623a3 = new C4623a(applicationContext4, c0726b0, 2);
        this.f523b = context;
        this.f524c = c4623a;
        this.f525d = c4623a2;
        this.f526e = c4631i;
        this.f527f = c4623a3;
    }

    public C0179d(Layout layout) {
        this.f522a = 10;
        this.f523b = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iM21679z = AbstractC12165o.m21679z(((Layout) this.f523b).getText(), '\n', length, 4);
            length = iM21679z < 0 ? ((Layout) this.f523b).getText().length() : iM21679z + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) this.f523b).getText().length());
        this.f525d = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList2.add(null);
        }
        this.f526e = arrayList2;
        this.f524c = new boolean[((ArrayList) this.f525d).size()];
        ((ArrayList) this.f525d).size();
    }

    public C0179d(Drawable.Callback callback) {
        this.f522a = 23;
        this.f523b = new C0175j();
        this.f524c = new HashMap();
        this.f525d = new HashMap();
        this.f527f = ".ttf";
        if (!(callback instanceof View)) {
            AbstractC5359b.m12837b("LottieDrawable must be inside of a view for images to work.");
            this.f526e = null;
        } else {
            this.f526e = ((View) callback).getContext().getAssets();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0179d(KClass viewModelClass, Function0 function0, Function0 function1, Function0 function2) {
        this.f522a = 1;
        AbstractC6405j.m14278f(viewModelClass, "viewModelClass");
        this.f523b = viewModelClass;
        this.f524c = (AbstractC6406k) function0;
        this.f525d = function1;
        this.f526e = (AbstractC6406k) function2;
    }

    public C0179d(EnumC3288a enumC3288a, HashMap map, SharedPreferences sharedPreferences, InterfaceC10383a interfaceC10383a) {
        this.f522a = 18;
        this.f527f = null;
        this.f524c = enumC3288a;
        this.f523b = map;
        this.f525d = sharedPreferences;
        this.f526e = interfaceC10383a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    public C0179d(C6285c c6285c, C6286c0 c6286c0, List list, InterfaceC10641b interfaceC10641b, InterfaceC7773d interfaceC7773d) {
        int i11;
        String strSubstring;
        ?? arrayList;
        C7339v c7339v;
        List list2;
        ?? r11;
        C6285c c6285c2 = c6285c;
        C6286c0 c6286c1 = c6286c0;
        this.f522a = 8;
        this.f523b = c6285c2;
        this.f524c = list;
        EnumC6861j enumC6861j = EnumC6861j.NONE;
        this.f525d = AbstractC11248pe.m20528a(enumC6861j, new C6295i(this, 1));
        this.f526e = AbstractC11248pe.m20528a(enumC6861j, new C6295i(this, 0));
        C6299m c6299m = c6286c1.f27782b;
        int i12 = AbstractC6287d.f27784a;
        String str = c6285c2.f27776a;
        int length = str.length();
        List list3 = c6285c2.f27778c;
        C7339v c7339v2 = C7339v.f30921a;
        list3 = list3 == null ? c7339v2 : list3;
        ArrayList arrayList2 = new ArrayList();
        int size = list3.size();
        int i13 = 0;
        int i14 = 0;
        while (i13 < size) {
            C6283b c6283b = (C6283b) list3.get(i13);
            C6299m c6299m2 = (C6299m) c6283b.f27769a;
            int i15 = c6283b.f27770b;
            int i16 = c6283b.f27771c;
            if (i15 != i14) {
                arrayList2.add(new C6283b(i14, i15, c6299m));
            }
            arrayList2.add(new C6283b(i15, i16, c6299m.m14133a(c6299m2)));
            i13++;
            i14 = i16;
        }
        if (i14 != length) {
            arrayList2.add(new C6283b(i14, length, c6299m));
        }
        if (arrayList2.isEmpty()) {
            i11 = 0;
            arrayList2.add(new C6283b(0, 0, c6299m));
        } else {
            i11 = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        int i17 = i11;
        while (i17 < size2) {
            C6283b c6283b2 = (C6283b) arrayList2.get(i17);
            int i18 = c6283b2.f27770b;
            int i19 = c6283b2.f27771c;
            if (i18 != i19) {
                strSubstring = str.substring(i18, i19);
                AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = "";
            }
            if (i18 == i19 || (arrayList = c6285c2.f27777b) == 0) {
                str = str;
                size2 = size2;
                c7339v = c7339v2;
                list2 = null;
                r11 = 0;
            } else {
                if (i18 != 0 || i19 < str.length()) {
                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                    int size3 = arrayList.size();
                    int i21 = 0;
                    ?? r12 = arrayList;
                    while (i21 < size3) {
                        int i22 = size3;
                        Object obj = r12.get(i21);
                        ?? r18 = r12;
                        C6283b c6283b3 = (C6283b) obj;
                        int i23 = i21;
                        if (AbstractC6287d.m14131b(i18, i19, c6283b3.f27770b, c6283b3.f27771c)) {
                            arrayList4.add(obj);
                        }
                        i21 = i23 + 1;
                        size3 = i22;
                        r12 = r18;
                    }
                    arrayList = new ArrayList(arrayList4.size());
                    int size4 = arrayList4.size();
                    int i24 = 0;
                    while (i24 < size4) {
                        ArrayList arrayList5 = arrayList4;
                        C6283b c6283b4 = (C6283b) arrayList4.get(i24);
                        arrayList.add(new C6283b(AbstractC11346v1.m20596c(c6283b4.f27770b, i18, i19) - i18, AbstractC11346v1.m20596c(c6283b4.f27771c, i18, i19) - i18, c6283b4.f27769a));
                        i24++;
                        size4 = size4;
                        arrayList4 = arrayList5;
                        c7339v2 = c7339v2;
                    }
                }
                c7339v = c7339v2;
                list2 = null;
                r11 = arrayList;
            }
            new C6285c(strSubstring, r11, list2, list2);
            C6299m c6299m3 = (C6299m) c6283b2.f27769a;
            if (c6299m3.f27805b == Integer.MIN_VALUE) {
                c6299m3 = new C6299m(c6299m3.f27804a, c6299m.f27805b, c6299m3.f27806c, c6299m3.f27807d, c6299m3.f27808e, c6299m3.f27809f, c6299m3.f27810g, c6299m3.f27811h, c6299m3.f27812i);
            }
            C6286c0 c6286c2 = new C6286c0(c6286c1.f27781a, c6299m.m14133a(c6299m3));
            ?? r19 = r11 == 0 ? c7339v : r11;
            List list4 = (List) this.f524c;
            ArrayList arrayList6 = new ArrayList(list4.size());
            int size5 = list4.size();
            int i25 = 0;
            while (i25 < size5) {
                Object obj2 = list4.get(i25);
                List list5 = list4;
                C6283b c6283b5 = (C6283b) obj2;
                if (AbstractC6287d.m14131b(i18, i19, c6283b5.f27770b, c6283b5.f27771c)) {
                    arrayList6.add(obj2);
                }
                i25++;
                list4 = list5;
            }
            ArrayList arrayList7 = new ArrayList(arrayList6.size());
            int size6 = arrayList6.size();
            int i26 = 0;
            while (i26 < size6) {
                C6283b c6283b6 = (C6283b) arrayList6.get(i26);
                int i27 = c6283b6.f27770b;
                if (i18 <= i27) {
                    int i28 = size6;
                    int i29 = c6283b6.f27771c;
                    if (i29 <= i19) {
                        arrayList7.add(new C6283b(i27 - i18, i29 - i18, c6283b6.f27769a));
                        i26++;
                        size6 = i28;
                        c6299m = c6299m;
                    }
                }
                throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
            }
            arrayList3.add(new C6297k(new C8827d(strSubstring, c6286c2, r19, arrayList7, interfaceC7773d, interfaceC10641b), i18, i19));
            i17++;
            c6285c2 = c6285c;
            c6286c1 = c6286c0;
            str = str;
            size2 = size2;
            c7339v2 = c7339v;
        }
        this.f527f = arrayList3;
    }

    public C0179d(FlexboxLayoutManager flexboxLayoutManager) {
        this.f522a = 0;
        this.f523b = flexboxLayoutManager;
    }

    public C0179d(C1219i c1219i, C1219i c1219i2, C10473f c10473f, ArrayList arrayList) {
        this.f522a = 11;
        this.f524c = c1219i;
        this.f525d = c1219i2;
        this.f526e = c10473f;
        this.f527f = arrayList;
        this.f523b = c1219i;
    }

    public C0179d(int i11) {
        this.f522a = i11;
        switch (i11) {
            case 12:
                this.f525d = new int[10];
                this.f523b = new int[10];
                this.f524c = new int[10];
                this.f526e = new int[10];
                this.f527f = new int[10];
                break;
            case 13:
            default:
                this.f523b = C4599p0.f22602F.m12048a(C4603r0.f22669g);
                this.f524c = C4609u0.f22691b;
                this.f525d = C1034m0.f4608b;
                this.f526e = C0231q.f701e;
                Bundle bundle = Bundle.EMPTY;
                this.f527f = null;
                break;
            case 14:
                this.f527f = new LinkedHashMap();
                this.f524c = "GET";
                this.f525d = new C1080c(2);
                break;
        }
    }

    public C0179d(C4599p0 c4599p0, C4609u0 c4609u0, C1034m0 c1034m0, AbstractC0220f abstractC0220f, Bundle bundle, C4611v0 c4611v0) {
        this.f522a = 3;
        this.f523b = c4599p0;
        this.f524c = c4609u0;
        this.f525d = c1034m0;
        this.f526e = abstractC0220f;
        if (bundle == null) {
            Bundle bundle2 = Bundle.EMPTY;
        }
        this.f527f = c4611v0;
    }
}
