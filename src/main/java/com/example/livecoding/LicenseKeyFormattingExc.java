package com.example.livecoding;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class LicenseKeyFormattingExc {

    public static void main(String[] args) {
        String input = "2-5g-3-J";
        Integer k = 2;
        String output = formatLicenseKey(input, k);
        System.out.println(output);

    }

    private static String formatLicenseKey(String input, Integer k) {
        StringBuilder output = new StringBuilder();
        var listOfParts = Arrays.asList(input.split("-"));
        var firstElement = listOfParts.getFirst();
        output.append(firstElement.toUpperCase());
        List<String> restOfTheElements = listOfParts.subList(1, listOfParts.size());
        Optional<String> allTheRestElements = restOfTheElements.stream().reduce((acum, next) -> acum.toUpperCase() + next.toUpperCase());
        if (allTheRestElements.isEmpty()) {
            return output.toString();
        }
        String restOfElementsToGroup = allTheRestElements.get();
        String currentRestOfElements = restOfElementsToGroup;
        for (int i = 0; i < restOfElementsToGroup.length(); i = i+ k) {
            output.append("-");
            int currentLength = Math.min(k, currentRestOfElements.length());
            output.append(currentRestOfElements.substring(0, currentLength));
            currentRestOfElements = restOfElementsToGroup.substring(i + currentLength, restOfElementsToGroup.length());
        }
        return output.toString();
    }
}
