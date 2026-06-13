$BaseUrl = "https://cl-b7f6411677ef4bc99f63bcef14b95083.ecs.us-east-1.on.aws"
$ScriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path

Write-Host "Health:"
curl.exe -s "$BaseUrl/actuator/health"
Write-Host "`n"

Write-Host "Creating student..."
$student = curl.exe -s -X POST "$BaseUrl/api/students" `
  -H "Content-Type: application/json" `
  --data-binary "@$ScriptDir/seed-student.json"
Write-Host $student
Write-Host ""

Write-Host "Creating section..."
$section = curl.exe -s -X POST "$BaseUrl/api/sections" `
  -H "Content-Type: application/json" `
  --data-binary "@$ScriptDir/seed-section.json"
Write-Host $section
Write-Host ""

Write-Host "Enrolling student..."
$enroll = curl.exe -s -X POST "$BaseUrl/api/sections/1/enrollments" `
  -H "Content-Type: application/json" `
  --data-binary "@$ScriptDir/seed-enroll.json"
Write-Host $enroll
Write-Host ""

Write-Host "Tuition report:"
curl.exe -s "$BaseUrl/api/reports/tuition"
Write-Host "`n"

Write-Host "Students:"
curl.exe -s "$BaseUrl/api/students"
