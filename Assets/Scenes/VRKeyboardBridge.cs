using UnityEngine;

public class VRKeyboardBridge : MonoBehaviour
{
    public static bool PlantHeld;
    public static bool WaterHeld;

    void Update()
    {
        // Mouse simulates VR controller buttons
        PlantHeld = Input.GetMouseButton(0); // Left click
        WaterHeld = Input.GetMouseButton(1); // Right click
    }
}
