using System.Collections;
using System.Collections.Generic;
using UnityEngine;
using UnityEngine.UI;

public class KeyDialogue1 : MonoBehaviour
{
    [SerializeField]
    public Dialogue dialogue;
    public Text KeyText;

    private DialogueManager theDM;
    public static int dialogueIndex = 0;
    public static bool hasInteracted = false;

    // Start is called before the first frame update
    void Start()
    {
        theDM = FindObjectOfType<DialogueManager>();
    }

    private void OnTriggerEnter2D(Collider2D collision)
    {
        if (collision.gameObject.CompareTag("Player") && !hasInteracted && Input.GetKeyDown(KeyCode.Z))
        {
            dialogueIndex++;
            KeyText.text = "X " +dialogueIndex.ToString();
            DialogueManager.instance.ShowDialogue(dialogue);
            hasInteracted = true;
        }
    }
}