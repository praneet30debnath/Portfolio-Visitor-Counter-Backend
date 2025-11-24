Write-Host "Starting Visitor Counter Backend..." -ForegroundColor Green
Write-Host ""
Write-Host "Connecting to Railway Redis..." -ForegroundColor Yellow
Write-Host ""

java -Dspring.data.redis.url="redis://default:yMKTrWLaJCFrjFKfmJpQJFjIBNOCdPRm@nozomi.proxy.rlwy.net:13231" -jar target/visitor-counter-1.0.0.jar
