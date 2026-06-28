AppTitle "Emelyn Low Poly w/ Texture Paint"
Const screen_width = 1024: Const screen_height = 768
Graphics3D screen_width,screen_height,0,2

InitDX7Hack()
DisableTextureFilters()


font = LoadFont("modern goth.ttf",60)

Const fps_cap = 60
fps_timer = CreateTimer(fps_cap)


light = CreateLight()

camera = CreateCamera()
CameraViewport camera,0,0,screen_width,screen_height
PositionEntity camera,0,1.5,-5
RotateEntity camera,0,0,0

yaw_rot_angle# = 0
yaw_rot_speed# = 1.0





emelyn_mesh = LoadMesh("emelyn_low_poly_head6.b3d")

PositionEntity emelyn_mesh,0,-2,2
scale_factor = 2.0
ScaleEntity emelyn_mesh,scale_factor,scale_factor,scale_factor
emelyn_texture = LoadTexture("emmy_base.png")
EntityTexture emelyn_mesh,emelyn_texture


CameraClsColor camera,0,0,0
Const ESC_KEY = 1
run = True
While run
	WaitTimer(fps_timer)
	If KeyHit(ESC_KEY) Then
		run = False
	EndIf
	
	
	
	RotateEntity emelyn_mesh,0,yaw_rot_angle#,0
	
	yaw_rot_angle# = yaw_rot_angle# + yaw_rot_speed#
	If yaw_rot_angle# > 360 Then
		yaw_rot_angle# = 0
	EndIf
	
	UpdateWorld
	RenderWorld
	
	SetFont font
	Color 255,0,255
	Text screen_width/2,screen_height*0.9,"Emelyn Low Poly Head Model + Texture Paint",True,True
	
	
	Flip	
Wend
FlushKeys
WaitKey
End




Const D3DTSS_MAGFILTER = 16
Const D3DTSS_MINFILTER = 17
Const D3DTSS_MIPFILTER = 18
;Const D3DTSS_MIPMAPLODBIAS = 19
;Const D3DTSS_MAXMIPLEVEL = 20

Const D3DTEXF_NONE = 0 
Const D3DTEXF_POINT = 1
Const D3DTEXF_LINEAR = 2

Function InitDX7Hack()
	DX7DBF_SetSystemProperties( SystemProperty("Direct3D7"), SystemProperty("Direct3DDevice7"), SystemProperty("DirectDraw7"), SystemProperty("AppHWND"), SystemProperty("AppHINSTANCE") )
End Function

Function DisableTextureFilters()
	;DX7DBF_SetMipmapLODBias( -10.0, 0 )
	For Level = 0 To 7
		DX7DBF_SetTextureStageState( Level, D3DTSS_MAGFILTER, D3DTEXF_POINT )
		DX7DBF_SetTextureStageState( Level, D3DTSS_MINFILTER, D3DTEXF_POINT )
		DX7DBF_SetTextureStageState( Level, D3DTSS_MIPFILTER, D3DTEXF_POINT  )
	Next
End Function




;~IDEal Editor Parameters:
;~C#Blitz3D