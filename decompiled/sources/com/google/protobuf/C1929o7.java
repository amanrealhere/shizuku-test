package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.o7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1929o7 implements InterfaceC1917n7 {

    /* JADX INFO: renamed from: a */
    public static final Class f7901a = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX INFO: renamed from: d */
    public static List m4399d(Object obj, long j11, int i11) {
        List listMo4280c;
        List list = (List) AbstractC1896la.f7806c.m4235k(j11, obj);
        if (list.isEmpty()) {
            if (list instanceof InterfaceC1905m7) {
                listMo4280c = new C1893l7(i11);
            } else {
                listMo4280c = ((list instanceof InterfaceC2038x8) && (list instanceof InterfaceC2036x6)) ? ((InterfaceC2036x6) list).mo4280c(i11) : new ArrayList(i11);
            }
            AbstractC1896la.m4300p(j11, obj, listMo4280c);
            return listMo4280c;
        }
        if (f7901a.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i11);
            arrayList.addAll(list);
            AbstractC1896la.m4300p(j11, obj, arrayList);
            return arrayList;
        }
        if (list instanceof C1836ga) {
            C1893l7 c1893l7 = new C1893l7(list.size() + i11);
            c1893l7.addAll((C1836ga) list);
            AbstractC1896la.m4300p(j11, obj, c1893l7);
            return c1893l7;
        }
        if ((list instanceof InterfaceC2038x8) && (list instanceof InterfaceC2036x6)) {
            InterfaceC2036x6 interfaceC2036x6 = (InterfaceC2036x6) list;
            if (!((AbstractC1825g) interfaceC2036x6).f7586a) {
                InterfaceC2036x6 interfaceC2036x6Mo4280c = interfaceC2036x6.mo4280c(list.size() + i11);
                AbstractC1896la.m4300p(j11, obj, interfaceC2036x6Mo4280c);
                return interfaceC2036x6Mo4280c;
            }
        }
        return list;
    }

    @Override // com.google.protobuf.InterfaceC1917n7
    /* JADX INFO: renamed from: a */
    public final List mo4352a(long j11, Object obj) {
        return m4399d(obj, j11, 10);
    }

    @Override // com.google.protobuf.InterfaceC1917n7
    /* JADX INFO: renamed from: b */
    public final void mo4353b(long j11, Object obj, Object obj2) {
        List list = (List) AbstractC1896la.f7806c.m4235k(j11, obj2);
        List listM4399d = m4399d(obj, j11, list.size());
        int size = listM4399d.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listM4399d.addAll(list);
        }
        if (size > 0) {
            list = listM4399d;
        }
        AbstractC1896la.m4300p(j11, obj, list);
    }

    @Override // com.google.protobuf.InterfaceC1917n7
    /* JADX INFO: renamed from: c */
    public final void mo4354c(long j11, Object obj) {
        Object objUnmodifiableList;
        List list = (List) AbstractC1896la.f7806c.m4235k(j11, obj);
        if (list instanceof InterfaceC1905m7) {
            objUnmodifiableList = ((InterfaceC1905m7) list).mo4062d();
        } else {
            if (f7901a.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC2038x8) && (list instanceof InterfaceC2036x6)) {
                AbstractC1825g abstractC1825g = (AbstractC1825g) ((InterfaceC2036x6) list);
                if (abstractC1825g.f7586a) {
                    abstractC1825g.m4039f();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        AbstractC1896la.m4300p(j11, obj, objUnmodifiableList);
    }
}
