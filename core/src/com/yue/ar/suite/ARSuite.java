package com.yue.ar.suite;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class ARSuite extends ApplicationAdapter {

	Texture texture = null;

	Stage stage;
	SpriteBatch batch;
	Texture img;

	MyActor king , ace ;

	@Override
	public void create () {
		stage = new Stage(new ScreenViewport());
		Group group = new Group();

		Image tableImg = new Image(new Texture(Gdx.files.internal("deck.png")));
		Image aceImg = new Image(new Texture(Gdx.files.internal("ace.png")));
		Image kingImg = new Image(new Texture(Gdx.files.internal("king.jpg")));

		tableImg.setName("table");
		aceImg.setName("ace");
		kingImg.setName("king");

		 // 加入的順序 跟畫的順序是一致的，最後畫的在最上面
		group.addActor(tableImg);
		group.addActor(kingImg);
		group.addActor(aceImg);


		kingImg.setPosition(300,150);
		aceImg.setPosition(400,150);


		// 还可以设置演员的绘制顺序（ZIndex 属性）

        /*
         * ZIndex 属性说明:
         *
         * 当组中有许多演员时, 如果某些演员有重叠部分, 往往需要规定演员的绘制顺序, 例如背景先绘制,
         * 人物后绘制, 在 Actor 中使用 ZIndex 属性来表示绘制顺序, ZIndex 值越大越后绘制, 即显示越靠前。
         *
         * ZIndex 属性值其实对应的是 Group 中的演员数组对象中演员所在的索引位置（添加到 Group 中的演员的默认添加到数组的最后位置）。
         * 绘制时 Group 将遍历数组依次绘制演员, 则越靠后（ZIndex/index 越大）的元素越后绘制（即显示越靠前）。
         *
         * 因此, 必须先将 Actor 添加到 Group（或 Stage, 因为 Stage 也是通过 Group 管理其中的演员）中之后才能操作 ZIndex 属性,
         * 否则 ZIndex 属性没有意义。
         *
         * // 获取演员的索引, 如果 actor 没有添加到 Group/Stage 中, 将返回 -1
         * int index = actor.getZIndex();
         *
         * // 设置演员的索引（实际上是将数组中的演员元素移动到指定的索引位置, 可能会引起其他演员的 ZIndex 值跟着改变）
         * // 如果 actor 没有添加到 Group/Stage 中, 设置 ZIndex 属性无效
         * actor.setZIndex(int index);
         */

	}

	@Override
	public void render () {

		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		stage.act(Gdx.graphics.getDeltaTime());
		stage.draw();
	}
	
	@Override
	public void dispose () {

		if(texture != null){
			texture.dispose();
		}

		if(stage != null){
			stage.dispose();
		}

	}
}
