using System.Collections;
using System.Collections.Generic;
using UnityEngine;
using UnityEngine.UI;

public class Score : MonoBehaviour
{
    public Transform player;
    public Text scoreText;
    int pos = 14;

    // Update is called once per frame
    void Update()
    {
        scoreText.text = (player.position.z+pos).ToString("0");
    }
}
