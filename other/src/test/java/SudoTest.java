import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;

import java.util.Comparator;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Задача 2: реализовать компаратор, который сортирует массив строк так,
 * что строки, содержащие sudo, будут выше других строк. Если обе строки содержат sudo — они равны.
 *
 */
@DisplayName("Задача 2: строки с 'sudo' выше остальных")
public class SudoTest {

    /**
     * Компаратор: строки содержащие "sudo" вперед, без "sudo" позже, обе с "sudo" равны.
     */
    public static final Comparator<String> COMPARE_SUDO = (a, b) -> {
        boolean aHasSudo = a.contains("sudo");
        boolean bHasSudo = b.contains("sudo");
        return Boolean.compare(bHasSudo, aHasSudo);
    };

    /**
     * Непривилегированные команды.
     */
    private static final String[] NOT_PRIVILEGED_CMD = {
            "ls -la",
            "cat file.txt",
            "grep \"text\" file",
            "ps aux",
            "top",
            "df -h",
            "du -sh *",
            "whoami",
            "hostname",
            "uptime",
            "ping google.com",
            "curl https://rbc.ru",
            "ifconfig",
            "ip a",
            "touch newfile.txt",
            "mkdir newdir",
            "history"
    };

    /**
     * Команды, требующие привилегий root`а.
     */
    private static final String[] PRIVILEGED_CMD = {
            "sudo apt update",
            "sudo apt install package_name",
            "sudo systemctl restart sshd",
            "sudo mount /dev/sdb1 /mnt",
            "sudo umount /mnt",
            "sudo fdisk -l",
            "sudo iptables -L",
            "sudo useradd user",
            "sudo passwd user",
            "sudo chown root:root /etc/file",
            "sudo chmod 600 /etc/securefile",
            "sudo reboot",
            "sudo shutdown -h now",
            "sudo journalctl -u service_name",
            "sudo modprobe module_name"
    };

    private static final Random RANDOM = new Random();


    @RepeatedTest(10)
    @DisplayName("Обе команды содержат sudo - должны быть равны")
    void bothContainingSudoAreEqual() {
        String first = PRIVILEGED_CMD[RANDOM.nextInt(PRIVILEGED_CMD.length)];
        String second = PRIVILEGED_CMD[RANDOM.nextInt(PRIVILEGED_CMD.length)];

        assertEquals(0, COMPARE_SUDO.compare(first, second),
                "Ожидалось равенство для: \"" + first + "\" и \"" + second + "\"");
    }

    @RepeatedTest(10)
    @DisplayName("Обе команды НЕ содержат sudo - должны быть равны")
    void bothWithoutSudoAreEqual() {
        String first = NOT_PRIVILEGED_CMD[RANDOM.nextInt(NOT_PRIVILEGED_CMD.length)];
        String second = NOT_PRIVILEGED_CMD[RANDOM.nextInt(NOT_PRIVILEGED_CMD.length)];

        assertEquals(0, COMPARE_SUDO.compare(first, second),
                "Ожидалось равенство для: \"" + first + "\" и \"" + second + "\"");
    }

    @RepeatedTest(10)
    @DisplayName("sudo-команда меньше не sudo-команды (должна быть раньше в отсортированном порядке)")
    void sudoBeforeNotSudo() {
        String sudoCmd = PRIVILEGED_CMD[RANDOM.nextInt(PRIVILEGED_CMD.length)];
        String nonSudoCmd = NOT_PRIVILEGED_CMD[RANDOM.nextInt(NOT_PRIVILEGED_CMD.length)];

        assertTrue(COMPARE_SUDO.compare(sudoCmd, nonSudoCmd) < 0,
                "Ожидалось \"" + sudoCmd + "\" < \"" + nonSudoCmd + "\"");
    }

    @RepeatedTest(10)
    @DisplayName("Не sudo-команда больше sudo-команды (должна быть позже в отсортированном порядке)")
    void NonSudoAfterSudo() {
        String sudoCmd = PRIVILEGED_CMD[RANDOM.nextInt(PRIVILEGED_CMD.length)];
        String nonSudoCmd = NOT_PRIVILEGED_CMD[RANDOM.nextInt(NOT_PRIVILEGED_CMD.length)];

        assertTrue(COMPARE_SUDO.compare(nonSudoCmd, sudoCmd) > 0,
                "Ожидалось \"" + nonSudoCmd + "\" > \"" + sudoCmd + "\"");
    }
}