//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scanner = new Scanner(System.in);
    ArrayList<Alumno> lstAlumnos = new ArrayList<Alumno>();
    while (true){
        String auxNombre, auxMatricula;
        float auxPromedio;
        System.out.println("Ingresa el nombre del alumno");
        auxNombre = scanner.next();
        System.out.println("Ingresa la matricula del alumno");
        auxMatricula = scanner.next();
        System.out.println("Ingresa el promedio del alumno");
        auxPromedio = scanner.nextFloat();
        Alumno auxAlumno = new Alumno(auxNombre,auxMatricula,auxPromedio);
        lstAlumnos.add(auxAlumno);
        //lstAlumnos.add(new Alumno(auxNombre,auxMatricula,auxPromedio));
        if (lstAlumnos.size() < 5){
            continue;
        }else {
            break;
        }
    }
    for (int i = 0; i < lstAlumnos.size(); i++) {
        lstAlumnos.get(i).mostrarInformacion();
    }
    float SumaPromedio = 0.00f,promedioGeneral= 0.00f;
    for (int i = 0; i < lstAlumnos.size(); i++) {
        SumaPromedio +=lstAlumnos.get(i).getPromedio();
    }
    promedioGeneral = SumaPromedio/lstAlumnos.size();
    System.out.println("El promedio general es: "+(promedioGeneral));
}
