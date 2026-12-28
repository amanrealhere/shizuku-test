package p180h0;

import com.google.protobuf.EnumC1814f0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p003a2.InterfaceC0032h0;
import p135f1.C4509b;
import p206i0.C5581v;
import p494v2.C10640a;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: h0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C5213m {

    /* JADX INFO: renamed from: a */
    public final C5209i f24323a;

    /* JADX INFO: renamed from: b */
    public final C5581v f24324b;

    /* JADX INFO: renamed from: c */
    public final long f24325c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5581v f24326d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f24327e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f24328f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C4509b f24329g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f24330h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f24331i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f24332j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C5222v f24333k;

    public C5213m(long j11, C5209i c5209i, C5581v c5581v, int i11, int i12, C4509b c4509b, int i13, int i14, long j12, C5222v c5222v) {
        this.f24326d = c5581v;
        this.f24327e = i11;
        this.f24328f = i12;
        this.f24329g = c4509b;
        this.f24330h = i13;
        this.f24331i = i14;
        this.f24332j = j12;
        this.f24333k = c5222v;
        this.f24323a = c5209i;
        this.f24324b = c5581v;
        this.f24325c = AbstractC12324ba.m21847b(C10640a.m19965h(j11), EnumC1814f0.EDITION_MAX_VALUE, 5);
    }

    /* JADX INFO: renamed from: a */
    public final C5217q m12676a(int i11, long j11) {
        List list;
        C5209i c5209i = this.f24323a;
        Object objM12675d = c5209i.m12675d(i11);
        Object objM12673b = c5209i.m12673b(i11);
        C5581v c5581v = this.f24324b;
        C5209i c5209i2 = c5581v.f25523c;
        HashMap map = c5581v.f25524d;
        List list2 = (List) map.get(Integer.valueOf(i11));
        if (list2 != null) {
            list = list2;
        } else {
            Object objM12675d2 = c5209i2.m12675d(i11);
            List listMo82h = c5581v.f25522b.mo82h(objM12675d2, c5581v.f25521a.m13100a(i11, objM12675d2, c5209i2.m12673b(i11)));
            int size = listMo82h.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i12 = 0; i12 < size; i12++) {
                arrayList.add(((InterfaceC0032h0) listMo82h.get(i12)).mo94z(j11));
            }
            map.put(Integer.valueOf(i11), arrayList);
            list = arrayList;
        }
        return new C5217q(i11, list, this.f24329g, this.f24326d.f25522b.getLayoutDirection(), this.f24330h, this.f24331i, i11 != this.f24327e + (-1) ? this.f24328f : 0, this.f24332j, objM12675d, objM12673b, this.f24333k.f24394Y, j11);
    }
}
