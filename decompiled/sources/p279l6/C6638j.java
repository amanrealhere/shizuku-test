package p279l6;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: renamed from: l6.j */
/* JADX INFO: loaded from: classes.dex */
public final class C6638j implements InterfaceC6649s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f28961a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f28962b;

    public C6638j(View view, ArrayList arrayList) {
        this.f28961a = view;
        this.f28962b = arrayList;
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: a */
    public final void mo5666a(AbstractC6651u abstractC6651u) {
        abstractC6651u.mo14687J(this);
        abstractC6651u.m14732a(this);
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: b */
    public final void mo5667b(AbstractC6651u abstractC6651u) {
        abstractC6651u.mo14687J(this);
        this.f28961a.setVisibility(8);
        ArrayList arrayList = this.f28962b;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((View) arrayList.get(i11)).setVisibility(0);
        }
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: c */
    public final void mo5668c(AbstractC6651u abstractC6651u) {
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: f */
    public final void mo5669f(AbstractC6651u abstractC6651u) {
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: g */
    public final void mo5670g(AbstractC6651u abstractC6651u) {
    }
}
