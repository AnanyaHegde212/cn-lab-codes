
# Create simulator
set ns [new Simulator]

# Set colors
$ns color 1 Blue
$ns color 2 Red

# Open trace files
set ntrace [open lab11.tr w]
$ns trace-all $ntrace

set namfile [open lab11.nam w]
$ns namtrace-all $namfile

# Create six nodes
for {set i 0} {$i < 6} {incr i} {
    set n($i) [$ns node]
}

# Connect six nodes using duplex links
for {set j 0} {$j < 5} {incr j} {
    $ns duplex-link $n($j) $n([expr {$j+1}]) 0.1Mb 10ms DropTail
    $ns duplex-link-op $n($j) $n([expr {$j+1}]) orient right
}

# Define ping receive function
Agent/Ping instproc recv {from rtt} {
    $self instvar node_
    puts "node [$node_ id] received ping answer from $from with round trip time $rtt ms"
}

# Create ping agents
set p0 [new Agent/Ping]
$p0 set class_ 1
$ns attach-agent $n(0) $p0

set p1 [new Agent/Ping]
$p1 set class_ 1
$ns attach-agent $n(5) $p1

# Connect ping agents in both directions
$ns connect $p0 $p1
$ns connect $p1 $p0

# Set queue size
$ns queue-limit $n(2) $n(3) 2

# Show queue position in NAM
$ns duplex-link-op $n(2) $n(3) queuePos 0.5

# Create TCP agents
set tcp0 [new Agent/TCP]
$tcp0 set class_ 2
$ns attach-agent $n(2) $tcp0

set sink0 [new Agent/TCPSink]
$ns attach-agent $n(4) $sink0

# Connect TCP source to sink
$ns connect $tcp0 $sink0

# Create CBR traffic
set cbr0 [new Application/Traffic/CBR]
$cbr0 set packetSize_ 500
$cbr0 set rate_ 1Mb
$cbr0 attach-agent $tcp0

# Schedule events
$ns at 0.2 "$p0 send"
$ns at 0.4 "$p1 send"
$ns at 0.4 "$cbr0 start"
$ns at 0.8 "$p0 send"
$ns at 1.0 "$p1 send"
$ns at 1.2 "$cbr0 stop"
$ns at 1.4 "$p0 send"
$ns at 1.6 "$p1 send"

# Finish procedure
proc Finish {} {
    global ns ntrace namfile

    # Flush trace information
    $ns flush-trace

    # Close trace files
    close $ntrace
    close $namfile

    # Count dropped ping packets
    set drops [exec sh -c {grep "^d" lab11.tr | grep -c "ping" || true}]

    # Display dropped packets
    puts "The number of ping packets dropped are $drops"

    # Open NAM animation
    exec nam lab11.nam &

    exit 0
}

# Stop simulation
$ns at 1.8 "Finish"

# Run simulation
$ns run
