package br.com.mfap.sgpd.util;

import java.util.Calendar;
import java.util.Date;

import br.com.mfap.sgpd.util.Utilits;
import br.com.mfap.sgpd.util.Utilits.DateOrder;
public class TestUtilits {

	public static void test_areDatesOrdered() {
		Calendar cal = Calendar.getInstance();
		Date today = cal.getTime();

		cal.add(Calendar.DATE, -1);
		Date yesterday = cal.getTime();
		
		cal.setTime(today);
		cal.add(Calendar.DATE, 1);
		Date tomorrow = cal.getTime();
		
		// algumas variações corretas de ontem, hoje e amanhã
		assert Utilits.areDatesOrdered(Utilits.DateOrder.CRESCENT,
				today, tomorrow);
		assert Utilits.areDatesOrdered(Utilits.DateOrder.CRESCENT,
				yesterday, tomorrow);
		assert Utilits.areDatesOrdered(Utilits.DateOrder.CRESCENT,
				yesterday, today);
		assert Utilits.areDatesOrdered(Utilits.DateOrder.CRESCENT,
				yesterday, today, tomorrow);

		// algumas variações incorretas
		assert !Utilits.areDatesOrdered(Utilits.DateOrder.CRESCENT,
				today, yesterday);
		assert !Utilits.areDatesOrdered(Utilits.DateOrder.CRESCENT,
				tomorrow, today);
		assert !Utilits.areDatesOrdered(Utilits.DateOrder.CRESCENT,
				yesterday, tomorrow, today);
		assert !Utilits.areDatesOrdered(Utilits.DateOrder.CRESCENT,
				tomorrow, today, yesterday);

		// amanhã, hoje e ontem são corretamente ordenadas em decrescentemente
		assert Utilits.areDatesOrdered(Utilits.DateOrder.DECRESCENT,
				tomorrow, today, yesterday);
		// uma só data está em ordem correta...
		assert Utilits.areDatesOrdered(Utilits.DateOrder.CRESCENT,
				today);
		
		// coloca algumas datas nulas..
		assert !Utilits.areDatesOrdered(DateOrder.CRESCENT, null, tomorrow, today);
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		test_areDatesOrdered();
	}

}
