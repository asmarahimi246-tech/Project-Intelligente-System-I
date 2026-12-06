package app.games.framework.game.mathComponents;

/**
 * An immutable two-dimensional vector with integer components.
 *
 * @param x the vector's x component
 * @param y the vector's y component
 */
public record Vector2(int x, int y) {

    /** The zero vector, {@code (0, 0)}. */
    public static final Vector2 ZERO = new Vector2(0, 0);

    @Override
    public final String toString() {
        return "[" + x + "|" + y + "]";
    }

    /**
     * Returns the sum of this vector and another vector.
     *
     * @param other the vector to add
     * @return the resulting vector
     */
    public Vector2 add(Vector2 other) {
        return new Vector2(x + other.x, y + other.y);
    }

    /**
     * Returns the difference between this vector and another vector.
     *
     * @param other the vector to subtract
     * @return the resulting vector
     */
    public Vector2 subtract(Vector2 other) {
        return new Vector2(x - other.x, y - other.y);
    }

    /**
     * Returns this vector multiplied by an integer scalar.
     *
     * @param scalar the integer to multiply by
     * @return the resulting vector
     */
    public Vector2 multiply(int scalar) {
        return new Vector2(x * scalar, y * scalar);
    }

    /**
     * Returns this vector divided by an integer scalar. Any fractional
     * component is discarded.
     *
     * @param scalar the integer to divide by
     * @return the resulting vector
     * @throws IllegalArgumentException if {@code scalar} is zero
     */
    public Vector2 divide(int scalar) {
        if (scalar == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return new Vector2(x / scalar, y / scalar);
    }

    /**
     * Returns the square of this vector's magnitude.
     *
     * @return {@code x * x + y * y}
     */
    public int magnitudeSquared() {
        return x * x + y * y;
    }

    /**
     * Returns this vector's magnitude, rounded down to the nearest integer.
     *
     * @return the integer magnitude
     */
    public int magnitude() {
        return (int) Math.sqrt(magnitudeSquared());
    }

    /**
     * Returns an integer vector in the same direction as this vector.
     * Because the components are integers, the result may not have a
     * magnitude of exactly one. A zero vector returns {@link #ZERO}.
     *
     * @return the normalized vector, or {@link #ZERO} for a zero vector
     */
    public Vector2 normalized() {
        int length = magnitude();
        return length == 0 ? ZERO : divide(length);
    }

    /**
     * Returns the dot product of this vector and another vector.
     *
     * @param other the vector to calculate the dot product with
     * @return the dot product
     */
    public int dot(Vector2 other) {
        return x * other.x + y * other.y;
    }

    /**
     * Returns the scalar cross product of this vector and another vector.
     * In 2D, this is the z component of their 3D cross product.
     *
     * @param other the vector to calculate the cross product with
     * @return the scalar cross product
     */
    public int cross(Vector2 other) {
        return x * other.y - y * other.x;
    }

    /**
     * Returns the integer distance from this vector to another vector,
     * rounded down to the nearest integer.
     *
     * @param other the other vector
     * @return the integer distance between the vectors
     */
    public int distanceTo(Vector2 other) {
        return subtract(other).magnitude();
    }

    /**
     * Returns a vector perpendicular to this one, rotated 90 degrees
     * counterclockwise: {@code (-y, x)}.
     *
     * @return the perpendicular vector
     */
    public Vector2 perpendicular() {
        return new Vector2(-y, x);
    }
}