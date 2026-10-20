# Cisco Packet Tracer Network Projects

Network design, configuration and troubleshooting projects built and tested in Cisco Packet Tracer. Each folder has the working `.pkt` file and a written report (Word and PDF) with addressing tables, screenshots and ping-test evidence.

## Projects
### [Project 1: VLAN segmentation for a DMV office](project-1-vlan-segmentation)
Added free guest Wi-Fi and two security cameras to an office network without exposing office workstations.
- Created VLAN 70 (Guest) and VLAN 80 (Video) next to the existing Data and Voice VLANs
- Configured a wireless router as an open guest access point with its own DHCP, and gave the cameras static addresses
- Segmented traffic at Layer 2 (access ports, no trunking or inter-VLAN routing) and at Layer 3 (a separate /24 per VLAN)
- Proved the isolation with ping tests

### [Project 2: Merging an acquired company's network](project-2-network-merger)
Joined a five-person acquired office whose hardware couldn't yet be trusted.
- Merged two subnets into one Class C network, with DHCP from a central server through an IP helper address
- Kept the acquired network on its own routed segment over a serial /30 link
- Used static routing instead of RIP so an untrusted router can't advertise false routes
- Configured NAT to hide the acquired network's internal addresses from the core server

## Labs
| Lab | Topics |
|---|---|
| [Network modification](labs/network-modification) | Adding devices and a new subnet, addressing tables, verifying connectivity |
| [IPv4 subnetting](labs/subnetting) | Network, broadcast and usable-host ranges for many prefix lengths |
| [DHCP, DNS, RIP and NAT reconfiguration](labs/dhcp-dns-rip-nat-reconfiguration) | Readdressing networks, a DHCP/DNS server, updating RIP and NAT on a router |

## Skills demonstrated
VLANs, IPv4 addressing and subnetting, DHCP, DNS, static and RIP routing, NAT, network segmentation for security, and Cisco Packet Tracer.

To open the `.pkt` files you need [Cisco Packet Tracer](https://www.netacad.com/cisco-packet-tracer) (free with a Cisco Networking Academy account).

---
Completed for CYB 210: Computer Networking at Southern New Hampshire University.
