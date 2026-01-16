package com.ht.feignapi.util;

public class DistanceCalculator {
    /**
     * 计算两个经纬度点之间的距离（单位：米）
     * @param startLat 起始点纬度
     * @param startLng 起始点经度
     * @param endLat 目标点纬度
     * @param endLng 目标点经度
     * @return 两点之间的距离（米）
     */
    public static double calculateDistance(double startLat, double startLng, double endLat, double endLng) {
        final int R = 6371; // 地球半径（千米）

        // 将角度转换为弧度
        double latDistance = Math.toRadians(endLat - startLat);
        double lngDistance = Math.toRadians(endLng - startLng);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(startLat)) * Math.cos(Math.toRadians(endLat))
                * Math.sin(lngDistance / 2) * Math.sin(lngDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        double distance = R * c; // 距离（千米）

        double number = distance * 1000;

        double rounded = Math.round(number * 100.0) / 100.0;
        return rounded;
    }

    /**
     * 重载方法，可以选择返回单位
     * @param startLat 起始点纬度
     * @param startLng 起始点经度
     * @param endLat 目标点纬度
     * @param endLng 目标点经度
     * @param unit 单位："m"-米, "km"-千米, "mile"-英里
     * @return 两点之间的距离
     */
    public static double calculateDistance(double startLat, double startLng,
                                           double endLat, double endLng, String unit) {
        double distanceInMeters = calculateDistance(startLat, startLng, endLat, endLng);

        switch (unit.toLowerCase()) {
            case "km":
                double number =  distanceInMeters / 1000;
                double rounded = Math.round(number * 100.0) / 100.0;
                return rounded;


            case "mile":
                double numberMile =  distanceInMeters / 1609.34;
                double roundedMile = Math.round(numberMile * 100.0) / 100.0;
                return roundedMile;
            case "m":
            default:
                double numberDefault =   distanceInMeters;
                double roundedDefault = Math.round(numberDefault * 100.0) / 100.0;
                return roundedDefault;
        }
    }

    // 测试示例
    public static void main(String[] args) {
        // 北京天安门坐标
        double beijingLat = 39.9087;
        double beijingLng = 116.3975;

        // 上海外滩坐标
        double shanghaiLat = 31.2304;
        double shanghaiLng = 121.4737;

        double distance = calculateDistance(beijingLat, beijingLng, shanghaiLat, shanghaiLng);
        System.out.printf("北京到上海的距离：%.2f 米\n", distance);
        System.out.printf("北京到上海的距离：%.2f 千米\n",
                calculateDistance(beijingLat, beijingLng, shanghaiLat, shanghaiLng, "km"));
        System.out.printf("北京到上海的距离：%.2f 英里\n",
                calculateDistance(beijingLat, beijingLng, shanghaiLat, shanghaiLng, "mile"));
    }
}
