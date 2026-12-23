0f7500: mov      ecx, edi
0f7502: call     qword ptr [rip + 0x9c1c08] ; IMPORT KERNEL32.dll!CloseHandle
0f7508: call     0x1800f0090
0f750d: mov      rbx, rax
0f7510: lea      rax, [rbp - 0x80]
0f7514: mov      qword ptr [rsp + 0x60], rax
0f7519: lea      rdx, [rip + 0xe5e860] ; STR "[KeepAliveThread] Can't stay alive any longer"
0f7520: lea      rcx, [rbp - 0x80]
0f7524: call     0x1800f1da0
0f7529: nop      
0f752a: mov      byte ptr [rsp + 0x20], 0
0f752f: mov      r9b, 1
0f7532: mov      r8d, 1
0f7538: mov      rdx, rax
0f753b: mov      rcx, rbx
0f753e: call     0x1801228c0
0f7543: call     0x1800f0090
0f7548: mov      rcx, rax
0f754b: call     0x1801218a0
0f7550: mov      dword ptr [rsp + 0x30], 0x2dead
0f7558: lea      rcx, [rsp + 0x30]
0f755d: call     0x1801486b0
0f7562: mov      rcx, qword ptr [rbp + 0x40]
0f7566: xor      rcx, rsp
0f7569: call     0x1806e80e0
0f756e: lea      r11, [rsp + 0x150]
0f7576: mov      rbx, qword ptr [r11 + 0x10]
0f757a: mov      rsi, qword ptr [r11 + 0x18]
0f757e: mov      rdi, qword ptr [r11 + 0x20]
0f7582: mov      r14, qword ptr [r11 + 0x28]
0f7586: mov      rsp, r11
0f7589: pop      rbp
0f758a: ret      
0f758b: call     0x1800f0090
0f7590: mov      rbx, rax
0f7593: lea      rax, [rsp + 0x40]
0f7598: mov      qword ptr [rsp + 0x60], rax
0f759d: mov      edx, dword ptr [rsp + 0x38]
0f75a1: lea      rcx, [rbp - 0x80]
0f75a5: call     0x1800f58f0
0f75aa: nop      
0f75ab: mov      r8, rax
0f75ae: lea      rdx, [rip + 0xe5e6db] ; STR '[KeepAliveThread] BLC is Dead with code '
0f75b5: lea      rcx, [rsp + 0x40]
0f75ba: call     0x1800f31b0
0f75bf: nop      
0f75c0: mov      byte ptr [rsp + 0x20], 0
0f75c5: mov      r9b, 1
0f75c8: mov      r8d, 2
0f75ce: mov      rdx, rax
0f75d1: mov      rcx, rbx
0f75d4: call     0x1801228c0
0f75d9: nop      
0f75da: lea      rcx, [rbp - 0x80]
0f75de: call     0x1800f1d40
0f75e3: jmp      0x1800f74ff
0f75e8: int3     
0f75e9: int3     
0f75ea: int3     
0f75eb: int3     
0f75ec: int3     
0f75ed: int3     
0f75ee: int3     
0f75ef: int3     
0f75f0: mov      qword ptr [rsp + 0x18], rbx
0f75f5: push     rdi
0f75f6: sub      rsp, 0x70
0f75fa: lea      rcx, [rsp + 0x48]
0f75ff: call     0x1800f6400
0f7604: nop      
0f7605: mov      rdx, rax
0f7608: lea      rcx, [rsp + 0x38]
0f760d: call     0x1806c89e0
0f7612: lea      rcx, [rsp + 0x38]
0f7617: call     0x1800f6470
0f761c: nop      
0f761d: lea      rcx, [rsp + 0x48]
0f7622: call     0x1800f6470
0f7627: nop      
0f7628: call     0x1800f6c80
0f762d: mov      rcx, rax
0f7630: call     0x1800f09c0
0f7635: call     0x1800f6c80
0f763a: mov      rcx, rax
0f763d: call     0x1800f1030
0f7642: xor      edi, edi
0f7644: mov      qword ptr [rsp + 0x28], rdi
0f7649: mov      dword ptr [rsp + 0x20], edi
0f764d: xor      r9d, r9d
0f7650: lea      r8, [rip - 0x767]
0f7657: xor      edx, edx
0f7659: xor      ecx, ecx
0f765b: call     qword ptr [rip + 0x9c1ab7] ; IMPORT KERNEL32.dll!CreateThread
0f7661: call     0x1800f0090
0f7666: mov      rbx, rax
0f7669: lea      rax, [rsp + 0x48]
0f766e: mov      qword ptr [rsp + 0x80], rax
0f7676: lea      rdx, [rip + 0xe5e773] ; STR '[DllMain] CreateThread finished calling'
0f767d: lea      rcx, [rsp + 0x48]
0f7682: call     0x1800f1da0
0f7687: nop      
0f7688: mov      byte ptr [rsp + 0x20], dil
0f768d: mov      r9b, 1
0f7690: lea      r8d, [rdi + 0x10]
0f7694: mov      rdx, rax
0f7697: mov      rcx, rbx
0f769a: call     0x1801228c0
0f769f: mov      qword ptr [rsp + 0x28], rdi
0f76a4: mov      dword ptr [rsp + 0x20], edi
0f76a8: xor      r9d, r9d
0f76ab: lea      r8, [rip - 0x572]
0f76b2: xor      edx, edx
0f76b4: xor      ecx, ecx
0f76b6: call     qword ptr [rip + 0x9c1a5c] ; IMPORT KERNEL32.dll!CreateThread
0f76bc: call     0x1800f0090
0f76c1: mov      rbx, rax
0f76c4: lea      rax, [rsp + 0x48]
0f76c9: mov      qword ptr [rsp + 0x88], rax
0f76d1: lea      rdx, [rip + 0xe5e740] ; STR '[DllMain] KeepAliveThread finished calling'
0f76d8: lea      rcx, [rsp + 0x48]
0f76dd: call     0x1800f1da0
0f76e2: nop      
0f76e3: mov      byte ptr [rsp + 0x20], dil
0f76e8: mov      r9b, 1
0f76eb: lea      r8d, [rdi + 0x10]
0f76ef: mov      rdx, rax
0f76f2: mov      rcx, rbx
0f76f5: call     0x1801228c0
0f76fa: mov      rbx, qword ptr [rsp + 0x90]
0f7702: add      rsp, 0x70
0f7706: pop      rdi
0f7707: ret      
0f7708: jmp      0x1800f7628
0f770d: int3     
0f770e: int3     
0f770f: int3     
0f7710: sub      rsp, 0x28
0f7714: test     edx, edx
0f7716: je       0x1800f772c
0f7718: cmp      edx, 1
0f771b: jne      0x1800f773e
0f771d: call     0x1800f75f0
0f7722: mov      eax, 1
0f7727: add      rsp, 0x28
0f772b: ret      
0f772c: lea      rcx, [rsp + 0x38]
0f7731: mov      dword ptr [rsp + 0x38], 0x1337
0f7739: call     0x1801486b0
0f773e: mov      eax, 1
0f7743: add      rsp, 0x28
0f7747: ret      
0f7748: int3     
0f7749: int3     
0f774a: int3     
0f774b: int3     
0f774c: int3     
0f774d: int3     
0f774e: int3     
0f774f: int3     
0f7750: sub      rsp, 0xb8
0f7757: mov      rdx, rcx
0f775a: movabs   rcx, 0x82a88e11fdd5d85
0f7764: call     0x1800efe40
0f7769: movabs   rcx, 0x76b5f43c19e82afe
0f7773: mov      qword ptr [rsp + 0x20], rax
0f7778: call     0x1800efe40
0f777d: movabs   rcx, 0xb4f1561fda50d667
0f7787: mov      qword ptr [rsp + 0x28], rax
0f778c: call     0x1800efe40
0f7791: movabs   rcx, 0x98746ea232646bf0
0f779b: mov      qword ptr [rsp + 0x30], rax
0f77a0: call     0x1800efe40
0f77a5: movabs   rcx, 0x348ad8fdb446ffe9
0f77af: mov      qword ptr [rsp + 0x38], rax
0f77b4: call     0x1800efe40
0f77b9: movabs   rcx, 0x4d67e428846c4242
0f77c3: mov      qword ptr [rsp + 0x40], rax
0f77c8: call     0x1800efe40
0f77cd: movabs   rcx, 0xbbeb7bcb24c835cb
0f77d7: mov      qword ptr [rsp + 0x48], rax
0f77dc: call     0x1800efe40
0f77e1: movabs   rcx, 0x2d0f2b2ebb317634
0f77eb: mov      qword ptr [rsp + 0x50], rax
0f77f0: call     0x1800efe40
0f77f5: movabs   rcx, 0xc26eef59111512ad
0f77ff: mov      qword ptr [rsp + 0x58], rax
0f7804: call     0x1800efe40
0f7809: movabs   rcx, 0x5fcc1b1480c250c6
0f7813: mov      qword ptr [rsp + 0x60], rax
0f7818: call     0x1800efe40
0f781d: movabs   rcx, 0x2e4096f745907e2f
0f7827: mov      qword ptr [rsp + 0x68], rax
0f782c: call     0x1800efe40
0f7831: movabs   rcx, 0x930b24fad7f70db8
0f783b: mov      qword ptr [rsp + 0x70], rax
0f7840: call     0x1800efe40
0f7845: movabs   rcx, 0xb1e33ad53ad7f591
0f784f: mov      qword ptr [rsp + 0x78], rax
0f7854: call     0x1800efe40
0f7859: movabs   rcx, 0xb05152805a02348a
0f7863: mov      qword ptr [rsp + 0x80], rax
0f786b: call     0x1800efe40
0f7870: movabs   rcx, 0xc7276ca38039b813
0f787a: mov      qword ptr [rsp + 0x88], rax
0f7882: call     0x1800efe40
0f7887: movabs   rcx, 0x83e6d06a13dadfc
0f7891: mov      qword ptr [rsp + 0x90], rax
0f7899: call     0x1800efe40