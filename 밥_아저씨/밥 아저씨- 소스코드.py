from tkinter import *
from tkinter.colorchooser import *
from tkinter.simpledialog import *
from tkinter import filedialog
from PIL import Image, ImageTk

##함수 선언 부분 ##


# 마우스 클릭 시 실행되는 함수
def mouseClick(event):
    global x1, y1, x2, y2 # 전역변수로 쓰인 변수를 이 함수 내부에서 사용
    x1 = event.x # x1, y1를 이벤트가 발생한 좌표값으로 설정
    y1 = event.y
    

# 마우스 클릭 해제(드롭)시 실행되는 함수
def mouseDrop(event):
    global x1, y1, x2, y2, penWidth, penColor
    x2 = event.x # x2, y2를 이벤트가 발생한 좌표값으로 설정
    y2 = event.y
    canvas.create_line(x1, y1, x2, y2, width = penWidth, fill= penColor)
    # 지정된 좌표 및 선 두께, 색상을 이용하여 선을 만들기

def straight():
    global t
    t="straight"
    canvas.bind("<ButtonRelease-1>",mouseDrop)
def curveLine(event):
    if t=="curve":
        global x1,y1,penWidth,penColor
        canvas.create_line(x1,y1,event.x,event.y,width=penWidth,fill=penColor)
        x1=event.x
        y1=event.y
def curve():
    global t
    t="curve"
    canvas.bind("<B1-Motion>",curveLine)
def starLine(event): 
    global x1,y1,penWidth,penColor
    canvas.create_text(x1,y1,text="*",font=("나눔고딕코딩",penWidth+15),fill=penColor)
    x1=event.x
    y1=event.y
def star():
    canvas.bind("<B1-Motion>",starLine)
def heartLine(event): 
    global x1,y1,penWidth,penColor
    canvas.create_text(x1,y1,text="♡",font=("나눔고딕코딩",penWidth+15),fill=penColor)
    x1=event.x
    y1=event.y
def heart():
    canvas.bind("<B1-Motion>",heartLine)
    
    
# 선 색상 선택 버튼 클릭 시 실행되는 함수
def getColor():
    global penColor
    color = askcolor()
    penColor = color[1]

    
# 선 두께 결정 버튼 클릭 시 실행되는 함수
def getWidth():
    global penWidth
    penWidth = askinteger("선 두께", "선 두께(1~10)를 입력하세요", minvalue = 1, maxvalue = 10)


def eraser():
    global penColor
    penColor="#f1f1f1"
    curve()
def eraserWidth():
    global penWidth
    penWidth=askinteger("지우개 두께","지우개 두께(1~10)을 입력하세요",minvalue=1,maxvalue=10)
def eraserEnd():
    global penColor
    penColor="black"
    
def allClear():
    canvas.delete("all")
def getShape(shape):
    if shape=='c':
        canvas.create_circle(x1,y1,x2,y2,width=penWidth,fill=penColor)


# 복귀 버튼 클릭 시 실행되는 함수
def comeback():
    canvas.bind("<Button-1>", mouseClick)
    canvas.bind("<ButtonRelease-1>", mouseDrop)
    

#사각형 버튼 클릭 시 실행되는 함수
def drawRectangle():
    canvas.bind("<Button-1>", mouseClickRectangle)
    canvas.bind("<ButtonRelease-1>", mouseDropRectangle)

def mouseClickRectangle(event):
    global x1, y1, x2, y2
    x1 = event.x
    y1 = event.y

def mouseDropRectangle(event):
    global x1, y1, x2, y2, penWidth, penColor
    x2 = event.x
    y2 = event.y
    canvas.create_rectangle(x1, y1, x2, y2, width=penWidth, outline=penColor)


#원 버튼 클릭 시 실행되는 함수
def drawCircle():
    canvas.bind("<Button-1>", mouseClickCircle)
    canvas.bind("<ButtonRelease-1>", mouseDropCircle)

def mouseClickCircle(event):
    global x1, y1, x2, y2
    x1 = event.x
    y1 = event.y

def mouseDropCircle(event):
    global x1, y1, x2, y2, penWidth, penColor
    x2 = event.x
    y2 = event.y
    radius = abs(x2 - x1)  # 반지름은 x좌표의 차이의 절댓값으로 설정
    canvas.create_oval(x1 - radius, y1 - radius, x1 + radius, y1 + radius, width=penWidth, outline=penColor)

    
#직각삼각형 버튼 클릭 시 실행되는 함수  
def drawTriangle():
    canvas.bind("<Button-1>", mouseClickTriangle)
    canvas.bind("<ButtonRelease-1>", mouseDropTriangle)

def mouseClickTriangle(event):
    global x1, y1, x2, y2, x3, y3
    x1 = event.x
    y1 = event.y

def mouseDropTriangle(event):
    global x1, y1, x2, y2, x3, y3, penWidth, penColor
    x2 = event.x
    y2 = event.y
    x3 = x1
    y3= y2
    canvas.create_polygon(x1, y1, x2, y2, x3, y3, width=penWidth, outline=penColor, fill='')


# 사진 불러오기 함수
def openImage():
    global image, image_path, rotated_image, mirrored_image
    image_path = filedialog.askopenfilename(filetypes=(("Image files", "*gif*"), ("All files", "*.*")))
    if image_path:
        image = Image.open(image_path)
        rotated_image = image.copy()
        mirrored_image = image.copy()
        photo_image = ImageTk.PhotoImage(image)
        canvas.create_image(0, 0, anchor="nw", image=photo_image)
        canvas.image = photo_image

        # 이미지 회전 함수
def rotateImage(direction):
    global rotated_image
    if direction == "right":
        rotated_image = rotated_image.rotate(-90)
    elif direction == "left":
        rotated_image = rotated_image.rotate(90)
    photo_image = ImageTk.PhotoImage(rotated_image)
    canvas.create_image(0, 0, anchor="nw", image=photo_image)
    canvas.image = photo_image

    # 좌우 대칭 함수
def mirrorImage():
    global mirrored_image
    mirrored_image = mirrored_image.transpose(Image.FLIP_LEFT_RIGHT)
    photo_image = ImageTk.PhotoImage(mirrored_image)
    canvas.create_image(0, 0, anchor="nw", image=photo_image)
    canvas.image = photo_image




##전역 변수 선언 부분##
window = None
canvas = None
x1, y1, x2, y2 = None, None, None, None # 선의 시작점과 끝점
penColor = 'black'
penWidth = 5
image_path = None
image = None
rotated_image = None
mirrored_image = None



##메인 코드 부분 ##

if __name__ == "__main__":
    window = Tk()
    window.title("밥아저씨-그림판")
    canvas = Canvas(window, height = 300, width = 300)

    canvas.bind("<Button-1>", mouseClick)
    canvas.bind("<ButtonRelease-1>", mouseDrop)
    canvas.pack()

    mainMenu = Menu(window)
    window.config(menu=mainMenu)
    
    fileMenu1=Menu(mainMenu)
    figureMenu = Menu(mainMenu)
    transformMenu = Menu(mainMenu)

    
    mainMenu.add_cascade(label = "설정", menu = fileMenu1)
    mainMenu.add_cascade(label="변형", menu=transformMenu)
    fileMenu1.add_command(label= "선 색상 선택", command = getColor)
    fileMenu1.add_separator()
    fileMenu1.add_command(label = "선두께 결정", command = getWidth)
    fileMenu1.add_separator()
    fileMenu1.add_command(label="사진 불러오기", command=openImage)
    fileMenu1.add_separator()
    fileMenu1.add_command(label="초기화",command=allClear)
    
    
    transformMenu.add_command(label="오른쪽으로 90도 회전", command=lambda: rotateImage("right")) #command=lamda
    transformMenu.add_command(label="왼쪽으로 90도 회전", command=lambda: rotateImage("left"))
    transformMenu.add_command(label="좌우 대칭", command=mirrorImage)

    fileMenu2=Menu(mainMenu)
    mainMenu.add_cascade(label="지우개",menu=fileMenu2)
    fileMenu2.add_command(label="지우개 사용",command=eraser)
    fileMenu2.add_command(label="지우개  두께 결정",command=eraserWidth)
    fileMenu2.add_command(label="지우개 사용 종료",command=eraserEnd)

    fileMenu3=Menu(mainMenu)
    mainMenu.add_cascade(label="선 모양 바꾸기",menu=fileMenu3)
    fileMenu3.add_command(label="직선",command=straight)
    fileMenu3.add_command(label="곡선",command=curve)
    fileMenu3.add_command(label="별선",command=star)
    fileMenu3.add_command(label="하트선",command=heart)

    mainMenu.add_cascade(label = "도형", menu = figureMenu)
    figureMenu.add_command(label= "복귀", command = comeback)
    figureMenu.add_separator()
    figureMenu.add_command(label= "사각형", command = drawRectangle)
    figureMenu.add_separator()
    figureMenu.add_command(label= "원", command = drawCircle)
    figureMenu.add_separator()
    figureMenu.add_command(label= "직각삼각형", command = drawTriangle)
    
    window.mainloop()
