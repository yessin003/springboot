using UnityEngine;
using UnityEngine.InputSystem;

public class VRHoldButtons : MonoBehaviour
{
    [Header("References")]
    public PlayerController player;

    [Header("VR Input Actions")]
    public InputActionReference plantVR;
    public InputActionReference waterVR;

    void OnEnable()
    {
        if (plantVR != null && plantVR.action != null)
        {
            plantVR.action.started += OnPlantStarted;
            plantVR.action.canceled += OnPlantCanceled;
            plantVR.action.Enable();
        }
        else
        {
            Debug.LogError("❌ PlantVR is not assigned");
        }

        if (waterVR != null && waterVR.action != null)
        {
            waterVR.action.started += OnWaterStarted;
            waterVR.action.canceled += OnWaterCanceled;
            waterVR.action.Enable();
        }
        else
        {
            Debug.LogError("❌ WaterVR is not assigned");
        }
    }

    void OnDisable()
    {
        if (plantVR != null && plantVR.action != null)
        {
            plantVR.action.started -= OnPlantStarted;
            plantVR.action.canceled -= OnPlantCanceled;
        }

        if (waterVR != null && waterVR.action != null)
        {
            waterVR.action.started -= OnWaterStarted;
            waterVR.action.canceled -= OnWaterCanceled;
        }
    }

    // -------- PLANT --------
    void OnPlantStarted(InputAction.CallbackContext ctx)
    {
        if (player == null)
        {
            Debug.LogError("❌ Player is NULL in VRHoldButtons");
            return;
        }

        player.vrHoldE = true;
    }

    void OnPlantCanceled(InputAction.CallbackContext ctx)
    {
        if (player != null)
            player.vrHoldE = false;
    }

    // -------- WATER --------
    void OnWaterStarted(InputAction.CallbackContext ctx)
    {
        if (player != null)
            player.vrHoldR = true;
    }

    void OnWaterCanceled(InputAction.CallbackContext ctx)
    {
        if (player != null)
            player.vrHoldR = false;
    }
}
