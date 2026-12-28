package com.google.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1777c extends AbstractC1801e implements InterfaceC1906m8 {

    /* JADX INFO: renamed from: a */
    public int f7468a = -1;

    /* JADX INFO: renamed from: y */
    public static Map m3952y(List list) {
        if (list.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        AbstractC1777c abstractC1777c = (AbstractC1777c) it.next();
        C1757a4 c1757a4Mo3893g = abstractC1777c.mo3893g();
        C1878k4 c1878k4M3903l = c1757a4Mo3893g.m3903l("key");
        C1878k4 c1878k4M3903l2 = c1757a4Mo3893g.m3903l("value");
        Object objMo4226o = abstractC1777c.mo4226o(c1878k4M3903l2);
        if (objMo4226o instanceof C1842h4) {
            objMo4226o = Integer.valueOf(((C1842h4) objMo4226o).f7613c.f8028e);
        }
        map.put(abstractC1777c.mo4226o(c1878k4M3903l), objMo4226o);
        while (it.hasNext()) {
            AbstractC1777c abstractC1777c2 = (AbstractC1777c) it.next();
            Object objMo4226o2 = abstractC1777c2.mo4226o(c1878k4M3903l2);
            if (objMo4226o2 instanceof C1842h4) {
                objMo4226o2 = Integer.valueOf(((C1842h4) objMo4226o2).f7613c.f8028e);
            }
            map.put(abstractC1777c2.mo4226o(c1878k4M3903l), objMo4226o2);
        }
        return map;
    }

    /* JADX INFO: renamed from: z */
    public static int m3953z(int i11, Map map) {
        int i12;
        int iM3938a;
        for (Map.Entry entry : map.entrySet()) {
            C1878k4 c1878k4 = (C1878k4) entry.getKey();
            Object value = entry.getValue();
            int i13 = (i11 * 37) + c1878k4.f7734d.f8154e;
            if (c1878k4.m4209u()) {
                i12 = i13 * 53;
                iM3938a = C1774b8.m3938a(m3952y((List) value));
            } else if (c1878k4.m4207s() != EnumC1866j4.ENUM) {
                i12 = i13 * 53;
                iM3938a = value.hashCode();
            } else if (c1878k4.m4213y()) {
                int i14 = i13 * 53;
                Iterator it = ((List) value).iterator();
                int iMo3888a = 1;
                while (it.hasNext()) {
                    iMo3888a = (iMo3888a * 31) + ((InterfaceC1988t6) it.next()).mo3888a();
                }
                i11 = i14 + iMo3888a;
            } else {
                i12 = i13 * 53;
                iM3938a = ((InterfaceC1988t6) value).mo3888a();
            }
            i11 = iM3938a + i12;
        }
        return i11;
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC1752a mo3886q();

    /* JADX INFO: renamed from: B */
    public AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        throw new UnsupportedOperationException("Nested builder is not supported for this type.");
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC1752a mo3883d();

    public boolean equals(Object obj) {
        ByteString byteStringM3832l;
        Object objM3832l;
        boolean zEquals;
        ByteString byteStringM3832l2;
        Object objM3832l2;
        boolean zEquals2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1777c) {
            AbstractC1777c abstractC1777c = (AbstractC1777c) obj;
            if (mo3893g() == abstractC1777c.mo3893g()) {
                Map mapMo4227u = mo4227u();
                Map mapMo4227u2 = abstractC1777c.mo4227u();
                if (mapMo4227u.size() == mapMo4227u2.size()) {
                    for (C1878k4 c1878k4 : mapMo4227u.keySet()) {
                        if (mapMo4227u2.containsKey(c1878k4)) {
                            Object obj2 = mapMo4227u.get(c1878k4);
                            Object obj3 = mapMo4227u2.get(c1878k4);
                            if (c1878k4.m4207s() == EnumC1866j4.BYTES) {
                                if (c1878k4.m4213y()) {
                                    List list = (List) obj2;
                                    List list2 = (List) obj3;
                                    if (list.size() == list2.size()) {
                                        for (int i11 = 0; i11 < list.size(); i11++) {
                                            Object obj4 = list.get(i11);
                                            Object obj5 = list2.get(i11);
                                            boolean z9 = obj4 instanceof byte[];
                                            if (z9 && (obj5 instanceof byte[])) {
                                                zEquals = Arrays.equals((byte[]) obj4, (byte[]) obj5);
                                            } else {
                                                if (z9) {
                                                    byte[] bArr = (byte[]) obj4;
                                                    byteStringM3832l = ByteString.m3832l(0, bArr.length, bArr);
                                                } else {
                                                    byteStringM3832l = (ByteString) obj4;
                                                }
                                                if (obj5 instanceof byte[]) {
                                                    byte[] bArr2 = (byte[]) obj5;
                                                    objM3832l = ByteString.m3832l(0, bArr2.length, bArr2);
                                                } else {
                                                    objM3832l = (ByteString) obj5;
                                                }
                                                zEquals = byteStringM3832l.equals(objM3832l);
                                            }
                                            if (zEquals) {
                                            }
                                        }
                                    }
                                } else {
                                    boolean z11 = obj2 instanceof byte[];
                                    if (z11 && (obj3 instanceof byte[])) {
                                        zEquals2 = Arrays.equals((byte[]) obj2, (byte[]) obj3);
                                    } else {
                                        if (z11) {
                                            byte[] bArr3 = (byte[]) obj2;
                                            byteStringM3832l2 = ByteString.m3832l(0, bArr3.length, bArr3);
                                        } else {
                                            byteStringM3832l2 = (ByteString) obj2;
                                        }
                                        if (obj3 instanceof byte[]) {
                                            byte[] bArr4 = (byte[]) obj3;
                                            objM3832l2 = ByteString.m3832l(0, bArr4.length, bArr4);
                                        } else {
                                            objM3832l2 = (ByteString) obj3;
                                        }
                                        zEquals2 = byteStringM3832l2.equals(objM3832l2);
                                    }
                                    if (!zEquals2) {
                                    }
                                }
                            } else if (c1878k4.m4209u()) {
                                if (!C1774b8.m3941e(m3952y((List) obj2), m3952y((List) obj3))) {
                                }
                            } else if (!obj2.equals(obj3)) {
                            }
                        }
                    }
                    if (mo4225n().equals(abstractC1777c.mo4225n())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractC1801e
    /* JADX INFO: renamed from: h */
    public final int mo3954h() {
        return this.f7468a;
    }

    public int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = mo4225n().hashCode() + (m3953z(mo3893g().hashCode() + 779, mo4227u()) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        Logger logger = AbstractC1979s9.f8084a;
        return C1967r9.f8048c.m4568c(this);
    }

    @Override // com.google.protobuf.AbstractC1801e
    /* JADX INFO: renamed from: w */
    public final C2015v9 mo3955w() {
        return AbstractC1752a.m3854N(this);
    }

    @Override // com.google.protobuf.AbstractC1801e
    /* JADX INFO: renamed from: x */
    public final void mo3956x(int i11) {
        this.f7468a = i11;
    }
}
