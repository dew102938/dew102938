using System.Collections;
using System.Collections.Generic;
using UnityEngine;
using UnityEngine.UI;

public class oxygenBarSlider : MonoBehaviour
{
    public static Slider slider;
    public float decreaseInterval = 1f;
    public float decreaseAmount = 0.1f;
    public GameObject player;
    public Text key;

    private bool isGameOver = false; 

    private void Start()
    {
        slider = FindObjectOfType<Slider>();

        StartCoroutine(DecreaseSliderValue());
    }

    private IEnumerator DecreaseSliderValue()
    {
        while (!isGameOver)
        {
            slider.value -= decreaseAmount;

            if (slider.value <= 0f)
            {
                slider.value = 0f;
                GameOver();
            }

            yield return new WaitForSeconds(decreaseInterval);
        }
    }

    private IEnumerator ResetPlayerPosition()
    {
        yield return new WaitForSeconds(5f); 

        player.transform.position = new Vector3(0, -200, 0);
        Camera.main.transform.position = new Vector3(0, -200, -10);

        slider.value = 1;

        KeyDialogue1.dialogueIndex = 0;

        isGameOver = false;

        StartCoroutine(DecreaseSliderValue());
    }

    private void GameOver()
    {
        isGameOver = true;

        // 게임오버 처리를 수행하는 코드를 작성합니다.
        // 예를 들어, 게임 오브젝트 비활성화, 게임 오버 UI 표시 등을 수행할 수 있습니다.

        player.transform.position = new Vector3(1405, -130, 0);
        Camera.main.transform.position = new Vector3(1405, -130, -10);

        KeyDialogue1.hasInteracted = false;
        KeyDialogue2.hasInteracted = false;
        KeyDialogue3.hasInteracted = false;
        KeyDialogue4.hasInteracted = false;
        KeyDialogue5.hasInteracted = false;

        key.text = "X 0";

        StartDialogue startDialogue = FindObjectOfType<StartDialogue>();
        if (startDialogue != null)
        {
            Collider2D collider = startDialogue.GetComponent<Collider2D>();
            if (collider != null)
            {
                collider.enabled = true;
            }
        }

        StartCoroutine(ResetPlayerPosition());

        Debug.Log("Game Over!");
    }
}
