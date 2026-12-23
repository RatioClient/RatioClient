param([string]$Out = 'D:\Projects\WingClient\analysis\work\launch\window.png')
$src = @'
using System;
using System.Runtime.InteropServices;
public class MCWin {
 [StructLayout(LayoutKind.Sequential)] public struct RECT { public int L,T,R,B; }
 [DllImport("user32.dll")] public static extern bool ShowWindow(IntPtr h, int n);
 [DllImport("user32.dll")] public static extern bool SetForegroundWindow(IntPtr h);
 [DllImport("user32.dll")] public static extern bool GetWindowRect(IntPtr h, out RECT r);
}
'@
Add-Type $src
Add-Type -AssemblyName System.Drawing
$j = Get-Process java -ErrorAction SilentlyContinue | Where-Object { $_.MainWindowTitle -like 'Badlion Minecraft*' } | Select-Object -First 1
if (-not $j) { Write-Output 'NO_WINDOW'; exit 1 }
$h = $j.MainWindowHandle
[MCWin]::ShowWindow($h, 5) | Out-Null
[MCWin]::SetForegroundWindow($h) | Out-Null
Start-Sleep -Milliseconds 400
$r = New-Object MCWin+RECT
[MCWin]::GetWindowRect($h, [ref]$r) | Out-Null
$w = $r.R - $r.L; $ht = $r.B - $r.T
$bmp = New-Object System.Drawing.Bitmap $w, $ht
$g = [System.Drawing.Graphics]::FromImage($bmp)
$g.CopyFromScreen($r.L, $r.T, 0, 0, (New-Object System.Drawing.Size $w, $ht))
$bmp.Save($Out, [System.Drawing.Imaging.ImageFormat]::Png)
Write-Output "CAPTURED $Out ${w}x${ht} pid=$($j.Id) at $($r.L),$($r.T)"
