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
0f81a0: movsxd   rax, dword ptr [rdx]
0f81a3: mov      qword ptr [rcx], rax
0f81a6: mov      rax, rcx
0f81a9: ret      
0f81aa: int3     
0f81ab: int3     
0f81ac: int3     
0f81ad: int3     
0f81ae: int3     
0f81af: int3     
0f81b0: sub      rsp, 0x28
0f81b4: mov      rdx, rcx
0f81b7: lea      rcx, [rsp + 0x38]
0f81bc: call     0x1800f81d0
0f81c1: mov      rcx, rax
0f81c4: call     0x1800f90a0
0f81c9: add      rsp, 0x28
0f81cd: ret      
0f81ce: int3     
0f81cf: int3     
0f81d0: mov      qword ptr [rsp + 0x20], rbx
0f81d5: push     rdi
0f81d6: sub      rsp, 0x20
0f81da: mov      rbx, rcx
0f81dd: mov      qword ptr [rsp + 0x40], 0
0f81e6: lea      rcx, [rsp + 0x30]
0f81eb: mov      rdi, rdx
0f81ee: call     0x1800f6b60
0f81f3: mov      rax, qword ptr [rsp + 0x30]
0f81f8: lea      rdx, [rsp + 0x40]
0f81fd: mov      rcx, rdi
0f8200: mov      qword ptr [rbx], rax
0f8203: call     0x1800f8fe0
0f8208: test     al, al
0f820a: je       0x1800f8276
0f820c: mov      qword ptr [rsp + 0x38], rsi
0f8211: lea      rdx, [rsp + 0x30]
0f8216: movabs   rsi, 0x7fffffffffffffff
0f8220: lea      rcx, [rsp + 0x40]
0f8225: mov      r8, rdi
0f8228: mov      qword ptr [rsp + 0x30], rsi
0f822d: call     0x1800f8ff0
0f8232: mov      rdx, rax
0f8235: mov      rcx, rbx
0f8238: call     0x1800f9030
0f823d: test     al, al
0f823f: je       0x1800f826e
0f8241: mov      rdx, rdi
0f8244: lea      rcx, [rsp + 0x30]
0f8249: call     0x1800f9070
0f93f0: sub      rsp, 0x28
0f93f4: mov      rax, rdx
0f93f7: mov      rdx, rcx
0f93fa: mov      rcx, rax
0f93fd: call     0x1800f9030
0f9402: xor      al, 1
0f9404: add      rsp, 0x28
0f9408: ret      
0f9409: int3     
0f940a: int3     
0f940b: int3     
0f940c: int3     
0f940d: int3     
0f940e: int3     
0f940f: int3     
0f9410: sub      rsp, 0x28
0f9414: mov      r9, rdx
0f9417: mov      r10, rcx
0f941a: lea      rdx, [rsp + 0x30]
0f941f: mov      rcx, r8
0f9422: call     0x1800f79a0
0f9427: lea      rdx, [rsp + 0x48]
0f942c: mov      rcx, r9
0f942f: mov      r8, rax
0f9432: call     0x1800f79a0
0f9437: mov      rdx, rax
0f943a: mov      rcx, r10
0f943d: call     0x1800f9650
0f9442: mov      rax, r10
0f9445: add      rsp, 0x28
0f9449: ret      
0f944a: int3     
0f944b: int3     
0f944c: int3     
0f944d: int3     
0f944e: int3     
0f944f: int3     
0f9450: mov      qword ptr [rsp + 0x10], rbx
0f9455: push     rdi
0f9456: sub      rsp, 0x30
0f945a: movsd    xmm0, qword ptr [rip + 0xe63eae]
0f9462: mov      rdi, rcx
0f9465: movabs   rax, 0x311cdad160000
0f946f: movsd    qword ptr [rsp + 0x50], xmm0
0f9475: lea      rcx, [rsp + 0x20]
0f947a: mov      qword ptr [rsp + 0x58], rax
0f947f: mov      rbx, rdx
0f9482: call     0x1800f6b20
0f9487: lea      rdx, [rsp + 0x28]
0f948c: mov      rcx, rax
0f948f: call     0x1800f79a0
0f9494: mov      rdx, rax
0f9497: lea      rcx, [rsp + 0x40]