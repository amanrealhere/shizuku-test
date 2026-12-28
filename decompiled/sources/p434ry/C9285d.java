package p434ry;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.AbstractC6405j;
import p330ny.InterfaceC7696a;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C9285d extends AbstractC9329r {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f38262b;

    /* JADX INFO: renamed from: c */
    public final AbstractC9312l0 f38263c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9285d(InterfaceC7696a eSerializer, int i11) {
        super(eSerializer);
        this.f38262b = i11;
        switch (i11) {
            case 1:
                AbstractC6405j.m14278f(eSerializer, "eSerializer");
                super(eSerializer);
                InterfaceC8354g elementDesc = eSerializer.getDescriptor();
                AbstractC6405j.m14278f(elementDesc, "elementDesc");
                this.f38263c = new C9281c(elementDesc, 2);
                break;
            case 2:
                AbstractC6405j.m14278f(eSerializer, "eSerializer");
                super(eSerializer);
                InterfaceC8354g elementDesc2 = eSerializer.getDescriptor();
                AbstractC6405j.m14278f(elementDesc2, "elementDesc");
                this.f38263c = new C9281c(elementDesc2, 3);
                break;
            default:
                AbstractC6405j.m14278f(eSerializer, "element");
                InterfaceC8354g elementDesc3 = eSerializer.getDescriptor();
                AbstractC6405j.m14278f(elementDesc3, "elementDesc");
                this.f38263c = new C9281c(elementDesc3, 1);
                break;
        }
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: a */
    public final Object mo18498a() {
        switch (this.f38262b) {
            case 0:
                return new ArrayList();
            case 1:
                return new HashSet();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: b */
    public final int mo18499b(Object obj) {
        switch (this.f38262b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                AbstractC6405j.m14278f(arrayList, "<this>");
                return arrayList.size();
            case 1:
                HashSet hashSet = (HashSet) obj;
                AbstractC6405j.m14278f(hashSet, "<this>");
                return hashSet.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                AbstractC6405j.m14278f(linkedHashSet, "<this>");
                return linkedHashSet.size();
        }
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: c */
    public final Iterator mo18500c(Object obj) {
        Collection collection = (Collection) obj;
        AbstractC6405j.m14278f(collection, "<this>");
        return collection.iterator();
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        Collection collection = (Collection) obj;
        AbstractC6405j.m14278f(collection, "<this>");
        return collection.size();
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        switch (this.f38262b) {
            case 0:
                AbstractC6405j.m14278f(null, "<this>");
                return new ArrayList((Collection) null);
            case 1:
                AbstractC6405j.m14278f(null, "<this>");
                return new HashSet((Collection) null);
            default:
                AbstractC6405j.m14278f(null, "<this>");
                return new LinkedHashSet((Collection) null);
        }
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        switch (this.f38262b) {
            case 0:
                break;
            case 1:
                break;
        }
        return (C9281c) this.f38263c;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: h */
    public final Object mo18505h(Object obj) {
        switch (this.f38262b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                AbstractC6405j.m14278f(arrayList, "<this>");
                return arrayList;
            case 1:
                HashSet hashSet = (HashSet) obj;
                AbstractC6405j.m14278f(hashSet, "<this>");
                return hashSet;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                AbstractC6405j.m14278f(linkedHashSet, "<this>");
                return linkedHashSet;
        }
    }

    @Override // p434ry.AbstractC9329r
    /* JADX INFO: renamed from: i */
    public final void mo18512i(int i11, Object obj, Object obj2) {
        switch (this.f38262b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                AbstractC6405j.m14278f(arrayList, "<this>");
                arrayList.add(i11, obj2);
                break;
            case 1:
                HashSet hashSet = (HashSet) obj;
                AbstractC6405j.m14278f(hashSet, "<this>");
                hashSet.add(obj2);
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                AbstractC6405j.m14278f(linkedHashSet, "<this>");
                linkedHashSet.add(obj2);
                break;
        }
    }
}
