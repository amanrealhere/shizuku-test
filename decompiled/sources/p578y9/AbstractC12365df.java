package p578y9;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KClass;
import p606z6.AbstractC13040i;
import p606z6.C13038h;
import p606z6.C13066y;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: y9.df */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12365df {
    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX INFO: renamed from: a */
    public static C13038h m21890a(byte[] bytes) {
        boolean z9;
        AbstractC6405j.m14278f(bytes, "bytes");
        if (bytes.length > 10240) {
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        }
        if (bytes.length == 0) {
            return C13038h.f48185b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            byte[] bArr = new byte[2];
            byteArrayInputStream.read(bArr);
            byte b9 = (byte) (-21267);
            int i11 = 0;
            if (bArr[0] == ((byte) 16777132)) {
                z9 = true;
                if (bArr[1] != b9) {
                    z9 = false;
                }
            } else {
                z9 = false;
            }
            byteArrayInputStream.reset();
            if (z9) {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i12 = objectInputStream.readInt();
                    while (i11 < i12) {
                        linkedHashMap.put(objectInputStream.readUTF(), objectInputStream.readObject());
                        i11++;
                    }
                    objectInputStream.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(objectInputStream, th2);
                        throw th3;
                    }
                }
            } else {
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                try {
                    short s5 = dataInputStream.readShort();
                    if (s5 != -21521) {
                        throw new IllegalStateException(AbstractC8471a.m17545f(s5, "Magic number doesn't match: ").toString());
                    }
                    short s6 = dataInputStream.readShort();
                    if (s6 != 1) {
                        throw new IllegalStateException(AbstractC8471a.m17545f(s6, "Unsupported version number: ").toString());
                    }
                    int i13 = dataInputStream.readInt();
                    while (i11 < i13) {
                        linkedHashMap.put(dataInputStream.readUTF(), m21891b(dataInputStream, dataInputStream.readByte()));
                        i11++;
                    }
                    dataInputStream.close();
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        AbstractC12417gd.m21935a(dataInputStream, th4);
                        throw th5;
                    }
                }
            }
        } catch (IOException e2) {
            C13066y.m22547e().m22552d(AbstractC13040i.f48187a, "Error in Data#fromByteArray: ", e2);
        } catch (ClassNotFoundException e11) {
            C13066y.m22547e().m22552d(AbstractC13040i.f48187a, "Error in Data#fromByteArray: ", e11);
        }
        return new C13038h(linkedHashMap);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.Double[]] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.Float[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Serializable, java.lang.Long[]] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, java.lang.Byte[]] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Serializable, java.lang.Boolean[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable, java.lang.String[]] */
    /* JADX INFO: renamed from: b */
    public static final Serializable m21891b(DataInputStream dataInputStream, byte b9) throws IOException {
        if (b9 == 0) {
            return null;
        }
        if (b9 == 1) {
            return Boolean.valueOf(dataInputStream.readBoolean());
        }
        if (b9 == 2) {
            return Byte.valueOf(dataInputStream.readByte());
        }
        if (b9 == 3) {
            return Integer.valueOf(dataInputStream.readInt());
        }
        if (b9 == 4) {
            return Long.valueOf(dataInputStream.readLong());
        }
        if (b9 == 5) {
            return Float.valueOf(dataInputStream.readFloat());
        }
        if (b9 == 6) {
            return Double.valueOf(dataInputStream.readDouble());
        }
        if (b9 == 7) {
            return dataInputStream.readUTF();
        }
        int i11 = 0;
        if (b9 == 8) {
            int i12 = dataInputStream.readInt();
            ?? r1 = new Boolean[i12];
            while (i11 < i12) {
                r1[i11] = Boolean.valueOf(dataInputStream.readBoolean());
                i11++;
            }
            return r1;
        }
        if (b9 == 9) {
            int i13 = dataInputStream.readInt();
            ?? r5 = new Byte[i13];
            while (i11 < i13) {
                r5[i11] = Byte.valueOf(dataInputStream.readByte());
                i11++;
            }
            return r5;
        }
        if (b9 == 10) {
            int i14 = dataInputStream.readInt();
            ?? r11 = new Integer[i14];
            while (i11 < i14) {
                r11[i11] = Integer.valueOf(dataInputStream.readInt());
                i11++;
            }
            return r11;
        }
        if (b9 == 11) {
            int i15 = dataInputStream.readInt();
            ?? r12 = new Long[i15];
            while (i11 < i15) {
                r12[i11] = Long.valueOf(dataInputStream.readLong());
                i11++;
            }
            return r12;
        }
        if (b9 == 12) {
            int i16 = dataInputStream.readInt();
            ?? r13 = new Float[i16];
            while (i11 < i16) {
                r13[i11] = Float.valueOf(dataInputStream.readFloat());
                i11++;
            }
            return r13;
        }
        if (b9 == 13) {
            int i17 = dataInputStream.readInt();
            ?? r14 = new Double[i17];
            while (i11 < i17) {
                r14[i11] = Double.valueOf(dataInputStream.readDouble());
                i11++;
            }
            return r14;
        }
        if (b9 != 14) {
            throw new IllegalStateException(AbstractC8471a.m17545f(b9, "Unsupported type "));
        }
        int i18 = dataInputStream.readInt();
        ?? r15 = new String[i18];
        while (i11 < i18) {
            String utf = dataInputStream.readUTF();
            if (AbstractC6405j.m14274b(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                utf = null;
            }
            r15[i11] = utf;
            i11++;
        }
        return r15;
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m21892c(C13038h data) {
        AbstractC6405j.m14278f(data, "data");
        HashMap map = data.f48186a;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(-21521);
                dataOutputStream.writeShort(1);
                dataOutputStream.writeInt(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    m21893d(dataOutputStream, (String) entry.getKey(), entry.getValue());
                }
                dataOutputStream.flush();
                if (dataOutputStream.size() > 10240) {
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dataOutputStream.close();
                AbstractC6405j.m14275c(byteArray);
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(dataOutputStream, th2);
                    throw th3;
                }
            }
        } catch (IOException e2) {
            C13066y.m22547e().m22552d(AbstractC13040i.f48187a, "Error in Data#toByteArray: ", e2);
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m21893d(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
        int i11;
        if (obj == null) {
            dataOutputStream.writeByte(0);
        } else if (obj instanceof Boolean) {
            dataOutputStream.writeByte(1);
            dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
        } else if (obj instanceof Byte) {
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(((Number) obj).byteValue());
        } else if (obj instanceof Integer) {
            dataOutputStream.writeByte(3);
            dataOutputStream.writeInt(((Number) obj).intValue());
        } else if (obj instanceof Long) {
            dataOutputStream.writeByte(4);
            dataOutputStream.writeLong(((Number) obj).longValue());
        } else if (obj instanceof Float) {
            dataOutputStream.writeByte(5);
            dataOutputStream.writeFloat(((Number) obj).floatValue());
        } else if (obj instanceof Double) {
            dataOutputStream.writeByte(6);
            dataOutputStream.writeDouble(((Number) obj).doubleValue());
        } else if (obj instanceof String) {
            dataOutputStream.writeByte(7);
            dataOutputStream.writeUTF((String) obj);
        } else {
            if (!(obj instanceof Object[])) {
                throw new IllegalArgumentException("Unsupported value type " + AbstractC6416u.f28156a.mo14287b(obj.getClass()).mo14268k());
            }
            Object[] objArr = (Object[]) obj;
            Class<?> cls = objArr.getClass();
            C6417v c6417v = AbstractC6416u.f28156a;
            KClass kClassMo14287b = c6417v.mo14287b(cls);
            if (kClassMo14287b.equals(c6417v.mo14287b(Boolean[].class))) {
                i11 = 8;
            } else if (kClassMo14287b.equals(c6417v.mo14287b(Byte[].class))) {
                i11 = 9;
            } else if (kClassMo14287b.equals(c6417v.mo14287b(Integer[].class))) {
                i11 = 10;
            } else if (kClassMo14287b.equals(c6417v.mo14287b(Long[].class))) {
                i11 = 11;
            } else if (kClassMo14287b.equals(c6417v.mo14287b(Float[].class))) {
                i11 = 12;
            } else if (kClassMo14287b.equals(c6417v.mo14287b(Double[].class))) {
                i11 = 13;
            } else {
                if (!kClassMo14287b.equals(c6417v.mo14287b(String[].class))) {
                    throw new IllegalArgumentException("Unsupported value type " + c6417v.mo14287b(objArr.getClass()).mo14266i());
                }
                i11 = 14;
            }
            dataOutputStream.writeByte(i11);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj2 : objArr) {
                if (i11 == 8) {
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i11 == 9) {
                    Byte b9 = obj2 instanceof Byte ? (Byte) obj2 : null;
                    dataOutputStream.writeByte(b9 != null ? b9.byteValue() : (byte) 0);
                } else if (i11 == 10) {
                    Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i11 == 11) {
                    Long l11 = obj2 instanceof Long ? (Long) obj2 : null;
                    dataOutputStream.writeLong(l11 != null ? l11.longValue() : 0L);
                } else if (i11 == 12) {
                    Float f11 = obj2 instanceof Float ? (Float) obj2 : null;
                    dataOutputStream.writeFloat(f11 != null ? f11.floatValue() : 0.0f);
                } else if (i11 == 13) {
                    Double d11 = obj2 instanceof Double ? (Double) obj2 : null;
                    dataOutputStream.writeDouble(d11 != null ? d11.doubleValue() : 0.0d);
                } else if (i11 == 14) {
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        str2 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str2);
                }
            }
        }
        dataOutputStream.writeUTF(str);
    }
}
