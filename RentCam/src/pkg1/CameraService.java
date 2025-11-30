package pkg1;

import java.util.ArrayList;
import java.util.List;
public class CameraService {
    private List<Camera> cameras;
    private int nextId = 1;

    public CameraService() {
        cameras = new ArrayList<>();
    }

    public Camera addCamera(String brand, String model, double price, String owner) {
        Camera cam = new Camera(nextId++, brand, model, price, owner);
        cameras.add(cam);
        return cam;
    }

    public boolean removeCamera(int id, String username) {
        for (Camera cam : cameras) {
            if (cam.getId() == id && cam.getOwner().equals(username)) {
                cameras.remove(cam);
                return true;
            }
        }
        return false;
    }

    public List<Camera> getAllCameras() {
        return cameras;
    }

    public List<Camera> getAvailableCameras() {
        List<Camera> result = new ArrayList<>();
        for (Camera cam : cameras) {
            if (cam.getStatus().equals("Available")) {
                result.add(cam);
            }
        }
        return result;
    }

    public List<Camera> getUserCameras(String username) {
        List<Camera> result = new ArrayList<>();
        for (Camera cam : cameras) {
            if (cam.getOwner().equals(username)) {
                result.add(cam);
            }
        }
        return result;
    }

    public Camera getCameraById(int id) {
        for (Camera cam : cameras) {
            if (cam.getId() == id) return cam;
        }
        return null;
    }
}