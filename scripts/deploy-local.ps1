param($Action = 'all')
Write-Host "=== Health Platform Local Deploy ==="
switch ($Action) {
  'infra' {
    Write-Host "Starting infrastructure..."
    docker compose -f infra/docker/docker-compose.yml up -d nacos mysql-master redis-1 seata rmq-namesrv
  }
  'services' {
    foreach ($svc in @('gateway','auth','user','doctor','medication','video','appointment','payment','recommendation','community','content','ops')) {
      Write-Host "Building & starting $svc..."
      mvn -B -ntp clean package -pl apps/$svc -am -DskipTests
    }
  }
  'all' {
    Write-Host "Full platform deploy..."
    $P = Start-Process -FilePath "powershell" -ArgumentList "-File","","-Action","infra" -PassThru
    $P.WaitForExit()
    & "" -Action services
  }
}
