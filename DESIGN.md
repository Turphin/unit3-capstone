# Design explanation

**Why is this topic personal or humorous to you?**
- I am interested in the field of systems and network administration, so this is relevant to my interests

**What does each class represent and why does the primary class contain an object of the second class?**
- The network class represents a network (or a vlan/subnet on a network) and contains a router object, so traffic can be passed between networks via the router (the router class represents a router on the network)

**What defaults does your no-argument constructor use, and why?**
- The no-argument constructor creates a typical SoHo (small office/home office) network using a common subnet of 192.168.10.0/24, represented by a UniFi UDR7 router with 2.5GbE ports

**What is the purpose of your third constructor? Which arguments does it accept?**
- The partial constructor allows the user to easily define a subnet while keeping common defaults for more obscure settings

**How do you ensure the creation counter increases exactly once per object?**
- The counter is defined as a private static variable in the Network class, so it can only be changed by code in the class, and the counter is only called in constructors (`numNetworks ++;`) and in the `getNumNetworks()` method (`return Network.numNetworks;`) (nothing else can manipulate it)

**What does your tester demonstrate?**
- The tester creates three networks using all three constructors and calls and prints their methods, such as the `toString()` method