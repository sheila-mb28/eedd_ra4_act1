package contarpares;

public class ContadorPares {

	public static void main(String[] args) {
		int pares = mostrarCantidadPares(100);
	}

	private static int mostrarCantidadPares(int n) {
		int contadorPares = 0;
		for (int i = 0; i <= n; i++) {
			if (i % 2 == 0)
				contadorPares++;
		}
		System.out.println("Hay " + contadorPares + " numeros pares del 0 al 10");
		return contadorPares;
	}

}
