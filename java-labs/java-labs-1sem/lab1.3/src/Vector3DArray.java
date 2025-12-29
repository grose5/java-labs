public class Vector3DArray {
    private Vector3D[] vectors3D;

    public Vector3DArray(int size) {
        vectors3D = new Vector3D[size];

        for (int i = 0; i < size; i++) {
            vectors3D[i] = new Vector3D();
        }
    }

    public int size() {
        return vectors3D.length;
    }

    public void setVector(int i, Vector3D vect) {
        vectors3D[i] = vect;
    }

    public double maxVectorLength() {
        double maxLen = 0;
        double currentLen = 0;
        for (int i = 0; i < vectors3D.length; i++) {
            currentLen = vectors3D[i].lengthOfVector();
            if (currentLen > maxLen) {
                maxLen = currentLen;
            }
        }
        return maxLen;
    }

    public int findVector(Vector3D vect) {
        int index = 0;
        for (Vector3D item : vectors3D) {
            if (item.equalityOfVectors(vect)) return index;
            index++;
        }
        return -1;
    }

    public Vector3D sumVectors() {
        Vector3D vec = new Vector3D();
        Vector3DProcessor processor = new Vector3DProcessor();
        for (Vector3D item : vectors3D) {
            vec = processor.add(vec, item);
        }
        return vec;
    }



    public Vector3D linearCombination(double[] arrNum) {
        Vector3D vec = new Vector3D();
        if (vectors3D.length != arrNum.length) return vec;
        double num;
        int i = 0;
        Vector3DProcessor processor = new Vector3DProcessor();
        for (Vector3D item : vectors3D) {
            num = arrNum[i];
            Vector3D scaled = new Vector3D(item.getX() * num, item.getY() * num, item.getZ() * num);
            vec = processor.add(vec, scaled);
            i++;
        }
        return vec;
    }

    public Point3D[] shiftPoints(Point3D point) {
        Point3D[] arr = new Point3D[vectors3D.length];

        double xP = point.getX();
        double yP = point.getY();
        double zP = point.getZ();
        double xV, yV, zV;

        for (int i = 0; i < vectors3D.length; i++) {
            arr[i] = new Point3D();
            xV = vectors3D[i].getX();
            yV = vectors3D[i].getY();
            zV = vectors3D[i].getZ();

            arr[i].setXYZ(xP + xV, yP + yV, zP + zV);
        }
        return arr;
    }
}
