## Game of Life

Conway's Game of Life running in the glyph matrix on the Nothing Phone (3) for a mesmerizing background visual.

### Features
- Random seeding sequence
- Smoother graphics (simulation running at 10 Hz with glyph refresh rate 30 Hz)
- Automatic restart when few cells left
- AOD support (WIP)
- Touch interaction

### Controls
- Short press: Switch between glyph toys
- Long press: Manually restart simulation

## Supported Devices

| Device | Glyph Matrix | Toy features |
|---|---|---|
| Phone (3) | 25×25 | All (touch interactions, AOD) |

### Install
**1.** Clone the repository or download zip file

**2.** Open the project in Android Studio

**3.** Connect a Nothing Phone (3)

**4.** Build and install the app from Android Studio

**5.** Open Glyph Toys

**6.** Select "Game of Life"

### Issues
- Had to include closeAppMatrix() in onUnbind() for correct behavior
- When running in AOD mode the application stops running after a while. It continues when phone wakes up. It appears to be caused by power saving mechanisms.