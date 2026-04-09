using System.Collections;
using System.Collections.Generic;
using UnityEngine;

public class SpawnEnemy : MonoBehaviour
{
    public GameObject enemyPrefab;
    public float temporizador = 0.5f;
    public float delay = 0.5f;

    // Update is called once per frame
    void Update()
    {
        temporizador -= Time.deltaTime;
        if (temporizador <= 0)
        {
            Vector3 enemyPosition = transform.position;
            enemyPosition.z = Random.Range(-8, 8);
            enemyPosition.y = 8f;
            enemyPosition.x = 1.67f;

            transform.position = enemyPosition;
            Instantiate(enemyPrefab, transform.position, transform.rotation);
            delay = Random.Range(1, 3);
            temporizador = delay;
        }
    }
}
