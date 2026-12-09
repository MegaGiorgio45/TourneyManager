[Setup]
AppName=TourneyManager
AppVersion=1.0.0
AppPublisher=Jorge Lopez y Fabricio Caceres
DefaultDirName={autopf}\TourneyManager
DefaultGroupName=TourneyManager
OutputDir=instalador
OutputBaseFilename=TourneyManager-1.0.0-setup
SetupIconFile=recursos\icono.ico
UninstallDisplayIcon={app}\TourneyManager.exe
ArchitecturesAllowed=x64compatible
ArchitecturesInstallIn64BitMode=x64compatible
PrivilegesRequiredOverridesAllowed=dialog

[Languages]
Name: "es"; MessagesFile: "compiler:Languages\Spanish.isl"

[Tasks]
Name: "escritorio"; Description: "Acceso directo en el escritorio"

[Files]
Source: "salida\TourneyManager\*"; DestDir: "{app}"; Flags: recursesubdirs createallsubdirs

[Icons]
Name: "{group}\TourneyManager"; Filename: "{app}\TourneyManager.exe"
Name: "{group}\Desinstalar TourneyManager"; Filename: "{uninstallexe}"
Name: "{autodesktop}\TourneyManager"; Filename: "{app}\TourneyManager.exe"; Tasks: escritorio

[Run]
Filename: "{app}\TourneyManager.exe"; Description: "Abrir TourneyManager"; Flags: postinstall nowait