using System.Collections;
using System.Collections.Generic;
using UnityEngine;
using UnityEngine.SceneManagement;

public class MoveMyShip : MonoBehaviour
{
    private float movementSpeed = 5f;
    public static int myScore = 0;
    public float myTime = 0.0f;
    private AudioSource m_MyAudioSource;

    public GameObject myEnemy;


    // Start is called before the first frame update
    void Start()
    {
        
    }

    // Update is called once per frame
    void Update()
    {

        float horizontalInput = Input.GetAxis("Horizontal"); 

        transform.position = transform.position + new Vector3(horizontalInput * movementSpeed * Time.deltaTime, 0, 0);

        myTime = Time.time;

        if((myTime >= 2) && (myTime <= 2.1))
        {
            Vector3 posicao;
            float x = 0;
            float y = 8;
            float z = -5;

            posicao = new Vector3(x, y, z);
            GameObject NewEnemyShip;
            NewEnemyShip = Instantiate(myEnemy, posicao, transform.rotation);

        }

    }


    void OnGUI()
    {

        GUI.Label(new Rect(100, 50, 380, 100), "SCORE = " + myScore);

        GUI.Label(new Rect(100, 100, 380, 100), "TIME = " + myTime);

    }

    void OnCollisionEnter(Collision collision)
    {

        if (collision.gameObject.name == "EnemyShip")
        {
            SceneManager.LoadScene(0);
        }

    }

}
