package app.util;

import java.net.URL;

/**
 * A util used to load resources
 */
public class ResourceLoader {
    /**
     * Loads a resource
     * 
     * @param fileName the file name
     * @return the url of the resource
     */
    public static URL loadResource(String fileName) {
        ResourceLoader obj = new ResourceLoader();
        URL url = obj.getClass().getClassLoader().getResource(fileName);
        return url;
    }
}