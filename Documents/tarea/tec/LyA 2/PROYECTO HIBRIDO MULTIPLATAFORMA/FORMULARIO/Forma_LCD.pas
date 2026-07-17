unit Forma_LCD;

interface

uses
  Winapi.Windows, Winapi.Messages, System.SysUtils, System.Variants, System.Classes, Vcl.Graphics,
  Vcl.Controls, Vcl.Forms, Vcl.Dialogs, Vcl.Imaging.pngimage, Vcl.ExtCtrls,
  Vcl.StdCtrls, MMSystem, ShellAPI;

type
  TFormaLCD = class(TForm)
    Panel1: TPanel;
    Image1: TImage;
    Image2: TImage;
    Panel2: TPanel;
    Label1: TLabel;
    editPrograma: TEdit;
    editTexto: TEdit;
    Label2: TLabel;
    MemoAsm: TMemo;
    Label3: TLabel;
    Image3: TImage;
    btnExportar: TButton;
    laHora: TLabel;
    btnCerrar: TButton;
    procedure btnCerrarClick(Sender: TObject);
    procedure btnExportarClick(Sender: TObject);
    procedure FormActivate(Sender: TObject);
  private
    { Private declarations }
  public
    { Public declarations }

    emu86,enter,APOSTROFE,INICIO,FIN, programa: String;
    Archivo: TextFile;
    prog,mensaje:String;
  end;

var
  FormaLCD: TFormaLCD;

implementation

{$R *.dfm}

procedure TFormaLCD.btnExportarClick(Sender: TObject);
begin
    Try
      prog:= 'C:\Users\gandh\Downloads'+editPrograma.Text+'.asm';
      mensaje:=editTexto.Text;
      if(Length(prog)<>0) AND (length(mensaje)<>0) THEN
      BEGIN
          emu86:= '.MODEL SMALL'+ENTER+
                  '.STACK'+ENTER+
                  '.DATA'+ENTER+
                  'CADENA DB'+APOSTROFE+
                  editTexto.Text+APOSTROFE+ENTER+
                  '.CODE'+ENTER+ENTER+
                  INICIO+ENTER+ENTER+
                  'MOV DX,2040H'+ENTER+
                  'MOV SI,0'+ENTER+
                  'MOV AL,CADENA[SI]'+ENTER+
                  'OUT DX,AL'+ENTER+FIN;

                  //Creacion  del archivo
                  AssignFile(Archivo,prog);
                  Rewrite(Archivo);
                  Write(Archivo,emu86);
                  laHora.Caption:='Hora de envío'+TimeToStr(now);
                  sndPlaySound('C:\Users\gandh\Documents\tarea\tec\LyA 2\PROYECTO HIBRIDO MULTIPLATAFORMA\IMAGENES\notificacion.wav', SND_FILENAME or SND_ASYNC);
                  closeFile(Archivo);
                  MemoAsm.Lines.LoadFromFile(Prog);

                  ShellExecute(FormaLCD.handle,nil,pChar(prog),nil,nil,SW_SHOWNORMAL);

      END
      ELSE
      BEGIN
            ShowMessage('Favor de proporcionar datos');
      END;  //IF-ELE

    except
        showMessage('Error al generar el archivo LCD.asm');
    End;  //fin try
end;

procedure TFormaLCD.FormActivate(Sender: TObject);
begin
    enter:=#13#10;
    APOSTROFE:='''';
    INICIO:='MOV AX,@DATA'+ENTER+
            'MOV DS,AX'+ENTER;

    FIN:= 'MOV AX,4C00H'+ENTER+
          'INT 21H'+ENTER+
          'END';

    Programa:='';
end;

procedure TFormaLCD.btnCerrarClick(Sender: TObject);
begin
    close;
end;

end.
