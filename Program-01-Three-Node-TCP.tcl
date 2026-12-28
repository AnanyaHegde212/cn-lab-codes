
# Create simulator
set ns [new Simulator]

# Open trace file
set tracefile [open out.tr w]
$ns trace-all $tracefile

# Open NAM file
set namfile [open out.nam w]
$ns namtrace-all $namfile

# Create three nodes
set n0 [$ns node]
set n1 [$ns node]
set n2 [$ns node]

# Function to create duplex links
proc create_link {ns node1 node2 bandwidth} {
    $ns duplex-link $node1 $node2 $bandwidth 10ms DropTail
    $ns queue-limit $node1 $node2 10
}

# Set bandwidth
set bw "1Mb"

# Create duplex links
create_link $ns $n0 $n1 $bw
create_link $ns $n1 $n2 $bw

# Set NAM link orientations
$ns duplex-link-op $n0 $n1 orient right
$ns duplex-link-op $n1 $n2 orient right

# Create UDP agent and attach to n0
set udp [new Agent/UDP]
$ns attach-agent $n0 $udp

# Create Null agent and attach to n2
set null [new Agent/Null]
$ns attach-agent $n2 $null

# Connect UDP source to Null sink
$ns connect $udp $null

# Create CBR traffic generator
set cbr [new Application/Traffic/CBR]

# Set packet size
$cbr set packetSize_ 500

# Set packet interval
$cbr set interval_ 0.005

# Attach CBR traffic to UDP agent
$cbr attach-agent $udp

# Start and stop traffic
$ns at 0.1 "$cbr start"
$ns at 4.9 "$cbr stop"

# Finish procedure
proc finish {} {
    global ns tracefile namfile

    # Flush trace information
    $ns flush-trace

    # Close trace files
    close $tracefile
    close $namfile

    # Count dropped packets
    set dropCount [exec grep "^d" out.tr | wc -l]

    # Display dropped packets
    puts "Packets Dropped: $dropCount"

    # Open NAM animation
    exec nam out.nam &

    exit 0
}

# Stop simulation after 5 seconds
$ns at 5.0 "finish"

# Run simulation
$ns run
