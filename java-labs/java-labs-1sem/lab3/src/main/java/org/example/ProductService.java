package org.example;

public class ProductService {
    public static int countByFilter(ProductBatch batch, IFilter filter) {
        if (batch == null || filter == null) {
            return 0;
        }
        int count = 0;
        for (IPackedItem product : batch.getProducts()) {
            if (filter.apply(product.getName())) {
                count++;
            }
        }
        return count;
    }


    public static int countByFilterDeep(ProductBatch batch, IFilter filter) {
        if (batch == null || filter == null) {
            return 0;
        }
        int count = 0;
        for (IPackedItem product : batch.getProducts()) {
            count += containsItem(product, filter);
        }
        return count;
    }

    private static int containsItem(IPackedItem product, IFilter filter) {
        if (product == null) {
            return 0;
        }
        if (product instanceof PackagedSetProduct) {
            PackagedSetProduct set = (PackagedSetProduct) product;
            int total = 0;
            for (IPackedItem it : set.getItems()) {
                total += containsItem(it, filter);
            }
            return total;
        }
        return filter.apply(product.getName()) ? 1 : 0;
    }

    public static boolean checkAllWeighted(ProductBatch batch) {
        if (batch == null) {
            return true;
        }
        for (IPackedItem product : batch.getProducts()) {
            if (!isWeighted(product)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isWeighted(IPackedItem product) {
        if (product == null) {
            return false;
        }
        if (product instanceof PackageWeightedProduct) {
            return true;
        }
        if (product instanceof PackagedSetProduct) {
            PackagedSetProduct set = (PackagedSetProduct) product;
            for (IPackedItem it : set.getItems()) {
                if (!isWeighted(it)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}

