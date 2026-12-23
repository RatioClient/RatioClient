==== target 162570 func 162570-162caa
162570: mov      qword ptr [rsp + 0x18], rbx <== 
162575: push     rbp
162576: push     rsi
162577: push     rdi
162578: push     r12
16257a: push     r13
16257c: push     r14
16257e: push     r15
162580: lea      rbp, [rsp - 0x4e0]
162588: sub      rsp, 0x5e0
16258f: mov      rax, qword ptr [rip + 0xf01b2a]
162596: xor      rax, rsp
162599: mov      qword ptr [rbp + 0x4d0], rax
1625a0: mov      r13, rdx
1625a3: mov      r15, rcx
1625a6: lea      rcx, [rbp - 0x40]
1625aa: call     0x18023dfb0
1625af: nop      
1625b0: lea      rcx, [rbp - 0x80]
1625b4: call     0x18015c060
1625b9: nop      
1625ba: lea      rcx, [rsp + 0x60]
1625bf: call     0x18015c090
1625c4: nop      
1625c5: lea      rcx, [rbp + 0x210]
1625cc: call     0x18015a750
1625d1: nop      
1625d2: lea      rcx, [rbp + 0x180]
1625d9: call     0x180165f40
1625de: mov      rcx, rax
1625e1: call     0x1800f1860
1625e6: mov      rdx, rax
1625e9: mov      r8d, 1
1625ef: lea      rcx, [rbp - 0x40]
1625f3: call     0x18023f240
1625f8: test     al, al
1625fa: jne      0x18016269f
162600: lea      rax, [rbp + 0x180]
162607: mov      qword ptr [rsp + 0x30], rax
16260c: lea      rcx, [rbp + 0x1d0]
162613: call     0x180167590
162618: mov      rcx, rax
16261b: call     0x180109c90
162620: mov      rdx, rax
162623: lea      rcx, [rbp + 0x160]
16262a: call     0x1800f1da0
16262f: nop      
162630: call     0x1800f0090
162635: mov      rbx, rax
162638: call     0x1800f0090
16263d: lea      r9, [rbp - 0x40]
162641: lea      r8, [rbp + 0x160]
162648: lea      rdx, [rbp + 0x1a0]
16264f: call     0x180123520
162654: nop      
162655: lea      rdx, [rbp + 0x180]
16265c: mov      rcx, rax
16265f: call     0x180118b80
162664: nop      
162665: mov      byte ptr [rsp + 0x20], 1
16266a: mov      r9b, 1
16266d: mov      r8d, 0x10
162673: mov      rdx, rax
162676: mov      rcx, rbx
162679: call     0x1801228c0
16267e: nop      
16267f: lea      rcx, [rbp + 0x1a0]
162686: call     0x1800f0070
16268b: nop      
16268c: lea      rcx, [rbp + 0x160]
162693: call     0x1800f1d40
162698: xor      bl, bl
16269a: jmp      0x180162c52
16269f: lea      rcx, [rbp + 0x180]
1626a6: call     0x180165f00
1626ab: mov      rcx, rax
1626ae: call     0x1800f1860
1626b3: mov      rdx, rax
1626b6: mov      r8d, 0x12
1626bc: lea      rcx, [rbp - 0x40]
1626c0: call     0x18023f240
1626c5: test     al, al
1626c7: jne      0x18016276c
1626cd: lea      rax, [rbp + 0x180]
1626d4: mov      qword ptr [rsp + 0x30], rax
1626d9: lea      rcx, [rbp + 0x1d0]
1626e0: call     0x180167640
1626e5: mov      rcx, rax
1626e8: call     0x180109c90
1626ed: mov      rdx, rax
1626f0: lea      rcx, [rbp + 0x160]
1626f7: call     0x1800f1da0
1626fc: nop      
1626fd: call     0x1800f0090
162702: mov      rbx, rax
162705: call     0x1800f0090
16270a: lea      r9, [rbp - 0x40]
16270e: lea      r8, [rbp + 0x160]
162715: lea      rdx, [rbp + 0x1a0]
16271c: call     0x180123520
162721: nop      
162722: lea      rdx, [rbp + 0x180]
162729: mov      rcx, rax
16272c: call     0x180118b80
162731: nop      
162732: mov      byte ptr [rsp + 0x20], 1
162737: mov      r9b, 1
16273a: mov      r8d, 0x10
162740: mov      rdx, rax
162743: mov      rcx, rbx
162746: call     0x1801228c0
16274b: nop      
16274c: lea      rcx, [rbp + 0x1a0]
162753: call     0x1800f0070
162758: nop      
162759: lea      rcx, [rbp + 0x160]
162760: call     0x1800f1d40
162765: xor      bl, bl
162767: jmp      0x180162c52
16276c: lea      rcx, [rbp - 0x40]
162770: call     0x18023f5b0
162775: mov      rbx, rax
162778: test     rax, rax
16277b: jne      0x1801627c5
16277d: call     0x1800f0090
162782: mov      rbx, rax
162785: lea      rax, [rbp + 0x160]
16278c: mov      qword ptr [rsp + 0x30], rax
162791: lea      rdx, [rip + 0xdf90b0] ; STR '[GRPCClient::GetBLCSettings] nullptr'
162798: lea      rcx, [rbp + 0x160]
16279f: call     0x1800f1da0
1627a4: nop      
1627a5: mov      byte ptr [rsp + 0x20], 1
1627aa: mov      r9b, 1
1627ad: mov      r8d, 0x10
1627b3: mov      rdx, rax
1627b6: mov      rcx, rbx
1627b9: call     0x1801228c0
1627be: xor      bl, bl
1627c0: jmp      0x180162c52
1627c5: lea      rcx, [rbp + 0x40]
1627c9: call     0x180241480
1627ce: nop      
1627cf: lea      rdx, [rbp + 0x40]
1627d3: mov      rcx, r15
1627d6: call     0x18015e310
1627db: mov      rdx, rbx
1627de: lea      rcx, [rbp + 0x40]
1627e2: call     0x180241b20
1627e7: test     rax, rax
1627ea: jne      0x18016288f
1627f0: lea      rax, [rbp + 0x180]
1627f7: mov      qword ptr [rsp + 0x30], rax
1627fc: lea      rcx, [rbp + 0x1d0]
162803: call     0x1801676f0
162808: mov      rcx, rax
16280b: call     0x180109c90
162810: mov      rdx, rax
162813: lea      rcx, [rbp + 0x160]
16281a: call     0x1800f1da0
16281f: nop      
162820: call     0x1800f0090
162825: mov      rbx, rax
162828: call     0x1800f0090
16282d: lea      r9, [rbp + 0x40]
162831: lea      r8, [rbp + 0x160]
162838: lea      rdx, [rbp + 0x1a0]
16283f: call     0x180123520
162844: nop      
162845: lea      rdx, [rbp + 0x180]
16284c: mov      rcx, rax
16284f: call     0x180118b80
162854: nop      
162855: mov      byte ptr [rsp + 0x20], 1
16285a: mov      r9b, 1
16285d: mov      r8d, 0x10
162863: mov      rdx, rax
162866: mov      rcx, rbx
162869: call     0x1801228c0
16286e: nop      
16286f: lea      rcx, [rbp + 0x1a0]
162876: call     0x1800f0070
16287b: nop      
16287c: lea      rcx, [rbp + 0x160]
162883: call     0x1800f1d40
162888: xor      bl, bl
16288a: jmp      0x180162c48
16288f: mov      rdx, rax
162892: lea      rcx, [rbp - 0x80]
162896: call     0x18015c0c0
16289b: xor      r14d, r14d
16289e: mov      dword ptr [rsp + 0x38], 5
1628a6: nop      word ptr [rax + rax]
1628b0: lea      rcx, [rbp + 0x310]
1628b7: call     0x180468370
1628bc: nop      
1628bd: lea      rdx, [rsp + 0x38]
1628c2: lea      rcx, [rsp + 0x40]
1628c7: call     0x1800f81a0
1628cc: mov      rbx, rax
1628cf: lea      rcx, [rsp + 0x48]
1628d4: call     0x1800f6b20
1628d9: mov      r8, rbx
1628dc: mov      rdx, rax
1628df: lea      rcx, [rsp + 0x50]
1628e4: call     0x18015b790
1628e9: mov      rdx, rax
1628ec: lea      rcx, [rbp + 0x310]
1628f3: call     0x18015b7d0
1628f8: lea      rcx, [r15 + 0x58]
1628fc: call     0x1800f18b0
162901: lea      rcx, [rsp + 0x60]
162906: mov      qword ptr [rsp + 0x20], rcx
16290b: lea      r9, [rbp - 0x80]
16290f: lea      r8, [rbp + 0x310]
162916: lea      rdx, [rbp + 0x2c0]
16291d: mov      rcx, rax
162920: call     0x1801883d0
162925: nop      
162926: mov      rdx, rax
162929: lea      rcx, [rbp + 0x210]
162930: call     0x18015a820
162935: nop      
162936: lea      rcx, [rbp + 0x2c0]
16293d: call     0x18015a7f0
162942: lea      rcx, [rbp + 0x210]
162949: call     0x18011cb60
16294e: test     al, al
162950: jne      0x180162a58
162956: lea      rax, [rbp - 0x60]
16295a: mov      qword ptr [rsp + 0x58], rax
16295f: call     0x1800f0090
162964: mov      rsi, rax
162967: lea      rdx, [rbp + 0x1a0]
16296e: lea      rcx, [rbp + 0x210]
162975: call     0x18015a780
16297a: mov      rdi, rax
16297d: lea      rcx, [rbp + 0x160]
162984: call     0x18015b880
162989: mov      rcx, rax
16298c: call     0x1800f1860
162991: mov      rbx, rax
162994: lea      rcx, [rbp + 0x210]
16299b: call     0x1800f59b0
1629a0: mov      edx, eax
1629a2: lea      rcx, [rbp + 0x1d0]
1629a9: call     0x1800efda0
1629ae: nop      
1629af: mov      r8, rax
1629b2: lea      rdx, [rip + 0xdf8edf] ; STR 'GC|C::GBLCS] GRPC Failed: '
1629b9: lea      rcx, [rbp + 0x280]
1629c0: call     0x1800f31b0
1629c5: nop      
1629c6: mov      r8, rbx
1629c9: mov      rdx, rax
1629cc: lea      rcx, [rbp + 0x260]
1629d3: call     0x1800fac40
1629d8: nop      
1629d9: mov      r8, rdi
1629dc: mov      rdx, rax
1629df: lea      rcx, [rbp - 0x60]
1629e3: call     0x18010ed80
1629e8: nop      
1629e9: mov      byte ptr [rsp + 0x20], 1
1629ee: mov      r9b, 1
1629f1: mov      r8d, 2
1629f7: mov      rdx, rax
1629fa: mov      rcx, rsi
1629fd: call     0x1801228c0
162a02: nop      
162a03: lea      rcx, [rbp + 0x260]
162a0a: call     0x1800f1d40
162a0f: nop      
162a10: lea      rcx, [rbp + 0x280]
162a17: call     0x1800f1d40
162a1c: nop      
162a1d: lea      rcx, [rbp + 0x1d0]
162a24: call     0x1800f1d40
162a29: nop      
162a2a: lea      rcx, [rbp + 0x1a0]
162a31: call     0x1800f1d40
162a36: mov      dword ptr [rsp + 0x30], 0x3e8
162a3e: lea      rdx, [rsp + 0x30]
162a43: lea      rcx, [rbp + 0x180]
162a4a: call     0x1800f81a0
162a4f: mov      rcx, rax
162a52: call     0x1800f81b0
162a57: nop      
162a58: lea      rcx, [rbp + 0x310]
162a5f: call     0x180468620
162a64: lea      rcx, [rbp + 0x210]
162a6b: call     0x18011cb60
162a70: test     al, al
162a72: jne      0x180162a81
162a74: inc      r14d
162a77: cmp      r14d, 4
162a7b: jle      0x1801628b0
162a81: lea      rcx, [rbp + 0x210]
162a88: call     0x18011cb60
162a8d: test     al, al
162a8f: jne      0x180162a98
162a91: xor      bl, bl
162a93: jmp      0x180162c48
162a98: lea      rcx, [rbp + 0xd0]
162a9f: call     0x180241480
162aa4: nop      
162aa5: lea      rdx, [rbp + 0xd0]
162aac: mov      rcx, r15
162aaf: call     0x18015e420
162ab4: lea      rcx, [rsp + 0x60]
162ab9: call     0x18015a650
162abe: mov      rcx, rax
162ac1: call     0x1800f7ae0
162ac6: mov      rdx, rax
162ac9: lea      rcx, [rbp + 0xd0]
162ad0: call     0x180241a10
162ad5: mov      rdi, rax
162ad8: test     rax, rax
162adb: je       0x180162bf6
162ae1: call     0x1800f0090
162ae6: mov      rbx, rax
162ae9: lea      rax, [rbp + 0x1a0]
162af0: mov      qword ptr [rbp + 0x180], rax
162af7: mov      rdx, rdi
162afa: lea      rcx, [rbp + 0x1d0]
162b01: call     0x1800f1da0
162b06: nop      
162b07: mov      r8, rax
162b0a: lea      rdx, [rip + 0xdf8d5f] ; STR '[GRPCClient::GetBLCSettings] Recieved '
162b11: lea      rcx, [rbp + 0x1a0]
162b18: call     0x1800f31b0
162b1d: nop      
162b1e: mov      byte ptr [rsp + 0x20], 1
162b23: mov      r9b, 1
162b26: mov      r8d, 0x10
162b2c: mov      rdx, rax
162b2f: mov      rcx, rbx
162b32: call     0x1801228c0
162b37: nop      
162b38: lea      rcx, [rbp + 0x1d0]
162b3f: call     0x1800f1d40
162b44: mov      rdx, rdi
162b47: mov      rcx, r13
162b4a: call     0x18023ee90
162b4f: test     al, al
162b51: jne      0x180162bf2
162b57: lea      rax, [rbp + 0x1a0]
162b5e: mov      qword ptr [rbp + 0x180], rax
162b65: lea      rcx, [rbp + 0x280]
162b6c: call     0x1801677a0
162b71: mov      rcx, rax
162b74: call     0x180109c90
162b79: mov      rdx, rax
162b7c: lea      rcx, [rbp + 0x160]
162b83: call     0x1800f1da0
162b88: nop      
162b89: call     0x1800f0090
162b8e: mov      rbx, rax
162b91: call     0x1800f0090
162b96: mov      r9, r13
162b99: lea      r8, [rbp + 0x160]
162ba0: lea      rdx, [rbp + 0x1d0]
162ba7: call     0x180123520
162bac: nop      
162bad: lea      rdx, [rbp + 0x1a0]
162bb4: mov      rcx, rax
162bb7: call     0x180118b80
162bbc: nop      
162bbd: mov      byte ptr [rsp + 0x20], 1
162bc2: mov      r9b, 1
162bc5: mov      r8d, 0x10
162bcb: mov      rdx, rax
162bce: mov      rcx, rbx
162bd1: call     0x1801228c0
162bd6: nop      
162bd7: lea      rcx, [rbp + 0x1d0]
162bde: call     0x1800f0070
162be3: nop      
162be4: lea      rcx, [rbp + 0x160]
162beb: call     0x1800f1d40
162bf0: jmp      0x180162c39
162bf2: mov      bl, 1
162bf4: jmp      0x180162c3b
162bf6: call     0x1800f0090
162bfb: mov      rbx, rax
162bfe: lea      rax, [rbp + 0x1a0]
162c05: mov      qword ptr [rbp + 0x180], rax
162c0c: lea      rdx, [rip + 0xdf8ca5] ; STR '[GRPCClient::GetBLCSettings] nullptr 2'
162c13: lea      rcx, [rbp + 0x1a0]
162c1a: call     0x1800f1da0
162c1f: nop      
162c20: mov      byte ptr [rsp + 0x20], 1
162c25: mov      r9b, 1
162c28: mov      r8d, 0x10
162c2e: mov      rdx, rax
162c31: mov      rcx, rbx
162c34: call     0x1801228c0
162c39: xor      bl, bl
162c3b: lea      rcx, [rbp + 0xd0]
162c42: call     0x1802414c0
162c47: nop      
162c48: lea      rcx, [rbp + 0x40]
162c4c: call     0x1802414c0
162c51: nop      
162c52: lea      rcx, [rbp + 0x210]
162c59: call     0x18015a7f0
162c5e: nop      
162c5f: lea      rcx, [rsp + 0x60]
162c64: call     0x180184a70
162c69: nop      
162c6a: lea      rcx, [rbp - 0x80]
162c6e: call     0x180184970
162c73: nop      
162c74: lea      rcx, [rbp - 0x40]
162c78: call     0x18023dff0
162c7d: movzx    eax, bl
162c80: mov      rcx, qword ptr [rbp + 0x4d0]
162c87: xor      rcx, rsp
162c8a: call     0x1806e80e0
162c8f: mov      rbx, qword ptr [rsp + 0x630]
162c97: add      rsp, 0x5e0
162c9e: pop      r15
162ca0: pop      r14
162ca2: pop      r13
162ca4: pop      r12
162ca6: pop      rdi
162ca7: pop      rsi
162ca8: pop      rbp
162ca9: ret      
==== target 6ca004 func 6c9fc8-6ca03b
6c9fc8: push     rbx
6c9fca: sub      rsp, 0x40
6c9fce: mov      rax, qword ptr [rip + 0x99a0eb]
6c9fd5: xor      rax, rsp
6c9fd8: mov      qword ptr [rsp + 0x30], rax
6c9fdd: mov      rbx, rcx
6c9fe0: mov      edx, 1
6c9fe5: lea      rcx, [rsp + 0x20]
6c9fea: call     0x1806c7c98
6c9fef: lea      rdx, [rsp + 0x20]
6c9ff4: mov      rcx, rbx
6c9ff7: call     0x1806c7b94
6c9ffc: mov      ecx, eax
6c9ffe: call     qword ptr [rip + 0x3ef314] ; KERNEL32.dll!Sleep
6ca004: mov      edx, 1 <== 
6ca009: lea      rcx, [rsp + 0x20]
6ca00e: call     0x1806c7c98
6ca013: mov      rax, qword ptr [rsp + 0x20]
6ca018: cmp      rax, qword ptr [rbx]
6ca01b: jl       0x1806c9fef
6ca01d: jne      0x1806ca028
6ca01f: mov      eax, dword ptr [rbx + 8]
6ca022: cmp      dword ptr [rsp + 0x28], eax
6ca026: jl       0x1806c9fef
6ca028: mov      rcx, qword ptr [rsp + 0x30]
6ca02d: xor      rcx, rsp
6ca030: call     0x1806e80e0
6ca035: add      rsp, 0x40
6ca039: pop      rbx
6ca03a: ret      
==== target f90fc func f90a0-f912a
0f90a0: push     rbx
0f90a2: sub      rsp, 0x50
0f90a6: mov      rax, qword ptr [rip + 0xf6b013]
0f90ad: xor      rax, rsp
0f90b0: mov      qword ptr [rsp + 0x40], rax
0f90b5: mov      rbx, rcx
0f90b8: lea      rcx, [rsp + 0x20]
0f90bd: call     0x1800f6b60
0f90c2: lea      rdx, [rsp + 0x20]
0f90c7: mov      rcx, rbx
0f90ca: call     0x1800f93f0
0f90cf: test     al, al
0f90d1: jne      0x1800f9117
0f90d3: lea      r8, [rsp + 0x20]
0f90d8: mov      rdx, rbx
0f90db: lea      rcx, [rsp + 0x28]
0f90e0: call     0x1800f9410
0f90e5: mov      rdx, rax
0f90e8: lea      rcx, [rsp + 0x30]
0f90ed: call     0x1800f9450
0f90f2: lea      rcx, [rsp + 0x30]
0f90f7: call     0x1806c9fc8
0f90fc: lea      rcx, [rsp + 0x20] <== 
0f9101: call     0x1800f6b60
0f9106: lea      rdx, [rsp + 0x20]
0f910b: mov      rcx, rbx
0f910e: call     0x1800f93f0
0f9113: test     al, al
0f9115: je       0x1800f90d3
0f9117: mov      rcx, qword ptr [rsp + 0x40]
0f911c: xor      rcx, rsp
0f911f: call     0x1806e80e0
0f9124: add      rsp, 0x50
0f9128: pop      rbx
0f9129: ret      
==== target f81c9 func f81b0-f81ce
0f81b0: sub      rsp, 0x28
0f81b4: mov      rdx, rcx
0f81b7: lea      rcx, [rsp + 0x38]
0f81bc: call     0x1800f81d0
0f81c1: mov      rcx, rax
0f81c4: call     0x1800f90a0
0f81c9: add      rsp, 0x28 <== 
0f81cd: ret      
==== target 6e8ae7 func 6e8a58-6e8b89
6e8a58: mov      rax, rsp
6e8a5b: mov      qword ptr [rax + 0x20], rbx
6e8a5f: mov      qword ptr [rax + 0x18], r8
6e8a63: mov      dword ptr [rax + 0x10], edx
6e8a66: mov      qword ptr [rax + 8], rcx
6e8a6a: push     rsi
6e8a6b: push     rdi
6e8a6c: push     r14
6e8a6e: sub      rsp, 0x40
6e8a72: mov      rsi, r8
6e8a75: mov      edi, edx
6e8a77: mov      r14, rcx
6e8a7a: test     edx, edx
6e8a7c: jne      0x1806e8a8d
6e8a7e: cmp      dword ptr [rip + 0x9a2abc], edx
6e8a84: jg       0x1806e8a8d
6e8a86: xor      eax, eax
6e8a88: jmp      0x1806e8b7b
6e8a8d: lea      eax, [rdx - 1]
6e8a90: cmp      eax, 1
6e8a93: ja       0x1806e8ada
6e8a95: mov      rax, qword ptr [rip + 0x52ac5c]
6e8a9c: test     rax, rax
6e8a9f: jne      0x1806e8aab
6e8aa1: mov      dword ptr [rsp + 0x30], 1
6e8aa9: jmp      0x1806e8abf
6e8aab: call     qword ptr [rip + 0x3d0e5f]
6e8ab1: mov      ebx, eax
6e8ab3: mov      dword ptr [rsp + 0x30], eax
6e8ab7: test     eax, eax
6e8ab9: je       0x1806e8b71
6e8abf: mov      r8, rsi
6e8ac2: mov      edx, edi
6e8ac4: mov      rcx, r14
6e8ac7: call     0x1806e886c
6e8acc: mov      ebx, eax
6e8ace: mov      dword ptr [rsp + 0x30], eax
6e8ad2: test     eax, eax
6e8ad4: je       0x1806e8b71
6e8ada: mov      r8, rsi
6e8add: mov      edx, edi
6e8adf: mov      rcx, r14
6e8ae2: call     0x1800f7710
6e8ae7: mov      ebx, eax <== 
6e8ae9: mov      dword ptr [rsp + 0x30], eax
6e8aed: cmp      edi, 1
6e8af0: jne      0x1806e8b28
6e8af2: test     eax, eax
6e8af4: jne      0x1806e8b28
6e8af6: mov      r8, rsi
6e8af9: xor      edx, edx
6e8afb: mov      rcx, r14
6e8afe: call     0x1800f7710
6e8b03: test     rsi, rsi
6e8b06: setne    cl
6e8b09: call     0x1806e89d4
6e8b0e: mov      rax, qword ptr [rip + 0x52abe3]
6e8b15: test     rax, rax
6e8b18: je       0x1806e8b28
6e8b1a: mov      r8, rsi
6e8b1d: xor      edx, edx
6e8b1f: mov      rcx, r14
6e8b22: call     qword ptr [rip + 0x3d0de8]
6e8b28: test     edi, edi
6e8b2a: je       0x1806e8b31
6e8b2c: cmp      edi, 3
6e8b2f: jne      0x1806e8b71
6e8b31: mov      r8, rsi
6e8b34: mov      edx, edi
6e8b36: mov      rcx, r14
6e8b39: call     0x1806e886c
6e8b3e: mov      ebx, eax
6e8b40: mov      dword ptr [rsp + 0x30], eax
6e8b44: test     eax, eax
6e8b46: je       0x1806e8b71
6e8b48: mov      rax, qword ptr [rip + 0x52aba9]
6e8b4f: test     rax, rax
6e8b52: jne      0x1806e8b5d
6e8b54: lea      ebx, [rax + 1]
6e8b57: mov      dword ptr [rsp + 0x30], ebx
6e8b5b: jmp      0x1806e8b71
6e8b5d: mov      r8, rsi
6e8b60: mov      edx, edi
6e8b62: mov      rcx, r14
6e8b65: call     qword ptr [rip + 0x3d0da5]
6e8b6b: mov      ebx, eax
6e8b6d: mov      dword ptr [rsp + 0x30], eax
6e8b71: jmp      0x1806e8b79
6e8b73: xor      ebx, ebx
6e8b75: mov      dword ptr [rsp + 0x30], ebx
6e8b79: mov      eax, ebx
6e8b7b: mov      rbx, qword ptr [rsp + 0x78]
6e8b80: add      rsp, 0x40
6e8b84: pop      r14
6e8b86: pop      rdi
6e8b87: pop      rsi
6e8b88: ret      
==== target 6e8a58 func 6e8a58-6e8b89
6e8a58: mov      rax, rsp <== 
6e8a5b: mov      qword ptr [rax + 0x20], rbx
6e8a5f: mov      qword ptr [rax + 0x18], r8
6e8a63: mov      dword ptr [rax + 0x10], edx
6e8a66: mov      qword ptr [rax + 8], rcx
6e8a6a: push     rsi
6e8a6b: push     rdi
6e8a6c: push     r14
6e8a6e: sub      rsp, 0x40
6e8a72: mov      rsi, r8
6e8a75: mov      edi, edx
6e8a77: mov      r14, rcx
6e8a7a: test     edx, edx
6e8a7c: jne      0x1806e8a8d
6e8a7e: cmp      dword ptr [rip + 0x9a2abc], edx
6e8a84: jg       0x1806e8a8d
6e8a86: xor      eax, eax
6e8a88: jmp      0x1806e8b7b
6e8a8d: lea      eax, [rdx - 1]
6e8a90: cmp      eax, 1
6e8a93: ja       0x1806e8ada
6e8a95: mov      rax, qword ptr [rip + 0x52ac5c]
6e8a9c: test     rax, rax
6e8a9f: jne      0x1806e8aab
6e8aa1: mov      dword ptr [rsp + 0x30], 1
6e8aa9: jmp      0x1806e8abf
6e8aab: call     qword ptr [rip + 0x3d0e5f]
6e8ab1: mov      ebx, eax
6e8ab3: mov      dword ptr [rsp + 0x30], eax
6e8ab7: test     eax, eax
6e8ab9: je       0x1806e8b71
6e8abf: mov      r8, rsi
6e8ac2: mov      edx, edi
6e8ac4: mov      rcx, r14
6e8ac7: call     0x1806e886c
6e8acc: mov      ebx, eax
6e8ace: mov      dword ptr [rsp + 0x30], eax
6e8ad2: test     eax, eax
6e8ad4: je       0x1806e8b71
6e8ada: mov      r8, rsi
6e8add: mov      edx, edi
6e8adf: mov      rcx, r14
6e8ae2: call     0x1800f7710
6e8ae7: mov      ebx, eax
6e8ae9: mov      dword ptr [rsp + 0x30], eax
6e8aed: cmp      edi, 1
6e8af0: jne      0x1806e8b28
6e8af2: test     eax, eax
6e8af4: jne      0x1806e8b28
6e8af6: mov      r8, rsi
6e8af9: xor      edx, edx
6e8afb: mov      rcx, r14
6e8afe: call     0x1800f7710
6e8b03: test     rsi, rsi
6e8b06: setne    cl
6e8b09: call     0x1806e89d4
6e8b0e: mov      rax, qword ptr [rip + 0x52abe3]
6e8b15: test     rax, rax
6e8b18: je       0x1806e8b28
6e8b1a: mov      r8, rsi
6e8b1d: xor      edx, edx
6e8b1f: mov      rcx, r14
6e8b22: call     qword ptr [rip + 0x3d0de8]
6e8b28: test     edi, edi
6e8b2a: je       0x1806e8b31
6e8b2c: cmp      edi, 3
6e8b2f: jne      0x1806e8b71
6e8b31: mov      r8, rsi
6e8b34: mov      edx, edi
6e8b36: mov      rcx, r14
6e8b39: call     0x1806e886c
6e8b3e: mov      ebx, eax
6e8b40: mov      dword ptr [rsp + 0x30], eax
6e8b44: test     eax, eax
6e8b46: je       0x1806e8b71
6e8b48: mov      rax, qword ptr [rip + 0x52aba9]
6e8b4f: test     rax, rax
6e8b52: jne      0x1806e8b5d
6e8b54: lea      ebx, [rax + 1]
6e8b57: mov      dword ptr [rsp + 0x30], ebx
6e8b5b: jmp      0x1806e8b71
6e8b5d: mov      r8, rsi
6e8b60: mov      edx, edi
6e8b62: mov      rcx, r14
6e8b65: call     qword ptr [rip + 0x3d0da5]
6e8b6b: mov      ebx, eax
6e8b6d: mov      dword ptr [rsp + 0x30], eax
6e8b71: jmp      0x1806e8b79
6e8b73: xor      ebx, ebx
6e8b75: mov      dword ptr [rsp + 0x30], ebx
6e8b79: mov      eax, ebx
6e8b7b: mov      rbx, qword ptr [rsp + 0x78]
6e8b80: add      rsp, 0x40
6e8b84: pop      r14
6e8b86: pop      rdi
6e8b87: pop      rsi
6e8b88: ret      
==== target 6e8b8c func 6e8b8c-6e8bc9
6e8b8c: mov      qword ptr [rsp + 8], rbx <== 
6e8b91: mov      qword ptr [rsp + 0x10], rsi
6e8b96: push     rdi
6e8b97: sub      rsp, 0x20
6e8b9b: mov      rdi, r8
6e8b9e: mov      ebx, edx
6e8ba0: mov      rsi, rcx
6e8ba3: cmp      edx, 1
6e8ba6: jne      0x1806e8bad
6e8ba8: call     0x1806e9578
6e8bad: mov      r8, rdi
6e8bb0: mov      edx, ebx
6e8bb2: mov      rcx, rsi
6e8bb5: mov      rbx, qword ptr [rsp + 0x30]
6e8bba: mov      rsi, qword ptr [rsp + 0x38]
6e8bbf: add      rsp, 0x20
6e8bc3: pop      rdi
6e8bc4: jmp      0x1806e8a58