using System.Collections;
using System.Collections.Generic;
using UnityEngine;

public class HitEnemy : MonoBehaviour
{

    void OnCollisionEnter(Collision collision)
    {
        if (collision.collider.tag == "Obstacle")
        {
            PlayerMovement.score = PlayerMovement.score + 10;
            Destroy(collision.gameObject);
            Destroy(this.gameObject);
            MusicController.PlaySound("hit");
        }
    }
}