package p416r6;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C0591e0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;
import p004a3.C0079g;
import p144fa.C4697d;
import p367p5.AbstractC8132e0;
import p453t3.EnumC9711a;
import p545x9.AbstractC11807m9;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: r6.d */
/* JADX INFO: loaded from: classes.dex */
public final class C8898d extends AbstractC8132e0 {

    /* JADX INFO: renamed from: a */
    public C8901g f37068a;

    /* JADX INFO: renamed from: b */
    public final ViewPager2 f37069b;

    /* JADX INFO: renamed from: c */
    public final C8911q f37070c;

    /* JADX INFO: renamed from: d */
    public final LinearLayoutManager f37071d;

    /* JADX INFO: renamed from: e */
    public int f37072e;

    /* JADX INFO: renamed from: f */
    public int f37073f;

    /* JADX INFO: renamed from: g */
    public final C8897c f37074g;

    /* JADX INFO: renamed from: h */
    public int f37075h;

    /* JADX INFO: renamed from: i */
    public int f37076i;

    /* JADX INFO: renamed from: j */
    public boolean f37077j;

    /* JADX INFO: renamed from: k */
    public boolean f37078k;

    /* JADX INFO: renamed from: l */
    public boolean f37079l;

    public C8898d(ViewPager2 viewPager2) {
        this.f37069b = viewPager2;
        C8911q c8911q = viewPager2.f3391M;
        this.f37070c = c8911q;
        this.f37071d = (LinearLayoutManager) c8911q.getLayoutManager();
        this.f37074g = new C8897c();
        m18179e();
    }

    @Override // p367p5.AbstractC8132e0
    /* JADX INFO: renamed from: a */
    public final void mo17261a(int i11) {
        C8901g c8901g;
        int i12 = this.f37072e;
        if (!(i12 == 1 && this.f37073f == 1) && i11 == 1) {
            this.f37072e = 1;
            int i13 = this.f37076i;
            if (i13 != -1) {
                this.f37075h = i13;
                this.f37076i = -1;
            } else if (this.f37075h == -1) {
                this.f37075h = this.f37071d.m1719T0();
            }
            m18178d(1);
            return;
        }
        if ((i12 == 1 || i12 == 4) && i11 == 2) {
            if (this.f37078k) {
                m18178d(2);
                this.f37077j = true;
                return;
            }
            return;
        }
        C8897c c8897c = this.f37074g;
        if ((i12 == 1 || i12 == 4) && i11 == 0) {
            m18180f();
            if (!this.f37078k) {
                int i14 = c8897c.f37065a;
                if (i14 != -1 && (c8901g = this.f37068a) != null) {
                    c8901g.mo14210b(i14, 0.0f, 0);
                }
            } else if (c8897c.f37067c == 0) {
                int i15 = this.f37075h;
                int i16 = c8897c.f37065a;
                if (i15 != i16) {
                    m18177c(i16);
                }
            }
            m18178d(0);
            m18179e();
        }
        if (this.f37072e == 2 && i11 == 0 && this.f37079l) {
            m18180f();
            if (c8897c.f37067c == 0) {
                int i17 = this.f37076i;
                int i18 = c8897c.f37065a;
                if (i17 != i18) {
                    if (i18 == -1) {
                        i18 = 0;
                    }
                    m18177c(i18);
                }
                m18178d(0);
                m18179e();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    @Override // p367p5.AbstractC8132e0
    /* JADX INFO: renamed from: b */
    public final void mo17262b(RecyclerView recyclerView, int i11, int i12) {
        C8898d c8898d;
        int i13;
        float f11;
        int i14;
        C8901g c8901g;
        int i15;
        int i16;
        int i17;
        this.f37078k = true;
        m18180f();
        boolean z9 = this.f37077j;
        C8897c c8897c = this.f37074g;
        if (!z9) {
            if (this.f37072e == 0) {
                int i18 = c8897c.f37065a;
                c8898d = this;
                AbstractC11807m9.m21114b("ScrollEventAdapter", EnumC9711a.VIEWPAGER2_SELECTION, new C4697d(c8898d, i18, i11, i12, 1));
                if (i18 == -1) {
                    i18 = 0;
                }
                c8898d.m18177c(i18);
            }
            i13 = c8897c.f37065a;
            if (i13 == -1) {
                i13 = 0;
            }
            f11 = c8897c.f37066b;
            i14 = c8897c.f37067c;
            c8901g = c8898d.f37068a;
            if (c8901g != null) {
                c8901g.mo14210b(i13, f11, i14);
            }
            i15 = c8897c.f37065a;
            i16 = c8898d.f37076i;
            if ((i15 != i16 || i16 == -1) && c8897c.f37067c == 0 && c8898d.f37073f != 1) {
                c8898d.m18178d(0);
                c8898d.m18179e();
            }
            return;
        }
        this.f37077j = false;
        if (i12 <= 0) {
            if (i12 == 0) {
                if ((i11 < 0) == (this.f37069b.f3411s.m1966I() == 1)) {
                    if (c8897c.f37067c != 0) {
                        i17 = c8897c.f37065a + 1;
                    }
                }
            }
            i17 = c8897c.f37065a;
        } else if (c8897c.f37067c != 0) {
            i17 = c8897c.f37065a + 1;
        } else {
            i17 = c8897c.f37065a;
        }
        this.f37076i = i17;
        if (this.f37075h != i17) {
            m18177c(i17);
        }
        c8898d = this;
        i13 = c8897c.f37065a;
        if (i13 == -1) {
            i13 = 0;
        }
        f11 = c8897c.f37066b;
        i14 = c8897c.f37067c;
        c8901g = c8898d.f37068a;
        if (c8901g != null) {
            c8901g.mo14210b(i13, f11, i14);
        }
        i15 = c8897c.f37065a;
        i16 = c8898d.f37076i;
        if (i15 != i16) {
        }
        c8898d.m18178d(0);
        c8898d.m18179e();
    }

    /* JADX INFO: renamed from: c */
    public final void m18177c(int i11) {
        C8901g c8901g = this.f37068a;
        if (c8901g != null) {
            c8901g.mo5073c(i11);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m18178d(int i11) {
        if ((this.f37072e == 3 && this.f37073f == 0) || this.f37073f == i11) {
            return;
        }
        this.f37073f = i11;
        C8901g c8901g = this.f37068a;
        if (c8901g != null) {
            c8901g.mo5072a(i11);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m18179e() {
        this.f37072e = 0;
        this.f37073f = 0;
        C8897c c8897c = this.f37074g;
        c8897c.f37065a = -1;
        c8897c.f37066b = 0.0f;
        c8897c.f37067c = 0;
        this.f37075h = -1;
        this.f37076i = -1;
        this.f37077j = false;
        this.f37078k = false;
        this.f37079l = false;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0134  */
    /* JADX WARN: Code duplicated, block: B:65:0x0140  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a A[LOOP:2: B:64:0x013e->B:67:0x014a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x014d A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final void m18180f() {
        int top;
        int iM1987w;
        int top2;
        int i11;
        int bottom;
        int i12;
        LinearLayoutManager linearLayoutManager = this.f37071d;
        int iM1719T0 = linearLayoutManager.m1719T0();
        C8897c c8897c = this.f37074g;
        c8897c.f37065a = iM1719T0;
        if (iM1719T0 == -1) {
            c8897c.f37065a = -1;
            c8897c.f37066b = 0.0f;
            c8897c.f37067c = 0;
            return;
        }
        View viewMo1751r = linearLayoutManager.mo1751r(iM1719T0);
        if (viewMo1751r == null) {
            c8897c.f37065a = -1;
            c8897c.f37066b = 0.0f;
            c8897c.f37067c = 0;
            return;
        }
        int i13 = ((C0591e0) viewMo1751r.getLayoutParams()).f2947b.left;
        int i14 = ((C0591e0) viewMo1751r.getLayoutParams()).f2947b.right;
        int i15 = ((C0591e0) viewMo1751r.getLayoutParams()).f2947b.top;
        int i16 = ((C0591e0) viewMo1751r.getLayoutParams()).f2947b.bottom;
        ViewGroup.LayoutParams layoutParams = viewMo1751r.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i13 += marginLayoutParams.leftMargin;
            i14 += marginLayoutParams.rightMargin;
            i15 += marginLayoutParams.topMargin;
            i16 += marginLayoutParams.bottomMargin;
        }
        int height = viewMo1751r.getHeight() + i15 + i16;
        int width = viewMo1751r.getWidth() + i13 + i14;
        int i17 = linearLayoutManager.f2655p;
        C8911q c8911q = this.f37070c;
        if (i17 == 0) {
            top = (viewMo1751r.getLeft() - i13) - c8911q.getPaddingLeft();
            if (this.f37069b.f3411s.m1966I() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewMo1751r.getTop() - i15) - c8911q.getPaddingTop();
        }
        int i18 = -top;
        c8897c.f37067c = i18;
        if (i18 >= 0) {
            c8897c.f37066b = height != 0 ? i18 / height : 0.0f;
            return;
        }
        int iM1987w2 = linearLayoutManager.m1987w();
        if (iM1987w2 != 0) {
            boolean z9 = linearLayoutManager.f2655p == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iM1987w2, 2);
            for (int i19 = 0; i19 < iM1987w2; i19++) {
                View viewM1985v = linearLayoutManager.m1985v(i19);
                if (viewM1985v == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = viewM1985v.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : C8895a.f37062a;
                int[] iArr2 = iArr[i19];
                if (z9) {
                    top2 = viewM1985v.getLeft();
                    i11 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewM1985v.getTop();
                    i11 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i11;
                int[] iArr3 = iArr[i19];
                if (z9) {
                    bottom = viewM1985v.getRight();
                    i12 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = viewM1985v.getBottom();
                    i12 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i12;
            }
            Arrays.sort(iArr, new C0079g(21));
            int i21 = 1;
            while (true) {
                if (i21 >= iM1987w2) {
                    int[] iArr4 = iArr[0];
                    int i22 = iArr4[1];
                    int i23 = iArr4[0];
                    int i24 = i22 - i23;
                    if (i23 <= 0 && iArr[iM1987w2 - 1][1] >= i24) {
                        if (linearLayoutManager.m1987w() <= 1) {
                        }
                    }
                } else if (iArr[i21 - 1][1] == iArr[i21][0]) {
                    i21++;
                }
                iM1987w = linearLayoutManager.m1987w();
                for (int i25 = 0; i25 < iM1987w; i25++) {
                    if (!C8895a.m18176a(linearLayoutManager.m1985v(i25))) {
                        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    }
                }
            }
        } else if (linearLayoutManager.m1987w() <= 1) {
            iM1987w = linearLayoutManager.m1987w();
            while (i25 < iM1987w) {
                if (!C8895a.m18176a(linearLayoutManager.m1985v(i25))) {
                    throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                }
            }
        }
        Locale locale = Locale.US;
        throw new IllegalStateException(AbstractC8471a.m17545f(c8897c.f37067c, "Page can only be offset by a positive amount, not by "));
    }
}
