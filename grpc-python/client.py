import grpc
import helloworld_pb2
import helloworld_pb2_grpc

def run():
    with grpc.insecure_channel('localhost:50051') as channel:
        stub = helloworld_pb2_grpc.GreeterStub(channel)
        name = input("Entrez votre nom : ")
        response = stub.SayHello(helloworld_pb2.HelloRequest(name=name))
        print("🟢 Réponse du serveur :", response.message)

if __name__ == '__main__':
    run()
