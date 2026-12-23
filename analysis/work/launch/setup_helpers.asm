==== target 15e550 func 15e420-15e529
15e420: push     rbx
15e422: sub      rsp, 0x90
15e429: mov      rax, qword ptr [rip + 0xf05c90]
15e430: xor      rax, rsp
15e433: mov      qword ptr [rsp + 0x80], rax
15e43b: lea      rcx, [rsp + 0x20]
15e440: mov      rbx, rdx
15e443: call     0x1801317b0
15e448: mov      rcx, rax
15e44b: call     0x1800f1860
15e450: mov      rdx, rax
15e453: mov      rcx, rbx
15e456: call     0x180241df0
15e45b: lea      rcx, [rsp + 0x20]
15e460: call     0x1801317f0
15e465: mov      rcx, rax
15e468: call     0x1800f1860
15e46d: mov      rdx, rax
15e470: mov      rcx, rbx
15e473: call     0x180241d40
15e478: mov      edx, 0x100
15e47d: mov      rcx, rbx
15e480: call     0x180242000
15e485: xor      edx, edx
15e487: mov      rcx, rbx
15e48a: call     0x1802420c0
15e48f: lea      rcx, [rsp + 0x20]
15e494: call     0x180131830
15e499: mov      rcx, rax
15e49c: call     0x1800f1860
15e4a1: mov      rdx, rax
15e4a4: mov      rcx, rbx
15e4a7: call     0x180241ea0
15e4ac: lea      rcx, [rsp + 0x20]
15e4b1: call     0x18010e8a0
15e4b6: mov      rcx, rax
15e4b9: call     0x1800f1860
15e4be: lea      rcx, [rsp + 0x30]
15e4c3: mov      r8, rax
15e4c6: call     0x180165ab0
15e4cb: mov      rcx, rax
15e4ce: call     0x18010e0e0
15e4d3: mov      rdx, rax
15e4d6: mov      rcx, rbx
15e4d9: call     0x180241830
15e4de: lea      rcx, [rsp + 0x20]
15e4e3: call     0x18010e8a0
15e4e8: mov      rcx, rax
15e4eb: call     0x1800f1860
15e4f0: lea      rcx, [rsp + 0x30]
15e4f5: mov      r8, rax
15e4f8: call     0x180165b80
15e4fd: mov      rcx, rax
15e500: call     0x1800f19f0
15e505: mov      rdx, rax
15e508: mov      rcx, rbx
15e50b: call     0x180241720
15e510: mov      rcx, qword ptr [rsp + 0x80]
15e518: xor      rcx, rsp
15e51b: call     0x1806e80e0
15e520: add      rsp, 0x90
15e527: pop      rbx
15e528: ret      
==== target 165c00 func 165c00-165c2f
165c00: push     rbx
165c02: sub      rsp, 0x20
165c06: mov      rbx, rcx
165c09: mov      rcx, rdx
165c0c: call     0x1800efee0
165c11: cmp      rbx, rax
165c14: je       0x180165c26
165c16: call     0x1800f4750
165c1b: mov      rdx, rax
165c1e: mov      rcx, rbx
165c21: call     0x1801683e0
165c26: mov      rax, rbx
165c29: add      rsp, 0x20
165c2d: pop      rbx
165c2e: ret      
==== target 165f40 func 165f40-165f74
165f40: sub      rsp, 0x28
165f44: mov      rdx, rcx
165f47: movabs   rcx, 0x82afa847bb338f6
165f51: call     0x1800efe40
165f56: movabs   rcx, 0x76b5f43c19e82afe
165f60: mov      qword ptr [rdx], rax
165f63: call     0x1800efe40
165f68: mov      qword ptr [rdx + 8], rax
165f6c: mov      rax, rdx
165f6f: add      rsp, 0x28
165f73: ret      
==== target 167590 func 167590-167636
167590: sub      rsp, 0x28
167594: mov      rdx, rcx
167597: movabs   rcx, 0x6146cba24f8f1ade
1675a1: call     0x1800efe40
1675a6: movabs   rcx, 0x2d0b306239c449b
1675b0: mov      qword ptr [rdx], rax
1675b3: call     0x1800efe40
1675b8: movabs   rcx, 0xdd85227a89139a25
1675c2: mov      qword ptr [rdx + 8], rax
1675c6: call     0x1800efe40
1675cb: movabs   rcx, 0xf11528826f170c9e
1675d5: mov      qword ptr [rdx + 0x10], rax
1675d9: call     0x1800efe40
1675de: movabs   rcx, 0x47aab78994229a85
1675e8: mov      qword ptr [rdx + 0x18], rax
1675ec: call     0x1800efe40
1675f1: movabs   rcx, 0x28038a4df74c3627
1675fb: mov      qword ptr [rdx + 0x20], rax
1675ff: call     0x1800efe40
167604: movabs   rcx, 0xbbeb7bcb24c83fb9
16760e: mov      qword ptr [rdx + 0x28], rax
167612: call     0x1800efe40
167617: movabs   rcx, 0x2d0f2b2ebb317634
167621: mov      qword ptr [rdx + 0x30], rax
167625: call     0x1800efe40
16762a: mov      qword ptr [rdx + 0x38], rax
16762e: mov      rax, rdx
167631: add      rsp, 0x28
167635: ret      
==== target 23f240 func 23f240-23f302
23f240: mov      qword ptr [rsp + 0x20], rbx
23f245: push     rbp
23f246: push     rsi
23f247: push     rdi
23f248: sub      rsp, 0x1a0
23f24f: mov      rax, qword ptr [rip + 0xe24e6a]
23f256: xor      rax, rsp
23f259: mov      qword ptr [rsp + 0x190], rax
23f261: mov      ebp, r8d
23f264: mov      rsi, rdx
23f267: mov      rbx, rcx
23f26a: mov      rdi, qword ptr [rcx + 0x10]
23f26e: test     rdi, rdi
23f271: je       0x18023f2dd
23f273: cmp      dword ptr [rdi + 0x380], 0x991144aa
23f27d: jne      0x18023f2dd
23f27f: mov      byte ptr [rdi + 0x384], 0
23f286: xor      edx, edx
23f288: mov      r8d, 0x170
23f28e: lea      rcx, [rsp + 0x20]
23f293: call     0x1806eb070
23f298: lea      rcx, [rsp + 0x20]
23f29d: call     0x18025afb0
23f2a2: nop      
23f2a3: movzx    r8d, byte ptr [rbx + 0x20]
23f2a8: mov      rdx, rsi
23f2ab: lea      rcx, [rsp + 0x20]
23f2b0: call     0x180260670
23f2b5: mov      r8d, ebp
23f2b8: lea      rdx, [rsp + 0x20]
23f2bd: mov      rcx, rdi
23f2c0: call     0x18028a310
23f2c5: movzx    ebx, al
23f2c8: mov      byte ptr [rdi + 0x384], al
23f2ce: lea      rcx, [rsp + 0x20]
23f2d3: call     0x18025b010
23f2d8: movzx    eax, bl
23f2db: jmp      0x18023f2df
23f2dd: xor      al, al
23f2df: mov      rcx, qword ptr [rsp + 0x190]
23f2e7: xor      rcx, rsp
23f2ea: call     0x1806e80e0
23f2ef: mov      rbx, qword ptr [rsp + 0x1d8]
23f2f7: add      rsp, 0x1a0
23f2fe: pop      rdi
23f2ff: pop      rsi
23f300: pop      rbp
23f301: ret      
==== target 23f5b0 func 23f5b0-23f645
23f5b0: mov      qword ptr [rsp + 8], rbx
23f5b5: mov      qword ptr [rsp + 0x10], rsi
23f5ba: push     rdi
23f5bb: sub      rsp, 0x20
23f5bf: mov      rdi, rcx
23f5c2: call     0x18023fbb0
23f5c7: movsxd   rdx, eax
23f5ca: mov      rcx, qword ptr [rdi + rdx*8 + 0x28]
23f5cf: lea      rsi, [rdi + rdx*8]
23f5d3: test     rcx, rcx
23f5d6: je       0x18023f633
23f5d8: call     0x18023d5d0
23f5dd: mov      rbx, qword ptr [rdi + 0x10]
23f5e1: mov      rdx, qword ptr [rsi + 0x28]
23f5e5: test     rbx, rbx
23f5e8: je       0x18023f633
23f5ea: cmp      dword ptr [rbx + 0x380], 0x991144aa
23f5f4: jne      0x18023f633
23f5f6: mov      byte ptr [rbx + 0x384], 0
23f5fd: mov      rdx, qword ptr [rdx + 0x10]
23f601: test     rdx, rdx
23f604: je       0x18023f633
23f606: mov      rcx, rbx
23f609: call     0x180289590
23f60e: mov      byte ptr [rbx + 0x384], al
23f614: test     al, al
23f616: je       0x18023f633
23f618: mov      rdx, qword ptr [rsi + 0x28]
23f61c: mov      rcx, rdi
23f61f: mov      rbx, qword ptr [rsp + 0x30]
23f624: mov      rsi, qword ptr [rsp + 0x38]
23f629: add      rsp, 0x20
23f62d: pop      rdi
23f62e: jmp      0x18023fc70
23f633: mov      rbx, qword ptr [rsp + 0x30]
23f638: xor      eax, eax
23f63a: mov      rsi, qword ptr [rsp + 0x38]
23f63f: add      rsp, 0x20
23f643: pop      rdi
23f644: ret      
==== target 23ee90 func 23ee90-23ef51
23ee90: mov      qword ptr [rsp + 0x18], rbx
23ee95: mov      qword ptr [rsp + 0x20], rsi
23ee9a: push     rdi
23ee9b: sub      rsp, 0x1a0
23eea2: mov      rax, qword ptr [rip + 0xe25217]
23eea9: xor      rax, rsp
23eeac: mov      qword ptr [rsp + 0x190], rax
23eeb4: mov      rsi, rdx
23eeb7: mov      rbx, rcx
23eeba: mov      rdi, qword ptr [rcx + 0x10]
23eebe: test     rdi, rdi
23eec1: je       0x18023ef2a
23eec3: cmp      dword ptr [rdi + 0x380], 0x991144aa
23eecd: jne      0x18023ef2a
23eecf: mov      byte ptr [rdi + 0x384], 0
23eed6: xor      edx, edx
23eed8: mov      r8d, 0x170
23eede: lea      rcx, [rsp + 0x20]
23eee3: call     0x1806eb070
23eee8: lea      rcx, [rsp + 0x20]
23eeed: call     0x18025afb0
23eef2: nop      
23eef3: movzx    r8d, byte ptr [rbx + 0x20]
23eef8: mov      rdx, rsi
23eefb: lea      rcx, [rsp + 0x20]
23ef00: call     0x180260670
23ef05: lea      rdx, [rsp + 0x20]
23ef0a: mov      rcx, rdi
23ef0d: call     0x180289ad0
23ef12: movzx    ebx, al
23ef15: mov      byte ptr [rdi + 0x384], al
23ef1b: lea      rcx, [rsp + 0x20]
23ef20: call     0x18025b010
23ef25: movzx    eax, bl
23ef28: jmp      0x18023ef2c
23ef2a: xor      al, al
23ef2c: mov      rcx, qword ptr [rsp + 0x190]
23ef34: xor      rcx, rsp
23ef37: call     0x1806e80e0
23ef3c: lea      r11, [rsp + 0x1a0]
23ef44: mov      rbx, qword ptr [r11 + 0x20]
23ef48: mov      rsi, qword ptr [r11 + 0x28]
23ef4c: mov      rsp, r11
23ef4f: pop      rdi
23ef50: ret      