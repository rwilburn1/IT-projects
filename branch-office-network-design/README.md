# Branch Office Network Design: Fayetteville, NC

A complete network plan for a new 50-person branch office that has to work as a seamless extension of the company's headquarters in Albany and its Springfield office. The work was done in three milestones, ending in a final design report.

## Documents ([`docs/`](docs))
1. **Network Infrastructure Recommendations**: requirements, hardware and integration with the existing site-to-site VPN
2. **ISP, Configuration and Network Diagram**: comparison of local internet providers, configuration plan and network diagram
3. **Final Network Design Report**: the complete recommendation

Each document is available as Word and PDF.

## Design highlights
- **Addressing:** a private RFC 1918 block, 10.30.0.0/24, separate from the other sites so VPN routes never overlap
- **Topology:** compared star, extended-star and mesh designs, then chose a single-switch star split into four VLANs (data, voice, video/wireless, print/management) over 802.1Q, with QoS for voice and video
- **Connectivity:** symmetrical fiber internet (MetroNet) with a fallback provider, plus an IPsec VPN tunnel to headquarters
- **Operations:** a troubleshooting method, SNMP monitoring, a patch-management cycle and an asset inventory plan

## Skills demonstrated
The OSI model, IP address planning, LAN topology design, VLANs and QoS, site-to-site VPNs, ISP evaluation, network monitoring and IT operations planning.

---
Completed for IT 212 at Southern New Hampshire University.
