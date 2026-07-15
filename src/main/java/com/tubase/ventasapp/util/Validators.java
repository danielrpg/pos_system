package com.tubase.ventasapp.util;

import java.math.BigDecimal;
import java.util.regex.Pattern;

/**
 * Clase utilitaria con métodos de validación reutilizables.
 *
 * <p>Todos los métodos son estáticos. No debe instanciarse.</p>
 */
public final class Validators {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$");

    private static final Pattern NUMERIC_PATTERN =
            Pattern.compile("^\\d+(\\.\\d+)?$");

    private static final Pattern INTEGER_PATTERN =
            Pattern.compile("^\\d+$");

    private Validators() { /* No instanciar */ }

    // ─────────────────────────────────────────────────────────────────────────
    //  Validaciones generales
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Comprueba que la cadena no sea nula ni esté vacía (tras trim).
     *
     * @param value cadena a validar
     * @return {@code true} si tiene contenido
     */
    public static boolean notBlank(String value) {
        return value != null && !value.isBlank();
    }

    /**
     * Comprueba que la longitud de la cadena no exceda {@code max} caracteres.
     */
    public static boolean maxLength(String value, int max) {
        return value == null || value.length() <= max;
    }

    /**
     * Valida el formato de una dirección de correo electrónico.
     */
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Validaciones numéricas
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Comprueba que la cadena represente un número positivo o cero.
     */
    public static boolean isPositiveNumber(String value) {
        if (!notBlank(value)) return false;
        if (!NUMERIC_PATTERN.matcher(value).matches()) return false;
        return new BigDecimal(value).compareTo(BigDecimal.ZERO) >= 0;
    }

    /**
     * Comprueba que la cadena represente un entero no negativo.
     */
    public static boolean isNonNegativeInteger(String value) {
        return notBlank(value) && INTEGER_PATTERN.matcher(value).matches();
    }

    /**
     * Comprueba que el valor {@link BigDecimal} sea mayor que cero.
     */
    public static boolean isGreaterThanZero(BigDecimal value) {
        return value != null && value.compareTo(BigDecimal.ZERO) > 0;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Validaciones de documento
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Valida un DNI peruano (8 dígitos).
     */
    public static boolean isValidDni(String dni) {
        return dni != null && dni.matches("\\d{8}");
    }

    /**
     * Valida un RUC peruano (11 dígitos).
     */
    public static boolean isValidRuc(String ruc) {
        return ruc != null && ruc.matches("\\d{11}");
    }
}
