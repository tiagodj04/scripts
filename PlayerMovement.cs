using System.Collections;
using System.Collections.Generic;
using UnityEngine;

public class PlayerMovement : MonoBehaviour
{
    public Rigidbody rb;
    public float sidewaysForce = 25f;
    private float movementSpeed = 10f;
    public static int score = 0;

    // Update is called once per frame
    void FixedUpdate()
    {
        Vector3 direction = Vector3.zero;

        if (Input.GetKey("a"))
        {
            direction += new Vector3(0, 0, -sidewaysForce);
        }
        if (Input.GetKey("d"))
        {
            direction += new Vector3(0, 0, sidewaysForce);
        }

        if (direction != Vector3.zero)
        {
            direction.Normalize();
            transform.Translate(direction * movementSpeed * Time.deltaTime);
        }
    }
}
