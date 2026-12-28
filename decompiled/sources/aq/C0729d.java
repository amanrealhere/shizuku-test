package aq;

import ag.C0255a;
import bo.C1148c;
import bo.C1154f;
import bo.C1172o;
import com.sec.spac.core.domain.model.Attestation;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import jp.AbstractC6180a;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p021ay.AbstractC0878d0;
import p021ay.C0919r;
import p099dq.AbstractC4012c;
import p106dy.C4061j;
import p176go.C5146b;
import p20.C8114d;
import p257k3.AbstractC6317a;
import p376pp.AbstractC8244c;
import p376pp.C8245d;
import p403qr.C8668t1;
import p403qr.EnumC8665s1;
import p554xk.C12033a;
import p578y9.AbstractC12363dd;
import p610zc.C13107k;
import p617zp.InterfaceC13169a;

/* JADX INFO: renamed from: aq.d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0729d implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3525a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0745o f3526b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function2 f3527c;

    public /* synthetic */ C0729d(C0745o c0745o, Function2 function2, int i11) {
        this.f3525a = i11;
        this.f3526b = c0745o;
        this.f3527c = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zM21888b;
        int i11;
        int i12 = this.f3525a;
        Unit unit = Unit.f28134a;
        Continuation continuation = null;
        Function2 function2 = this.f3527c;
        C0745o c0745o = this.f3526b;
        int i13 = 1;
        switch (i12) {
            case 0:
                C1172o responseChunk = (C1172o) obj;
                AbstractC6405j.m14278f(responseChunk, "responseChunk");
                C4061j c4061j = c0745o.f3607m;
                C0919r c0919r = c0745o.f3603i;
                AbstractC3458i abstractC3458iM2861u = responseChunk.m2845v().m2861u();
                AbstractC3458i abstractC3458iM2860t = responseChunk.m2845v().m2860t();
                AbstractC4012c.m11453e("GrpcStreamOrchestrator", "onSetupAckReceived - nodeId: " + abstractC3458iM2861u + ", keyId: " + abstractC3458iM2860t);
                AbstractC6405j.m14275c(abstractC3458iM2861u);
                AbstractC6405j.m14275c(abstractC3458iM2860t);
                c0745o.m2281o(abstractC3458iM2861u, abstractC3458iM2860t);
                try {
                    ((InterfaceC13169a) c0745o.f3596b.f34309b).mo14226i(abstractC3458iM2860t.m10584v(), c0745o.f3595a, new C0255a(8));
                    c0745o.f3613s.set(new Pair(abstractC3458iM2861u, abstractC3458iM2860t));
                    if (AbstractC6405j.m14274b(c0745o.f3610p.get(abstractC3458iM2861u), abstractC3458iM2860t)) {
                        AbstractC4012c.m11453e("GrpcStreamOrchestrator", "Setup ack key already sent, proceeding");
                        c0745o.f3590F.set(true);
                        if (!c0919r.mo2411T()) {
                            c0919r.m2418d0(unit);
                        }
                    } else {
                        AbstractC4012c.m11453e("GrpcStreamOrchestrator", "Waiting for matching decryption key to be sent");
                    }
                    c4061j.mo11473c(unit);
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception e11) {
                    AbstractC4012c.m11452d("GrpcStreamOrchestrator", "Failed to process SetupAck: " + e11.getMessage(), null);
                    c0745o.m2278k(function2, "Failed to process SetupAck - " + e11.getMessage(), 800300);
                    if (!c0919r.mo2411T()) {
                        c0919r.mo2465L(e11);
                    }
                    c4061j.mo11473c(unit);
                }
                return unit;
            case 1:
                C1172o responseChunk2 = (C1172o) obj;
                AbstractC6405j.m14278f(responseChunk2, "responseChunk");
                AtomicBoolean atomicBoolean = c0745o.f3589E;
                if (!c0745o.f3587C.get()) {
                    try {
                        C8114d c8114d = c0745o.f3596b;
                        C1148c c1148cM2844u = responseChunk2.m2844u();
                        AbstractC6405j.m14277e(c1148cM2844u, "getResponseChunk(...)");
                        ((InterfaceC13169a) c8114d.f34309b).mo14224B(c1148cM2844u, c0745o.f3595a, new C0731e(0, c0745o));
                    } catch (CancellationException e12) {
                        throw e12;
                    } catch (AbstractC8244c e13) {
                        AbstractC4012c.m11452d("GrpcStreamOrchestrator", "Failed to process response chunk: " + e13.getMessage(), null);
                        String message = e13.getMessage();
                        c0745o.m2278k(function2, message != null ? message : "", e13.f34775a);
                        atomicBoolean.set(true);
                        String message2 = e13.getMessage();
                        C0745o.m2268f(c0745o, message2 != null ? message2 : "Failed to process response chunk", 0, 4);
                    } catch (Exception e14) {
                        AbstractC4012c.m11452d("GrpcStreamOrchestrator", "Failed to process response chunk: " + e14.getMessage(), null);
                        c0745o.m2278k(function2, "Failed to process response chunk - " + e14.getMessage(), 800009);
                        atomicBoolean.set(true);
                        String message3 = e14.getMessage();
                        C0745o.m2268f(c0745o, message3 != null ? message3 : "Failed to process response chunk", 0, 4);
                    }
                    break;
                }
                return unit;
            case 2:
                C1172o responseChunk3 = (C1172o) obj;
                AbstractC6405j.m14278f(responseChunk3, "responseChunk");
                ConcurrentHashMap concurrentHashMap = c0745o.f3611q;
                AtomicBoolean atomicBoolean2 = c0745o.f3592H;
                String str = c0745o.f3597c;
                ConcurrentLinkedDeque concurrentLinkedDeque = c0745o.f3614t;
                C4061j c4061j2 = c0745o.f3607m;
                if (!c0745o.f3589E.get()) {
                    C5146b c5146bM2843s = responseChunk3.m2843s();
                    AbstractC4012c.m11453e("GrpcStreamOrchestrator", "onAttestationReceived: nodeId=" + AbstractC7329l.m15670D(c5146bM2843s.m12611v().m10584v(), "", new C12033a(2), 30) + ", bundleSize=" + c5146bM2843s.m12609s().size());
                    if (c5146bM2843s.m12609s().size() == 0) {
                        concurrentLinkedDeque.addLast(new Pair(AbstractC7329l.m15670D(c5146bM2843s.m12611v().m10584v(), "", new C12033a(2), 30), Boolean.TRUE));
                        c4061j2.mo11473c(unit);
                        AbstractC4012c.m11453e("GrpcStreamOrchestrator", "External invokeCallback during onAttestationReceived: Bundle is empty so deleted keys against node");
                    } else if (!AbstractC6405j.m14274b(c0745o.f3610p.get(c5146bM2843s.m12611v()), c5146bM2843s.m12610u())) {
                        try {
                            C13107k c13107k = AbstractC6180a.f27497a;
                            zM21888b = AbstractC12363dd.m21888b(str, AbstractC6180a.m13985b(c5146bM2843s.m12609s().m10584v()));
                        } catch (CancellationException e15) {
                            throw e15;
                        } catch (Exception e16) {
                            AbstractC6317a.m14176t("Failed to parse or verify attestation bundle: ", e16.getMessage(), "GrpcStreamOrchestrator", e16);
                            atomicBoolean2.set(true);
                            AbstractC3458i abstractC3458iM12611v = c5146bM2843s.m12611v();
                            AbstractC6405j.m14277e(abstractC3458iM12611v, "getNodeId(...)");
                            c0745o.m2275h(abstractC3458iM12611v, function2);
                            zM21888b = false;
                        }
                        if (zM21888b) {
                            AbstractC3458i abstractC3458i = (AbstractC3458i) concurrentHashMap.get(c5146bM2843s.m12611v());
                            String strM15670D = abstractC3458i != null ? AbstractC7329l.m15670D(abstractC3458i.m10584v(), "", new C12033a(2), 30) : null;
                            if (strM15670D != null) {
                                concurrentLinkedDeque.addLast(new Pair(strM15670D, Boolean.FALSE));
                            }
                            c4061j2.mo11473c(unit);
                            try {
                                Attestation attestationM13984a = AbstractC6180a.m13984a(c5146bM2843s, str);
                                C1154f c1154fM20101p = c0745o.f3595a.m20101p(attestationM13984a);
                                if (c1154fM20101p == null) {
                                    throw new C8245d("E2EE attachKeyHeader returned null", 800008, 0);
                                }
                                c0745o.f3612r.put(new Pair(c5146bM2843s.m12611v(), c5146bM2843s.m12610u()), attestationM13984a);
                                c0745o.f3609o.addFirst(c1154fM20101p);
                                concurrentHashMap.put(c5146bM2843s.m12611v(), c5146bM2843s.m12610u());
                                AbstractC3458i abstractC3458iM12611v2 = c5146bM2843s.m12611v();
                                AbstractC6405j.m14277e(abstractC3458iM12611v2, "getNodeId(...)");
                                AbstractC3458i abstractC3458iM12610u = c5146bM2843s.m12610u();
                                AbstractC6405j.m14277e(abstractC3458iM12610u, "getKeyId(...)");
                                c0745o.m2281o(abstractC3458iM12611v2, abstractC3458iM12610u);
                                c4061j2.mo11473c(unit);
                            } catch (CancellationException e17) {
                                throw e17;
                            } catch (Exception e18) {
                                c0745o.f3591G.set(true);
                                AbstractC4012c.m11452d("GrpcStreamOrchestrator", "Failed to attach key header: " + e18.getMessage(), e18);
                                AbstractC3458i abstractC3458iM12611v3 = c5146bM2843s.m12611v();
                                AbstractC6405j.m14277e(abstractC3458iM12611v3, "getNodeId(...)");
                                c0745o.m2275h(abstractC3458iM12611v3, function2);
                            }
                        } else {
                            atomicBoolean2.set(true);
                            AbstractC4012c.m11452d("GrpcStreamOrchestrator", "Failed to verify attestation bundle during onAttestationReceived", null);
                            AbstractC3458i abstractC3458iM12611v4 = c5146bM2843s.m12611v();
                            AbstractC6405j.m14277e(abstractC3458iM12611v4, "getNodeId(...)");
                            c0745o.m2275h(abstractC3458iM12611v4, function2);
                        }
                    }
                    break;
                }
                return unit;
            default:
                Throwable error = (Throwable) obj;
                AbstractC6405j.m14278f(error, "error");
                if (c0745o.f3618x.compareAndSet(false, true)) {
                    AbstractC0878d0.m2345C(c0745o.f3620z, null, null, new C0742l(c0745o, continuation, i13), 3);
                }
                AtomicBoolean atomicBoolean3 = c0745o.f3589E;
                if (!atomicBoolean3.get()) {
                    if (c0745o.f3587C.get()) {
                        AbstractC4012c.m11453e("GrpcStreamOrchestrator", "Stream terminated after client cancellation");
                        atomicBoolean3.set(true);
                    } else {
                        C8668t1 c8668t1M17836e = C8668t1.m17836e(error);
                        String message4 = error.getMessage();
                        if (message4 == null && (message4 = c8668t1M17836e.f36461b) == null) {
                            message4 = c8668t1M17836e.f36460a.name();
                        }
                        if ((c0745o.f3591G.get() || c0745o.f3592H.get()) && !c0745o.f3590F.get()) {
                            AbstractC6317a.m14177u("Crypto failure during attestation processing before stream error: ", message4, "GrpcStreamOrchestrator", null);
                            c0745o.m2277j(function2);
                        } else {
                            EnumC8665s1 enumC8665s1 = c8668t1M17836e.f36460a;
                            AbstractC6405j.m14277e(enumC8665s1, "getCode(...)");
                            switch (AbstractC0733f.f3535a[enumC8665s1.ordinal()]) {
                                case 5:
                                case 6:
                                case 7:
                                    i11 = 800200;
                                    break;
                                case 8:
                                    i11 = 800002;
                                    break;
                                case 9:
                                case 10:
                                    i11 = 800010;
                                    break;
                                case 11:
                                    i11 = 801000;
                                    break;
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                    i11 = 800004;
                                    break;
                                default:
                                    i11 = 800011;
                                    break;
                            }
                            AbstractC4012c.m11452d("GrpcStreamOrchestrator", "onErrorReceived: " + message4 + " status=" + c8668t1M17836e.f36460a + " mappedCode=" + i11, null);
                            c0745o.m2278k(function2, message4, i11);
                            atomicBoolean3.set(true);
                            c0745o.m2286t();
                            C0745o.m2268f(c0745o, message4, i11, 2);
                        }
                    }
                }
                return unit;
        }
    }
}
