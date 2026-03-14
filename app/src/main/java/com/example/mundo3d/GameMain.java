package com.example.mundo3d;

import com.jme3.app.SimpleApplication;
import com.jme3.texture.Texture;
import com.jme3.light.DirectionalLight;
import com.jme3.material.Material;
import com.jme3.math.*;
import com.jme3.scene.Geometry;
import com.jme3.scene.shape.Box;
import com.jme3.input.controls.*;
import com.jme3.input.KeyInput;
import com.jme3.scene.shape.Quad;
import com.jme3.math.FastMath;

public class GameMain extends SimpleApplication implements ActionListener {

    private Geometry jugador;

    public static void main(String[] args) {
        GameMain app = new GameMain();
        app.start();
    }

    @Override
    public void simpleInitApp() {

        crearLuz();
        crearSuelo();
        crearJugador();
        configurarCamara();
        configurarControles();
    }

    private void crearLuz(){

        DirectionalLight sol = new DirectionalLight();
        sol.setDirection(new Vector3f(-1,-1,-1));

        rootNode.addLight(sol);
    }

    private void crearSuelo(){

        Box suelo = new Box(20,0.1f,20);

        suelo.scaleTextureCoordinates(new Vector2f(10, 10));

        Geometry terreno = new Geometry("Suelo", suelo);

        Material mat = new Material(assetManager,
                "Common/MatDefs/Misc/Unshaded.j3md");

        Texture texturaPasto = assetManager.loadTexture("Textures/pasto.jpg");

        texturaPasto.setWrap(Texture.WrapMode.Repeat);

        mat.setTexture("ColorMap", texturaPasto);

        terreno.setMaterial(mat);

        rootNode.attachChild(terreno);
    }

    private void crearJugador(){
        Quad modeloPaloma = new Quad(1, 1);
        jugador = new Geometry("Jugador", modeloPaloma);
        Material mat = new Material(assetManager,
                "Common/MatDefs/Misc/Unshaded.j3md");
        Texture texturaPaloma = assetManager.loadTexture("Textures/paloma.png");
        mat.setTexture("ColorMap", texturaPaloma);
        mat.getAdditionalRenderState().setBlendMode(com.jme3.material.RenderState.BlendMode.Alpha);
        jugador.setQueueBucket(com.jme3.renderer.queue.RenderQueue.Bucket.Transparent);

        jugador.setMaterial(mat);

        jugador.rotate(-FastMath.HALF_PI, 0, 0);

        jugador.center();

        jugador.setLocalTranslation(0, 0.5f, 0);

        rootNode.attachChild(jugador);
    }

    private void configurarCamara(){

        cam.setLocation(new Vector3f(0,6,10));
        cam.lookAt(jugador.getLocalTranslation(), Vector3f.UNIT_Y);
    }

    private void configurarControles(){

        inputManager.addMapping("Izquierda",
                new KeyTrigger(KeyInput.KEY_A));

        inputManager.addMapping("Derecha",
                new KeyTrigger(KeyInput.KEY_D));

        inputManager.addMapping("Adelante",
                new KeyTrigger(KeyInput.KEY_W));

        inputManager.addMapping("Atras",
                new KeyTrigger(KeyInput.KEY_S));

        inputManager.addListener(this,
                "Izquierda","Derecha","Adelante","Atras");
    }

    @Override
    public void onAction(String name, boolean keyPressed, float tpf) {

        if(!keyPressed) return;

        if(name.equals("Izquierda"))
            jugador.move(-1,0,0);

        if(name.equals("Derecha"))
            jugador.move(1,0,0);

        if(name.equals("Adelante"))
            jugador.move(0,0,-1);

        if(name.equals("Atras"))
            jugador.move(0,0,1);
    }
}