package au;

import androidx.datastore.preferences.protobuf.C0371k;
import gu.RunnableC5184n;
import hu.AbstractC5471a;
import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import p562xt.InterfaceC12092a;
import p578y9.AbstractC12471je;

/* JADX INFO: renamed from: au.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C0783c implements InterfaceC12092a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3771a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f3772b;

    /* JADX INFO: renamed from: c */
    public Object f3773c;

    public /* synthetic */ C0783c(int i11) {
        this.f3771a = i11;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2312a(InterfaceC12092a interfaceC12092a) {
        switch (this.f3771a) {
            case 0:
                if (!this.f3772b) {
                    synchronized (this) {
                        try {
                            if (!this.f3772b) {
                                LinkedList linkedList = (LinkedList) this.f3773c;
                                if (linkedList == null) {
                                    linkedList = new LinkedList();
                                    this.f3773c = linkedList;
                                }
                                linkedList.add(interfaceC12092a);
                                return true;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                interfaceC12092a.dispose();
                return false;
            default:
                if (!this.f3772b) {
                    synchronized (this) {
                        try {
                            if (!this.f3772b) {
                                C0371k c0371k = (C0371k) this.f3773c;
                                if (c0371k == null) {
                                    c0371k = new C0371k();
                                    int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
                                    c0371k.f1675b = iNumberOfLeadingZeros - 1;
                                    c0371k.f1677d = (int) (0.75f * iNumberOfLeadingZeros);
                                    c0371k.f1678e = new Object[iNumberOfLeadingZeros];
                                    this.f3773c = c0371k;
                                }
                                c0371k.m1054a(interfaceC12092a);
                                return true;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                interfaceC12092a.dispose();
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2313b(InterfaceC12092a interfaceC12092a) {
        Object obj;
        switch (this.f3771a) {
            case 0:
                boolean z9 = false;
                if (!this.f3772b) {
                    synchronized (this) {
                        try {
                            if (!this.f3772b) {
                                LinkedList linkedList = (LinkedList) this.f3773c;
                                if (linkedList != null && linkedList.remove(interfaceC12092a)) {
                                    z9 = true;
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    break;
                }
                return z9;
            default:
                if (this.f3772b) {
                    return false;
                }
                synchronized (this) {
                    try {
                        if (this.f3772b) {
                            return false;
                        }
                        C0371k c0371k = (C0371k) this.f3773c;
                        if (c0371k != null) {
                            Object[] objArr = (Object[]) c0371k.f1678e;
                            int i11 = c0371k.f1675b;
                            int iHashCode = interfaceC12092a.hashCode() * (-1640531527);
                            int i12 = (iHashCode ^ (iHashCode >>> 16)) & i11;
                            Object obj2 = objArr[i12];
                            if (obj2 != null) {
                                if (obj2.equals(interfaceC12092a)) {
                                    c0371k.m1030H0(i12, i11, objArr);
                                } else {
                                    do {
                                        i12 = (i12 + 1) & i11;
                                        obj = objArr[i12];
                                        if (obj == null) {
                                        }
                                    } while (!obj.equals(interfaceC12092a));
                                    c0371k.m1030H0(i12, i11, objArr);
                                }
                                return true;
                            }
                        }
                        return false;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2314c(InterfaceC12092a interfaceC12092a) {
        switch (this.f3771a) {
            case 0:
                if (!m2313b(interfaceC12092a)) {
                    return false;
                }
                ((RunnableC5184n) interfaceC12092a).dispose();
                return true;
            default:
                if (!m2313b(interfaceC12092a)) {
                    return false;
                }
                interfaceC12092a.dispose();
                return true;
        }
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        switch (this.f3771a) {
            case 0:
                if (this.f3772b) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (!this.f3772b) {
                            this.f3772b = true;
                            LinkedList linkedList = (LinkedList) this.f3773c;
                            ArrayList arrayList = null;
                            this.f3773c = null;
                            if (linkedList != null) {
                                Iterator it = linkedList.iterator();
                                while (it.hasNext()) {
                                    try {
                                        ((InterfaceC12092a) it.next()).dispose();
                                    } catch (Throwable th2) {
                                        AbstractC12471je.m21986a(th2);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(th2);
                                    }
                                }
                                if (arrayList != null) {
                                    if (arrayList.size() != 1) {
                                        throw new CompositeException(arrayList);
                                    }
                                    throw AbstractC5471a.m13014a((Throwable) arrayList.get(0));
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            default:
                if (this.f3772b) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (!this.f3772b) {
                            this.f3772b = true;
                            C0371k c0371k = (C0371k) this.f3773c;
                            ArrayList arrayList2 = null;
                            this.f3773c = null;
                            if (c0371k != null) {
                                for (Object obj : (Object[]) c0371k.f1678e) {
                                    if (obj instanceof InterfaceC12092a) {
                                        try {
                                            ((InterfaceC12092a) obj).dispose();
                                        } catch (Throwable th4) {
                                            AbstractC12471je.m21986a(th4);
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            arrayList2.add(th4);
                                        }
                                    }
                                }
                                if (arrayList2 != null) {
                                    if (arrayList2.size() != 1) {
                                        throw new CompositeException(arrayList2);
                                    }
                                    throw AbstractC5471a.m13014a((Throwable) arrayList2.get(0));
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                return;
        }
    }
}
