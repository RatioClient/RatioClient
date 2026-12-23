0f7180: xor      byte ptr [rax - 0x73], cl
0f7183: adc      eax, 0xe5ea40
0f7188: lea      rcx, [rsp + 0x40]
0f718d: call     0x1800f1da0
0f7192: nop      
0f7193: mov      byte ptr [rsp + 0x20], 0
0f7198: mov      r9b, 1
0f719b: mov      r8d, 1
0f71a1: mov      rdx, rax
0f71a4: mov      rcx, rbx
0f71a7: call     0x1801228c0
0f71ac: xor      r14d, r14d
0f71af: mov      dword ptr [rsp + 0x38], r14d
0f71b4: lea      rcx, [rsp + 0x38]
0f71b9: call     0x18014b430
0f71be: test     al, al
0f71c0: jne      0x1800f7240
0f71c2: mov      edx, dword ptr [rsp + 0x38]
0f71c6: lea      rcx, [rsp + 0x60]
0f71cb: call     0x1800efda0
0f71d0: mov      r8, rax
0f71d3: lea      rcx, [rbp - 0x50]
0f71d7: call     0x1800f82c0
0f71dc: mov      rcx, rax
0f71df: call     0x1800f7750
0f71e4: mov      rdx, rax
0f71e7: lea      rcx, [rsp + 0x40]
0f71ec: call     0x1800f31b0
0f71f1: nop      
0f71f2: lea      rcx, [rsp + 0x60]
0f71f7: call     0x1800f1d40
0f71fc: lea      rcx, [rbp - 0x80]
0f7200: call     0x1800f8430
0f7205: mov      rcx, rax
0f7208: call     0x1800f19f0
0f720d: mov      rdx, rax
0f7210: lea      rcx, [rsp + 0x60]
0f7215: call     0x1800f1da0
0f721a: nop      
0f721b: lea      rdx, [rsp + 0x60]
0f7220: lea      rcx, [rsp + 0x40]
0f7225: call     0x180148620
0f722a: nop      
0f722b: lea      rcx, [rsp + 0x60]
0f7230: call     0x1800f1d40
0f7235: nop      
0f7236: lea      rcx, [rsp + 0x40]
0f723b: call     0x1800f1d40
0f7240: call     0x1800f0090
0f7245: mov      rbx, rax
0f7248: lea      rax, [rsp + 0x40]
0f724d: mov      qword ptr [rsp + 0x30], rax
0f7252: lea      rdx, [rip + 0xe5e98f] ; STR '[Init] Privileges have been allowed.'
0f7259: lea      rcx, [rsp + 0x40]
0f725e: call     0x1800f1da0
0f7263: nop      
0f7264: mov      byte ptr [rsp + 0x20], 0
0f7269: mov      r9b, 1
0f726c: mov      r8d, 0x10
0f7272: mov      rdx, rax
0f7275: mov      rcx, rbx
0f7278: call     0x1801228c0
0f727d: call     0x1801486f0
0f7282: mov      esi, eax
0f7284: test     eax, eax
0f7286: jne      0x1800f7353
0f728c: call     0x1800f0090
0f7291: mov      rbx, rax
0f7294: lea      rax, [rsp + 0x40]
0f7299: mov      qword ptr [rsp + 0x30], rax
0f729e: lea      rdx, [rip + 0xe5e96b] ; STR '[Init] Failed to get parent pid'
0f72a5: lea      rcx, [rsp + 0x40]
0f72aa: call     0x1800f1da0
0f72af: nop      
0f72b0: mov      byte ptr [rsp + 0x20], sil
0f72b5: mov      r9b, 1
0f72b8: lea      r8d, [rsi + 6]
0f72bc: mov      rdx, rax
0f72bf: mov      rcx, rbx
0f72c2: call     0x1801228c0
0f72c7: lea      rax, [rsp + 0x40]
0f72cc: mov      qword ptr [rsp + 0x38], rax
0f72d1: lea      rcx, [rsp + 0x60]
0f72d6: call     0x1800f8530
0f72db: mov      rcx, rax
0f72de: call     0x1800f1860
0f72e3: mov      rdx, rax
0f72e6: lea      rcx, [rsp + 0x40]
0f72eb: call     0x1800f7a70
0f72f0: mov      r8, rax
0f72f3: lea      rcx, [rbp - 0x80]
0f72f7: call     0x1800f84b0
0f72fc: mov      rcx, rax
0f72ff: call     0x1800f19f0
0f7304: nop      
0f7305: mov      rcx, rax
0f7308: call     0x18014b4d0
0f730d: mov      esi, eax
0f730f: test     eax, eax
0f7311: jne      0x1800f7353
0f7313: call     0x1800f0090
0f7318: mov      rbx, rax
0f731b: lea      rax, [rsp + 0x40]
0f7320: mov      qword ptr [rsp + 0x30], rax
0f7325: lea      rdx, [rip + 0xe5ea2c] ; STR '[KeepAliveThread] Could not find host'
0f732c: lea      rcx, [rsp + 0x40]
0f7331: call     0x1800f1da0
0f7336: nop      
0f7337: mov      byte ptr [rsp + 0x20], sil
0f733c: mov      r9b, 1
0f733f: lea      r8d, [rsi + 6]
0f7343: mov      rdx, rax
0f7346: mov      rcx, rbx
0f7349: call     0x1801228c0
0f734e: jmp      0x1800f7508
0f7353: call     0x1800f0090
0f7358: mov      rbx, rax
0f735b: lea      rax, [rsp + 0x40]
0f7360: mov      qword ptr [rsp + 0x30], rax
0f7365: mov      edx, esi
0f7367: lea      rcx, [rsp + 0x60]
0f736c: call     0x1800f58f0
0f7371: nop      
0f7372: mov      r8, rax
0f7375: lea      rdx, [rip + 0xe5e8b4] ; STR '[Init] Checking process id '
0f737c: lea      rcx, [rsp + 0x40]
0f7381: call     0x1800f31b0
0f7386: nop      
0f7387: mov      byte ptr [rsp + 0x20], 0
0f738c: mov      r9b, 1
0f738f: mov      r8d, 0x10
0f7395: mov      rdx, rax
0f7398: mov      rcx, rbx
0f739b: call     0x1801228c0
0f73a0: nop      
0f73a1: lea      rcx, [rsp + 0x60]
0f73a6: call     0x1800f1d40
0f73ab: mov      r8d, esi
0f73ae: xor      edx, edx
0f73b0: mov      ecx, 0x400
0f73b5: call     qword ptr [rip + 0x9c1d4d] ; IMPORT KERNEL32.dll!OpenProcess
0f73bb: mov      rdi, rax
0f73be: test     rax, rax
0f73c1: jne      0x1800f745f
0f73c7: call     0x1800f0090
0f73cc: mov      rbx, rax
0f73cf: lea      rax, [rsp + 0x40]
0f73d4: mov      qword ptr [rsp + 0x30], rax
0f73d9: lea      rdx, [rip + 0xe5e870] ; STR '[KeepAliveThread] Could not open host...trying less permissions'
0f73e0: lea      rcx, [rsp + 0x40]
0f73e5: call     0x1800f1da0
0f73ea: nop      
0f73eb: mov      byte ptr [rsp + 0x20], dil
0f73f0: mov      r9b, 1
0f73f3: lea      r8d, [rdi + 6]
0f73f7: mov      rdx, rax
0f73fa: mov      rcx, rbx
0f73fd: call     0x1801228c0
0f7402: mov      r8d, esi
0f7405: xor      edx, edx
0f7407: mov      ecx, 0x1000
0f740c: call     qword ptr [rip + 0x9c1cf6] ; IMPORT KERNEL32.dll!OpenProcess
0f7412: mov      rdi, rax
0f7415: test     rax, rax
0f7418: jne      0x1800f745f
0f741a: call     0x1800f0090