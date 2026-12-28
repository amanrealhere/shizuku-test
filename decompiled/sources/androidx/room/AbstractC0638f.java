package androidx.room;

import androidx.sqlite.SQLiteConnection;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import nu.C7654d;
import p083d4.C3905q0;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10078c0;
import p578y9.AbstractC12489ke;

/* JADX INFO: renamed from: androidx.room.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0638f {
    public abstract void bind(InterfaceC4197a interfaceC4197a, Object obj);

    public abstract String createQuery();

    public final void insert(SQLiteConnection connection, Object obj) {
        AbstractC6405j.m14278f(connection, "connection");
        if (obj == null) {
            return;
        }
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0(createQuery());
        try {
            bind(interfaceC4197aMo2099d0, obj);
            interfaceC4197aMo2099d0.step();
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    public final long insertAndReturnId(SQLiteConnection connection, Object obj) {
        AbstractC6405j.m14278f(connection, "connection");
        if (obj == null) {
            return -1L;
        }
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0(createQuery());
        try {
            bind(interfaceC4197aMo2099d0, obj);
            interfaceC4197aMo2099d0.step();
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return AbstractC10078c0.m19332a(connection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    public final long[] insertAndReturnIdsArray(SQLiteConnection connection, Collection<Object> collection) {
        long jM19332a;
        AbstractC6405j.m14278f(connection, "connection");
        if (collection == null) {
            return new long[0];
        }
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0(createQuery());
        try {
            int size = collection.size();
            long[] jArr = new long[size];
            for (int i11 = 0; i11 < size; i11++) {
                Object objM15717E = AbstractC7332o.m15717E(collection, i11);
                if (objM15717E != null) {
                    bind(interfaceC4197aMo2099d0, objM15717E);
                    interfaceC4197aMo2099d0.step();
                    interfaceC4197aMo2099d0.reset();
                    jM19332a = AbstractC10078c0.m19332a(connection);
                } else {
                    jM19332a = -1;
                }
                jArr[i11] = jM19332a;
            }
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return jArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(SQLiteConnection connection, Collection<Object> collection) {
        long jM19332a;
        AbstractC6405j.m14278f(connection, "connection");
        if (collection == null) {
            return new Long[0];
        }
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0(createQuery());
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i11 = 0; i11 < size; i11++) {
                Object objM15717E = AbstractC7332o.m15717E(collection, i11);
                if (objM15717E != null) {
                    bind(interfaceC4197aMo2099d0, objM15717E);
                    interfaceC4197aMo2099d0.step();
                    interfaceC4197aMo2099d0.reset();
                    jM19332a = AbstractC10078c0.m19332a(connection);
                } else {
                    jM19332a = -1;
                }
                lArr[i11] = Long.valueOf(jM19332a);
            }
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return lArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    public final List<Long> insertAndReturnIdsList(SQLiteConnection connection, Object[] objArr) {
        AbstractC6405j.m14278f(connection, "connection");
        if (objArr == null) {
            return C7339v.f30921a;
        }
        C7654d c7654dM15775e = AbstractC7333p.m15775e();
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0(createQuery());
        try {
            for (Object obj : objArr) {
                if (obj != null) {
                    bind(interfaceC4197aMo2099d0, obj);
                    interfaceC4197aMo2099d0.step();
                    interfaceC4197aMo2099d0.reset();
                    c7654dM15775e.add(Long.valueOf(AbstractC10078c0.m19332a(connection)));
                } else {
                    c7654dM15775e.add(-1L);
                }
            }
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return AbstractC7333p.m15773c(c7654dM15775e);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    public final void insert(SQLiteConnection connection, Object[] objArr) {
        AbstractC6405j.m14278f(connection, "connection");
        if (objArr == null) {
            return;
        }
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0(createQuery());
        try {
            C3905q0 c3905q0M14280h = AbstractC6405j.m14280h(objArr);
            while (c3905q0M14280h.hasNext()) {
                Object next = c3905q0M14280h.next();
                if (next != null) {
                    bind(interfaceC4197aMo2099d0, next);
                    interfaceC4197aMo2099d0.step();
                    interfaceC4197aMo2099d0.reset();
                }
            }
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    public final void insert(SQLiteConnection connection, Iterable<Object> iterable) {
        AbstractC6405j.m14278f(connection, "connection");
        if (iterable == null) {
            return;
        }
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0(createQuery());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    bind(interfaceC4197aMo2099d0, obj);
                    interfaceC4197aMo2099d0.step();
                    interfaceC4197aMo2099d0.reset();
                }
            }
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    public final long[] insertAndReturnIdsArray(SQLiteConnection connection, Object[] objArr) {
        long jM19332a;
        AbstractC6405j.m14278f(connection, "connection");
        if (objArr == null) {
            return new long[0];
        }
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0(createQuery());
        try {
            int length = objArr.length;
            long[] jArr = new long[length];
            for (int i11 = 0; i11 < length; i11++) {
                Object obj = objArr[i11];
                if (obj != null) {
                    bind(interfaceC4197aMo2099d0, obj);
                    interfaceC4197aMo2099d0.step();
                    interfaceC4197aMo2099d0.reset();
                    jM19332a = AbstractC10078c0.m19332a(connection);
                } else {
                    jM19332a = -1;
                }
                jArr[i11] = jM19332a;
            }
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return jArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(SQLiteConnection connection, Object[] objArr) {
        long jM19332a;
        AbstractC6405j.m14278f(connection, "connection");
        if (objArr == null) {
            return new Long[0];
        }
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0(createQuery());
        try {
            int length = objArr.length;
            Long[] lArr = new Long[length];
            for (int i11 = 0; i11 < length; i11++) {
                Object obj = objArr[i11];
                if (obj != null) {
                    bind(interfaceC4197aMo2099d0, obj);
                    interfaceC4197aMo2099d0.step();
                    interfaceC4197aMo2099d0.reset();
                    jM19332a = AbstractC10078c0.m19332a(connection);
                } else {
                    jM19332a = -1;
                }
                lArr[i11] = Long.valueOf(jM19332a);
            }
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return lArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    public final List<Long> insertAndReturnIdsList(SQLiteConnection connection, Collection<Object> collection) {
        AbstractC6405j.m14278f(connection, "connection");
        if (collection == null) {
            return C7339v.f30921a;
        }
        C7654d c7654dM15775e = AbstractC7333p.m15775e();
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0(createQuery());
        try {
            for (Object obj : collection) {
                if (obj != null) {
                    bind(interfaceC4197aMo2099d0, obj);
                    interfaceC4197aMo2099d0.step();
                    interfaceC4197aMo2099d0.reset();
                    c7654dM15775e.add(Long.valueOf(AbstractC10078c0.m19332a(connection)));
                } else {
                    c7654dM15775e.add(-1L);
                }
            }
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return AbstractC7333p.m15773c(c7654dM15775e);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }
}
