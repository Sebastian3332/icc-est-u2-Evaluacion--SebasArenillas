# Explicacion de la Solucion


## Nombre: Sebastian Arenillas

## Fecha: 30/06/2026SSSSSSSS
### Metodo A – filtrarYOrdenar

1. **Estructura:** Se uso TreeSet.
2. **Por que:** Ordena los datos automaticamente segun se van insertando en el conjunto. Asi se evita usar metodos de ordenacion externos.
3. **Unicidad:** El TreeSe descarta duplicados cuando el Comparator devuelve 0. Si dos personas tienen la misma edad y el mismo nombre (sin importar mayusculas), el comparador da 0 y no la deja entrar.
4. **Orden:** Se programo un Comparator personalizado. Compara primero las edades al reves para que queden de mayor a menor (descendente). Si empatan en edad, compara los nombres alfabeticamente (ascendente).
5. **Logica:** Se recorre la lista con un bucle for-each, se revisa que tengan la edad minima y, si la cumplen, se meten al TreeSet para que este haga la magia de ordenar y quitar duplicados.

---

### Metodo B – agruparPorRangoEdad
1. **Estructura:** Se uso TreeMa`.
2. **Por que:** Por defecto ordena las llaves de forma alfabetica, garantizando que "ADULTO", "JOVEN" y "MAYOR" queden en el orden correcto de forma automatica.
3. **Unicidad:** Se uso un Set auxiliar por cada grupo. Al procesar a una persona, se saca su primer nombre con .split(" ")[0] y se revisa si ya existe en ese Set. Si ya esta registrado, se ignora.
4. **Orden:** El valor de cada grupo es un ArrayList. Como recorremos la lista original de principio a fin, los nombres se van guardando en el mismo orden exacto en el que aparecieron.
5. **Logica:** Primero se crean los tres grupos en el mapa. Luego se revisa la edad de cada persona con un if-else para ver a donde va, se extrae el primer nombre para validar que no este repetido y, si es unico, se guarda el nombre completo en su grupo.