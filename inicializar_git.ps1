# ============================================
#  Script para inicializar repositorio Git
#  Ejecutar despues de instalar Git
# ============================================

# 1. Navegar al directorio del laboratorio
Set-Location "C:\Users\Sebas\.gemini\antigravity\scratch\LaboratorioIII"

# 2. Inicializar repositorio
git init

# 3. Crear .gitignore
@"
*.class
*.py
__pycache__/
generar_evidencias.py
"@ | Out-File -FilePath ".gitignore" -Encoding utf8

# 4. Agregar todos los archivos
git add .

# 5. Commit inicial
git commit -m "feat: Laboratorio III - 70 ejercicios Java (Excepciones + POO)"

# 6. Crear rama main
git branch -M main

# ============================================
# INSTRUCCIONES MANUALES:
# ============================================
# 1. Crear un repositorio nuevo en GitHub (https://github.com/new)
#    - Nombre: LaboratorioIII
#    - NO inicializar con README
# 
# 2. Conectar y subir:
#    git remote add origin https://github.com/TU_USUARIO/LaboratorioIII.git
#    git push -u origin main
# ============================================

Write-Host ""
Write-Host "============================================" -ForegroundColor Green
Write-Host "  Repositorio Git inicializado exitosamente" -ForegroundColor Green
Write-Host "============================================" -ForegroundColor Green
Write-Host ""
Write-Host "Siguiente paso:" -ForegroundColor Yellow
Write-Host "1. Crear repositorio en GitHub" -ForegroundColor White
Write-Host "2. Ejecutar:" -ForegroundColor White
Write-Host '   git remote add origin https://github.com/TU_USUARIO/LaboratorioIII.git' -ForegroundColor Cyan
Write-Host '   git push -u origin main' -ForegroundColor Cyan
