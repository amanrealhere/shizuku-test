package p522w9;

import kotlin.jvm.internal.AbstractC6405j;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1450n;
import p042c2.C1433h0;
import p042c2.InterfaceC1447m;
import p042c2.InterfaceC1485y1;
import p135f1.AbstractC4518k;
import p208i2.C5612i;
import p208i2.C5616m;
import p492v0.C10629d;

/* JADX INFO: renamed from: w9.ka */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11149ka {
    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0066 A[EDGE_INSN: B:40:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final C5616m m20439a(C1433h0 c1433h0, boolean z9) {
        AbstractC4518k abstractC4518k = (AbstractC4518k) c1433h0.f5763p2.f389f;
        InterfaceC1447m interfaceC1447m = null;
        if ((abstractC4518k.f22177d & 8) != 0) {
            loop0: while (abstractC4518k != null) {
                if ((abstractC4518k.f22176c & 8) == 0) {
                    if ((abstractC4518k.f22177d & 8) != 0) {
                        break;
                        break;
                    }
                    abstractC4518k = abstractC4518k.f22179f;
                } else {
                    AbstractC4518k abstractC4518kM3121f = abstractC4518k;
                    C10629d c10629d = null;
                    while (abstractC4518kM3121f != null) {
                        if (abstractC4518kM3121f instanceof InterfaceC1485y1) {
                            interfaceC1447m = abstractC4518kM3121f;
                            break loop0;
                        }
                        if ((abstractC4518kM3121f.f22176c & 8) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                            int i11 = 0;
                            for (AbstractC4518k abstractC4518k2 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k2 != null; abstractC4518k2 = abstractC4518k2.f22179f) {
                                if ((abstractC4518k2.f22176c & 8) != 0) {
                                    i11++;
                                    if (i11 == 1) {
                                        abstractC4518kM3121f = abstractC4518k2;
                                    } else {
                                        if (c10629d == null) {
                                            c10629d = new C10629d(new AbstractC4518k[16]);
                                        }
                                        if (abstractC4518kM3121f != null) {
                                            c10629d.m19930b(abstractC4518kM3121f);
                                            abstractC4518kM3121f = null;
                                        }
                                        c10629d.m19930b(abstractC4518k2);
                                    }
                                }
                            }
                            if (i11 == 1) {
                            }
                        }
                        abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d);
                    }
                    if ((abstractC4518k.f22177d & 8) != 0) {
                        break;
                    }
                    abstractC4518k = abstractC4518k.f22179f;
                }
            }
        }
        AbstractC6405j.m14275c(interfaceC1447m);
        AbstractC4518k abstractC4518k3 = ((AbstractC4518k) ((InterfaceC1485y1) interfaceC1447m)).f22174a;
        C5612i c5612iM3180p = c1433h0.m3180p();
        AbstractC6405j.m14275c(c5612iM3180p);
        return new C5616m(abstractC4518k3, z9, c1433h0, c5612iM3180p);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c A[LOOP:0: B:4:0x000d->B:37:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f A[EDGE_INSN: B:42:0x006f->B:38:0x006f BREAK  A[LOOP:0: B:4:0x000d->B:37:0x006c], SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final InterfaceC1485y1 m20440b(C1433h0 c1433h0) {
        AbstractC4518k abstractC4518k = (AbstractC4518k) c1433h0.f5763p2.f389f;
        Object obj = null;
        if ((abstractC4518k.f22177d & 8) != 0) {
            loop0: while (abstractC4518k != null) {
                if ((abstractC4518k.f22176c & 8) == 0) {
                    if ((abstractC4518k.f22177d & 8) != 0) {
                        break;
                        break;
                    }
                    abstractC4518k = abstractC4518k.f22179f;
                } else {
                    AbstractC4518k abstractC4518kM3121f = abstractC4518k;
                    C10629d c10629d = null;
                    while (abstractC4518kM3121f != null) {
                        if (abstractC4518kM3121f instanceof InterfaceC1485y1) {
                            if (((InterfaceC1485y1) abstractC4518kM3121f).mo3320b0()) {
                                obj = abstractC4518kM3121f;
                                break loop0;
                            }
                        } else if ((abstractC4518kM3121f.f22176c & 8) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                            int i11 = 0;
                            for (AbstractC4518k abstractC4518k2 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k2 != null; abstractC4518k2 = abstractC4518k2.f22179f) {
                                if ((abstractC4518k2.f22176c & 8) != 0) {
                                    i11++;
                                    if (i11 == 1) {
                                        abstractC4518kM3121f = abstractC4518k2;
                                    } else {
                                        if (c10629d == null) {
                                            c10629d = new C10629d(new AbstractC4518k[16]);
                                        }
                                        if (abstractC4518kM3121f != null) {
                                            c10629d.m19930b(abstractC4518kM3121f);
                                            abstractC4518kM3121f = null;
                                        }
                                        c10629d.m19930b(abstractC4518k2);
                                    }
                                }
                            }
                            if (i11 == 1) {
                            }
                        }
                        abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d);
                    }
                    if ((abstractC4518k.f22177d & 8) != 0) {
                        break;
                    }
                    abstractC4518k = abstractC4518k.f22179f;
                }
            }
        }
        return (InterfaceC1485y1) obj;
    }
}
