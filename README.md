# BCS502 – Computer Networks Laboratory Programs

This repository contains individual source files from the BCS502 Computer Networks Lab record.

## Java programs

- `SlidingWindowProtocol.java` – Sliding Window Protocol
- `ShortestPathRouting.java` – Bellman-Ford and path-vector routing
- `FileServer.java` and `FileClient.java` – TCP file transfer client/server
- `UDPServer.java` and `UDPClient.java` – UDP message client/server
- `SimpleRSA.java` – RSA encryption and decryption demonstration
- `LeakyBucket.java` – Leaky Bucket congestion control
- `CRC_CCITT.java` – CRC-CCITT (16-bit)

Compile an individual Java program with `javac FileName.java`, then run it with `java ClassName`.
For client/server programs, run the server and client in separate terminals as described in the lab record.

## NS-2 Tcl programs

- `Program-01-Three-Node-TCP.tcl` – Three-node point-to-point TCP network
- `Program-01-Three-Node-UDP.tcl` – Three-node point-to-point UDP network
- `Program-02-Six-Node-Ping.tcl` – Six-node ping/traffic simulation

Run Tcl simulations in an NS-2 environment using `ns FileName.tcl`.

The original lab PDF is retained separately in the repository as `labb.pdf`.
