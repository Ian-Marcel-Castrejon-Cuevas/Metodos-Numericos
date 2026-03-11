
import javax.swing.JOptionPane;

import org.lsmp.djep.djep.DJep;
import org.nfunk.jep.Node;

public class App {
    public static void main(String[] args) throws Exception {

        int opcion = Integer.parseInt(JOptionPane.showInputDialog("METODOS NUMERICOS"
                + "\n\n1.-Redondeo"
                + "\n\n2.-Metodos Iteractivos"
                + "\n\n3.-Determinacion de raices"));

        switch (opcion) {
            case 1:
                Redondeo();
                break;
            case 2:
                Iteractivos();
                break;
            case 3:
                Raices();
                break;
        }
    }

    public static void Raices() {
        int opc = Integer.parseInt(JOptionPane.showInputDialog("METODOS PARA DETERMINACION DE RAICES"
                + "\n\n1.-BISECCION"));

        switch (opc) {
            case 1:
                Funcion funcion = new Funcion();

                String tmp;

                String expresion = JOptionPane.showInputDialog("Ingresa la expresion!");
                double paro = Double.parseDouble(JOptionPane.showInputDialog("Valor del criterio de paro?"));
                int redondeoAprox = Integer.parseInt(JOptionPane.showInputDialog("Valor de Redondeo Aproximado?"));
                int redondeoError = Integer.parseInt(JOptionPane.showInputDialog("Valor de Redondeo de Errores?"));

                double[] array = new double[11];

                int xi = -5000;
                int xu = -5000;
                double cxi = -5000;
                double cxu = -5000;

                for (int i = 0; i < 11; i++) {

                    cxi = cxu;

                    funcion.setFuncion(expresion);
                    funcion.setValorX((i - 5));
                    funcion.evaluar();

                    cxu = funcion.getResultadoFuncion();
                    if (cxu > 0) {

                        xi = (i - 6);
                        xu = (i - 5);

                        i = 100000000;
                    }
                }
                double comp = cxi * cxu;

                if (comp < 0) {
                    xu = (xi + xu) / 2;
                    funcion.setFuncion(expresion);
                    funcion.setValorX(xu);
                    funcion.evaluar();

                    cxu = funcion.getResultadoFuncion();
                    comp = cxi * cxu;

                } else {
                    xi = (xi + xu) / 2;
                }

                break;

        }
    }

    public static void Redondeo() {
        String numero = JOptionPane.showInputDialog("Ingresa el numero a redondear?");
        int redondeo = Integer.parseInt(JOptionPane.showInputDialog("A cuantos digitos deseas redondear?"));

        int resta = redondeo - numero.replace(".", "").length();

        if (resta < 0) {
            resta = (resta + 1);

            numero = numero.substring(0, numero.length() + resta);
        }

        if (numero.contains(".")) {
            if (redondeo > numero.replace(".", "").length()) {
                resta = redondeo - numero.replace(".", "").length();
                for (int o = 0; o <= resta; o++) {
                    numero = numero + 0;
                }
            }
        }

        int ultimoC = Character.getNumericValue(numero.charAt(numero.length() - 1));

        int pas = 0;

        if (ultimoC < 5 && pas == 0) {
            numero = numero.substring(0, numero.length() - 1);
            JOptionPane.showMessageDialog(null, numero);
            pas = 1;
        }

        if (ultimoC > 5 && pas == 0) {
            numero = numero.substring(0, numero.length() - 1);
            ultimoC = Character.getNumericValue(numero.charAt(numero.replace(".", "").length()));
            ultimoC = ultimoC + 1;
            numero = numero.substring(0, numero.length() - 1);
            numero = numero + ultimoC;
            JOptionPane.showMessageDialog(null, numero);
            pas = 1;
        }

        if (ultimoC == 5 && pas == 0) {

            numero = numero.substring(0, numero.length() - 1);
            ultimoC = Character.getNumericValue(numero.charAt(numero.replace(".", "").length()));

            if (ultimoC % 2 == 0) {
                JOptionPane.showMessageDialog(null, numero);
            } else {
                ultimoC = Character.getNumericValue(numero.charAt(numero.replace(".", "").length()));
                ultimoC = ultimoC + 1;
                numero = numero.substring(0, numero.length() - 1);
                numero = numero + ultimoC;
                JOptionPane.showMessageDialog(null, numero);
            }

        }
        pas = 1;
    }

    public static void Iteractivos() {
        int opcion = Integer.parseInt(JOptionPane.showInputDialog("METODOS ITERACTIVOS"
                + "\n\n1.-Serie Taylor"
                + "\n\n2.-Mac Laurin\n\n"));
        switch (opcion) {
            case 1:
                String tmp;
                double precision;
                double exactitud;
                String expresion = JOptionPane.showInputDialog("Ingrese la funcion!\n");
                double paro = Double.parseDouble(JOptionPane.showInputDialog("Valor del criterio de paro?"));
                double xi1 = Double.parseDouble(JOptionPane.showInputDialog("Valor de Xi+1?"));
                double xi = Double.parseDouble(JOptionPane.showInputDialog("Valor de Xi?"));
                int redondeoAprox = Integer.parseInt(JOptionPane.showInputDialog("Valor de Redondeo Aproximado?"));
                int redondeoError = Integer.parseInt(JOptionPane.showInputDialog("Valor de Redondeo de Errores?"));

                double h = xi1 - xi;

                Funcion funcion = new Funcion();

                funcion.setFuncion(expresion);
                funcion.setValorX(xi1);
                funcion.evaluar();

                tmp = String.valueOf(funcion.getResultadoFuncion());

                double valorVerdadero = Redondeo2(tmp, redondeoAprox); // NUEVO VALOR VERDADERO

                tmp = "";

                funcion.setFuncion(expresion);
                funcion.setValorX(xi);
                funcion.evaluar();

                tmp = String.valueOf(funcion.getResultadoFuncion());

                double valorAproximado = Redondeo2(tmp, redondeoAprox); // NUEVO VALOR APROXIMADO

                tmp = "";

                // ------------------------------------------------------------- \\

                expresion = Derivar(expresion);

                expresion = expresion.replace("ln(e)", "1");

                funcion.setFuncion(expresion);
                funcion.setValorX(xi);
                funcion.evaluar();

                tmp = String.valueOf(funcion.getResultadoFuncion());

                xi1 = Redondeo2(tmp, redondeoAprox);

                double newvalorAproximado = valorAproximado + (xi1 * h);

                double ErrorAproximado = ((newvalorAproximado - valorAproximado) / newvalorAproximado) * 100;

                tmp = String.valueOf(ErrorAproximado);

                ErrorAproximado = Redondeo2(tmp, redondeoError);

                int n = 2;
                while (ErrorAproximado > paro) {

                    expresion = Derivar(expresion);

                    expresion = expresion.replace("ln(e)", "1");

                    funcion.setFuncion(expresion);
                    funcion.setValorX(xi);
                    funcion.evaluar();

                    tmp = String.valueOf(funcion.getResultadoFuncion());

                    xi1 = Redondeo2(tmp, redondeoAprox);

                    valorAproximado = newvalorAproximado;

                    Double facto = factorial(n);

                    Double expo = Math.pow(2, n);

                    newvalorAproximado = newvalorAproximado + (xi1 * (expo / facto));

                    tmp = String.valueOf(newvalorAproximado);

                    newvalorAproximado = Redondeo2(tmp, redondeoAprox);

                    n++;

                    ErrorAproximado = ((newvalorAproximado - valorAproximado) / newvalorAproximado) * 100;

                    tmp = String.valueOf(ErrorAproximado);

                    ErrorAproximado = Redondeo2(tmp, redondeoError);

                }

                double errorRelativo = ((valorVerdadero - newvalorAproximado) / valorVerdadero) * 100;

                tmp = String.valueOf(errorRelativo);

                errorRelativo = Redondeo2(tmp, redondeoError);

                exactitud = 100 - errorRelativo;

                tmp = String.valueOf(exactitud);

                exactitud = Redondeo2(tmp, redondeoError);

                precision = 100 - ErrorAproximado;

                tmp = String.valueOf(precision);

                precision = Redondeo2(tmp, redondeoError);

                JOptionPane.showMessageDialog(null, "Nota se cumple el criterio de paro\n" +
                        "|Ea%| < Es   =   " + ErrorAproximado + "<" + paro + "\n" +
                        "f(Xi+1) = " + newvalorAproximado + "\n" +
                        "Exactitud = " + exactitud + "\n" +
                        "Presicion = " + precision);

                break;
            case 2:
                double x = Double.parseDouble(JOptionPane.showInputDialog("Cual es tu valor de x?"));
                paro = Double.parseDouble(JOptionPane.showInputDialog("Valor del criterio de paro?"));
                redondeoAprox = Integer.parseInt(JOptionPane.showInputDialog("Valor de Redondeo Aproximado?"));
                redondeoError = Integer.parseInt(JOptionPane.showInputDialog("Valor de Redondeo de Errores?"));

                int opc = Integer.parseInt(JOptionPane.showInputDialog("Con que metodo deseas resolverlo?"
                        + "\n\n1.-e^x"
                        + "\n\n2.-Cos x"
                        + "\n\n3.-Sen x\n\n"));
                switch (opc) {
                    case 1:
                        valorVerdadero = 0;
                        valorAproximado = 1;
                        expresion = "x";
                        funcion = new Funcion();
                        funcion.setFuncion(expresion);
                        funcion.setValorX(x);
                        funcion.evaluar();

                        newvalorAproximado = valorAproximado + funcion.getResultadoFuncion();

                        tmp = String.valueOf(newvalorAproximado);

                        newvalorAproximado = Redondeo2(tmp, redondeoAprox);

                        ErrorAproximado = ((newvalorAproximado - valorAproximado) / newvalorAproximado) * 100;

                        tmp = String.valueOf(ErrorAproximado);

                        ErrorAproximado = Redondeo2(tmp, redondeoError);

                        n = 2;

                        while (ErrorAproximado > paro) {
                            valorAproximado = newvalorAproximado;

                            Double facto = factorial(n);

                            Double expo = Math.pow(x, n);

                            newvalorAproximado = newvalorAproximado + (expo / facto);

                            tmp = String.valueOf(newvalorAproximado);

                            if (newvalorAproximado < 0) {
                                tmp = tmp + "04";
                            }

                            newvalorAproximado = Redondeo2(tmp, redondeoAprox);

                            ErrorAproximado = ((newvalorAproximado - valorAproximado) / newvalorAproximado) * 100;

                            tmp = String.valueOf(ErrorAproximado);

                            ErrorAproximado = Redondeo2(tmp, redondeoError);

                            System.out.println(ErrorAproximado);

                            n++;

                        }

                        errorRelativo = ((valorVerdadero - newvalorAproximado) / valorVerdadero) * 100;

                        exactitud = 100 - errorRelativo;

                        precision = 100 - ErrorAproximado;

                        JOptionPane.showMessageDialog(null, "Nota se cumple el criterio de paro\n" +
                                "|Ea%| < Es = " + ErrorAproximado + "<" + paro + "\n" +
                                "e^x = " + newvalorAproximado + "\n" +
                                "Exactitud = " + exactitud + "\n" +
                                "Presicion = " + precision);

                        break;
                    case 2:
                        valorVerdadero = 0;
                        ErrorAproximado = 1000000000;
                        newvalorAproximado = 1;
                        valorAproximado = 0;

                        n = 2;
                        int o = 1;

                        while (ErrorAproximado > paro) {

                            valorAproximado = newvalorAproximado;

                            Double facto = factorial(n);

                            Double expo = Math.pow(x, n);

                            tmp = String.valueOf(expo);

                            expo = Redondeo2(tmp, redondeoAprox + 1);

                            if (o % 2 == 0) {

                                newvalorAproximado = newvalorAproximado + (expo / facto);

                                tmp = String.valueOf(newvalorAproximado);

                                newvalorAproximado = Redondeo2(tmp, redondeoAprox);

                            } else {

                                newvalorAproximado = newvalorAproximado - (expo / facto);

                                tmp = String.valueOf(newvalorAproximado);

                                newvalorAproximado = Redondeo2(tmp, redondeoAprox);

                            }

                            ErrorAproximado = ((newvalorAproximado - valorAproximado) / newvalorAproximado) * 100;

                            tmp = String.valueOf(ErrorAproximado);

                            ErrorAproximado = Redondeo2(tmp, redondeoError);

                            ErrorAproximado = Math.abs(ErrorAproximado);

                            n = n + 2;
                            o++;

                        }
                        errorRelativo = ((valorVerdadero - newvalorAproximado) / valorVerdadero) * 100;

                        exactitud = 100 - errorRelativo;

                        precision = 100 - ErrorAproximado;

                        JOptionPane.showMessageDialog(null, "Nota se cumple el criterio de paro\n" +
                                "|Ea%| < Es   =   " + ErrorAproximado + "<" + paro + "\n" +
                                "Cos x = " + newvalorAproximado + "\n" +
                                "Exactitud = " + exactitud + "\n" +
                                "Presicion = " + precision);
                        break;
                    case 3:
                        valorVerdadero = 0;
                        ErrorAproximado = 1000000000;
                        newvalorAproximado = 1;
                        valorAproximado = 0;

                        n = 3;
                        o = 1;

                        while (ErrorAproximado > paro) {

                            valorAproximado = newvalorAproximado;

                            Double facto = factorial(n);

                            Double expo = Math.pow(x, n);

                            tmp = String.valueOf(expo);

                            expo = Redondeo2(tmp, redondeoAprox + 1);

                            if (o % 2 == 0) {

                                newvalorAproximado = newvalorAproximado + (expo / facto);

                                tmp = String.valueOf(newvalorAproximado);

                                newvalorAproximado = Redondeo2(tmp, redondeoAprox);

                            } else {
                                newvalorAproximado = newvalorAproximado - (expo / facto);

                                tmp = String.valueOf(newvalorAproximado);

                                newvalorAproximado = Redondeo2(tmp, redondeoAprox);

                            }

                            ErrorAproximado = ((newvalorAproximado - valorAproximado) / newvalorAproximado) * 100;

                            tmp = String.valueOf(ErrorAproximado);

                            ErrorAproximado = Redondeo2(tmp, redondeoError);

                            ErrorAproximado = Math.abs(ErrorAproximado);

                            n = n + 2;
                            o++;

                        }
                        errorRelativo = ((valorVerdadero - newvalorAproximado) / valorVerdadero) * 100;

                        exactitud = 100 - errorRelativo;

                        precision = 100 - ErrorAproximado;

                        JOptionPane.showMessageDialog(null, "Nota se cumple el criterio de paro\n" +
                                "|Ea%| < Es   =   " + ErrorAproximado + "<" + paro + "\n" +
                                "Cos x = " + newvalorAproximado + "\n" +
                                "Exactitud = " + exactitud + "\n" +
                                "Presicion = " + precision);
                        break;
                }
                break;
        }
    }

    public static double factorial(double numero) {
        if (numero == 0)
            return 1;
        else
            return numero * factorial(numero - 1);
    }

    public static String Derivar(String funcion) {
        String derivada = "";
        DJep Derivar = new DJep();
        Derivar.addStandardFunctions();
        Derivar.addStandardConstants();
        Derivar.addComplex();
        Derivar.setAllowUndeclared(true);
        Derivar.setAllowAssignment(true);
        Derivar.setImplicitMul(true);
        Derivar.addStandardDiffRules();

        try {
            Node node = Derivar.parse(funcion);
            Node diff = Derivar.differentiate(node, "x");
            Node sim = Derivar.simplify(diff);
            derivada = Derivar.toString(sim);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return derivada;
    }

    public static Double Redondeo2(String numero, int redondeo) {
        int rep = 0;

        Double resultado = Double.parseDouble(numero);

        if (resultado < 0) {
            numero = numero.replace("-", "");
            rep = 1;
        }

        int resta = redondeo - numero.replace(".", "").length();

        if (resta < 0) {
            resta = (resta + 1);
            numero = numero.substring(0, numero.length() + resta);
        }

        if (numero.contains(".")) {
            if (redondeo > numero.replace(".", "").length()) {
                resta = redondeo - numero.replace(".", "").length();
                for (int o = 0; o <= resta; o++) {
                    numero = numero + 0;
                }
            }
        }

        int ultimoC = Character.getNumericValue(numero.charAt(numero.length() - 1));

        int pas = 0;

        if (ultimoC < 5 && pas == 0) {
            numero = numero.substring(0, numero.length() - 1);
            pas = 1;
        }

        if (ultimoC > 5 && pas == 0) {
            numero = numero.substring(0, numero.length() - 1);
            ultimoC = Character.getNumericValue(numero.charAt(numero.replace(".", "").length()));
            ultimoC = ultimoC + 1;
            numero = numero.substring(0, numero.length() - 1);
            numero = numero + ultimoC;
            pas = 1;
        }

        if (ultimoC == 5 && pas == 0) {

            numero = numero.substring(0, numero.length() - 1);
            ultimoC = Character.getNumericValue(numero.charAt(numero.replace(".", "").length()));

            if (ultimoC % 2 == 0) {
                numero = numero;
            } else {
                ultimoC = Character.getNumericValue(numero.charAt(numero.replace(".", "").length()));
                ultimoC = ultimoC + 1;
                numero = numero.substring(0, numero.length() - 1);
                numero = numero + ultimoC;
            }
            pas = 1;
        }

        if (rep == 1) {
            numero = "-" + numero;
        }

        resultado = Double.parseDouble(numero);

        return resultado;
    }
}
