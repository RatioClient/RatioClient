=== 6000
006000: adc      byte ptr [rdx], al
006002: add      bl, ch
=== 51a0
0051a0: lea      eax, [rdx + 8]
0051a3: call     0x14000b3d0
0051a8: lea      rcx, [rsp + 0x38]
0051ad: mov      dword ptr [rsp + 0x38], 8
0051b5: call     qword ptr [rip + 0x18e6d] ; COMCTL32.dll!InitCommonControlsEx
0051bb: mov      byte ptr [rip + 0x23923], bl
0051c1: call     0x140004440
0051c6: add      rsp, 0x20
0051ca: pop      rbx
0051cb: ret      
0051cc: mov      qword ptr [rsp + 8], rbx
0051d1: mov      qword ptr [rsp + 0x10], rbp
0051d6: mov      qword ptr [rsp + 0x18], rsi
0051db: push     rdi
0051dc: sub      rsp, 0x40
0051e0: mov      rbx, r9
0051e3: mov      edi, r8d
0051e6: mov      rsi, rdx
0051e9: mov      rbp, rcx
0051ec: call     0x1400020ac
0051f1: mov      rax, qword ptr [rsp + 0x78]
0051f6: mov      r11d, dword ptr [rsp + 0x80]
0051fe: mov      r9, rbx
005201: mov      r8d, edi
005204: mov      dword ptr [rsp + 0x30], r11d
005209: mov      qword ptr [rsp + 0x28], rax
00520e: mov      eax, dword ptr [rsp + 0x70]
005212: mov      rdx, rsi
005215: mov      rcx, rbp
005218: mov      dword ptr [rsp + 0x20], eax
00521c: call     0x140003b3c
005221: mov      rbx, qword ptr [rsp + 0x50]
005226: mov      rbp, qword ptr [rsp + 0x58]
00522b: mov      rsi, qword ptr [rsp + 0x60]
005230: add      rsp, 0x40
005234: pop      rdi
005235: ret      
005236: int3     
005237: int3     
005238: ret      0
00523b: int3     
00523c: xor      al, al
00523e: ret      
00523f: int3     
005240: mov      qword ptr [rsp + 8], rbx
005245: mov      qword ptr [rsp + 0x10], rbp
00524a: mov      qword ptr [rsp + 0x18], rsi
00524f: push     rdi
005250: push     r12
005252: push     r13
005254: push     r14
005256: push     r15
005258: sub      rsp, 0x20
00525c: xor      ebx, ebx
00525e: mov      r13, r8
005261: mov      rdi, rcx
005264: movsxd   rsi, edx
005267: mov      r12d, ebx
00526a: test     edx, edx
00526c: jle      0x1400052bd
00526e: mov      r14d, ebx
005271: lea      r15d, [rbx + 1]
005275: mov      rbp, qword ptr [rdi]
005278: cmp      byte ptr [rbp], 0x2d
00527c: jne      0x140005284
=== 3f00
003f00: mov      rdx, r13
003f03: call     0x140001988
003f08: test     al, al
003f0a: jne      0x140003f35
003f0c: mov      eax, 1
003f11: jmp      0x140003fca
003f16: lea      rcx, [rip + 0x1a95b]
003f1d: call     0x14000a878
003f22: lea      rcx, [rip + 0x1b5cf]
003f29: test     rax, rax
003f2c: cmovne   rcx, rax
003f30: call     0x140001598
003f35: lea      rax, [rsp + 0x60]
003f3a: lea      r9, [rsp + 0x58]
003f3f: lea      r8, [rsp + 0x50]
003f44: lea      rdx, [rsp + 0x48]
003f49: lea      rcx, [rsp + 0x40]
003f4e: mov      qword ptr [rsp + 0x20], rax
003f53: call     0x140003010
003f58: test     al, al
003f5a: jne      0x140003f62
003f5c: mov      eax, dword ptr [rsp + 0x60]
003f60: jmp      0x140003fca
003f62: mov      edi, dword ptr [rsp + 0x50]
003f66: mov      rbx, qword ptr [rsp + 0x58]
003f6b: cmp      edi, 2
003f6e: jne      0x140003f78
003f70: mov      rcx, rbx
003f73: call     0x140001598
003f78: mov      r8, qword ptr [rsp + 0x48]
003f7d: mov      edx, dword ptr [rsp + 0x40]
003f81: mov      rcx, rbx
003f84: call     0x140001b3c
003f89: lea      rcx, [rip + 0x1a910]
003f90: xor      edx, edx
003f92: call     0x140001428
003f97: call     0x140005238
003f9c: mov      r11d, dword ptr [rsp + 0x60]
003fa1: mov      r9, qword ptr [rsp + 0x48]
003fa6: mov      r8d, dword ptr [rsp + 0x40]
003fab: mov      rdx, qword ptr [rip + 0x24ae6]
003fb2: mov      dword ptr [rsp + 0x30], r11d
003fb7: lea      rcx, [rsp + 0x68]
003fbc: mov      qword ptr [rsp + 0x28], rbx
003fc1: mov      dword ptr [rsp + 0x20], edi
003fc5: call     0x1400051cc
003fca: mov      rcx, qword ptr [rbp + 0x2b0]
003fd1: xor      rcx, rsp
003fd4: call     0x14000b6c0
003fd9: add      rsp, 0x3c8
003fe0: pop      r13
003fe2: pop      r12
003fe4: pop      rdi
003fe5: pop      rsi
003fe6: pop      rbx
003fe7: pop      rbp
003fe8: ret      
003fe9: int3     
003fea: int3     
003feb: int3     
003fec: mov      qword ptr [rsp + 0x20], rbx
003ff1: mov      qword ptr [rsp + 0x18], r8
003ff6: push     rbp
003ff7: push     rsi
003ff8: push     rdi
003ff9: push     r12
003ffb: push     r13
003ffd: push     r14
003fff: push     r15
004001: sub      rsp, 0x20
004005: mov      r15, rcx
004008: xor      ecx, ecx
00400a: mov      rsi, rdx
00400d: mov      bl, cl
00400f: mov      byte ptr [rsp + 0x60], cl
004013: mov      r13d, ecx
004016: mov      edi, ecx
004018: movzx    r12d, cx
00401c: mov      r14b, cl
00401f: mov      byte ptr [r8], cl
004022: xor      ecx, ecx
004024: xor      r8d, r8d
004027: mov      rdx, r15
00402a: call     qword ptr [rip + 0x1a310] ; USER32.dll!CharNextExA
004030: mov      rcx, rax
004033: sub      ecx, r15d
004036: mov      qword ptr [rsp + 0x68], rcx
00403b: je       0x140004288
004041: mov      edx, 1
004046: cmp      ecx, edx
004048: jne      0x140004050
00404a: movzx    ebp, byte ptr [r15]
00404e: jmp      0x140004054
=== 3b00
003b00: shr      al, 1
003b02: or       ch, byte ptr [rax + rax]
003b06: mov      eax, ebp
003b08: mov      rcx, qword ptr [rsp + 0x160]
003b10: xor      rcx, rsp
003b13: call     0x14000b6c0
003b18: lea      r11, [rsp + 0x170]
003b20: mov      rbx, qword ptr [r11 + 0x38]
003b24: mov      rbp, qword ptr [r11 + 0x40]
003b28: mov      rsi, qword ptr [r11 + 0x48]
003b2c: mov      rsp, r11
003b2f: pop      r15
003b31: pop      r14
003b33: pop      r13
003b35: pop      r12
003b37: pop      rdi
003b38: ret      
003b39: int3     
003b3a: int3     
003b3b: int3     
003b3c: mov      rax, rsp
003b3f: mov      qword ptr [rax + 8], rbx
003b43: mov      qword ptr [rax + 0x10], rsi
003b47: mov      qword ptr [rax + 0x18], rdi
003b4b: mov      qword ptr [rax + 0x20], r12
003b4f: push     rbp
003b50: mov      rbp, rsp
003b53: sub      rsp, 0x80
003b5a: mov      rsi, r9
003b5d: mov      r12d, r8d
003b60: mov      rbx, rdx
003b63: mov      rdi, rcx
003b66: test     rdx, rdx
003b69: jne      0x140003b94
003b6b: lea      rcx, [rbp - 0x60]
003b6f: mov      r8d, 0x60
003b75: call     0x14000b3d0
003b7a: lea      rcx, [rbp - 0x60]
003b7e: mov      dword ptr [rbp - 0x60], 0x10001
003b85: call     qword ptr [rdi + 8]
003b88: movsxd   r11, dword ptr [rbp - 0x48]
003b8c: test     r11d, r11d
003b8f: jle      0x140003b94
003b91: mov      rbx, r11
003b94: mov      eax, dword ptr [rbp + 0x30]
003b97: lea      r8, [rbp - 0x60]
003b9b: lea      rcx, [rip - 0x193e]
003ba2: mov      dword ptr [rbp - 0x50], eax
003ba5: mov      rax, qword ptr [rbp + 0x38]
003ba9: mov      rdx, rbx
003bac: mov      qword ptr [rbp - 0x48], rax
003bb0: mov      rax, qword ptr [rdi]
003bb3: mov      dword ptr [rbp - 0x60], r12d
003bb7: mov      qword ptr [rbp - 0x40], rax
003bbb: mov      rax, qword ptr [rdi + 8]
003bbf: mov      qword ptr [rbp - 0x58], rsi
003bc3: mov      qword ptr [rbp - 0x38], rax
003bc7: mov      rax, qword ptr [rdi + 0x10]
003bcb: mov      qword ptr [rbp - 0x30], rax
003bcf: call     0x140005f2c
003bd4: mov      ecx, dword ptr [rbp + 0x40]
003bd7: lea      r11, [rsp + 0x80]
003bdf: test     ecx, ecx
003be1: mov      rbx, qword ptr [r11 + 0x10]
003be5: mov      rsi, qword ptr [r11 + 0x18]
003be9: mov      rdi, qword ptr [r11 + 0x20]
003bed: mov      r12, qword ptr [r11 + 0x28]
003bf1: cmovne   eax, ecx
003bf4: mov      rsp, r11
003bf7: pop      rbp
003bf8: ret      
003bf9: int3     
003bfa: int3     
003bfb: int3     
003bfc: push     rbp
003bfe: push     rbx
003bff: push     rsi
003c00: push     rdi
003c01: push     r12
003c03: push     r13
003c05: lea      rbp, [rsp - 0x2c8]
003c0d: sub      rsp, 0x3c8
003c14: mov      rax, qword ptr [rip + 0x234b5]
003c1b: xor      rax, rsp
003c1e: mov      qword ptr [rbp + 0x2b0], rax
003c25: mov      rax, qword ptr [rbp + 0x348]
003c2c: mov      r13, qword ptr [rbp + 0x328]
003c33: and      dword ptr [rsp + 0x50], 0
003c38: and      qword ptr [rsp + 0x58], 0
003c3e: and      qword ptr [rsp + 0x60], 0
003c44: mov      qword ptr [rip + 0x24e05], rax