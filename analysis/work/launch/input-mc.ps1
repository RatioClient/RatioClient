param(
 [string]$Action = 'click',
 [int]$X = 0,
 [int]$Y = 0,
 [string]$Key = '',
 [int]$HoldMs = 100
)
$src = @'
using System;
using System.Runtime.InteropServices;
public class MCIn {
 [StructLayout(LayoutKind.Sequential)] public struct RECT { public int L,T,R,B; }
 [DllImport("user32.dll")] public static extern bool SetCursorPos(int x, int y);
 [DllImport("user32.dll")] public static extern void mouse_event(uint f, uint dx, uint dy, uint d, UIntPtr e);
 [DllImport("user32.dll")] public static extern void keybd_event(byte vk, byte scan, uint flags, UIntPtr extra);
 [DllImport("user32.dll")] public static extern bool SetForegroundWindow(IntPtr h);
 [DllImport("user32.dll")] public static extern bool GetWindowRect(IntPtr h, out RECT r);
 [DllImport("user32.dll")] public static extern bool ShowWindow(IntPtr h, int n);
}
'@
Add-Type $src
$j = Get-Process java -ErrorAction SilentlyContinue | Where-Object { $_.MainWindowTitle -like 'Badlion Minecraft*' } | Select-Object -First 1
if (-not $j) { Write-Output 'NO_WINDOW'; exit 1 }
$h = $j.MainWindowHandle
[MCIn]::ShowWindow($h, 5) | Out-Null
[MCIn]::SetForegroundWindow($h) | Out-Null
Start-Sleep -Milliseconds 200
$r = New-Object MCIn+RECT
[MCIn]::GetWindowRect($h, [ref]$r) | Out-Null
if ($Action -eq 'click' -or $Action -eq 'move') {
  $ax = $r.L + $X; $ay = $r.T + $Y
  [MCIn]::SetCursorPos($ax, $ay) | Out-Null
  Start-Sleep -Milliseconds 120
  if ($Action -eq 'click') {
    [MCIn]::mouse_event(2, 0, 0, 0, [UIntPtr]::Zero)
    Start-Sleep -Milliseconds 60
    [MCIn]::mouse_event(4, 0, 0, 0, [UIntPtr]::Zero)
    Write-Output "CLICK window($X,$Y) abs($ax,$ay)"
  } else { Write-Output "MOVE window($X,$Y) abs($ax,$ay)" }
} elseif ($Action -eq 'key' -or $Action -eq 'keydown' -or $Action -eq 'keyup') {
  $vk = [byte]([int]$Key)
  if ($Action -in @('key','keydown')) {
    [MCIn]::keybd_event($vk, 0, 0, [UIntPtr]::Zero)
    if ($Action -eq 'key') { Start-Sleep -Milliseconds $HoldMs; [MCIn]::keybd_event($vk, 0, 2, [UIntPtr]::Zero) }
    Write-Output "KEYDOWN $Key"
  } else {
    [MCIn]::keybd_event($vk, 0, 2, [UIntPtr]::Zero)
    Write-Output "KEYUP $Key"
  }
}
