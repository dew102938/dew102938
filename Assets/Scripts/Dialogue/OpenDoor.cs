using System.Collections;
using System.Collections.Generic;
using UnityEngine;
using UnityEngine.UI;

public class OpenDoor : MonoBehaviour
{
    [SerializeField]
    public Dialogue dialogue;
    public SpriteRenderer lock2;
    public SpriteRenderer sword;
    public SpriteRenderer door;

    private DialogueManager theDM;


    // Start is called before the first frame update
    void Start()
    {
        theDM = FindObjectOfType<DialogueManager>();
    }


    private void OnTriggerEnter2D(Collider2D collision)
    {
        if (collision.gameObject.CompareTag("Player") && Input.GetKeyDown(KeyCode.Z) && KeyDialogue1.dialogueIndex == 5)
        {
            DialogueManager.instance.ShowDialogue(dialogue);
            Destroy(lock2.gameObject);
            Destroy(sword.gameObject);
            Destroy(door.gameObject);
            oxygenBarSlider.slider.value = 1f;
        }
    }
}
