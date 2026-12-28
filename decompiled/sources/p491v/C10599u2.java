package p491v;

import android.graphics.drawable.Drawable;
import android.widget.LinearLayout;
import bh.ViewOnClickListenerC1132b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: v.u2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10599u2 extends LinearLayout {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f42340f = 0;

    /* JADX INFO: renamed from: a */
    public ArrayList f42341a;

    /* JADX INFO: renamed from: b */
    public InterfaceC10584r2 f42342b;

    /* JADX INFO: renamed from: c */
    public Drawable f42343c;

    /* JADX INFO: renamed from: d */
    public Drawable f42344d;

    /* JADX INFO: renamed from: e */
    public int f42345e;

    /* JADX INFO: renamed from: a */
    public final void m19907a() {
        ArrayList arrayList = this.f42341a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            ((C10589s2) arrayList.get(i11)).m19892a(i11 == this.f42345e);
            i11++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m19908b(int i11) {
        ArrayList arrayList = this.f42341a;
        if (i11 < 0 || i11 >= arrayList.size()) {
            return;
        }
        removeView((C10589s2) arrayList.remove(i11));
        if (this.f42345e >= arrayList.size()) {
            setSelectedPosition(this.f42345e - 1);
        } else {
            m19907a();
        }
    }

    public final Drawable getDefaultCircle() {
        return this.f42343c;
    }

    public final Drawable getSelectCircle() {
        return this.f42344d;
    }

    public final int getSelectedPosition() {
        return this.f42345e;
    }

    public final int getSize() {
        return this.f42341a.size();
    }

    public final void setDefaultCircle(Drawable drawable) {
        for (C10589s2 c10589s2 : this.f42341a) {
            c10589s2.f42325a = drawable;
            c10589s2.m19892a(c10589s2.f42327c);
        }
        this.f42343c = drawable;
    }

    public final void setOnItemClickListener(InterfaceC10584r2 itemClickListener) {
        AbstractC6405j.m14278f(itemClickListener, "itemClickListener");
        this.f42342b = itemClickListener;
        Iterator it = this.f42341a.iterator();
        while (it.hasNext()) {
            ((C10589s2) it.next()).setOnClickListener(new ViewOnClickListenerC1132b(11, itemClickListener, this));
        }
    }

    public final void setSelectCircle(Drawable drawable) {
        for (C10589s2 c10589s2 : this.f42341a) {
            c10589s2.f42326b = drawable;
            c10589s2.m19892a(c10589s2.f42327c);
        }
        this.f42344d = drawable;
    }

    public final void setSelectedPosition(int i11) {
        ArrayList arrayList = this.f42341a;
        if (i11 < 0) {
            i11 = 0;
        } else if (i11 >= arrayList.size()) {
            i11 = arrayList.size() - 1;
        }
        this.f42345e = i11;
        m19907a();
    }
}
