package bloco4;

import java.util.Set;
import java.util.LinkedHashSet;

public class exercicio15_WeekDays {
	public static void main(String args[]) {
		Set<String> weekDays = new LinkedHashSet<>();
		
		weekDays.add("segunda");
		weekDays.add("sexta");
		weekDays.add("sábado");
		
		exercicio13_Duplicatas.listCollection(weekDays);
	}
}
