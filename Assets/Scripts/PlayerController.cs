using UnityEngine;
using UnityEngine.UI;

[RequireComponent(typeof(CharacterController))]
public class PlayerController : MonoBehaviour
{
    public float speed = 5f;
    public float gravity = -9.81f;
    public float mouseSensitivity = 2f;
    public float interactDistance = 3f;
    public float holdDuration = 1f;
    public float waterDuration = 2f;

    CharacterController controller;
    Transform cam;
// VR simulated input (added for VR buttons)
    [HideInInspector] public bool vrHoldE = false;
    [HideInInspector] public bool vrHoldR = false;

    float verticalVelocity;
    float pitch;

    // Interaction state
    float holdTimer;
    float waterTimer;
    bool isHolding;
    bool isWatering;
    bool interactionConsumed;

    PlantingSpot currentSpot;
    PlantingSpot wateringSpot;

    // UI
    Canvas progressCanvas;
    Image progressFill;
    Text progressLabel;

    void Start()
    {
        controller = GetComponent<CharacterController>();
        cam = transform.Find("PlayerCamera");

        Cursor.lockState = CursorLockMode.Locked;
        CreateProgressUI();
    }

    void Update()
    {
        Move();
        Look();

        HandlePlanting();
        HandleWatering();
    }

    // ===================== PLANT / HARVEST =====================
    void HandlePlanting()
    {
        bool plantHeld =
            Input.GetKey(KeyCode.E) ||
            VRKeyboardBridge.PlantHeld;

        if (!plantHeld)
        {
            interactionConsumed = false;
            ResetHold();
            return;
        }

        if (interactionConsumed) return;

        PlantingSpot spot = GetLookedAtSpot();
        if (spot == null) return;

        bool canInteract =
            spot.HasCrop() ||
            Inventory.Instance.GetFirstSeed() != null;

        if (!canInteract) return;

        isHolding = true;
        holdTimer += Time.deltaTime;

        ShowProgress("Planting / Harvesting", holdTimer / holdDuration);

        if (holdTimer >= holdDuration)
        {
            PerformInteraction(spot);
            interactionConsumed = true;
            ResetHold();
        }
    }

    // ===================== WATER =====================
    void HandleWatering()
    {
        bool waterHeld =
            Input.GetKey(KeyCode.R) ||
            VRKeyboardBridge.WaterHeld;

        if (!waterHeld)
        {
            ResetWater();
            return;
        }

        PlantingSpot spot = GetLookedAtSpot();
        if (spot == null || !spot.CanWater()) return;

        isWatering = true;
        wateringSpot = spot;

        waterTimer += Time.deltaTime;
        ShowProgress("Watering", waterTimer / waterDuration, Color.cyan);

        if (waterTimer >= waterDuration)
        {
            spot.WaterPlant();
            ResetWater();
        }
    }

    // ===================== ACTION =====================
    void PerformInteraction(PlantingSpot spot)
    {
        if (spot.HasCrop())
        {
            var items = spot.Harvest();
            if (items != null)
            {
                foreach (var i in items)
                    Inventory.Instance.AddItem(i);
            }
        }
        else
        {
            var seed = Inventory.Instance.GetFirstSeed();
            if (seed != null)
            {
                spot.Plant(seed.itemId);
                Inventory.Instance.RemoveItem(seed.itemId, 1);
            }
        }
    }

    // ===================== RAY =====================
    PlantingSpot GetLookedAtSpot()
    {
        if (!cam) return null;

        Ray ray = new Ray(cam.position, cam.forward);
        if (Physics.Raycast(ray, out RaycastHit hit, interactDistance))
            return hit.collider.GetComponentInParent<PlantingSpot>();

        return null;
    }

    // ===================== MOVEMENT =====================
    void Move()
    {
        float x = Input.GetAxis("Horizontal");
        float z = Input.GetAxis("Vertical");

        Vector3 move = transform.right * x + transform.forward * z;
        move *= speed;

        if (controller.isGrounded && verticalVelocity < 0)
            verticalVelocity = -1f;

        verticalVelocity += gravity * Time.deltaTime;
        move.y = verticalVelocity;

        controller.Move(move * Time.deltaTime);
    }

    void Look()
    {
        float mx = Input.GetAxis("Mouse X") * mouseSensitivity;
        float my = Input.GetAxis("Mouse Y") * mouseSensitivity;

        transform.Rotate(Vector3.up * mx);

        pitch -= my;
        pitch = Mathf.Clamp(pitch, -85f, 85f);
        cam.localEulerAngles = new Vector3(pitch, 0, 0);
    }

    // ===================== UI =====================
    void CreateProgressUI()
    {
        var canvasGO = new GameObject("ProgressCanvas");
        progressCanvas = canvasGO.AddComponent<Canvas>();
        progressCanvas.renderMode = RenderMode.ScreenSpaceOverlay;
        canvasGO.AddComponent<CanvasScaler>();

        var bg = new GameObject("BG");
        bg.transform.SetParent(canvasGO.transform);
        var bgImg = bg.AddComponent<Image>();
        bgImg.color = new Color(0, 0, 0, 0.6f);
        bgImg.rectTransform.sizeDelta = new Vector2(200, 25);
        bgImg.rectTransform.anchoredPosition = new Vector2(0, -50);

        var fill = new GameObject("Fill");
        fill.transform.SetParent(bg.transform);
        progressFill = fill.AddComponent<Image>();
        progressFill.color = Color.white;
        progressFill.rectTransform.anchorMin = new Vector2(0, 0);
        progressFill.rectTransform.anchorMax = new Vector2(0, 1);

        var label = new GameObject("Label");
        label.transform.SetParent(canvasGO.transform);
        progressLabel = label.AddComponent<Text>();
        progressLabel.font = Resources.GetBuiltinResource<Font>("LegacyRuntime.ttf");
        progressLabel.alignment = TextAnchor.MiddleCenter;
        progressLabel.rectTransform.anchoredPosition = new Vector2(0, -80);

        progressCanvas.gameObject.SetActive(false);
    }

    void ShowProgress(string text, float t, Color? color = null)
    {
        progressCanvas.gameObject.SetActive(true);
        progressLabel.text = text;

        progressFill.rectTransform.sizeDelta =
            new Vector2(Mathf.Clamp01(t) * 200f, 25);

        if (color.HasValue)
            progressFill.color = color.Value;
    }

    void ResetHold()
    {
        isHolding = false;
        holdTimer = 0f;
        progressCanvas.gameObject.SetActive(false);
    }

    void ResetWater()
    {
        isWatering = false;
        waterTimer = 0f;
        wateringSpot = null;
        progressCanvas.gameObject.SetActive(false);
    }
}
