package retroAlimentacion;

import javax.swing.JOptionPane;

public class Retro {

	public static void main(String[] args) {


		String edad1 = JOptionPane.showInputDialog(null, "Ingrese su edad");

		int edad = Integer.parseInt(edad1);

		if (edad >= 18) {
			JOptionPane.showMessageDialog(null, "Permiso Concedido");
		} else {
			JOptionPane.showMessageDialog(null, "Permiso Denegado");

		}

	}

}
