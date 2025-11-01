--// Services
local Players = game:GetService("Players")
local LocalPlayer = Players.LocalPlayer
local PlayerGui = LocalPlayer:WaitForChild("PlayerGui")

--// GUI Setup
local ScreenGui = Instance.new("ScreenGui")
ScreenGui.Name = "SpeedChangerGUI"
ScreenGui.ResetOnSpawn = false
ScreenGui.Parent = PlayerGui

--// Main Frame
local MainFrame = Instance.new("Frame")
MainFrame.Size = UDim2.new(0, 220, 0, 140)
MainFrame.Position = UDim2.new(0.5, -110, 0.5, -70)
MainFrame.BackgroundColor3 = Color3.fromRGB(40, 40, 40)
MainFrame.BorderSizePixel = 0
MainFrame.Active = true
MainFrame.Draggable = true
MainFrame.Parent = ScreenGui

--// Title Bar
local TitleBar = Instance.new("Frame")
TitleBar.Size = UDim2.new(1, 0, 0, 24)
TitleBar.BackgroundColor3 = Color3.fromRGB(30, 30, 30)
TitleBar.BorderSizePixel = 0
TitleBar.Parent = MainFrame

local Title = Instance.new("TextLabel")
Title.Text = "Speed Changer"
Title.Size = UDim2.new(1, -40, 1, 0)
Title.Position = UDim2.new(0, 5, 0, 0)
Title.BackgroundTransparency = 1
Title.TextColor3 = Color3.new(1, 1, 1)
Title.Font = Enum.Font.SourceSansBold
Title.TextSize = 16
Title.TextXAlignment = Enum.TextXAlignment.Left
Title.Parent = TitleBar

--// Close Button
local CloseButton = Instance.new("TextButton")
CloseButton.Size = UDim2.new(0, 24, 1, 0)
CloseButton.Position = UDim2.new(1, -24, 0, 0)
CloseButton.BackgroundColor3 = Color3.fromRGB(255, 60, 60)
CloseButton.Text = "X"
CloseButton.TextColor3 = Color3.new(1, 1, 1)
CloseButton.Font = Enum.Font.SourceSansBold
CloseButton.TextSize = 14
CloseButton.Parent = TitleBar

CloseButton.MouseButton1Click:Connect(function()
	ScreenGui:Destroy()
end)

--// Content Frame
local Content = Instance.new("Frame")
Content.Size = UDim2.new(1, 0, 1, -24)
Content.Position = UDim2.new(0, 0, 0, 24)
Content.BackgroundTransparency = 1
Content.Parent = MainFrame

--// Speed Label
local SpeedLabel = Instance.new("TextLabel")
SpeedLabel.Text = "Speed: 16"
SpeedLabel.Size = UDim2.new(1, -20, 0, 24)
SpeedLabel.Position = UDim2.new(0, 10, 0, 10)
SpeedLabel.BackgroundTransparency = 1
SpeedLabel.TextColor3 = Color3.new(1, 1, 1)
SpeedLabel.Font = Enum.Font.SourceSans
SpeedLabel.TextSize = 16
SpeedLabel.Parent = Content

--// Speed Slider
local SliderFrame = Instance.new("Frame")
SliderFrame.Size = UDim2.new(1, -20, 0, 8)
SliderFrame.Position = UDim2.new(0, 10, 0, 40)
SliderFrame.BackgroundColor3 = Color3.fromRGB(80, 80, 80)
SliderFrame.BorderSizePixel = 0
SliderFrame.Parent = Content

local SliderButton = Instance.new("TextButton")
SliderButton.Size = UDim2.new(0, 10, 1.5, 0)
SliderButton.Position = UDim2.new(0, 0, -0.25, 0)
SliderButton.BackgroundColor3 = Color3.fromRGB(0, 150, 255)
SliderButton.BorderSizePixel = 0
SliderButton.Text = ""
SliderButton.Parent = SliderFrame

--// Variables
local maxSpeed = 10000
local minSpeed = 0
local dragging = false

--// Update Function
local function updateSpeed(x)
	local relativeX = math.clamp(x - SliderFrame.AbsolutePosition.X, 0, SliderFrame.AbsoluteSize.X)
	local percent = relativeX / SliderFrame.AbsoluteSize.X
	local speed = math.floor(minSpeed + (maxSpeed - minSpeed) * percent)

	SliderButton.Position = UDim2.new(percent, -5, -0.25, 0)
	SpeedLabel.Text = "Speed: " .. speed

	local humanoid = LocalPlayer.Character and LocalPlayer.Character:FindFirstChildOfClass("Humanoid")
	if humanoid then
		humanoid.WalkSpeed = speed
	end
end

--// Input Events
SliderButton.MouseButton1Down:Connect(function()
	dragging = true
end)

game:GetService("UserInputService").InputEnded:Connect(function(input)
	if input.UserInputType == Enum.UserInputType.MouseButton1 then
		dragging = false
	end
end)

game:GetService("UserInputService").InputChanged:Connect(function(input)
	if dragging and input.UserInputType == Enum.UserInputType.MouseMovement then
		updateSpeed(input.Position.X)
	end
end)

--// Credit Label
local Credit = Instance.new("TextLabel")
Credit.Text = "Made by You 😊"
Credit.Size = UDim2.new(1, 0, 0, 20)
Credit.Position = UDim2.new(0, 0, 1, -25)
Credit.BackgroundTransparency = 1
Credit.TextColor3 = Color3.fromRGB(200, 200, 200)
Credit.Font = Enum.Font.SourceSans
Credit.TextSize = 14
Credit.Parent = Content
