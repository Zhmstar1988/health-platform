param([string]$Gateway = "http://localhost:8080")
Write-Host "=== Smoke Test ==="
$services = @('auth','user','doctor','medication','video','appointment','payment','recommendation','community','content','ops')
foreach ($s in $services) {
  try {
    $r = Invoke-WebRequest -Uri "$Gateway/api/$s/actuator/health" -TimeoutSec 3 -UseBasicParsing
    Write-Host "$s : OK ($($r.StatusCode))"
  } catch {
    Write-Host "$s : FAIL — $_"
  }
}
