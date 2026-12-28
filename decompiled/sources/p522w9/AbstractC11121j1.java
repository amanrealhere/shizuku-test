package p522w9;

import android.net.NetworkRequest;
import android.net.Uri;
import androidx.fragment.app.C0436e0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import p187h7.AbstractC5357z;
import p213i7.AbstractC5653g;
import p213i7.C5652f;
import p578y9.AbstractC12417gd;
import p606z6.C13030d;
import p606z6.EnumC13024a;
import p606z6.EnumC13039h0;
import p606z6.EnumC13047l0;
import p606z6.EnumC13067z;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: w9.j1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11121j1 {
    /* JADX INFO: renamed from: a */
    public static final int m20415a(EnumC13024a backoffPolicy) {
        AbstractC6405j.m14278f(backoffPolicy, "backoffPolicy");
        int i11 = AbstractC5357z.f24811b[backoffPolicy.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 1;
        }
        throw new C0436e0(7);
    }

    /* JADX INFO: renamed from: b */
    public static final LinkedHashSet m20416b(byte[] bytes) throws IOException {
        AbstractC6405j.m14278f(bytes, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bytes.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i11 = objectInputStream.readInt();
                    for (int i12 = 0; i12 < i11; i12++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z9 = objectInputStream.readBoolean();
                        AbstractC6405j.m14275c(uri);
                        linkedHashSet.add(new C13030d(z9, uri));
                    }
                    objectInputStream.close();
                    byteArrayInputStream.close();
                    return linkedHashSet;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(objectInputStream, th2);
                        throw th3;
                    }
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC12417gd.m21935a(byteArrayInputStream, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final byte[] m20417c(C5652f requestCompat) throws IOException {
        AbstractC6405j.m14278f(requestCompat, "requestCompat");
        NetworkRequest networkRequest = (NetworkRequest) requestCompat.f25755a;
        if (networkRequest == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] transportTypes = networkRequest.getTransportTypes();
                AbstractC6405j.m14277e(transportTypes, "getTransportTypes(...)");
                int[] capabilities = networkRequest.getCapabilities();
                AbstractC6405j.m14277e(capabilities, "getCapabilities(...)");
                objectOutputStream.writeInt(transportTypes.length);
                for (int i11 : transportTypes) {
                    objectOutputStream.writeInt(i11);
                }
                objectOutputStream.writeInt(capabilities.length);
                for (int i12 : capabilities) {
                    objectOutputStream.writeInt(i12);
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC6405j.m14277e(byteArray, "toByteArray(...)");
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(objectOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC12417gd.m21935a(byteArrayOutputStream, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final EnumC13024a m20418d(int i11) {
        if (i11 == 0) {
            return EnumC13024a.EXPONENTIAL;
        }
        if (i11 == 1) {
            return EnumC13024a.LINEAR;
        }
        throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Could not convert ", " to BackoffPolicy"));
    }

    /* JADX INFO: renamed from: e */
    public static final EnumC13067z m20419e(int i11) {
        if (i11 == 0) {
            return EnumC13067z.NOT_REQUIRED;
        }
        if (i11 == 1) {
            return EnumC13067z.CONNECTED;
        }
        if (i11 == 2) {
            return EnumC13067z.UNMETERED;
        }
        if (i11 == 3) {
            return EnumC13067z.NOT_ROAMING;
        }
        if (i11 == 4) {
            return EnumC13067z.METERED;
        }
        if (i11 == 5) {
            return EnumC13067z.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Could not convert ", " to NetworkType"));
    }

    /* JADX INFO: renamed from: f */
    public static final EnumC13039h0 m20420f(int i11) {
        if (i11 == 0) {
            return EnumC13039h0.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i11 == 1) {
            return EnumC13039h0.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Could not convert ", " to OutOfQuotaPolicy"));
    }

    /* JADX INFO: renamed from: g */
    public static final EnumC13047l0 m20421g(int i11) {
        if (i11 == 0) {
            return EnumC13047l0.ENQUEUED;
        }
        if (i11 == 1) {
            return EnumC13047l0.RUNNING;
        }
        if (i11 == 2) {
            return EnumC13047l0.SUCCEEDED;
        }
        if (i11 == 3) {
            return EnumC13047l0.FAILED;
        }
        if (i11 == 4) {
            return EnumC13047l0.BLOCKED;
        }
        if (i11 == 5) {
            return EnumC13047l0.CANCELLED;
        }
        throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Could not convert ", " to State"));
    }

    /* JADX INFO: renamed from: h */
    public static final int m20422h(EnumC13067z networkType) {
        AbstractC6405j.m14278f(networkType, "networkType");
        int i11 = AbstractC5357z.f24812c[networkType.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 1;
        }
        if (i11 == 3) {
            return 2;
        }
        if (i11 == 4) {
            return 3;
        }
        if (i11 == 5) {
            return 4;
        }
        if (networkType == EnumC13067z.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + networkType + " to int");
    }

    /* JADX INFO: renamed from: i */
    public static final int m20423i(EnumC13039h0 policy) {
        AbstractC6405j.m14278f(policy, "policy");
        int i11 = AbstractC5357z.f24813d[policy.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 1;
        }
        throw new C0436e0(7);
    }

    /* JADX INFO: renamed from: j */
    public static final byte[] m20424j(Set triggers) throws IOException {
        AbstractC6405j.m14278f(triggers, "triggers");
        if (triggers.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(triggers.size());
                Iterator it = triggers.iterator();
                while (it.hasNext()) {
                    C13030d c13030d = (C13030d) it.next();
                    objectOutputStream.writeUTF(c13030d.f48160a.toString());
                    objectOutputStream.writeBoolean(c13030d.f48161b);
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC6405j.m14277e(byteArray, "toByteArray(...)");
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(objectOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC12417gd.m21935a(byteArrayOutputStream, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static final int m20425k(EnumC13047l0 state) {
        AbstractC6405j.m14278f(state, "state");
        switch (AbstractC5357z.f24810a[state.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new C0436e0(7);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final C5652f m20426l(byte[] bytes) throws IOException {
        AbstractC6405j.m14278f(bytes, "bytes");
        if (bytes.length == 0) {
            return new C5652f(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int i11 = objectInputStream.readInt();
                int[] iArr = new int[i11];
                for (int i12 = 0; i12 < i11; i12++) {
                    iArr[i12] = objectInputStream.readInt();
                }
                int i13 = objectInputStream.readInt();
                int[] iArr2 = new int[i13];
                for (int i14 = 0; i14 < i13; i14++) {
                    iArr2[i14] = objectInputStream.readInt();
                }
                C5652f c5652f = new C5652f(AbstractC5653g.m13180d(iArr2, iArr));
                objectInputStream.close();
                byteArrayInputStream.close();
                return c5652f;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(objectInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC12417gd.m21935a(byteArrayInputStream, th4);
                throw th5;
            }
        }
    }
}
