package io.grpc.examples.helloworld;

import io.grpc.stub.StreamObserver;

public class GreeterImpl extends GreeterGrpc.GreeterImplBase {

    private String translateHello(String name, String lang, int index) {
        String base;
        switch (lang == null ? "en" : lang.toLowerCase()) {
            case "fr": base = "Bonjour"; break;
            case "ar": base = "مرحبا"; break;
            default:   base = "Hello"; break;
        }
        if (index >= 0) {
            return base + " " + name + " [" + index + "]";
        } else {
            return base + " " + name;
        }
    }

    @Override
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
        System.out.println("Received unary request: " + req.getName() + " lang=" + req.getLang());
        String message = translateHello(req.getName(), req.getLang(), -1);
        HelloReply reply = HelloReply.newBuilder().setMessage(message).build();
        responseObserver.onNext(reply);
        responseObserver.onCompleted();
    }

    @Override
    public void lotsOfReplies(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
        System.out.println("Received streaming request for " + req.getName());
        for (int i = 0; i < 5; i++) {
            String msg = translateHello(req.getName(), req.getLang(), i);
            HelloReply reply = HelloReply.newBuilder().setMessage(msg).build();
            responseObserver.onNext(reply);
            try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        }
        responseObserver.onCompleted();
        System.out.println("Streaming finished.");
    }
}
