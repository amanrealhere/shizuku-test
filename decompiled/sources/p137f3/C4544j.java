package p137f3;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import nc.C7532l;
import p088d9.C3977g;
import p240jc.AbstractC6130g;
import p240jc.AbstractC6133j;
import p240jc.AbstractC6139p;
import p240jc.C6132i;
import p392qc.C8562c;

/* JADX INFO: renamed from: f3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C4544j {

    /* JADX INFO: renamed from: a */
    public final int f22297a;

    /* JADX INFO: renamed from: b */
    public ArrayList f22298b;

    /* JADX INFO: renamed from: c */
    public int f22299c;

    public C4544j(C3977g c3977g, int i11, int i12) {
        this.f22297a = i12;
        this.f22298b = new ArrayList(i11);
        this.f22299c = -1;
    }

    /* JADX INFO: renamed from: a */
    public void m11973a(AbstractC6130g abstractC6130g) {
        this.f22298b.add(abstractC6130g);
        abstractC6130g.f27251c.getClass();
        if (abstractC6130g instanceof AbstractC6139p) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public C6132i m11974b(AbstractC6130g abstractC6130g) {
        C7532l c7532l = abstractC6130g.f27252d;
        C6132i c6132i = abstractC6130g.f27250b;
        C6132i c6132iM11975c = m11975c(abstractC6130g.mo13902i(c7532l.m16064j(c6132i.f27258e, null)), c6132i);
        if (c6132iM11975c != null) {
            return c6132iM11975c;
        }
        throw new C8562c(null, "No expanded opcode for " + abstractC6130g);
    }

    /* JADX INFO: renamed from: c */
    public C6132i m11975c(AbstractC6130g abstractC6130g, C6132i c6132i) {
        int i11;
        while (c6132i != null && !c6132i.f27257d.mo14219k(abstractC6130g)) {
            C6132i[] c6132iArr = AbstractC6133j.f27337a;
            do {
                i11 = c6132i.f27256c;
                if (i11 == -1) {
                    c6132i = null;
                    break;
                }
                try {
                    c6132i = AbstractC6133j.f27337a[i11 + 1];
                    if (c6132i == null) {
                        throw new IllegalArgumentException("bogus opcode");
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            } while (i11 >= 255);
        }
        return c6132i;
    }

    public C4544j(Context context, XmlResourceParser xmlResourceParser) {
        this.f22298b = new ArrayList();
        this.f22299c = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC4555u.f22432h);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == 0) {
                this.f22297a = typedArrayObtainStyledAttributes.getResourceId(index, this.f22297a);
            } else if (index == 1) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f22299c);
                this.f22299c = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new C4552r().m11992b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
