# Program 1 - Three-node point-to-point network with duplex links (UDP)
# This is the second Program 1 version included in the uploaded lab PDF.

set ns [new Simulator]

# Open a file for writing trace
set tracefile [open out.tr w]
$ns trace-all $tracefile

# Create three nodes
set n0 [$ns node]
set n1 [$ns node]
set n2 [$ns node]

# Function to create duplex link
proc create_link {ns node1 node2 bandwidth} {
    $ns duplex-link $node1 $node2 $bandwidth 10ms DropTail
    $ns queue-limit $node1 $node2 10
}

# Change this value for different bandwidth experiments: 0.5Mb, 1Mb, 5Mb
set bw "1Mb"

# Create links
create_link $ns $n0 $n1 $bw
create_link $ns $n1 $n2 $bw

# Create UDP agent and attach it to n0
set udp [new Agent/UDP]
$ns attach-agent $n0 $udp

# Create Null agent and attach it to n2
set null [new Agent/Null]
$ns attach-agent $n2 $null

# Connect UDP source to Null sink
$ns connect $udp $null

# Create CBR traffic generator
set cbr [new Application/Traffic/CBR]
$cbr set packetSize_ 500
$cbr set interval_ 0.005
$cbr attach-agent $udp

# Start and stop traffic
$ns at 0.1 "$cbr start"
$ns at 4.9 "$cbr stop"
$ns at 5.0 "finish"

# Finish procedure
proc finish {} {
    global ns tracefile
    $ns flush-trace
    close $tracefile

    # Count dropped packets (requires grep on the system)
    set dropCount [exec sh -c {grep -c "^d" out.tr || true}]
    puts "Packets Dropped: $dropCount"
    exit 0
}

# Run simulation
$ns run
