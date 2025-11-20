package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import employee.Employee;

public class App {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Employee> funcionarios = new ArrayList<>();
        System.out.print("Quantos funcionários vai registrar: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++){
            System.out.println("Funcionário #" + (i + 1) + ":");
            System.out.print("Digite o ID: ");
            int id = sc.nextInt();
            while (hasId(funcionarios, id)) {
                System.out.println("ID já existe: ");
				id = sc.nextInt();
            }
            System.out.print("Digite o nome: ");
            String name = sc.next();
            System.out.print("Digite o salário: ");
            Double salary = sc.nextDouble();
            System.out.println("--------------------------");
            funcionarios.add(new Employee(id, name, salary));
        }

        System.out.println("Funcionários:");
        for (Employee employee : funcionarios) {
            System.out.println(employee.toString());
        }

        System.out.println("--------------------------");
        System.out.print("Digite o ID do funcionário que recebera o aumento:");
        int idsalary = sc.nextInt();
        
        // Integer pos = position(funcionarios, idsalary);
        Employee pos = funcionarios.stream().filter(x -> x.getId() == idsalary).findFirst().orElse(null);

        if (pos == null){
            System.out.println("ID não existe.");
        }
        else{
            System.out.print("Digite a porcentagem do aumento:");
        Double valor = sc.nextDouble();
        // funcionarios.get(pos).aumento(valor);
        pos.aumento(valor);
        }

        System.out.println("--------------------------");
        System.out.println("Funcionários:");
        for (Employee employee : funcionarios) {
            System.out.println(employee.toString());
        }

        sc.close();
    }
    
    public static Integer position(List<Employee> funcionarios, int id){
        for(int i = 0; i < funcionarios.size(); i++){
            if (funcionarios.get(i).getId() == id){
                return i;
            }
        }
        return null;
    }

    public static boolean hasId(List<Employee> funcionarios, int id){
        Employee pos = funcionarios.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
        return pos != null;
    }
    
}
