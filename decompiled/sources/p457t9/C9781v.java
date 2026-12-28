package p457t9;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.C0454i2;
import b10.InterfaceC0978a;
import ca.InterfaceC1606d;
import com.google.android.material.tabs.TabLayout;
import com.sec.spac.core.infra.storage.AbstractC3407d;
import com.sec.spac.core.infra.storage.C3410g;
import com.sec.spac.core.infra.storage.C3417n;
import com.sec.spac.shaded.google.protobuf.InterfaceC3467k0;
import java.security.SecureRandom;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7249d;
import md.C7254i;
import p117ea.AbstractC4220a;
import p261kb.C6352l;
import p390q9.InterfaceC8551b;
import p390q9.InterfaceC8552c;
import p405qu.InterfaceC8702f;
import p420ra.AbstractC8939k;
import p511vw.InterfaceC10841r;
import p522w9.AbstractC11267qe;
import p559xq.C12076p;
import p559xq.C12077q;
import ru.EnumC9174a;
import sc.C9450q;
import sc.InterfaceC9435b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: t9.v */
/* JADX INFO: loaded from: classes.dex */
public class C9781v implements InterfaceC0978a, InterfaceC9435b, InterfaceC8702f, InterfaceC1606d, InterfaceC10841r, InterfaceC8552c, InterfaceC3467k0 {

    /* JADX INFO: renamed from: a */
    public static C9781v f40176a;

    /* JADX INFO: renamed from: c */
    public static RectF m19015c(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.f7172A2 || !(view instanceof C6352l)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        C6352l c6352l = (C6352l) view;
        int contentWidth = c6352l.getContentWidth();
        int contentHeight = c6352l.getContentHeight();
        int iM18234d = (int) AbstractC8939k.m18234d(c6352l.getContext(), 24);
        if (contentWidth < iM18234d) {
            contentWidth = iM18234d;
        }
        int right = (c6352l.getRight() + c6352l.getLeft()) / 2;
        int bottom = (c6352l.getBottom() + c6352l.getTop()) / 2;
        int i11 = contentWidth / 2;
        return new RectF(right - i11, bottom - (contentHeight / 2), i11 + right, (right / 2) + bottom);
    }

    @Override // p390q9.InterfaceC8552c
    /* JADX INFO: renamed from: a */
    public C0454i2 mo16072a(Context context, String str, InterfaceC8551b interfaceC8551b) {
        C0454i2 c0454i2 = new C0454i2();
        int iMo12099r = interfaceC8551b.mo12099r(context, str);
        c0454i2.f1920a = iMo12099r;
        if (iMo12099r != 0) {
            c0454i2.f1922c = -1;
            return c0454i2;
        }
        int iMo12098i = interfaceC8551b.mo12098i(context, str, true);
        c0454i2.f1921b = iMo12098i;
        if (iMo12098i != 0) {
            c0454i2.f1922c = 1;
        }
        return c0454i2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public Object m19016b(Context context, AbstractC9529c abstractC9529c) {
        C12076p c12076p;
        C3417n c3417nM10387e;
        Context context2;
        if (abstractC9529c instanceof C12076p) {
            c12076p = (C12076p) abstractC9529c;
            int i11 = c12076p.f45968L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12076p.f45968L = i11 - Integer.MIN_VALUE;
            } else {
                c12076p = new C12076p(this, abstractC9529c);
            }
        } else {
            c12076p = new C12076p(this, abstractC9529c);
        }
        Object obj = c12076p.f45971s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12076p.f45968L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            Context applicationContext = context.getApplicationContext();
            C3410g c3410g = C3417n.f19118l;
            AbstractC6405j.m14275c(applicationContext);
            c3417nM10387e = AbstractC3407d.m10387e(applicationContext, C3417n.f19118l);
            c12076p.f45969e = applicationContext;
            c12076p.f45970f = c3417nM10387e;
            c12076p.f45968L = 1;
            if (c3417nM10387e.m10395d(c12076p) == enumC9174a) {
                return enumC9174a;
            }
            context2 = applicationContext;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3417nM10387e = c12076p.f45970f;
            context2 = c12076p.f45969e;
            AbstractC11267qe.m20542b(obj);
        }
        AbstractC6405j.m14275c(context2);
        return new C12077q(context2, c3417nM10387e).m21514f();
    }

    /* JADX INFO: renamed from: d */
    public void mo14190d(TabLayout tabLayout, View view, View view2, float f11, Drawable drawable) {
        RectF rectFM19015c = m19015c(tabLayout, view);
        RectF rectFM19015c2 = m19015c(tabLayout, view2);
        drawable.setBounds(AbstractC4220a.m11689c(f11, (int) rectFM19015c.left, (int) rectFM19015c2.left), drawable.getBounds().top, AbstractC4220a.m11689c(f11, (int) rectFM19015c.right, (int) rectFM19015c2.right), drawable.getBounds().bottom);
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: l */
    public int mo2522l(int i11, byte[] bArr) {
        int length = bArr.length - i11;
        int i12 = 0;
        if (i11 <= 0 ? (bArr[bArr.length - 1] & 1) == 0 : (bArr[i11 - 1] & 1) == 0) {
            i12 = 255;
        }
        byte b9 = (byte) i12;
        while (i11 < bArr.length) {
            bArr[i11] = b9;
            i11++;
        }
        return length;
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: n */
    public int mo2523n(byte[] bArr) {
        int length = bArr.length - 1;
        int i11 = bArr[length] & 255;
        int i12 = -1;
        int i13 = 1;
        while (true) {
            length--;
            if (length < 0) {
                return i13;
            }
            i12 &= (((bArr[length] & 255) ^ i11) - 1) >> 31;
            i13 -= i12;
        }
    }

    @Override // ca.InterfaceC1606d
    /* JADX INFO: renamed from: p */
    public void mo2961p(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: s */
    public void mo2524s(SecureRandom secureRandom) {
    }

    @Override // sc.InterfaceC9435b
    /* JADX INFO: renamed from: w */
    public Object mo11427w(C9450q c9450q) {
        return new C7249d(c9450q.mo18596b(C7254i.class));
    }
}
