package androidx.room;

import androidx.sqlite.SQLiteConnection;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3905q0;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10078c0;
import p578y9.AbstractC12489ke;

/* JADX INFO: renamed from: androidx.room.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0635e {
    public abstract void bind(InterfaceC4197a interfaceC4197a, Object obj);

    public abstract String createQuery();

    public final int handle(SQLiteConnection connection, Object obj) {
        AbstractC6405j.m14278f(connection, "connection");
        if (obj == null) {
            return 0;
        }
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0(createQuery());
        try {
            bind(interfaceC4197aMo2099d0, obj);
            interfaceC4197aMo2099d0.step();
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return AbstractC10078c0.m19333b(connection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    public final int handleMultiple(SQLiteConnection connection, Iterable<Object> iterable) {
        AbstractC6405j.m14278f(connection, "connection");
        int iM19333b = 0;
        if (iterable == null) {
            return 0;
        }
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0(createQuery());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    bind(interfaceC4197aMo2099d0, obj);
                    interfaceC4197aMo2099d0.step();
                    interfaceC4197aMo2099d0.reset();
                    iM19333b += AbstractC10078c0.m19333b(connection);
                }
            }
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return iM19333b;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    public final int handleMultiple(SQLiteConnection connection, Object[] objArr) {
        AbstractC6405j.m14278f(connection, "connection");
        int iM19333b = 0;
        if (objArr == null) {
            return 0;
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
                    iM19333b += AbstractC10078c0.m19333b(connection);
                }
            }
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return iM19333b;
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
