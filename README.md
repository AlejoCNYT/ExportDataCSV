# Export Data CSV

Proyecto Java para procesar datos de exportaciones por país desde archivos CSV.

## Estructura del CSV

- **Country**: nombre del país  
- **Exports**: lista de productos exportados (separados por comas)  
- **Value (dollars)**: valor en dólares (ej. `$400,000,000`)

## Cómo ejecutar (solo Java estándar)

Coloca `exports_small.csv` en la misma carpeta del proyecto y ejecuta:

```bash
javac ExportData.java
java ExportData
```

## Métodos implementados

1. **countryInfo** – Devuelve exports y valor de un país, o `"NOT FOUND"`.
2. **listExportersTwoProducts** – Imprime los países que exportan dos productos dados.
3. **numberOfExporters** – Cuenta cuántos países exportan un producto.
4. **bigExporters** – Imprime países cuyo valor (como cadena) tiene más caracteres que el umbral (comparación por longitud, no numérica).

## Versión Duke

`ExportDataDuke.java` usa `FileResource` y Apache Commons CSV. Requiere en el classpath: `courserajava.jar` y `apache-csv.jar`.

---

## Subir a GitHub

1. Crea un **repositorio nuevo** en GitHub (sin README, sin .gitignore).
2. En esta carpeta ejecuta (sustituye `TU_USUARIO` y `ExportDataCSV` si cambias el nombre del repo):

```bash
git remote add origin https://github.com/TU_USUARIO/ExportDataCSV.git
git branch -M main
git push -u origin main
```
