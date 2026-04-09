using System.Collections;
using System.Collections.Generic;
using UnityEngine;

public class PlayerMovement : MonoBehaviour
{
    public Rigidbody rb;
    public float forwardForce = 850f;
    public float sidewaysForce = 25f;
    //private float movementSpeed = 5f;

    // Start is called before the first frame update
    void Start()
    {

    }

    // Update is called once per frame
    void FixedUpdate()
    {
        rb.AddForce(0, 0, forwardForce * Time.deltaTime);

        if (Input.GetKey("d"))
        {
            rb.AddForce(sidewaysForce * Time.deltaTime, 0, 0, ForceMode.VelocityChange);
        }

        if (Input.GetKey("a"))
        {
            rb.AddForce(-sidewaysForce * Time.deltaTime, 0, 0, ForceMode.VelocityChange);
        }

        /*Vector3 direction = Vector3.zero;

        if (Input.GetKey("a"))
        {
            direction += new Vector3(-sidewaysForce, 0, 0);
        }
        if (Input.GetKey("d"))
        {
            direction += new Vector3(sidewaysForce, 0, 0);
        }

        if (direction != Vector3.zero)
        {
            direction.Normalize();
            transform.Translate(direction * movementSpeed * Time.deltaTime);
        }*/

        if(rb.position.y < -1f)
        {
            FindObjectOfType<GameManager>().EndGame();
        }
    }
}
