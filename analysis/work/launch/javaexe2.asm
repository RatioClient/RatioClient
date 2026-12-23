=== 5fc0
005fc0: neg      eax
005fc2: sbb      ecx, ecx
005fc4: and      ecx, dword ptr [rip + 0x210b6]
005fca: mov      dword ptr [rip + 0x210b0], ecx
005fd0: lea      rcx, [rip + 0x19d91] ; STR 'J2D_D3D_PRELOAD'
005fd7: call     0x14000a878
005fdc: mov      rdi, rax
005fdf: test     rax, rax
005fe2: je       0x140006005
005fe4: lea      rdx, [rip + 0x18f19] ; STR 'false'
005feb: mov      rcx, rax
005fee: call     0x14001d344
005ff3: neg      eax
005ff5: sbb      ecx, ecx
005ff7: and      ecx, dword ptr [rip + 0x21083]
005ffd: mov      dword ptr [rip + 0x2107d], ecx
006003: jmp      0x14000600b
006005: mov      ecx, dword ptr [rip + 0x21075]
00600b: test     ecx, ecx
00600d: jns      0x140006042
00600f: and      dword ptr [rip + 0x2106a], 0
006016: test     rdi, rdi
006019: je       0x140006050
00601b: lea      rdx, [rip + 0x18eea] ; STR 'true'
006022: mov      rcx, rdi
006025: call     0x14001d344
00602a: mov      ecx, dword ptr [rip + 0x21050]
006030: mov      edx, 1
006035: test     eax, eax
006037: cmove    ecx, edx
00603a: mov      dword ptr [rip + 0x21040], ecx
006040: test     ecx, ecx
006042: je       0x140006050
006044: lea      rcx, [rip + 0x19d0d] ; STR 'preloadD3D'
00604b: call     0x140005dc4
006050: test     rbx, rbx
006053: je       0x14000607a
006055: or       edx, 0xffffffff
006058: mov      rcx, rbx
00605b: call     qword ptr [rip + 0x18027] ; KERNEL32.dll!WaitForSingleObject
006061: lea      rdx, [rsp + 0x68]
006066: mov      rcx, rbx
006069: call     qword ptr [rip + 0x18041] ; KERNEL32.dll!GetExitCodeThread
00606f: mov      rcx, rbx
006072: call     qword ptr [rip + 0x18000] ; KERNEL32.dll!CloseHandle
006078: jmp      0x140006083
00607a: mov      rcx, rsi
00607d: call     rbp
00607f: mov      dword ptr [rsp + 0x68], eax
006083: cmp      dword ptr [rip + 0x22a56], 0
00608a: je       0x14000609a
00608c: mov      rax, qword ptr [rip + 0x22a6d]
006093: test     rax, rax
006096: je       0x14000609a
006098: call     rax
00609a: mov      eax, dword ptr [rsp + 0x68]
00609e: mov      rbx, qword ptr [rsp + 0x50]
0060a3: mov      rbp, qword ptr [rsp + 0x58]
0060a8: mov      rsi, qword ptr [rsp + 0x60]
=== 5f00
005f00: mov      ebx, eax
005f02: mov      eax, ebx
005f04: mov      rcx, qword ptr [rsp + 0x130]
005f0c: xor      rcx, rsp
005f0f: call     0x14000b6c0
005f14: lea      r11, [rsp + 0x140]
005f1c: mov      rbx, qword ptr [r11 + 0x18]
005f20: mov      rsi, qword ptr [r11 + 0x20]
005f24: mov      rsp, r11
005f27: pop      rdi
005f28: ret      
005f29: int3     
005f2a: int3     
005f2b: int3     
005f2c: mov      rax, rsp
005f2f: mov      qword ptr [rax + 8], rbx
005f33: mov      qword ptr [rax + 0x10], rbp
005f37: mov      qword ptr [rax + 0x18], rsi
005f3b: push     rdi
005f3c: sub      rsp, 0x40
005f40: and      dword ptr [rax + 0x20], 0
005f44: lea      rax, [rax - 0x18]
005f48: mov      rsi, r8
005f4b: mov      r9, r8
005f4e: mov      rbp, rcx
005f51: mov      r8, rcx
005f54: mov      qword ptr [rsp + 0x28], rax
005f59: xor      ecx, ecx
005f5b: mov      rdi, rdx
005f5e: mov      dword ptr [rsp + 0x20], 0x10000
005f66: call     0x14000cffc
005f6b: mov      rbx, rax
005f6e: test     rax, rax
005f71: jne      0x140005f93
005f73: lea      rax, [rsp + 0x30]
005f78: mov      r9, rsi
005f7b: mov      r8, rbp
005f7e: mov      qword ptr [rsp + 0x28], rax
005f83: and      dword ptr [rsp + 0x20], ebx
005f87: mov      edx, edi
005f89: xor      ecx, ecx
005f8b: call     0x14000cffc
005f90: mov      rbx, rax
005f93: cmp      dword ptr [rip + 0x210e6], 0
005f9a: je       0x140006050
005fa0: lea      rcx, [rip + 0x19dd1] ; STR 'J2D_D3D'
005fa7: call     0x14000a878
005fac: test     rax, rax
005faf: je       0x140005fd0
005fb1: lea      rdx, [rip + 0x18f4c] ; STR 'false'
005fb8: mov      rcx, rax
005fbb: call     0x14001d344
=== 5180
005180: iretd    
005181: call     rax
005183: mov      rbx, qword ptr [rsp + 0x30]
005188: add      rsp, 0x20
00518c: pop      rdi
00518d: ret      
00518e: int3     
00518f: int3     
005190: push     rbx
005192: sub      rsp, 0x20
005196: xor      edx, edx
005198: mov      bl, cl
00519a: lea      rcx, [rsp + 0x38]
00519f: lea      r8d, [rdx + 8]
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
=== 3f80
003f80: mov      rcx, rbx
003f84: call     0x140001b3c
003f89: lea      rcx, [rip + 0x1a910] ; STR '-Dsun.java.launcher=SUN_STANDARD'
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