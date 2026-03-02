$ErrorActionPreference = "Stop"

$baseUrl = "http://localhost:8080"
$headers = @{ "x-api-key" = "123456" }

Write-Host "1) Listar polizas..."
$polizas = Invoke-RestMethod -Uri "$baseUrl/polizas" -Headers $headers -Method Get
$polizas | ConvertTo-Json -Depth 5

if (-not $polizas -or $polizas.Count -eq 0) {
    throw "No hay polizas para pruebas"
}

$polizaId = $polizas[0].id
Write-Host "2) Agregar riesgo a poliza $polizaId..."
$bodyRiesgo = @{ descripcion = "Riesgo de mora de arriendo" } | ConvertTo-Json
Invoke-RestMethod -Uri "$baseUrl/polizas/$polizaId/riesgos" -Headers $headers -Method Post -Body $bodyRiesgo -ContentType "application/json" | ConvertTo-Json -Depth 5

Write-Host "3) Listar riesgos de la poliza..."
Invoke-RestMethod -Uri "$baseUrl/polizas/$polizaId/riesgos" -Headers $headers -Method Get | ConvertTo-Json -Depth 5

Write-Host "4) Renovar poliza..."
Invoke-RestMethod -Uri "$baseUrl/polizas/$polizaId/renovar" -Headers $headers -Method Post | ConvertTo-Json -Depth 5

Write-Host "5) Cancelar poliza..."
Invoke-RestMethod -Uri "$baseUrl/polizas/$polizaId/cancelar" -Headers $headers -Method Post | ConvertTo-Json -Depth 5

Write-Host "Smoke test finalizado correctamente."
