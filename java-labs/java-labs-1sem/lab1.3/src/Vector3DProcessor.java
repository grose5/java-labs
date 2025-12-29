public class Vector3DProcessor {

    public Vector3D add(Vector3D v1, Vector3D v2) {
        return new Vector3D(v1.getX() + v2.getX(), v1.getY() + v2.getY(), v1.getZ() + v2.getZ());
    }

    public Vector3D subtract(Vector3D v1, Vector3D v2) {
        return new Vector3D(v1.getX() - v2.getX(), v1.getY() - v2.getY(), v1.getZ() - v2.getZ());
    }

    public double scalarProduct(Vector3D v1, Vector3D v2) {
        return v1.getX() * v2.getX() + v1.getY() * v2.getY() + v1.getZ() * v2.getZ();
    }

    public Vector3D vectorProduct(Vector3D a, Vector3D b) {// axb
        double xNew = a.getY() * b.getZ() - a.getZ() * b.getY();
        double yNew = a.getZ() * b.getX() - a.getX() * b.getZ();
        double zNew = a.getX() * b.getY() - a.getY() * b.getX();
        return new Vector3D(xNew, yNew, zNew);
    }

    public boolean isCollinear(Vector3D a, Vector3D b) {
        return vectorProduct(a, b).equalityOfVectors(new Vector3D());
    }
}
